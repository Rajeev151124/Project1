package com.cgsl.neura.FileTracking;
import java.io.File;

import org.apache.struts.upload.FormFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileUpload;import org.apache.log4j.Logger;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Session;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import javax.servlet.ServletOutputStream;
import org.apache.poi.hssf.usermodel.HSSFFont;
import com.cgsl.neura.utility.NeuraConstants;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.FileCreationTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.cgsl.neura.utility.AjaxAction;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class FileTrackingDBAction  extends DispatchAction{
	FileTrackingDAO dao     			=    new FileTrackingDAO();
	Utility	util							=    Utility.getInstance();
	org.apache.log4j.Logger log				=	 Logger.getLogger(FileTrackingDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session							=	request.getSession(false);
				boolean saveFlag 					=	false;
				FileCreationTbl fct              	=	null;
				PatientDetailsTbl pdt               =   null;    
				EpisodeDetailsTbl edt               =   null;
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-mm-dd");
				java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				
				synchronized (this) {
					fct =   new FileCreationTbl();
					pdt =   new PatientDetailsTbl();
					edt =   new EpisodeDetailsTbl();
					
					int totRows			=	0;
					if(!request.getParameter("fileTableLength").equals("")) {
						totRows					=	Integer.parseInt(request.getParameter("fileTableLength"));
					}
					for(int i=0;i<totRows;i++) {
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						pdt.setPatientId(request.getParameter("patientId"));
						fct.setPatientDetailsTbl(pdt);
					}
					if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
					fct.setPatientName(request.getParameter("patientName"));
					}
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						edt.setEpisodeId(request.getParameter("episodeId"));
						fct.setEpisodeDetailsTbl(edt);
					}
					if(request.getParameter("episodeDate")!=null && !request.getParameter("episodeDate").equals("")){
						String currentDate= request.getParameter("episodeDate");
						Date fileDate=sdf1.parse(currentDate);
						fct.setLastEpisodeDate(fileDate);
					}
					if(request.getParameter("caseSheetId"+i)!=null && !request.getParameter("caseSheetId"+i).equals("")){
						fct.setCaseSheetId(request.getParameter("caseSheetId"+i));
					}
					if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
						Integer id=Integer.parseInt(request.getParameter("location"+i));
						fct.setLocationId(id);
					}
					if(request.getParameter("status"+i)!=null && !request.getParameter("status"+i).equals("")){
						String status=request.getParameter("status"+i);
						if(status.equals("New")){
							fct.setStatus((byte)1);
						}else{
							fct.setStatus((byte)0);
						}
						
				    }
					fct.setIsRequest((byte)0);
					fct.setIsTransfer((byte)0);
					fct.setIsRejected((byte)0);
					fct.setIsConfirmReq((byte)0);
					fct.setFileStatus((byte)1);
	                fct.setGenDate(resultdate);
	                fct.setGenDateTime(resultdate);
	                fct.setGenBy(genBy);
	                if(fct!=null){
					saveFlag			 =	util.save(fct);
	                }
					}
					if(saveFlag) {    
						request.setAttribute("status","File Tracking Details Saved Successfully");
				     }else{
						request.setAttribute("status","Failed To Save File Tracking Details");
					 }
					}
				}
			
				else{
					request.setAttribute("status","resubmit");
					return mapping.findForward("reSubmit");
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
	public ActionForward searchFileCreationDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchFileCreationDetails Method :-----");
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-MM-dd");
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		String patientId="";
		String patientName="";
		String location="";
		Integer locationVal=0;
		String lastEpiId="";
		String lastEpiDate="";
		String caseSheetID="";
		String lastEpisodeFromDate="";
		String lastEpisodeToDate="";
		
		if(request.getParameter("patientVal")!=null && !request.getParameter("patientVal").equals("")){
			patientId=request.getParameter("patientVal");
		}
		if(request.getParameter("patientNam")!=null && !request.getParameter("patientNam").equals("")){
			patientName=request.getParameter("patientNam");
		}
		if(request.getParameter("locationID")!=null && !request.getParameter("locationID").equals("")){
			location=request.getParameter("locationID");
			if(location.equalsIgnoreCase("JIMS College")){
				locationVal=1002;
			}else{
				locationVal=1003;
			}
		}
		if(request.getParameter("lastEpisodeId")!=null && !request.getParameter("lastEpisodeId").equals("")){
			lastEpiId=request.getParameter("lastEpisodeId");
		}
		if(request.getParameter("lastEpisodeDate")!=null && !request.getParameter("lastEpisodeDate").equals("")){
			lastEpiDate=request.getParameter("lastEpisodeDate");
		}
		if(request.getParameter("caseSheetVal")!=null && !request.getParameter("caseSheetVal").equals("")){
			caseSheetID=request.getParameter("caseSheetVal");
		}
		if(request.getParameter("lastEpisodeFromDate")!=null && !request.getParameter("lastEpisodeFromDate").equals("")){
			lastEpisodeFromDate=request.getParameter("lastEpisodeFromDate");
		}
		if(request.getParameter("lastEpisodeToDate")!=null && !request.getParameter("lastEpisodeToDate").equals("")){
			lastEpisodeToDate=request.getParameter("lastEpisodeToDate");
		}
		Date lastEpisodeDate=null;
		if(lastEpiDate != null && !lastEpiDate.equals("")) {
			lastEpisodeDate			=	util.convertStringToDateFormat(lastEpiDate);
		}
		Date lastEpiFromDate			=	null;
		Date lastEpiToDate				=	null;
		if(lastEpisodeFromDate != null && !lastEpisodeFromDate.equals("")) {
			lastEpiFromDate			=	util.convertStringToDateFormat(lastEpisodeFromDate);
		}
		if(lastEpisodeToDate != null && !lastEpisodeToDate.equals("")) {
			lastEpiToDate				=	util.convertStringToDateFormat(lastEpisodeToDate);
		}
		
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFileCreationDetails(fromDate, toDate,patientId,patientName,locationVal,lastEpiId,lastEpisodeDate,caseSheetID,lastEpiFromDate,lastEpiToDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		int i=1;
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(i+""));
				row.add(new JsonPrimitive(ed[0].toString()));
				
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>4 && ed[4]!=null){
					Date date=(Date)ed[4];
					row.add(new JsonPrimitive(sdf1.format(date)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>5 && ed[5]!=null){
					String locID=ed[5].toString();
					if(locID.equals("1002")){
						row.add(new JsonPrimitive("JIMS College"));
					}else{
						row.add(new JsonPrimitive("JIMS Hospital"));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[6]!=null){
					String status=ed[6].toString();
					if(status.equals("1")){
						row.add(new JsonPrimitive("Active"));
					}
				 }else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>7 && ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				 }else{
					row.add(new JsonPrimitive(""));
				}				
				data.add(row);
				i++;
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
	public ActionForward searchInactiveFileCreationDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchInactiveFileCreationDetails Method :-----");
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
		String patientId="";
		String patientName="";
		String location="";
		Integer locationVal=0;
		String lastEpiId="";
		String lastEpiDate="";
		String caseSheetID="";
		String lastEpisodeFromDate="";
		String lastEpisodeToDate="";
		
		if(request.getParameter("patientVal")!=null && !request.getParameter("patientVal").equals("")){
			patientId=request.getParameter("patientVal");
		}
		if(request.getParameter("patientNam")!=null && !request.getParameter("patientNam").equals("")){
			patientName=request.getParameter("patientNam");
		}
		if(request.getParameter("locationID")!=null && !request.getParameter("locationID").equals("")){
			location=request.getParameter("locationID");
			if(location.equalsIgnoreCase("JIMS College")){
				locationVal=1002;
			}else{
				locationVal=1003;
			}
		}
		if(request.getParameter("lastEpisodeId")!=null && !request.getParameter("lastEpisodeId").equals("")){
			lastEpiId=request.getParameter("lastEpisodeId");
		}
		if(request.getParameter("lastEpisodeDate")!=null && !request.getParameter("lastEpisodeDate").equals("")){
			lastEpiDate=request.getParameter("lastEpisodeDate");
		}
		if(request.getParameter("caseSheetVal")!=null && !request.getParameter("caseSheetVal").equals("")){
			caseSheetID=request.getParameter("caseSheetVal");
		}
		if(request.getParameter("lastEpisodeFromDate")!=null && !request.getParameter("lastEpisodeFromDate").equals("")){
			lastEpisodeFromDate=request.getParameter("lastEpisodeFromDate");
		}
		if(request.getParameter("lastEpisodeToDate")!=null && !request.getParameter("lastEpisodeToDate").equals("")){
			lastEpisodeToDate=request.getParameter("lastEpisodeToDate");
		}
		Date lastEpisodeDate=null;
		if(lastEpiDate != null && !lastEpiDate.equals("")) {
			lastEpisodeDate			=	util.convertStringToDateFormat(lastEpiDate);
		}
		Date lastEpiFromDate			=	null;
		Date lastEpiToDate				=	null;
		if(lastEpisodeFromDate != null && !lastEpisodeFromDate.equals("")) {
			lastEpiFromDate			=	util.convertStringToDateFormat(lastEpisodeFromDate);
		}
		if(lastEpisodeToDate != null && !lastEpisodeToDate.equals("")) {
			lastEpiToDate				=	util.convertStringToDateFormat(lastEpisodeToDate);
		}
		SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-mm-dd");
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchInactiveFileCreationDetails(fromDate, toDate,patientId,patientName,locationVal,lastEpiId,lastEpisodeDate,caseSheetID,lastEpiFromDate,lastEpiToDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		int i=1;
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(i+""));
				row.add(new JsonPrimitive(ed[0].toString()));
				
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>4 && ed[4]!=null){
					Date date=(Date)ed[4];
					row.add(new JsonPrimitive(sdf1.format(date)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>5 && ed[5]!=null){
					String locID=ed[5].toString();
					if(locID.equals("1002")){
						row.add(new JsonPrimitive("JIMS College"));
					}else{
						row.add(new JsonPrimitive("JIMS Hospital"));
					}
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>6 && ed[6]!=null){
					String status=ed[6].toString();
					if(status.equals("0")){
						row.add(new JsonPrimitive("In-Active"));
					}
				 }else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>7 && ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				 }else{
					row.add(new JsonPrimitive(""));
				}				
				data.add(row);
				i++;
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
	public ActionForward updateFileDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: updateFileDetails Method :-----");
		
		try{
				HttpSession session							=	request.getSession(false);
				long serverTime 							=	System.currentTimeMillis(); 
				java.util.Date resultdate 					=	new java.util.Date(serverTime);
				boolean flag= false;
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				String str      ="";
				FileCreationTbl bean	= null;
				String fileNo	=	"";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(request.getParameter("fileNo")!=null && !request.getParameter("fileNo").equalsIgnoreCase("")){
					fileNo	= request.getParameter("fileNo");
				}
				synchronized (this) {
					if(fileNo!=null && !fileNo.equalsIgnoreCase(""))
						bean	=	(FileCreationTbl)util.getObject("FileCreationTbl", "fileCreationId","",Integer.parseInt(fileNo),0l); 
					if(bean!=null && !bean.equals("")){
						if(request.getParameter("caseSheetId")!=null && !request.getParameter("caseSheetId").equals("")){
							bean.setCaseSheetId(request.getParameter("caseSheetId"));
						}
						if(request.getParameter("fileStatus")!=null && !request.getParameter("fileStatus").equals("")){
							if(request.getParameter("fileStatus").equals("1")){
								bean.setFileStatus((byte)1);
							}else{
								bean.setFileStatus((byte)0);
							}
							
						}
						bean.setUpdatedBy(genBy);
						bean.setUpdatedDate(resultdate);
						
						flag	=util.update(bean);
					}
					if(flag){
						str= "File Details Updated Successfully";
					}else{
						str="Failed To Update";
					}
					response.setContentType("text/html");
					response.getWriter().print(str.toString());
				    PrintWriter out 				= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()){
				    	return mapping.findForward("success1");
				    } else {
				    	return null;
				    }	
				}
				
		} catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
	}
	public ActionForward updateFileDetailsInActive(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: updateFileDetailsInActive Method :-----");
		
		try{
				HttpSession session							=	request.getSession(false);
				long serverTime 							=	System.currentTimeMillis(); 
				java.util.Date resultdate 					=	new java.util.Date(serverTime);
				boolean flag= false;
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				String str      ="";
				FileCreationTbl bean	= null;
				String fileNo	=	"";
				if(user.getEmpDetailsTbl()!=null){
					genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(request.getParameter("fileNo")!=null && !request.getParameter("fileNo").equalsIgnoreCase("")){
					fileNo	= request.getParameter("fileNo");
				}
				synchronized (this) {
					if(fileNo!=null && !fileNo.equalsIgnoreCase(""))
						bean	=	(FileCreationTbl)util.getObject("FileCreationTbl", "fileCreationId","",Integer.parseInt(fileNo),0l); 
					if(bean!=null && !bean.equals("")){
						if(request.getParameter("caseSheetId")!=null && !request.getParameter("caseSheetId").equals("")){
							bean.setCaseSheetId(request.getParameter("caseSheetId"));
						}
						if(request.getParameter("fileStatus")!=null && !request.getParameter("fileStatus").equals("")){
							if(request.getParameter("fileStatus").equals("1")){
								bean.setFileStatus((byte)1);
							}else{
								bean.setFileStatus((byte)0);
							}
							
						}
						bean.setUpdatedBy(genBy);
						bean.setUpdatedDate(resultdate);
						
						flag	=util.update(bean);
					}
					if(flag){
						request.setAttribute("status","File Details Updated Successfully");
					}else{
						request.setAttribute("status","Failed To Update");
					}
					/*response.setContentType("text/html");
					response.getWriter().print(str.toString());
				    PrintWriter out 				= 	response.getWriter();
				    out.flush();*/
				    if(!response.isCommitted()){
				    	return mapping.findForward("success2");
				    } else {
				    	return null;
				    }	
				}
				
		} catch (JsonIOException e) {
				util.printStackTraceMessage(e);
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
	}
public ActionForward fetch(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception  {
		
		String caseSheetId ="";
		if(request.getParameter("caseSheetId")!=null && !request.getParameter("caseSheetId").equals("")){
			caseSheetId=request.getParameter("caseSheetId");
		}
		String str="false";
		int listSize						=	0;
			try{
					Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
					session.beginTransaction();
					ArrayList list				=	(ArrayList) session.createQuery("from FileCreationTbl where caseSheetId="+caseSheetId+" ").list();
					Long size				=   (Long)session.createQuery(list.toString()).uniqueResult();
					if(size!=null){
					 listSize			=	size.intValue();
					}
					if(listSize>0){
						str="true";
					}
				    session.getTransaction().commit();
					response.setContentType("text/html");
					response.getWriter().print(str);
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
	}catch(Exception e){
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
	
}
/*public ActionForward saveConfirm(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception  {
	
	String caseSheetId ="";
	if(request.getParameter("caseSheetId")!=null && !request.getParameter("caseSheetId").equals("")){
		caseSheetId=request.getParameter("caseSheetId");
	}
	String str="false";
	int listSize						=	0;
		try{
				Session session  	=	HibernateUtil.getSessionFactory().getCurrentSession();			
				session.beginTransaction();
				ArrayList list				=	(ArrayList) session.createQuery("from FileCreationTbl where caseSheetId="+caseSheetId+" ").list();
				Long size				=   (Long)session.createQuery(list.toString()).uniqueResult();
				if(size!=null){
				 listSize			=	size.intValue();
				}
				if(listSize>0){
					str="true";
				}
			    session.getTransaction().commit();
				response.setContentType("text/html");
				response.getWriter().print(str);
				PrintWriter out 	= 	response.getWriter();
				out.flush();
				if(!response.isCommitted()) {
					return mapping.findForward("success");
				} else {
					return null;
				}
}catch(Exception e){
	log.error(e);
	response.setContentType("text/html");
	response.getWriter().print(e.getMessage());
	return mapping.findForward("failure");
}

}*/
public ActionForward searchRequestData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: searchRequestData Method :-----");
	Collection<Object[]> list	=	new ArrayList<Object[]>();
	String fromDate1		=	request.getParameter("fromDate");
	String toDate1			=	request.getParameter("toDate");
	Date fromDate			=	null;
	Date toDate				=	null;
	SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-mm-dd");
	if(fromDate1 != null && !fromDate1.equals("")) {
		fromDate			=	util.convertStringToDateFormat(fromDate1);
	}
	if(toDate1 != null && !toDate1.equals("")) {
		toDate				=	util.convertStringToDateFormat(toDate1);
	}
	String patientId="";
	String patientName="";
	String location="";
	Integer locationVal=0;
	String lastEpiId="";
	String lastEpiDate="";
	String caseSheetID="";
	String lastEpisodeFromDate="";
	String lastEpisodeToDate="";
	
	if(request.getParameter("patientVal")!=null && !request.getParameter("patientVal").equals("")){
		patientId=request.getParameter("patientVal");
	}
	if(request.getParameter("patientNam")!=null && !request.getParameter("patientNam").equals("")){
		patientName=request.getParameter("patientNam");
	}
	if(request.getParameter("locationID")!=null && !request.getParameter("locationID").equals("")){
		location=request.getParameter("locationID");
		if(location.equalsIgnoreCase("JIMS College")){
			locationVal=1002;
		}else{
			locationVal=1003;
		}
	}
	if(request.getParameter("lastEpisodeId")!=null && !request.getParameter("lastEpisodeId").equals("")){
		lastEpiId=request.getParameter("lastEpisodeId");
	}
	if(request.getParameter("lastEpisodeDate")!=null && !request.getParameter("lastEpisodeDate").equals("")){
		lastEpiDate=request.getParameter("lastEpisodeDate");
	}
	if(request.getParameter("caseSheetVal")!=null && !request.getParameter("caseSheetVal").equals("")){
		caseSheetID=request.getParameter("caseSheetVal");
	}
	if(request.getParameter("lastEpisodeFromDate")!=null && !request.getParameter("lastEpisodeFromDate").equals("")){
		lastEpisodeFromDate=request.getParameter("lastEpisodeFromDate");
	}
	if(request.getParameter("lastEpisodeToDate")!=null && !request.getParameter("lastEpisodeToDate").equals("")){
		lastEpisodeToDate=request.getParameter("lastEpisodeToDate");
	}
	Date lastEpisodeDate=null;
	if(lastEpiDate != null && !lastEpiDate.equals("")) {
		lastEpisodeDate			=	util.convertStringToDateFormat(lastEpiDate);
	}
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchRequestData(fromDate, toDate,patientId,patientName,locationVal,lastEpiId,lastEpisodeDate,caseSheetID, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
	list					=	ep.getObjects();
	int iTotalRecords; 
	int iTotalDisplayRecords;
	JsonArray data 			= 	new JsonArray(); 
	iTotalRecords 			= 	ep.getPageCount();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	int i=1;
	try {
		JsonObject jsonResponse = 	new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		for(Object[] ed : list) {
			JsonArray row 	= 	new JsonArray();
			row.add(new JsonPrimitive(i+""));
			row.add(new JsonPrimitive(ed[0].toString()));
			
			if(ed.length>1 && ed[1]!=null){
				row.add(new JsonPrimitive(ed[1].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>2 && ed[2]!=null){
				row.add(new JsonPrimitive(ed[2].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>3 && ed[3]!=null){
				row.add(new JsonPrimitive(ed[3].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>4 && ed[4]!=null){
				Date date=(Date)ed[4];
				row.add(new JsonPrimitive(sdf1.format(date)));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>5 && ed[5]!=null){
				String locID=ed[5].toString();
				if(locID.equals("1002")){
					row.add(new JsonPrimitive("JIMS College"));
				}else{
					row.add(new JsonPrimitive("JIMS Hospital"));
				}
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
			 }else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>7 && ed[7]!=null){
				String status=ed[7].toString();
				if(status.equals("1")){
					row.add(new JsonPrimitive("Active"));
				}else{
					row.add(new JsonPrimitive("In-Active"));
				}
			 }else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>8 && ed[8]!=null){
				row.add(new JsonPrimitive(ed[8].toString()));
			 }else{
				row.add(new JsonPrimitive(""));
			}	
			data.add(row);
			i++;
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
public ActionForward saveConfirm(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
	try{
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			HttpSession session							=	request.getSession(false);
			String[] splited = null;
			String tansferedToLoc="";
			String fileStatus="";
			String requestedBy="";
			String toLocationReq="";
			String raisedByReq="";
			String requestedTo="";
			String locationID="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-mm-dd");
			java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			synchronized (this) {
				String totRows			=	"";
				if(request.getParameter("toLocationCon")!=null && !request.getParameter("toLocationCon").equals("")){
					tansferedToLoc	=	request.getParameter("toLocationCon");
					if(tansferedToLoc.equalsIgnoreCase("JIMS College")){
						tansferedToLoc="1002";
					}else{
						tansferedToLoc="1003";
					}
				}
				if(request.getParameter("toLocationReq")!=null && !request.getParameter("toLocationReq").equals("")){
					toLocationReq	=	request.getParameter("toLocationReq");
					if(toLocationReq.equalsIgnoreCase("JIMS College")){
						toLocationReq="1002";
					}else{
						toLocationReq="1003";
					}
				}
				if(request.getParameter("fileStatus")!=null && !request.getParameter("fileStatus").equals("")){
					fileStatus	=	request.getParameter("fileStatus");
				}
				if(request.getParameter("requestedBy")!=null && !request.getParameter("requestedBy").equals("")){
					requestedBy	=	request.getParameter("requestedBy");
				}
				if(request.getParameter("raisedByReq")!=null && !request.getParameter("raisedByReq").equals("")){
					raisedByReq	=	request.getParameter("raisedByReq");
				}
				if(request.getParameter("requestedTo")!=null && !request.getParameter("requestedTo").equals("")){
					requestedTo	=	request.getParameter("requestedTo");
				}
				if(request.getParameter("locationID")!=null && !request.getParameter("locationID").equals("")){
					locationID	=	request.getParameter("locationID");
				}
				if(request.getParameter("testValues")!=null && !request.getParameter("testValues").equals("")) {
					totRows					=	request.getParameter("testValues");
					splited = totRows.split(",");
				}
				boolean updateFlag=false;
				boolean updateFlagReq=false;
				if(splited!=null && !splited.equals("") && splited.length>0){
					for(String st:splited){
						FileCreationTbl ftt=(FileCreationTbl)util.getObject("FileCreationTbl", "fileCreationId", st, 0, 0l);
					if(ftt!=null){
						if(fileStatus.equalsIgnoreCase("fileTransfer")){
							if(ftt!=null){
								ftt.setRequestedBy(requestedBy);
								ftt.setTransferDate(resultdate);
								ftt.setTransferTime(resultdate);
								ftt.setIsTransfer((byte)1);
								ftt.setTransferToLoc(tansferedToLoc);
								ftt.setTransferBy(genBy);
								ftt.setLocationId(Integer.parseInt(tansferedToLoc));
								updateFlag	=	util.update(ftt);
							}
						}else{
								ftt.setRequestedTo(requestedTo);
								ftt.setRaisedBy(raisedByReq);
								ftt.setRaisedDate(resultdate);
								ftt.setRaisedTime(resultdate);
								ftt.setIsRequest((byte)1);
								ftt.setIsRejected((byte)0);
								ftt.setReqToLoc(toLocationReq);
								updateFlagReq	=	util.update(ftt);
						}
					 }
					}
				}
				 if(updateFlag) {    
					request.setAttribute("status","File Transfer Details Updated Successfully");
			     }else if(updateFlagReq){
					request.setAttribute("status","File Requested Successfully");
				 }else{
					 request.setAttribute("status","File Transfer/Request Failed");
				 }
				}
			}
			else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
public ActionForward saveConfirmRequest(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
	try{
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			HttpSession session							=	request.getSession(false);
			String[] splited = null;
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			synchronized (this) {
				String totRows			=	"";
				if(request.getParameter("testValues")!=null && !request.getParameter("testValues").equals("")) {
					totRows					=	request.getParameter("testValues");
					splited = totRows.split(",");
				}
				boolean updateFlag=false;
				
				if(splited!=null && !splited.equals("") && splited.length>0){
					for(String st:splited){
						FileCreationTbl ftt=(FileCreationTbl)util.getObject("FileCreationTbl", "fileCreationId", st, 0, 0l);
					if(ftt!=null){
						ftt.setIsConfirmReq((byte)1);
						if(ftt.getReqToLoc()!=null){
						ftt.setLocationId(Integer.parseInt(ftt.getReqToLoc()));
						}
						ftt.setIsRequest((byte)2);
						updateFlag=util.update(ftt);
						
					 }
					}
				}
				 if(updateFlag) {    
					request.setAttribute("status","File Request confirm Updated Successfully");
			     }else{
					 request.setAttribute("status","File Request confirm Failed");
				 }
				}
			}
			else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
public ActionForward saveReject(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
	try{
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			HttpSession session							=	request.getSession(false);
			String[] splited = null;
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			synchronized (this) {
				String totRows			=	"";
				if(request.getParameter("testValues")!=null && !request.getParameter("testValues").equals("")) {
					totRows					=	request.getParameter("testValues");
					splited = totRows.split(",");
				}
				boolean updateFlag=false;
				
				if(splited!=null && !splited.equals("") && splited.length>0){
					for(String st:splited){
						FileCreationTbl ftt=(FileCreationTbl)util.getObject("FileCreationTbl", "fileCreationId", st, 0, 0l);
					if(ftt!=null){
						ftt.setIsRejected((byte)1);
						ftt.setFileStatus((byte)1);
						ftt.setIsRequest((byte)2);
						updateFlag=util.update(ftt);
						
					 }
					}
				}
				 if(updateFlag) {    
					request.setAttribute("status","File Request rejected Updated Successfully");
			     }else{
					 request.setAttribute("status","File Request rejected Failed");
				 }
				}
			}
			else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
public ActionForward searchFileTransferRequest(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: searchFileTransferRequest Method :-----");
	Collection<Object[]> list	=	new ArrayList<Object[]>();
	String fromDate1		=	request.getParameter("fromDate");
	String toDate1			=	request.getParameter("toDate");
	Date fromDate			=	null;
	Date toDate				=	null;
	SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-MM-dd");
	if(fromDate1 != null && !fromDate1.equals("")) {
		fromDate			=	util.convertStringToDateFormat(fromDate1);
	}
	if(toDate1 != null && !toDate1.equals("")) {
		toDate				=	util.convertStringToDateFormat(toDate1);
	}
	String patientId="";
	String patientName="";
	String locationVal="";
	String lastEpiId="";
	String lastEpiDate="";
	String caseSheetID="";
	String lastEpisodeFromDate="";
	String lastEpisodeToDate="";
	
	if(request.getParameter("patientVal")!=null && !request.getParameter("patientVal").equals("")){
		patientId=request.getParameter("patientVal");
	}
	if(request.getParameter("patientNam")!=null && !request.getParameter("patientNam").equals("")){
		patientName=request.getParameter("patientNam");
	}
	if(request.getParameter("locationID")!=null && !request.getParameter("locationID").equals("")){
		locationVal=request.getParameter("locationID");
	}
	if(request.getParameter("lastEpisodeId")!=null && !request.getParameter("lastEpisodeId").equals("")){
		lastEpiId=request.getParameter("lastEpisodeId");
	}
	if(request.getParameter("lastEpisodeDate")!=null && !request.getParameter("lastEpisodeDate").equals("")){
		lastEpiDate=request.getParameter("lastEpisodeDate");
	}
	if(request.getParameter("caseSheetVal")!=null && !request.getParameter("caseSheetVal").equals("")){
		caseSheetID=request.getParameter("caseSheetVal");
	}
	if(request.getParameter("lastEpisodeFromDate")!=null && !request.getParameter("lastEpisodeFromDate").equals("")){
		lastEpisodeFromDate=request.getParameter("lastEpisodeFromDate");
	}
	if(request.getParameter("lastEpisodeToDate")!=null && !request.getParameter("lastEpisodeToDate").equals("")){
		lastEpisodeToDate=request.getParameter("lastEpisodeToDate");
	}
	Date lastEpisodeDate=null;
	if(lastEpiDate != null && !lastEpiDate.equals("")) {
		lastEpisodeDate			=	util.convertStringToDateFormat(lastEpiDate);
	}
	Date lastEpiFromDate			=	null;
	Date lastEpiToDate				=	null;
	if(lastEpisodeFromDate != null && !lastEpisodeFromDate.equals("")) {
		lastEpiFromDate			=	util.convertStringToDateFormat(lastEpisodeFromDate);
	}
	if(lastEpisodeToDate != null && !lastEpisodeToDate.equals("")) {
		lastEpiToDate				=	util.convertStringToDateFormat(lastEpisodeToDate);
	}
	
	
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchFileTransferRequest(fromDate, toDate,patientId,patientName,locationVal,lastEpiId,lastEpisodeDate,caseSheetID,lastEpiFromDate,lastEpiToDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
	list					=	ep.getObjects();
	int iTotalRecords; 
	int iTotalDisplayRecords;
	JsonArray data 			= 	new JsonArray(); 
	iTotalRecords 			= 	ep.getPageCount();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	int i=1;
	try {
		JsonObject jsonResponse = 	new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		
		for(Object[] ed : list) {
			JsonArray row 	= 	new JsonArray();
			row.add(new JsonPrimitive(i+""));
			row.add(new JsonPrimitive(ed[0].toString()));
			
			if(ed.length>1 && ed[1]!=null){
				row.add(new JsonPrimitive(ed[1].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>2 && ed[2]!=null){
				row.add(new JsonPrimitive(ed[2].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>3 && ed[3]!=null){
				row.add(new JsonPrimitive(ed[3].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>4 && ed[4]!=null){
				Date date=(Date)ed[4];
				row.add(new JsonPrimitive(sdf1.format(date)));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>5 && ed[5]!=null){
				String locID=ed[5].toString();
				if(locID.equals("1002")){
					row.add(new JsonPrimitive("JIMS College"));
				}else{
					row.add(new JsonPrimitive("JIMS Hospital"));
				}
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>6 && ed[6]!=null){
				String status=ed[6].toString();
				if(status.equals("1")){
					row.add(new JsonPrimitive("Active"));
				}
			 }else{
				row.add(new JsonPrimitive(""));
			}
			if(ed.length>7 && ed[7]!=null){
				row.add(new JsonPrimitive(ed[7].toString()));
			 }else{
				row.add(new JsonPrimitive(""));
			}				
			data.add(row);
			i++;
		}
		jsonResponse.add("aaData", data);
		response.getWriter().print(jsonResponse.toString());
		request.setAttribute("countOfNumber", iTotalRecords);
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

@SuppressWarnings({ "unused", "unchecked", "rawtypes" })
public ActionForward saveFromExcelSheet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	
	try{
		FileCreationTbl bean 				= 	(FileCreationTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			HttpSession session							=	request.getSession(false);
			boolean saveFlag 					=	false;
			FileCreationTbl fct              	=	null;
			PatientDetailsTbl pdt				=	null;
			EpisodeDetailsTbl edt               =   null;
			String locationId					=	"";
			boolean DuplicatedFlag				=	false;
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-mm-dd");
			java.util.Date resultdate 	=	new java.util.Date(System.currentTimeMillis());
			String genBy				=	user.getUserName()+"-";
			String patientId 			=	"";
			String patientName  		=	"";
			String caseSheetId 			=	"";
			FileOutputStream outputStream= null;
			FileInputStream fis = null;
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			String filName="";
			ArrayList<Object[]> al = new ArrayList();
			synchronized (this) {
				fct =   new FileCreationTbl();
				edt =   new EpisodeDetailsTbl();
				try  
			    {
					if(bean!=null && bean.getFile()!=null && !bean.getFile().equals("")){
						FormFile myFile 					= 	bean.getFile();
						 String fileName = myFile.getFileName();
							  String filePath = request.getSession().getServletContext().getRealPath("/") + "Upload";
							  File folder = new File(filePath);
								if (!folder.exists()) {
									folder.mkdir();
								}
							  File newFile = new File(filePath, fileName);
						      outputStream = new FileOutputStream(newFile);
						      outputStream.write(myFile.getFileData());
						if(myFile != null && !myFile.getFileName().equals("")) {
							File file = new File(filePath+"/"+fileName);
						    fis = new FileInputStream(file);
						    XSSFWorkbook wb = new XSSFWorkbook(fis);   
						    XSSFSheet sheet = wb.getSheetAt(0);
						    Row headerRow = sheet.getRow(0);
						    if (headerRow == null || headerRow.getPhysicalNumberOfCells() != NeuraConstants.FileUploadSheetTemplate.size()) {
						        request.setAttribute("status", "Please upload a valid Excel with the following columns: " + NeuraConstants.FileUploadSheetTemplate.toString());
						        myFile.destroy();
						        if (file.exists()) file.delete();
						        if (folder.exists()) folder.delete();
						        return mapping.findForward("success");
						    }

						    for (int i = 0; i < NeuraConstants.FileUploadSheetTemplate.size(); i++) {
						        Cell headerCell = headerRow.getCell(i);
						        if (headerCell == null || !NeuraConstants.FileUploadSheetTemplate.get(i).equalsIgnoreCase(headerCell.getStringCellValue().trim().replaceAll("\\s+", "_"))) {
						            request.setAttribute("status", "Please upload a valid Excel with the following columns: " + NeuraConstants.FileUploadSheetTemplate.toString());
						            myFile.destroy();
						            if (file.exists()) file.delete();
						            if (folder.exists()) folder.delete();
						            return mapping.findForward("success");
						        }
						    }
						    if(sheet.getLastRowNum()<=0) {
                            if (headerRow == null ||
                                headerRow.getCell(0) == null ||
                                headerRow.getCell(1) == null ||
                                headerRow.getCell(2) == null ||
                                !"Patient ID".equalsIgnoreCase(headerRow.getCell(0).getStringCellValue().trim()) ||
                                !"Patient Name".equalsIgnoreCase(headerRow.getCell(1).getStringCellValue().trim()) ||
                                !"Case Sheet ID".equalsIgnoreCase(headerRow.getCell(2).getStringCellValue().trim())) {

                                request.setAttribute("status", "No data in the excel");
                                myFile.destroy();
                                if (file.exists()) file.delete();
                                if (folder.exists()) folder.delete();
                                return mapping.findForward("success");
                            }
						    }
					    for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
					  	 Row row = sheet.getRow(rowIndex);
					  	  if (row != null && !row.equals("")) {
					  		  
						  	  Cell cell1 = row.getCell(0);
						  	  Cell cell2 = row.getCell(1);
						  	  Cell cell3 = row.getCell(2);
						  	  
						  	    if(cell1 != null && !cell1.equals(""))
						  	    {
						  	    	 patientId = cell1.getStringCellValue();
						  	    }
						  	    if(cell2 != null && !cell2.equals("")) 
						  	    {
						  	    	 patientName = cell2.getStringCellValue();
						  	    }
						  	    if(cell3 != null && !cell3.equals("")) 
						  	  	{
						  	    	 caseSheetId = cell3.toString();
						  	    	 if(caseSheetId.contains(".")){
						  	    		 int ind=caseSheetId.indexOf(".");
						  	    		 caseSheetId=caseSheetId.substring(0, ind);
						  	    	 }
						  	  	}
						  	  if(request.getParameter("locationID")!=null && !request.getParameter("locationID").equals("")){
									locationId=request.getParameter("locationID");
								}
								if(locationId!=null && locationId.length()>0){
									fct.setLocationId(Integer.parseInt(locationId));
								}
								if(patientId!=null && !patientId.equalsIgnoreCase("")){
									pdt			=	new PatientDetailsTbl();
									pdt.setPatientId(patientId);
									fct.setPatientDetailsTbl(pdt);
								}
								if(patientName!=null && !patientName.equalsIgnoreCase("")){
									fct.setPatientName(patientName);
								}
								ArrayList alis = null;
								if(caseSheetId!=null && !caseSheetId.equals("")){
									fct.setCaseSheetId(caseSheetId);
									//alis = util.fetch(caseSheetId);
								}
								fct.setIsRequest((byte)0);
								fct.setIsTransfer((byte)0);
								fct.setIsRejected((byte)0);
								fct.setIsConfirmReq((byte)0);
								fct.setFileStatus((byte)1);
				                fct.setGenDate(resultdate);
				                fct.setGenDateTime(resultdate);
				                fct.setGenBy(genBy);
				                fct.setStatus((byte)1);
								if(patientId!=null){
									al	=	util.getPatientFiles(patientId);
									if(al!=null){
										for(Object[] l : al) {
										if(l.length>2 && l[2]!=null){
											edt.setEpisodeId(l[2].toString());
											fct.setEpisodeDetailsTbl(edt);
										}
										if(l.length>3 && l[3]!=null){
											Date dt=(Date) l[3];
											fct.setLastEpisodeDate(dt);
										}
									  }
									}
								}
				                if(fct!=null && al!=null && al.size()>0){
				                		saveFlag			 =	dao.save(fct);
				                }
					  	    }
					  	  }
					    myFile.destroy();
					    if(file.delete())
					    folder.delete();
					   }
					}
			    }
				
			    catch(Exception e)  
			    {
			    util.printStackTraceMessage(e);
			    log.error(e);
			    }
				finally{
					if (outputStream != null) {
				          outputStream.close();
				      }
					if (fis != null) {
						fis.close();
				     }
				}
				}
			 if(saveFlag) {    
					request.setAttribute("status","File Tracking Details Saved Successfully");
			 }else{
					request.setAttribute("status","Failed To Save File Tracking Details");
				 }
				}
			else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
public ActionForward downloadSampleExcelTemplate(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) throws Exception {
	log.info("=======: downloadSampleExcelTemplate :======");
	HttpSession session =	request.getSession(false);
	try {
		XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = 	null;
	  if(request.getParameter("transcationName")!=null && request.getParameter("transcationName").equalsIgnoreCase("FileUploadSheetTemplate")){
		  sheet			=	workbook.createSheet("FileUploadSheetTemplate");
	  }
        
        XSSFRow headerRow = sheet.createRow(0);
        
        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
        headerStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
        headerStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
        headerStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
        headerStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
        headerStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
        headerStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
        
        XSSFFont headerFont = workbook.createFont();
        headerFont.setFontHeightInPoints((short) 12);
        headerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
        headerStyle.setFont(headerFont);
        if(request.getParameter("transcationName")!=null && request.getParameter("transcationName").equalsIgnoreCase("FileUploadSheetTemplate")){
        	int i=0;
	        for (String header : NeuraConstants.FileUploadSheetTemplate) {
	        	Cell headerCell = headerRow.createCell(i);
	            headerCell.setCellValue(header);
	            headerCell.setCellStyle(headerStyle);
	        	i++;
			}
	        
	        //Setting Auto Column Width
	        for (int j = 0; j < NeuraConstants.FileUploadSheetTemplate.size(); j++) {
	            sheet.autoSizeColumn(j);
	            sheet.setColumnWidth(j,sheet.getColumnWidth(j)*17/10);
	        }
	        
			response.setHeader("Content-Disposition", "attachment; filename=File_UploadSheet_Template.xls");
		  }
        
        ServletOutputStream out = response.getOutputStream();
        workbook.write(out);
        out.flush();
        out.close();
	} catch (Exception e) {
		log.error(e);
		util.printStackTraceMessage(e);
	}
	if(!response.isCommitted()){
    	return mapping.findForward("success");
    } else {
    	return null;
    }
}
}