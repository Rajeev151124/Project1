package com.cgsl.neura.environmentIncidents;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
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

import com.cgsl.neura.bean.MasterFloorTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterOrganisumTbl;
import com.cgsl.neura.bean.SwabCollectionHeaderTbl;
import com.cgsl.neura.bean.SwabCollectionResultTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class InfectionMonitoringDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(InfectionMonitoringDBAction.class);
	InfectionMonitoringDAO dao		    		= 	new InfectionMonitoringDAO();
	Utility util 						= 	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	/**
     * @param saving Swab Collection
     * @return String message.
     */
	public ActionForward saveSwabCollection(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: save SwabCollection Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			TokenProcessor tp		           =	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				//SwabCollectionHeaderTbl bean   	   =	(SwabCollectionHeaderTbl)form;
				SwabCollectionHeaderTbl bean   	   =  new SwabCollectionHeaderTbl();
				//SwabCollectionResultTbl  scrt=new SwabCollectionResultTbl();
				
				if(request.getParameter("swabcollectionArea") != null && !request.getParameter("swabcollectionArea").equals("")) {
					bean.setSwabCollectionArea(request.getParameter("swabcollectionArea"));
				}
				if(request.getParameter("collDate")!=null && !request.getParameter("collDate").equals("")){
					bean.setCollectionDate(sdf.parse(request.getParameter("collDate")));
				}
				MasterLocationTbl mlt				=	null;
				if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
					mlt = new MasterLocationTbl();
					mlt.setLocationId(Integer.parseInt(request.getParameter("locationId")));
				}
				bean.setMasterLocationTbl(mlt);
				MasterFloorTbl mft				=	null;
				if(request.getParameter("floorId") != null && !request.getParameter("floorId").equals("")) {
					mft = new MasterFloorTbl();
					mft.setFloorId(Integer.parseInt(request.getParameter("floorId")));
				}
				bean.setMasterFloorTbl(mft);
				MasterNursingStationTbl mnt				=	null;
				if(request.getParameter("nursingStationId") != null && !request.getParameter("nursingStationId").equals("")) {
					mnt = new MasterNursingStationTbl();
					mnt.setNursingStationId(Integer.parseInt(request.getParameter("nursingStationId")));
				}
				bean.setMasterNursingStationTbl(mnt);
				if(request.getParameter("conType") != null && !request.getParameter("conType").equals("")) {
					bean.setContainerType(request.getParameter("conType"));
				}
				if(request.getParameter("collBy") != null && !request.getParameter("collBy").equals("")) {
					bean.setCollectedBy(request.getParameter("collBy"));
				}
				if(request.getParameter("invArea") != null && !request.getParameter("invArea").equals("")) {
					bean.setInvestigationArea(request.getParameter("invArea"));
				}
				if(request.getParameter("remarks") != null && !request.getParameter("remarks").equals("")) {
					bean.setRemarks(request.getParameter("remarks"));
				}
				int year = Calendar.getInstance().get(Calendar.YEAR);
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
				//boolean flag 			    = 	dao.checkAvailability(bean);
					boolean saveflag       	= 	util.save(bean);
					
					log.info("Department Save Flag"+saveflag);
					if(saveflag) {
						request.setAttribute("status","Swab Collection Successfully done with Code : "+bean.getSwabCollectionHdrId());
					}else{
						request.setAttribute("status","Failed To Create Swab Collection");
					}
				 	
			}
			/*else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}*/
		}catch(Exception e){
			request.setAttribute("Success","Transaction Failed");
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");	
				
		}
	
	public ActionForward saveSwabResultEntry(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: save saveSwabResultEntry Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			TokenProcessor tp		           =	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				SwabCollectionResultTbl bean   	   =  new SwabCollectionResultTbl();
				SwabCollectionHeaderTbl sch				=	null;
				if(request.getParameter("swabCollectionHdrId") != null && !request.getParameter("swabCollectionHdrId").equals("")) {
					sch = new SwabCollectionHeaderTbl();
					sch.setSwabCollectionHdrId(Integer.parseInt(request.getParameter("swabCollectionHdrId")));
				}
				bean.setSwabCollectionHeaderTbl(sch);
				if(request.getParameter("swabcollectionArea") != null && !request.getParameter("swabcollectionArea").equals("")) {
					bean.setInvestArea(request.getParameter("swabcollectionArea"));
				}
				if(request.getParameter("doneBy") != null && !request.getParameter("doneBy").equals("")) {
					bean.setInvestDoneBy(request.getParameter("doneBy"));
				}
				if(request.getParameter("invDate")!=null && !request.getParameter("invDate").equals("")){
					bean.setInvestDate(sdf.parse(request.getParameter("invDate")));
				}
				if(request.getParameter("actionDate")!=null && !request.getParameter("actionDate").equals("")){
					bean.setActionTakeDate(sdf.parse(request.getParameter("actionDate")));
				}
				MasterOrganisumTbl mot				=	null;
				if(request.getParameter("organisumId") != null && !request.getParameter("organisumId").equals("")) {
					mot = new MasterOrganisumTbl();
					mot.setOrganisumId(Integer.parseInt(request.getParameter("organisumId")));
				}
				bean.setMasterOrganisumTbl(mot);
				
				if(request.getParameter("desc") != null && !request.getParameter("desc").equals("")) {
					bean.setDescription(request.getParameter("desc"));
				}
				if(request.getParameter("rAction") != null && !request.getParameter("rAction").equals("")) {
					bean.setRecomendAction(request.getParameter("rAction"));
				}
				if(request.getParameter("resRemarks") != null && !request.getParameter("resRemarks").equals("")) {
					bean.setResultRemarks(request.getParameter("resRemarks"));
				}
				if(request.getParameter("actionBy") != null && !request.getParameter("actionBy").equals("")) {
					bean.setActionTakenBy(request.getParameter("actionBy"));
				}
				//setting bydefault ApprovedFlag=2 
				bean.setApprovedFlag((byte) 2);
				if(request.getParameter("swabCollectionHdrId") != null && !request.getParameter("swabCollectionHdrId").equals("")) {
					//sch = new SwabCollectionHeaderTbl();
					//sch.setSwabCollectionHdrId(Integer.parseInt(request.getParameter("swabCollectionHdrId")));
					sch = (SwabCollectionHeaderTbl)util.getObject("SwabCollectionHeaderTbl", "swabCollectionHdrId", request.getParameter("swabCollectionHdrId"), 0, 0l);
					sch.setResEntryFlag((byte) 1);
					util.update(sch);
				}
				
				int year = Calendar.getInstance().get(Calendar.YEAR);
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
				//	bean.setGeneratedDate(resultdate);
					//bean.setGeneratedBy(genBy);
				//boolean flag 			    = 	dao.checkAvailability(bean);
					boolean saveflag       	= 	util.save(bean);
					
					log.info("Department Save Flag"+saveflag);
					if(saveflag) {
						request.setAttribute("status","Swab Result Entry done with Code : "+bean.getSwabCollectionResultId());
					}else{
						request.setAttribute("status","Failed To Create Swab Result Entry");
					}
				 	
			}
			/*else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}*/
		}catch(Exception e){
			request.setAttribute("Success","Transaction Failed");
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");	
				
		}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: search SwabCollection Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<SwabCollectionHeaderTbl> list		=	new ArrayList<SwabCollectionHeaderTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(SwabCollectionHeaderTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getSwabCollectionHdrId()!=null && !l.getSwabCollectionHdrId().equals("")){
					row.add(new JsonPrimitive(l.getSwabCollectionHdrId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCollectedBy()!=null && !l.getCollectedBy().equals("")){
					row.add(new JsonPrimitive(l.getCollectedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSwabCollectionArea()!=null && !l.getSwabCollectionArea().equals("")){
					row.add(new JsonPrimitive(l.getSwabCollectionArea()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getContainerType()!=null && !l.getContainerType().equals("")){
					row.add(new JsonPrimitive(l.getContainerType()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getInvestigationArea()!=null && !l.getInvestigationArea().equals("")){
					row.add(new JsonPrimitive(l.getInvestigationArea()));//sdf.format((Date)ed[0])
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCollectionDate()!=null && !l.getCollectionDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getCollectionDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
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
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: display SwabCollection Method :-----"+LoginUserInfo.getUserInfo(request));
		System.out.println("Entered in display method");
		String swabHdrId								=	 request.getParameter("swabCollectionHdrId");	
		if(swabHdrId != null && swabHdrId != "") {
			ArrayList<SwabCollectionHeaderTbl> list			=	dao.display(Integer.parseInt(swabHdrId));
			System.out.println("--------------list size ibn dispaly------"+list.size());
			Iterator<SwabCollectionHeaderTbl> it				=	list.iterator();
			while(it.hasNext()) {
				SwabCollectionHeaderTbl sch						=	(SwabCollectionHeaderTbl) it.next();
				System.out.println("------sch----"+sch.getSwabCollectionHdrId());
				request.setAttribute("formBean", sch);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: update SwabCollection Method :-----"+LoginUserInfo.getUserInfo(request));
		TokenProcessor tp				   =	TokenProcessor.getInstance();
		
	
		//SwabCollectionHeaderTbl bean = null;//new SwabCollectionHeaderTbl();
		SwabCollectionHeaderTbl bean				=  	(SwabCollectionHeaderTbl) form;
		try {
			if(tp.isTokenValid(request,true)) {
			  if(request.getParameter("swabCollectionHdrId")!=null && !request.getParameter("swabCollectionHdrId").equals("")){			    	
				  //bean 	= (SwabCollectionHeaderTbl)util.getObjectWithTwoConditions("SwabCollectionHeaderTbl", "swabCollectionHdrId", request.getParameter("swabCollectionHdrId"), "", "");
				  bean = (SwabCollectionHeaderTbl)util.getObject("SwabCollectionHeaderTbl", "swabCollectionHdrId", request.getParameter("swabCollectionHdrId"), 0, 0l);
			  }
			  if(request.getParameter("swabcollectionArea") != null && !request.getParameter("swabcollectionArea").equals("")) {
				  bean.setSwabCollectionArea(request.getParameter("swabcollectionArea"));
				}
				if(request.getParameter("collDate")!=null && !request.getParameter("collDate").equals("")){
					bean.setCollectionDate(sdf.parse(request.getParameter("collDate")));
				}
				MasterLocationTbl mlt				=	null;
				if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
					mlt = new MasterLocationTbl();
					mlt.setLocationId(Integer.parseInt(request.getParameter("locationId")));
				}
				bean.setMasterLocationTbl(mlt);
				MasterFloorTbl mft				=	null;
				if(request.getParameter("floorId") != null && !request.getParameter("floorId").equals("")) {
					mft = new MasterFloorTbl();
					mft.setFloorId(Integer.parseInt(request.getParameter("floorId")));
				}
				bean.setMasterFloorTbl(mft);
				
				MasterNursingStationTbl mnt				=	null;
				if(request.getParameter("nursingStationId") != null && !request.getParameter("nursingStationId").equals("")) {
					mnt = new MasterNursingStationTbl();
					mnt.setNursingStationId(Integer.parseInt(request.getParameter("nursingStationId")));
				}
				bean.setMasterNursingStationTbl(mnt);
				if(request.getParameter("conType") != null && !request.getParameter("conType").equals("")) {
					bean.setContainerType(request.getParameter("conType"));
				}
				if(request.getParameter("collBy") != null && !request.getParameter("collBy").equals("")) {
					bean.setCollectedBy(request.getParameter("collBy"));
				}
				if(request.getParameter("invArea") != null && !request.getParameter("invArea").equals("")) {
					bean.setInvestigationArea(request.getParameter("invArea"));
				}
				if(request.getParameter("remarks") != null && !request.getParameter("remarks").equals("")) {
					bean.setRemarks(request.getParameter("remarks"));
				}
				
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					bean.setUpdatedDate(resultdate);
					bean.setUpdatedBy(genBy);
			    	
					boolean flag = util.update(bean);
			        if(flag){
				      request.setAttribute("status", "Swab Collection Details Updated Successfully with Id : "+bean.getSwabCollectionHdrId());
			        }else{
						request.setAttribute("status","Swab Collection Details Failed TO Update");
					}
			}
			
		}catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
	//code by Aravind for searchResultEntry
	public ActionForward searchResultEntry(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: search SwabCollection Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<SwabCollectionResultTbl> list		=	new ArrayList<SwabCollectionResultTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchResultEntry(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(SwabCollectionResultTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getSwabCollectionResultId()!=null && !l.getSwabCollectionResultId().equals("")){
					row.add(new JsonPrimitive(l.getSwabCollectionResultId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSwabCollectionHeaderTbl()!=null && l.getSwabCollectionHeaderTbl().getSwabCollectionArea()!=null && !l.getSwabCollectionHeaderTbl().getSwabCollectionArea().equals("")){
					row.add(new JsonPrimitive(l.getSwabCollectionHeaderTbl().getSwabCollectionArea()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if( l.getSwabCollectionHeaderTbl()!=null && l.getSwabCollectionHeaderTbl().getCollectedBy()!=null && !l.getSwabCollectionHeaderTbl().getCollectedBy().equals("")){
					row.add(new JsonPrimitive(l.getSwabCollectionHeaderTbl().getCollectedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSwabCollectionHeaderTbl()!=null && l.getSwabCollectionHeaderTbl().getCollectionDate()!=null && !l.getSwabCollectionHeaderTbl().getCollectionDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getSwabCollectionHeaderTbl().getCollectionDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getInvestDate()!=null && !l.getInvestDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getInvestDate())));//sdf.format((Date)ed[0])
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterOrganisumTbl()!=null && l.getMasterOrganisumTbl().getOrganisumDesc()!=null && !l.getMasterOrganisumTbl().getOrganisumDesc().equals("")){
					row.add(new JsonPrimitive(l.getMasterOrganisumTbl().getOrganisumDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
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
	public ActionForward displayResultEntry(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: display SwabCollection Method :-----"+LoginUserInfo.getUserInfo(request));
		String swabHdrId								=	 request.getParameter("swabCollectionResultId");	
		if(swabHdrId != null && swabHdrId != "") {
			ArrayList<SwabCollectionResultTbl> list			=	dao.displayResultEntry(Integer.parseInt(swabHdrId));
			System.out.println("--------------list size ibn dispaly------"+list.size());
			Iterator<SwabCollectionResultTbl> it				=	list.iterator();
			while(it.hasNext()) {
				SwabCollectionResultTbl scr						=	(SwabCollectionResultTbl) it.next();
				System.out.println("------sch----"+scr.getSwabCollectionResultId());
				request.setAttribute("resultEntryFormBean", scr);
				request.setAttribute("buttonText","approveDisapprove");
			}
		}
		return mapping.findForward("display");
	}
	public ActionForward approveOrDisApproveResultEntry(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: approveOrDisApproveResultEntry :-----"+LoginUserInfo.getUserInfo(request));
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null ){
			genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		
		SwabCollectionResultTbl bean=new SwabCollectionResultTbl();
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		String approveStatus=request.getParameter("approve");
		try{
		if(approveStatus!=null&&approveStatus.equals("Approve")){
			bean = (SwabCollectionResultTbl)util.getObject("SwabCollectionResultTbl", "swabCollectionResultId", request.getParameter("swabCollectionResultId"), 0, 0l);
		bean.setApprovedFlag((byte) 1);
		bean.setApprovedBy(genBy);
		bean.setApprovedDateTime(resultdate);
		boolean flag = util.update(bean);
        if(flag){
	      request.setAttribute("status", "Swab Collection Approved Successfully with Id : "+bean.getSwabCollectionResultId());
        }
        else{
        	request.setAttribute("status", "Swab Collection Approved failed with Id : "+bean.getSwabCollectionResultId());
        }
		}
		else{
			bean = (SwabCollectionResultTbl)util.getObject("SwabCollectionResultTbl", "swabCollectionResultId", request.getParameter("swabCollectionResultId"), 0, 0l);
			bean.setApprovedFlag((byte) 0);
			bean.setDisapprovedBy(genBy);
			bean.setDisapprovedDateTime(resultdate);
			boolean flag = util.update(bean);
	        if(flag){
			request.setAttribute("status","Swab Collection DisApproved with Id : "+bean.getSwabCollectionResultId());
	        }
	        else{
	        	request.setAttribute("status","Swab Collection DisApproved failed with Id : "+bean.getSwabCollectionResultId());
	        }
		}
		
		}
		catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
		
	}
}
