package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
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

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.EpisodeStatusTbl;
import com.cgsl.neura.bean.IPDCardiologyWorkListVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class EndoscopyWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(EndoscopyWorkListDBAction.class);
	EndoscopyWorkListDAO  dao  = 	new  EndoscopyWorkListDAO();
	Utility	util				=	 Utility.getInstance();
	SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
	String message				="";
	long episodeId				=0l;
	
	public ActionForward searchOpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {

		Collection<EpisodeStatusTbl> list	=	new ArrayList<EpisodeStatusTbl>();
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
		final String sortDirec = param.sSortDirection;
		final int sorIndex =  param.iSortColumnIndex;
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
					//13)status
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
			//jsonResponse.add("aaData", data);
			if (sorIndex == 0){
				List<JsonArray> jsonObjects = new ArrayList<JsonArray>();
				
				for(int inc=0;inc<data.size();inc++){
					JsonArray data1 = data.getAsJsonArray().get(inc).getAsJsonArray();
					jsonObjects.add(data1);	
				}
				Collections.sort(jsonObjects, new Comparator<JsonArray>(){
					
					public int compare(JsonArray a,  JsonArray b){	
						Integer parseInAt = Integer.parseInt(a.getAsJsonArray().get(0).toString());
						Integer parseIntB = Integer.parseInt(b.getAsJsonArray().get(0).toString());
						
						if(sortDirec.equals("asc")){
							
							return parseInAt.compareTo(parseIntB);	
						}
						if(sortDirec.equals("desc")){
							return parseIntB.compareTo(parseInAt);
						}
						return 0;
					}
				});
				JsonArray sortedData = new JsonArray();		
				for(JsonArray sortedEl:jsonObjects){
					sortedData.add(sortedEl);
				}
				jsonResponse.add("aaData", sortedData);
			}else{
				jsonResponse.add("aaData", data);
			}
			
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
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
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
		final String sortDirec = param.sSortDirection;
		final int sorIndex =  param.iSortColumnIndex;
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
						row.add(new JsonPrimitive(util.convertDatetoAge(sdf.format(createdDate))));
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
					
					//13)status
					if(obj.length>=15 && obj[14]!=null){
						row.add(new JsonPrimitive(obj[14].toString()) );
					}else{
						row.add(new JsonPrimitive("Pending"));
					}
					row.add(new JsonPrimitive(""));
					data.add(row);
					k++;
				}
			}
			//jsonResponse.add("aaData", data);
			if (sorIndex == 0){
				List<JsonArray> jsonObjects = new ArrayList<JsonArray>();
				
				for(int inc=0;inc<data.size();inc++){
					JsonArray data1 = data.getAsJsonArray().get(inc).getAsJsonArray();
					jsonObjects.add(data1);	
				}
				Collections.sort(jsonObjects, new Comparator<JsonArray>(){
					
					public int compare(JsonArray a,  JsonArray b){	
						Integer parseInAt = Integer.parseInt(a.getAsJsonArray().get(0).toString());
						Integer parseIntB = Integer.parseInt(b.getAsJsonArray().get(0).toString());
						
						if(sortDirec.equals("asc")){
							
							return parseInAt.compareTo(parseIntB);	
						}
						if(sortDirec.equals("desc")){
							return parseIntB.compareTo(parseInAt);
						}
						return 0;
					}
				});
				JsonArray sortedData = new JsonArray();		
				for(JsonArray sortedEl:jsonObjects){
					sortedData.add(sortedEl);
				}
				jsonResponse.add("aaData", sortedData);
			}else{
				jsonResponse.add("aaData", data);
			}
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
	
	public ActionForward getCancelEndoscopyServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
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
	
	
	
	public ActionForward cancelEndoscopyService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Utility	util					=	Utility.getInstance();
		String dateformat              = "";
		try{
			
			if(request.getParameter("cancelDate")!=null && !request.getParameter("cancelDate").equalsIgnoreCase("")){
				SimpleDateFormat formatter5 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
				SimpleDateFormat formatter3=new SimpleDateFormat("dd/MM/yyyy");
				Date date123 = formatter3.parse(request.getParameter("cancelDate"));
				 dateformat = formatter5.format(date123);
			}	
			
			dao.updateEpisodeServiceRenderedForCancelEndoscopyService(request.getParameter("serviceRenderId"),request.getParameter("cancelBywhom"), dateformat,request.getParameter("remarks"),request.getParameter("authorizedBy") );
			request.setAttribute("status","Cancelled Successfully" );
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping .findForward("cancel");
	}
	
	
	public ActionForward searchEndoscopyForCancelPatientOpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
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
		EntityWithPageCount ep	=	dao.searchEndoscopyForCancelPatientOpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		final String sortDirec = param.sSortDirection;
		final int sorIndex =  param.iSortColumnIndex;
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
			//jsonResponse.add("aaData", data);
			if (sorIndex == 0){
				List<JsonArray> jsonObjects = new ArrayList<JsonArray>();
				
				for(int inc=0;inc<data.size();inc++){
					JsonArray data1 = data.getAsJsonArray().get(inc).getAsJsonArray();
					jsonObjects.add(data1);	
				}
				Collections.sort(jsonObjects, new Comparator<JsonArray>(){
					
					public int compare(JsonArray a,  JsonArray b){	
						Integer parseInAt = Integer.parseInt(a.getAsJsonArray().get(0).toString());
						Integer parseIntB = Integer.parseInt(b.getAsJsonArray().get(0).toString());
						
						if(sortDirec.equals("asc")){
							
							return parseInAt.compareTo(parseIntB);	
						}
						if(sortDirec.equals("desc")){
							return parseIntB.compareTo(parseInAt);
						}
						return 0;
					}
				});
				JsonArray sortedData = new JsonArray();		
				for(JsonArray sortedEl:jsonObjects){
					sortedData.add(sortedEl);
				}
				jsonResponse.add("aaData", sortedData);
			}else{
				jsonResponse.add("aaData", data);
			}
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
	
	public ActionForward searchEndoscopyForCancelPatientIpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<IPDCardiologyWorkListVO> list	=	new ArrayList<IPDCardiologyWorkListVO>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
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
		EntityWithPageCount ep	=	dao.searchEndoscopyForCancelPatientIpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		final String sortDirec = param.sSortDirection;
		final int sorIndex =  param.iSortColumnIndex;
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
						row.add(new JsonPrimitive(util.convertDatetoAge(sdf.format(createdDate))));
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
			//jsonResponse.add("aaData", data);
			if (sorIndex == 0){
				List<JsonArray> jsonObjects = new ArrayList<JsonArray>();
				
				for(int inc=0;inc<data.size();inc++){
					JsonArray data1 = data.getAsJsonArray().get(inc).getAsJsonArray();
					jsonObjects.add(data1);	
				}
				Collections.sort(jsonObjects, new Comparator<JsonArray>(){
					
					public int compare(JsonArray a,  JsonArray b){	
						Integer parseInAt = Integer.parseInt(a.getAsJsonArray().get(0).toString());
						Integer parseIntB = Integer.parseInt(b.getAsJsonArray().get(0).toString());
						
						if(sortDirec.equals("asc")){
							
							return parseInAt.compareTo(parseIntB);	
						}
						if(sortDirec.equals("desc")){
							return parseIntB.compareTo(parseInAt);
						}
						return 0;
					}
				});
				JsonArray sortedData = new JsonArray();		
				for(JsonArray sortedEl:jsonObjects){
					sortedData.add(sortedEl);
				}
				jsonResponse.add("aaData", sortedData);
			}else{
				jsonResponse.add("aaData", data);
			}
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
	public ActionForward getUpdateStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
		long serverTime	=System.currentTimeMillis();	
		Date date		=new Date();
		Utility util	= Utility.getInstance();
		Date resultDate 			=new Date(serverTime);
		HttpSession session			=request.getSession(false);
		boolean saveFlag			=false;
		
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy					=	user.getUserName()+"-";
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
		
		EpisodeStatusTbl bean=new EpisodeStatusTbl();
		EpisodeServiceRenderedTbl ers=null;
		if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equalsIgnoreCase("")){
			ers=new EpisodeServiceRenderedTbl();
			ers.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRenderedId")));
		}
		bean.setEpisodeServiceRenderedTbl(ers);
		bean.setArrivedTime(resultDate);
		bean.setGeneratedTime(resultDate);
		bean.setGeneratedBy(genBy);
		bean.setGeneratedDate(date);
		
		saveFlag=util.save(bean);
		
		if(saveFlag){
			dao.updateEpisodeServiceRenderedTblForStatus(request.getParameter("serviceRenderedId"));
		}
		
		message="Saved Successfully"+request.getParameter("serviceRenderedId")+"@"+bean.getEpisodeStatusId();
		
		response.getWriter().print("success");
		response.setContentType("text/html");
	    PrintWriter out 				= 	response.getWriter();
	    out.flush();
	    if(!response.isCommitted()){
	    	return mapping.findForward("success");
	    } else {
	    	return null;
	    }
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
		
	}
	
	public ActionForward UpdateEpisodeStatusTblForStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
		EpisodeStatusTbl est			=new EpisodeStatusTbl();
		EpisodeServiceRenderedTbl ers	=new EpisodeServiceRenderedTbl();
		int episodeServiceRenderedId	=0;
		
		if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equalsIgnoreCase("")){
			episodeServiceRenderedId=Integer.parseInt(request.getParameter("serviceRenderedId"));
			est=(EpisodeStatusTbl)util.getObject("EpisodeStatusTbl","episodeServiceRenderedTbl.serviceRenderedId" ,"",episodeServiceRenderedId,0 );

		}
		
		ers=est.getEpisodeServiceRenderedTbl();
		ers.setStatus("Procedure Started");
		ers.setServiceAvail((byte) 1);   //sohaib
		util.update(ers);
		est.setEpisodeServiceRenderedTbl(ers);
		est.setProcedureStart(new Date(System.currentTimeMillis()));
		util.update(est);
		
		response.getWriter().print("success");
		response.setContentType("text/html");
	    PrintWriter out 				= 	response.getWriter();
	    out.flush();
	    if(!response.isCommitted()){
	    	return mapping.findForward("success");
	    } else {
	    	return null;
	    }
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
	}	
		
		
	
	public ActionForward UpdateEpisodeStatusTblForprocedureEnd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
		EpisodeStatusTbl est			=new EpisodeStatusTbl();
		EpisodeServiceRenderedTbl ers	=new EpisodeServiceRenderedTbl();
		int episodeServiceRenderedId	=0;

		if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equalsIgnoreCase("")){
			episodeServiceRenderedId=Integer.parseInt(request.getParameter("serviceRenderedId"));
			est=(EpisodeStatusTbl)util.getObject("EpisodeStatusTbl","episodeServiceRenderedTbl.serviceRenderedId" ,"",episodeServiceRenderedId,0l );

		}
		ers=est.getEpisodeServiceRenderedTbl();
		ers.setConfirmedQty(Integer.parseInt("1"));
		ers.setStatus("Procedure Ends");
		util.update(ers);
		est.setEpisodeServiceRenderedTbl(ers);
		est.setProcedureTime(new Date(System.currentTimeMillis()));
		util.update(est);
		
		response.getWriter().print("success");
		response.setContentType("text/html");
	    PrintWriter out 				= 	response.getWriter();
	    out.flush();
	    if(!response.isCommitted()){
	    	return mapping.findForward("success");
	    } else {
	    	return null;
	    }
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
	}		
	
	public ActionForward UpdateEpisodeStatusTblForCheckOut(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
		EpisodeStatusTbl est			=new EpisodeStatusTbl();
		EpisodeServiceRenderedTbl ers	=new EpisodeServiceRenderedTbl();
		int episodeServiceRenderedId	=0;
		
		if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equalsIgnoreCase("")){
			episodeServiceRenderedId=Integer.parseInt(request.getParameter("serviceRenderedId"));
			est=(EpisodeStatusTbl)util.getObject("EpisodeStatusTbl","episodeServiceRenderedTbl.serviceRenderedId" ,"",episodeServiceRenderedId,0l );

		}
		ers=est.getEpisodeServiceRenderedTbl();
		ers.setStatus("Check Out");
		util.update(ers);
		est.setEpisodeServiceRenderedTbl(ers);
		est.setCheckOutTime(new Date(System.currentTimeMillis()));
		util.update(est);
		
		response.getWriter().print("success");
		response.setContentType("text/html");
	    PrintWriter out 				= 	response.getWriter();
	    out.flush();
	    if(!response.isCommitted()){
	    	return mapping.findForward("success");
	    } else {
	    	return null;
	    }
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
	}
	
}