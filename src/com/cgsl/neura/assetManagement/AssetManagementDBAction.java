package com.cgsl.neura.assetManagement;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.AssetAcquisitionTbl;
import com.cgsl.neura.bean.AssetManagementTbl;
import com.cgsl.neura.bean.AssetSalesTbl;
import com.cgsl.neura.bean.AssetServiceSheetTbl;
import com.cgsl.neura.bean.AssetTransferTbl;
import com.cgsl.neura.bean.MasterAssetClassTbl;
import com.cgsl.neura.bean.MasterAssetCompanyCodeTbl;
import com.cgsl.neura.bean.MasterAssetLocationTbl;
import com.cgsl.neura.bean.MasterAssetPartyNameTbl;
import com.cgsl.neura.bean.MasterDepreciationTbl;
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

public class AssetManagementDBAction  extends DispatchAction{
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(AssetManagementDBAction.class);
	AssetManagementDAO     dao              =   new   AssetManagementDAO();
	SimpleDateFormat timeFr1	=	new SimpleDateFormat("dd/MM/yyyy ");
	public ActionForward saveCreateAssetMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			
				AssetManagementTbl assetManagementTbl = new AssetManagementTbl();
				MasterAssetLocationTbl  masterAssetLocationTbl               =    null;
				MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
			    MasterAssetClassTbl masterAssetClassTbl                       =    null;
			    MasterDepreciationTbl	masterDepreciationTbl		           =  null;
			    
			    if(request.getParameter("description")!=null && !request.getParameter("description").equals("")){
			    	assetManagementTbl.setAssetManagementDesc(request.getParameter("description"));
			    }
			   if(request.getParameter("assetClass")!=null && !request.getParameter("assetClass").equals("")){
					masterAssetClassTbl						=	new MasterAssetClassTbl();
					masterAssetClassTbl.setAssetClassId(Integer.parseInt(request.getParameter("assetClass")));
				}
				assetManagementTbl.setMasterAssetClassTbl(masterAssetClassTbl);
				if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
					masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
					masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
				}
				assetManagementTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
				if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
					masterAssetLocationTbl						=	new MasterAssetLocationTbl();
					masterAssetLocationTbl.setAssetLocationId(Integer.parseInt(request.getParameter("location")));
				}
				assetManagementTbl.setMasterAssetLocationTbl(masterAssetLocationTbl);
				
				if(request.getParameter("assetdepreciation")!=null && !request.getParameter("assetdepreciation").equals("")){
						masterDepreciationTbl		=	new MasterDepreciationTbl();
					masterDepreciationTbl.setDepreciationid(Integer.parseInt(request.getParameter("assetdepreciation")));
				}
				assetManagementTbl.setMasterdepreciationtbl(masterDepreciationTbl);
				
		    	boolean flag  =	 util.save(assetManagementTbl);
		    	if(flag){
		    		request.setAttribute("status", "Asset Details saved Succesfully");
		    
		    	}
		
		 }catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	

	public ActionForward saveAssetAquisition(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			  AssetAcquisitionTbl assetAcquisitionTbl = new AssetAcquisitionTbl();
				
			    MasterAssetPartyNameTbl  masterAssetPartyNameTbl               =    null;
				MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
			   
			    
			    if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
			    	assetAcquisitionTbl.setAmount(Long.parseLong(request.getParameter("amount")));
			    }
			    if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
			    	assetAcquisitionTbl.setAssetAcquisitionDesc(request.getParameter("assetName"));
			    }
			    if(request.getParameter("documentDate")!=null && !request.getParameter("documentDate").equals("")){
			    	assetAcquisitionTbl.setDocumentDate(util.convertStringToDateFormat(request.getParameter("documentDate")));
			    }
			    if(request.getParameter("postingDate")!=null && !request.getParameter("postingDate").equals("")){
			    	assetAcquisitionTbl.setPostingDate(util.convertStringToDateFormat(request.getParameter("postingDate")));
			    }
			    if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
			    	assetAcquisitionTbl.setExpiryDate(util.convertStringToDateFormat(request.getParameter("expiryDate")));
			    }
			   	if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
					masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
					masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
				}
			   	assetAcquisitionTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
			   	
				if(request.getParameter("partyName")!=null && !request.getParameter("partyName").equals("")){
					masterAssetPartyNameTbl						=	new MasterAssetPartyNameTbl();
					masterAssetPartyNameTbl.setAssetPartyId(Integer.parseInt(request.getParameter("partyName")));
				}
				assetAcquisitionTbl.setMasterAssetPartyNameTbl(masterAssetPartyNameTbl);
				
		    	boolean flag  =	 util.save(assetAcquisitionTbl);
		    	if(flag){
		    		request.setAttribute("status", "Asset Acquisition saved Succesfully");
		    
		    	}
			}
		 }catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success1");
	}
	
	
