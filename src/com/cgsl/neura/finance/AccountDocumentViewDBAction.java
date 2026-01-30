package com.cgsl.neura.finance;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.AccountDocumentVO;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
/**
 * Feb 6, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})

public class AccountDocumentViewDBAction extends DispatchAction {
	org.apache.log4j.Logger log				=	Logger.getLogger(AccountDocumentViewDBAction.class);
	Utility util 							= 	Utility.getInstance();
	AccountDocumentViewDAO dao				=	new AccountDocumentViewDAO();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patients list
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		ArrayList<AccountDocumentVO> list	=	new ArrayList<AccountDocumentVO>();
		String dfromDate					=	request.getParameter("docFromDate");
		String dtoDate						=	request.getParameter("docToDate");
		String pfromDate					=	request.getParameter("postFromDate");
		String ptoDate						=	request.getParameter("postToDate");
		Date docFromDate					=	null;
		Date docToDate						=	null;
		Date postFromDate					=	null;
		Date postToDate						=	null;
		if(dfromDate!=null && !dfromDate.equals("")){
			docFromDate						=	util.convertStringToDateFormat(dfromDate);
		}
		if(dtoDate!=null && !dtoDate.equals("")){
			docToDate						=	util.convertStringToDateFormat(dtoDate);
		}
		if(pfromDate!=null && !pfromDate.equals("")){
			postFromDate					=	util.convertStringToDateFormat(pfromDate);
		}
		if(ptoDate!=null && !ptoDate.equals("")){
			postToDate						=	util.convertStringToDateFormat(ptoDate);
		}
		list								=	dao.search(docFromDate,docToDate,postFromDate,postToDate,util.getDateFormat());
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 						= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 						= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 						= 	list.size();
		List<AccountDocumentVO> patient 	= 	new LinkedList<AccountDocumentVO>();
		for(AccountDocumentVO l : list){
			if(	l.getDocumentNo() !=null && l.getDocumentNo().toLowerCase().contains(param.sSearch.toLowerCase())
					||
					(l.getFiscalYear()!=null && l.getFiscalYear().toString().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getPostingDateFrom()!=null && l.getPostingDateFrom().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getDocumentDateFrom()!=null && l.getDocumentDateFrom().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					l.getServiceEntityName().toLowerCase().contains(param.sSearch.toLowerCase())) {
				patient.add(l); // add patient that matches given search criterion
			}
		}
		iTotalDisplayRecords 				= 	patient.size(); // number of patient that match search criterion should be returned
		final int sortColumnIndex 			= 	param.iSortColumnIndex;
		final int sortDirection 			= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(patient, new Comparator<AccountDocumentVO>() {
			//@Override
			public int compare(AccountDocumentVO loc1, AccountDocumentVO loc2) {	
				switch(sortColumnIndex) {
				case 0:
					return loc1.getDocumentNo().compareTo(loc2.getDocumentNo()) * sortDirection;
				case 1:
					return loc1.getServiceEntityName().compareTo(loc2.getServiceEntityName()) * sortDirection;
				case 2:
					return loc1.getFiscalYear().compareTo(loc2.getFiscalYear()) * sortDirection;
				case 3:
					if(loc1.getPostingDateFrom()!=null && loc2.getPostingDateFrom()!=null){
						return loc1.getPostingDateFrom().compareTo(loc2.getPostingDateFrom()) * sortDirection;
					}else{
						return 0;
					}
				case 4:
					if(loc1.getDocumentDateFrom()!=null && loc2.getDocumentDateFrom()!=null){
						return loc1.getDocumentDateFrom().compareTo(loc2.getDocumentDateFrom()) * sortDirection;
					}else{
						return 0;
					}
				}
				return 0;
			}
		});
		if(patient.size() < param.iDisplayStart + param.iDisplayLength) {
			patient 						= 	patient.subList(param.iDisplayStart, patient.size());
		} else {
			patient 						= 	patient.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(AccountDocumentVO l : patient) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getDocumentNo()));
				row.add(new JsonPrimitive(l.getServiceEntityName()));
				row.add(new JsonPrimitive(l.getFiscalYear()));
				row.add(new JsonPrimitive(l.getPostingDateFrom()));
				row.add(new JsonPrimitive(l.getDocumentDateFrom()));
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			AccountDocumentVO bean 			= 	(AccountDocumentVO)form;
			ArrayList list					=	new ArrayList();
			list							=	dao.getDetailsForTransaction(bean);
			if(list.size()>0){
				Iterator it					=	list.iterator();
				while(it.hasNext()){
					AccountDocumentVO vo	=	(AccountDocumentVO)it.next();
					request.setAttribute("AccountDocumentBean",vo);
				}
				request.setAttribute("ListOfAccountDocuments",list);		
			}else{
				request.setAttribute("status","No Records Found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}		
		return mapping.findForward("success");
	}
}