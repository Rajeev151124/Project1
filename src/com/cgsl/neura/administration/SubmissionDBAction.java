package com.cgsl.neura.administration;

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

import com.cgsl.neura.bean.TurnArndPayrBillSubmitTbl;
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

public class SubmissionDBAction extends DispatchAction {
	org.apache.log4j.Logger log		=	Logger.getLogger(SubmissionDBAction.class);
	SubmissionDAO  dao  			= 	new SubmissionDAO();
	Utility	util					=	Utility.getInstance();
	SimpleDateFormat sdf 			= 	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfT			=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
	
	public ActionForward searchSubmissionWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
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
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSubmissionWL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			int k=1;
			for(Object[] ed : list) {
				//type of the test
				JsonArray row 	= 	new JsonArray();
				//patId # EpiId
				//patient Id
				if(ed.length>0 && ed[0]!=null && !ed[0].toString().equals("") && ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
					row.add(new JsonPrimitive(ed[0].toString()+"#"+ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>0 && ed[0]!=null && !ed[0].toString().equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed.length>1 && ed[1]!=null && !ed[1].toString().equals("")){
					patName=ed[1].toString();
				}
				if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//episode id
				if(ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//payer Name
				if(ed.length>10 && ed[10]!=null && !ed[10].toString().equals("")){
					row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient gender
				if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient age
				if(ed.length>4 && ed[4]!=null){
					String str = util.convertDatetoAge(sdf2.format((Date)ed[4]));
					if(str!=null && !str.equals("") && str.contains("Yr")){
						String[] splited = str.split("Yr");//Split the string by spaces
						if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
							row.add(new JsonPrimitive(splited[0]+" Yrs"));
						}else {
							row.add(new JsonPrimitive("0 yrs"));
						}
					}else {
						row.add(new JsonPrimitive("0 yrs"));
					}
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.length>6 && ed[6]!=null && !ed[6].toString().equals("")){
					row.add(new JsonPrimitive(sdf2.format((Date)ed[6])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Generatedby
				if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Amount
				if(ed.length>9 && ed[9]!=null){
					row.add(new JsonPrimitive(Double.parseDouble(ed[9].toString())));
				}else{
					row.add(new JsonPrimitive(0.00));
				}
				//status
				if(ed.length>8 && ed[8]!=null && !ed[8].toString().equals("")){
					row.add(new JsonPrimitive(ed[8].toString()));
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
	
	public ActionForward updateStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String value = request.getParameter("value");
			HttpSession session=request.getSession(false);
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			String patId	=	"";
			String epiId	=	"";
			if(request.getParameter("id")!=null && !request.getParameter("id").equals("")){
				patId	=	request.getParameter("id");
				String[] s	=	patId.split("#");
				if(s.length>0 && s[0]!=null && !s[0].toString().equals("")){
					patId	=	s[0].toString();
					epiId	=	s[1].toString();
				}
			}
			TurnArndPayrBillSubmitTbl obj	=	(TurnArndPayrBillSubmitTbl)util.getObjectWithTwoConditions("TurnArndPayrBillSubmitTbl", "patientDetailsTbl.patientId", patId, "episodeDetailsTbl.episodeId", epiId);
			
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
			if(obj!=null){
				if(request.getParameter("value")!=null && request.getParameter("value").equalsIgnoreCase("Bill Submitted")){
					obj.setBillSubmittedBy(genBy);
					obj.setBillSubmitedTime(new Date(System.currentTimeMillis()));
				}else if(request.getParameter("value")!=null && request.getParameter("value").equalsIgnoreCase("Bill Claimed")){
					obj.setClaimedBy(genBy);
					obj.setClaimedTime(new Date(System.currentTimeMillis()));
				}
				obj.setStatus(request.getParameter("value"));
			}
			util.update(obj);
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(value);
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

}