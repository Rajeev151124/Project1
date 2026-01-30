package com.cgsl.neura.inventory;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class SearchFromStoreToStoreDBAction  extends DispatchAction {
	
	
		Utility	util				=	Utility.getInstance();
		SearchFromStoreToStoreDAO dao	= new SearchFromStoreToStoreDAO();
		org.apache.log4j.Logger log	=	Logger.getLogger(SearchFromStoreToStoreDBAction.class);
		DateFormat timeFormatter	=	new SimpleDateFormat("hh:mm:ss");
		SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		
		public ActionForward searchStore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			String fromDate1			=	request.getParameter("fromDate");
			String toDate1				=	request.getParameter("toDate");
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			Integer loginUserStoreCode = 0;
			if(user.getMasterStoreTbl()!=null){
			loginUserStoreCode	=	user.getMasterStoreTbl().getStoreId();
			}
			Date fromDate				=	null;
			Date toDate					=	null;
			String fromStore 			=	"";
			String status 				= 	"";
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				fromStore = request.getParameter("fromStore");
			}
			
			
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			
			EntityWithPageCount ep	=	dao.searchStoreWise(fromDate, toDate,fromStore,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),loginUserStoreCode);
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
					
					//transfer id 
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from store
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//to store
					if(ed[2]!=null && !ed[2].equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//from store status
					if(ed[3]!=null && !ed[3].equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// to store status 
					if(ed[4]!=null && !ed[4].equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// generatede by
					if(ed[5]!=null && !ed[5].equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//required time
					if(ed[6]!=null && !ed[6].equals("")){
						row.add(new JsonPrimitive(sdf1.format((Date)ed[6])));
					}else{
						row.add(new JsonPrimitive(""));
					}					
					row.add(new JsonPrimitive(""));
					if(ed[7]!=null && !ed[7].equals("")) {
						String fromStoreID=ed[7].toString();
						if(fromStoreID.equals(loginUserStoreCode.toString())) {
					      row.add(new JsonPrimitive("1"));
						}else {
							row.add(new JsonPrimitive(""));
						}
					}
					row.add(new JsonPrimitive(""));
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
	
		
		public ActionForward printFromStore(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			String EmpCode   =   "";
			HttpSession session								=	request.getSession(false);
			try{
				String transferHeaderId 					= 	request.getParameter("transferHeaderId");
				String genby 								=  request.getParameter("genby"); 
				UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				if(user!=null){
					EmpCode=user.getEmpDetailsTbl().getEmpCode();
				}
				String tranId	=	dao.printFormStoreDetails(transferHeaderId,request,EmpCode,genby);
				request.setAttribute("printTransferHeaderId",tranId);
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				request.setAttribute("status","Failed to print");
			}
			return mapping.findForward("success");
		}	
		public ActionForward cancelRequestForStoreToStore(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			try{
				String transferHeaderId = "";
				String reason = "";
				if(request.getParameter("id")!=null && !request.getParameter("id").equals("")){
					transferHeaderId = request.getParameter("id");
					if(request.getParameter("reason")!=null && !request.getParameter("reason").equals("")){
						reason = request.getParameter("reason");
					}
					String msg = dao.cancelRequestForStoreToStore(transferHeaderId,reason,request);
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print(msg);
				}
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
		
		//Added by Srikar for Acknowledge Print
		public ActionForward printFromStoreAck(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
			log.info("-----: printFromStoreAck Method :-----");
		    try {
		        String transferHeaderId = Optional.ofNullable(request.getParameter("transferHeaderId"))
		                                          .orElseThrow(() -> new IllegalArgumentException("Transfer Header ID is missing"));
		        String tranId = dao.printFormStoreDetailsAck(transferHeaderId, request);
		        
		        request.setAttribute("printTransferHeaderIdAck", tranId);
		    } catch (Exception e) {
		        util.printStackTraceMessage(e);
		        log.error(e);
		        request.setAttribute("status", "Failed to print");
		    }
		    
		    return mapping.findForward("success");
		}
}