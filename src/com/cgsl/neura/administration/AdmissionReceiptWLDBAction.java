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
public class AdmissionReceiptWLDBAction extends DispatchAction{
     
	AdmissionReceiptWLDAO dao     			=   new AdmissionReceiptWLDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(AdmissionReceiptWLDAO.class);
	
	public ActionForward searchPatientEncounterDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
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
		cssdList				=	ep.getObjects();
		int iTotalRecords;
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
				JsonObject jsonResponse = new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				
				for(Object[] c : cssdList){
					JsonArray row = new JsonArray();
					
					
					//sohaib
					//admission date&time
					if(c.length>0 && c[0]!=null && !c[0].toString().equals("")){
						row.add(new JsonPrimitive(sdf2.format((Date)c[0])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					
					//patient id
					if(c.length>1 && c[1]!=null && !c[1].toString().equals("")){
						row.add(new JsonPrimitive(c[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient name
					if(c.length>2 && c[2]!=null && !c[2].toString().equals("")){
						row.add(new JsonPrimitive(c[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//age
					if(c.length>3 && c[3]!=null && !c[3].toString().equals("")){
						row.add(new JsonPrimitive(c[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//encounter id
					if(c.length>4 && c[4]!=null && !c[4].toString().equals("")){
						row.add(new JsonPrimitive(c[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//phone no
					if(c.length>5 && c[5]!=null && !c[5].toString().equals("")){
						row.add(new JsonPrimitive(c[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//admission date&time
					if(c.length>6 && c[6]!=null && !c[6].toString().equals("")){
						row.add(new JsonPrimitive(sdf2.format((Date)c[6])));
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
