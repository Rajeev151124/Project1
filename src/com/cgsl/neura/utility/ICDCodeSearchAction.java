package com.cgsl.neura.utility;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.ServiceSearchInputVO;
import com.cgsl.neura.bean.masterIcdCodesDllTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings("unchecked")
public class ICDCodeSearchAction extends DispatchAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(ICDCodeSearchAction.class);	
	ICDCodeSearchDAO   dao                  =   new ICDCodeSearchDAO();
	Utility	util							=	Utility.getInstance();
	
	public ActionForward searchICDCodes(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<masterIcdCodesDllTbl> list	=	new ArrayList<masterIcdCodesDllTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(masterIcdCodesDllTbl ed : list) {
				JsonArray row 				= 	new JsonArray();
			//  getIcdCodeId
							if(ed.getIcdCodeId() != null && ed.getIcdCodeId() != null) {
								row.add(new JsonPrimitive(ed.getIcdCodeId()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							// getIcdCodeShortDesc
							if(ed.getIcdCodeShortDesc()   !=null && ed.getIcdCodeShortDesc() !=null){
								row.add(new JsonPrimitive(ed.getIcdCodeShortDesc()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							 // chapter
							if(ed.getChapter()   !=null && ed.getChapter() !=null){
								row.add(new JsonPrimitive(ed.getChapter()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							// chaper desc
							if(ed.getTittle()   !=null && ed.getTittle()  !=null){
								row.add(new JsonPrimitive(ed.getTittle() ));
							}else{
								row.add(new JsonPrimitive(""));
							}
							  // getCodeGroup
							if(ed.getCodeGroup()   !=null && ed.getCodeGroup() !=null){
								row.add(new JsonPrimitive(ed.getCodeGroup()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							// getCodeGroupDesc
							if(ed.getCodeGroupDesc()   !=null && ed.getCodeGroupDesc() !=null){
								row.add(new JsonPrimitive(ed.getCodeGroupDesc()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							//  getCodeSubGroup
							if(ed.getCodeSubGroup()   !=null && ed.getCodeSubGroup() !=null){
								row.add(new JsonPrimitive(ed.getCodeSubGroup()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							// sub groupDesc
							if(ed.getCodeSubGroupDesc()   !=null && ed.getCodeSubGroupDesc() !=null){
								row.add(new JsonPrimitive(ed.getCodeSubGroupDesc()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							// getCodeSubGroupLevel
							if(ed.getCodeSubGroupLevel()   !=null && ed.getCodeSubGroupLevel() !=null){
								row.add(new JsonPrimitive(ed.getCodeSubGroupLevel()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							// getCodeSubGroupLevelDesc
							if(ed.getCodeSubGroupLevelDesc()   !=null && ed.getCodeSubGroupLevelDesc() !=null){
								row.add(new JsonPrimitive(ed.getCodeSubGroupLevelDesc()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(ed.getIcdCodeLongDesc()   !=null && ed.getIcdCodeLongDesc() !=null){
								row.add(new JsonPrimitive(ed.getIcdCodeLongDesc()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	//Modified code by Anil for getting drugs if have stock in clinical record.Done after discussing with Kiran
	/**
	 * getting Drug Values in SFS
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchDrugs(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		ArrayList<ServiceSearchInputVO> list=	new ArrayList<ServiceSearchInputVO>();
		String purpose						=	request.getParameter("purpose");
		if(purpose.equals("drugs")){
			list								=	dao.searchDrugsForClinicalRecord();
		}else{
			list								=	dao.searchDrugs();
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 						= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters drugs by keyword
		JsonArray data 						= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 						= 	list.size();
		List<ServiceSearchInputVO> drugs	= 	new LinkedList<ServiceSearchInputVO>();
		for(ServiceSearchInputVO l : list) {
			if(	l.getDrugId().toString().toLowerCase().contains(param.sSearch.toLowerCase())
				|| l.getDrugDesc().toLowerCase().contains(param.sSearch.toLowerCase())
				|| l.getMoleculeDesc().toLowerCase().contains(param.sSearch.toLowerCase())
				|| l.getRoute().toLowerCase().contains(param.sSearch.toLowerCase())
				|| l.getStorageLocation().toLowerCase().contains(param.sSearch.toLowerCase())
				|| l.getDosage().toLowerCase().contains(param.sSearch.toLowerCase()) ) {			
				drugs.add(l); // add drug that matches given search criterion
			}
		}
		iTotalDisplayRecords 				= 	drugs.size(); // number of drugs that match search criterion should be returned
		final int sortColumnIndex 			= 	param.iSortColumnIndex;
		final int sortDirection 			= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(drugs, new Comparator<ServiceSearchInputVO>() {
			//@Override
			public int compare(ServiceSearchInputVO aa1, ServiceSearchInputVO aa2) {	
				switch(sortColumnIndex) {
					case 0:
						return aa1.getDrugId().compareTo(aa2.getDrugId()) * sortDirection;
					case 1:
						return aa1.getDrugDesc().compareTo(aa2.getDrugDesc()) * sortDirection;
					case 2:
						return aa1.getMoleculeDesc().compareTo(aa2.getMoleculeDesc()) * sortDirection;
					case 3:
						return aa1.getRoute().compareTo(aa2.getRoute()) * sortDirection;
					case 4:
						return aa1.getStorageLocation().compareTo(aa2.getStorageLocation()) * sortDirection;
					case 5:
						return aa1.getDosage().compareTo(aa2.getDosage()) * sortDirection;	
				}
				return 0;
			}
		});
		if(drugs.size() < param.iDisplayStart + param.iDisplayLength) {
			drugs 							= 	drugs.subList(param.iDisplayStart, drugs.size());
		} else {
			drugs 							= 	drugs.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(ServiceSearchInputVO l : drugs) {
				JsonArray row 				= 	new JsonArray();
				//  drugId
				if(l.getDrugId()!= null ){
					row.add(new JsonPrimitive(l.getDrugId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// DrugDesc
				if(l.getDrugDesc() != null && l.getDrugDesc() != null) {
					row.add(new JsonPrimitive(l.getDrugDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Molecule
				if(l.getMoleculeDesc() != null && l.getMoleculeDesc() != null) {
					row.add(new JsonPrimitive(l.getMoleculeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Route
				if(l.getRoute() != null && l.getRoute() != null) {
					row.add(new JsonPrimitive(l.getRoute()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Storage Location
				if(l.getStorageLocation() != null && l.getStorageLocation() != null) {
					row.add(new JsonPrimitive(l.getStorageLocation()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Dosage
				if(l.getDosage() != null && l.getDosage() != null) {
					row.add(new JsonPrimitive(l.getDosage()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//stock
				if(l.getStock()!=0 ){
					row.add(new JsonPrimitive(l.getStock()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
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
	
}