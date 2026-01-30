package com.cgsl.neura.canteenManagement;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterHsnGroupTbl;
import com.cgsl.neura.bean.MasterProductCategoryTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class ProductCategoryDBAction extends DispatchAction {
	ProductCategoryDAO dao     				=   new ProductCategoryDAO();
	Utility	util							=	new Utility();
	org.apache.log4j.Logger log				=	Logger.getLogger(ProductCategoryDBAction.class);
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: save Method :-----"+LoginUserInfo.getUserInfo(request));
		MasterProductCategoryTbl bean	=  	(MasterProductCategoryTbl)form;
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		TokenProcessor tp			=	TokenProcessor.getInstance();
		String genBy				=	user.getUserName();
		long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 	    =	new java.util.Date(serverTime);
		bean.setGeneratedDateTime(resultdate);
		bean.setGeneratedBy(genBy);
		//bean.setGeneratedDateTime(resultdate);
		bean.setUpdatedBy(null);
		bean.setUpdatedDateTime(null);
		
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterProductCategoryTbl> list	=  	dao.checkAvailable(bean);
			if(list.size() == 0) {
				boolean saveFlag					=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Product Category created successfully With Code: "+bean.getProductCategoryId());
					return mapping.findForward("success");
				}
			} else {
				request.setAttribute("status","Product Category Code/Description Already Exist");
			}
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<MasterProductCategoryTbl> list			=	new ArrayList<MasterProductCategoryTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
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
			
			for(MasterProductCategoryTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getProductCategoryId()));
				row.add(new JsonPrimitive(l.getProductCategoryCode()));
				row.add(new JsonPrimitive(l.getProductCategoryDesc()));
				
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDateTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDateTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getUpdatedDateTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDateTime())));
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
		String productCategoryId					=	 request.getParameter("productCategoryId");
		if(productCategoryId != null && productCategoryId != "") {
			ArrayList<MasterProductCategoryTbl> list	=	dao.display(Integer.parseInt(productCategoryId));
			Iterator<MasterProductCategoryTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterProductCategoryTbl vo			=	(MasterProductCategoryTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: update Method :-----"+LoginUserInfo.getUserInfo(request));
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName();
		boolean flag = false ;
		SimpleDateFormat sdf	    =	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft		=	new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
		Date resultdate 			= 	new Date(serverTime);
		
		TokenProcessor tp			=	TokenProcessor.getInstance();
		MasterProductCategoryTbl prodTbl = new MasterProductCategoryTbl();
				
		try {
			 if(request.getParameter("productCategoryId")!=null && !request.getParameter("productCategoryId").equals("")){			    	
				 prodTbl 	= (MasterProductCategoryTbl)util.getObjectWithTwoConditions("MasterProductCategoryTbl", "productCategoryId", request.getParameter("productCategoryId"), "", "");   
			 }
			if(request.getParameter("productCategoryCode")!=null && !request.getParameter("productCategoryCode").equalsIgnoreCase("")) {
				prodTbl.setProductCategoryCode(request.getParameter("productCategoryCode"));
			  }
		      if(request.getParameter("productCategoryDesc")!=null && !request.getParameter("productCategoryDesc").equalsIgnoreCase("")) {
		    	  prodTbl.setProductCategoryDesc(request.getParameter("productCategoryDesc"));
			  }
		      
		      if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
		    	  prodTbl.setGeneratedBy(request.getParameter("genBy"));
				}		    
		      if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
		    	  prodTbl.setGeneratedDateTime(sdft.parse(request.getParameter("genTime")));
				}
		      
		      prodTbl.setUpdatedBy(genBy);
		      prodTbl.setUpdatedDateTime(resultdate);
				 ArrayList<MasterProductCategoryTbl> list	=  	dao.checkAvailable(prodTbl);
				 
				 log.info("List size: " + list.size());
				 
				 if(list.size() == 1) {
					 util.update(prodTbl);
					 request.setAttribute("status","Product category Updated successfully with ID : "+ prodTbl.getProductCategoryId());						
					} else {
					 request.setAttribute("status","Product Category Already Exist");
						}
		
			 }catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
}
