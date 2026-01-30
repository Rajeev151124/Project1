package com.cgsl.neura.inventory;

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

import com.cgsl.neura.bean.IndentIssueItemTbl;
import com.cgsl.neura.bean.StockReturnHeaderTbl;
import com.cgsl.neura.bean.StockReturnItemTbl;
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
public class MaterialWLDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(MaterialWLDBAction.class);
	Utility util						=	Utility.getInstance();
	MaterialWLDAO dao					=	new MaterialWLDAO();
	SimpleDateFormat sdf2 				= 	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfdate			=	new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward searchSubStoreIndent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1			=	request.getParameter("fromDate");
		String toDate1				=	request.getParameter("toDate");
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer loginUserStoreCode	= 0;
		if(user.getMasterStoreTbl()!=null){
			loginUserStoreCode	=	user.getMasterStoreTbl().getStoreId();
		}
		Date fromDate				=	null;
		Date toDate					=	null;
		String fromStore 			=	"";
		String toStore 				=	"";
		Long indentID 				=	0l;
		String status 				= 	"";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
			fromStore = request.getParameter("fromStore");
			
		}
		if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
			toStore = request.getParameter("toStore");
			
		}
		if(request.getParameter("indentID")!=null && !request.getParameter("indentID").equals("")){
			indentID = Long.parseLong(request.getParameter("indentID"));
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			status = request.getParameter("status");
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSubStoreIndent(fromDate, toDate,fromStore,toStore,indentID,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),loginUserStoreCode);
		list					=	ep.getObjects();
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
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				//from store
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//to store
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//indented by
				if(ed[2]!=null && !ed[2].equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//apprvd by
				if(ed[3]!=null&& !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//indent id
				if(ed[4]!=null&& !ed[4].equals("")){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// indent date & time
				if(ed[5]!=null){
					row.add(new JsonPrimitive(sdf.format((Date)ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//status
				if(ed[6] !=null&& !ed[6].equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//substore status
				if(ed[10] !=null&& !ed[10].equals("")){
					row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//rejected reason
				if(ed[7]!= null && !ed[7].equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// issused date & time
				if(ed[8]!=null){
					row.add(new JsonPrimitive(sdf.format((Date)ed[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//remarks
				if(ed[9] !=null&& !ed[9].equals("")){
					row.add(new JsonPrimitive(ed[9].toString()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	
	public ActionForward searchReturn(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1			=	request.getParameter("fromDate");
		String toDate1				=	request.getParameter("toDate");
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null ){
			genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		Integer loginUserStoreCode =0;
		if(user.getMasterStoreTbl()!=null){
		 loginUserStoreCode	=	user.getMasterStoreTbl().getStoreId();
		}
		
		Date fromDate				=	null;
		Date toDate					=	null;
		String fromStore 			=	"";
		String toStore 				=	"";
		Long returnID 				=	0l;
		String status 				= 	"";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
			fromStore = request.getParameter("fromStore");
		}
		if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
			toStore = request.getParameter("toStore");
		}
		if(request.getParameter("returnID")!=null && !request.getParameter("returnID").equals("")){
			returnID = Long.parseLong(request.getParameter("returnID"));
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			status = request.getParameter("status");
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchReturn(fromDate, toDate,fromStore,toStore,returnID,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),loginUserStoreCode);
		list					=	ep.getObjects();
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
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				//reqired qty
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//returned by
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//apprvd  by
				if(ed[2]!=null && !ed[2].equals("")){
					row.add(new JsonPrimitive(genBy));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//from store
				if(ed[3]!=null && !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//to store
				if(ed[4]!=null&& !ed[4].equals("")){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//return id
				if(ed[5]!=null&& !ed[5].equals("")){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//  date & time
				if(ed[6]!=null){
					row.add(new JsonPrimitive(sdf.format((Date)ed[6])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//remarks
				if(ed[7] !=null&& !ed[7].equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//status
				if(ed[8] !=null&& !ed[8].equals("")){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Main Store status
				if(ed[9] !=null&& !ed[9].equals("")){
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//rejected reason
				if(ed[10]!= null && !ed[10].equals("")){
					row.add(new JsonPrimitive(ed[10].toString()));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//shravani
	public ActionForward displayCreateIndent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String indentHeaderId						=	 request.getParameter("indentHeaderId");
		ArrayList<IndentIssueItemTbl> list			=	null;
		if(indentHeaderId != null && !indentHeaderId.equals("")) {
			list	=	dao.displayCreateIndent(Long.parseLong(indentHeaderId));
		}
		request.setAttribute("itemBean1", list);
		request.setAttribute("buttonText","Approved");
		request.setAttribute("buttonText1","PartialApproved");
		
		
		return mapping.findForward("display");
	}
	//pallavi
	
	public ActionForward createIndentDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String indentHeaderId						=	 request.getParameter("indentHeaderId");
		ArrayList<IndentIssueItemTbl> list			=	null;
		if(indentHeaderId != null && !indentHeaderId.equals("")) {
			list	=	dao.displayCreateIndent(Long.parseLong(indentHeaderId));
		}
		request.setAttribute("itemBean2", list);
		request.setAttribute("buttonText","Approved");
		request.setAttribute("buttonText1","PartialApproved");
		
		
		return mapping.findForward("displayIndent");
	}
	//shravani
	public ActionForward displayStockReturn(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String returnHeaderId						=	 request.getParameter("returnHeaderId");
		ArrayList<StockReturnItemTbl> list			=	null;
		if(returnHeaderId != null && !returnHeaderId.equals("")) {
			list	=	dao.displayStockReturn(Long.parseLong(returnHeaderId));
			
		}
		request.setAttribute("itemBean2", list);
		request.setAttribute("buttonText","Approved1");
		return mapping.findForward("display1");
	}
	public ActionForward approveReturn(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			StockReturnHeaderTbl indentStockbean		=   null;
			boolean update 					=   false;
			int countRows = 0;
			countRows = Integer.parseInt(request.getParameter("length"));
			for(int i=1;i<=countRows;i++){
				if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
					indentStockbean		= (StockReturnHeaderTbl) util.getObject("StockReturnHeaderTbl", "returnHeaderId", "", 0, Long.parseLong(request.getParameter("check1"+i)));
					
					indentStockbean.setApprovedBy(genBy);
					indentStockbean.setStatus("Approved");
					update = util.update(indentStockbean);
					}
				
				}
		
			if(update){
				request.setAttribute("status","Successfully  Approved and Updated");
			}else{
				request.setAttribute("status","Transaction Failed");
			}
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward("success");
	}	
}