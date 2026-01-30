package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.PatientFamilyHistoryTbl;
import com.cgsl.neura.bean.PatientMedicalBackgroundTbl;
import com.cgsl.neura.bean.PatientScreeningTbl;
import com.cgsl.neura.bean.PatientVitalsTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes"})
public class PatientScreeningDBAction extends DispatchAction {
	
	PatientScreeningDAO dao     			=   new PatientScreeningDAO();
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(PatientScreeningDBAction.class);
	DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
	DateFormat timeFormatter	=	new SimpleDateFormat("hh:mm:ss");
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<PatientScreeningTbl> list	=	new ArrayList<PatientScreeningTbl>();
		String fromDate1		=	request.getParameter("fromDate1");
		String toDate1			=	request.getParameter("toDate1");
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
		EntityWithPageCount ep	=	dao.searchPatientScreening(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(PatientScreeningTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				// PatientScreening Id
				row.add(new JsonPrimitive(ed.getPatientScreeningId()));
				//patient Id
				if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getPatientId() !=null){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getMiddleName() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("") && ed.getPatientDetailsTbl().getLastName() != null && !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()+" "+ed.getPatientDetailsTbl().getLastName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getFirstName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getMiddleName()));
				} else if(ed.getPatientDetailsTbl() != null && !ed.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode id
				if(ed.getEpisodeDetailsTbl() != null && ed.getEpisodeDetailsTbl().getEpisodeId()!=null) {
					row.add(new JsonPrimitive(ed.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Risk
				if(ed.getRisk()!=null) {
					row.add(new JsonPrimitive(ed.getRisk()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCounsellingNeed()!=null) {
					if(ed.getCounsellingNeed()==1){
						row.add(new JsonPrimitive("Yes"));
					}else{
						row.add(new JsonPrimitive("No"));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				//ReviewDate date
				if(ed.getReviewDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getReviewDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//GeneratedDate date
				if(ed.getGeneratedDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(ed.getGeneratedDate())));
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	

	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			PatientScreeningTbl bean		=	new PatientScreeningTbl();
			PatientMedicalBackgroundTbl medicalLBean =  	null;
			PatientVitalsTbl vitalsBean 	=  	null;
			String patientScreenID			=	"";
			ArrayList personalHistoryList 	=  	null;
			ArrayList familyHistoryList 	=  	null;
			ArrayList serviceList 			=  	null;
			if(request.getParameter("patientScreeningId")!=null && !request.getParameter("patientScreeningId").equals("")){
				patientScreenID	=	request.getParameter("patientScreeningId");
				bean   = (PatientScreeningTbl)util.getObject("PatientScreeningTbl", "patientScreeningId", patientScreenID, 0, 0);
			}
			if(bean!=null){
				medicalLBean   		= 	(PatientMedicalBackgroundTbl)util.getObject("PatientMedicalBackgroundTbl", "patientScreeningTbl.patientScreeningId", patientScreenID, 0, 0);
				vitalsBean			= 	(PatientVitalsTbl)util.getObject("PatientVitalsTbl", "patientScreeningTbl.patientScreeningId", patientScreenID, 0, 0);
				personalHistoryList =	util.tableDetails("PatientPersonalHistoryTbl", "dcId",patientScreenID );
				familyHistoryList	=	util.tableDetails("PatientFamilyHistoryTbl", "dcId",patientScreenID );
				serviceList	     	=	util.tableDetails("EpisodeServiceRenderedTbl", "processId",patientScreenID );
				Collection c 			=  null;
				if(familyHistoryList!=null && familyHistoryList.size()>0){
					Hashtable ht			=	new Hashtable();
					Iterator tit			=	familyHistoryList.iterator();
					while(tit.hasNext()) {
						PatientFamilyHistoryTbl t			=	(PatientFamilyHistoryTbl )tit.next();
						if(ht.containsKey(t.getMasterIcdCodesTbl().getIcdCodeId())){
							PatientFamilyHistoryTbl r		=	(PatientFamilyHistoryTbl)ht.get(t.getMasterIcdCodesTbl().getIcdCodeId()); 
							PatientFamilyHistoryTbl rnew	=	new PatientFamilyHistoryTbl();
							if(r.getRelation()!=null && t.getRelation()!=null) {
								rnew.setRelation(r.getRelation()+", "+t.getRelation());
							}
							rnew.setMasterIcdCodesTbl(t.getMasterIcdCodesTbl());
							rnew.setDcId(r.getDcId());
							ht.remove(r.getMasterIcdCodesTbl().getIcdCodeId());
							ht.put(rnew.getMasterIcdCodesTbl().getIcdCodeId(),rnew);
						} else {
							ht.put(t.getMasterIcdCodesTbl().getIcdCodeId(),t);
						}
					}
					c 			= 	ht.values();
				}
				request.setAttribute("patientScreeningBean", bean);
				request.setAttribute("medicalLBean", medicalLBean);
				request.setAttribute("personalHistoryList", personalHistoryList);
				request.setAttribute("vitalsBean", vitalsBean);
				request.setAttribute("familyHistoryList", c);
				request.setAttribute("serviceList", serviceList);
			}
			request.setAttribute("buttonText","update");
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("display");	
	}

	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		return mapping.findForward("success");
	}
}