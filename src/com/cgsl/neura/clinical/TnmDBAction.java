package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.administration.DoctorWorkListDAO;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.CancerDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.MasterCancerPrefixTbl;
import com.cgsl.neura.bean.MasterCancerStagingTbl;
import com.cgsl.neura.bean.MasterCancerTypesTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientIoDetailsTbl;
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
/*
 * author rajababu
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class TnmDBAction extends DispatchAction{
	org.apache.log4j.Logger log			=	Logger.getLogger(TnmDBAction.class);	
	TnmDAO dao 					        =	new TnmDAO();
	Utility util						=	Utility.getInstance();
	IONursingDAO daonurse 					=	new IONursingDAO();
	public ActionForward getTnmSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			List<MasterCancerTypesTbl> tnmList	=	util.getTnmSearchFromAjax();
			
			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			if(tnmList!=null){
				for(MasterCancerTypesTbl ccObj:tnmList){
					ccRow			=	new JsonObject();
					if(ccObj.getCodeDesc()!=null){
						ccRow.addProperty("codeDesc",ccObj.getSnoCanId());
					}else{
						ccRow.addProperty("codeDesc","");
					}
					if(ccObj.getDisplayDesc()!=null ){
						ccRow.addProperty("displayDesc",ccObj.getDisplayDesc());
					}else{
						ccRow.addProperty("displayDesc","");
					}
					ccArray.add(ccRow);
				}
				tnmList.clear();
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+ccArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList list 					=	new ArrayList();
		PatientIoDetailsTbl bean		=	new PatientIoDetailsTbl();
		DoctorWorkListDAO  doctordao  	= 	new DoctorWorkListDAO();
		boolean isOpen                  =   false; 
		try{
			PatientDetailsTbl pdt       = 	new PatientDetailsTbl();
			EpisodeDetailsTbl epi		=	new EpisodeDetailsTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("") ){
				isOpen                  =	util. getEpisodeStatus(request.getParameter("patientId")); 
				pdt.setPatientId(request.getParameter("patientId"));
				epi.setPatientDetailsTbl(pdt);
				bean.setPatientDetailsTbl(pdt);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("") ){
				epi.setEpisodeId(request.getParameter("episodeId"));
				bean.setEpisodeDetailsTbl(epi);
			}
			epi					=	doctordao.getEpisodeDetails(epi);
			if(request.getParameter("recfromdate")!=null && !request.getParameter("recfromdate").equalsIgnoreCase("") ){
				bean.setFromDate(request.getParameter("recfromdate"));
			}
			if(request.getParameter("rectodate")!=null && !request.getParameter("rectodate").equalsIgnoreCase("") ){
				bean.setToDate(request.getParameter("rectodate"));
			}
			Date date					=	new Date();
			SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
			if(isOpen){
				list                    = 	daonurse.getisBedBooked(request.getParameter("patientId"),request.getParameter("episodeId"));
				if(list!=null && list.size()!=0){
					Iterator it       	=	list.iterator();
					BookBedTbl bbt    	= 	null;
					while(it.hasNext()){
						bbt          	= 	(BookBedTbl)it.next();
					}
					bean.setPatientDetailsTbl(bbt.getPatientDetailsTbl());
					bean.setEpisodeDetailsTbl(bbt.getEpisodeDetailsTbl());
					bean.setMasterBedTbl(bbt.getMasterBedTbl());
					bean.setEmpDetailsTblByDoctorId(bbt.getEmpDetailsTbl());
					bean.setEmpDetailsTblByNurseId(bbt.getEmpDetailsTbl());
					bean.setRecordingDate( sdf1.parse( util.convertDateFormat(date)  )); 
					request.setAttribute("nurseio", bean);
					request.setAttribute("episodeBean",epi);
				}else{
					request.setAttribute("Status","NoBed");
					request.setAttribute("episodeBean",epi);
					request.setAttribute("nurseio", bean);
				}
			}else{
				request.setAttribute("Status","NotOpen");
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}	
	public ActionForward getPrefixSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			List<MasterCancerPrefixTbl> prefixList	=	dao.getTnmPrefixSearchFromAjax();
			
			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			if(prefixList!=null){
				for(MasterCancerPrefixTbl ccObj:prefixList){
					ccRow			=	new JsonObject();
					if(ccObj.getPrefixCode()!=null){
						ccRow.addProperty("prefixCode",ccObj.getPrefixCode());
					}else{
						ccRow.addProperty("prefixCode","");
					}
					if(ccObj.getPrefixDescription()!=null ){
						ccRow.addProperty("prefixDescription",ccObj.getPrefixDescription());
					}else{
						ccRow.addProperty("prefixDescription","");
					}
					if(ccObj.getPrefixId()!=null ){
						ccRow.addProperty("prefixId",ccObj.getPrefixId());
					}else{
						ccRow.addProperty("prefixId","");
					}
					ccArray.add(ccRow);
				}
				prefixList.clear();
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+ccArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward getStagingSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			String cancerId         =   request.getParameter("cancerTypeId");
			List<MasterCancerStagingTbl> stagingList	=	dao.getTnmStagingSearchFromAjax(cancerId);
			
			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			if(stagingList!=null){
				for(MasterCancerStagingTbl ccObj:stagingList){
					ccRow			=	new JsonObject();
					if(ccObj.getStagingId()!=null){
						ccRow.addProperty("stageId",ccObj.getStagingId());
					}else{
						ccRow.addProperty("stageId","");
					}
					if(ccObj.getTCancer()!=null ){
						ccRow.addProperty("tCancer",ccObj.getTCancer());
					}else{
						ccRow.addProperty("tCancer","");
					}
					if(ccObj.getNCancer()!=null ){
						ccRow.addProperty("nCancer",ccObj.getNCancer());
					}else{
						ccRow.addProperty("nCancer","");
					}
					if(ccObj.getMCancer()!=null ){
						ccRow.addProperty("mCancer",ccObj.getMCancer());
					}else{
						ccRow.addProperty("mCancer","");
					}
					if(ccObj.getStagingCancer()!=null ){
						ccRow.addProperty("stagingCancer",ccObj.getStagingCancer());
					}else{
						ccRow.addProperty("stagingCancer","");
					}
					ccArray.add(ccRow);
				}
				stagingList.clear();
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+ccArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			CancerDetailsTbl cancerDetails   =   new CancerDetailsTbl();
			MasterCancerTypesTbl  cancerType = null;
			MasterCancerPrefixTbl prefix     = null;
			MasterCancerStagingTbl stage     = null;
			PatientDetailsTbl      patient   = new PatientDetailsTbl();
			EpisodeDetailsTbl      episode   = new EpisodeDetailsTbl();
			HttpSession session		         =	request.getSession(false);
			Calendar cal 					 = 	Calendar.getInstance();
			UserProfilesTbl user	         =	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				     =	user.getUserName()+"-"+util.getEmpNameFromEmpId(user.getEmpDetailsTbl().getEmployeeId());
			int tnmrows=Integer.parseInt(request.getParameter("tnmLen"));
			int tnmAddRow=Integer.parseInt(request.getParameter("tnmlength"));	
			int prefixrows=Integer.parseInt(request.getParameter("tnmPrefixlength"));
			int stagerows=Integer.parseInt(request.getParameter("tnmStagelength"));
			//cancer types 
			for(int i=1;i<=tnmrows;i++){
				if(request.getParameter("tnm"+i)!=null && !request.getParameter("tnm"+i).equals("") && request.getParameter("tnm"+i).equals("on")){
					 cancerType = new MasterCancerTypesTbl();
					 if(request.getParameter("tnmId"+i)!=null && !request.getParameter("tnmId"+i).equals("")){
						cancerType.setSnoCanId(Long.parseLong(request.getParameter("tnmId"+i)));
						}
					if(request.getParameter("tnmName"+i)!=null && !request.getParameter("tnmName"+i).equals("")){
						cancerType.setDisplayDesc(request.getParameter("tnmName"+i));
					}
					if(request.getParameter("tnmDescription"+i)!=null && !request.getParameter("tnmDescription"+i).equals("")){
						cancerDetails.setCancerDesc(request.getParameter("tnmDescription"+i));
					}
					cancerDetails.setMasterCancerTypesTbl(cancerType);
				}
			}
			//cancer prefix
			for(int i=1;i<=prefixrows;i++){
				if(request.getParameter("checkprefix"+i)!=null && !request.getParameter("checkprefix"+i).equals("") && request.getParameter("checkprefix"+i).equals("on")){
					 prefix = new MasterCancerPrefixTbl();
				     if(request.getParameter("prefixId"+i)!=null && !request.getParameter("prefixId"+i).equals("")){
						 prefix.setPrefixId(Long.parseLong(request.getParameter("prefixId"+i)));
					   }
					 if(request.getParameter("prefixCode"+i)!=null && !request.getParameter("prefixCode"+i).equals("")){
						 cancerDetails.setPrefixCode(request.getParameter("prefixCode"+i));
					   }
					 if(request.getParameter("prefixDescription"+i)!=null && !request.getParameter("prefixDescription"+i).equals("")){
						 cancerDetails.setPrefixDesc(request.getParameter("prefixDescription"+i));
					 }
					     cancerDetails.setMasterCancerPrefixTbl(prefix);
				}
			}
			//cancer staging 
			for(int i=1;i<=stagerows;i++){
				if(request.getParameter("checkstage"+i)!=null && !request.getParameter("checkstage"+i).equals("") && request.getParameter("checkstage"+i).equals("on")){
					stage = new MasterCancerStagingTbl();
					if(request.getParameter("stageId"+i)!=null && !request.getParameter("stageId"+i).equals("")){
						stage.setStagingId(Long.parseLong(request.getParameter("stageId"+i)));
					}
					if(request.getParameter("stageT"+i)!=null && !request.getParameter("stageT"+i).equals("")){
						cancerDetails.setTDesc(request.getParameter("stageT"+i));
					}
					if(request.getParameter("stagetN"+i)!=null && !request.getParameter("stagetN"+i).equals("")){
						cancerDetails.setNDesc(request.getParameter("stagetN"+i));
					}
					if(request.getParameter("stagetM"+i)!=null && !request.getParameter("stagetM"+i).equals("")){
						cancerDetails.setMDesc(request.getParameter("stagetM"+i));
					}
					if(request.getParameter("stageS"+i)!=null && !request.getParameter("stageS"+i).equals("")){
						cancerDetails.setStagingDesc(request.getParameter("stageS"+i));
					}
					cancerDetails.setMasterCancerStagingTbl(stage);
				}
			}
			//others
			for(int i=1;i<=tnmAddRow;i++){
				if(request.getParameter("tnmCheckAdd"+i)!=null && !request.getParameter("tnmCheckAdd"+i).equals("") && request.getParameter("tnmCheckAdd"+i).equals("on")){
					 cancerType = new MasterCancerTypesTbl();
					 if(request.getParameter("tnmIdAdd"+i)!=null && !request.getParameter("tnmIdAdd"+i).equals("")){
						 cancerType.setSnoCanId(Long.parseLong(request.getParameter("tnmIdAdd"+i)));
						}
					if(request.getParameter("tnmNameAdd"+i)!=null && !request.getParameter("tnmNameAdd"+i).equals("")){
						cancerType.setDisplayDesc(request.getParameter("tnmNameAdd"+i));
					}
					if(request.getParameter("tnmDescription"+i)!=null && !request.getParameter("tnmDescription"+i).equals("")){
						cancerDetails.setCancerDesc(request.getParameter("tnmDescription"+i));
					}
					if(prefixrows==0 && stagerows==0){
						cancerDetails.setMasterCancerTypesTbl(cancerType);
					}
				}	
			}
			//end the others
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patient.setPatientId(request.getParameter("patientId"));
				cancerDetails.setPatientDetailsTbl(patient);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode.setEpisodeId(request.getParameter("episodeId"));
				cancerDetails.setEpisodeDetailsTbl(episode);
			}	
			 cancerDetails.setGeneratedBy(genBy);
			 cancerDetails.setGeneratedTime(cal.getTime());
			boolean save  = util.save(cancerDetails);
			if(save){
				response.getWriter().print("Save successfully");
				
			}else{
				response.getWriter().print("Save fail");
			}
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	public ActionForward searchCancerDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<CancerDetailsTbl> list	=	new ArrayList<CancerDetailsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCancerDetails(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"),request.getParameter("episodeId"));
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
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					row = new JsonArray();
					//1) patientId
					if(obj.length>0 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//2)EncounterId
					if(obj.length>1 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//3cancer id
					if(obj.length>2 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//4-CancerDescription
					if(obj.length>3 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//5-prefixDescription
					if(obj.length>4 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6-TCancer
					if(obj.length>5 && obj[5]!=null){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//NCancer
					if(obj.length>6 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//MCancer
					if(obj.length>7 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//stageCancer
					if(obj.length>8 && obj[8]!=null){
						row.add(new JsonPrimitive(obj[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gen
					if(obj.length>9 && obj[9]!=null){
						row.add(new JsonPrimitive(obj[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//time
					if(obj.length>10 && obj[10]!=null){
						Date date =sdf.parse(obj[10].toString());
						row.add(new JsonPrimitive(sdf1.format(date)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			list.clear();
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//sohaib
	public ActionForward fetchForRx(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-------------- fetchForRx method start "+LoginUserInfo.getUserInfo(request));
		
		String payrCategory = "";
		try{
			EpisodeDetailsTbl epsBean		=	null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("") ){
				
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("") ){
				String episodeId	=	request.getParameter("episodeId");
				epsBean	=	(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "", "");
			}
			request.setAttribute("epsBean",epsBean);
			
			
			EpisodePayerPlanTbl epPlan=util.getActivePayerPlanForPatient(request.getParameter("patientId"),request.getParameter("episodeId"));
			
			request.setAttribute("epPlan",epPlan);
			if(request.getParameter("payrCategory")!=null)
			{
				payrCategory=request.getParameter("payrCategory");
			}
            request.setAttribute("payrCategory",payrCategory);

            String category = util.getPatientPayerType(request.getParameter("patientId"),request.getParameter("episodeId"));
            request.setAttribute("patientCategory", category);
				
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
}
