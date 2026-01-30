package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
public class IpApproximateBillDBAction extends DispatchAction {
	IpApproximateBillDAO dao     			=   new IpApproximateBillDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(IpApproximateBillDAO.class);
	
	public ActionForward searchPatientPaymentDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat  sdf2              =   new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Collection<Object[]> cssdList		=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchDetails(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		cssdList				=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
				JsonObject jsonResponse = new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				
				for(Object[] c : cssdList){
					JsonArray row = new JsonArray();
					//patient id
					if(c.length>0 && c[0]!=null && !c[0].toString().equals("")){
						row.add(new JsonPrimitive(c[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient name
					if(c.length>1 && c[1]!=null && !c[1].toString().equals("")){
						row.add(new JsonPrimitive(c[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//encounter id
					if(c.length>2 && c[2]!=null && !c[2].toString().equals("")){
						row.add(new JsonPrimitive(c[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//phone no
					if(c.length>3 && c[3]!=null && !c[3].toString().equals("")){
						row.add(new JsonPrimitive(c[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//admission date&time
					if(c.length>4 && c[4]!=null && !c[4].toString().equals("")){
						row.add(new JsonPrimitive(sdf2.format((Date)c[4])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Print
					row.add(new JsonPrimitive(""));
					
					data.add(row);
				}
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out = response.getWriter();
			    out.flush();
			    if(!response.isCommitted())
			    	return mapping.findForward("success");
			    else
			    	return null;
		 } catch (JsonIOException e) {
			 util.printStackTraceMessage(e);
			 log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	} 
	

}
