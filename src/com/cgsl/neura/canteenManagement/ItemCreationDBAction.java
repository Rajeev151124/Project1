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
import org.hibernate.Session;

import com.cgsl.neura.bean.HsnGstMappingTbl;
import com.cgsl.neura.bean.MasterDietGrpTbl;
import com.cgsl.neura.bean.MasterGstTaxTbl;
import com.cgsl.neura.bean.MasterHsnGroupTbl;
import com.cgsl.neura.bean.MasterItemCreationTbl;
import com.cgsl.neura.bean.MasterProductCategoryTbl;
import com.cgsl.neura.bean.MasterUnitTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.canteenManagement.ItemCreationDAO;
import com.cgsl.neura.canteenManagement.ItemCreationDBAction;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class ItemCreationDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(ItemCreationDBAction.class);
	ItemCreationDAO dao		    		= 	new ItemCreationDAO();
	Utility util 						= 	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: save Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			TokenProcessor tp		           =	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				MasterItemCreationTbl bean   	   =	(MasterItemCreationTbl)form;
				
				MasterProductCategoryTbl prodcat	=  	null;
				MasterUnitTbl unit   =  null;
				
				String genBy				=	user.getUserName();
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date(serverTime);
				bean.setGeneratedDateTime(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				
				if(request.getParameter("productCategoryId") != null && !request.getParameter("productCategoryId").equals("")) {
					prodcat = new MasterProductCategoryTbl();
					prodcat.setProductCategoryId(Integer.parseInt(request.getParameter("productCategoryId")));
				}	
				bean.setMasterProductCategoryTbl(prodcat);
				if(request.getParameter("unitId") != null && !request.getParameter("unitId").equals("")) {
					unit = new MasterUnitTbl();
					unit.setUnitId(Integer.parseInt(request.getParameter("unitId")));
				}	
				bean.setMasterUnitTbl(unit);
				if(request.getParameter("isActive")!=null && !request.getParameter("isActive").equals("") && request.getParameter("isActive").equals("Checked")){
					bean.setIsActive((byte)1);	
				}else{
					bean.setIsActive((byte)0);
				}
				if(request.getParameter("isFavourite")!=null && !request.getParameter("isFavourite").equals("") && request.getParameter("isFavourite").equals("Checked")){
					bean.setIsFavorite((byte)1);
				}else{
					bean.setIsFavorite((byte)0);
				}
				/*if(request.getParameter("cgst") != null && !request.getParameter("cgst").equals("")) {
					mgtcgst = new MasterGstTaxTbl();
					mgtcgst.setGstTaxId(Integer.parseInt(request.getParameter("cgst")));
				}
				bean.setMasterCgstTaxTbl(mgtcgst);
				if(request.getParameter("igst") != null && !request.getParameter("igst").equals("")) {
					mgtigst  = new MasterGstTaxTbl();
					mgtigst.setGstTaxId(Integer.parseInt(request.getParameter("igst")));
				}
				bean.setMasterIgstTaxTbl(mgtigst);*/
				//bean.setIsActive((byte)0);
				//bean.setIsFavorite((byte)0);
				boolean flag 			    = 	dao.checkAvailability(bean);
				if(flag) {
					boolean saveflag       	= 	util.save(bean);
					log.info("Department Save Flag"+saveflag);
					if(saveflag) {
						request.setAttribute("status","Item Creation created successfully with Code : "+bean.getItemId());
					}
				 }else{
					request.setAttribute("status","Item Creation Mapping  Already Exist");
				 }	
				request.setAttribute("ItemId",bean.getItemId());
			}
		}catch(Exception e){
			request.setAttribute("Success","Transaction Failed");
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");	
				
		}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<MasterItemCreationTbl> list			=	new ArrayList<MasterItemCreationTbl>();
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
			
			for(MasterItemCreationTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getItemId()!=null && !l.getItemId().equals("")) {
					row.add(new JsonPrimitive(l.getItemId()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getItemCode()!=null && !l.getItemCode().equals("")) {
					row.add(new JsonPrimitive(l.getItemCode()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getItemDesc()!=null && !l.getItemDesc().equals("")) {
					row.add(new JsonPrimitive(l.getItemDesc()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getHsnCode()!=null && !l.getHsnCode().equals("")) {
					row.add(new JsonPrimitive(l.getHsnCode()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterProductCategoryTbl()!=null && l.getMasterProductCategoryTbl().getProductCategoryDesc()!=null &&!l.getMasterProductCategoryTbl().getProductCategoryDesc().equals("")) {
				row.add(new JsonPrimitive(l.getMasterProductCategoryTbl().getProductCategoryDesc()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterUnitTbl()!=null && l.getMasterUnitTbl().getUnitDesc()!=null &&!l.getMasterUnitTbl().getUnitDesc().equals("")) {
					row.add(new JsonPrimitive(l.getMasterUnitTbl().getUnitDesc()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getPrice()!=null && !l.getPrice().equals("")) {
					row.add(new JsonPrimitive(l.getPrice()));
				}else {
					row.add(new JsonPrimitive(""));
				}
				//row.add(new JsonPrimitive(l.getMasterUnitTbl().getUnitDesc()));
				
				//row.add(new JsonPrimitive(l.getCgstAmt()));
				//row.add(new JsonPrimitive(l.getSgstAmt()));
				//if(l.getCgstAmt()!=null && l.getCgstAmt()==1001){
				if(l.getCgstAmt()!=null && !l.getCgstAmt().equals("")){
					row.add(new JsonPrimitive(l.getCgstAmt()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSgstAmt()!=null && !l.getSgstAmt().equals("")){
					row.add(new JsonPrimitive(l.getSgstAmt()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getIsActive()!=null && l.getIsActive()==1){
					row.add(new JsonPrimitive("Active"));
				}else{
					row.add(new JsonPrimitive("InActive"));
				}
				if(l.getIsFavorite()!=null && l.getIsFavorite()==1){
					row.add(new JsonPrimitive("Yes"));
				}else{
					row.add(new JsonPrimitive("No"));
				}
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
	
				}
				/*if(l.getGeneratedDateTime()!=null){
					row.add(new JsonPrimitive(sdft.format(l.getGeneratedDateTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				/*if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getUpdatedDateTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDateTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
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
		String itemId					=	 request.getParameter("itemId");
		if(itemId != null && itemId != "") {
			ArrayList<MasterItemCreationTbl> list	=	dao.display(Integer.parseInt(itemId));
			Iterator<MasterItemCreationTbl> it		=	list.iterator();
			while(it.hasNext()) {
				MasterItemCreationTbl vo			=	(MasterItemCreationTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	/*public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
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
		MasterItemCreationTbl methodTbl = new MasterHsnGroupTbl();
				
		try {
			 if(request.getParameter("hsnGrpId")!=null && !request.getParameter("hsnGrpId").equals("")){			    	
				  methodTbl 	= (MasterHsnGroupTbl)util.getObjectWithTwoConditions("MasterHsnGroupTbl", "hsnGrpId", request.getParameter("hsnGrpId"), "", "");   
			  }
			if(request.getParameter("hsnGrpCode")!=null && !request.getParameter("hsnGrpCode").equalsIgnoreCase("")) {
		    	  methodTbl.setHsnGrpCode(request.getParameter("hsnGrpCode"));
			  }
		      if(request.getParameter("hsnGrpDesc")!=null && !request.getParameter("hsnGrpDesc").equalsIgnoreCase("")) {
		    	  methodTbl.setHsnGrpDesc(request.getParameter("hsnGrpDesc"));
			  }
		      
		      if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
		    	  methodTbl.setGeneratedBy(request.getParameter("genBy"));
				}		    
		      if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
		    	  methodTbl.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
				}
		      methodTbl.setUpdatedBy(genBy);
		      methodTbl.setUpdatedDateTime(resultdate);
				 ArrayList<MasterHsnGroupTbl> list	=  	dao.checkAvailable(methodTbl);
				 if(list.size() == 0) {
					 util.update(methodTbl);
					 request.setAttribute("status","Hsn Group Updated successfully with ID : "+ methodTbl.getHsnGrpId());						
					} else {
					 request.setAttribute("status","Hsn Group Already Exist");
						}
		}catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}*/

	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: Iten Creation update :-----"+LoginUserInfo.getUserInfo(request));
		TokenProcessor tp				   =	TokenProcessor.getInstance();
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName();
		boolean flag = false ;
		SimpleDateFormat sdf	    =	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdft		=	new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
		Date resultdate 			= 	new Date(serverTime);
		
		try{
			if(tp.isTokenValid(request,true)) {

				MasterItemCreationTbl bean   	   = new MasterItemCreationTbl() ;
				MasterProductCategoryTbl prodcat   =	new MasterProductCategoryTbl();
				MasterUnitTbl unit = new MasterUnitTbl();
			
				boolean saveFlag = false;
				
				if(request.getParameter("itemId") != null && !request.getParameter("itemId").equals("")) {
					bean 	= (MasterItemCreationTbl)util.getObjectWithTwoConditions("MasterItemCreationTbl", "itemId", request.getParameter("itemId"), "", "");   
					 }
				if(request.getParameter("itemCode")!=null && !request.getParameter("itemCode").equals("")){
					bean.setItemCode(Integer.parseInt(request.getParameter("itemCode")));
				}
				if(request.getParameter("itemDesc")!=null && !request.getParameter("itemDesc").equalsIgnoreCase("")) {
					bean.setItemDesc(request.getParameter("itemDesc"));
				  }
				if(request.getParameter("hsnCode")!=null && !request.getParameter("hsnCode").equalsIgnoreCase("")) {
					bean.setHsnCode(request.getParameter("hsnCode"));
				  }
				if(request.getParameter("price")!=null && !request.getParameter("price").equals("")){
				     bean.setPrice(Double.parseDouble(request.getParameter("price")));
				}
			      if(request.getParameter("productCategoryId") != null && !request.getParameter("productCategoryId").equals("")) {
						prodcat = new MasterProductCategoryTbl();
						prodcat.setProductCategoryId(Integer.parseInt(request.getParameter("productCategoryId")));
					}	
					bean.setMasterProductCategoryTbl(prodcat);
					if(request.getParameter("unitId") != null && !request.getParameter("unitId").equals("")) {
						unit = new MasterUnitTbl();
						unit.setUnitId(Integer.parseInt(request.getParameter("unitId")));
					}	
					bean.setMasterUnitTbl(unit);
					if(request.getParameter("cgstAmt")!=null && !request.getParameter("cgstAmt").equals("")){
					     bean.setCgstAmt(Double.parseDouble(request.getParameter("cgstAmt")));
					}
					if(request.getParameter("sgstAmt")!=null && !request.getParameter("sgstAmt").equals("")){
					     bean.setSgstAmt(Double.parseDouble(request.getParameter("sgstAmt")));
					}
			      if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
			    	  bean.setGeneratedBy(request.getParameter("genBy"));
					}		    
			      if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
			    	  bean.setGeneratedDateTime(sdft.parse(request.getParameter("genTime")));
					}
			      if(request.getParameter("isActive")!=null && !request.getParameter("isActive").equals("") && request.getParameter("isActive").equals("Checked")){
						bean.setIsActive((byte)1);	
					}else{
						bean.setIsActive((byte)0);
					}
					if(request.getParameter("isFavourite")!=null && !request.getParameter("isFavourite").equals("") && request.getParameter("isFavourite").equals("Checked")){
						bean.setIsFavorite((byte)1);
					}else{
						bean.setIsFavorite((byte)0);
					}
			      bean.setUpdatedBy(genBy);
			      bean.setUpdatedDateTime(resultdate);
				
				//HttpSession userSession		=	request.getSession(false);
				//UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				//long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				
				 saveFlag			=	util.update(bean);
				log.info("item Mapping Update Flag "+saveFlag);
				if(saveFlag) {
					request.setAttribute("status"," Updated Successfully With Hsn Group : "+bean.getItemId());
				}else{
					request.setAttribute("status","Item Creation Failed TO Update");
				}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		 }
	   
	   }catch(Exception e){		
		log.error(e);
		return mapping.findForward("failure");
	}
		return mapping.findForward("success");
	}
}
