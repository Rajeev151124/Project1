package com.cgsl.neura.clinical;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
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
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.administration.CashierWorkListDAO;
import com.cgsl.neura.bean.AssignClinicalIconsTbl;
import com.cgsl.neura.bean.BagCategoryMappingItemTbl;
import com.cgsl.neura.bean.BagCategoryMappingTbl;
import com.cgsl.neura.bean.CashierWorkListVO;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterAmtContrastTbl;
import com.cgsl.neura.bean.MasterCancerHistoryTbl;
import com.cgsl.neura.bean.MasterContrastTypeTbl;
import com.cgsl.neura.bean.MasterDivisionTbl;
import com.cgsl.neura.bean.MasterFilmSizeTbl;
import com.cgsl.neura.bean.MasterFilmTypeTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterPostProcedureComplicationsTbl;
import com.cgsl.neura.bean.MasterRadiologyTestTypeTbl;
import com.cgsl.neura.bean.MasterRoleTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.RadiologyPatientAcknowledgementTbl;
import com.cgsl.neura.bean.RadiologyPatientResultAuthorizationTbl;
import com.cgsl.neura.bean.RadiologyPatientResultTbl;
import com.cgsl.neura.bean.RadiologyUploadImagesTbl;
import com.cgsl.neura.bean.UploadVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.GlobalConstants;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","deprecation"})
public class RadiologyDBAction extends DispatchAction {
	org.apache.log4j.Logger log					=	Logger.getLogger(RadiologyDBAction.class);	
	RadiologyDAO   radioDao                     =	new RadiologyDAO();
	Utility util								=	Utility.getInstance();
	SimpleDateFormat sdfGlobal	 	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf2	=	 new SimpleDateFormat("dd-MM-yyyy hh:mm aa");
	public ActionForward searchAcknowledge(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			ArrayList<RadiologyPatientAcknowledgementTbl> sampleradiologyList	=	new ArrayList<RadiologyPatientAcknowledgementTbl>();
			ArrayList<RadiologyPatientAcknowledgementTbl> sampleradiologyListExt	=	new ArrayList<RadiologyPatientAcknowledgementTbl>();
			ArrayList<RadiologyPatientAcknowledgementTbl> sampleradiologyRejList=new ArrayList<RadiologyPatientAcknowledgementTbl>();
			ArrayList<RadiologyPatientAcknowledgementTbl> sampleradiologyPendingList	=	new ArrayList<RadiologyPatientAcknowledgementTbl>();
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
				sampleradiologyList	=	radioDao.searchRadilogyPending(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}else if(status.equalsIgnoreCase("Acknowledged")){
				sampleradiologyList  =	radioDao.searchRadiologyAcknowledge(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}else if(status.equalsIgnoreCase("Outsourced")){
				sampleradiologyList  =	radioDao.searchRadiologyAckOutSouce(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}else if(status.equalsIgnoreCase("Rejected")){
				sampleradiologyList  =	radioDao.searchRadiologyAckRejSearch(patID, fDate, tDate, testTypeID,episodeType,testName, status);
			}
			else if(status.equalsIgnoreCase("All")){
				sampleradiologyList     =	radioDao.searchRadiologyAckAll(patID, fDate, tDate, testTypeID,episodeType,testName, status);
				sampleradiologyPendingList	=	radioDao.searchRadilogyPending(patID, fDate, tDate, testTypeID,episodeType,testName, status);
				sampleradiologyListExt	=	radioDao.searchRadilogyPendingFiltered(patID, fDate, tDate, testTypeID,episodeType,testName, status);
				sampleradiologyRejList  =	radioDao.searchRadiologyAckRejSearch(patID, fDate, tDate, testTypeID,episodeType,testName, status);
				sampleradiologyList.addAll(sampleradiologyPendingList);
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
	
	public ActionForward radioauthsearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList<RadiologyPatientResultTbl> radioAuthList	=	new ArrayList<RadiologyPatientResultTbl>();
		ArrayList<RadiologyPatientResultTbl> sampleradiologyListExt	=	new ArrayList<RadiologyPatientResultTbl>();
		ArrayList<RadiologyPatientResultTbl> sampleradiologyListExt1	=	new ArrayList<RadiologyPatientResultTbl>();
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
					radioAuthList 			         =  radioDao.radioauthsearch(patID,fDate,tDate,deptID,testName,status);
			 	}
				if(status.equalsIgnoreCase("Authorized")){
	 				  radioAuthList 		=	radioDao.radioauthrejsearch(patID,fDate,tDate,deptID,testName,status);
				}
				if(status.equalsIgnoreCase("De-Authorized")){
					radioAuthList 	=  radioDao.radiodeauthrejsearch(patID,fDate,tDate,deptID,testName,status);
		 		}
				if(status.equalsIgnoreCase("All")){
					radioAuthList 			         =  radioDao.radioauthsearch(patID,fDate,tDate,deptID,testName,status);
					sampleradiologyListExt           =  radioDao.radioauthrejsearch(patID,fDate,tDate,deptID,testName,status);
					for(RadiologyPatientResultTbl rprTbl:sampleradiologyListExt)
					{
						radioAuthList.add(rprTbl);
					}
					sampleradiologyListExt1          =  radioDao.radiodeauthrejsearch(patID,fDate,tDate,deptID,testName,status);
					for(RadiologyPatientResultTbl rprTbl:sampleradiologyListExt1)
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
 *  ******************************************		Radiology Test Pring Details Start  **************************
 */
	public ActionForward radioPrintSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList<RadiologyPatientResultTbl>	radioPrintSearch	=	new ArrayList<RadiologyPatientResultTbl>();
		ArrayList<RadiologyPatientResultTbl>	risPrintSearch	=	new ArrayList<RadiologyPatientResultTbl>();
		ArrayList<RadiologyPatientResultTbl>	radioPrintSearch3	=	new ArrayList<RadiologyPatientResultTbl>();
		ArrayList<RadiologyPatientResultTbl>	radioPrintSearch2	=	new ArrayList<RadiologyPatientResultTbl>();
		ArrayList<RadiologyPatientResultTbl>	radioPrintSearch1	=	new ArrayList<RadiologyPatientResultTbl>();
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
		    }else if(status.equalsIgnoreCase("risPrint")){
		    	risPrintSearch=radioDao.radioRISPrintSearch(patID,fDate,tDate,deptID,testName,status);
		    }else{
			   radioPrintSearch 			= 	radioDao.radioackpendingsearch(patID,fDate,tDate,deptID,testName,status,request);
			   radioPrintSearch3 			= 	radioDao.radioresultacksearch(patID,fDate,tDate,deptID,testName,status);
			   for(RadiologyPatientResultTbl rprTbl:radioPrintSearch3)
				   radioPrintSearch.add(rprTbl);
			   radioPrintSearch2 			=	radioDao.radioauthsearch(patID,fDate,tDate,deptID,testName,status);
			   for(RadiologyPatientResultTbl rprTbl:radioPrintSearch2)
				   radioPrintSearch.add(rprTbl);
			   radioPrintSearch1 			= 	radioDao.radiodeauthrejsearch(patID,fDate,tDate,deptID,testName,status);
			   for(RadiologyPatientResultTbl rprTbl:radioPrintSearch1)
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
	
	@SuppressWarnings("unused")
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		RadiologyPatientResultTbl bean	=  null;
		if(request.getParameter("patientResultId")	 != null && !request.getParameter("patientResultId").equals("")) {
		   bean	 =	(RadiologyPatientResultTbl) util.getObject("RadiologyPatientResultTbl","patientResultId", "", Integer.parseInt(request.getParameter("patientResultId")), 0);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward saveRadiologyAknowledge(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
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
			boolean isRecordPresent = true;
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					
					RadiologyPatientAcknowledgementTbl rpaTbl=new RadiologyPatientAcknowledgementTbl();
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
					
					MasterRadiologyTestTypeTbl mt=null;
					if(request.getParameter("testType"+i)!=null && !request.getParameter("testType"+i).equals("")){
						mt=	new MasterRadiologyTestTypeTbl();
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
			    		String id = util.getCurrentRunningNumber(1030,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && !id.equals("")){
							rpaTbl.setPatientAcknowledgementId(id);
							isRecordPresent = util.isRecordPresentInRadiologyPatientAcknowledgementTbl(rpaTbl);
							if(!isRecordPresent)
							saveAckflag=radioDao.save(rpaTbl);
							else
								request.setAttribute("status","Acknowledgement already done for this patient.");
							if(saveAckflag){
								util.updateCurrentRunningNumber(1030, year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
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
			}else if(!isRecordPresent){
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
			ArrayList<RadiologyPatientAcknowledgementTbl> sampleradiologyList	=	new ArrayList<RadiologyPatientAcknowledgementTbl>();
			sampleradiologyList	=	radioDao.searchRadilogyPending("", fDate, tDate, "","","", "Pending");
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
	 *  ******************************************		Radiology Test Result  Authorization method starts  **************************
	 */
	
	
	public ActionForward radioauthsave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	   
		UserProfilesTbl user=null;
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
			 user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			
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
					RadiologyPatientResultAuthorizationTbl  bean    =   new RadiologyPatientResultAuthorizationTbl();
					RadiologyPatientResultTbl   rpr                 =   new RadiologyPatientResultTbl();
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
						 RadiologyPatientResultTbl tblOne= new RadiologyPatientResultTbl();
							tblOne=(RadiologyPatientResultTbl) util.getObjectWithTwoConditionsUniqueResult("RadiologyPatientResultTbl", "patientResultId", request.getParameter("resultId"+i), "", "");
						String id 			=	util.getCurrentRunningNumber(1033,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && !id.equals("")){
							bean.setId(id);
						    boolean saveflag	=	util.save(bean);
						    if(saveflag){
							   util.updateCurrentRunningNumber(1033,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							   String message="",mobile="",patName="";
								if(tblOne!=null && tblOne.getPatientDetailsTbl()!=null) {
									 patName= util.getPatientName2(tblOne.getPatientDetailsTbl());
									if(tblOne.getPatientDetailsTbl().getMobile()!=null) {
										mobile =tblOne.getPatientDetailsTbl().getMobile();
									}
								}
							    message="Dear "+patName+", your radiology report for the test done on "+sdf2.format(bean.getGeneratedTime())+" is now available on HMIS mobile application - Crane Global Solutions Limited. -CGSL";
							    util.smsMethod(mobile, message);
							   request.setAttribute("Message","Result successfully Authorised");
							   String epiSerRenID = util.getIDFromDesc("patientResultId", "radiologyPatientAcknowledgementTbl.episodeServiceRenderedTbl.serviceRenderedId", "RadiologyPatientResultTbl",request.getParameter("resultId"+i));
								if(epiSerRenID!=null){
								 radioDao.updateEpisodeServiceRendered(epiSerRenID,"Authorised");
								}
								saveRadiologyForPdf(mapping, form, request, response, tblOne.getPatientDetailsTbl().getPatientId(), tblOne, request.getParameter("resultId"+i),genBy,bean,tblOne,"");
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
					RadiologyPatientResultAuthorizationTbl  bean    =   new RadiologyPatientResultAuthorizationTbl();
					RadiologyPatientResultTbl   rpr                 =   new RadiologyPatientResultTbl();
					rpr.setPatientResultId(request.getParameter("resultId"+i));
					bean.setRadiologyPatientResultTbl(rpr);
					/*if((request.getParameter("reasonDeAuth"+i) == null || request.getParameter("reasonDeAuth"+i).equalsIgnoreCase("")) 
							&& request.getParameter("status") != null && request.getParameter("status").equals("Authorized")){
						request.setAttribute("statusType", request.getParameter("status"));
						request.setAttribute("Message","Please enter Reason for De-Authorize.");
						return mapping.findForward("failure");
					}*/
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
								   
								   String epiSerRenID = util.getIDFromDesc("patientResultId", "radiologyPatientAcknowledgementTbl.episodeServiceRenderedTbl.serviceRenderedId", "RadiologyPatientResultTbl",request.getParameter("resultId"+i));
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
						    String epiSerRenID = util.getIDFromDesc("patientResultId", "radiologyPatientAcknowledgementTbl.episodeServiceRenderedTbl.serviceRenderedId", "RadiologyPatientResultTbl",request.getParameter("resultId"+i));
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
		/**//***
	 *  ******************************************		Radiology Test Result  Authorization method End  **************************
	 */
	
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
				 list								 =	cdao.getServiceRender(cashier) ;     //getServiceRender2(cashier);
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
								 //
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
			RadiologyPatientResultTbl radioVO 	=	(RadiologyPatientResultTbl)form;
			EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			RadiologyPatientResultAuthorizationTbl  bean    =   new RadiologyPatientResultAuthorizationTbl();
			RadiologyPatientAcknowledgementTbl radAck=new RadiologyPatientAcknowledgementTbl();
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
			
			if(session.getAttribute("LoginDetails") != null) {
				user=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			}
			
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
					//request.setAttribute("Message","Result ID "+radioVO.getUniqueID()+" successfully updated for Patient ID "+radioVO.getPatientDetailsTbl().getPatientId());
					request.setAttribute("Message","Radiology Service Re-Authorized  Successfully");
					String epiSerRenID = util.getIDFromDesc("patientAcknowledgementId", "episodeServiceRenderedTbl.serviceRenderedId", "RadiologyPatientAcknowledgementTbl", request.getParameter("acknowledgementID"));
					if(epiSerRenID!=null){
					 radioDao.updateEpisodeServiceRendered(epiSerRenID,"Authorised");
					 RadiologyPatientResultTbl tblOne= new RadiologyPatientResultTbl();
						tblOne=(RadiologyPatientResultTbl) util.getObjectWithTwoConditionsUniqueResult("RadiologyPatientResultTbl", "patientResultId", request.getParameter("resultID"), "", "");
						bean  = (RadiologyPatientResultAuthorizationTbl)util.getObjectWithTwoConditionsUniqueResult("RadiologyPatientResultAuthorizationTbl", "radiologyPatientResultTbl.patientResultId", request.getParameter("resultID"), "", "");
					    saveRadiologyForPdf(mapping, form, request, response, tblOne.getPatientDetailsTbl().getPatientId(), tblOne, request.getParameter("resultID"),genBy,bean,tblOne,"");
					    String message="",mobile="",patName="";
						if(tblOne!=null && tblOne.getPatientDetailsTbl()!=null) {
							patName= util.getPatientName2(tblOne.getPatientDetailsTbl());
							if(tblOne.getPatientDetailsTbl().getMobile()!=null) {
								mobile =tblOne.getPatientDetailsTbl().getMobile();
							}
						}
					    message="Dear "+patName+", your radiology report for the test done on "+sdf2.format(bean.getGeneratedTime())+" is now available on HMIS mobile application - Crane Global Solutions Limited. -CGSL";
					    util.smsMethod(mobile, message);
					}
				}else{
					request.setAttribute("Message","Result not saved");
				}
			}else{
				RadiologyPatientAcknowledgementTbl rackVO = new RadiologyPatientAcknowledgementTbl();
				Byte b=1;
				rackVO.setIsResultEntered(b);
				rackVO.setPatientAcknowledgementId(request.getParameter("acknowledgementID"));
				String id 					= 	util.getCurrentRunningNumber(1034,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(id!=null && id!=""){
					radioVO.setPatientResultId(id);
					boolean isRecordPresent = util.isRecordPresentInRadiologyPatientResultTbl(radioVO);
					if(!isRecordPresent) {
					boolean flag=util.save(radioVO);
					if(flag){
						util.updateCurrentRunningNumber(1034,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						request.setAttribute("Message","Result ID "+radioVO.getUniqueID()+" successfully generated for Patient ID "+radioVO.getPatientDetailsTbl().getPatientId());
						request.setAttribute("saved","saved");
						request.setAttribute("Message","Result Entered And Saved Successfully");
						radioDao.updateAckknowledgement(rackVO);
						String epiSerRenID = util.getIDFromDesc("patientAcknowledgementId", "episodeServiceRenderedTbl.serviceRenderedId", "RadiologyPatientAcknowledgementTbl", request.getParameter("acknowledgementID"));
						if(epiSerRenID!=null){
							radioDao.updateEpisodeServiceRendered(epiSerRenID,"ResultEntered");
						}
					}else{
						request.setAttribute("Message","Result not saved");
					}
					}else {
						request.setAttribute("Message","Result Entered And Saved already for this patient.");
						request.setAttribute("saved","not saved");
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
			RadiologyPatientResultTbl radioVO 	=	(RadiologyPatientResultTbl)form;
			EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
			PatientDetailsTbl pat				=	new PatientDetailsTbl();
			RadiologyPatientAcknowledgementTbl radAck=new RadiologyPatientAcknowledgementTbl();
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
//added by venky :Radiology Rejection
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
			ArrayList<RadiologyPatientAcknowledgementTbl> sampleradiologyList	=	new ArrayList<RadiologyPatientAcknowledgementTbl>();
			sampleradiologyList  =	radioDao.searchRadiologyAcknowledge("", fDate, tDate, "","","", "Acknowledged");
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
	public ActionForward saveRadiologyForPdf(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response,String patId,RadiologyPatientResultTbl rpstbl,String nmNumber,String genBy,RadiologyPatientResultAuthorizationTbl bean,RadiologyPatientResultTbl tblOne,String email)throws IOException, ServletException {
		
		HttpSession sessionL						=	request.getSession(false);
		UserProfilesTbl user					=	(UserProfilesTbl)sessionL.getAttribute("LoginDetails");
		SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm");
		String patientId  =  patId;
		String episodeId  =  rpstbl.getEpisodeDetailsTbl().getEpisodeId();
		String emailPrint=email;
		String resValue="";
		if(tblOne!=null && tblOne.getFinalRadResult()!=null && !tblOne.getFinalRadResult().equals("")){
			resValue = tblOne.getFinalRadResult().toString().replaceAll("&nbsp;"," ")
					.replaceAll("<br>","\n")
					.replaceAll("&lt;", "<")
					.replaceAll("&gt;", ">")
					.replaceAll("<b>","")
					.replaceAll("</b>","")
					.replaceAll("<u>","")
					.replaceAll("</u>","")
					.replaceAll("<p>","\n")
					.replaceAll("</p>","\n")
					.replace("<p align=center>","")
					.replaceAll("<p align=left>","")
					.replaceAll("<p align=right>","")
					.replaceAll("<span>","")
					.replaceAll("</span>","")
					.replaceAll("</br>","\n");
		}
		
		for(int i=1;i<resValue.length();i++){
		    if(resValue.contains("<")){
				int a=resValue.indexOf("<");
				int b=resValue.indexOf(">"); 
				String ab="";
				if(b!=-1){
				    ab=resValue.substring(a,b+1);
				    resValue=resValue.replace(ab, " ");
				}
			}
		}
		try{
		PatientDetailsTbl pdtbl= new PatientDetailsTbl();	
		if(patientId!=null && episodeId!=null){
			pdtbl=(PatientDetailsTbl)util.getObjectWithTwoConditions("PatientDetailsTbl", "patientId", patientId, "", "");
		}
		String fName="";
		String pTitle="";
		String lName="";
		String patName="";
		String age="";
		String genderSingleL="";
		String genderDesc="";
		byte[] authori=null;
		if(bean.getUserProfilesTbl()!=null && !bean.getUserProfilesTbl().getEmpDetailsTbl().equals("") && bean.getUserProfilesTbl().getEmpDetailsTbl().getDigitalSignature()!=null){
			authori =bean.getUserProfilesTbl().getEmpDetailsTbl().getDigitalSignature();
		}
		if(pdtbl.getMasterTitleTbl()!=null && pdtbl.getMasterTitleTbl().getTitleDesc()!=null){
			pTitle	=	pdtbl.getMasterTitleTbl().getTitleDesc();
		}
		if(pdtbl.getFirstName()!=null){
			fName	=	pdtbl.getFirstName();
			fName	=	Character.toUpperCase(fName.charAt(0)) + fName.substring(1);
		}if( pdtbl.getLastName()!=null){
			lName	=	 pdtbl.getLastName();
		}
		patName	=	pTitle+" "+fName+" "+lName;	
		
		if(pdtbl.getDob()!=null){
			String agefull	=	util.convertDatetoAgeWithSingleLetter(sdfGlobal.format(pdtbl.getDob()));
			if(agefull!=null && !agefull.equals("") && agefull.contains("Y")){
				String[] splited = agefull.split("Y");//Split the string by spaces
				if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
					age	=	splited[0]+"Y";
				}
			}else{
				age	=	agefull;
			}
		}
		if(pdtbl.getMasterGenderTbl()!=null){
			genderDesc	=	pdtbl.getMasterGenderTbl().getGenderDesc();
			if(genderDesc.equalsIgnoreCase("Male")){
				genderSingleL	=	"Male";
			}else{
				genderSingleL	=	"Female";
			}
		}
		
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-yy");
		//pdf code
		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
		String str="";
		if(emailPrint!=null && !emailPrint.equals("") && emailPrint.equals("email")){
			str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase()+"_"+tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceRenderedId()+"_"+episodeId+"_"+sdf.format(resultdate)+".pdf";
		}else{
			episodeId=episodeId+" "+new SimpleDateFormat("dd-MM-yyyy").format(rpstbl.getEpisodeDetailsTbl().getGeneratedDate());
			String envPath=System.getenv(GlobalConstants.HMIS_REPORTS_LOC);
			Path path = Paths.get(envPath+"/");
			Path path1 = Paths.get(envPath+"/"+patientId);
			Path path2 = Paths.get(envPath+"/"+patientId+"/"+episodeId);
			Path path3 = Paths.get(envPath+"/"+patientId+"/"+episodeId+"/Radiology Reports");
			
			if (!Files.exists(path)) {
	            Files.createDirectory(path);
	        }else{
	        	System.out.println("REPORTS DIRECTORY ELSE 1");
	        } 
			if(!Files.exists(path1)) {
	        	Files.createDirectory(path1);
	        }else{
	        	System.out.println("REPORTS DIRECTORY ELSE 2");
	        }
			if(!Files.exists(path2)){
	        	Files.createDirectory(path2);
	        }else{
	        	System.out.println("REPORTS DIRECTORY ELSE 3");
	        }
			if(!Files.exists(path3)){
	        	Files.createDirectory(path3);
	        }else{
	        	System.out.println("REPORTS DIRECTORY ELSE 4");
	        }
		  String radioservName = "";
			if(tblOne!=null && tblOne.getRadiologyPatientAcknowledgementTbl()!=null && tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!=null){
				if(tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceAlias()!=null) {
					radioservName = tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceAlias();
					if(radioservName.contains("/")) {
						radioservName = radioservName.replace("/", " or ");
					}
				}
				str = path3 + "/"+radioservName+"_"+tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceRenderedId()+"_"+episodeId+"_"+sdf.format(resultdate)+".pdf";
			}else{
				str = path3 + "/RADIOLOGY"+"_"+episodeId+"_"+sdf.format(resultdate)+".pdf";
			}
		}
		
		PdfWriter.getInstance(document,new FileOutputStream(str));
		document.open();
	
		document.add(new Paragraph("\n"));
		
		float[] headWidths={1f};
		PdfPTable taHead = new PdfPTable(headWidths);
		taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		taHead.setWidthPercentage(105);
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
		qrimgHead.scaleToFit(520, 720);
		qrimgHead.setAbsolutePosition(10, 500); 
		qrimgHead.setLeft(0f);
		qrimgHead.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HeadImg = new PdfPCell();
       			n11HeadImg.setBorder(PdfPCell.NO_BORDER);
       			n11HeadImg.setFixedHeight(85f);
       			n11HeadImg.addElement(qrimgHead);

		taHeader.addCell(n11HeadImg);
    	cellHeader.addElement(taHeader);
    	cellHeader.setPadding(0);
    	cellHeader.setPaddingLeft(0);
    	cellHeader.setBorder(PdfPCell.NO_BORDER);
    	taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
    	taHead.addCell(cellHeader);
		document.add(taHead);
        
        Paragraph pForm			=	new Paragraph();
        if(tblOne!=null && tblOne.getRadiologyPatientAcknowledgementTbl()!=null && tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!=null)
			pForm			=	new Paragraph(""+tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getServiceAlias().toUpperCase() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
		pForm.setAlignment(Paragraph.ALIGN_CENTER);
		document.add(pForm);
		
        document.add(new Paragraph("\n"));
        document.add(new Paragraph("\n"));
        
		float[] widths={0.20f,0.28f,0.20f,0.32f};
		float[] widths1={1f};
		PdfPTable table = new PdfPTable(widths);
		table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table.setWidthPercentage(100);
		PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  a3 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  a4 = new PdfPCell(new Paragraph(""+patName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		table.addCell(a1);
		table.addCell(a2);
		table.addCell(a3);
		table.addCell(a4);
		
		PdfPCell  b1 = new PdfPCell(new Paragraph("Age :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  b2 = new PdfPCell(new Paragraph(""+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  b3 = new PdfPCell(new Paragraph("Gender:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  b4 = new PdfPCell(new Paragraph(""+genderSingleL,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		table.addCell(b1);
		table.addCell(b2);
		table.addCell(b3);
		table.addCell(b4);
		
		PdfPCell  c1 = new PdfPCell(new Paragraph("Admission No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  c2 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  c3 = new PdfPCell(new Paragraph("Order Id:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  c4 = new PdfPCell(new Paragraph());
		if(tblOne!=null && tblOne.getRadiologyPatientAcknowledgementTbl()!=null && tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!=null)
			c4=new PdfPCell(new Paragraph(""+tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getOrderId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		table.addCell(c1);
		table.addCell(c2);
		table.addCell(c3);
		table.addCell(c4);
		String consultingDr					=	"";
		if(tblOne.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
			if(tblOne.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null){
				consultingDr	=	tblOne.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(tblOne.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && !tblOne.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("")){
				consultingDr	=	consultingDr+" "+tblOne.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
			}
			if(tblOne.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null && !tblOne.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equalsIgnoreCase("")){
				consultingDr	=	consultingDr+" "+tblOne.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
			}
			
		}
		PdfPCell  dd1 = new PdfPCell(new Paragraph("Ref.Doctor :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  dd2 = new PdfPCell(new Paragraph());
		if(tblOne!=null && tblOne.getEpisodeDetailsTbl()!=null  )
			dd2 = new PdfPCell(new Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  dd3 = new PdfPCell(new Paragraph("Department :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  dd4 = new PdfPCell(new Paragraph("Radiology",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		table.addCell(dd1);
		table.addCell(dd2);
		table.addCell(dd3);
		table.addCell(dd4);
		
		PdfPCell  e1 = new PdfPCell(new Paragraph("Tested On:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  e2 = new PdfPCell(new Paragraph());
		if(tblOne!=null && tblOne.getRadiologyPatientAcknowledgementTbl()!=null)
			e2 = new PdfPCell(new Paragraph(""+sdf1.format(tblOne.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		PdfPCell  e3 = new PdfPCell(new Paragraph("Authorized On:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
		PdfPCell  e4 = new PdfPCell(new Paragraph(""+sdf1.format(bean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		table.addCell(e1);
		table.addCell(e2);
		table.addCell(e3);
		table.addCell(e4);
		document.add(table);
		
		document.add(new Paragraph("\n"));
		float[] hwidths={1f};
	 	PdfPTable htable = new PdfPTable(hwidths);
        htable.getDefaultCell().setBorder(0);
        htable.getDefaultCell().setBorderWidth(0f);
        htable.setWidthPercentage(100);
	        
		Paragraph pForm11			=	new Paragraph();
		float[] widthgsEditor={1f};
		PdfPTable tableEditor = new PdfPTable(widthgsEditor);
		tableEditor.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		tableEditor.setWidthPercentage(100);
		
		pForm11.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm11);
		if(resValue!=null) {
			String[] resArrayValues = resValue.split("(?=\\d\\.)|(\\r?\\n|\\n)");
			 
			for(String resVal:resArrayValues) {				
				resVal+="\n";
				PdfPCell n2  =	new PdfPCell( new Paragraph(resVal,FontFactory.getFont("Calibri",10,Font.NORMAL,Color.BLACK)));
				n2.disableBorderSide(Rectangle.BOX);
				tableEditor.addCell(n2);
			}			
		}
		
		
		
		
		PdfPCell p12Editor	=	new PdfPCell(tableEditor);
		p12Editor.setPaddingTop(5);
		p12Editor.setBorderWidth(0f);
		htable.addCell(p12Editor);
		
		document.add(htable);
		document.add(new Paragraph("\n"));
		
		PdfPTable table1 = new PdfPTable(widths1);
		table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1.setWidthPercentage(100);
		if (authori != null
				&& authori.length > 0) {
			Image qrimg = Image
					.getInstance(authori);
			qrimg.scaleToFit(80, 70);
			qrimg.setAlignment(Image.ALIGN_RIGHT);
			PdfPCell n11HHImg = new PdfPCell();
			n11HHImg.setBorder(PdfPCell.NO_BORDER);
			n11HHImg.setFixedHeight(85f);
			n11HHImg.addElement(qrimg);
			n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			table1.addCell(n11HHImg);
		} else {
			table1.addCell("");
		}
		
		document.add(table1);
		
		Paragraph pForm1112			=	new Paragraph();
		pForm1112			=	new Paragraph("Typed By :"+bean.getGeneratedBy() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm1112.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm1112);
		
		Date pDate     =  new Date();
		Paragraph pForm11122			=	new Paragraph();
		pForm11122			=	new Paragraph("Printed on:"+sdf1.format(pDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm11122.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm11122);
		
		Paragraph pForm11123		=	new Paragraph();
		pForm11123			=	new Paragraph("Authorised Signature" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		pForm11123.setAlignment(Paragraph.ALIGN_RIGHT);
		document.add(pForm11123);
		
		Paragraph pForm111			=	new Paragraph();
		if(bean!=null && bean.getGeneratedBy()!=null)
			pForm111			=	new Paragraph(""+bean.getGeneratedBy() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm111.setAlignment(Paragraph.ALIGN_RIGHT);
		document.add(pForm111);
		
		Paragraph pForm1111			=	new Paragraph();
		if(bean!=null && bean.getFinalComment()!=null)
			pForm1111			=	new Paragraph("Comments :"+bean.getFinalComment() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		pForm1111.setAlignment(Paragraph.ALIGN_LEFT);
		document.add(pForm1111);
		
		document.close();
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("SUCCESS");
	}	
		//Added by Vittal For BMW
	public ActionForward saveBagCategoryMapping(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	    MasterLocationTbl mlt = null;
	    BagCategoryMappingTbl header = null;
	    BagCategoryMappingItemTbl item = null;
	    TokenProcessor tp = TokenProcessor.getInstance();
	    boolean flagHeader = false;
	    boolean itemflag = false;
	    try {
	        HttpSession session = request.getSession(false);
	        UserProfilesTbl user = (UserProfilesTbl) session.getAttribute("LoginDetails");
	        String genBy = user.getUserName() + "-";
	        if (tp.isTokenValid(request, true)) {
	            // Check if a BagCategoryMappingTbl with the same color already exists
	            String locationId = "";
	            if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getMasterTitleTbl() != null) {
	                genBy = genBy + user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
	            }
	            if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getFirstName() != null) {
	                genBy = genBy + " " + user.getEmpDetailsTbl().getFirstName();
	            }
	            if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getMiddleName() != null) {
	                genBy = genBy + " " + user.getEmpDetailsTbl().getMiddleName();
	            }
	            if (user.getEmpDetailsTbl() != null && user.getEmpDetailsTbl().getLastName() != null) {
	                genBy = genBy + " " + user.getEmpDetailsTbl().getLastName();
	            }
	            if (user.getMasterLocationTbl() != null && user.getMasterLocationTbl().getLocationId() != null) {
	                locationId = user.getMasterLocationTbl().getLocationId().toString();
	            }
	            
	            long serverTime = System.currentTimeMillis(); // Get current server time.
	            Date date = new Date(serverTime);
	            
	            // Check if BagCategoryMappingTbl already exists based on the color code
	            String colorCode = request.getParameter("bcc");
	            header = (BagCategoryMappingTbl) util.getObjectWithTwoConditions("BagCategoryMappingTbl", "bagColorCode", colorCode, "", "");
	            
	            if (header == null) {
	                // If header is null, create a new BagCategoryMappingTbl
	                header = new BagCategoryMappingTbl();
	                if (colorCode != null && !colorCode.equals("")) {
	                    header.setBagColorCode(colorCode);
	                }
	                if (request.getParameter("Weight") != null && !request.getParameter("Weight").equals("")) {
	                    header.setWasteQty(request.getParameter("Weight"));
	                }
	                mlt = new MasterLocationTbl();
	                mlt.setLocationId(Integer.parseInt(locationId));
	                header.setMasterLocationTbl(mlt);
	                header.setGeneratedBy(genBy);
	                header.setGeneratedDate(date);
	                header.setGeneratedTime(date);
	                
	                flagHeader = util.save(header);
	            } else {
	                // If header exists, use the existing one
	                flagHeader = true;
	            }
	            if (flagHeader) {
	                int tblenth = Integer.parseInt(request.getParameter("fileTableLength"));
	                for (int i = 0; i < tblenth; i++) {
	                    item = new BagCategoryMappingItemTbl();
	                    if (request.getParameter("bcc" + i) != null && !request.getParameter("bcc" + i).equals("")) {
	                        item.setBagColorCode(request.getParameter("bcc" + i));
	                    } else {
	                        item.setBagColorCode("");
	                    }
	                    if (request.getParameter("Weight" + i) != null && !request.getParameter("Weight" + i).equals("")) {
	                        item.setWasteQty(request.getParameter("Weight" + i));
	                    } else {
	                        item.setWasteQty("");
	                    }
	                    item.setBagCategoryMappingTbl(header);
	                    itemflag = util.save(item);
	                }

	                if (flagHeader && itemflag) {
	                    request.setAttribute("status", "Saved Successfully");
	                } else {
	                    request.setAttribute("status", "Failed to save");
	                }
	            }
	        }
	    } catch (Exception e) {
	        util.printStackTraceMessage(e);
	        log.error(e);
	    }
	    return mapping.findForward("success");
	}

public ActionForward searchBagCategoryMapping(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		//BagCategoryMappingTbl		 header		=	(BagCategoryMappingTbl)form;
	
		ArrayList roleItemlist			=	new ArrayList();
		try{
			String colorCode = request.getParameter("bcc");
			/*if(request.getParameter("bcc")!=null && !request.getParameter("bcc").equals("")){
				header.setBagColorCode(request.getParameter("bcc"));
			}*/
			
				roleItemlist	=	radioDao.searchBagCategoryMapping(colorCode);
				if(roleItemlist!=null &&  roleItemlist.size()>0){
					request.setAttribute("RoleItmes",roleItemlist);
					request.setAttribute("buttonText","update");
				}else{
					request.setAttribute("status","No Items Found");
				}
				//request.setAttribute("rolevo",header);
				//request.setAttribute("save","search");
			
			
			
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		//	log.error(e);
		}
		return mapping.findForward("success");
	}
public ActionForward updateBagCategoryMapping(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
	
	BagCategoryMappingTbl header =  null;
	BagCategoryMappingItemTbl item =  null;
	TokenProcessor tp		=	TokenProcessor.getInstance();
	boolean saveFlag=false;
	try{
	HttpSession session				=	request.getSession(false);
	UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
	String genBy					=	user.getUserName()+"-";
	//String empId = "";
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
	
	if(tp.isTokenValid(request,true)) {
		header = new BagCategoryMappingTbl();
		if(request.getParameter("bcmId")!= null && !request.getParameter("bcmId").equals("")){
			header=(BagCategoryMappingTbl)util.getObjectWithTwoConditions("BagCategoryMappingTbl", "bcmId", request.getParameter("bcmId"), "", "");
		}
		int tblenth = Integer.parseInt(request.getParameter("fileTableLength"));
		for(int i=0;i<tblenth;i++){
			if(request.getParameter("bcmItemId"+i)!=null && !request.getParameter("bcmItemId"+i).equals("")){
				
				item 	= (BagCategoryMappingItemTbl)util.getObjectWithTwoConditions("BagCategoryMappingItemTbl", "bcmItemId", request.getParameter("bcmItemId"+i), "bagCategoryMappingTbl.bcmId", request.getParameter("bcmId"));
			}
			if(item!=null && !item.equals("")){
			if(request.getParameter("bcc"+i)!=null && !request.getParameter("bcc"+i).equals("")){
				item.setBagColorCode(request.getParameter("bcc"+i));
			}else{
				item.setBagColorCode("");
			}
			if(request.getParameter("Weight"+i)!=null && !request.getParameter("Weight"+i).equals("")){
				item.setWasteQty(request.getParameter("Weight"+i));
			}else{
				item.setWasteQty("");
			}
			saveFlag			=	util.update(item);
			}else{
				item = new BagCategoryMappingItemTbl();
				if(request.getParameter("bcc"+i)!=null && !request.getParameter("bcc"+i).equals("")){
					item.setBagColorCode(request.getParameter("bcc"+i));
				}else{
					item.setBagColorCode("");
				}
				if(request.getParameter("Weight"+i)!=null && !request.getParameter("Weight"+i).equals("")){
					item.setWasteQty(request.getParameter("Weight"+i));
				}else{
					item.setWasteQty("");
				}
				item.setBagCategoryMappingTbl(header);
				saveFlag =util.save(item);
				}
			}
		
		if(saveFlag){
			request.setAttribute("status","Successfully Updated" );
		}else {
			request.setAttribute("status","Failed TO Update");
		}
	}
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("success");
}
//Added by Srikar for Assign Clinical Icons
@SuppressWarnings("rawtypes")
public ActionForward searchAssignClinicalIcons(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
	
	AssignClinicalIconsTbl		 header		=	(AssignClinicalIconsTbl)form;
	MasterRoleTbl	mrt			=	null;
	MasterDivisionTbl mdt	=	null;

	ArrayList roleItemlist			=	new ArrayList();
	try{
		mrt	=	new MasterRoleTbl();
		mdt	=	new MasterDivisionTbl();
		
		if(request.getParameter("attrId")!=null && !request.getParameter("attrId").equals("")){
			mdt = new MasterDivisionTbl();
			mdt.setDivisionId(Integer.parseInt(request.getParameter("attrId")));	
		}
		header.setMasterDivisionTbl(mdt);
		if(request.getParameter("roleId")!=null && !request.getParameter("roleId").equals("")){
			mrt = new MasterRoleTbl();
			mrt.setRoleId(Integer.parseInt(request.getParameter("roleId")));
		}
		header.setMasterRoleTbl(mrt);
		boolean flag	=	radioDao.checkAvailabilityForAssignClinicalIcons(header);
		if(!flag){
			roleItemlist	=	radioDao.searchAssignClinicalIcons(header);
			if(roleItemlist!=null &&  roleItemlist.size()>0){
				request.setAttribute("RoleItmes",roleItemlist);
				request.setAttribute("update","update");
			}else{
				request.setAttribute("status","No Items Found");
			}
			request.setAttribute("rolevo",header);
			request.setAttribute("save","search");
		}else{
			request.setAttribute("rolevo",header);
			request.setAttribute("status","No Records Found");
		}
		
		
		
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	//	log.error(e);
	}
	return mapping.findForward("success");
}
//Added by Srikar for Assign Clinical Icons
public ActionForward saveAssignClinicalIcons(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	AssignClinicalIconsTbl header = (AssignClinicalIconsTbl)form;
	boolean		itemflag			    =	false;
	try {
		
		TokenProcessor tp = TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterDivisionTbl mdt = null;
			MasterRoleTbl mrt =null;
			HttpSession session				=	request.getSession(false);
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy					=	user.getUserName()+"-";
			//String empId = "";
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
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			Date date		 				=	new Date(serverTime);
			if(request.getParameter("attrId")!=null && !request.getParameter("attrId").equals("")){
				mdt = new MasterDivisionTbl();
				mdt.setDivisionId(Integer.parseInt(request.getParameter("attrId")));	
			}
			header.setMasterDivisionTbl(mdt);
			if(request.getParameter("roleId")!=null && !request.getParameter("roleId").equals("")){
				mrt = new MasterRoleTbl();
				mrt.setRoleId(Integer.parseInt(request.getParameter("roleId")));
			}
			header.setMasterRoleTbl(mrt);
			boolean flag		= 	true;
			flag				=	radioDao.checkAvailabilityForAssignClinicalIcons(header);
			if(flag){
				//flagHeader			= 	util.save(header);
			//	if(flagHeader){
					header		=	new AssignClinicalIconsTbl();
					if(request.getParameter("attrId")!=null && !request.getParameter("attrId").equals("")){
						mdt = new MasterDivisionTbl();
						mdt.setDivisionId(Integer.parseInt(request.getParameter("attrId")));	
					}
					header.setMasterDivisionTbl(mdt);
					if(request.getParameter("roleId")!=null && !request.getParameter("roleId").equals("")){
						mrt = new MasterRoleTbl();
						mrt.setRoleId(Integer.parseInt(request.getParameter("roleId")));
					}
					header.setMasterRoleTbl(mrt);
					if(request.getParameter("opConsultantNoteId") != null && request.getParameter("opConsultantNoteId").equalsIgnoreCase("on")) {
						header.setOpConsultantNoteId((byte)1);
					}else{
						header.setOpConsultantNoteId((byte)0);
					}
					if(request.getParameter("clinicalNotesId") != null && request.getParameter("clinicalNotesId").equalsIgnoreCase("on")) {
						header.setClinicalNotesId((byte)1);
					}else{
						header.setClinicalNotesId((byte)0);
					}
					if(request.getParameter("clinicalCalculatorsId") != null && request.getParameter("clinicalCalculatorsId").equalsIgnoreCase("on")) {
						header.setClinicalCalculatorsId((byte)1);
					}else{
						header.setClinicalCalculatorsId((byte)0);
					}
					if(request.getParameter("chartsId") != null && request.getParameter("chartsId").equalsIgnoreCase("on")) {
						header.setChartsId((byte)1);
					}else{
						header.setChartsId((byte)0);
					}
					if(request.getParameter("medAdminChartId") != null && request.getParameter("medAdminChartId").equalsIgnoreCase("on")) {
						header.setMedAdminChartId((byte)1);
					}else{
						header.setMedAdminChartId((byte)0);
					}
					if(request.getParameter("orderId") != null && request.getParameter("orderId").equalsIgnoreCase("on")) {
						header.setOrderId((byte)1);
					}else{
						header.setOrderId((byte)0);
					}
					if(request.getParameter("generalInstructionId") != null && request.getParameter("generalInstructionId").equalsIgnoreCase("on")) {
						header.setGeneralInstructionId((byte)1);
					}else{
						header.setGeneralInstructionId((byte)0);
					}
					if(request.getParameter("recordDiagnosisId") != null && request.getParameter("recordDiagnosisId").equalsIgnoreCase("on")) {
						header.setRecordDiagnosisId((byte)1);
					}else{
						header.setRecordDiagnosisId((byte)0);
					}
					if(request.getParameter("recordProcedureId") != null && request.getParameter("recordProcedureId").equalsIgnoreCase("on")) {
						header.setRecordProcedureId((byte)1);
					}else{
						header.setRecordProcedureId((byte)0);
					}
					if(request.getParameter("referralSummaryId") != null && request.getParameter("referralSummaryId").equalsIgnoreCase("on")) {
						header.setReferralSummaryId((byte)1);
					}else{
						header.setReferralSummaryId((byte)0);
					}
					if(request.getParameter("uploadImagesId") != null && request.getParameter("uploadImagesId").equalsIgnoreCase("on")) {
						header.setUploadImagesId((byte)1);
					}else{
						header.setUploadImagesId((byte)0);
					}
					if(request.getParameter("bedManagementId") != null && request.getParameter("bedManagementId").equalsIgnoreCase("on")) {
						header.setBedManagementId((byte)1);
					}else{
						header.setBedManagementId((byte)0);
					}
					if(request.getParameter("allergiesId") != null && request.getParameter("allergiesId").equalsIgnoreCase("on")) {
						header.setAllergiesId((byte)1);
					}else{
						header.setAllergiesId((byte)0);
					}
					if(request.getParameter("transferPractitionerId") != null && request.getParameter("transferPractitionerId").equalsIgnoreCase("on")) {
						header.setTransferPractitionerId((byte)1);
					}else{
						header.setTransferPractitionerId((byte)0);
					}
					if(request.getParameter("radiotheraphyId") != null && request.getParameter("radiotheraphyId").equalsIgnoreCase("on")) {
						header.setRadiotheraphyId((byte)1);
					}else{
						header.setRadiotheraphyId((byte)0);
					}
					if(request.getParameter("consentFormId") != null && request.getParameter("consentFormId").equalsIgnoreCase("on")) {
						header.setConsentFormId((byte)1);
					}else{
						header.setConsentFormId((byte)0);
					}
					if(request.getParameter("TnmId") != null && request.getParameter("TnmId").equalsIgnoreCase("on")) {
						header.setTnmId((byte)1);
					}else{
						header.setTnmId((byte)0);
					}
					if(request.getParameter("DietNotesId") != null && request.getParameter("DietNotesId").equalsIgnoreCase("on")) {
						header.setDietNotesId((byte)1);
					}else{
						header.setDietNotesId((byte)0);
					}
					if(request.getParameter("tentativeId") != null && request.getParameter("tentativeId").equalsIgnoreCase("on")) {
						header.setTentativeId((byte)1);
					}else{
						header.setTentativeId((byte)0);
					}
					if(request.getParameter("attributeId") != null && request.getParameter("attributeId").equalsIgnoreCase("on")) {
						header.setAttributeId((byte)1);
					}else{
						header.setAttributeId((byte)0);
					}
					if(request.getParameter("DischargeSummaryId") != null && request.getParameter("DischargeSummaryId").equalsIgnoreCase("on")) {
						header.setDischargeSummaryId((byte)1);
					}else{
						header.setDischargeSummaryId((byte)0);
					}
					if(request.getParameter("HCNotesId") != null && request.getParameter("HCNotesId").equalsIgnoreCase("on")) {
						header.setHCNotesId((byte)1);
					}else{
						header.setHCNotesId((byte)0);
					}
					if(request.getParameter("PUReportsId") != null && request.getParameter("PUReportsId").equalsIgnoreCase("on")) {
						header.setPUReportsId((byte)1);
					}else{
						header.setPUReportsId((byte)0);
					}
					if(request.getParameter("externalPrescriptionId") != null && request.getParameter("externalPrescriptionId").equalsIgnoreCase("on")) {
						header.setExternalPrescriptionId((byte)1);
					}else{
						header.setExternalPrescriptionId((byte)0);
					}
					if(request.getParameter("opToIpTransferId") != null && request.getParameter("opToIpTransferId").equalsIgnoreCase("on")) {
						header.setOpToIpTransferId((byte)1);
					}else{
						header.setOpToIpTransferId((byte)0);
					}
					if(request.getParameter("vitalsNoteId") != null && request.getParameter("vitalsNoteId").equalsIgnoreCase("on")) {
						header.setVitalsNoteId((byte)1);
					}else{
						header.setVitalsNoteId((byte)0);
					}
					if(request.getParameter("vaccineId") != null && request.getParameter("vaccineId").equalsIgnoreCase("on")) {
						header.setVaccineId((byte)1);
					}else{
						header.setVaccineId((byte)0);
					}
					if(request.getParameter("growthChartId") != null && request.getParameter("growthChartId").equalsIgnoreCase("on")) {
						header.setGrowthChartId((byte)1);
					}else{
						header.setGrowthChartId((byte)0);
					}
					if(request.getParameter("internalAppointmentId") != null && request.getParameter("internalAppointmentId").equalsIgnoreCase("on")) {
						header.setInternalAppointmentId((byte)1);
					}else{
						header.setInternalAppointmentId((byte)0);
					}
					if(request.getParameter("vitalABDM") != null && request.getParameter("vitalABDM").equalsIgnoreCase("on")) {
						header.setVitalABDM((byte)1);
					}else{
						header.setVitalABDM((byte)0);
					}
					if(request.getParameter("ptNo") != null && request.getParameter("ptNo").equalsIgnoreCase("on")) {
						header.setPtNo((byte)1);
					}else{
						header.setPtNo((byte)0);
					}
					if(request.getParameter("investigationFormId") != null && request.getParameter("investigationFormId").equalsIgnoreCase("on")) {
						header.setInvestigationFormId((byte)1);
					}else{
						header.setInvestigationFormId((byte)0);
					}
					header.setGeneratedBy(genBy);
					header.setGeneratedDate(date);
					header.setGeneratedTime(date);
					itemflag=util.save(header);
					if(itemflag){
					request.setAttribute("status","Saved Succesfully");
				}else{
					request.setAttribute("status","Failed to assign Clinical Icons");
				}
			}else{
				request.setAttribute("status","Clinical Icons Already Assigned please update");
			}
			
		}
	} catch (Exception e) {
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("success");
}
//Added by Srikar for Assign Clinical Icons
public ActionForward updateAssignClinicalIcons(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
	
	AssignClinicalIconsTbl header =  null;
	MasterRoleTbl mrt = null;
	MasterDivisionTbl mdt	=	null;
	boolean updateflag=false;
	HttpSession session				=	request.getSession(false);
	UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
	String genBy					=	user.getUserName()+"-";
	//String empId = "";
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
	long serverTime 				=	System.currentTimeMillis(); // Get current server time.
	Date date		 				=	new Date(serverTime);
	TokenProcessor tp		=	TokenProcessor.getInstance();
	if(tp.isTokenValid(request,true)) {
		header = new AssignClinicalIconsTbl();
		if(request.getParameter("assignIconId")!= null && !request.getParameter("assignIconId").equals("")){
			header=(AssignClinicalIconsTbl)util.getObjectWithTwoConditions("AssignClinicalIconsTbl", "assignIconId", request.getParameter("assignIconId"), "", "");
		}
			mrt =	new MasterRoleTbl();
			mdt = new MasterDivisionTbl();
			if(request.getParameter("attrId")!=null && !request.getParameter("attrId").equals("")){
				mdt = new MasterDivisionTbl();
				mdt.setDivisionId(Integer.parseInt(request.getParameter("attrId")));	
			}
			header.setMasterDivisionTbl(mdt);
			if(request.getParameter("roleId")!=null && !request.getParameter("roleId").equals("")){
				mrt = new MasterRoleTbl();
				mrt.setRoleId(Integer.parseInt(request.getParameter("roleId")));
			}
			header.setMasterRoleTbl(mrt);
			if(request.getParameter("opConsultantNoteId") != null && request.getParameter("opConsultantNoteId").equalsIgnoreCase("on")) {
				header.setOpConsultantNoteId((byte)1);
			}else{
				header.setOpConsultantNoteId((byte)0);
			}
			if(request.getParameter("clinicalNotesId") != null && request.getParameter("clinicalNotesId").equalsIgnoreCase("on")) {
				header.setClinicalNotesId((byte)1);
			}else{
				header.setClinicalNotesId((byte)0);
			}
			if(request.getParameter("clinicalCalculatorsId") != null && request.getParameter("clinicalCalculatorsId").equalsIgnoreCase("on")) {
				header.setClinicalCalculatorsId((byte)1);
			}else{
				header.setClinicalCalculatorsId((byte)0);
			}
			if(request.getParameter("chartsId") != null && request.getParameter("chartsId").equalsIgnoreCase("on")) {
				header.setChartsId((byte)1);
			}else{
				header.setChartsId((byte)0);
			}
			if(request.getParameter("medAdminChartId") != null && request.getParameter("medAdminChartId").equalsIgnoreCase("on")) {
				header.setMedAdminChartId((byte)1);
			}else{
				header.setMedAdminChartId((byte)0);
			}
			if(request.getParameter("orderId") != null && request.getParameter("orderId").equalsIgnoreCase("on")) {
				header.setOrderId((byte)1);
			}else{
				header.setOrderId((byte)0);
			}
			if(request.getParameter("generalInstructionId") != null && request.getParameter("generalInstructionId").equalsIgnoreCase("on")) {
				header.setGeneralInstructionId((byte)1);
			}else{
				header.setGeneralInstructionId((byte)0);
			}
			if(request.getParameter("recordDiagnosisId") != null && request.getParameter("recordDiagnosisId").equalsIgnoreCase("on")) {
				header.setRecordDiagnosisId((byte)1);
			}else{
				header.setRecordDiagnosisId((byte)0);
			}
			if(request.getParameter("recordProcedureId") != null && request.getParameter("recordProcedureId").equalsIgnoreCase("on")) {
				header.setRecordProcedureId((byte)1);
			}else{
				header.setRecordProcedureId((byte)0);
			}
			if(request.getParameter("referralSummaryId") != null && request.getParameter("referralSummaryId").equalsIgnoreCase("on")) {
				header.setReferralSummaryId((byte)1);
			}else{
				header.setReferralSummaryId((byte)0);
			}
			if(request.getParameter("uploadImagesId") != null && request.getParameter("uploadImagesId").equalsIgnoreCase("on")) {
				header.setUploadImagesId((byte)1);
			}else{
				header.setUploadImagesId((byte)0);
			}
			if(request.getParameter("bedManagementId") != null && request.getParameter("bedManagementId").equalsIgnoreCase("on")) {
				header.setBedManagementId((byte)1);
			}else{
				header.setBedManagementId((byte)0);
			}
			if(request.getParameter("allergiesId") != null && request.getParameter("allergiesId").equalsIgnoreCase("on")) {
				header.setAllergiesId((byte)1);
			}else{
				header.setAllergiesId((byte)0);
			}
			if(request.getParameter("transferPractitionerId") != null && request.getParameter("transferPractitionerId").equalsIgnoreCase("on")) {
				header.setTransferPractitionerId((byte)1);
			}else{
				header.setTransferPractitionerId((byte)0);
			}
			if(request.getParameter("radiotheraphyId") != null && request.getParameter("radiotheraphyId").equalsIgnoreCase("on")) {
				header.setRadiotheraphyId((byte)1);
			}else{
				header.setRadiotheraphyId((byte)0);
			}
			if(request.getParameter("consentFormId") != null && request.getParameter("consentFormId").equalsIgnoreCase("on")) {
				header.setConsentFormId((byte)1);
			}else{
				header.setConsentFormId((byte)0);
			}
			if(request.getParameter("TnmId") != null && request.getParameter("TnmId").equalsIgnoreCase("on")) {
				header.setTnmId((byte)1);
			}else{
				header.setTnmId((byte)0);
			}
			if(request.getParameter("DietNotesId") != null && request.getParameter("DietNotesId").equalsIgnoreCase("on")) {
				header.setDietNotesId((byte)1);
			}else{
				header.setDietNotesId((byte)0);
			}
			if(request.getParameter("tentativeId") != null && request.getParameter("tentativeId").equalsIgnoreCase("on")) {
				header.setTentativeId((byte)1);
			}else{
				header.setTentativeId((byte)0);
			}
			if(request.getParameter("attributeId") != null && request.getParameter("attributeId").equalsIgnoreCase("on")) {
				header.setAttributeId((byte)1);
			}else{
				header.setAttributeId((byte)0);
			}
			if(request.getParameter("DischargeSummaryId") != null && request.getParameter("DischargeSummaryId").equalsIgnoreCase("on")) {
				header.setDischargeSummaryId((byte)1);
			}else{
				header.setDischargeSummaryId((byte)0);
			}
			if(request.getParameter("HCNotesId") != null && request.getParameter("HCNotesId").equalsIgnoreCase("on")) {
				header.setHCNotesId((byte)1);
			}else{
				header.setHCNotesId((byte)0);
			}
			if(request.getParameter("PUReportsId") != null && request.getParameter("PUReportsId").equalsIgnoreCase("on")) {
				header.setPUReportsId((byte)1);
			}else{
				header.setPUReportsId((byte)0);
			}
			if(request.getParameter("externalPrescriptionId") != null && request.getParameter("externalPrescriptionId").equalsIgnoreCase("on")) {
				header.setExternalPrescriptionId((byte)1);
			}else{
				header.setExternalPrescriptionId((byte)0);
			}
			if(request.getParameter("opToIpTransferId") != null && request.getParameter("opToIpTransferId").equalsIgnoreCase("on")) {
				header.setOpToIpTransferId((byte)1);
			}else{
				header.setOpToIpTransferId((byte)0);
			}
			if(request.getParameter("vitalsNoteId") != null && request.getParameter("vitalsNoteId").equalsIgnoreCase("on")) {
				header.setVitalsNoteId((byte)1);
			}else{
				header.setVitalsNoteId((byte)0);
			}
			if(request.getParameter("vaccineId") != null && request.getParameter("vaccineId").equalsIgnoreCase("on")) {
				header.setVaccineId((byte)1);
			}else{
				header.setVaccineId((byte)0);
			}
			if(request.getParameter("growthChartId") != null && request.getParameter("growthChartId").equalsIgnoreCase("on")) {
				header.setGrowthChartId((byte)1);
			}else{
				header.setGrowthChartId((byte)0);
			}
			if(request.getParameter("internalAppointmentId") != null && request.getParameter("internalAppointmentId").equalsIgnoreCase("on")) {
				header.setInternalAppointmentId((byte)1);
			}else{
				header.setInternalAppointmentId((byte)0);
			}
			if(request.getParameter("vitalABDM") != null && request.getParameter("vitalABDM").equalsIgnoreCase("on")) {
				header.setVitalABDM((byte)1);
			}else{
				header.setVitalABDM((byte)0);
			}
			if(request.getParameter("ptNo") != null && request.getParameter("ptNo").equalsIgnoreCase("on")) {
				header.setPtNo((byte)1);
			}else{
				header.setPtNo((byte)0);
			}
			if(request.getParameter("investigationFormId") != null && request.getParameter("investigationFormId").equalsIgnoreCase("on")) {
				header.setInvestigationFormId((byte)1);
			}else{
				header.setInvestigationFormId((byte)0);
			}
			header.setGeneratedBy(genBy);
			header.setGeneratedDate(date);
			header.setGeneratedTime(date);
			updateflag=util.update(header);
	
		if(updateflag){
			request.setAttribute("status","Role Assignment Successfully Updated" );
		}else {
			request.setAttribute("status","Failed TO Update");
		}
	}else{
		request.setAttribute("status","resubmit");
		return mapping.findForward("reSubmit");
	}
	return mapping.findForward("success");
 }
//End here
}