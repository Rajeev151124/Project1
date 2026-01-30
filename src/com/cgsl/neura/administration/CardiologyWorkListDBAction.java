package com.cgsl.neura.administration;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssignParametersTbl;
import com.cgsl.neura.bean.CardiologyResultTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.EpisodeStatusTbl;
import com.cgsl.neura.bean.IPDCardiologyWorkListVO;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class CardiologyWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(CardiologyWorkListDBAction.class);
	CardiologyWorkListDAO  dao  = 	new CardiologyWorkListDAO();
	Utility	util				=	 Utility.getInstance();
	SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
	String message				="";				
	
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
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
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
		String status	="";
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int k=1;
			for(IPDCardiologyWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(k));
				//episodeServiceRenderedId
				if(ed.getServiceRenderedId()!=null && !ed.getServiceRenderedId().equals("")){
					row.add(new JsonPrimitive(ed.getServiceRenderedId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getPatientId() !=null && !ed.getPatientId().equals("")){
					row.add(new JsonPrimitive(ed.getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patientName	=	"";
				if(ed.getFirstName()!=null && !ed.getFirstName().equals("")){
					patientName	=	ed.getFirstName();
				}
				if(ed.getLastName()!=null && !ed.getLastName().equals("")){
					patientName	=	patientName +" "+ ed.getLastName();
				}
				row.add(new JsonPrimitive(patientName));
				
				//Age
				if(ed.getDob()!=null && !ed.getDob().equals("")){
					row.add(new JsonPrimitive(ed.getDob()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//gender
				if(ed.getGender()!=null && !ed.getGender().equals("")){
					row.add(new JsonPrimitive(ed.getGender()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//EncounterId
				if(ed.getEpisodeId()!=null && !ed.getEpisodeId().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				//service Id
				if(ed.getServiceId()!=null && !ed.getServiceId().equals("")){
					row.add(new JsonPrimitive(ed.getServiceId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//service name
				if(ed.getServiceName()!=null && !ed.getServiceName().equals("")){
					row.add(new JsonPrimitive(ed.getServiceName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// PrescribedBy 
				if(ed.getPrescribedBy()!= null && !ed.getPrescribedBy().equals("")) {
					row.add(new JsonPrimitive(ed.getPrescribedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.getGeneratedDate()!= null && !ed.getGeneratedDate().equals("")) {
					row.add(new JsonPrimitive(sdf.format(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Floor/Nursing Station 6
				String floorNS="";
				if(ed.getFloor()!=null && !ed.getFloor().equals("")){
					floorNS	=	ed.getFloor();
				}
				if(ed.getNursingStation()!=null && !ed.getNursingStation().equals("")){
					floorNS	=	floorNS + " / "+ed.getNursingStation();
				}
				row.add(new JsonPrimitive(floorNS));
 
				//Room/Bed 7
				String roomBed="";
				if(ed.getRoom()!=null && !ed.getRoom().equals("")){
					roomBed	=	ed.getRoom();
				}
				if(ed.getBedName()!=null && !ed.getBedName().equals("")){
					roomBed	=	roomBed + " / "+ed.getBedName();
				}
				row.add(new JsonPrimitive(roomBed));
				
				//status
				if(ed.getStatus()!=null && !ed.getStatus().equals("")){
					status=ed.getStatus();
					
					row.add(new JsonPrimitive(status));
				}else{
					row.add(new JsonPrimitive("Pending"));
				}
				
				row.add(new JsonPrimitive(""));
				data.add(row);
				k++;
			}
			if (sorIndex == 0){
				List<JsonArray> jsonObjects = new ArrayList<JsonArray>();
				
				for(int inc=0;inc<data.size();inc++){
					JsonArray data1 = data.getAsJsonArray().get(inc).getAsJsonArray();
					jsonObjects.add(data1);	
				}
				Collections.sort(jsonObjects, new Comparator<JsonArray>(){
					
					public int compare(JsonArray a,  JsonArray b){	
						//String sortD=sortDirec.equals("asc") ? "desc" : "asc";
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
			//jsonResponse.add("aaData", data);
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
	
	public ActionForward displayOpdResultTemplate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		CardiologyResultTbl cardio					=	null;
		PatientDetailsTbl pat						=	null;
		EpisodeServiceRenderedTbl epiServ			=	null;
		EpisodeDetailsTbl episDet					=	null;
		MsMatServiceHeaderSpTbl msMat				=	null;
		MasterGenderTbl masterGenderTbl				=	null;
		Object obj									=	null;
		try {
			if(request.getParameter("patientId")!= null && !request.getParameter("patientId").equals("") && request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equals("")) {
				obj	=	util.getObjectWithTwoConditions("CardiologyResultTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"), "episodeServiceRenderedTbl.serviceRenderedId", request.getParameter("serviceRenderedId"));
				if(obj!=null){
					cardio = (CardiologyResultTbl)obj;
					
				}else {
					cardio					=	new CardiologyResultTbl();
					epiServ					=	new EpisodeServiceRenderedTbl();
					if(request.getParameter("patientId") != null && !request.getParameter("patientId").equals("")) {
						pat 						=	new PatientDetailsTbl();
						pat.setPatientId(request.getParameter("patientId"));
						if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
							pat.setFirstName(request.getParameter("patientName"));
						}
						if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
							masterGenderTbl			=	new MasterGenderTbl();	
							masterGenderTbl.setGenderDesc(request.getParameter("gender"));
						}
						pat.setMasterGenderTbl(masterGenderTbl);
					}
					cardio.setPatientDetailsTbl(pat);
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						cardio.setAge(request.getParameter("age"));
					}					
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episDet					=	new EpisodeDetailsTbl();
						episDet.setEpisodeId(request.getParameter("episodeId"));
					}
					cardio.setEpisodeDetailsTbl(episDet);
					
					if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equals("")){
						epiServ.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRenderedId")));
					}
					
					if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
						msMat								=	new MsMatServiceHeaderSpTbl();
						msMat.setMaterialServiceSpId(request.getParameter("serviceId"));
						if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
							msMat.setMaterialDesc(request.getParameter("serviceName"));
						}
						epiServ.setMsMatServiceHeaderSpTbl(msMat);						
					}
					cardio.setEpisodeServiceRenderedTbl(epiServ);
				}
			}
			
			request.setAttribute("cardiologyBean",cardio);
			request.setAttribute("cardiologyId",cardio.getCardiologyResultId());
			
			
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
		}
		return mapping.findForward("display");
	}
	
	public ActionForward saveOpdResultTemplate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		CardiologyResultTbl cardio			     =	new CardiologyResultTbl();
		PatientDetailsTbl pat				     =	null;
		EpisodeServiceRenderedTbl epiServ	     =	null;
		EpisodeDetailsTbl episDet			     =	null;
		AssignParametersTbl assignParam		     =	null;
		MasterGenderTbl masterGender			 =	null;
		EmpDetailsTbl   empDetails      		 =	null;
		MasterDepartmentTbl masterDepartment	 =	null;
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
		try {
			
			if(request.getParameter("patientId") != null && !request.getParameter("patientId").equals("")) {
				pat 						=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
					pat.setFirstName(request.getParameter("patientName"));
				}
			}
			cardio.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episDet					=	new EpisodeDetailsTbl();
				episDet.setEpisodeId(request.getParameter("episodeId"));
			}
			cardio.setEpisodeDetailsTbl(episDet);
			if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equals("")){
				epiServ						=	new EpisodeServiceRenderedTbl();
				epiServ.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRenderedId")));
			}
			cardio.setEpisodeServiceRenderedTbl(epiServ);
			if(request.getParameter("assignParamId")!=null && !request.getParameter("assignParamId").equals("")){
				assignParam				=	new AssignParametersTbl();
				assignParam.setAssignParametersId(Integer.parseInt(request.getParameter("assignParamId")));
			}
			cardio.setAssignParametersTbl(assignParam);
			if(request.getParameter("finalRadResult")!=null && !request.getParameter("finalRadResult").equals("") ){
				cardio.setResultDesc(request.getParameter("finalRadResult"));
			}
			if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
				cardio.setAge(request.getParameter("age"));
			}
			if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
				String genderId	  =	util.getIDFromDesc("genderDesc", "genderId", "MasterGenderTbl", request.getParameter("gender"));
				masterGender      =	new MasterGenderTbl();
				masterGender.setGenderId(Integer.parseInt(genderId));
				cardio.setMasterGenderTbl(masterGender);
			}
			cardio.setPrintCount(0);
			//added by varshini
			if(request.getParameter("resultEnteredDoc")!=null && !request.getParameter("resultEnteredDoc").equals("")){
				empDetails			   =	new EmpDetailsTbl();
			    empDetails.setEmployeeId(Long.parseLong(request.getParameter("resultEnteredDoc")));
				cardio.setEmpDetailsTblByCardiology(empDetails);
			}
			if(request.getParameter("speciality")!=null && !request.getParameter("speciality").equals("")){
			    masterDepartment		=	new MasterDepartmentTbl();
			    masterDepartment.setDeptId(Integer.parseInt(request.getParameter("speciality")));
				cardio.setMasterDepartmentTblByCardiology(masterDepartment);
			}
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	=	new java.util.Date(serverTime);
			cardio.setGeneratedDate(resultdate);
			cardio.setGeneratedBy(genBy);
			
			boolean saveFlag			=	util.save(cardio);
			
			if(saveFlag){
				if(epiServ.getServiceRenderedId()!=0 && cardio.getPatientDetailsTbl()!=null && cardio.getPatientDetailsTbl().getPatientId()!=null && !cardio.getPatientDetailsTbl().getPatientId().equals("")){
				  dao.updateServiceAvail(cardio.getPatientDetailsTbl().getPatientId(),epiServ.getServiceRenderedId());
				}
				request.setAttribute("status","Cardiology Template Saved Successfully");
				request.setAttribute("cardiologyResultId",cardio.getCardiologyResultId().toString());
				
			}else{
				request.setAttribute("status","Cardiology Template Failed to Save");
			}
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
		}
		return mapping.findForward("display");
	}
	
	public ActionForward updateOpdResultTemplate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		CardiologyResultTbl cardio				=	new CardiologyResultTbl();
		EmpDetailsTbl   empDetails      		=	null;
		MasterDepartmentTbl masterDepartment	=	null;
		
		Integer cardiologyId	=   0;
		Long emptyLongValue		=   0l;
		HttpSession session		=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy			=	user.getUserName()+"-";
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
		try {
		
			if(request.getParameter("cardiologyResultId")!=null && !request.getParameter("cardiologyResultId").equalsIgnoreCase("")){
				
				cardiologyId=Integer.parseInt(request.getParameter("cardiologyResultId"));
				cardio=(CardiologyResultTbl)util.getObject("CardiologyResultTbl","cardiologyResultId" ,"",cardiologyId,emptyLongValue);
				

			}
			if(request.getParameter("finalRadResult")!=null && !request.getParameter("finalRadResult").equals("") ){
				cardio.setResultDesc(request.getParameter("finalRadResult"));
			}
			
			//added by varshini
			if(request.getParameter("resultEnteredDoc")!=null && !request.getParameter("resultEnteredDoc").equals("")){
				empDetails			   =	new EmpDetailsTbl();
			    empDetails.setEmployeeId(Long.parseLong(request.getParameter("resultEnteredDoc")));
				cardio.setEmpDetailsTblByCardiology(empDetails);
			}
			if(request.getParameter("speciality")!=null && !request.getParameter("speciality").equals("")){
			    masterDepartment		=	new MasterDepartmentTbl();
			    masterDepartment.setDeptId(Integer.parseInt(request.getParameter("speciality")));
				cardio.setMasterDepartmentTblByCardiology(masterDepartment);
			}
			
			util.update(cardio);
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
		}
		return mapping.findForward("display");
	}
	
	public ActionForward displayIpdResultTemplate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String serviceId							=	request.getParameter("serviceId");
		CardiologyResultTbl cardio					=	null;
		PatientDetailsTbl pat						=	null;
		EpisodeServiceRenderedTbl epiServ			=	null;
		EpisodeDetailsTbl episDet					=	null;
		MsMatServiceHeaderSpTbl msMat				=	null;
		AssignParametersTbl assign					=	null;
		MasterGenderTbl masterGenderTbl				=	null;
		Object obj									=	null;
		try {
			
			if(request.getParameter("patientId")!= null && !request.getParameter("patientId").equals("") && request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equals("")) {
				obj	=	util.getObjectWithTwoConditions("CardiologyResultTbl", "patientDetailsTbl.patientId", request.getParameter("patientId"), "episodeServiceRenderedTbl.serviceRenderedId", request.getParameter("serviceRenderedId"));
				if(obj!=null){
					cardio = (CardiologyResultTbl)obj;
				}else {
					cardio					=	new CardiologyResultTbl();
					epiServ					=	new EpisodeServiceRenderedTbl();
					
					if(request.getParameter("patientId") != null && !request.getParameter("patientId").equals("")) {
						pat 						=	new PatientDetailsTbl();
						pat.setPatientId(request.getParameter("patientId"));
						if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
							pat.setFirstName(request.getParameter("patientName"));
						}
						if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
							masterGenderTbl			=	new MasterGenderTbl();	
							masterGenderTbl.setGenderDesc(request.getParameter("gender"));
						}
						pat.setMasterGenderTbl(masterGenderTbl);
					}
					cardio.setPatientDetailsTbl(pat);
					if(request.getParameter("age")!=null && !request.getParameter("age").equals("")){
						cardio.setAge(request.getParameter("age"));
					}
					
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episDet					=	new EpisodeDetailsTbl();
						episDet.setEpisodeId(request.getParameter("episodeId"));
					}
					cardio.setEpisodeDetailsTbl(episDet);
					if(serviceId!=null && !serviceId.equals("")){
						assign		=	(AssignParametersTbl) util.getObject("AssignParametersTbl", "masterTestTbl.msMatServiceHeaderSpTbl.materialServiceSpId", serviceId, 0, 0);
					}
					if(assign!=null){
						if(assign.getMasterTestParametersTbl()!=null && assign.getMasterTestParametersTbl().getResultType()!=null && assign.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Template")){
							cardio.setResultDesc(assign.getMasterTestParametersTbl().getQualitativeResult());
						}
						cardio.setAssignParametersTbl(assign);
					}
					if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equals("")){
						epiServ.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRenderedId")));
					}
					
					if(request.getParameter("serviceId")!=null && !request.getParameter("serviceId").equals("")){
						msMat								=	new MsMatServiceHeaderSpTbl();
						msMat.setMaterialServiceSpId(request.getParameter("serviceId"));
						if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
							msMat.setMaterialDesc(request.getParameter("serviceName"));
						}
						epiServ.setMsMatServiceHeaderSpTbl(msMat);						
					}
					cardio.setEpisodeServiceRenderedTbl(epiServ);
				}
			}
			request.setAttribute("cardiologyBean",cardio);
			
			request.setAttribute("cardiologyId",cardio.getCardiologyResultId());
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
		}
		return mapping.findForward("display");
	}
	
	
	public ActionForward cardioPrintResultsearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		ArrayList printResultList = new ArrayList();
		CardiologyResultTbl cardioResultBean =	(CardiologyResultTbl) form;
		PatientDetailsTbl patDet			 =	null;
		String patid	=	request.getParameter("patientId");
		String dateFrom	=	request.getParameter("dateFrom");
		String dateTo	=	request.getParameter("dateTo");
		if(patid!=null && !patid.equals("")){
			patDet			=	new PatientDetailsTbl();
			patDet.setPatientId(patid);
			cardioResultBean.setPatientDetailsTbl(patDet);
		}
		
		printResultList = dao.cardioPrintResultsearch(patid,dateFrom,dateTo); 
		if (printResultList.size()>0) {
			request.setAttribute("printResultList", printResultList);
			request.setAttribute("dateFrom", dateFrom);
			request.setAttribute("dateTo", dateTo);
			request.setAttribute("patId", patid);
			request.setAttribute("display", "display");
		} else {
			request.setAttribute("empty", "empty");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward cardiologySamplePrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			String episodeId				=	request.getParameter("episodeId");
			String age						=	request.getParameter("age");
			String cardiologyResultId		=	request.getParameter("cardiologyResultId");
			CardiologyResultTbl	cardioBean	=	null;
			int printCount					=	0;
			SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm");
			String patientId		=	"";
			String patientName		=	"";
			String genderDesc		=	"";
			String resultDesc		=	"";
			String authDate			=	"";
			String authTime			=	"";
			String refDr			=	"";
			String consDr			=	"";
			String testName			=	"";
			Date currentDateTime	=	new Date();
			String referrelSource	= "";
			String refSourceName	=	"";
			
			ArrayList arrayList 	=	util.tableDetails("CardiologyResultTbl", "cardiologyResultId",cardiologyResultId );
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				cardioBean			=	(CardiologyResultTbl)it.next();
				authDate			=	sdf1.format(cardioBean.getGeneratedDate());
				authTime			=	sdf2.format(cardioBean.getGeneratedDate());
				if(cardioBean!=null){
					if(cardioBean.getPatientDetailsTbl()!=null && cardioBean.getPatientDetailsTbl().getPatientId()!=null && !cardioBean.getPatientDetailsTbl().getPatientId().equals("")){
						patientId		=	cardioBean.getPatientDetailsTbl().getPatientId();
						if(cardioBean.getPatientDetailsTbl().getFirstName()!=null && !cardioBean.getPatientDetailsTbl().getFirstName().equals("")){
							patientName		=	cardioBean.getPatientDetailsTbl().getFirstName();
						}
						if(cardioBean.getPatientDetailsTbl().getMasterGenderTbl()!=null && cardioBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !cardioBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
						}
					}
					if(cardioBean.getAge()!=null && !cardioBean.getAge().equals("")){
						age				=	cardioBean.getAge();
					}
					
					if(cardioBean.getEpisodeDetailsTbl()!=null){
						if(cardioBean.getEpisodeDetailsTbl().getEpisodeId()!=null && !cardioBean.getEpisodeDetailsTbl().getEpisodeId().equals("")){
							episodeId		=	cardioBean.getEpisodeDetailsTbl().getEpisodeId();
						}
						if(cardioBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
							consDr=cardioBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+cardioBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
						}
						if(cardioBean.getEpisodeDetailsTbl().getRefDoctor()!=null){
							refDr=cardioBean.getEpisodeDetailsTbl().getRefDoctor();
						}
					}
					if(cardioBean.getEpisodeServiceRenderedTbl()!=null && cardioBean.getEpisodeServiceRenderedTbl().getServiceRenderedId()!=null && !cardioBean.getEpisodeServiceRenderedTbl().getServiceRenderedId().equals("")){
					}
					if(cardioBean.getMasterGenderTbl()!=null && cardioBean.getMasterGenderTbl().getGenderDesc()!=null && !cardioBean.getMasterGenderTbl().getGenderDesc().equals("")){
						genderDesc		=	cardioBean.getMasterGenderTbl().getGenderDesc();
					}
					if(cardioBean.getResultDesc()!=null && !cardioBean.getResultDesc().equals("")){
						resultDesc		=	cardioBean.getResultDesc();
					}
					if(cardioBean.getAssignParametersTbl()!=null && cardioBean.getAssignParametersTbl().getMasterTestParametersTbl()!=null && cardioBean.getAssignParametersTbl().getMasterTestParametersTbl().getResultType()!=null && !cardioBean.getAssignParametersTbl().getMasterTestParametersTbl().getResultType().equals("")){
					}
					if(cardioBean.getAssignParametersTbl()!=null && cardioBean.getAssignParametersTbl().getMasterTestTbl()!=null && cardioBean.getAssignParametersTbl().getMasterTestTbl().getTestDesc()!=null && !cardioBean.getAssignParametersTbl().getMasterTestTbl().getTestDesc().equals("")){
						testName=cardioBean.getAssignParametersTbl().getMasterTestTbl().getTestDesc();
					}
					if(cardioBean.getAssignParametersTbl()!=null && cardioBean.getAssignParametersTbl().getMasterTestParametersTbl()!=null && cardioBean.getAssignParametersTbl().getMasterTestParametersTbl().getQualitativeResult()!=null && !cardioBean.getAssignParametersTbl().getMasterTestParametersTbl().getQualitativeResult().equals("")){
					}
					if(cardioBean.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && cardioBean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
						referrelSource		= cardioBean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
					}
					if(cardioBean.getEpisodeDetailsTbl().getRefDoctor()!=null && !cardioBean.getEpisodeDetailsTbl().getRefDoctor().equals("")) {
						refSourceName		= cardioBean.getEpisodeDetailsTbl().getRefDoctor();
					}
				}
			}
			
			Document document 		=	 new Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/cardiologyPrint"+patientId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
			// logo and address by varshini 
			float[] widthsH={1f};
	        PdfPTable tableH = new PdfPTable(widthsH);
	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			qrimgH.scaleToFit(520, 720);
			qrimgH.setAbsolutePosition(10, 500); 
			qrimgH.setLeft(0f);
			qrimgH.setAlignment(Image.ALIGN_LEFT);
			PdfPCell n11HHImg = new PdfPCell();
	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
	    	n11HHImg.setFixedHeight(85f);
	    	n11HHImg.addElement(qrimgH);
	    	tableH.addCell(n11HHImg);
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
		
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph pForm			=	new Paragraph("Department of Cardiology" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
	        pForm.setAlignment(Paragraph.ALIGN_CENTER);
	        document.add(pForm);
	        
	        Paragraph deptNames			=	new Paragraph(testName ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
	        deptNames.setAlignment(Paragraph.ALIGN_CENTER);
	        document.add(deptNames);
	        document.add(new Paragraph("\n"));
	        document.add(new Paragraph("\n"));
			
	        float[] widths={0.28f,0.35f,0.25f,0.35f};
	        PdfPTable table = new PdfPTable(widths);
	        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	        table.setWidthPercentage(100);
	        Paragraph a1 = new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
	        Paragraph a2 =new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
	        Paragraph a3 = new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a4 =new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			Paragraph b1 =new  Paragraph("Episode ID :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b2 =new  Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b3 =new  Paragraph("Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b4 =new  Paragraph(""+genderDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			Paragraph c1 =new  Paragraph("Age :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c2 =new  Paragraph(""+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c3 =new  Paragraph("Reported On :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c4 =new  Paragraph(""+authDate+" "+authTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			Paragraph d1 = new Paragraph("Refering Dr :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d2 =new  Paragraph(""+refDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d3 =new  Paragraph("Printed On :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d4 =new  Paragraph(""+sdf1.format(currentDateTime)+" "+sdf2.format(currentDateTime),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			Paragraph e1 =new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e2 =new  Paragraph(""+consDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e3 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e4 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(e1);
			table.addCell(e2);
			table.addCell(e3);
			table.addCell(e4);
			
			if(referrelSource!=null&&!referrelSource.equals("")){
				
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
				table.addCell(p31);
				table.addCell(p32);
			}
			
			document.add(table);
			document.add(new Paragraph("______________________________________________________________________"));
			document.add(new Paragraph("\n"));
			Paragraph mds			=	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			mds.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(mds);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
				float[] widthsDR={0.3f};
				PdfPTable table41 = new PdfPTable(widthsDR);
				table41.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table41.setWidthPercentage(100);
				Paragraph n1 = new Paragraph(resultDesc.replace("&nbsp;","").replaceAll("<br>","\n"),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table41.addCell(n1);
				document.add(table41);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] width={0.3f,0.85f,0.3f};
			PdfPTable table4 = new PdfPTable(width);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			Paragraph j1 =new  Paragraph("Comments :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph j2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph j3 =new  Paragraph("Signature",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table4.addCell(j1);
			table4.addCell(j2);
			table4.addCell(j3);
			document.add(table4);
			

			if(printCount!=0 && printCount!=1){
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				float[] width1={0.3f};
				PdfPTable table5 = new PdfPTable(width1);
				table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table5.setWidthPercentage(100);
				Paragraph k1 =new  Paragraph("Duplicate prints :"+(printCount-1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table5.addCell(k1);
				document.add(table5);
			}
			document.close();
			response.setContentType("APPLICATION/pdf");
			request.setAttribute("printFormId",patientId);
			
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("print");
	}
	
	public ActionForward cardiologySampleRePrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			try{
				
				String episodeId				=	request.getParameter("episodeId");
				String age						=	request.getParameter("age");
				String cardiologyResultId		=	request.getParameter("cardiologyResultId");
				CardiologyResultTbl	cardioBean	=	null;
				int printCount					=	0;
				
				SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm");
				String patientId		=	"";
				String patientName		=	"";
				String genderDesc		=	"";
				String resultDesc		=	"";
				String authDate			=	"";
				String authTime			=	"";
				String refDr			=	"";
				String consDr			=	"";
				Date currentDateTime	=	new Date();
				String  referrelSource  =  	"";
				String  refSourceName	=  	"";
				
				ArrayList arrayList 	=	util.tableDetails("CardiologyResultTbl", "cardiologyResultId",cardiologyResultId );
				Iterator it				=	arrayList.iterator();
				while(it.hasNext()) {
					cardioBean			=	(CardiologyResultTbl)it.next();
					authDate			=	sdf1.format(cardioBean.getGeneratedDate());
					authTime			=	sdf2.format(cardioBean.getGeneratedDate());
					if(cardioBean!=null){
						if(cardioBean.getPatientDetailsTbl()!=null && cardioBean.getPatientDetailsTbl().getPatientId()!=null && !cardioBean.getPatientDetailsTbl().getPatientId().equals("")){
							patientId		=	cardioBean.getPatientDetailsTbl().getPatientId();
							if(cardioBean.getPatientDetailsTbl().getFirstName()!=null && !cardioBean.getPatientDetailsTbl().getFirstName().equals("")){
								patientName		=	cardioBean.getPatientDetailsTbl().getFirstName();
							}
							if(cardioBean.getPatientDetailsTbl().getMasterGenderTbl()!=null && cardioBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !cardioBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){
							}
						}
						if(cardioBean.getAge()!=null && !cardioBean.getAge().equals("")){
							age				=	cardioBean.getAge();
						}
						if(cardioBean.getAssignParametersTbl()!=null && cardioBean.getAssignParametersTbl().getAssignParametersId()!=null && !cardioBean.getAssignParametersTbl().getAssignParametersId().equals("")){
						}
						if(cardioBean.getGeneratedBy()!=null && !cardioBean.getGeneratedBy().equals("")){
						}
						if(cardioBean.getGeneratedDate()!=null && !cardioBean.getGeneratedDate().equals("")){
						}
						if(cardioBean.getCardiologyResultId()!=null && !cardioBean.getCardiologyResultId().equals("")){
						}
						if(cardioBean.getEpisodeDetailsTbl()!=null && cardioBean.getEpisodeDetailsTbl().getEpisodeId()!=null && !cardioBean.getEpisodeDetailsTbl().getEpisodeId().equals("")){
							episodeId		=	cardioBean.getEpisodeDetailsTbl().getEpisodeId();
							if(cardioBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
								consDr=cardioBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+cardioBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
							if(cardioBean.getEpisodeDetailsTbl().getRefDoctor()!=null){
								refDr=cardioBean.getEpisodeDetailsTbl().getRefDoctor();
							}
						}
						if(cardioBean.getEpisodeServiceRenderedTbl()!=null && cardioBean.getEpisodeServiceRenderedTbl().getServiceRenderedId()!=null && !cardioBean.getEpisodeServiceRenderedTbl().getServiceRenderedId().equals("")){
						}
						if(cardioBean.getMasterGenderTbl()!=null && cardioBean.getMasterGenderTbl().getGenderDesc()!=null && !cardioBean.getMasterGenderTbl().getGenderDesc().equals("")){
							genderDesc		=	cardioBean.getMasterGenderTbl().getGenderDesc();
						}
						if(cardioBean.getResultDesc()!=null && !cardioBean.getResultDesc().equals("")){
							resultDesc		=	cardioBean.getResultDesc();
						}
						if(cardioBean.getAssignParametersTbl()!=null && cardioBean.getAssignParametersTbl().getMasterTestParametersTbl()!=null && cardioBean.getAssignParametersTbl().getMasterTestParametersTbl().getResultType()!=null && !cardioBean.getAssignParametersTbl().getMasterTestParametersTbl().getResultType().equals("")){
						}
						if(cardioBean.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && cardioBean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
							referrelSource		= cardioBean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
						}
						if(cardioBean.getEpisodeDetailsTbl().getRefDoctor()!=null && !cardioBean.getEpisodeDetailsTbl().getRefDoctor().equals("")) {
							refSourceName		= cardioBean.getEpisodeDetailsTbl().getRefDoctor();
						}
					}
					int printCnt	=	0;
					if(patientId!=null && !patientId.equals("") && cardiologyResultId!=null && !cardiologyResultId.equals("")){
						printCnt	=	dao.getPrintCount(patientId,cardiologyResultId,printCount);
						printCount	=	printCnt;
					}
					if(printCount == 0){
						   printCount++;
					}else{
						   printCount++;
					}
					dao.updatePrintCount(patientId,cardiologyResultId,printCount);
				}
			
				Document document 		=	 new Document(PageSize.A4, 50, 50, 30, 30);
				String str 				=	 request.getRealPath("/");
				str 					=	 str+"/Prints/cardiologyPrint"+patientId+".pdf";
				PdfWriter.getInstance(document,new FileOutputStream(str));
				document.open();
				document.add(new Paragraph("\n"));
				// logo and address by Rahiman 
				  float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
	    	
				
				Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
				pa.setAlignment(Element.ALIGN_CENTER);
				
				
				
				Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa11.setAlignment(Element.ALIGN_CENTER);
				
				Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				pa12.setAlignment(Element.ALIGN_CENTER);
				
				PdfPCell n1M1 	= 	new PdfPCell();
				n1M1.setBorder(PdfPCell.NO_BORDER);
				n1M1.addElement(pa);	
				n1M1.addElement(pa11);	
				n1M1.addElement(pa12);
				//tableH.addCell(n1M1);
				PdfPCell n11HHImg1 = new PdfPCell();
		    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
				tableH.addCell(n11HHImg1);
			    document.add(tableH);
			    document.add(new Paragraph("\n"));
				Paragraph pForm			=	new Paragraph("Department of Cardiology" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
		        pForm.setAlignment(Paragraph.ALIGN_CENTER);
		        document.add(pForm);
		        
		        Paragraph deptNames			=	new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
		        deptNames.setAlignment(Paragraph.ALIGN_CENTER);
		        document.add(deptNames);
		        document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				
				 float[] widths={0.28f,0.35f,0.25f,0.35f};
			        PdfPTable table = new PdfPTable(widths);
			        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			        table.setWidthPercentage(100);
			        Paragraph a1 = new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph a2 =new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph a3 = new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph a4 =new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(a1);
					table.addCell(a2);
					table.addCell(a3);
					table.addCell(a4);
					Paragraph b1 =new  Paragraph("Episode ID :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph b2 =new  Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph b3 =new  Paragraph("Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph b4 =new  Paragraph(""+genderDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(b1);
					table.addCell(b2);
					table.addCell(b3);
					table.addCell(b4);
					Paragraph c1 =new  Paragraph("Age :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph c2 =new  Paragraph(""+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph c3 =new  Paragraph("Reported On :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph c4 =new  Paragraph(""+authDate+" "+authTime,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(c1);
					table.addCell(c2);
					table.addCell(c3);
					table.addCell(c4);
					Paragraph d1 = new Paragraph("Refering Dr :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph d2 =new  Paragraph(""+refDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph d3 =new  Paragraph("Printed On :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph d4 =new  Paragraph(""+sdf1.format(currentDateTime)+" "+sdf2.format(currentDateTime),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(d1);
					table.addCell(d2);
					table.addCell(d3);
					table.addCell(d4);
					Paragraph e1 =new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph e2 =new  Paragraph(""+consDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph e3 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph e4 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table.addCell(e1);
					table.addCell(e2);
					table.addCell(e3);
					table.addCell(e4);
					if(referrelSource!=null&&!referrelSource.equals("")){
						PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table.addCell(p29);
						table.addCell(p30);
						PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table.addCell(p31);
						table.addCell(p32);
					}
					document.add(table);
					document.add(new Paragraph("______________________________________________________________________"));
					document.add(new Paragraph("\n"));
					Paragraph mds			=	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
					mds.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(mds);
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
						float[] widthsDR={0.3f};
						PdfPTable table4 = new PdfPTable(widthsDR);
						table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table4.setWidthPercentage(100);
						Paragraph n1 = new Paragraph(resultDesc.replace("&nbsp;","").replaceAll("<br>","\n"),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table4.addCell(n1);
						document.add(table4);
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					document.add(new Paragraph("\n"));
					
					float[] width={0.3f,0.85f,0.3f};
					PdfPTable table5 = new PdfPTable(width);
					table5.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table5.setWidthPercentage(100);
					Paragraph j1 =new  Paragraph("Comments :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph j2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					Paragraph j3 =new  Paragraph("Signature",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					table5.addCell(j1);
					table5.addCell(j2);
					table5.addCell(j3);
					document.add(table5);
					
					if(printCount!=0 && printCount!=1){
						document.add(new Paragraph("\n"));
						document.add(new Paragraph("\n"));
						document.add(new Paragraph("\n"));
						document.add(new Paragraph("\n"));
						float[] width1={0.3f};
						PdfPTable table6 = new PdfPTable(width1);
						table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table6.setWidthPercentage(100);
						Paragraph k1 =new  Paragraph("Duplicate prints :"+(printCount-1),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table6.addCell(k1);
						document.add(table6);
					}
			        document.close();
			        response.setContentType("APPLICATION/pdf");
					request.setAttribute("printFormId",patientId);
					}catch(Exception e){
						log.error(e);
					}
			return mapping.findForward("success");
	}
	
	
	public ActionForward getCancelCardiologyServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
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
	
	public ActionForward cancelCardiologyService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Utility	util					=	 Utility.getInstance();
		String dateformat              = "";
		try{
			
			if(request.getParameter("cancelDate")!=null && !request.getParameter("cancelDate").equalsIgnoreCase("")){
				SimpleDateFormat formatter3=new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat	formatter5	=	new SimpleDateFormat("yyyy-MM-dd  HH:mm:ss ");
				Date date123 = formatter3.parse(request.getParameter("cancelDate"));
				 dateformat = formatter5.format(date123);
				
			}	
			
			dao.updateEpisodeServiceRenderedForCanceCardiologyService(request.getParameter("serviceRenderId"),request.getParameter("cancelBywhom"), dateformat,request.getParameter("remarks"),request.getParameter("authorizedBy") );
			request.setAttribute("status","Cancelled Successfully" );
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping .findForward("cancel");
	}

	
	public ActionForward searchCardiologyForCancelPatientOpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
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
		EntityWithPageCount ep	=	dao.searchCardiologyForCancelPatientOpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
					//13)Cancelled Reasons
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
			if (sorIndex == 0){
				List<JsonArray> jsonObjects = new ArrayList<JsonArray>();
				
				for(int inc=0;inc<data.size();inc++){
					JsonArray data1 = data.getAsJsonArray().get(inc).getAsJsonArray();
					jsonObjects.add(data1);	
				}
				Collections.sort(jsonObjects, new Comparator<JsonArray>(){
					
					public int compare(JsonArray a,  JsonArray b){	
						if(sortDirec.equals("asc")){
							return a.getAsJsonArray().get(0).toString().compareTo(b.getAsJsonArray().get(0).toString());	
						}
						if(sortDirec.equals("desc")){
							return b.getAsJsonArray().get(0).toString().compareTo(a.getAsJsonArray().get(0).toString());
						}
						return a.getAsJsonArray().get(0).toString().compareTo(b.getAsJsonArray().get(0).toString());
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
	
	public ActionForward searchCardiologyForCancelPatientIpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<IPDCardiologyWorkListVO> list	=	new ArrayList<IPDCardiologyWorkListVO>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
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
		EntityWithPageCount ep	=	dao.searchCardiologyForCancelPatientIpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		final String sortDirec = param.sSortDirection;
		final int sorIndex =  param.iSortColumnIndex;
		String cancelledReamarks="";
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int k=1;
			for(IPDCardiologyWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(k));
				//episodeServiceRenderedId
				if(ed.getServiceRenderedId()!=null && !ed.getServiceRenderedId().equals("")){
					row.add(new JsonPrimitive(ed.getServiceRenderedId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.getPatientId() !=null && !ed.getPatientId().equals("")){
					row.add(new JsonPrimitive(ed.getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patientName	=	"";
				if(ed.getFirstName()!=null && !ed.getFirstName().equals("")){
					patientName	=	ed.getFirstName();
				}
				if(ed.getLastName()!=null && !ed.getLastName().equals("")){
					patientName	=	patientName +" "+ ed.getLastName();
				}
				row.add(new JsonPrimitive(patientName));
				
				//Age
				if(ed.getDob()!=null && !ed.getDob().equals("")){
					row.add(new JsonPrimitive(ed.getDob()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//gender
				if(ed.getGender()!=null && !ed.getGender().equals("")){
					row.add(new JsonPrimitive(ed.getGender()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//EncounterId
				if(ed.getEpisodeId()!=null && !ed.getEpisodeId().equals("")){
					row.add(new JsonPrimitive(ed.getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				//service Id
				if(ed.getServiceId()!=null && !ed.getServiceId().equals("")){
					row.add(new JsonPrimitive(ed.getServiceId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//service name
				if(ed.getServiceName()!=null && !ed.getServiceName().equals("")){
					row.add(new JsonPrimitive(ed.getServiceName()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// PrescribedBy 
				if(ed.getPrescribedBy()!= null && !ed.getPrescribedBy().equals("")) {
					row.add(new JsonPrimitive(ed.getPrescribedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.getGeneratedDate()!= null && !ed.getGeneratedDate().equals("")) {
					row.add(new JsonPrimitive(sdf.format(ed.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Floor/Nursing Station 6
				String floorNS="";
				if(ed.getFloor()!=null && !ed.getFloor().equals("")){
					floorNS	=	ed.getFloor();
				}
				if(ed.getNursingStation()!=null && !ed.getNursingStation().equals("")){
					floorNS	=	floorNS + " / "+ed.getNursingStation();
				}
				row.add(new JsonPrimitive(floorNS));
 
				//Room/Bed 7
				String roomBed="";
				if(ed.getRoom()!=null && !ed.getRoom().equals("")){
					roomBed	=	ed.getRoom();
				}
				if(ed.getBedName()!=null && !ed.getBedName().equals("")){
					roomBed	=	roomBed + " / "+ed.getBedName();
				}
				row.add(new JsonPrimitive(roomBed));
				
				//Cancelled Remarks
				if(ed.getCancellRemarks()!=null && !ed.getCancellRemarks().equals("")){
					cancelledReamarks=ed.getCancellRemarks();
				}
				row.add(new JsonPrimitive(cancelledReamarks));
					
				row.add(new JsonPrimitive(""));
				data.add(row);
				k++;
			}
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
		Date date		=new Date(serverTime);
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
		Session hibernateSession = null;
		try{
		EpisodeStatusTbl est			=new EpisodeStatusTbl();
		EpisodeServiceRenderedTbl ers	=new EpisodeServiceRenderedTbl();
		int episodeServiceRenderedId	=0;
		String cardioStatus				=""	;	
		String currentAction			="";
		
		if(request.getParameter("cardioStatus")!=null && !request.getParameter("cardioStatus").equals("")){
			cardioStatus = request.getParameter("cardioStatus");
		}
		if(request.getParameter("serviceRenderedId")!=null && !request.getParameter("serviceRenderedId").equalsIgnoreCase("")){
			episodeServiceRenderedId=Integer.parseInt(request.getParameter("serviceRenderedId"));
			est=(EpisodeStatusTbl)util.getObject("EpisodeStatusTbl","episodeServiceRenderedTbl.serviceRenderedId" ,"",episodeServiceRenderedId,0 );

		}
		hibernateSession = HibernateUtil.getSessionFactory().openSession();
		hibernateSession.beginTransaction();
		
		if(est!=null){
		if(cardioStatus.equalsIgnoreCase("procedureStart")){
		
		currentAction="Procedure Started";
		est.setProcedureStart(new Date(System.currentTimeMillis()));
		
		}
		if(cardioStatus.equalsIgnoreCase("procedureend")){
			ers=est.getEpisodeServiceRenderedTbl();
			currentAction="Procedure Endes";
			est.setProcedureTime(new Date(System.currentTimeMillis()));
		}
		
		if(cardioStatus.equalsIgnoreCase("checkOut")){
			currentAction="Check Out";
			est.setCheckOutTime(new Date(System.currentTimeMillis()));			
		}
		
			ers=est.getEpisodeServiceRenderedTbl();
			ers.setStatus(currentAction);
			util.update(ers);
			est.setEpisodeServiceRenderedTbl(ers);			
			util.updateWithOutCommit(est, hibernateSession);
			
			hibernateSession.getTransaction().commit();
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print("success");
		}else{
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print("failure");
		}
		if(!response.isCommitted()) {
			return mapping.findForward("success");
		} else {
			return null;
		}
	} catch (JsonIOException e) {
		util.printStackTraceMessage(e);
		log.error(e);
		hibernateSession.getTransaction().rollback();
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}finally{
		if(hibernateSession!=null && hibernateSession.isOpen()){
			hibernateSession.close();
		}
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
		ers.setStatus("Procedure Endes");
		util.update(ers);
		est.setEpisodeServiceRenderedTbl(ers);
		est.setProcedureTime(new Date(System.currentTimeMillis()));
		util.update(est);
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("sucess");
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
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("sucess");
	}
}	

