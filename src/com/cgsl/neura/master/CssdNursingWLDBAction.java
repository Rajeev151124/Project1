package com.cgsl.neura.master;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.CssdRequestDetailsTbl;
import com.cgsl.neura.bean.CssdSendSetDetailsTbl;
import com.cgsl.neura.bean.MasterSterilizationTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * may 2015
 * @author shravani
 * @version
 */
@SuppressWarnings({"unchecked"})
public class CssdNursingWLDBAction extends DispatchAction {

		org.apache.log4j.Logger log			=	Logger.getLogger(CssdNursingWLDBAction.class);
		Utility util						=	Utility.getInstance();
		CssdNursingWLDAO dao					=	new CssdNursingWLDAO();
		SimpleDateFormat sdf2 				= 	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		SimpleDateFormat sdfdate			=	new SimpleDateFormat("dd/MM/yyyy");
		
	public ActionForward searchRequestSets(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			String fromDate1		=	request.getParameter("fromDate");
			String toDate1			=	request.getParameter("toDate");
			Date fromDate			=	null;
			Date toDate				=	null;
			String setName1 ="";
			String departmentName1 ="";
			Long setId1 =0l;
			String setCode1 ="";
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
				setName1 = request.getParameter("setName");
			}
			if(request.getParameter("setId1")!=null && !request.getParameter("setId1").equals("")){
				setId1 = Long.parseLong(request.getParameter("setId1"));
			}
			if(request.getParameter("setCode1")!=null && !request.getParameter("setCode1").equals("")){				
				setCode1 = request.getParameter("setCode1");
			}
			if(request.getParameter("departmentName1")!=null && !request.getParameter("departmentName1").equals("")){
				departmentName1 = request.getParameter("departmentName1");
			}
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchRequestSets(fromDate, toDate,setName1,departmentName1,setId1,setCode1,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
				for(Object[] ed : list) {
					JsonArray row 	= 	new JsonArray();
					
					//deprtmnt name
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//set name
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//set id
					if(ed[2]!=null && !ed[2].equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//set code
					if(ed[3]!=null && !ed[3].equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//request id
					if(ed[4]!=null && !ed[4].equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//quantity 
					if(ed[5]!=null&& !ed[5].equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//requstd by
					if(ed[6]!=null&& !ed[6].equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//type of sterlzn
					if(ed[7] !=null&& !ed[7].equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// reqst date & time
					if(ed[8]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)ed[8])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// issud date & time
					if(ed[9]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)ed[9])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//status
					if(ed[10]!= null && !ed[10].equals("")){
						row.add(new JsonPrimitive(ed[10].toString()));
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
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
	public ActionForward searchRejectSets(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			String fromDate1		=	request.getParameter("fromDate");
			String toDate1			=	request.getParameter("toDate");
			Date fromDate			=	null;
			Date toDate				=	null;
			String setName2 ="";
			String departmentName2 ="";
			Long setId2 =0l;
			String setCode2 ="";
			Long sendSetID =0l;
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			if(request.getParameter("setName2")!=null && !request.getParameter("setName2").equals("")){
				setName2 = request.getParameter("setName2");
			}
			if(request.getParameter("setId2")!=null && !request.getParameter("setId2").equals("")){
				setId2 = Long.parseLong(request.getParameter("setId2"));
			}
			if(request.getParameter("setCode2")!=null && !request.getParameter("setCode2").equals("")){
				setCode2 = request.getParameter("setCode2");
			}
			if(request.getParameter("departmentName2")!=null && !request.getParameter("departmentName2").equals("")){
				departmentName2 = request.getParameter("departmentName2");
			}
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchRejectSets(fromDate, toDate,setName2,departmentName2,setId2,setCode2,sendSetID,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
				for(Object[] ed : list) {
					JsonArray row 	= 	new JsonArray();
					
					//deprtmnt name
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//set name
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//set id
					if(ed[2]!=null && !ed[2].equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//set code
					if(ed[9]!=null && !ed[9].equals("")){
						row.add(new JsonPrimitive(ed[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//sendSet id
					if(ed[3]!=null && !ed[3].equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//quantity 
					if(ed[4]!=null&& !ed[4].equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//rejected by
					if(ed[5]!=null&& !ed[5].equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//reason
					if(ed[6] !=null&& !ed[6].equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// reqst date & time
					if(ed[7]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)ed[7])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//status
					if(ed[8]!= null && !ed[8].equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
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
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
	 public ActionForward searchCssdMaterials(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		 
		    Collection<Object[]> list	=	new ArrayList<Object[]>();
		    String setId		=	request.getParameter("setId");
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
				if(param.iDisplayStart==0){
						pageNo				=	1;
					}else{
						pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
					}
			EntityWithPageCount ep	=	dao.searchCssdMaterilas(setId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
			list					=	ep.getObjects();
			int iTotalRecords; 
			int iTotalDisplayRecords;
			JsonArray data 			= 	new JsonArray(); 
			iTotalRecords 			= 	ep.getPageCount();
			iTotalDisplayRecords 	= 	ep.getPageCount();
			try {
				JsonObject jsonResponse = 	new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				int k=1;
				for(Object[] ed : list) {
					JsonArray row 	= 	new JsonArray();
					//sno
					row.add(new JsonPrimitive(k));
					//item desc
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// reference
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//quality
					if(ed[2]!=null){
						row.add(new JsonPrimitive(ed[2].toString()));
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
	public ActionForward resend(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		ArrayList<CssdSendSetDetailsTbl> sendList = null;
		try{
			if(request.getParameter("sendSetId")!=null && !request.getParameter("sendSetId").equals("")){
				sendList = (ArrayList<CssdSendSetDetailsTbl> )util.tableDetails("CssdSendSetDetailsTbl", "sendSetId", request.getParameter("sendSetId"));
				if(sendList!=null && sendList.size()>0){
					request.setAttribute("itemBean", sendList);
					request.setAttribute("buttonText","resend");
				}
			}
		}catch(Exception e){
			log.error(e);
		}
		request.setAttribute("itemBean", sendList);
		request.setAttribute("buttonText","resend");
		return mapping.findForward("resend");
	}
		
	
	public ActionForward dispalyreceivedSetsFromCSSD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
			ArrayList<CssdRequestDetailsTbl> reqList = null;
			try{
				if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
					reqList = (ArrayList<CssdRequestDetailsTbl> )util.tableDetails("CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"));
					if(reqList!=null && reqList.size()>0){
						request.setAttribute("itemBean", reqList);
					}
				}
			}catch(Exception e){
				log.error(e);
			}
			return mapping.findForward("dispalyreceivedSetsFromCSSD");
		}
	
	//sunayana
	public ActionForward saveReceivedSetsFromCSSD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		CssdRequestDetailsTbl cssdreq = null;
		try{
			String currentAction = "";
			String requestId = "";
			boolean updateFlag = false;
			if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
				requestId = request.getParameter("requestId");
				
				cssdreq = (CssdRequestDetailsTbl)util.getObjectWithTwoConditions("CssdRequestDetailsTbl", "requestId", requestId, "", "");
			}
			if(cssdreq!=null){
				
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					cssdreq.setRecievedBy(request.getParameter("loginBy"));
				}
				if(request.getParameter("recievedComments")!=null && !request.getParameter("recievedComments").equals("")){
					String comments = request.getParameter("recievedComments");    //sohaib
					String newcomm=comments.replaceAll("\\s+", " ");
					cssdreq.setRecievedComments(newcomm);
				}
				if(request.getParameter("status")!=null && !request.getParameter("status").equals("") && request.getParameter("status").equalsIgnoreCase("Accept")){
					currentAction = "Accepted";
					cssdreq.setRejectFlag("0");
					cssdreq.setRecievedDate(new java.util.Date(System.currentTimeMillis()));
				}else{
					currentAction = "Rejected";
					cssdreq.setRejectFlag("1");
					cssdreq.setRejectedDate(new java.util.Date(System.currentTimeMillis()));
				}
				cssdreq.setStatus(currentAction);
				
				updateFlag = util.update(cssdreq);
				
			}
			if(updateFlag){
				request.setAttribute("status","Saved successfully");
			}else{
				request.setAttribute("status","Failure");
			}
		}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
		}
		return mapping.findForward("dispalyreceivedSetsFromCSSD");
	}
	//Pallavi
	public ActionForward dispalyreturnToCSSD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
			ArrayList<CssdRequestDetailsTbl> reqList = null;
			try{
				if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
					reqList = (ArrayList<CssdRequestDetailsTbl> )util.tableDetails("CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"));
					if(reqList!=null && reqList.size()>0){
						request.setAttribute("itemBean", reqList);
					}
				}
			}catch(Exception e){
				log.error(e);
			}
			return mapping.findForward("dispalyreturnToCSSD");
		}
	public ActionForward saveReturnToCSSD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		CssdRequestDetailsTbl cssdreq = null;
		try{
			MasterSterilizationTbl  msteril				=	new MasterSterilizationTbl();
			String requestId 							= "";
			String usedQty								=	"";
			String typeSterilization					=	"";
			String nonusedQty							=	"";
			boolean updateFlag = false;
			if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
				requestId = request.getParameter("requestId");
				cssdreq = (CssdRequestDetailsTbl)util.getObjectWithTwoConditions("CssdRequestDetailsTbl", "requestId", requestId, "", "");
			}
			if(cssdreq!=null){
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					cssdreq.setRecievedBy(request.getParameter("loginBy"));
				}
				if(request.getParameter("typeSterilization")!=null && !request.getParameter("typeSterilization").equals("")){
					typeSterilization = request.getParameter("typeSterilization");
					msteril.setSterlId(Long.parseLong(typeSterilization));
					cssdreq.setMasterSterilizationTbl(msteril);
				}
				if(request.getParameter("usedQty")!=null && !request.getParameter("usedQty").equals("")){
					usedQty = request.getParameter("usedQty");
					cssdreq.setUsedQty(Long.parseLong(usedQty));
				}
				if(request.getParameter("nonusedQty")!=null && !request.getParameter("nonusedQty").equals("")){
					nonusedQty = request.getParameter("nonusedQty");
					cssdreq.setNonUsedQty(Long.parseLong(nonusedQty));
				}
				cssdreq.setStatus("Returned");
				
				updateFlag = util.update(cssdreq);
			}
			if(updateFlag){
				request.setAttribute("status","Sets Returned to CSSD successfully");
			}else{
				request.setAttribute("status","Failure");
			}
		}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
		}
		return mapping.findForward("dispalyreturnToCSSD");
	}
	
	//pallavi dispalyrecallToCSSD
	public ActionForward dispalyrecallToCSSD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String buttonText = "";
		try{
			ArrayList<CssdRequestDetailsTbl> list		=	new ArrayList<CssdRequestDetailsTbl>();
			if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
				list = util.tableDetails("CssdRequestDetailsTbl", "requestId", request.getParameter("requestId"));
				if(list!=null && list.size()>0){
					for (CssdRequestDetailsTbl bean : list) {
						if(bean.getStatus()!=null){
							buttonText = bean.getStatus();
						}
					}
				}
			}
			request.setAttribute("itemBean", list);
			request.setAttribute("buttonText",buttonText);
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("success");
		}
		return mapping.findForward("dispalyreturnToCSSD");
	  }
	public ActionForward saveRecallToCSSD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		CssdRequestDetailsTbl cssdreq = null;
		try{
			String requestId 							= "";
			String comments							=	"";
			boolean updateFlag = false;
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
				requestId = request.getParameter("requestId");
				cssdreq = (CssdRequestDetailsTbl)util.getObjectWithTwoConditions("CssdRequestDetailsTbl", "requestId", requestId, "", "");
			}
			if(cssdreq!=null){
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					cssdreq.setRecievedBy(request.getParameter("loginBy"));
				}
				
				
				if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
					comments = request.getParameter("comments");
					cssdreq.setResetComments(comments);
				}
				cssdreq.setGeneratedBy(genBy);
				cssdreq.setGeneratedDate(new Date(System.currentTimeMillis()));
				cssdreq.setStatus("RecallSucess");
				
				updateFlag = util.update(cssdreq);
			}
			if(updateFlag){
				request.setAttribute("status","Recall Set Sent successfully");
			}else{
				request.setAttribute("status","Failure");
			}
		}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
		}
		return mapping.findForward("dispalyreturnToCSSD");
	}
	
}