public ActionForward assetHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		log.info("-----: assetHistory Method in Action :-----"+LoginUserInfo.getUserInfo(request));
		/*Collection<Object[]> list	=	new ArrayList<Object[]>();
		SimpleDateFormat  sdf2=   new SimpleDateFormat("dd/MM/yyyy HH:mm");
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchAsssetHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				//material id
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//material Desc
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//from store
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//to store
				if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//req qty
				if(ed.length>4 && ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//req by
				if(ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//req time
				if(ed.length>6 && ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//issue qty 
				if(ed.length>7 && ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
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
		    }	*/
		ArrayList list = null;
		try {
			list =(ArrayList) dao.searchAsssetHistory();
			
			if(list!=null && list.size() >0){
				request.setAttribute("list", list);
			}
			/*response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	*/
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			/*response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");*/
		}
		return mapping.findForward("success2");
	}

public ActionForward subAssetHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	
	ArrayList list = null;
	try {
		list =(ArrayList) dao.searchAssetHistory();
		
		if(list!=null && list.size() >0){
			request.setAttribute("list", list);
		}
		
	} catch (JsonIOException e) {
		util.printStackTraceMessage(e);
		log.error(e);
		e.printStackTrace();
		
	}
	return mapping.findForward("success");
}	

public ActionForward searchAssetServiceHistory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
	Collection<AssetServiceSheetTbl> list				=	new ArrayList<AssetServiceSheetTbl>();
	JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
	String sEcho 									= 	param.sEcho;
	long pageNo										=	0;
	if(param.iDisplayStart==0){
		pageNo										=	1;
	}else{
		pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchAssetServiceHistory(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
		
		for(AssetServiceSheetTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			
			if(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()!=null &&l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()!="")
				row.add(new JsonPrimitive(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()));
			else
				row.add(new JsonPrimitive(""));
			if(l.getAssetAcquisitionDesc()!=null && l.getAssetAcquisitionDesc()!="")
				row.add(new JsonPrimitive(l.getAssetAcquisitionDesc()));
			else
				row.add(new JsonPrimitive(""));

			if(l.getWarrantyMonth()!=null && l.getWarrantyMonth()!="")
				row.add(new JsonPrimitive(l.getWarrantyMonth()));
			else
				row.add(new JsonPrimitive(""));
			if(l.getServiceName()!=null && l.getServiceName().toString()!="")
				row.add(new JsonPrimitive(l.getServiceName()));
			else
				row.add(new JsonPrimitive(""));
			
			if(l.getServiceStartDate()!=null && l.getServiceStartDate().toString()!="")
				row.add(new JsonPrimitive(timeFr1.format(l.getServiceStartDate())));
			else
				row.add(new JsonPrimitive(""));
			if(l.getServiceEndDate()!=null && l.getServiceEndDate().toString()!="")
				row.add(new JsonPrimitive(timeFr1.format(l.getServiceEndDate())));
				//row.add(new JsonPrimitive(l.getTimeOftransaction().toString()));
			else
				row.add(new JsonPrimitive(""));
			if(l.getContactNumber()!=null && l.getContactNumber()!="")
				row.add(new JsonPrimitive(l.getContactNumber()));
			else
				row.add(new JsonPrimitive(""));
			if(l.getMailId()!=null && l.getMailId()!="")
				row.add(new JsonPrimitive(l.getMailId()));
			else
				row.add(new JsonPrimitive(""));
			
			
		//	row.add(new JsonPrimitive(""));
			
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
//added by sagar
public ActionForward assetAcquisitionSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
	Collection<AssetAcquisitionTbl> list				=	new ArrayList<AssetAcquisitionTbl>();
	JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
	String sEcho 									= 	param.sEcho;
	long pageNo										=	0;
	if(param.iDisplayStart==0){
		pageNo										=	1;
	}else{
		pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchAssetAcquisitionSearch(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
		
		for(AssetAcquisitionTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			if(l.getAssetAcquisitionId()!=null && l.getAssetAcquisitionId().toString()!="")
				row.add(new JsonPrimitive(l.getAssetAcquisitionId()));
			else
				row.add(new JsonPrimitive(""));
			if(l.getAmount()!=null && l.getAmount().toString()!="")
				row.add(new JsonPrimitive(l.getAmount()));
			else
				row.add(new JsonPrimitive(""));
			
			
			if(l.getAssetAcquisitionDesc()!=null && l.getAssetAcquisitionDesc()!="")
				row.add(new JsonPrimitive(l.getAssetAcquisitionDesc()));
			else
				row.add(new JsonPrimitive(""));
			
			if(l.getDocumentDate()!=null && l.getDocumentDate().toString()!="")
				row.add(new JsonPrimitive(timeFr1.format(l.getDocumentDate())));
			else
				row.add(new JsonPrimitive(""));
		
			if(l.getExpiryDate()!=null && l.getExpiryDate().toString()!="")
				row.add(new JsonPrimitive(timeFr1.format(l.getExpiryDate())));
			else
				row.add(new JsonPrimitive(""));
			
			if(l.getPostingDate()!=null && l.getPostingDate().toString()!="")
				row.add(new JsonPrimitive(timeFr1.format(l.getPostingDate())));
				//row.add(new JsonPrimitive(l.getTimeOftransaction().toString()));
			else
				row.add(new JsonPrimitive(""));
			
			if(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()!=null &&l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()!="")
				row.add(new JsonPrimitive(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()));
			else
				row.add(new JsonPrimitive(""));
			
			if(l.getMasterAssetPartyNameTbl().getAssetPartyDesc()!=null && l.getMasterAssetPartyNameTbl().getAssetPartyDesc()!="")
				row.add(new JsonPrimitive(l.getMasterAssetPartyNameTbl().getAssetPartyDesc()));
			else
				row.add(new JsonPrimitive(""));
			
			
		//	row.add(new JsonPrimitive(""));
			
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
		util.printStackTraceMessage(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
}
public ActionForward searchAssetMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	Collection<AssetManagementTbl> list		=	new ArrayList<AssetManagementTbl>();
	JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
	String sEcho 									= 	param.sEcho;
	long pageNo										=	0;
	if(param.iDisplayStart==0){
		pageNo										=	1;
	}else{
		pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchAssetMaster(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
		
		for(AssetManagementTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			if(l.getAssetManagementId()!=null && !l.getAssetManagementId().equals("")){
				row.add(new JsonPrimitive(l.getAssetManagementId()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getAssetManagementDesc()!=null && !l.getAssetManagementDesc().equals("")){
				row.add(new JsonPrimitive(l.getAssetManagementDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getMasterAssetLocationTbl()!=null && !l.getMasterAssetLocationTbl().equals("")){
				row.add(new JsonPrimitive(l.getMasterAssetLocationTbl().getAssetLocationDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getMasterAssetCompanyCodeTbl()!=null && !l.getMasterAssetCompanyCodeTbl().equals("")){
				row.add(new JsonPrimitive(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getMasterAssetClassTbl()!=null && !l.getMasterAssetClassTbl().equals("")){
				row.add(new JsonPrimitive(l.getMasterAssetClassTbl().getAssetClassDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Depreciation
			if(l.getMasterdepreciationtbl()!=null && !l.getMasterdepreciationtbl().equals("")){
				row.add(new JsonPrimitive(l.getMasterdepreciationtbl().getDepreciationdesc()));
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
	log.info("-------: display method :---------"+LoginUserInfo.getUserInfo(request));
	try{
		if(request.getParameter("assetAcquisitionId")!=null && !request.getParameter("assetAcquisitionId").equals("")){
			AssetAcquisitionTbl	idt = (AssetAcquisitionTbl)util.getObject("AssetAcquisitionTbl", "assetAcquisitionId", request.getParameter("assetAcquisitionId"), 0, 0l);
			if(idt!=null){
				request.setAttribute("Bean", idt);
			}
			request.setAttribute("buttonText","update");
		}
		
	}catch(Exception e){
		e.printStackTrace();
		log.error(e);
	}
	return mapping.findForward("display");

}

public ActionForward displayAssetMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-------: display method :---------"+LoginUserInfo.getUserInfo(request));
	try{
		if(request.getParameter("searchAssetManagementId")!=null && !request.getParameter("searchAssetManagementId").equals("")){
			AssetManagementTbl	idt = (AssetManagementTbl)util.getObject("AssetManagementTbl", "assetManagementId", request.getParameter("searchAssetManagementId"), 0, 0l);
			if(idt!=null){
				request.setAttribute("formBean", idt);
			}
			request.setAttribute("buttonText","update");
		}
	}catch(Exception e){
		e.printStackTrace();
		log.error(e);
	}
	return mapping.findForward("display");
}
public ActionForward updateAssetMaster(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	log.info("-----: updateUserProfile method  :------");
	TokenProcessor tp					=	TokenProcessor.getInstance();
	try {
		if(tp.isTokenValid(request,true)) {
			AssetManagementTbl bean 		= 	new AssetManagementTbl();
			MasterAssetClassTbl se			=	null;
			MasterAssetLocationTbl loc		=	null;
			MasterAssetCompanyCodeTbl acc	= 	null;
			if(request.getParameter("assetManagementId")!=null && !request.getParameter("assetManagementId").equals("")){
				bean = (AssetManagementTbl)util.getObject("AssetManagementTbl", "assetManagementId", request.getParameter("assetManagementId"), 0, 0l);
			
			if(request.getParameter("assetClass")!=null && !request.getParameter("assetClass").equals("")){
				se								  = new MasterAssetClassTbl();
				se.setAssetClassId(Integer.parseInt(request.getParameter("assetClass")));
			}
			bean.setMasterAssetClassTbl(se);
			if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
				acc							      = new MasterAssetCompanyCodeTbl();
				acc.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
			}
			bean.setMasterAssetCompanyCodeTbl(acc);
			if(request.getParameter("description")!=null && !request.getParameter("description").equals("")){
				bean.setAssetManagementDesc(request.getParameter("description"));
			}
			if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
				loc								= new MasterAssetLocationTbl();
				loc.setAssetLocationId(Integer.parseInt(request.getParameter("location")));
			}
			if(request.getParameter("depreciationId")!=null && !request.getParameter("depreciationId").equals("")){
				bean.setAssetManagementDesc(request.getParameter("depreciationId"));
			}
			bean.setMasterAssetLocationTbl(loc);
				      boolean flag =   util.update(bean);
				      if(flag){				    	  
				      request.setAttribute("status", "AssetMaster updated Succesfully");
			}
            }
		}
	}catch (Exception e) {
	    e.printStackTrace();
	    log.error(e);
	}
return mapping.findForward("success");
}

public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	
	try {
		TokenProcessor tp					=	TokenProcessor.getInstance();	
		 // AssetAcquisitionTbl assetAcquisitionTbl = new AssetAcquisitionTbl();
		if(tp.isTokenValid(request,true)) {
		    MasterAssetPartyNameTbl  masterAssetPartyNameTbl               =    null;
			MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
			if(request.getParameter("assetAcquisitionId")!=null && !request.getParameter("assetAcquisitionId").equals("")){
				AssetAcquisitionTbl	assetAcquisitionTbl = (AssetAcquisitionTbl)util.getObject("AssetAcquisitionTbl", "assetAcquisitionId", request.getParameter("assetAcquisitionId"), 0, 0l);
			
		    if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
		    	assetAcquisitionTbl.setAmount(Long.parseLong(request.getParameter("amount")));
		    }
		    if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
		    	assetAcquisitionTbl.setAssetAcquisitionDesc(request.getParameter("assetName"));
		    }
		    if(request.getParameter("documentDate")!=null && !request.getParameter("documentDate").equals("")){
		    	assetAcquisitionTbl.setDocumentDate(util.convertStringToDateFormat(request.getParameter("documentDate")));
		    }
		    if(request.getParameter("postingDate")!=null && !request.getParameter("postingDate").equals("")){
		    	assetAcquisitionTbl.setPostingDate(util.convertStringToDateFormat(request.getParameter("postingDate")));
		    }
		    if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
		    	assetAcquisitionTbl.setExpiryDate(util.convertStringToDateFormat(request.getParameter("expiryDate")));
		    }
		   	if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
				masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
				masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
			}
		   	assetAcquisitionTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
		   	
			if(request.getParameter("partyName")!=null && !request.getParameter("partyName").equals("")){
				masterAssetPartyNameTbl						=	new MasterAssetPartyNameTbl();
				masterAssetPartyNameTbl.setAssetPartyId(Integer.parseInt(request.getParameter("partyName")));
			}
			assetAcquisitionTbl.setMasterAssetPartyNameTbl(masterAssetPartyNameTbl);
			
	    	boolean flag  =	 util.update(assetAcquisitionTbl);
	    	if(flag){
	    		request.setAttribute("status", "Asset Acquisition update Succesfully");
	    
	    	}
			}
		}
	 }catch (Exception e) {
		e.printStackTrace();
		log.error(e);
	}
	return mapping.findForward("success1");
}

// saving Asset sale
/*public ActionForward saveAssetSale(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	log.info("-----: saveAssetSale Method :-----");
	try {
		TokenProcessor tp					=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
		  AssetSalesTbl assetsalesTbl = new AssetSalesTbl();
		  
			MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
			MasterAssetClassTbl  masterAssetClassTbl               =    null;
		    
			if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
				masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
				masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
			}
			assetsalesTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
			if(request.getParameter("assetClass")!=null && !request.getParameter("assetClass").equals("")){
				masterAssetClassTbl						=	new MasterAssetClassTbl();
				masterAssetClassTbl.setAssetClassId(Integer.parseInt(request.getParameter("assetClass")));
			}
			assetsalesTbl.setMasterAssetClassTbl(masterAssetClassTbl);
		    if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
		    	assetsalesTbl.setAmount(Double.parseDouble(request.getParameter("amount")));
		    }
		    if(request.getParameter("sellingPrice")!=null && !request.getParameter("sellingPrice").equals("")){
		    	assetsalesTbl.setSellingPrice(Double.parseDouble(request.getParameter("sellingPrice")));
		    }
		    if(request.getParameter("profitAmount")!=null && !request.getParameter("profitAmount").equals("")){
		    	assetsalesTbl.setProfitAmount(Double.parseDouble(request.getParameter("profitAmount")));
		    }
		    if(request.getParameter("lossAmount")!=null && !request.getParameter("lossAmount").equals("")){
		    	assetsalesTbl.setLossAmount(Double.parseDouble(request.getParameter("lossAmount")));
		    }
		    
		    if(request.getParameter("customerName")!=null && !request.getParameter("customerName").equals("")){
		    	assetsalesTbl.setCustomerName(request.getParameter("customerName"));
		    }
			
	    	boolean flag  =	 util.save(assetsalesTbl);
	    	if(flag){
	    		Integer id = assetsalesTbl.getAssetSalesId();
	    		request.setAttribute("status", "Asset Sales saved Succesfully with Id: "+id);
	    	}else {
				request.setAttribute("status","Asset Sales is failed to save");
			}
		}
	 }catch (Exception e) {
		e.printStackTrace();
		log.error(e);
	}
	return mapping.findForward("success");
}*/

//Save and Update Asset transfer
public ActionForward saveUpdateAssetTransfer(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	log.info("-----: saveAssetTransfer Method :-----");
	try {
		HttpSession session				=	request.getSession(false);
		TokenProcessor tp					=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			AssetTransferTbl assetTransferTbl = null;
		  
			MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
			MasterAssetClassTbl  masterAssetClassTbl                     =    null;
			MasterAssetLocationTbl masterAssetLocationTbl                =    null;
			AssetManagementTbl assetManagementTbl =null;
			 if(request.getParameter("assetTransferId")!=null && !"".equals(request.getParameter("assetTransferId"))){
				 assetTransferTbl=(AssetTransferTbl)util.getObject("AssetTransferTbl", "assetTransferId", request.getParameter("assetTransferId"), 0, 0l);
			    }else{
			    	assetTransferTbl =new AssetTransferTbl();
			    }
			if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
				masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
				masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
			}
			assetTransferTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
			if(request.getParameter("assetClass")!=null && !request.getParameter("assetClass").equals("")){
				masterAssetClassTbl						=	new MasterAssetClassTbl();
				masterAssetClassTbl.setAssetClassId(Integer.parseInt(request.getParameter("assetClass")));
			}
			assetTransferTbl.setMasterAssetClassTbl(masterAssetClassTbl);
			 if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
				 assetTransferTbl.setAssetManagementDesc(request.getParameter("assetName"));
			    	assetManagementTbl = new AssetManagementTbl();
			    	assetManagementTbl.setAssetManagementId(Integer.parseInt(request.getParameter("assetName")));
			    }
			 assetTransferTbl.setAssetManagementTbl(assetManagementTbl);
		    if(request.getParameter("senderLocation")!=null && !request.getParameter("senderLocation").equals("")){
		    	masterAssetLocationTbl=new MasterAssetLocationTbl();
		    	masterAssetLocationTbl.setAssetLocationId(Integer.parseInt(request.getParameter("senderLocation")));
		    }
		    assetTransferTbl.setSenderLocationId(masterAssetLocationTbl);
		    if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
		    	assetTransferTbl.setAmount(Double.parseDouble(request.getParameter("amount")));
		    }
		    if(request.getParameter("receivingLocation")!=null && !request.getParameter("receivingLocation").equals("")){
		    	masterAssetLocationTbl=new MasterAssetLocationTbl();
		    	masterAssetLocationTbl.setAssetLocationId(Integer.parseInt(request.getParameter("receivingLocation")));
		    }
		    assetTransferTbl.setReceiveLocationId(masterAssetLocationTbl);
		    
		    UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName();
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			
			if(request.getParameter("assetTransferId")!=null && !"".equals(request.getParameter("assetTransferId"))){
				assetTransferTbl.setUpdatedDateTime(resultdate);
				assetTransferTbl.setUpdatedBy(genBy);
				boolean updateflag  =	 util.update(assetTransferTbl);
				if(updateflag){
					request.setAttribute("status", "Asset Transfer Updated Succesfully with Id :"+assetTransferTbl.getAssetTransferId());
		    	}else
		    		request.setAttribute("status", "Failed to update");
			}else{
				assetTransferTbl.setGeneratedDateTime(resultdate);
				assetTransferTbl.setGeneratedBy(genBy);
				boolean saveFlag  =	 util.save(assetTransferTbl);
				if(saveFlag){
					request.setAttribute("status", "Asset Transfer saved Succesfully with Id : "+assetTransferTbl.getAssetTransferId());
		    	}else
		    		request.setAttribute("status", "Failed to Save");
			}
	 }}
	catch (Exception e) {
		e.printStackTrace();
		log.error(e);
	}
	return mapping.findForward("success");
}
// saving Asset sale
public ActionForward saveAssetSale(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	log.info("-----: saveAssetSale Method :-----");
	try {
		TokenProcessor tp					=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
		  AssetSalesTbl assetsalesTbl = new AssetSalesTbl();
		  
			MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
			MasterAssetClassTbl  masterAssetClassTbl               =    null;
		    
			if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
				masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
				masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
			}
			assetsalesTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
			if(request.getParameter("assetClass")!=null && !request.getParameter("assetClass").equals("")){
				masterAssetClassTbl						=	new MasterAssetClassTbl();
				masterAssetClassTbl.setAssetClassId(Integer.parseInt(request.getParameter("assetClass")));
			}
			assetsalesTbl.setMasterAssetClassTbl(masterAssetClassTbl);
			if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
				assetsalesTbl.setAssetManagementDesc(request.getParameter("assetName"));
		    }
		    if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
		    	assetsalesTbl.setAmount(Double.parseDouble(request.getParameter("amount")));
		    }
		    if(request.getParameter("sellingPrice")!=null && !request.getParameter("sellingPrice").equals("")){
		    	assetsalesTbl.setSellingPrice(Double.parseDouble(request.getParameter("sellingPrice")));
		    }
		    if(request.getParameter("profitAmount")!=null && !request.getParameter("profitAmount").equals("")){
		    	assetsalesTbl.setProfitAmount(Double.parseDouble(request.getParameter("profitAmount")));
		    }
		    if(request.getParameter("lossAmount")!=null && !request.getParameter("lossAmount").equals("")){
		    	assetsalesTbl.setLossAmount(Double.parseDouble(request.getParameter("lossAmount")));
		    }
		    
		    if(request.getParameter("customerName")!=null && !request.getParameter("customerName").equals("")){
		    	assetsalesTbl.setCustomerName(request.getParameter("customerName"));
		    }
			
		    HttpSession session			    =	request.getSession(false);
			UserProfilesTbl user		    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				    =	util.getDoctorFullName(user.getEmpDetailsTbl());
			long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	    =	new java.util.Date();
			
			assetsalesTbl.setGeneratedBy(genBy);
			assetsalesTbl.setGeneratedDateTime(resultdate);
			assetsalesTbl.setUpdatedBy(null);
			assetsalesTbl.setUpdatedDateTime(null);
		    
	    	boolean flag  =	 util.save(assetsalesTbl);
	    	if(flag){
	    		Integer id = assetsalesTbl.getAssetSalesId();
	    		request.setAttribute("status", "Asset Sales saved Succesfully with Id: "+id);
	    	}else {
				request.setAttribute("status","Asset Sales is failed to save");
			}
		}
	 }catch (Exception e) {
		e.printStackTrace();
		log.error(e);
	}
	return mapping.findForward("success");
}

public ActionForward searchAssetTransfer(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
	Collection<Object[]> list				=	new ArrayList<Object[]>();
	JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
	String sEcho 									= 	param.sEcho;
	long pageNo										=	0;
	String fromDate1=request.getParameter("fromDate");
	String toDate1=request.getParameter("toDate");
	Date fromDate=null;
	Date toDate=null;
	//SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
	if(fromDate1!=null && !fromDate1.equals("")){
		fromDate=util.convertStringToDateFormat(fromDate1);
	}
	if(toDate1!=null && !toDate1.equals("")){
		toDate=util.convertStringToDateFormat(toDate1);
	}
	if(param.iDisplayStart==0){
		pageNo										=	1;
	}else{
		pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchUpdateAssetTransfer(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
		for(Object[] ed : list) {
			JsonArray row 	= 	new JsonArray();
			//assetTranfer Id
			if(ed[0]!=null && !ed[0].equals("")){
				row.add(new JsonPrimitive(ed[0].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Company Code
			if(ed[1]!=null && !ed[1].equals("")){
				row.add(new JsonPrimitive(ed[1].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Asset Class
			if(ed[2]!=null && !ed[2].equals("")){
				row.add(new JsonPrimitive(ed[2].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Asset Name
			if(ed[3]!=null && !ed[3].equals("")){
				row.add(new JsonPrimitive(ed[3].toString()));
				request.setAttribute("AssetName",row);
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Sender Location
			if(ed[4]!=null && !ed[4].equals("")){
				row.add(new JsonPrimitive(ed[4].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Amount
			if(ed[5]!=null && !ed[5].equals("")){
				row.add(new JsonPrimitive(ed[5].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Receive Location
			if(ed[6]!=null && !ed[6].equals("")){
				row.add(new JsonPrimitive(ed[6].toString()));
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
		util.printStackTraceMessage(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
}
@SuppressWarnings("unchecked")
public ActionForward searchAssetSale(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	log.info("-----:Department search Method :-----"+LoginUserInfo.getUserInfo(request));
	Collection<Object[]> list	=	new ArrayList<Object[]>();
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchAssetSale(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
	list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
	int iTotalRecords; // total number of records (unfiltered)
	int iTotalDisplayRecords; //value will be set when code filters patient by keyword
	JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
	iTotalRecords 			= 	ep.getPageCount();//list.size();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	try {JsonObject jsonResponse = 	new JsonObject();			
	jsonResponse.addProperty("sEcho", sEcho);
	jsonResponse.addProperty("iTotalRecords", iTotalRecords);
	jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
	for(Object[] ed : list) {
		JsonArray row 	= 	new JsonArray();
		if(ed[0]!=null && !ed[0].equals("")){
			row.add(new JsonPrimitive(ed[0].toString()));
		}else{
			row.add(new JsonPrimitive(""));
		}
		if(ed[1]!=null && !ed[1].equals("")){
			row.add(new JsonPrimitive(ed[1].toString()));
		}else{
			row.add(new JsonPrimitive(""));
		}
		if(ed[2]!=null && !ed[2].equals("")){
			row.add(new JsonPrimitive(ed[2].toString()));
		}else{
			row.add(new JsonPrimitive(""));
		}
		if(ed[3]!=null && !ed[3].equals("")){
			row.add(new JsonPrimitive(ed[3].toString()));
			request.setAttribute("AssetName",row);
		}else{
			row.add(new JsonPrimitive(""));
		}
		if(ed[4]!=null && !ed[4].equals("")){
			row.add(new JsonPrimitive(ed[4].toString()));
		}else{
			row.add(new JsonPrimitive(""));
		}
		if(ed[5]!=null && !ed[5].equals("")){
			row.add(new JsonPrimitive(ed[5].toString()));
		}else{
			row.add(new JsonPrimitive(""));
		}
		if(ed[6]!=null && !ed[6].equals("")){
			row.add(new JsonPrimitive(ed[6].toString()));
		}else{
			row.add(new JsonPrimitive(""));
		}
		if(ed[7]!=null && !ed[7].equals("")){
			row.add(new JsonPrimitive(ed[7].toString()));
		}else{
			row.add(new JsonPrimitive(""));
		}
		if(ed[8]!=null && !ed[8].equals("")){
			row.add(new JsonPrimitive(ed[8].toString()));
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
public ActionForward assetTransferdisplay(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: assetTransferdisplay Method :-----"+LoginUserInfo.getUserInfo(request));
	try{
		
		System.out.println("assetTransferId== "+request.getParameter("assetTransferId"));
		if(request.getParameter("assetTransferId")!=null && !request.getParameter("assetTransferId").equals("")){
			AssetTransferTbl ast = (AssetTransferTbl)util.getObject("AssetTransferTbl", "assetTransferId", request.getParameter("assetTransferId"), 0, 0l);
			if(ast!=null){
				request.setAttribute("Bean", ast);
				request.setAttribute("buttonText","update");
			}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}

				
//displayAssetSale
public ActionForward displayAssetSale(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: displayAssetSale Method :-----"+LoginUserInfo.getUserInfo(request));
	String assetsalesid								=	 request.getParameter("assetSalesId");	
	if(assetsalesid != null && assetsalesid !="") {
		ArrayList<AssetSalesTbl> list			=	dao.displayAssetSale(Integer.parseInt(request.getParameter("assetSalesId")));
		System.out.println("--------------list size ibn dispaly------"+list.size());
		Iterator<AssetSalesTbl> it				=	list.iterator();
		while(it.hasNext()) {
			AssetSalesTbl sch						=	(AssetSalesTbl) it.next();
			System.out.println("------sch----"+sch.getAssetSalesId());
			request.setAttribute("formBean", sch);
			request.setAttribute("buttonText","update");
		}
	}
	return mapping.findForward("display");
}

			
//Aravind asset transfer reports
public ActionForward getAssetTransferHistoryReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	log.info("-----: getAssetTransferHistoryReport Method in Action :-----"+LoginUserInfo.getUserInfo(request));
	String fromDate1		=	"";
	String toDate1			=	"";
	Date fromDate			=	null;
	Date toDate				=	null;
	ArrayList list			=	null;
	String reportCategory	=	"";
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
    try{
    	if(request.getParameter("fromDate")!=null){
    		fromDate1		=	request.getParameter("fromDate");
    	}
    	if(request.getParameter("toDate")!=null){
    		toDate1			=	request.getParameter("toDate");
    	}
    	if(fromDate1 != null && !fromDate1.equals("")) {
    		fromDate			=	util.convertStringToDateFormat(fromDate1);
    	}
    	if(toDate1 != null && !toDate1.equals("")) {
    		toDate				=	util.convertStringToDateFormat(toDate1);
    	}
    	if(request.getParameter("reportCategory")!=null){
    		reportCategory=request.getParameter("reportCategory").trim();
    	}
    	list	=	dao.getAssetTransferReport(fromDate,toDate);
    	if(list!=null && list.size()>0){
	    	request.setAttribute("reportCategoryList", list);
    	}else{
    		request.setAttribute("status", "No records found");
    	}
    	request.setAttribute("reportCategory", reportCategory);
    	request.setAttribute("fromDate", fromDate);
    	request.setAttribute("toDate", toDate);
    }catch(Exception e){
    	util.printStackTraceMessage(e);
    	log.error(e);
	}
    return mapping.findForward("success");
}

//updateAssetSale
public ActionForward updateAssetSale(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: updateAssetSale Method :-----"+LoginUserInfo.getUserInfo(request));
	TokenProcessor tp					=	TokenProcessor.getInstance();
	try {
		  AssetSalesTbl assetsalesTbl = new AssetSalesTbl();
			MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
			MasterAssetClassTbl  masterAssetClassTbl               =    null;
			if(request.getParameter("assetSalesId")!=null && !request.getParameter("assetSalesId").equals("")){			    	
				assetsalesTbl = (AssetSalesTbl)util.getObject("AssetSalesTbl", "assetSalesId", request.getParameter("assetSalesId"), 0, 0l);
			  }
		    
			if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
				masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
				masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
			}
			assetsalesTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
			if(request.getParameter("assetClass")!=null && !request.getParameter("assetClass").equals("")){
				masterAssetClassTbl						=	new MasterAssetClassTbl();
				masterAssetClassTbl.setAssetClassId(Integer.parseInt(request.getParameter("assetClass")));
			}
			assetsalesTbl.setMasterAssetClassTbl(masterAssetClassTbl);
			if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
				assetsalesTbl.setAssetManagementDesc(request.getParameter("assetName"));
		    }
		    if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
		    	assetsalesTbl.setAmount(Double.parseDouble(request.getParameter("amount")));
		    }
		    if(request.getParameter("sellingPrice")!=null && !request.getParameter("sellingPrice").equals("")){
		    	assetsalesTbl.setSellingPrice(Double.parseDouble(request.getParameter("sellingPrice")));
		    }
		    if(request.getParameter("profitAmount")!=null && !request.getParameter("profitAmount").equals("")){
		    	assetsalesTbl.setProfitAmount(Double.parseDouble(request.getParameter("profitAmount")));
		    }
		    if(request.getParameter("lossAmount")!=null && !request.getParameter("lossAmount").equals("")){
		    	assetsalesTbl.setLossAmount(Double.parseDouble(request.getParameter("lossAmount")));
		    }
		    
		    if(request.getParameter("customerName")!=null && !request.getParameter("customerName").equals("")){
		    	assetsalesTbl.setCustomerName(request.getParameter("customerName"));
		    }
			
		    HttpSession session			    =	request.getSession(false);
		    UserProfilesTbl user		    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				    =	util.getDoctorFullName(user.getEmpDetailsTbl());
			long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	    =	new java.util.Date();
			
			assetsalesTbl.setGeneratedBy(genBy);
			assetsalesTbl.setGeneratedDateTime(resultdate);
			assetsalesTbl.setUpdatedBy(null);
			assetsalesTbl.setUpdatedDateTime(null);
		    
	    	boolean flag  =	 util.update(assetsalesTbl);
	    	if(flag){
	    		Integer id = assetsalesTbl.getAssetSalesId();
	    		request.setAttribute("status", "Asset Sales  updated  sucessfully with id :"+id);
	    	}else {
				request.setAttribute("status","Asset Sales is failed to update");
			}
		
	 }catch (Exception e) {
		e.printStackTrace();
		log.error(e);
	

}
	return mapping.findForward("success");
}

//searchAssetSaleHistoryReport
@SuppressWarnings("unchecked")
public ActionForward searchAssetSaleHistoryReport(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	log.info("-----: searchAssetSaleHistoryReport Method in Action :-----"+LoginUserInfo.getUserInfo(request));
	String fromDate1		=	"";
	String toDate1			=	"";
	Date fromDate			=	null;
	Date toDate				=	null;
	ArrayList list			=	null;
	String reportCategory	=	"";
	 try{
	    	if(request.getParameter("fromDate")!=null){
	    		fromDate1		=	request.getParameter("fromDate");
	    	}
	    	if(request.getParameter("toDate")!=null){
	    		toDate1			=	request.getParameter("toDate");
	    	}
	    	if(fromDate1 != null && !fromDate1.equals("")) {
	    		fromDate			=	util.convertStringToDateFormat(fromDate1);
	    	}
	    	if(toDate1 != null && !toDate1.equals("")) {
	    		toDate				=	util.convertStringToDateFormat(toDate1);
	    	}
	    	if(request.getParameter("reportCategory")!=null){
	    		reportCategory=request.getParameter("reportCategory").trim();
	    	}
		list	=	dao.searchAssetSaleHistoryReport(fromDate,toDate);
		if(list!=null && list.size()>0){
	    	request.setAttribute("reportCategoryList", list);
    	}else{
    		request.setAttribute("status", "No records found");
    	}
    	request.setAttribute("reportCategory", reportCategory);
    	request.setAttribute("fromDate", fromDate);
    	request.setAttribute("toDate", toDate);
    }catch(Exception e){
    	util.printStackTraceMessage(e);
    	log.error(e);
	}
      return mapping.findForward("success");


}
}

