package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDCardiologyWorkListVO;
import com.cgsl.neura.bean.NuclearMedPatAckTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class NuclearMedicineWorkListDBAction extends DispatchAction {
org.apache.log4j.Logger log	=	Logger.getLogger(NuclearMedicineWorkListDBAction.class);
NuclearMedicineWLDAO  dao  = 	new  NuclearMedicineWLDAO();
Utility	util				=	Utility.getInstance();
SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");

public ActionForward searchOpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {

	Collection<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
	String fromDate1		=	request.getParameter("fromDate");
	String toDate1			=	request.getParameter("toDate");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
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
	EntityWithPageCount ep	=	dao.searchOpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
		int k = 1;
		if(list!=null && list.size()>0){
			Iterator it = list.iterator();
			while(it.hasNext()){
				Object obj[] = (Object[])it.next();
				JsonArray row 	= 	new JsonArray();
				//1)S.No-K
				row.add(new JsonPrimitive(k));
				//2)episodeServiceRenderedId
				if(obj.length>=1 && obj[0]!=null){
					row.add(new JsonPrimitive(obj[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//3)patient Id
				if(obj.length>=2 && obj[1]!=null){
					row.add(new JsonPrimitive(obj[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//4)Patient  name
				if(obj.length>=3 && obj[2]!=null){
					row.add(new JsonPrimitive(obj[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//5)Age
				if(obj.length>=4 && obj[3]!=null){
					Date createdDate = (Date) obj[3];
					row.add(new JsonPrimitive(util.convertDatetoAge(sdf1.format(createdDate))));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//6)gender
				if(obj.length>=5 && obj[4]!=null){
					row.add(new JsonPrimitive(obj[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//7)EpisodeId
				if(obj.length>=6 && obj[5]!=null){
					row.add(new JsonPrimitive(obj[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//8)panel/package-7
				if(obj.length>=7 && obj[6]!=null){
					row.add(new JsonPrimitive(obj[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//9)service Id
				if(obj.length>=8 && obj[7]!=null){
					row.add(new JsonPrimitive(obj[7].toString()));
				}
				//10)service name
				if(obj.length>=9 && obj[8]!=null){
					row.add(new JsonPrimitive(obj[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//11) presribed by
				if(obj.length>=10 && obj[9]!=null){
					row.add(new JsonPrimitive(obj[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//12)Generated Time
				if(obj.length>=11 && obj[10]!=null){
					Date createdDate = (Date) obj[10];
					row.add(new JsonPrimitive(sdf2.format(createdDate)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//13)Status
				if(obj.length>=12 && obj[11]!=null){
					row.add(new JsonPrimitive(obj[11].toString()) );
				}else{
					row.add(new JsonPrimitive("Pending"));
				}
				row.add(new JsonPrimitive(""));
				data.add(row);
				k++;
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


public ActionForward searchIpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	Collection<IPDCardiologyWorkListVO> list	=	new ArrayList<IPDCardiologyWorkListVO>();
	String fromDate1		=	request.getParameter("fromDate");
	String toDate1			=	request.getParameter("toDate");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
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
	EntityWithPageCount ep	=	dao.searchIpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
	list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
	int iTotalRecords; // total number of records (unfiltered)
	int iTotalDisplayRecords; //value will be set when code filters patient by keyword
	JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
	iTotalRecords 			= 	ep.getPageCount();//list.size();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	String floorName="";
	String nursingStn="";
		try {
		JsonObject jsonResponse = 	new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		int k = 1;
		if(list!=null && list.size()>0){
			Iterator it = list.iterator();
			while(it.hasNext()){
				Object obj[] = (Object[])it.next();
				JsonArray row 	= 	new JsonArray();
				//1)S.No-K
				row.add(new JsonPrimitive(k));
				//2)episodeServiceRenderedId
				if(obj.length>=14 && obj[13]!=null){
					row.add(new JsonPrimitive(obj[13].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//3)patient Id
				if(obj.length>=1 && obj[0]!=null){
					row.add(new JsonPrimitive(obj[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//4)Patient  name
				if(obj.length>=2 && obj[1]!=null){
					row.add(new JsonPrimitive(obj[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//5)Age
				if(obj.length>=3 && obj[2]!=null){
					Date createdDate = (Date) obj[2];
					row.add(new JsonPrimitive(util.convertDatetoAge(sdf1.format(createdDate))));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//6)gender
				if(obj.length>=4 && obj[3]!=null){
					row.add(new JsonPrimitive(obj[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//7)EpisodeId
				if(obj.length>=5 && obj[4]!=null){
					row.add(new JsonPrimitive(obj[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//9)service Id
				if(obj.length>=6 && obj[5]!=null){
					row.add(new JsonPrimitive(obj[5].toString()));
				}
				//10)service name
				if(obj.length>=7 && obj[6]!=null){
					row.add(new JsonPrimitive(obj[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//11) presribed by
				if(obj.length>=8 && obj[7]!=null){
					row.add(new JsonPrimitive(obj[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//12)Generated Time
				if(obj.length>=9 && obj[8]!=null){
					Date createdDate = (Date) obj[8];
					row.add(new JsonPrimitive(sdf1.format(createdDate)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//13)Floor/NS
				if(obj.length>=10 && obj[9]!=null){
					floorName=(String) obj[9];
				}
				
				if(obj.length>=11 && obj[10]!=null){
					nursingStn=(String) obj[10];
				}
				String floorNS=""; 
				floorNS=floorName+" / "+nursingStn;
				row.add(new JsonPrimitive(floorNS));
				
				//14//Room/Bed 
				String roomBed="";
				if(obj.length>=12 && obj[11]!=null){
					roomBed=(String) obj[11];
				}				
				if(obj.length>=13 && obj[12]!=null){
					roomBed=roomBed + " / "+(String) obj[12];
				}				
				row.add(new JsonPrimitive(roomBed));
				
				//15 
				if(obj.length>=15 && obj[14]!=null){
					row.add(new JsonPrimitive(obj[14].toString()) );
				}else{
					row.add(new JsonPrimitive("Pending"));
				}
				row.add(new JsonPrimitive(""));
				row.add(new JsonPrimitive(""));
				data.add(row);
				k++;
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



public ActionForward getCancelNMServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	try{
		EpisodeDetailsTbl ers              	=	new EpisodeDetailsTbl();
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			ers		=	(EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", request.getParameter("episodeId"), 0, 0);
		}
		request.setAttribute("episodeBean", ers);
		request.setAttribute("serviceRenderId",request.getParameter("serviceRenderedId") );
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("cancel");
}



public ActionForward cancelNMService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	Utility	util					=	Utility.getInstance();
	String dateformat              = "";
	try{
		
		if(request.getParameter("cancelDate")!=null && !request.getParameter("cancelDate").equalsIgnoreCase("")){
			SimpleDateFormat formatter5=new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat formatter3=new SimpleDateFormat("dd/MM/yyyy");
			Date date123 = formatter3.parse(request.getParameter("cancelDate"));
			 dateformat = formatter5.format(date123);
		}	
		
		dao.updateEpisodeServiceRenderedForCancelNMService(request.getParameter("serviceRenderId"),request.getParameter("cancelBywhom"), dateformat,request.getParameter("remarks"),request.getParameter("authorizedBy") );
		request.setAttribute("status","Cancelled Successfully" );
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping .findForward("cancel");
}


public ActionForward searchNMForCancelPatientOpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {

	Collection<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
	String fromDate1		=	request.getParameter("fromDate");
	String toDate1			=	request.getParameter("toDate");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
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
	EntityWithPageCount ep	=	dao.searchNMForCancelPatientOpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
		int k = 1;
		if(list!=null && list.size()>0){
			Iterator it = list.iterator();
			while(it.hasNext()){
				Object obj[] = (Object[])it.next();
				JsonArray row 	= 	new JsonArray();
				//1)S.No-K
				row.add(new JsonPrimitive(k));
				//2)episodeServiceRenderedId
				if(obj.length>=1 && obj[0]!=null){
					row.add(new JsonPrimitive(obj[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//3)patient Id
				if(obj.length>=2 && obj[1]!=null){
					row.add(new JsonPrimitive(obj[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//4)Patient  name
				if(obj.length>=3 && obj[2]!=null){
					row.add(new JsonPrimitive(obj[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//5)Age
				if(obj.length>=4 && obj[3]!=null){
					Date createdDate = (Date) obj[3];
					row.add(new JsonPrimitive(util.convertDatetoAge(sdf1.format(createdDate))));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//6)gender
				if(obj.length>=5 && obj[4]!=null){
					row.add(new JsonPrimitive(obj[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//7)EpisodeId
				if(obj.length>=6 && obj[5]!=null){
					row.add(new JsonPrimitive(obj[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//8)panel/package-7
				if(obj.length>=7 && obj[6]!=null){
					row.add(new JsonPrimitive(obj[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//9)service Id
				if(obj.length>=8 && obj[7]!=null){
					row.add(new JsonPrimitive(obj[7].toString()));
				}
				//10)service name
				if(obj.length>=9 && obj[8]!=null){
					row.add(new JsonPrimitive(obj[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//11) presribed by
				if(obj.length>=10 && obj[9]!=null){
					row.add(new JsonPrimitive(obj[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//12)Generated Time
				if(obj.length>=11 && obj[10]!=null){
					Date createdDate = (Date) obj[10];
					row.add(new JsonPrimitive(sdf2.format(createdDate)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//13)Cancelled Remarks
				if(obj.length>=12 && obj[11]!=null){
					row.add(new JsonPrimitive(obj[11].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				data.add(row);
				k++;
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

public ActionForward searchNMForCancelPatientIpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	Collection<IPDCardiologyWorkListVO> list	=	new ArrayList<IPDCardiologyWorkListVO>();
	String fromDate1		=	request.getParameter("fromDate");
	String toDate1			=	request.getParameter("toDate");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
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
	EntityWithPageCount ep	=	dao.searchNMForCancelPatientIpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
	list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
	int iTotalRecords; // total number of records (unfiltered)
	int iTotalDisplayRecords; //value will be set when code filters patient by keyword
	JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
	iTotalRecords 			= 	ep.getPageCount();//list.size();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	String floorName="";
	String nursingStn="";
		try {
		JsonObject jsonResponse = 	new JsonObject();			
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		int k = 1;
		if(list!=null && list.size()>0){
			Iterator it = list.iterator();
			while(it.hasNext()){
				Object obj[] = (Object[])it.next();
				JsonArray row 	= 	new JsonArray();
				//1)S.No-K
				row.add(new JsonPrimitive(k));
				//2)episodeServiceRenderedId
				if(obj.length>=14 && obj[13]!=null){
					row.add(new JsonPrimitive(obj[13].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//3)patient Id
				if(obj.length>=1 && obj[0]!=null){
					row.add(new JsonPrimitive(obj[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//4)Patient  name
				if(obj.length>=2 && obj[1]!=null){
					row.add(new JsonPrimitive(obj[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//5)Age
				if(obj.length>=3 && obj[2]!=null){
					Date createdDate = (Date) obj[2];
					row.add(new JsonPrimitive(util.convertDatetoAge(sdf1.format(createdDate))));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//6)gender
				if(obj.length>=4 && obj[3]!=null){
					row.add(new JsonPrimitive(obj[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//7)EpisodeId
				if(obj.length>=5 && obj[4]!=null){
					row.add(new JsonPrimitive(obj[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//9)service Id
				if(obj.length>=6 && obj[5]!=null){
					row.add(new JsonPrimitive(obj[5].toString()));
				}
				//10)service name
				if(obj.length>=7 && obj[6]!=null){
					row.add(new JsonPrimitive(obj[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//11) presribed by
				if(obj.length>=8 && obj[7]!=null){
					row.add(new JsonPrimitive(obj[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//12)Generated Time
				if(obj.length>=9 && obj[8]!=null){
					Date createdDate = (Date) obj[8];
					row.add(new JsonPrimitive(sdf1.format(createdDate)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//13)Floor/NS
				if(obj.length>=10 && obj[9]!=null){
					floorName=(String) obj[9];
				}
				
				if(obj.length>=11 && obj[10]!=null){
					nursingStn=(String) obj[10];
				}
				String floorNS=""; 
				floorNS=floorName+" / "+nursingStn;
				row.add(new JsonPrimitive(floorNS));
				
			//Room/Bed 
				String roomBed="";
				if(obj.length>=12 && obj[11]!=null){
					roomBed=(String) obj[11];
				}
				
				if(obj.length>=13 && obj[12]!=null){
					roomBed=roomBed + " / "+(String) obj[12];
				}
				row.add(new JsonPrimitive(roomBed));
				
				//Cancelled Remarks
				if(obj.length>=15 && obj[14]!=null){
					row.add(new JsonPrimitive(obj[14].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(""));
				data.add(row);
				k++;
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
public ActionForward searchAcknowledgeFromWL(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	try{
		ArrayList<NuclearMedPatAckTbl> sampleNuclearMedList	=	new ArrayList<NuclearMedPatAckTbl>();
		String patID	=	"";
		String episodeID = "";
		
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patID		=	request.getParameter("patientId");
		}
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			episodeID		=	request.getParameter("episodeId");
		}
		
		sampleNuclearMedList = dao.searchPendingNM(patID,episodeID );
		
		if(sampleNuclearMedList!=null && sampleNuclearMedList.size()>0){
			request.setAttribute("NuclearMedSampList",sampleNuclearMedList);
		}else{
			request.setAttribute("status","No Records Found");
		}
		request.setAttribute("PatId",patID);
		
		request.setAttribute("ACK","ACK");
		request.setAttribute("statusType","Pending");
		
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("nmack");
}



}	

