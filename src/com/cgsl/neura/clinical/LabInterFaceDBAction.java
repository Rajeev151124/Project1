package com.cgsl.neura.clinical;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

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
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BarCodeInfoVO;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.HistoPStatusTbl;
import com.cgsl.neura.bean.LabHistoSampleGenTbl;
import com.cgsl.neura.bean.LabOrganResultTbl;
import com.cgsl.neura.bean.LabResultMcCancelTbl;
import com.cgsl.neura.bean.LabResultMcTbl;
import com.cgsl.neura.bean.LabSampleMcTbl;
import com.cgsl.neura.bean.LabServiceRepeatedTestTbl;
import com.cgsl.neura.bean.MasterAntibioticsTbl;
import com.cgsl.neura.bean.MasterOrganismTbl;
import com.cgsl.neura.bean.MasterTestParametersTbl;
import com.cgsl.neura.bean.PackageGroupTestTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * Nov 26, 2014
 * @author Govindaraju V
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class LabInterFaceDBAction extends DispatchAction {
	LabInterFaceDAO dao 	= 	 new LabInterFaceDAO();
	LabInterFacePrintAction printAction = new LabInterFacePrintAction();
	Utility util 			=	 Utility.getInstance();
	SimpleDateFormat sdf	=	 new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	 new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	 new SimpleDateFormat("dd-MM-yyyy hh:mm aa");
	org.apache.log4j.Logger log		=	Logger.getLogger(LabInterFaceDBAction.class);
	

	public ActionForward insertSample(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		ArrayList<PackageGroupTestTbl> list	=	null;
		ArrayList<PackageGroupTestTbl> labList	=	null;	
		try{
			ArrayList<PackageGroupTestTbl> setlist			=	new ArrayList<PackageGroupTestTbl>();
			Hashtable  						ht		=	new Hashtable();
			int tableLength				=	0;
			String patientId		=	"";
			String orderId			=	"";
			String episodeId		=	"";
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			ArrayList<BarCodeInfoVO> barcodeList = new ArrayList<BarCodeInfoVO>();
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					setlist	=	dao.getPendingOrderList(request.getParameter("patientId"+i),request.getParameter("episodeId"+i),request.getParameter("orderId"+i),Integer.parseInt(request.getParameter("containerId"+i)));
					String barcodeID    =   "";
					if(setlist!=null && setlist.size()>0){
						barcodeID	= dao.saveCollectedSample(setlist, request.getParameter("collectionSite"+i),request.getParameter("collectionRoute"+i),request,request.getParameter("samplecollectremarks"+i));
						
					}
					if(barcodeID!=null && !barcodeID.equalsIgnoreCase("")){
						request.setAttribute("status","Sample Collected Successfully");
						BarCodeInfoVO bar	=	new BarCodeInfoVO();
						bar.setPatientId(request.getParameter("patientId"+i));
						bar.setEpisodId(request.getParameter("episodeId"+i));
						bar.setContainerName(request.getParameter("conName"+i));
						bar.setBarCodeId(barcodeID);//String
						
						bar.setOrderId(request.getParameter("orderId"+i));
						barcodeList.add(bar);
					}else {
						request.setAttribute("status","Sample Collected sucessfully ");
					}
				}
				request.setAttribute("barcodeList", barcodeList);
				patientId	=	request.getParameter("patientId"+i);
				episodeId	=	request.getParameter("episodeId"+i);
				orderId	=	request.getParameter("orderId"+i);
			}
			list	=	dao.getPendingOrderList(episodeId,patientId,orderId);
			if(list!=null && list.size()>0){
				for (PackageGroupTestTbl pgtt : list) {
					if(pgtt.getMasterContainerTypeTbl()!=null){
						if(ht.containsKey(pgtt.getMasterContainerTypeTbl().getContainerTypeId())){
						} else {
							ht.put(pgtt.getMasterContainerTypeTbl().getContainerTypeId(),pgtt);
						}
					}
				}
			
			}
			if(ht!=null && ht.size()>0){
					labList		= new ArrayList<PackageGroupTestTbl>(ht.values());		
			}
			try{ //here we need try dont delete 
				ArrayList<EpisodeServiceRenderedTbl> detailedList	=	dao.getDetailedList(episodeId,patientId,orderId);
				request.setAttribute("detailedList", detailedList);
				
				 
			}catch(Exception e){
				e.printStackTrace();
				log.error(e);
			}
			request.setAttribute("labList", labList);
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
			
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To Search Sample Collection
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward searchSample(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<LabSampleMcTbl> list	=	new ArrayList<LabSampleMcTbl>();
		String patientID		=	request.getParameter("patientId");
		String episodeID			=	request.getParameter("episodeId");
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSample(patientID, episodeID, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			
			for(LabSampleMcTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl().getFirstName()!=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				if(ed.getEpisodeDetailsTbl()!= null && ed.getEpisodeDetailsTbl().getEpisodeId()!=null){
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// ServiceName 
				if(ed.getEpisodeServiceRenderedTbl()!= null && ed.getEpisodeServiceRenderedTbl().getServiceAlias()!=null) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getServiceAlias()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Deptname 
				if(ed.getEpisodeServiceRenderedTbl()!= null && ed.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl()!=null ) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// order 
				if(ed.getOrderID() != null) {
					row.add(new JsonPrimitive(ed.getOrderID()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// barcode 
				if(ed.getBarcodeID()!= null ) {
					row.add(new JsonPrimitive(ed.getBarcodeID()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// userName 
				if(ed.getEpisodeServiceRenderedTbl()!= null && ed.getEpisodeServiceRenderedTbl().getGeneratedBy()!=null) {
					row.add(new JsonPrimitive(ed.getEpisodeServiceRenderedTbl().getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchAcknowledge(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<LabSampleMcTbl> samplelabList	=	new ArrayList<LabSampleMcTbl>();
			String patID	=	"";
			Date	 fDate	=	null;
			Date 	tDate	=	null;
			String deptID	=	"";
			String serviceId = "";
			String serviceName = "";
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
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				serviceId		=	request.getParameter("serviceId");
			}
			if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
				serviceName		=	request.getParameter("serviceName");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
			}
			samplelabList	=	dao.searchAcknowkedge(patID, fDate, tDate, deptID,serviceId,status);
			if(samplelabList!=null && samplelabList.size()>0){
				request.setAttribute("labSampList", samplelabList);
			}else{
				request.setAttribute("status","No Records Found");
			}
			
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("labserviceName", serviceName);
			request.setAttribute("labserviceID", serviceId);
			request.setAttribute("statusType", request.getParameter("status"));
			request.setAttribute("Acknowledge","Acknowledge");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
		
	public ActionForward saveAknowledge(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		boolean saveAckflag	=	false;
		
		String patID	=	"";
		Date	 fDate	=	null;
		Date 	tDate	=	null;
		String deptID	=	"";
		String serviceId = "";
		String serviceName = "";
		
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
		if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
			serviceId		=	request.getParameter("serviceId");
		}
		if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
			serviceName		=	request.getParameter("serviceName");
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
		}
		
		
		try{
			int tableLength	=	0;
			String uniquenum = "";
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
					String UniqueNumberh="";
					if(request.getParameter("acknowledgementID"+i)!=null && request.getParameter("acknowledgementID"+i).equalsIgnoreCase("Acknowledge")){
						if(request.getParameter("UniqueNumberh"+i)!=null && !request.getParameter("UniqueNumberh"+i).equals("")) {
							UniqueNumberh=request.getParameter("UniqueNumberh"+i);
						}
						saveAckflag	=	dao.updateAckSample(request.getParameter("patientId"+i), request.getParameter("episodeId"+i), request.getParameter("orderId"+i), request.getParameter("serviceRenderedID"+i),request.getParameter("outSouuce"+i),request.getParameter("vendorID"+i),genBy,UniqueNumberh);
					}
					if(saveAckflag){
						dao.updateEpisodeServiceRendered(request.getParameter("patientId"+i), request.getParameter("episodeId"+i), request.getParameter("orderId"+i), request.getParameter("serviceRenderedID"+i));
					}
				}
			}
			if(saveAckflag){
				request.setAttribute("status","Acknowledgement Done Successfully");
			}else{
				request.setAttribute("status","Waiting State");
			}
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("labserviceName", serviceName);
			request.setAttribute("labserviceID", serviceId);
			request.setAttribute("statusType", request.getParameter("status"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	//Lab Aknowledgement Rejection --By vijay kumar M 
	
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
						saveRejflag	=	dao.updateRejAckSample(request.getParameter("patientId"+i), request.getParameter("episodeId"+i), request.getParameter("orderId"+i), request.getParameter("serviceRenderedID"+i),request.getParameter("outSouuce"+i),request.getParameter("vendorID"+i),genBy,request.getParameter("rejectionID"+i));
					}
					if(saveRejflag){
						dao.updateEpisodeServiceRenderedForRej(request.getParameter("patientId"+i), request.getParameter("episodeId"+i), request.getParameter("orderId"+i), request.getParameter("serviceRenderedID"+i));
					}
				}
			}
			if(saveRejflag){
				request.setAttribute("status","Sample Rejected Successfully");
			}else{
				request.setAttribute("status","Waiting State");
			}
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("statusType", request.getParameter("status"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	// Lab Result Entry
	
	public ActionForward searchLabResult(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			ArrayList<LabResultMcTbl> ackList			=	new ArrayList<LabResultMcTbl>();
			String patID	=	"";
			Date	 fDate	=	null;
			Date 	tDate	=	null;
			String deptID	   = "";
			String serviceId   = "";
			String serviceName = "";
			String status	   = "";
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
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				serviceId		=	request.getParameter("serviceId");
			}
			if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
				serviceName		=	request.getParameter("serviceName");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
			}
			
			if(!status.equals("")){
				if(status.equals("Acknowledged")){
					ackList	=	dao.searchAcknowkedgeResult(patID, fDate, tDate, deptID, serviceId, status);
					if(ackList != null && ackList.size()>0) {
						request.setAttribute("resultRecord",status);
					}
					resultlabList	=	ackList;
					
				}else if(status.equals("ResultEntered")){
					resultlabList	=	dao.searchLabResult(patID, fDate, tDate, deptID, serviceId, status);
					
				}else if(status.equals("ResultAuthorized")){
					resultlabList	=	dao.searchLabResultAuthView(patID, fDate, tDate, deptID, serviceId, status);
					
				}else if(status.equals("ResultVerified")){
					resultlabList	=	dao.searchLabResultVerified(patID, fDate, tDate, deptID, serviceId, status);
					
				}
			}
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabList", resultlabList);
			}else{
				request.setAttribute("status","No Records Found");
			}
			
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("labserviceName", serviceName);
			request.setAttribute("labserviceID", serviceId);
			request.setAttribute("statusType", request.getParameter("status"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		String testDept	=	"";
		try{
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			ArrayList<LabResultMcTbl> interprettedlabList	=	null;
			ArrayList<LabResultMcTbl> ackList			=	new ArrayList<LabResultMcTbl>();
			String patID	=	"";
			String epiID	=	"";
			String orderID	=	"";
			String serRenID	=	"";
			String status	=	"";
		
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patID		=	request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				epiID		=	request.getParameter("episodeId");
			}
			if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
				orderID		=	request.getParameter("orderId");
			}
			if(request.getParameter("serviceRenId")!=null && !request.getParameter("serviceRenId").equals("")){
				serRenID		=	request.getParameter("serviceRenId");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
				request.setAttribute("finalStatus", status);
			}
			if(request.getParameter("testDepartment")!=null && !request.getParameter("testDepartment").equals("")){
				testDept	=	request.getParameter("testDepartment");
			}
			if(!status.equals("")){
				if(!testDept.equals("") && testDept.equals("1226")){ //For Microbiology Department 1226
					if(status.equals("Acknowledged")){
						ackList	=	dao.searchOfflieResultMicro(patID, epiID, orderID, serRenID,testDept);
						/*if(ackList != null && ackList.size()>0) {
							request.setAttribute("resultRecord",status);
							
						}*/
						
						resultlabList	=	ackList;
						for(LabResultMcTbl obj : ackList){
							if((obj.getResult()!=null && !obj.getResult().equals(""))|| (obj.getOrganAntiResultList()!=null && obj.getOrganAntiResultList().size()>0)){
								
							}else{
								request.setAttribute("resStatus",null);
								break;
							}
						}
						
					}else if(status.equals("Result Authorized")){
						request.setAttribute("authDisp",status);
						resultlabList	=	dao.searchsavedLabResultAuthDispMicro(patID, epiID, orderID, serRenID,testDept);
						interprettedlabList =	new ArrayList<LabResultMcTbl>();
						interprettedlabList =resultlabList;
						
					}else{ 
						resultlabList	=	dao.searchsavedLabResultMicro(patID, epiID, orderID, serRenID,testDept);
						interprettedlabList =	new ArrayList<LabResultMcTbl>();
						interprettedlabList = resultlabList;
						
					}
				}else{ //For Normal Department Service
					if(status.equals("Acknowledged")){
						ackList	=	dao.searchOfflieResult(patID, epiID, orderID, serRenID,testDept);
						/*if(ackList != null && ackList.size()>0) {
							request.setAttribute("resultRecord",status);
							
						}
						*/
						resultlabList	=	ackList;
						for(LabResultMcTbl obj : ackList){
							if(obj.getResult()!=null && !obj.getResult().equals("")){
								
							}else{
								request.setAttribute("resStatus",null);
								break;
							}
						}
						
					}else if(status.equals("Result Authorized")){
						request.setAttribute("authDisp",status);
						resultlabList	=	dao.searchsavedLabResultAuthDisp(patID, epiID, orderID, serRenID,testDept);
						interprettedlabList =	new ArrayList<LabResultMcTbl>();
						interprettedlabList = resultlabList;
						
					}else{ 
						resultlabList	=	dao.searchsavedLabResult(patID, epiID, orderID, serRenID,testDept);
						interprettedlabList =	new ArrayList<LabResultMcTbl>();
						interprettedlabList = resultlabList;
						
					}
				}
			}
		
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabList", resultlabList);
				request.setAttribute("interprettedlabList", interprettedlabList);
				request.setAttribute("serviceRenId", serRenID);
			}else{
				request.setAttribute("status","No Records Found");
			}
			EpisodeDetailsTbl epBean	=	(EpisodeDetailsTbl) util.getObjectWithTwoConditions("EpisodeDetailsTbl", "patientDetailsTbl", patID, "episodeId", epiID);
			
			request.setAttribute("resultlabList",resultlabList);
			request.setAttribute("interprettedlabList", interprettedlabList);
			request.setAttribute("epBean",epBean);
			if(!testDept.equals("") && testDept.equals("1226")){
				
				return mapping.findForward("successMicro");
				
			}if(!testDept.equals("") && testDept.equals("1222")){//Histtopathology
				
				LabResultMcTbl lrmc = resultlabList.get(0);
				if(lrmc.getHistoPStatus() != null && !lrmc.getHistoPStatus().equalsIgnoreCase("Report for Typing")){
				  request.setAttribute("status","Sample Current Status is : "+lrmc.getHistoPStatus());
				}
				return mapping.findForward("successHisto");
			}
			
		}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			if(!testDept.equals("") && testDept.equals("1226")){
				
				return mapping.findForward("successMicro");
			}if(!testDept.equals("") && testDept.equals("1222")){//Histtopathology
				
				return mapping.findForward("successHisto");
			}
		}
		return mapping.findForward("savesuccess");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward saveResult(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		try{
			boolean saveflag	=	false;
			int tableLength	=	0;
			String patientId 	=	"";
			String EpisodeId	=	"";
			String orderId		=	"";
			long SampleId		= 0l;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			for (int i = 1; i <= tableLength; i++) {
				boolean check = true;
				LabResultMcTbl reLab	=	null;
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					if(request.getParameter("resultId"+i)!=null && !request.getParameter("resultId"+i).equals("")){ //from machine updation thing 
						
						LabResultMcTbl result	=	(LabResultMcTbl)util.getObject("LabResultMcTbl", "resultId", "", 0, Long.parseLong(request.getParameter("resultId"+i)));
						if(result!=null){
							result.setManualResult(request.getParameter("manualresult"+i));
							result.setPrefixType(request.getParameter("prefixtype1"+i));
							result.setDeAuthorization(0l);
							result.setCancelResult("0");
							if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
								result.setComments(request.getParameter("comments"));
							}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
								result.setRemarks(request.getParameter("remarks"));
							}else {
								result.setRemarks("");
							}
							if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
								result.setSpecimen(request.getParameter("specimen"));
							}
							if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
								result.setImpression(request.getParameter("impression"));
							}
							if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
								result.setSampleStatus(request.getParameter("sampleStatus"));
							}
							
							HttpSession userSession	=	request.getSession(false);
							UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
							String user22             =   user1.getUserName()+"-";
							String genBy				=	user22;
							if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
								genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
							}
							if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
								genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
							}
							if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
								genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
							}
							if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
								genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
							}
							if(userSession.getAttribute("LoginDetails") != null){
								UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
								result.setUserProfilesTblByUserGeneratedBy(user);
							}
							if(request.getParameter("recordStatus")!=null && request.getParameter("recordStatus").equals("1")){
								result.setIsRecord("1");
								result.setRecordedBy(genBy.substring(user22.length()));	
							}else {								
								result.setIsRecord("0");								
							}							
	     					saveflag	=	util.update(result);
							if(saveflag){
								request.setAttribute("status","Result Saved/Updated Successfully");
							}else {
								request.setAttribute("status","Failed To Saved/Updated Successfully");
							}
						}
						
					}else { //off line
							if(request.getParameter("serviceRenId")!=null && !request.getParameter("serviceRenId").equals("") && i==1){
								synchronized (this) {
						    	    check = dao.checkResult(request.getParameter("serviceRenId"));
						    	   
						    	    if(check){
						    	    	request.setAttribute("status","Result Already Saved For This Patient..Please check once");
						    	    	break;
						    	    }else{	
						    	    	reLab	=	new LabResultMcTbl();	
										if(request.getParameter("sampleId"+i)!=null && !request.getParameter("sampleId"+i).equals("")){
											LabSampleMcTbl sampleBean	=	(LabSampleMcTbl) util.getObject("LabSampleMcTbl", "sampleId", "", 0,Long.parseLong(request.getParameter("sampleId"+i)));
											if(sampleBean!=null){	
												LabResultMcTbl beanEpisode	=	(LabResultMcTbl) util.getObject("LabResultMcTbl", "labSampleMcTbl.sampleId", request.getParameter("sampleId"+i), 0,0l);
										    	    if(beanEpisode!=null){
										    	    	patientId=	beanEpisode.getPatientDetailsTbl().getPatientId();
										    	    	EpisodeId=	beanEpisode.getEpisodeDetailsTbl().getEpisodeId();
										    	    	orderId  =beanEpisode.getOrderId();
										    	    	SampleId = beanEpisode.getLabSampleMcTbl().getSampleId();
										    	    	
										    	    }
												if(sampleBean.getPatientDetailsTbl().getPatientId().equals(patientId) && sampleBean.getEpisodeDetailsTbl().getEpisodeId().equals(EpisodeId) && sampleBean.getOrderID().equals(orderId) && sampleBean.getSampleId().equals(SampleId)  ){
													request.setAttribute("status","Lab Results have already been saved for this order.");
												}else{
													reLab.setLabSampleMcTbl(sampleBean);
													reLab.setPatientDetailsTbl(sampleBean.getPatientDetailsTbl());
													reLab.setEpisodeDetailsTbl(sampleBean.getEpisodeDetailsTbl());
													reLab.setEpisodeServiceRenderedTbl(sampleBean.getEpisodeServiceRenderedTbl());
													reLab.setOrderId(sampleBean.getOrderID());
													reLab.setBarcodeId(sampleBean.getBarcodeID());
													reLab.setMsMatServiceHeaderSpTblByMaterialPanelSpId(sampleBean.getMsMatServiceHeaderSpTblPanel());
													reLab.setMsMatServiceHeaderSpTblByMatTestGroupSpId(sampleBean.getMsMatServiceHeaderSpTblGroup());
													reLab.setMasterTestTbl(sampleBean.getMasterTestTbl());
													reLab.setMasterTestParametersTbl(sampleBean.getMasterTestParametersTbl());
													reLab.setRank(sampleBean.getRank());
													reLab.setCancelResult("0");
													
													if(request.getParameter("machineResult"+i)!=null && !request.getParameter("machineResult"+i).equals("")){
														reLab.setResult(request.getParameter("machineResult"+i));
													}
													if(request.getParameter("manualresult"+i)!=null && !request.getParameter("manualresult"+i).equals("")){
														reLab.setManualResult(request.getParameter("manualresult"+i));
													}
													
													if(request.getParameter("prefixtype1"+i)!=null && !request.getParameter("prefixtype1"+i).equals("")){
														reLab.setPrefixType(request.getParameter("prefixtype1"+i));
													}
													if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
														reLab.setComments(request.getParameter("comments"));
													}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
														reLab.setRemarks(request.getParameter("remarks"));
													}
													if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
														reLab.setSpecimen(request.getParameter("specimen"));
													}
													if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
														reLab.setImpression(request.getParameter("impression"));
													}
													if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
														reLab.setSampleStatus(request.getParameter("sampleStatus"));
													}
												
													HttpSession userSession	=	request.getSession(false);
													UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
													String user22             =   user1.getUserName()+"-";
													String genBy				=	user22;
													if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
														genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
													}
													if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
														genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
													}
													if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
														genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
													}
													if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
														genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
													}
													if(userSession.getAttribute("LoginDetails") != null){
														UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
														reLab.setUserProfilesTblByUserGeneratedBy(user);
													}
													if(request.getParameter("recordStatus")!=null && request.getParameter("recordStatus").equals("1")){
														
														reLab.setIsRecord("1");
														reLab.setRecordedBy(genBy.substring(user22.length()));	
													}else {								
														reLab.setIsRecord("0");
														
													}
													reLab.setGeneratedBy(genBy);
													Date date				=	new Date();
													Calendar cal 			= 	Calendar.getInstance();
													reLab.setGeneratedDate(date);
													reLab.setGeneratedTime(cal.getTime());
													
													reLab.setAuthorization(0l);
													reLab.setDeAuthorization(0l);
													reLab.setOnHold(0l);
													reLab.setReVerification(0l);
													reLab.setIsImageLoaded(0l);
													reLab.setIsSensitiveResult(0l);
													saveflag	=	dao.save(reLab);
													
													if(saveflag){
														request.setAttribute("status","Result Saved/Updated Successfully");
													}else {
														request.setAttribute("status","Failed To Saved/Updated Successfully");
													}
													
													
												}
													
												
											}
										}
						    	    }
							   }   
						    }
						    if(check){
								reLab	=	new LabResultMcTbl();
								
								if(request.getParameter("sampleId"+i)!=null && !request.getParameter("sampleId"+i).equals("")){
									LabSampleMcTbl sampleBean	=	(LabSampleMcTbl) util.getObject("LabSampleMcTbl", "sampleId", "", 0,Long.parseLong(request.getParameter("sampleId"+i)));
									if(sampleBean!=null){
										if(sampleBean.getPatientDetailsTbl().equals(patientId) && sampleBean.getEpisodeDetailsTbl().equals(EpisodeId) && sampleBean.getOrderID().equals(orderId) && sampleBean.getSampleId().equals(SampleId)){
											request.setAttribute("status","Lab Results have already been saved for this order.");
										}else{
										
										reLab.setLabSampleMcTbl(sampleBean);
										reLab.setPatientDetailsTbl(sampleBean.getPatientDetailsTbl());
										reLab.setEpisodeDetailsTbl(sampleBean.getEpisodeDetailsTbl());
										reLab.setEpisodeServiceRenderedTbl(sampleBean.getEpisodeServiceRenderedTbl());
										reLab.setOrderId(sampleBean.getOrderID());
										reLab.setBarcodeId(sampleBean.getBarcodeID());
										reLab.setMsMatServiceHeaderSpTblByMaterialPanelSpId(sampleBean.getMsMatServiceHeaderSpTblPanel());
										reLab.setMsMatServiceHeaderSpTblByMatTestGroupSpId(sampleBean.getMsMatServiceHeaderSpTblGroup());
										reLab.setMasterTestTbl(sampleBean.getMasterTestTbl());
										reLab.setMasterTestParametersTbl(sampleBean.getMasterTestParametersTbl());
										reLab.setRank(sampleBean.getRank());
										reLab.setCancelResult("0");
										if(request.getParameter("machineResult"+i)!=null && !request.getParameter("machineResult"+i).equals("")){
											reLab.setResult(request.getParameter("machineResult"+i));
										}
										if(request.getParameter("manualresult"+i)!=null && !request.getParameter("manualresult"+i).equals("")){
											reLab.setManualResult(request.getParameter("manualresult"+i));
										}
										
										if(request.getParameter("prefixtype1"+i)!=null && !request.getParameter("prefixtype1"+i).equals("")){
											reLab.setPrefixType(request.getParameter("prefixtype1"+i));
										}
										if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
											reLab.setComments(request.getParameter("comments"));
										}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
											reLab.setRemarks(request.getParameter("remarks"));
										}
										if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
											reLab.setSpecimen(request.getParameter("specimen"));
										}
										if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
											reLab.setImpression(request.getParameter("impression"));
										}
										if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
											reLab.setSampleStatus(request.getParameter("sampleStatus"));
										}
										
										HttpSession userSession	=	request.getSession(false);
										UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
										String user22             =   user1.getUserName()+"-";
										String genBy				=	user22;
										if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
											genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
										}
										if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
											genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
										}
										if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
											genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
										}
										if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
											genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
										}
										if(userSession.getAttribute("LoginDetails") != null){
											UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
											reLab.setUserProfilesTblByUserGeneratedBy(user);
										}
										if(request.getParameter("recordStatus")!=null && request.getParameter("recordStatus").equals("1")){
											reLab.setIsRecord("1");
											reLab.setRecordedBy(genBy.substring(user22.length()));	
										}else {								
											reLab.setIsRecord("0");											
										}
										reLab.setGeneratedBy(genBy);
										Date date				=	new Date();
										Calendar cal 			= 	Calendar.getInstance();
										reLab.setGeneratedDate(date);
										reLab.setGeneratedTime(cal.getTime());
										
										reLab.setAuthorization(0l);
										reLab.setDeAuthorization(0l);
										reLab.setOnHold(0l);
										reLab.setReVerification(0l);
										reLab.setIsImageLoaded(0l);
										reLab.setIsSensitiveResult(0l);
										saveflag	=	dao.save(reLab);
										if(saveflag){
											request.setAttribute("status","Result Saved/Updated Successfully ");
										}else {
											request.setAttribute("status","Failed To Saved/Updated Successfully");
										}
										
										
									}
								}
							}
								
						}
				    }
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("savesuccess");
	}
	
	//lab authorisation
	
	public ActionForward searchLabAuth(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String patID	=	"";
			Date	 fDate	=	null;
			Date 	tDate	=	null;
			String deptID	=	"";
			String serviceId = "";
			String serviceName = "";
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
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				serviceId		=	request.getParameter("serviceId");
			}
			if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
				serviceName		=	request.getParameter("serviceName");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
				
			}
			if(!status.equals("")){
					resultlabList	=	dao.searchResultAuth(patID, fDate, tDate, deptID, serviceId, status, user);
					
			}
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabList", resultlabList);
			}else{
				request.setAttribute("status","No Records Found");
			}
			
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("labserviceName", serviceName);
			request.setAttribute("labserviceID", serviceId);
			request.setAttribute("statusType", request.getParameter("status"));
			request.setAttribute("AUTH","AUTH");
		}catch(Exception e){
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
	 * @return list
	 * @throws Exception
	 */
	public ActionForward saveAuthorize(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		LabResultMcTbl result	=	null;
		try{
			boolean saveflag	=	false;
			boolean authflag	= false;
			boolean isPrintIssued	=	false;
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					Long auth	=	0l;
					Long deatuth=   0l;
					String finalComment	=	"";
					String finalRemarks = "";
					String sampleStatus = "";
					String username		=	"";					
					UserProfilesTbl user	=	null;
					HttpSession userSession	=	request.getSession(false);
					if(request.getParameter("resultId"+i)!=null && !request.getParameter("resultId"+i).equals("")){
						String prefixType	=	"";
						if(request.getParameter("authorizeId"+i)!=null){
							if(request.getParameter("authorizeId"+i).equalsIgnoreCase("Authorize")){
								auth	=	1l;
								authflag = true;
							}else {
								deatuth	=	1l;
							}
						}
						if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
							finalComment	=	request.getParameter("comments");
						}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
							finalRemarks	=	request.getParameter("remarks");
						}if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
							   sampleStatus = request.getParameter("sampleStatus");
						}
						if(request.getParameter("authorizedBy"+i)!=null && !request.getParameter("authorizedBy"+i).equals("")){
							username	=	request.getParameter("authorizedBy"+i);
						}else{
							if(userSession.getAttribute("LoginUser") != null) {
								username			=	userSession.getAttribute("LoginUser").toString();
							}
							if(userSession.getAttribute("LoginDetails") != null) {
								user=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
							}
						}
						if(request.getParameter("prefixtype"+i)!=null && !request.getParameter("prefixtype"+i).equals("")){
							prefixType	=	request.getParameter("prefixtype"+i);
						}
					    result	=	(LabResultMcTbl)util.getObject("LabResultMcTbl", "resultId", "", 0, Long.parseLong(request.getParameter("resultId"+i)));
						result.setAuthorization(auth);
						result.setDeAuthorization(deatuth);
						result.setFinalComments(finalComment);
						result.setUserProfilesTblByUserAuthorizedBy(user);
						result.setAuthorizedBy(username);
						result.setAuthorizedDate(new Date(System.currentTimeMillis()));
						result.setPrefixType(prefixType);
						result.setSampleStatus(sampleStatus);
						result.setFinalRemarks(finalRemarks);
						if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
							result.setSpecimen(request.getParameter("specimen"));
						}
						if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
							result.setImpression(request.getParameter("impression"));
						}
						if(request.getParameter("manualresult"+i)!=null && !request.getParameter("manualresult"+i).equals("")){
							result.setManualResult(request.getParameter("manualresult"+i));
						}
						if(result.getPrintCount()==null || result.getPrintCount() <= 0) {
						saveflag	=    util.update(result);
						isPrintIssued = false;
						}else if(result.getPrintCount()!=null && result.getPrintCount() > 0)
							isPrintIssued = true;
					}//
				}else {
					request.setAttribute("status","Please Select Atleast One ");
				}
			}
			if(saveflag){
				String message="",mobile="",patName="";
				if(result!=null && result.getPatientDetailsTbl()!=null) {
					patName= util.getPatientName2(result.getPatientDetailsTbl());
					if(result.getPatientDetailsTbl().getMobile()!=null) {
						mobile =result.getPatientDetailsTbl().getMobile();
					}
				}
				
			  
				request.setAttribute("status","Lab Result Authorized/De-Authorized Successfully");
				
				ArrayList list = new ArrayList();
				Object[]  obj	=	 new Object[5];
				if(result!=null && !result.equals("")){
					 
					obj[0] = result.getPatientDetailsTbl().getPatientId();
					obj[1] = result.getEpisodeDetailsTbl().getEpisodeId();
					obj[2] = result.getOrderId();
					obj[3] = result.getEpisodeServiceRenderedTbl().getServiceRenderedId();
					obj[4] = "PATIENT";
				}
				list.add(obj);
				  if(authflag) {
					  message="Dear "+patName+", your lab report for the test done on "+sdf2.format(result.getAuthorizedDate())+" is now available on HMIS mobile application - Crane Global Solutions Limited. -CGSL";
						util.smsMethod(mobile, message);
					printAction.getLabPrintServerReportsSave(list, obj[0].toString(), obj[1].toString(), obj[2].toString(), result.getBarcodeId(), obj[3].toString(),"", request, response,"withoutLogo",result);
				  }
			}else {
				request.setAttribute("status","Failed To  Authorized/De-Authorized Lab Result ");
			}
			if(isPrintIssued)
				request.setAttribute("status","Print already issued");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed To  Authorized Lab Result ");
		}
		return mapping.findForward("savesuccess");
	}
	
	//For PStatus in Lab Histopathology(Vijay kumar M)
	public ActionForward updateHistoPStatus(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		try{
			boolean saveflag	=	false;
			boolean saveflag1   =   false;
			String pstatus      =   "";
			Long employeID   =  0l; 
			UserProfilesTbl user	=	null;
			UserProfilesTbl userProfileForSubOrReSub	=	null;
			 HttpSession userSession	=	request.getSession(false);
			if(request.getParameter("histoPStatus")!=null && !request.getParameter("histoPStatus").equals("")){
				pstatus = request.getParameter("histoPStatus");
				
			}
			if(request.getParameter("employeID")!=null && !request.getParameter("employeID").equals("")){
				employeID = Long.parseLong(request.getParameter("employeID"));
			}
			saveflag	=	dao.updateHistoPStatus(pstatus,employeID,Long.parseLong(request.getParameter("sampleId")));
			if(saveflag){
				HistoPStatusTbl hpstbl= new HistoPStatusTbl();
				LabSampleMcTbl lsm			=	new LabSampleMcTbl();
				
				lsm.setSampleId(Long.parseLong(request.getParameter("sampleId")));
				hpstbl.setLabSampleMcTbl(lsm);
				
				if(userSession.getAttribute("LoginDetails") != null) {
					user=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				}
				hpstbl.setUserProfilesTbl(user);
				
				if(pstatus.equalsIgnoreCase("Submission") || pstatus.equalsIgnoreCase("Re-Submission")){
					String username = "";
					try{
						userProfileForSubOrReSub = (UserProfilesTbl)util.getObject("UserProfilesTbl", "empDetailsTbl.employeeId", employeID.toString(), 0, 0l);
						if(userProfileForSubOrReSub!=null){
							 username = userProfileForSubOrReSub.getUserName();
							if(pstatus.equalsIgnoreCase("Submission")){
								hpstbl.setUserProfilesTblForSubmitedTo(userProfileForSubOrReSub);
							}else{
								hpstbl.setUserProfilesTblForReSubmitedTo(userProfileForSubOrReSub);
							}
							hpstbl.setSubmitedTo(username);
							hpstbl.setReSubmitedTo(username);
						}
					}catch(Exception e){
						e.printStackTrace();
					}
				}
				
				hpstbl.setPstatus(pstatus);
				
				Date date =	new Date();
				Calendar cal 			= 	Calendar.getInstance();
				hpstbl.setGeneratedDate(date);
				hpstbl.setGeneratedTime(cal.getTime());
				
				saveflag1 = dao.save(hpstbl);
				
			}
			if(saveflag1){
				if(employeID==0 && !pstatus.equalsIgnoreCase("BarCode")){
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print("success");
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
				}
			}
				
	    }catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status", "Failed to updated");
			return mapping.findForward("failure");
		}
		request.setAttribute("status", "Successfully updated");
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward saveSecondAuth(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		try{
			boolean saveflag	=	false;
			boolean isPrintIssued = false;
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					String finalComment	=	"";
					String finalRemarks = "";
					String manualresult = "";
					String username		=	"";
					String sampleStatus = "";
					UserProfilesTbl user	=	null;
					HttpSession userSession	=	request.getSession(false);
					if(request.getParameter("resultId"+i)!=null && !request.getParameter("resultId"+i).equals("")){
						LabResultMcTbl result = null;
						if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
							finalComment	=	request.getParameter("comments");
						}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
							finalRemarks	=	request.getParameter("remarks");
						}if(request.getParameter("manualresult"+i)!=null && !request.getParameter("manualresult"+i).equals("")){
							manualresult	=	request.getParameter("manualresult"+i);
						}
						if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
							   sampleStatus = request.getParameter("sampleStatus");
						}
						if(request.getParameter("authorizedBy"+i)!=null && !request.getParameter("authorizedBy"+i).equals("")){
							username	=	request.getParameter("authorizedBy"+i);
						}else{
							if(userSession.getAttribute("LoginUser") != null) {
								username			=	userSession.getAttribute("LoginUser").toString();
							}
							if(userSession.getAttribute("LoginDetails") != null) {
								user=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
							}
						}
						
						 result	=	(LabResultMcTbl)util.getObject("LabResultMcTbl", "resultId", "", 0, Long.parseLong(request.getParameter("resultId"+i)));
						 if(result!=null){
								result.setFinalComments(finalComment);
								result.setFinalRemarks(finalRemarks);
								result.setManualResult(manualresult);
								result.setUserProfilesTblByUserSecondAuthBy(user);
								result.setSecondAuthBy(username);
								result.setSampleStatus(sampleStatus);
								if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
									result.setSpecimen(request.getParameter("specimen"));
								}
								if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
									result.setImpression(request.getParameter("impression"));
								}
							}
							Calendar cal 			= 	Calendar.getInstance();
							result.setSecondAuthTime(cal.getTime());
							if(result.getPrintCount()==null || result.getPrintCount() <= 0) {
							saveflag = util.update(result);
							isPrintIssued = false;
							}else if(result.getPrintCount()!=null && result.getPrintCount() > 0)
								isPrintIssued = true;
						
					}
				}else {
					request.setAttribute("status","Please Select Atleast One ");
				}
			}
			if(saveflag){
				request.setAttribute("status","Lab Second Level Result Authorization Done Successfully");
			}else {
				request.setAttribute("status","Failed To  Authorized Lab Result ");
			}
			if(isPrintIssued)
				request.setAttribute("status","Print already issued");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed To  Authorized Lab Result ");
		}
		return mapping.findForward("savesuccess");
	}
	//Method for storing Ammendum Result ...Vijay kumar M
	public ActionForward saveAmmendum(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		try{
			boolean saveflag	=	false;
			boolean isPrintIssued = false;
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					UserProfilesTbl user	=	null;
					HttpSession userSession	=	request.getSession(false);
					if(request.getParameter("resultId"+i)!=null && !request.getParameter("resultId"+i).equals("")){
						LabResultMcTbl result	=	(LabResultMcTbl)util.getObject("LabResultMcTbl", "resultId", "", 0, Long.parseLong(request.getParameter("resultId"+i)));
						if(userSession.getAttribute("LoginDetails") != null) {
							user=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
						}
						if(result!=null){
							result.setFinalComments(request.getParameter("comments"));
							result.setFinalRemarks(request.getParameter("remarks"));
							result.setUserProfilesTblByUserAmmendumBy(user);
							result.setAmmendumResult(request.getParameter("ammendumResult"));
							result.setSampleStatus(request.getParameter("sampleStatus"));
							if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
								result.setSpecimen(request.getParameter("specimen"));
							}
							if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
								result.setImpression(request.getParameter("impression"));
							}
						}
						Calendar cal 			= 	Calendar.getInstance();
						result.setAmmendumTime(cal.getTime());
						if(result.getPrintCount()==null || result.getPrintCount() <= 0) {
						saveflag = util.update(result);
						isPrintIssued = false;
						}else if(result.getPrintCount()!=null && result.getPrintCount() > 0)
							isPrintIssued = true;	
						
					}
				}else {
					request.setAttribute("status","Please Select Atleast One ");
				}
			}
			if(saveflag){
				request.setAttribute("status","Ammendum Result Stored Successfully");
			}else {
				request.setAttribute("status","Failed To  Store Ammendum Result ");
			}
			if(isPrintIssued)
				request.setAttribute("status","Print already issued");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed To  Store Ammendum Result ");
		}
		return mapping.findForward("savesuccess");
	}
	
	public ActionForward displayAuth(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String patID	=	"";
			String epiID	=	"";
			String orderID	=	"";
			String serRenID	=	"";
			String status	=	"";
			String matDesc="";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patID		=	request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				epiID		=	request.getParameter("episodeId");
			}
			if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
				orderID		=	request.getParameter("orderId");
			}
			if(request.getParameter("serviceRenId")!=null && !request.getParameter("serviceRenId").equals("")){
				serRenID		=	request.getParameter("serviceRenId");
			}
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				status		=	request.getParameter("status");
				request.setAttribute("finalStatus", status);
			}
			EpisodeServiceRenderedTbl epsr = (EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", serRenID, 0, 0l);
			if(epsr!=null && epsr.getMsMatServiceHeaderSpTbl()!=null && epsr.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null) {
				matDesc = epsr.getMsMatServiceHeaderSpTbl().getMaterialDesc();
			}
			resultlabList	=	dao.searchLabResultAuthForSave(patID, epiID, orderID, serRenID,user);
			
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabList", resultlabList);
			}else{
				request.setAttribute("status","No Records Found");
			}
			EpisodeDetailsTbl epBean	=	(EpisodeDetailsTbl) util.getObjectWithTwoConditions("EpisodeDetailsTbl", "patientDetailsTbl", patID, "episodeId", epiID);
			
			request.setAttribute("resultlabList",resultlabList);
			request.setAttribute("epBean",epBean);
			request.setAttribute("serRenID",serRenID);
			request.setAttribute("matDesc",matDesc);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("savesuccess");
	}
	//Aswini
	public ActionForward displayBulkAuth(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String patID	=	"";
			String epiID	=	"";
			String status	=	"";
		
			//Addedd by Aswini
			
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patID		=	request.getParameter("patientId");
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					epiID		=	request.getParameter("episodeId");
				}
				
				
				if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
					status		=	request.getParameter("status");
					request.setAttribute("finalStatus", status);
				}		
				
				resultlabList=dao.searcBulkhLabResultAuthForSave(patID, epiID,user);
				
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabList", resultlabList);
			}else{
				request.setAttribute("status","No Records Found");
			}
			
			EpisodeDetailsTbl epBean	=	(EpisodeDetailsTbl) util.getObjectWithTwoConditions("EpisodeDetailsTbl", "patientDetailsTbl", patID, "episodeId", epiID);
			
			request.setAttribute("resultlabList",resultlabList);
			request.setAttribute("epBean",epBean);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("savesuccess");
	}
	public ActionForward searchLabPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			String patID	=	"";
			Date	 fDate	=	null;
			Date 	tDate	=	null;
			String deptID	=	"";
			String serviceId = "";
			String serviceName = "";
			String orderID    = "";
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
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				serviceId		=	request.getParameter("serviceId");
			}
			if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
				serviceName		=	request.getParameter("serviceName");
			}
			if(request.getParameter("orderID")!=null && !request.getParameter("orderID").equals("")){
				orderID		=	request.getParameter("orderID");
			}
			resultlabList	=	dao.searchPrintResult(patID, fDate, tDate, deptID,serviceId,orderID);
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabList", resultlabList);
			}else{
				request.setAttribute("status","No Records Found");
			}
			
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("labserviceName", serviceName);
			request.setAttribute("labserviceID", serviceId);
			request.setAttribute("orderID", orderID);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		if(request.getParameter("screenName")!=null && !request.getParameter("screenName").equals("") && request.getParameter("screenName").equals("patientStatus"))
			return mapping.findForward("success2");
		else
			return mapping.findForward("success");
	}
	@SuppressWarnings("unchecked")
	public ActionForward searchLabPrint2(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			String patID	=	"";
			Date	 fDate	=	null;
			Date 	tDate	=	null;
			String deptID	=	"";
			String serviceId = "";
			String serviceName = "";
			String orderID    = "";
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
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				serviceId		=	request.getParameter("serviceId");
			}
			if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
				serviceName		=	request.getParameter("serviceName");
			}
			if(request.getParameter("orderID")!=null && !request.getParameter("orderID").equals("")){
				orderID		=	request.getParameter("orderID");
			}
			resultlabList	=	dao.searchPrintResult22(patID, fDate, tDate, deptID,serviceId,orderID);
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabList", resultlabList);
			}else{
				request.setAttribute("status","No Records Found");
			}
		
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("labserviceName", serviceName);
			request.setAttribute("labserviceID", serviceId);
			request.setAttribute("orderID", orderID);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success2");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return empty
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		return mapping.findForward("success");
	}
	
	public void labPrintSearchAgain(String patID,Date fDate,Date tDate,String deptID,HttpServletRequest request,HttpServletResponse response) {
		
		try{
			String serviceId = "";
			String orderID    = "";
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				serviceId		=	request.getParameter("serviceId");
			}
			if(request.getParameter("orderID")!=null && !request.getParameter("orderID").equals("")){
				orderID		=	request.getParameter("orderID");
			}
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			if(request.getParameter("screenName")!=null && !request.getParameter("screenName").equals("") && request.getParameter("screenName").equals("patientStatus"))
				resultlabList	=	dao.searchPrintResult22(patID, fDate, tDate, deptID,serviceId,orderID);
			else
			resultlabList	=	dao.searchPrintResult(patID, fDate, tDate, deptID,serviceId,orderID);
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabList", resultlabList);
			}
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("labserviceId", serviceId);
			request.setAttribute("orderID", orderID);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	public ActionForward labPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			int tableLength = 0;
			ArrayList deptList 	=	null;
			ArrayList<LabResultMcTbl> rList 		=	null;
			String logoStatus = "";
			if(request.getParameter("logoStatus")!=null && !request.getParameter("logoStatus").equals("") && request.getParameter("logoStatus").equalsIgnoreCase("withoutLogo")){
				logoStatus = request.getParameter("logoStatus");
			}	
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			ArrayList list 	=	 new ArrayList();
			ArrayList<String> tlist =   new ArrayList<String>();
			String patientIdForPrint = "";
			String serviceRenderedID = "";
			for (int i = 1; i <= tableLength; i++) { 
				if(request.getParameter("checkVal"+i)!=null && request.getParameter("checkVal"+i).equalsIgnoreCase("on")){
					    boolean flag = true;
						Object[]  obj	=	 new Object[5]; 
						obj[0] = request.getParameter("patientId"+i).toString();
						obj[1] = request.getParameter("episodeId"+i).toString();
						obj[2] = request.getParameter("orderId"+i).toString();
						obj[3] = request.getParameter("serviceRenderedID"+i).toString();
						obj[4] = request.getParameter("issuedTo"+i).toString();
						deptList = dao.getDepartmentsFromServiceList(obj[0].toString(), obj[1].toString(), obj[2].toString(), null, obj[3].toString());
						if(deptList!=null){
								String deptIDMiCro	=	deptList.get(0).toString();
								if(deptIDMiCro!=null && !deptIDMiCro.equals("")){
									rList 	=	dao.getServiceListByDept(obj[0].toString(), obj[1].toString(), obj[2].toString(), "", obj[3].toString(),deptIDMiCro);
									if(rList!=null){
										LabResultMcTbl resultVO = (LabResultMcTbl)rList.get(0);
										if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null && resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor")){
											Long	printCount		=	1l;
											if(resultVO.getPrintCount()!=null && resultVO.getPrintCount()>0){
												printCount	=	resultVO.getPrintCount()+1;
											}
											dao.updatePrintCount(printCount, Integer.parseInt(obj[3].toString()),obj[4].toString());
											tlist.add(resultVO.getResultId().toString());
											flag=false;
										}
									}
								}
						}
						if(flag){
						   list.add(obj);
						}
						patientIdForPrint = obj[0]+"";
						serviceRenderedID = obj[3]+"";
				}
			}
			if(tlist.size()>0){
			  request.setAttribute("tempList",tlist);
			}
			if(list!=null && list.size()>0){
				
				String deptIDMiCro2	=	deptList.get(0).toString();
				String str = request.getRealPath("/");
				str = str + "/Prints/labPrint" + patientIdForPrint + "" + serviceRenderedID + ".pdf";
				File tmpDir = new File(str);
				boolean exists = tmpDir.exists();
				if (exists) {
					if (tmpDir.delete()) {
						System.out.println("Deleted the file: " + str);
				    } else {
				        System.out.println("Failed to delete the file: " + str);
				    }
				 } else {
				            System.out.println("File does not exist: " + str);
				 }
				String str1 = request.getRealPath("/") + "/Prints/labPrint" + patientIdForPrint + "" + serviceRenderedID + "CHL" + ".pdf";
				File tmpDir1 = new File(str1);
				boolean exists1 = tmpDir1.exists();
				if (exists1) {
					if (tmpDir1.delete()) {
						System.out.println("Deleted the file: " + str1);
				    } else {
				        System.out.println("Failed to delete the file: " + str1);
				    }
				 } else {
				            System.out.println("File does not exist: " + str1);
				 }
				printAction.getLabPrint(list, patientIdForPrint, "", "", "", serviceRenderedID,"", request, response,logoStatus,deptIDMiCro2);
				
			}
			// This is for previous searched result
			String   patID	=	"";
			Date	 fDate	=	null;
			Date 	 tDate	=	null;
			String   deptID	=	"";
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
			labPrintSearchAgain(patID, fDate, tDate, deptID, request, response);
			// End previous
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		if(request.getParameter("screenName")!=null && !request.getParameter("screenName").equals("") && request.getParameter("screenName").equals("patientStatus"))
			return mapping.findForward("success2");
		else
			return mapping.findForward("success");
	}
	
	// vijay kumar.M
	
	public ActionForward directTestPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			String directPrintlogo = "";
			int tableLength = 0;
			String issuedTo = "";
			String patientIdForPrint = "";
			String serviceRenderedID = "";
			String orderId = "";
			ArrayList<LabResultMcTbl> rList 		=	null;
			ArrayList<String> tlist =   new ArrayList<String>();
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			if(request.getParameter("directPrintlogoStatus")!=null && !request.getParameter("directPrintlogoStatus").equals("") && request.getParameter("directPrintlogoStatus").equalsIgnoreCase("directPrintwithoutLogo")){
				
				directPrintlogo= request.getParameter("directPrintlogoStatus");
			}	
			
			ArrayList<Integer> list 	=	 new ArrayList<Integer>();
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("checkVal"+i)!=null && request.getParameter("checkVal"+i).equalsIgnoreCase("on")){
					
					patientIdForPrint = request.getParameter("patientId"+i).toString();
					orderId = request.getParameter("orderId"+i).toString();
					serviceRenderedID = serviceRenderedID+""+request.getParameter("serviceRenderedID"+i).toString();
					rList 	=	dao.getServiceListByDept(request.getParameter("patientId"+i).toString(), request.getParameter("episodeId"+i).toString(), request.getParameter("orderId"+i).toString(), "", request.getParameter("serviceRenderedID"+i).toString(), "");
					if(rList!=null) {
						LabResultMcTbl resultVO = (LabResultMcTbl)rList.get(0);
						if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null && resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor"))
							tlist.add(resultVO.getResultId().toString());
						else
							list.add(Integer.parseInt(request.getParameter("serviceRenderedID"+i).toString()));
					}
				}
			}
			
			if(tlist.size()>0)
				 request.setAttribute("tempList",tlist);
			if(request.getParameter("directPrintIssued")!=null && !request.getParameter("directPrintIssued").equals("")){
				issuedTo	=	request.getParameter("directPrintIssued");
			}
			 			if(list!=null && list.size()>0){
				
				if(!issuedTo.equalsIgnoreCase("") && !directPrintlogo.equalsIgnoreCase("")) {
					String str = request.getRealPath("/");
					str = str + "/Prints/labPrint" + patientIdForPrint + "" + serviceRenderedID + ".pdf";
					File tmpDir = new File(str);
					boolean exists = tmpDir.exists();
					if (exists) {
						if (tmpDir.delete()) {
							System.out.println("Deleted the file: " + str);
					    } else {
					        System.out.println("Failed to delete the file: " + str);
					    }
					 } else {
					            System.out.println("File does not exist: " + str);
					 }
					String str1 = request.getRealPath("/") + "/Prints/labPrint" + patientIdForPrint + "" + serviceRenderedID + "CHL" + ".pdf";
					File tmpDir1 = new File(str1);
					boolean exists1 = tmpDir1.exists();
					if (exists1) {
						if (tmpDir1.delete()) {
							System.out.println("Deleted the file: " + str1);
					    } else {
					        System.out.println("Failed to delete the file: " + str1);
					    }
					 } else {
					            System.out.println("File does not exist: " + str1);
					 }
				printAction.directTestPrint(list, patientIdForPrint, "", "", "", serviceRenderedID,issuedTo, request, response,directPrintlogo);
				}
				
			}else {
				Long printCount = util.getPrintCountInLabResultMcTbl(patientIdForPrint, serviceRenderedID, orderId);
				if(printCount != null)
					printCount = printCount + 1;
				else
					printCount = 1l;
				Integer servicRenId = null;
				if (serviceRenderedID != null && !serviceRenderedID.trim().isEmpty()) {
				    try {
				        servicRenId = Integer.parseInt(serviceRenderedID.trim());
				    } catch (NumberFormatException e) {
				    }
				}

				dao.updatePrintCount(printCount, servicRenId, issuedTo);
			}
			// This is for previous searched result
			String   patID	=	"";
			Date	 fDate	=	null;
			Date 	 tDate	=	null;
			String   deptID	=	"";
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
			labPrintSearchAgain(patID, fDate, tDate, deptID, request, response);
			// End previous
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}

		if(request.getParameter("screenName")!=null && !request.getParameter("screenName").equals("") && request.getParameter("screenName").equals("patientStatus"))
			return mapping.findForward("success2");
		else
			return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward saveResultMicro(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		try{
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user1.getUserName()+"-";
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
			}
			boolean saveflag	=	false;
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			
			for (int i = 1; i <= tableLength; i++) {
				boolean check = true;
				LabResultMcTbl reLab	=	null;
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					int orgaAntiTableLength = 0;
					if(request.getParameter("orgaAntiTblLength"+i)!=null && !request.getParameter("orgaAntiTblLength"+i).equals("")){
						orgaAntiTableLength	=	Integer.parseInt(request.getParameter("orgaAntiTblLength"+i));
					}
					
					LabOrganResultTbl lor = null;
					
					if(request.getParameter("resultId"+i)!=null && !request.getParameter("resultId"+i).equals("")){ //from machine updation thing 
						LabResultMcTbl result	=	(LabResultMcTbl)util.getObject("LabResultMcTbl", "resultId", "", 0, Long.parseLong(request.getParameter("resultId"+i)));
						if(request.getParameter("checkStatus"+i)!=null && !request.getParameter("checkStatus"+i).equals("") && request.getParameter("checkStatus"+i).equalsIgnoreCase("on")){
							result.setMicrocheck((byte)1);
						}else{
							result.setMicrocheck((byte)0);
						} 
						if(result!=null){
							if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
								result.setComments(request.getParameter("comments"));
							}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
								result.setRemarks(request.getParameter("remarks"));
							}if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
								   result.setSampleStatus(request.getParameter("sampleStatus"));
							}
							if(request.getParameter("recordStatus")!=null && request.getParameter("recordStatus").equals("1")){
								result.setIsRecord("1");
								result.setRecordedBy(genBy);	
							}else {								
								result.setIsRecord("0");								
							}
							
							result.setManualResult(request.getParameter("manualresult"+i));
							result.setPrefixType(request.getParameter("prefixtype1"+i));
							result.setDeAuthorization(0l);
							result.setCancelResult("0");
							saveflag	=	util.update(result);
							if(saveflag){
								request.setAttribute("status","Result Saved/Updated Successfully");
							}else {
								request.setAttribute("status","Failed To Saved/Updated Successfully");
							}
							if(saveflag && request.getParameter("checkStatus"+i)!=null && !request.getParameter("checkStatus"+i).equals("") && request.getParameter("checkStatus"+i).equalsIgnoreCase("on")){
								for (int k = 1; k <= orgaAntiTableLength; k++) {
									
									 lor = new LabOrganResultTbl();
									 lor.setLabResultMcTbl(result);
									if(request.getParameter("labcheckIDMicro"+i+""+k)!=null && !request.getParameter("labcheckIDMicro"+i+""+k).equals("") && request.getParameter("labcheckIDMicro"+i+""+k).equalsIgnoreCase("on")){ 
										if(request.getParameter("organCode"+i+""+k)!=null && !request.getParameter("organCode"+i+""+k).equals("")){
											MasterOrganismTbl organ = (MasterOrganismTbl) util.getObject("MasterOrganismTbl", "organismCode", request.getParameter("organCode"+i+""+k).toString(), 0, 0);
											lor.setMasterOrganismTbl(organ);
										}
										if(request.getParameter("antiID"+i+""+k)!=null && !request.getParameter("antiID"+i+""+k).equals("")){
											MasterAntibioticsTbl antibio = (MasterAntibioticsTbl) util.getObject("MasterAntibioticsTbl", "antibioticsCode", request.getParameter("antiID"+i+""+k).toString(), 0, 0);
											lor.setMasterAntibioticsTbl(antibio);
										}
										if(request.getParameter("antibioResult"+i+""+k)!=null && !request.getParameter("antibioResult"+i+""+k).equals("")){
											lor.setResult(request.getParameter("antibioResult"+i+""+k));
										}
										if(request.getParameter("micResult"+i+""+k)!=null && !request.getParameter("micResult"+i+""+k).equals("")){
											lor.setMic(request.getParameter("micResult"+i+""+k));
										}
										if(request.getParameter("labOrgAntiID"+i+""+k)!=null && !request.getParameter("labOrgAntiID"+i+""+k).equals("")){
											lor.setLabOrganResultId(Long.parseLong(request.getParameter("labOrgAntiID"+i+""+k)));
										}
										util.update(lor);
										
									}else{
										if(request.getParameter("labOrgAntiID"+i+""+k)!=null && !request.getParameter("labOrgAntiID"+i+""+k).equals("")){
											lor.setLabOrganResultId(Long.parseLong(request.getParameter("labOrgAntiID"+i+""+k)));
											util.deleteFromTable("LabOrganResultTbl", "labOrganResultId",request.getParameter("labOrgAntiID"+i+""+k), 0);
										}
									}
								}
							}
						}
						
					}else { //off line
						if(request.getParameter("serviceRenId")!=null && !request.getParameter("serviceRenId").equals("") && i==1){
						synchronized(this){
				    	    check = dao.checkResult(request.getParameter("serviceRenId"));
				    	    if(check){
				    	    	request.setAttribute("status","Result Already Saved For This Patient..Please check once");
				    	    	break;
				    	    }else{
								reLab	=	new LabResultMcTbl();
								
								if(request.getParameter("sampleId"+i)!=null && !request.getParameter("sampleId"+i).equals("")){
									LabSampleMcTbl sampleBean	=	(LabSampleMcTbl) util.getObject("LabSampleMcTbl", "sampleId", "", 0,Long.parseLong(request.getParameter("sampleId"+i)));
									if(sampleBean!=null){
										
										reLab.setLabSampleMcTbl(sampleBean);
										reLab.setPatientDetailsTbl(sampleBean.getPatientDetailsTbl());
										reLab.setEpisodeDetailsTbl(sampleBean.getEpisodeDetailsTbl());
										reLab.setEpisodeServiceRenderedTbl(sampleBean.getEpisodeServiceRenderedTbl());
										reLab.setOrderId(sampleBean.getOrderID());
										reLab.setBarcodeId(sampleBean.getBarcodeID());
										reLab.setMsMatServiceHeaderSpTblByMaterialPanelSpId(sampleBean.getMsMatServiceHeaderSpTblPanel());
										reLab.setMsMatServiceHeaderSpTblByMatTestGroupSpId(sampleBean.getMsMatServiceHeaderSpTblGroup());
										reLab.setMasterTestTbl(sampleBean.getMasterTestTbl());
										reLab.setMasterTestParametersTbl(sampleBean.getMasterTestParametersTbl());
										reLab.setRank(sampleBean.getRank());
										reLab.setCancelResult("0");
										
										if(request.getParameter("machineResult"+i)!=null && !request.getParameter("machineResult"+i).equals("")){
											reLab.setResult(request.getParameter("machineResult"+i));
										}
										if(request.getParameter("manualresult"+i)!=null && !request.getParameter("manualresult"+i).equals("")){
											reLab.setManualResult(request.getParameter("manualresult"+i));
										}
										if(request.getParameter("prefixtype1"+i)!=null && !request.getParameter("prefixtype1"+i).equals("")){
											reLab.setPrefixType(request.getParameter("prefixtype1"+i));
										}
										if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
											reLab.setComments(request.getParameter("comments"));
										}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
											reLab.setRemarks(request.getParameter("remarks"));
										}if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
											reLab.setSampleStatus(request.getParameter("sampleStatus"));
										}
										
										HttpSession userSession1	=	request.getSession(false);
										UserProfilesTbl user3	=	(UserProfilesTbl)userSession1.getAttribute("LoginDetails");
										String logName				=	user3.getUserName()+"-";
										if(user3.getEmpDetailsTbl()!=null && user3.getEmpDetailsTbl().getMasterTitleTbl()!=null){
											logName				=	logName+user3.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
										}
										if(user3.getEmpDetailsTbl()!=null && user3.getEmpDetailsTbl().getFirstName()!=null){
											logName				=	logName+" "+user3.getEmpDetailsTbl().getFirstName();
										}
										if(user3.getEmpDetailsTbl()!=null && user3.getEmpDetailsTbl().getMiddleName()!=null){
											logName				=	logName+" "+user3.getEmpDetailsTbl().getMiddleName();
										}
										if(user3.getEmpDetailsTbl()!=null && user3.getEmpDetailsTbl().getLastName()!=null){
											logName				=	logName+" "+user3.getEmpDetailsTbl().getLastName();
										}
										if(request.getParameter("recordStatus")!=null && request.getParameter("recordStatus").equals("1")){											
											reLab.setIsRecord("1");
											reLab.setRecordedBy(logName);	
										}else {											
											reLab.setIsRecord("0");											
										}
										if(userSession.getAttribute("LoginDetails") != null){
											UserProfilesTbl user2	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
											reLab.setUserProfilesTblByUserGeneratedBy(user2);
										}
										
										reLab.setGeneratedBy(genBy);
										Date date				=	new Date();
										Calendar cal 			= 	Calendar.getInstance();
										reLab.setGeneratedDate(date);
										reLab.setGeneratedTime(cal.getTime());
										reLab.setAuthorization(0l);
										reLab.setDeAuthorization(0l);
										reLab.setOnHold(0l);
										reLab.setReVerification(0l);
										reLab.setIsImageLoaded(0l);
										reLab.setIsSensitiveResult(0l);
										
										if(request.getParameter("checkStatus"+i)!=null && !request.getParameter("checkStatus"+i).equals("") && request.getParameter("checkStatus"+i).equalsIgnoreCase("on")){
											reLab.setMicrocheck((byte)1);
										}else{
											reLab.setMicrocheck((byte)0);
										}
										saveflag	=	dao.save(reLab);
										
										if(saveflag){
											request.setAttribute("status","Result Saved/Updated Successfully");
										}else {
											request.setAttribute("status","Failed To Saved/Updated Successfully");
										}
										
										if(saveflag && request.getParameter("checkStatus"+i)!=null && !request.getParameter("checkStatus"+i).equals("") && request.getParameter("checkStatus"+i).equalsIgnoreCase("on")){
											for (int k = 1; k <= orgaAntiTableLength; k++) {
												
												 lor = new LabOrganResultTbl();
												 lor.setLabResultMcTbl(reLab);
												 if(request.getParameter("labcheckIDMicro"+i+""+k)!=null && !request.getParameter("labcheckIDMicro"+i+""+k).equals("") && request.getParameter("labcheckIDMicro"+i+""+k).equalsIgnoreCase("on")){
													if(request.getParameter("organCode"+i+""+k)!=null && !request.getParameter("organCode"+i+""+k).equals("")){
														MasterOrganismTbl organ = (MasterOrganismTbl) util.getObject("MasterOrganismTbl", "organismCode", request.getParameter("organCode"+i+""+k).toString(), 0, 0);
														lor.setMasterOrganismTbl(organ);
													}
													if(request.getParameter("antiID"+i+""+k)!=null && !request.getParameter("antiID"+i+""+k).equals("")){
														MasterAntibioticsTbl antibio = (MasterAntibioticsTbl) util.getObject("MasterAntibioticsTbl", "antibioticsCode", request.getParameter("antiID"+i+""+k).toString(), 0, 0);
														lor.setMasterAntibioticsTbl(antibio);
													}
													if(request.getParameter("antibioResult"+i+""+k)!=null && !request.getParameter("antibioResult"+i+""+k).equals("")){
														lor.setResult(request.getParameter("antibioResult"+i+""+k));
													}
													if(request.getParameter("micResult"+i+""+k)!=null && !request.getParameter("micResult"+i+""+k).equals("")){
														lor.setMic(request.getParameter("micResult"+i+""+k));
													}
													if(request.getParameter("labOrgAntiID"+i+""+k)!=null && !request.getParameter("labOrgAntiID"+i+""+k).equals("")){
														lor.setLabOrganResultId(Long.parseLong(request.getParameter("labOrgAntiID"+i+""+k)));
													}
												util.update(lor);
													
												 }else{
													 if(request.getParameter("labOrgAntiID"+i+""+k)!=null && !request.getParameter("labOrgAntiID"+i+""+k).equals("")){
														 lor.setLabOrganResultId(Long.parseLong(request.getParameter("labOrgAntiID"+i+""+k)));
														 util.deleteFromTable("LabOrganResultTbl", "labOrganResultId",request.getParameter("labOrgAntiID"+i+""+k), 0);
													 }
												 }
											}
										}
										
									}
								}
						   }
						 }
				        }
						if(check){
							reLab	=	new LabResultMcTbl();
							
							if(request.getParameter("sampleId"+i)!=null && !request.getParameter("sampleId"+i).equals("")){
								LabSampleMcTbl sampleBean	=	(LabSampleMcTbl) util.getObject("LabSampleMcTbl", "sampleId", "", 0,Long.parseLong(request.getParameter("sampleId"+i)));
								if(sampleBean!=null){
									
									reLab.setLabSampleMcTbl(sampleBean);
									reLab.setPatientDetailsTbl(sampleBean.getPatientDetailsTbl());
									reLab.setEpisodeDetailsTbl(sampleBean.getEpisodeDetailsTbl());
									reLab.setEpisodeServiceRenderedTbl(sampleBean.getEpisodeServiceRenderedTbl());
									reLab.setOrderId(sampleBean.getOrderID());
									reLab.setBarcodeId(sampleBean.getBarcodeID());
									reLab.setMsMatServiceHeaderSpTblByMaterialPanelSpId(sampleBean.getMsMatServiceHeaderSpTblPanel());
									reLab.setMsMatServiceHeaderSpTblByMatTestGroupSpId(sampleBean.getMsMatServiceHeaderSpTblGroup());
									reLab.setMasterTestTbl(sampleBean.getMasterTestTbl());
									reLab.setMasterTestParametersTbl(sampleBean.getMasterTestParametersTbl());
									reLab.setRank(sampleBean.getRank());
									reLab.setCancelResult("0");
									
									if(request.getParameter("machineResult"+i)!=null && !request.getParameter("machineResult"+i).equals("")){
										reLab.setResult(request.getParameter("machineResult"+i));
									}
									if(request.getParameter("manualresult"+i)!=null && !request.getParameter("manualresult"+i).equals("")){
										reLab.setManualResult(request.getParameter("manualresult"+i));
									}
									if(request.getParameter("prefixtype1"+i)!=null && !request.getParameter("prefixtype1"+i).equals("")){
										reLab.setPrefixType(request.getParameter("prefixtype1"+i));
									}
									if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
										reLab.setComments(request.getParameter("comments"));
									}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
										reLab.setRemarks(request.getParameter("remarks"));
									}if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
										reLab.setSampleStatus(request.getParameter("sampleStatus"));
									}
									
									HttpSession userSession2=	request.getSession(false);
									UserProfilesTbl users	=	(UserProfilesTbl)userSession2.getAttribute("LoginDetails");
									String genPer				=	users.getUserName()+"-";
									if(users.getEmpDetailsTbl()!=null && users.getEmpDetailsTbl().getMasterTitleTbl()!=null){
										genPer				=	genPer+users.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
									}
									if(users.getEmpDetailsTbl()!=null && users.getEmpDetailsTbl().getFirstName()!=null){
										genPer				=	genPer+" "+users.getEmpDetailsTbl().getFirstName();
									}
									if(users.getEmpDetailsTbl()!=null && users.getEmpDetailsTbl().getMiddleName()!=null){
										genPer				=	genPer+" "+users.getEmpDetailsTbl().getMiddleName();
									}
									if(users.getEmpDetailsTbl()!=null && users.getEmpDetailsTbl().getLastName()!=null){
										genPer				=	genPer+" "+users.getEmpDetailsTbl().getLastName();
									}
									if(request.getParameter("recordStatus")!=null && request.getParameter("recordStatus").equals("1")){
										reLab.setIsRecord("1");
										reLab.setRecordedBy(genPer);	
									}else {										
										reLab.setIsRecord("0");										
									}
									if(userSession.getAttribute("LoginDetails") != null){
										UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
										reLab.setUserProfilesTblByUserGeneratedBy(user);
									}
									
									reLab.setGeneratedBy(genBy);
									Date date				=	new Date();
									Calendar cal 			= 	Calendar.getInstance();
									reLab.setGeneratedDate(date);
									reLab.setGeneratedTime(cal.getTime());
									reLab.setAuthorization(0l);
									reLab.setDeAuthorization(0l);
									reLab.setOnHold(0l);
									reLab.setReVerification(0l);
									reLab.setIsImageLoaded(0l);
									reLab.setIsSensitiveResult(0l);
									if(request.getParameter("checkStatus"+i)!=null && !request.getParameter("checkStatus"+i).equals("") && request.getParameter("checkStatus"+i).equalsIgnoreCase("on")){
										reLab.setMicrocheck((byte)1);
									}else{
										reLab.setMicrocheck((byte)0);
									}
									saveflag	=	dao.save(reLab);
									
									if(saveflag){
										request.setAttribute("status","Result Saved/Updated Successfully");
									}else {
										request.setAttribute("status","Failed To Saved/Updated Successfully");
									}
									
									if(saveflag && request.getParameter("checkStatus"+i)!=null && !request.getParameter("checkStatus"+i).equals("") && request.getParameter("checkStatus"+i).equalsIgnoreCase("on")){
										for (int k = 1; k <= orgaAntiTableLength; k++) {
											
											 lor = new LabOrganResultTbl();
											 lor.setLabResultMcTbl(reLab);
											 if(request.getParameter("labcheckIDMicro"+i+""+k)!=null && !request.getParameter("labcheckIDMicro"+i+""+k).equals("") && request.getParameter("labcheckIDMicro"+i+""+k).equalsIgnoreCase("on")){
												if(request.getParameter("organCode"+i+""+k)!=null && !request.getParameter("organCode"+i+""+k).equals("")){
													MasterOrganismTbl organ = (MasterOrganismTbl) util.getObject("MasterOrganismTbl", "organismCode", request.getParameter("organCode"+i+""+k).toString(), 0, 0);
													lor.setMasterOrganismTbl(organ);
												}
												if(request.getParameter("antiID"+i+""+k)!=null && !request.getParameter("antiID"+i+""+k).equals("")){
													MasterAntibioticsTbl antibio = (MasterAntibioticsTbl) util.getObject("MasterAntibioticsTbl", "antibioticsCode", request.getParameter("antiID"+i+""+k).toString(), 0, 0);
													lor.setMasterAntibioticsTbl(antibio);
												}
												if(request.getParameter("antibioResult"+i+""+k)!=null && !request.getParameter("antibioResult"+i+""+k).equals("")){
													lor.setResult(request.getParameter("antibioResult"+i+""+k));
												}
												if(request.getParameter("micResult"+i+""+k)!=null && !request.getParameter("micResult"+i+""+k).equals("")){
													lor.setMic(request.getParameter("micResult"+i+""+k));
												}
												if(request.getParameter("labOrgAntiID"+i+""+k)!=null && !request.getParameter("labOrgAntiID"+i+""+k).equals("")){
													lor.setLabOrganResultId(Long.parseLong(request.getParameter("labOrgAntiID"+i+""+k)));
												}
												util.update(lor);
												
											 }else{
												 if(request.getParameter("labOrgAntiID"+i+""+k)!=null && !request.getParameter("labOrgAntiID"+i+""+k).equals("")){
													 lor.setLabOrganResultId(Long.parseLong(request.getParameter("labOrgAntiID"+i+""+k)));
													 util.deleteFromTable("LabOrganResultTbl", "labOrganResultId",request.getParameter("labOrgAntiID"+i+""+k), 0);
												 }
											 }
										}
									}
									
								}
							}
					   }
						
					}
					
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("savesuccess");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward saveResultHistopathology(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		try{
			LabResultMcTbl testBean		=	(LabResultMcTbl)form;
			boolean saveflag	=	false;
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			LabResultMcTbl reLab	=	null;
			for (int i = 1; i <= tableLength; i++) {
				boolean check = true;
				List myFiles 			=	(List) testBean.getUploads();
				List myFiles2 			=	(List) testBean.getImageUploads();
				
				reLab	=	null;
				FormFile myImgFile =	null;
				FormFile myImgFile2 =	null;
				int j =	i-1;
				if(!myFiles.isEmpty() && myFiles.get(j)!= null) {
					 
					myImgFile =	(FormFile)myFiles.get(j);
					 
					 
				}
				int x =	i-1;
				if(!myFiles2.isEmpty() && myFiles2.get(x)!= null) {
					myImgFile2 =	(FormFile)myFiles2.get(x);
					 
				}
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					if(request.getParameter("resultId"+i)!=null && !request.getParameter("resultId"+i).equals("")){ //from machine updation thing 
						LabResultMcTbl result	=	(LabResultMcTbl)util.getObject("LabResultMcTbl", "resultId", "", 0, Long.parseLong(request.getParameter("resultId"+i)));
						if(result!=null){
							if(myImgFile!=null && myImgFile.getFileData().length != 0) {
								 
								result.setImage1(myImgFile.getFileData());
							}if(myImgFile2!=null && myImgFile2.getFileData().length != 0) {
								 
								result.setImage2(myImgFile2.getFileData());
							}
							result.setManualResult(request.getParameter("manualresult"+i));
							result.setPrefixType(request.getParameter("prefixtype1"+i));
							result.setDeAuthorization(0l);
							if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
								result.setComments(request.getParameter("comments"));
							}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
								result.setRemarks(request.getParameter("remarks"));
							}
							if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
								result.setSpecimen(request.getParameter("specimen"));
							}
							if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
								result.setImpression(request.getParameter("impression"));
							}
							if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
								result.setSampleStatus(request.getParameter("sampleStatus"));
							}
							HttpSession userSession	=	request.getSession(false);
							UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
							String user22             =   user1.getUserName()+"-";
							String genBy				=	user22;
							if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
								genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
							}
							if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
								genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
							}
							if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
								genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
							}
							if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
								genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
							}
							if(request.getParameter("recordStatus")!=null && request.getParameter("recordStatus").equals("1")){
								result.setIsRecord("1");
								result.setRecordedBy(genBy.substring(user22.length()));	
							}else {								
								result.setIsRecord("0");								
							}
							result.setCancelResult("0");
							
							saveflag	=	util.update(result);
							if(saveflag){
								request.setAttribute("status","Result Saved/Updated Successfully");
							}else {
								request.setAttribute("status","Failed To Saved/Updated Successfully");
							}
						}
						
					}else { //off line
						if(request.getParameter("serviceRenId")!=null && !request.getParameter("serviceRenId").equals("") && i==1){
						synchronized(this){
				    	    check = dao.checkResult(request.getParameter("serviceRenId"));
				    	    if(check){
				    	    	request.setAttribute("status","Result Already Saved For This Patient..Please check once");
				    	    	break;
				    	    }else{
								reLab	=	new LabResultMcTbl();
								
								if(request.getParameter("sampleId"+i)!=null && !request.getParameter("sampleId"+i).equals("")){
									LabSampleMcTbl sampleBean	=	(LabSampleMcTbl) util.getObject("LabSampleMcTbl", "sampleId", "", 0,Long.parseLong(request.getParameter("sampleId"+i)));
									if(sampleBean!=null){
										
										reLab.setLabSampleMcTbl(sampleBean);
										reLab.setPatientDetailsTbl(sampleBean.getPatientDetailsTbl());
										reLab.setEpisodeDetailsTbl(sampleBean.getEpisodeDetailsTbl());
										reLab.setEpisodeServiceRenderedTbl(sampleBean.getEpisodeServiceRenderedTbl());
										reLab.setOrderId(sampleBean.getOrderID());
										reLab.setBarcodeId(sampleBean.getBarcodeID());
										reLab.setMsMatServiceHeaderSpTblByMaterialPanelSpId(sampleBean.getMsMatServiceHeaderSpTblPanel());
										reLab.setMsMatServiceHeaderSpTblByMatTestGroupSpId(sampleBean.getMsMatServiceHeaderSpTblGroup());
										reLab.setMasterTestTbl(sampleBean.getMasterTestTbl());
										reLab.setMasterTestParametersTbl(sampleBean.getMasterTestParametersTbl());
										reLab.setRank(sampleBean.getRank());
										reLab.setCancelResult("0");
										
										if(request.getParameter("machineResult"+i)!=null && !request.getParameter("machineResult"+i).equals("")){
											reLab.setResult(request.getParameter("machineResult"+i));
										}
										if(request.getParameter("manualresult"+i)!=null && !request.getParameter("manualresult"+i).equals("")){
											reLab.setManualResult(request.getParameter("manualresult"+i));
										}
										if(request.getParameter("prefixtype1"+i)!=null && !request.getParameter("prefixtype1"+i).equals("")){
											reLab.setPrefixType(request.getParameter("prefixtype1"+i));
										}
										if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
											reLab.setComments(request.getParameter("comments"));
										}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
											reLab.setRemarks(request.getParameter("remarks"));
										}
										if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
											reLab.setSpecimen(request.getParameter("specimen"));
										}
										if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
											reLab.setImpression(request.getParameter("impression"));
										}
										if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
											reLab.setSampleStatus(request.getParameter("sampleStatus"));
										}
										
										HttpSession userSession	=	request.getSession(false);
										UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
										String genBy				=	user1.getUserName()+"-";
										if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
											genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
										}
										if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
											genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
										}
										if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
											genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
										}
										if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
											genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
										}
										if(request.getParameter("recordStatus")!=null && request.getParameter("recordStatus").equals("1")){
											reLab.setIsRecord("1");
										}else {								
											reLab.setIsRecord("0");								
										}
										if(userSession.getAttribute("LoginDetails") != null){
											UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
											reLab.setUserProfilesTblByUserGeneratedBy(user);
										}
										
										reLab.setGeneratedBy(genBy);
										Date date				=	new Date();
										Calendar cal 			= 	Calendar.getInstance();
										reLab.setGeneratedDate(date);
										reLab.setGeneratedTime(cal.getTime());
										reLab.setAuthorization(0l);
										reLab.setDeAuthorization(0l);
										reLab.setOnHold(0l);
										reLab.setReVerification(0l);
										reLab.setIsImageLoaded(0l);
										reLab.setIsSensitiveResult(0l);
										reLab.setCancelResult("0");
										if(myImgFile!=null && myImgFile.getFileData().length != 0) {
											 
											reLab.setImage1(myImgFile.getFileData());
										}
										if(myImgFile2!=null && myImgFile2.getFileData().length != 0) {
											 
											reLab.setImage2(myImgFile2.getFileData());
										}
										saveflag	=	dao.save(reLab);
										
										if(saveflag){
											request.setAttribute("resultPrintId",reLab.getResultId());
											request.setAttribute("status","Result Saved/Updated Successfully");
										}else {
											request.setAttribute("status","Failed To Saved/Updated Successfully");
										}
										
										
									}
								}
						   
				    	    }
						 } 
				        }
						if(check){
							reLab	=	new LabResultMcTbl();
							
							if(request.getParameter("sampleId"+i)!=null && !request.getParameter("sampleId"+i).equals("")){
								LabSampleMcTbl sampleBean	=	(LabSampleMcTbl) util.getObject("LabSampleMcTbl", "sampleId", "", 0,Long.parseLong(request.getParameter("sampleId"+i)));
								if(sampleBean!=null){
									
									reLab.setLabSampleMcTbl(sampleBean);
									reLab.setPatientDetailsTbl(sampleBean.getPatientDetailsTbl());
									reLab.setEpisodeDetailsTbl(sampleBean.getEpisodeDetailsTbl());
									reLab.setEpisodeServiceRenderedTbl(sampleBean.getEpisodeServiceRenderedTbl());
									reLab.setOrderId(sampleBean.getOrderID());
									reLab.setBarcodeId(sampleBean.getBarcodeID());
									reLab.setMsMatServiceHeaderSpTblByMaterialPanelSpId(sampleBean.getMsMatServiceHeaderSpTblPanel());
									reLab.setMsMatServiceHeaderSpTblByMatTestGroupSpId(sampleBean.getMsMatServiceHeaderSpTblGroup());
									reLab.setMasterTestTbl(sampleBean.getMasterTestTbl());
									reLab.setMasterTestParametersTbl(sampleBean.getMasterTestParametersTbl());
									reLab.setRank(sampleBean.getRank());
									reLab.setCancelResult("0");
									
									if(request.getParameter("machineResult"+i)!=null && !request.getParameter("machineResult"+i).equals("")){
										reLab.setResult(request.getParameter("machineResult"+i));
									}
									if(request.getParameter("manualresult"+i)!=null && !request.getParameter("manualresult"+i).equals("")){
										reLab.setManualResult(request.getParameter("manualresult"+i));
									}
									if(request.getParameter("prefixtype1"+i)!=null && !request.getParameter("prefixtype1"+i).equals("")){
										reLab.setPrefixType(request.getParameter("prefixtype1"+i));
									}
									if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
										reLab.setComments(request.getParameter("comments"));
									}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
										reLab.setRemarks(request.getParameter("remarks"));
									}
									if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
										reLab.setSpecimen(request.getParameter("specimen"));
									}
									if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
										reLab.setImpression(request.getParameter("impression"));
									}
									if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
										reLab.setSampleStatus(request.getParameter("sampleStatus"));
									}
									
									HttpSession userSession	=	request.getSession(false);
									UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
									String genBy				=	user1.getUserName()+"-";
									if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
										genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
									}
									if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
										genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
									}
									if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
										genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
									}
									if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
										genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
									}
									if(userSession.getAttribute("LoginDetails") != null){
										UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
										reLab.setUserProfilesTblByUserGeneratedBy(user);
									}
									
									reLab.setGeneratedBy(genBy);
									Date date				=	new Date();
									Calendar cal 			= 	Calendar.getInstance();
									reLab.setGeneratedDate(date);
									reLab.setGeneratedTime(cal.getTime());
									reLab.setAuthorization(0l);
									reLab.setDeAuthorization(0l);
									reLab.setOnHold(0l);
									reLab.setReVerification(0l);
									reLab.setIsImageLoaded(0l);
									reLab.setIsSensitiveResult(0l);
									reLab.setCancelResult("0");
									if(request.getParameter("recordStatus")!=null && request.getParameter("recordStatus").equals("1")){
										reLab.setIsRecord("1");
									}else {								
										reLab.setIsRecord("0");								
									}
									if(myImgFile!=null && myImgFile.getFileData().length != 0) {
										 
										reLab.setImage1(myImgFile.getFileData());
									}
									if(myImgFile2!=null && myImgFile2.getFileData().length != 0) {
										 
										reLab.setImage2(myImgFile2.getFileData());
									}
									saveflag	=	dao.save(reLab);
									
									if(saveflag){
										request.setAttribute("resultPrintId",reLab.getResultId());
										request.setAttribute("status","Result Saved/Updated Successfully");
									}else {
										request.setAttribute("status","Failed To Saved/Updated Successfully");
									}
									
									
								}
							}
					   }
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("successHisto");
	}
	//ReTest Details Save...By vijay M
	public ActionForward saveReTestDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		LabServiceRepeatedTestTbl bean	=  	(LabServiceRepeatedTestTbl) form;
		LabResultMcTbl lrmt	=	null;
		if(request.getParameter("resultID") != null && !request.getParameter("resultID").equals("")) {
			
			lrmt	=	new LabResultMcTbl();
			lrmt.setResultId(Long.parseLong(request.getParameter("resultID")));
		}
		bean.setLabResultMcTbl(lrmt);
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy					=	util.getDoctorFullName(user.getEmpDetailsTbl());
		bean.setGeneratedBy(genBy);
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date retestDate 			=	new java.util.Date(serverTime);
		bean.setGeneratedDate(retestDate);
		bean.setGeneratedTime(retestDate);
		boolean saveflag	=	false;
		saveflag = util.save(bean);
		if(saveflag){
			request.setAttribute("status","ReTest Details Successfully Saved");
		}else{
			request.setAttribute("status","Failed To Save ReTest Details");
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward getOrgAntibioticsList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
	    Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	    JsonArray antibArray 		= 	new JsonArray();
		JsonObject antibobj			=	null;
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select l.masterAntibioticsTbl.antibioticsCode,l.masterAntibioticsTbl.antibioticsDesc from OrgmsAntibioticsCnfgTbl l where l.masterOrganismTbl.organismCode='"+request.getParameter("organismCode")+"'");
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				antibobj	=	new JsonObject();
				Object[] bean		=	(Object[])it.next();
				antibobj.addProperty("antibioticsCode",String.valueOf(bean[0]));
				antibobj.addProperty("antibioticsDesc",String.valueOf(bean[1]));
				
				antibArray.add(antibobj);
			}
			session.getTransaction().commit();
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+antibArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
			
		} catch (Exception e) {
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		finally{
			if(session.isOpen()){session.close();}
		}
	}
	
	public ActionForward getEditorTemplateData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
	    Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		JsonObject testparamobj			=	new JsonObject();
		MasterTestParametersTbl  mtp =  new MasterTestParametersTbl();
		String parmamid  = request.getParameter("testparamid");
		try {
				session.beginTransaction();
				mtp  =  (MasterTestParametersTbl) util.getObject("MasterTestParametersTbl", "testParamId", parmamid, 0, 0l);
			
			    if(mtp.getParameterLongDesc()!=null){
				   testparamobj.addProperty("paramdesc",mtp.getParameterLongDesc());
				}else{
					testparamobj.addProperty("paramdesc","");
				}
			    if(mtp.getQualitativeResult()!=null){
				     testparamobj.addProperty("result",mtp.getQualitativeResult().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", ""));
			    }else{
			    	testparamobj.addProperty("result","");
			    }
				
			session.getTransaction().commit();
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+testparamobj.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
			
		} catch (Exception e) {
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		finally{
			if(session.isOpen()){session.close();}
		}
	}
	
	public ActionForward collectHistoSamp(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			String sampleId = request.getParameter("sampleId");
			String serviceId = request.getParameter("serviceId");
		    ArrayList<LabHistoSampleGenTbl> collectedList	=	(ArrayList<LabHistoSampleGenTbl>)util.tableDetailsList("LabHistoSampleGenTbl", "labSampleMcTbl", sampleId, "episodeServiceRenderedTbl", serviceId, "", "");
		    
		    if(collectedList.size()>0){
		       request.setAttribute("collectedList", collectedList);
		       request.setAttribute("onLoadPrint", "N");
		    }else{
		    	Hashtable hs = new Hashtable();
				hs.put("sampleId", request.getParameter("sampleId"));
				hs.put("patientId", request.getParameter("patientId"));
				hs.put("episodeId", request.getParameter("episodeId"));
				hs.put("orderId", request.getParameter("orderId"));
				hs.put("service", request.getParameter("service"));
				hs.put("serviceId", request.getParameter("serviceId"));
				hs.put("histoPStatus",request.getParameter("histoPStatus"));
				request.setAttribute("histoSampList", hs);
		    }
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward insertHistoSample(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		int length = 0;
		String sampGenId = "";
		String sufix = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String serviceRenId = request.getParameter("serviceIdC1");
		String labSampId = request.getParameter("sampleId");
		length = Integer.parseInt(request.getParameter("noOfSampC1"));
		ArrayList<LabHistoSampleGenTbl> collectedList = new ArrayList<LabHistoSampleGenTbl>();
		try{
			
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
			
			int year 									=	Calendar.getInstance().get(Calendar.YEAR);
			
			if(length>0){
				
				sampGenId = util.getCurrentRunningHistoBarCodeNumberAndUpdate(2451,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
			}
			for(int i=0;i<length;i++){
				String finalSampGId = "";
				LabHistoSampleGenTbl lhsgen= new LabHistoSampleGenTbl();
				EpisodeServiceRenderedTbl esr = null;
				if(serviceRenId!=null && !serviceRenId.equalsIgnoreCase("")){
					esr = (EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", serviceRenId, 0, 0l);
				}
				lhsgen.setEpisodeServiceRenderedTbl(esr);
				LabSampleMcTbl lsm = null;
				if(labSampId!=null && !labSampId.equalsIgnoreCase("")){
					lsm = new LabSampleMcTbl();
					lsm.setSampleId(Long.parseLong(labSampId));
				}
				lhsgen.setLabSampleMcTbl(lsm);
				
				lhsgen.setGeneratedBy(genBy);
				
				long serverTime 		=	System.currentTimeMillis(); // Get current server time.
				Date date 				=	new Date(serverTime);
				lhsgen.setGeneratedDate(date);
				lhsgen.setGeneratedTime(new Date(System.currentTimeMillis()));
				
				finalSampGId = sampGenId+"-"+sufix.charAt(i);
				
				lhsgen.setSampleGenId(finalSampGId);
				
			    boolean flag = util.save(lhsgen);
			    
			    if(flag){
			    	collectedList.add(lhsgen);
			    }
			}
			
			if(collectedList.size()>0){
				try{
					updateHistoPStatus(mapping,form,request,response);
					request.setAttribute("collectedList", collectedList);
					request.setAttribute("onLoadPrint", "Y");
				}catch(Exception e){
					
					e.printStackTrace();
					log.error(e);
					return mapping.findForward("failure");
				}
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			return mapping.findForward("failure");
		}
		
		return mapping.findForward("success");
	}
	
	public ActionForward labPrintPreview(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			int tableLength = 0;			
			ArrayList deptList 	=	null;
			ArrayList<LabResultMcTbl> rList 		=	null;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));				
			}
			
			ArrayList<Integer> list 	=	 new ArrayList<Integer>();
			ArrayList<String> tlist =   new ArrayList<String>();
			String patientId = "";
			String serviceRenderedID = "";
			for (int i = 1; i <= tableLength; i++) { 
				if(request.getParameter("checkVal"+i)!=null && request.getParameter("checkVal"+i).equalsIgnoreCase("on")){
					    boolean flag = true;
						Object[]  obj	=	 new Object[5]; 
						obj[0] = request.getParameter("patientId"+i).toString();
						obj[1] = request.getParameter("episodeId"+i).toString();
						obj[2] = request.getParameter("orderId"+i).toString();
						obj[3] = request.getParameter("serviceRenderedID"+i).toString();
						deptList = dao.getDepartmentsFromServiceList(obj[0].toString(), obj[1].toString(), obj[2].toString(), null, obj[3].toString());
						if(deptList!=null){
								String deptIDMiCro	=	deptList.get(0).toString();
								if(deptIDMiCro!=null && !deptIDMiCro.equals("")){
									rList 	=	dao.getServiceListByDept(obj[0].toString(), obj[1].toString(), obj[2].toString(), "", obj[3].toString(),deptIDMiCro);
									if(rList!=null){
										LabResultMcTbl resultVO = (LabResultMcTbl)rList.get(0);
										if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null && resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor")){
										//if(resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor")){
											tlist.add(resultVO.getResultId().toString());
											flag=false;
										}
									}
								}
						}
						if(flag){
						   list.add(Integer.parseInt(request.getParameter("serviceRenderedID"+i).toString()));
						}
						serviceRenderedID = request.getParameter("serviceRenderedID"+i).toString();
						patientId = request.getParameter("patientId"+i).toString();
				}
			}


			if(tlist.size()>0){
			  request.setAttribute("tempList",tlist);
			}
			
			if(list!=null && list.size()>0){
				String str = request.getRealPath("/");
				str = str + "/Prints/labPrint" + patientId + "" + serviceRenderedID + ".pdf";
				File tmpDir = new File(str);
				boolean exists = tmpDir.exists();
				if (exists) {
					if (tmpDir.delete()) {
						System.out.println("Deleted the file: " + str);
				    } else {
				        System.out.println("Failed to delete the file: " + str);
				    }
				 } else {
				            System.out.println("File does not exist: " + str);
				 }
				String str1 = request.getRealPath("/") + "/Prints/labPrint" + patientId + "" + serviceRenderedID + "CHL" + ".pdf";
				File tmpDir1 = new File(str1);
				boolean exists1 = tmpDir1.exists();
				if (exists1) {
					if (tmpDir1.delete()) {
						System.out.println("Deleted the file: " + str1);
				    } else {
				        System.out.println("Failed to delete the file: " + str1);
				    }
				 } else {
				            System.out.println("File does not exist: " + str1);
				 }
				
								printAction.directTestPrintPreview(list, patientId, "", "", "", serviceRenderedID,"", request, response);	
				
			}
			// This is for previous searched result
			String   patID	=	"";
			Date	 fDate	=	null;
			Date 	 tDate	=	null;
			String   deptID	=	"";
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
			labPrintSearchAgain(patID, fDate, tDate, deptID, request, response);
			// End previous
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}

		if(request.getParameter("screenName")!=null && !request.getParameter("screenName").equals("") && request.getParameter("screenName").equals("patientStatus"))
			return mapping.findForward("success2");
		else
			return mapping.findForward("success");
	}
	
	public ActionForward cancelResult(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			boolean saveflag	    =	false;
			int tableLength		    =	0;
			LabResultMcTbl reLab	=   null;
			LabResultMcCancelTbl cancelTbl = null;  
			Date date				=   null;
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String user22           =   user1.getUserName()+"-";
			String genBy			=	user22;
			String resultId 		=   "";   
			boolean delete          =   false; 
			
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user1.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user1.getEmpDetailsTbl().getFirstName();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user1.getEmpDetailsTbl().getMiddleName();
			}
			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user1.getEmpDetailsTbl().getLastName();
			}
			
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			for (int i = 1; i <= tableLength; i++) {
				reLab		=	new LabResultMcTbl();
				cancelTbl	=	new LabResultMcCancelTbl();
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){					
					reLab	=	(LabResultMcTbl)util.getObject("LabResultMcTbl", "resultId", "", 0, Long.parseLong(request.getParameter("resultId"+i)));
					if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
						cancelTbl.setComments(request.getParameter("comments"));
					}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
						cancelTbl.setRemarks(request.getParameter("remarks"));
					}
					cancelTbl.setCancelBy(genBy);
					cancelTbl.setGeneratedBy(genBy);
					date					=	new Date();
					Calendar cal 			= 	Calendar.getInstance();
					cancelTbl.setGeneratedDate(date);
					cancelTbl.setGeneratedTime(cal.getTime());
					cancelTbl.setCancelResult("1");	
					cancelTbl.setAuthorization(0l);	
					
					if(reLab != null && !reLab.equals("") ) {
						if(reLab.getResultId() !=  null && !reLab.getResultId().equals("")) {
							cancelTbl.setResultId(reLab.getResultId());							
						}					
						if(reLab.getPatientDetailsTbl() !=  null && !reLab.getPatientDetailsTbl().equals("")) {
							cancelTbl.setPatientDetailsTbl(reLab.getPatientDetailsTbl());
						}
						if(reLab.getEpisodeDetailsTbl() !=  null && !reLab.getEpisodeDetailsTbl().equals("")) {
							cancelTbl.setEpisodeDetailsTbl(reLab.getEpisodeDetailsTbl());
						}
						if(reLab.getUserProfilesTblByUserSecondAuthBy() !=  null && !reLab.getUserProfilesTblByUserSecondAuthBy().equals("")) {
							cancelTbl.setUserProfilesTblByUserSecondAuthBy(reLab.getUserProfilesTblByUserSecondAuthBy());
						}
						if(reLab.getUserProfilesTblByUserGeneratedBy() !=  null && !reLab.getUserProfilesTblByUserGeneratedBy().equals("")) {
							cancelTbl.setUserProfilesTblByUserGeneratedBy(reLab.getUserProfilesTblByUserGeneratedBy());
						}
						if(reLab.getUserProfilesTblByUserAuthorizedBy() !=  null && !reLab.getUserProfilesTblByUserAuthorizedBy().equals("")) {
							cancelTbl.setUserProfilesTblByUserAuthorizedBy(reLab.getUserProfilesTblByUserAuthorizedBy());
						}
						if(reLab.getMasterMethodologySpTbl() !=  null && !reLab.getMasterMethodologySpTbl().equals("")) {
							cancelTbl.setMasterMethodologySpTbl(reLab.getMasterMethodologySpTbl());
						}
						if(reLab.getLabSampleMcTbl() !=  null && !reLab.getLabSampleMcTbl().equals("")) {
							cancelTbl.setLabSampleMcTbl(reLab.getLabSampleMcTbl());
						}
						if(reLab.getMsMatServiceHeaderSpTblByMaterialPanelSpId() !=  null && !reLab.getMsMatServiceHeaderSpTblByMaterialPanelSpId().equals("")) {
							cancelTbl.setMsMatServiceHeaderSpTblByMaterialPanelSpId(reLab.getMsMatServiceHeaderSpTblByMaterialPanelSpId());
						}
						if(reLab.getMasterTestTbl() !=  null && !reLab.getMasterTestTbl().equals("")) {
							cancelTbl.setMasterTestTbl(reLab.getMasterTestTbl());
						}
						if(reLab.getMsMatServiceHeaderSpTblByMatTestGroupSpId() !=  null && !reLab.getMsMatServiceHeaderSpTblByMatTestGroupSpId().equals("")) {
							cancelTbl.setMsMatServiceHeaderSpTblByMatTestGroupSpId(reLab.getMsMatServiceHeaderSpTblByMatTestGroupSpId());
						}
						if(reLab.getMasterTestParametersTbl() !=  null && !reLab.getMasterTestParametersTbl().equals("")) {
							cancelTbl.setMasterTestParametersTbl(reLab.getMasterTestParametersTbl());
						}
						if(reLab.getMsLaboratorySpTbl() !=  null && !reLab.getMsLaboratorySpTbl().equals("")) {
							cancelTbl.setMsLaboratorySpTbl(reLab.getMsLaboratorySpTbl());
						}
						if(reLab.getLabTestTbl() !=  null && !reLab.getLabTestTbl().equals("")) {
							cancelTbl.setLabTestTbl(reLab.getLabTestTbl());
						}
						if(reLab.getEpisodeServiceRenderedTbl() !=  null && !reLab.getEpisodeServiceRenderedTbl().equals("")) {
							cancelTbl.setEpisodeServiceRenderedTbl(reLab.getEpisodeServiceRenderedTbl());
						}
						if(reLab.getSecondAuthBy() !=  null && !reLab.getSecondAuthBy().equals("")) {
							cancelTbl.setSecondAuthBy(reLab.getSecondAuthBy());
						}
						if(reLab.getSecondAuthDate() !=  null && !reLab.getSecondAuthDate().equals("")) {
							cancelTbl.setSecondAuthDate(reLab.getSecondAuthDate());
						}
						if(reLab.getSecondAuthTime() !=  null && !reLab.getSecondAuthTime().equals("")) {
							cancelTbl.setSecondAuthTime(reLab.getSecondAuthTime());
						}
						if(reLab.getUserProfilesTblByUserAmmendumBy() !=  null && !reLab.getUserProfilesTblByUserAmmendumBy().equals("")) {
							cancelTbl.setUserProfilesTblByUserAmmendumBy(reLab.getUserProfilesTblByUserAmmendumBy());
						}
						if(reLab.getAmmendumBy() !=  null && !reLab.getAmmendumBy().equals("")) {
							cancelTbl.setAmmendumBy(reLab.getAmmendumBy());
						}
						if(reLab.getAmmendumTime() !=  null && !reLab.getAmmendumTime().equals("")) {
							cancelTbl.setAmmendumTime(reLab.getAmmendumTime());
						}
						if(reLab.getAmmendumResult() !=  null && !reLab.getAmmendumResult().equals("")) {
							cancelTbl.setAmmendumResult(reLab.getAmmendumResult());
						}
						if(reLab.getResult() !=  null && !reLab.getResult().equals("")) {
							cancelTbl.setResult(reLab.getResult());
						}
						if(reLab.getSampleStatus() !=  null && !reLab.getSampleStatus().equals("")) {
							cancelTbl.setSampleStatus(reLab.getSampleStatus());
						}
						
						if(reLab.getAuthorizedBy() !=  null && !reLab.getAuthorizedBy().equals("")) {
							cancelTbl.setAuthorizedBy(reLab.getAuthorizedBy());
						}
						if(reLab.getOnHold() !=  null && !reLab.getOnHold().equals("")) {
							cancelTbl.setOnHold(reLab.getOnHold());
						}
						if(reLab.getFinalComments() !=  null && !reLab.getFinalComments().equals("")) {
							cancelTbl.setFinalComments(reLab.getFinalComments());
						}
						if(reLab.getFinalRemarks() !=  null && !reLab.getFinalRemarks().equals("")) {
							cancelTbl.setFinalRemarks(reLab.getFinalRemarks());
						}
						if(reLab.getStatus() !=  null && !reLab.getStatus().equals("")) {
							cancelTbl.setStatus(reLab.getStatus());
						}
						if(reLab.getDeAuthorization() !=  null && !reLab.getDeAuthorization().equals("")) {
							cancelTbl.setDeAuthorization(reLab.getDeAuthorization());
						}
						if(reLab.getReVerification() !=  null && !reLab.getReVerification().equals("")) {
							cancelTbl.setReVerification(reLab.getReVerification());
						}
						if(reLab.getIsImageLoaded() !=  null && !reLab.getIsImageLoaded().equals("")) {
							cancelTbl.setIsImageLoaded(reLab.getIsImageLoaded());
						}
						if(reLab.getIsSensitiveResult() !=  null && !reLab.getIsSensitiveResult().equals("")) {
							cancelTbl.setIsSensitiveResult(reLab.getIsSensitiveResult());
						}
						if(reLab.getPrintCount() !=  null && !reLab.getPrintCount().equals("")) {
							cancelTbl.setPrintCount(reLab.getPrintCount());
						}
						if(reLab.getPrefixType() !=  null && !reLab.getPrefixType().equals("")) {
							cancelTbl.setPrefixType(reLab.getPrefixType());
						}
						if(reLab.getOrderId() !=  null && !reLab.getOrderId().equals("")) {
							cancelTbl.setOrderId(reLab.getOrderId());
						}
						if(reLab.getBarcodeId() !=  null && !reLab.getBarcodeId().equals("")) {
							cancelTbl.setBarcodeId(reLab.getBarcodeId());
						}
						if(reLab.getManualResult() !=  null && !reLab.getManualResult().equals("")) {
							cancelTbl.setManualResult(reLab.getManualResult());
						}
						if(reLab.getMachineName() !=  null && !reLab.getMachineName().equals("")) {
							cancelTbl.setMachineName(reLab.getMachineName());
						}
						if(reLab.getResultStatus() !=  null && !reLab.getResultStatus().equals("")) {
							cancelTbl.setResultStatus(reLab.getResultStatus());
						}
						if(reLab.getRank() !=  null && !reLab.getRank().equals("")) {
							cancelTbl.setRank(reLab.getRank());
						}
						if(reLab.getImage1() !=  null && !reLab.getImage1().equals("")) {
							cancelTbl.setImage1(reLab.getImage1());
						}
						if(reLab.getImage2() !=  null && !reLab.getImage2().equals("")) {
							cancelTbl.setImage2(reLab.getImage2());
						}
						if(reLab.getMicrocheck() !=  null && !reLab.getMicrocheck().equals("")) {
							cancelTbl.setMicrocheck(reLab.getMicrocheck());
						}
						if(reLab.getSecondAuthDate() !=  null && !reLab.getSecondAuthDate().equals("")) {
							cancelTbl.setPrintIssuedTo(reLab.getPrintIssuedTo());
						}
						if(reLab.getSpecimen() !=  null && !reLab.getSpecimen().equals("")) {
							cancelTbl.setSpecimen(reLab.getSpecimen());
						}
						if(reLab.getImpression() !=  null && !reLab.getImpression().equals("")) {
							cancelTbl.setImpression(reLab.getImpression());
						}
						if(reLab.getIsRecord() !=  null && !reLab.getIsRecord().equals("")) {
							cancelTbl.setIsRecord(reLab.getIsRecord());
						}
						if(reLab.getRecordedBy() !=  null && !reLab.getRecordedBy().equals("")) {
							cancelTbl.setRecordedBy(reLab.getRecordedBy());
						}
						
					}
				}	
				saveflag   = dao.save(cancelTbl);
				if(saveflag) {
					resultId = request.getParameter("resultId"+i);					
					
					if(resultId != null && !resultId.equals("")) {
						if(reLab != null && reLab.getEpisodeServiceRenderedTbl() != null && reLab.getEpisodeServiceRenderedTbl().getServiceRenderedId() != null)
						delete = dao.deleteResult(resultId,reLab.getEpisodeServiceRenderedTbl().getServiceRenderedId());
					}
				}	
				if(delete){
					request.setAttribute("status","Results Cancelled");
				}else {
					request.setAttribute("status","Failed in Cancellation");
				}
			}
			
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}		
		return mapping.findForward("success");
	}
	
	public ActionForward searchUnauthorizedLabPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			String patID	=	"";
			Date	 fDate	=	null;
			Date 	tDate	=	null;
			String deptID	=	"";
			String serviceId = "";
			String serviceName = "";
			String orderID    = "";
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
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				serviceId		=	request.getParameter("serviceId");
			}
			if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
				serviceName		=	request.getParameter("serviceName");
			}
			if(request.getParameter("orderID")!=null && !request.getParameter("orderID").equals("")){
				orderID		=	request.getParameter("orderID");
			}
			resultlabList	=	dao.searchPendingPrintResult(patID, fDate, tDate, deptID,serviceId,orderID);
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabpendingList", resultlabList);
			}else{
				request.setAttribute("status","No Records Found");
			}
			
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("labserviceName", serviceName);
			request.setAttribute("labserviceID", serviceId);
			request.setAttribute("orderID", orderID);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward labPrintUnauthorisedPreview(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			int tableLength = 0;
			ArrayList deptList 	=	null;
			ArrayList<LabResultMcTbl> rList 		=	null;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			ArrayList<Integer> list 	=	 new ArrayList<Integer>();
			ArrayList<String> tlist =   new ArrayList<String>();
			String patientIdForPrint = "";
			String serviceRenderedID = "";
			for (int i = 1; i <= tableLength; i++) { 
				if(request.getParameter("checkVal"+i)!=null && request.getParameter("checkVal"+i).equalsIgnoreCase("on")){
					    boolean flag = true;
						Object[]  obj	=	 new Object[5]; 
						obj[0] = request.getParameter("patientId"+i).toString();
						obj[1] = request.getParameter("episodeId"+i).toString();
						obj[2] = request.getParameter("orderId"+i).toString();
						obj[3] = request.getParameter("serviceRenderedID"+i).toString();
						
						deptList = dao.getDepartmentsFromServiceList(obj[0].toString(), obj[1].toString(), obj[2].toString(), null, obj[3].toString());
						if(deptList!=null){
								String deptIDMiCro	=	deptList.get(0).toString();
								if(deptIDMiCro!=null && !deptIDMiCro.equals("")){
									rList 	=	dao.getServiceListByDept(obj[0].toString(), obj[1].toString(), obj[2].toString(), "", obj[3].toString(),deptIDMiCro);
									if(rList!=null){
										LabResultMcTbl resultVO = (LabResultMcTbl)rList.get(0);
										if(resultVO.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Editor")){
											tlist.add(resultVO.getResultId().toString());
											flag=false;
										}
									}
								}
						}
						if(flag){
						   list.add(Integer.parseInt(request.getParameter("serviceRenderedID"+i).toString()));
						   patientIdForPrint = request.getParameter("patientId"+i).toString();
						   serviceRenderedID = serviceRenderedID+""+request.getParameter("serviceRenderedID"+i).toString();
						}
				}
			}
			if(tlist.size()>0){
			  request.setAttribute("tempList",tlist);
			}
			
			if(list!=null && list.size()>0){
				
				String str = request.getRealPath("/");
				str = str + "/Prints/labPrint" + patientIdForPrint + "" + serviceRenderedID + ".pdf";
				File tmpDir = new File(str);
				boolean exists = tmpDir.exists();
				if (exists) {
					if (tmpDir.delete()) {
						System.out.println("Deleted the file: " + str);
				    } else {
				        System.out.println("Failed to delete the file: " + str);
				    }
				 } else {
				            System.out.println("File does not exist: " + str);
				 }
				String str1 = request.getRealPath("/") + "/Prints/labPrint" + patientIdForPrint + "" + serviceRenderedID + "CHL" + ".pdf";
				File tmpDir1 = new File(str1);
				boolean exists1 = tmpDir1.exists();
				if (exists1) {
					if (tmpDir1.delete()) {
						System.out.println("Deleted the file: " + str1);
				    } else {
				        System.out.println("Failed to delete the file: " + str1);
				    }
				 } else {
				            System.out.println("File does not exist: " + str1);
				 }
				
				printAction.directUnauthorizedTestPrintPreview(list, patientIdForPrint, "", "", "", serviceRenderedID,"", request, response); 
				
			}
			// This is for previous searched result
			String   patID	=	"";
			Date	 fDate	=	null;
			Date 	 tDate	=	null;
			String   deptID	=	"";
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
			labPrintUnAuthorizeSearchAgain(patID, fDate, tDate, deptID, request, response);
			// End previous
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public void labPrintUnAuthorizeSearchAgain(String patID,Date fDate,Date tDate,String deptID,HttpServletRequest request,HttpServletResponse response) {
		
		try{
			String serviceId = "";
			String orderID    = "";
			if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
				serviceId		=	request.getParameter("serviceId");
			}
			if(request.getParameter("orderID")!=null && !request.getParameter("orderID").equals("")){
				orderID		=	request.getParameter("orderID");
			}
			ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
			resultlabList	=	dao.searchPendingPrintResult(patID, fDate, tDate, deptID,serviceId,orderID);
			if(resultlabList!=null && resultlabList.size()>0){
				request.setAttribute("resultlabpendingList", resultlabList);
			}
			request.setAttribute("PatId",patID);
			request.setAttribute("labfromDate",fDate);
			request.setAttribute("labtoDate", tDate);
			request.setAttribute("labdeptID", deptID);
			request.setAttribute("labserviceId", serviceId);
			request.setAttribute("orderID", orderID);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	

	
	public  ActionForward updateBloodBankStatus(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		try{
			boolean saveflag	=	false;
			String pstatus      =   "";
			Long employeID   =  0l; 
			if(request.getParameter("bloodBankStatus")!=null && !request.getParameter("bloodBankStatus").equals("")){
				pstatus = request.getParameter("bloodBankStatus");
			}
			if(request.getParameter("employeID")!=null && !request.getParameter("employeID").equals("")){
				employeID = Long.parseLong(request.getParameter("employeID"));
			}
			saveflag	=	dao.updateBloodBankStatus(pstatus,Long.parseLong(request.getParameter("ServiceRenderedId")));
			if(saveflag){
				if(employeID==0){
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print("success");
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
				}
			}
	    }catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status", "Failed to updated");
			return mapping.findForward("failure");
		}
		request.setAttribute("status", "Successfully updated");
		return mapping.findForward("success");
	}
public ActionForward saveAmendment(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			boolean saveflag	=	false;
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					Long auth	=	0l;
					Long deatuth=   0l;
					String finalComment	=	"";
					String finalRemarks = "";
					String sampleStatus = "";
					String sampleType = "";
					String username		=	"";					
					String pName		=	"";
					String patientID	=	"";
					String mobileNo		=	"";
					String manualResult = "";
					UserProfilesTbl user	=	null;
					Integer amendmentReason = null;
					String amendmentRaisedBy = "";
					//LabAmdmntResTbl	lar		=null;
					////lar=new LabAmdmntResTbl();
					HttpSession userSession	=	request.getSession(false);
					if(request.getParameter("resultId"+i)!=null && !request.getParameter("resultId"+i).equals("")){
						String prefixType	=	"";
						String testName		=	"";
						if(request.getParameter("authorizeId"+i)!=null){
							if(request.getParameter("authorizeId"+i).equalsIgnoreCase("Authorize")){
								auth	=	1l;
							}else {
								deatuth	=	1l;
							}
						}
						if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
							finalComment	=	request.getParameter("comments");
						}if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
							finalRemarks	=	request.getParameter("remarks");
						}if(request.getParameter("sampleStatus")!=null && !request.getParameter("sampleStatus").equals("")){
							   sampleStatus = request.getParameter("sampleStatus");
						}
						if(request.getParameter("sampleType")!=null && !request.getParameter("sampleType").equals("")){
							   sampleType = request.getParameter("sampleType");
						}
						if(request.getParameter("authorizedBy"+i)!=null && !request.getParameter("authorizedBy"+i).equals("")){
							username	=	request.getParameter("authorizedBy"+i);
						}else{
							if(userSession.getAttribute("LoginUser") != null) {
								username			=	userSession.getAttribute("LoginUser").toString();
							}
							if(userSession.getAttribute("LoginDetails") != null) {
								user=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
							}
						}
						if(request.getParameter("prefixtype"+i)!=null && !request.getParameter("prefixtype"+i).equals("")){
							prefixType	=	request.getParameter("prefixtype"+i);
						}
						if(request.getParameter("manualresult"+i)!=null && !request.getParameter("manualresult"+i).equals("")){
							manualResult	=	request.getParameter("manualresult"+i);
						}
						if(request.getParameter("amendmentReason")!=null && !request.getParameter("amendmentReason").equals("")){
							amendmentReason = Integer.parseInt(request.getParameter("amendmentReason"));
						}
						//lar.setAmdmntResCode(amendmentReason);
						if(request.getParameter("amendmentRaisedBy")!=null && !request.getParameter("amendmentRaisedBy").equals("")){
							amendmentRaisedBy = request.getParameter("amendmentRaisedBy");
						}
						Date date				=	new Date();
						Calendar cal 			= 	Calendar.getInstance();
						
						LabResultMcTbl result	=	(LabResultMcTbl)util.getObject("LabResultMcTbl", "resultId", "", 0, Long.parseLong(request.getParameter("resultId"+i)));
						result.setAuthorization(auth);
						result.setDeAuthorization(deatuth);
						result.setFinalComments(finalComment);
						result.setUserProfilesTblByUserAuthorizedBy(user);
						result.setAuthorizedBy(username);
						result.setPrefixType(prefixType);
						result.setSampleStatus(sampleStatus);
						//result.setSampleType(sampleType);
						result.setFinalRemarks(finalRemarks);
						result.setManualResult(manualResult);
						//result.setAuthDate(date);
						//result.setAuthTime(cal.getTime());
						//result.setLabAmdmntResTbl(lar);
						//result.setAmmendmentRaisedBy(amendmentRaisedBy);
						if(request.getParameter("specimen")!=null && !request.getParameter("specimen").equals("")){
							result.setSpecimen(request.getParameter("specimen"));
						}
						if(request.getParameter("impression")!=null && !request.getParameter("impression").equals("")){
							result.setImpression(request.getParameter("impression"));
						}
						if(request.getParameter("reqSecondAuth")!=null && !request.getParameter("reqSecondAuth").equals("") && request.getParameter("reqSecondAuth").equalsIgnoreCase("on")){
							//result.setSecLevAuthCheck((byte)1);
						}else{
							//result.setSecLevAuthCheck((byte)0);
						}
						if(request.getParameter("criticalCheck"+i)!=null && request.getParameter("criticalCheck"+i).equalsIgnoreCase("on")){
							//result.setCritical(1l);
						}else{
							//result.setCritical(0l);
						}
						saveflag	=    util.update(result);
						if(request.getParameter("testName"+i)!=null && !request.getParameter("testName"+i).equals("")){
							testName	=	request.getParameter("testName"+i);
						}
						if(request.getParameter("pName")!=null && !request.getParameter("pName").equals("")){
							pName	=	request.getParameter("pName");
						}
						if(request.getParameter("patId")!=null && !request.getParameter("patId").equals("")){
							patientID	=	request.getParameter("patId");
						}
						if(request.getParameter("mobileNo")!=null && !request.getParameter("mobileNo").equals("")){
							mobileNo	=	request.getParameter("mobileNo");
						}
						
						if(saveflag){
							if(request.getParameter("criticalCheck"+i)!=null && request.getParameter("criticalCheck"+i).equalsIgnoreCase("on")){
								try{
								String msg = "";
								//testName=dao.testNameAndSymbol(testName);
								if(manualResult.length()>10){
									manualResult="Critical";
									msg  =   " Critical Value for "+" "+pName+"("+patientID+")"+" "+" for : "+" "+testName+" "+" value : "+" "+manualResult+" "+" BIACHR.";
								}else{
									msg  =   " Critical Value for "+" "+pName+"("+patientID+")"+" "+" for : "+" "+testName+" "+" value : "+" "+manualResult+" "+" BIACHR.";
								}
								util.smsMethod(mobileNo, msg);
								}catch(Exception e){
									e.printStackTrace();
								}
							}
						}
						
					}
				}else {
					request.setAttribute("status","Please Select Atleast One ");
				}
			}
			if(saveflag){
				request.setAttribute("status","Lab Result De-Authorized Successfully");
			}else {
				request.setAttribute("status","Failed To De-Authorized Lab Result ");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed To  Authorized Lab Result ");
		}
		return mapping.findForward("savesuccess");
	 }
	
}