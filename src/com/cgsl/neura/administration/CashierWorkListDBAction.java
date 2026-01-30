package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.ServletException;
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
@SuppressWarnings({"unchecked"})
public class CashierWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log		=	Logger.getLogger(CashierWorkListDBAction.class);
	CashierWorkListDAO  dao  		= 	new CashierWorkListDAO();
	Utility	util					=	Utility.getInstance();
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String fromDate1="";
		String toDate1="";
		Date fromDate	=	 null;
		Date toDate		=	null;
		
		if(request.getParameter("fromDate")!=null){
			fromDate1	=	request.getParameter("fromDate");
		}
		if(request.getParameter("toDate")!=null){
			toDate1	=	request.getParameter("toDate");
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
    		fromDate			=	util.convertStringToDateFormat(fromDate1);
    	}
    	if(toDate1 != null && !toDate1.equals("")) {
    		toDate				=	util.convertStringToDateFormat(toDate1);
    	}
    	Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.getPateintDetails(fromDate,toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			if(list!=null && list.size()>0){
				for(Object[] obj : list) {
					JsonArray row 	= 	new JsonArray();
					if(obj!=null){
						if(obj.length>0 && obj[0]!=null && !obj[0].toString().equals("")){
								row.add(new JsonPrimitive(obj[0].toString()));
						}else{
								row.add(new JsonPrimitive(""));
						}
						if(obj.length>1 && obj[1]!=null && !obj[1].toString().equals("")){
							row.add(new JsonPrimitive(obj[1].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(obj.length>2 && obj[2]!=null){
							row.add(new JsonPrimitive(util.convertDateFormat((Date)obj[2])));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(obj.length>3 && obj[3]!=null && !obj[3].toString().equals("")){
							row.add(new JsonPrimitive(obj[3].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(obj.length>4 && obj[4]!=null && !obj[4].toString().equals("")){
							row.add(new JsonPrimitive(obj[4].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(obj.length>5 && obj[5]!=null && !obj[5].toString().equals("")){
							row.add(new JsonPrimitive(obj[5].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(obj.length>6 && obj[6]!=null && !obj[6].toString().equals("")){
							row.add(new JsonPrimitive(obj[6].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(obj.length>7 && obj[7]!=null && !obj[7].toString().equals("")){
							row.add(new JsonPrimitive(obj[7].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						Double service	=	0.00;
						if(obj.length>8 && obj[8]!=null){
							service	=	Double.parseDouble(obj[8].toString())*Double.parseDouble(obj[9].toString());
						}
						row.add(new JsonPrimitive(service));
						Double amount	=	0.00;
						if(obj[4].toString().equalsIgnoreCase("ipd") || obj[4].toString().equalsIgnoreCase("dac")){
							amount = 0.00;				
						}
						else if(obj[4].toString().equalsIgnoreCase("opd") || obj[4].toString().equalsIgnoreCase("emg") || obj[4].toString().equalsIgnoreCase("proc") || obj[4].toString().equalsIgnoreCase("diag") || obj[4].toString().equalsIgnoreCase("hlck")) {				
							amount=service-amount;				
						}
						row.add(new JsonPrimitive(amount));
						data.add(row);
					}
				}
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

	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patientId
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward paymentRedirect(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String success								=	"success";
		try{
			
			if(request.getParameter("pati")!=null && !request.getParameter("pati").equals("") && request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				String patientId					=	request.getParameter("pati");
				String episodeId					=	request.getParameter("episodeId");
				request.setAttribute("patientId",patientId);
				request.setAttribute("episodeId",episodeId);
				success								= 	"payRedirect";
			}else{
				request.setAttribute("Message","Please enter patientId for Payment");
				success								=	"success";
			}
		}catch(Exception e){
			log.error(e);
		}	
		return mapping.findForward(success);
	}
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		return mapping.findForward("success");
	}
 }
