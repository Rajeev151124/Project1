package com.cgsl.neura.finance;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings("unchecked")
public class ChangePayerPlanDBAction extends DispatchAction {
	ChangePayerPlanDAO dao     	=   new ChangePayerPlanDAO();
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(ChangePayerPlanDBAction.class);

	/**
	 * To Get Episode Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward getEpisodeServiceDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String patId			=	request.getParameter("patientId");
		String epiId			=	request.getParameter("episodeId");
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart == 0) {
			pageNo				=	1;
		} else {
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.getEpisodeServiceDetails(patId, epiId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();//episode.size(); // number of episodes that match search criterion should be returned
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int i=1;
			Double price = 0d;
			Integer confrmdQty = 0;
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				
				// S.No
				row.add(new JsonPrimitive(i));
				 //Service Group
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Department
				if(ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}				
				// Service
				if(ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Payer Plan
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Unit price 
				price = 0d;
				if(ed[4]!=null && Double.parseDouble(ed[4].toString())!= 0) {
					price = Double.parseDouble(ed[4].toString());
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Quantity
				confrmdQty = 0;
				if(ed[5]!=null && Integer.parseInt(ed[5].toString())!= 0) {
					confrmdQty = Integer.parseInt(ed[5].toString());
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Net Price
				row.add(new JsonPrimitive((price*confrmdQty)));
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
		}
			catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * converting Payer Plan Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward convertPayerDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String patId			=	request.getParameter("patientId");
		String epiId			=	request.getParameter("episodeId");
		String payerId			=	request.getParameter("payerId");
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart == 0) {
			pageNo				=	1;
		} else {
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		dao.updateActivePayer(patId,epiId,payerId);
		EntityWithPageCount ep	=	dao.convertPayerDetails(patId, epiId,request,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();//episode.size(); // number of episodes that match search criterion should be returned
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int i=1;
			Double price = 0d;
			Integer confirmdQty = 0;
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				// S.No
				row.add(new JsonPrimitive(i));
				// Service Group
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Department
				if(ed[1] != null) {
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//service name
				if(ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Payer Plan
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Unit price 
				price = 0d;
				if(ed[4] != null && Double.parseDouble(ed[4].toString())>0) {
					price = Double.parseDouble(ed[4].toString());
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Quantity
				confirmdQty = 0;
				if(ed[5]!=null && Integer.parseInt(ed[5].toString())!= 0) {
					confirmdQty = Integer.parseInt(ed[5].toString());
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Net Price
				row.add(new JsonPrimitive((price*confirmdQty)));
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To Reset the Form Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		return mapping.findForward("success");
	}
	
}