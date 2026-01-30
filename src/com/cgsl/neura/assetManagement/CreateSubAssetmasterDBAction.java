package com.cgsl.neura.assetManagement;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.AssetManagementTbl;
import com.cgsl.neura.bean.MasterAssetClassTbl;
import com.cgsl.neura.bean.MasterAssetCompanyCodeTbl;
import com.cgsl.neura.bean.MasterAssetLocationTbl;
import com.cgsl.neura.bean.SubAssetManagementTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class CreateSubAssetmasterDBAction  extends DispatchAction{
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(CreateSubAssetmasterDBAction.class);
	CreateSubAssetmasterDAO     dao              =   new   CreateSubAssetmasterDAO();
	
public ActionForward saveAssetAquisition(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	TokenProcessor tp					=	TokenProcessor.getInstance();

	try {
		if(tp.isTokenValid(request,true)) {

		SubAssetManagementTbl subAssetManagementTbl = null;
		
		MasterAssetLocationTbl  masterAssetLocationTbl               =    null;
		MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
	    MasterAssetClassTbl masterAssetClassTbl                       =    null;
	    AssetManagementTbl assetManagementTbl	=	null;
	    
	    if(request.getParameter("subAssetManagementId")!=null && !"".equals(request.getParameter("subAssetManagementId"))){
	    	subAssetManagementTbl=(SubAssetManagementTbl)util.getObject("SubAssetManagementTbl", "subAssetManagementId", request.getParameter("subAssetManagementId"), 0, 0l);
	    }else{
	    	subAssetManagementTbl =new SubAssetManagementTbl();
	    }
	    
	    if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
	    	subAssetManagementTbl.setAssetManagementDesc(request.getParameter("assetName"));
	    	assetManagementTbl = new AssetManagementTbl();
	    	assetManagementTbl.setAssetManagementId(Integer.parseInt(request.getParameter("assetName")));
	    }
	    subAssetManagementTbl.setAssetManagementTbl(assetManagementTbl);
	    
	    if(request.getParameter("subAssetName")!=null && !request.getParameter("subAssetName").equals("")){
	    	subAssetManagementTbl.setSubAssetManagementDesc(request.getParameter("subAssetName"));
	    }
	   if(request.getParameter("assetClass")!=null && !request.getParameter("assetClass").equals("")){
			masterAssetClassTbl						=	new MasterAssetClassTbl();
			masterAssetClassTbl.setAssetClassId(Integer.parseInt(request.getParameter("assetClass")));
		}
	   subAssetManagementTbl.setMasterAssetClassTbl(masterAssetClassTbl);
		if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
			masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
			masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
		}
		subAssetManagementTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
		if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
			masterAssetLocationTbl						=	new MasterAssetLocationTbl();
			masterAssetLocationTbl.setAssetLocationId(Integer.parseInt(request.getParameter("location")));
		}
		subAssetManagementTbl.setMasterAssetLocationTbl(masterAssetLocationTbl);
		
    	//boolean flag  =	 util.save(subAssetManagementTbl);
		boolean flag  =	 util.update(subAssetManagementTbl);
		if(request.getParameter("subAssetManagementId")!=null && !"".equals(request.getParameter("subAssetManagementId"))){
			if(flag){
	    		request.setAttribute("status", "Sub Asset Name Updated Succesfully");
	    	}else
	    		request.setAttribute("status", "Failed to update");
		}else{
			if(flag){
	    		request.setAttribute("status", "Sub Asset Name saved Succesfully");
	    	}else
	    		request.setAttribute("status", "Failed to Save");
		}
    	/*if(flag){
    		request.setAttribute("status", "Sub Asset Name saved Succesfully");
    
    	}*/
		}
	 }catch (Exception e) {
		e.printStackTrace();
		log.error(e);
	}
	return mapping.findForward("success");
	}

public ActionForward searchSubAssetMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	System.out.println("-----: search Method : searchSubAssetMaster-----"+LoginUserInfo.getUserInfo(request));
	//Collection<Object[]> list	=	new ArrayList<Object[]>();
	Collection<SubAssetManagementTbl> list=new ArrayList<SubAssetManagementTbl>();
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
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.searchSubAssetMaster(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
	list					=	ep.getObjects();
	int iTotalRecords; // total number of records (unfiltered)
	int iTotalDisplayRecords; //value will be set when code filters data by keyword
	JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
	iTotalRecords 			= 	ep.getPageCount();//list.size();
	iTotalDisplayRecords 	= 	ep.getPageCount();
	try {
		JsonObject jsonResponse 		= 	new JsonObject();
		JsonArray row 					=	null;
		jsonResponse.addProperty("sEcho", sEcho);
		jsonResponse.addProperty("iTotalRecords", iTotalRecords);
		jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
		int i	=	1;
		for(SubAssetManagementTbl l : list) {
			row 				= 	new JsonArray();
			row.add(new JsonPrimitive(i+""));
			row.add(new JsonPrimitive(l.getSubAssetManagementId()));
			
			
			if(l.getMasterAssetCompanyCodeTbl()!=null && l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()!=null)
				row.add(new JsonPrimitive(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()));
			else
				row.add(new JsonPrimitive(""));
			
			if(l.getMasterAssetClassTbl()!=null && l.getMasterAssetClassTbl().getAssetClassDesc()!=null)
				row.add(new JsonPrimitive(l.getMasterAssetClassTbl().getAssetClassDesc()));
			else
				row.add(new JsonPrimitive(""));
			
			if(l.getAssetManagementTbl()!=null && l.getAssetManagementTbl().getAssetManagementDesc()!=null)
				row.add(new JsonPrimitive(l.getAssetManagementTbl().getAssetManagementDesc()));
			else
				row.add(new JsonPrimitive(""));
			
			if(l.getSubAssetManagementDesc()!=null)
				row.add(new JsonPrimitive(l.getSubAssetManagementDesc()));
			else
				row.add(new JsonPrimitive(""));
			
			if(l.getMasterAssetLocationTbl()!=null && l.getMasterAssetLocationTbl().getAssetLocationDesc()!=null)
				row.add(new JsonPrimitive(l.getMasterAssetLocationTbl().getAssetLocationDesc()));
			else
				row.add(new JsonPrimitive(""));
				
			data.add(row);
			i++;
		}
		list.clear();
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
		log.error(e);
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
}

public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	System.out.println("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
	try{
		if(request.getParameter("subAssetManagementId")!=null && !request.getParameter("subAssetManagementId").equals("")){
			SubAssetManagementTbl sam = (SubAssetManagementTbl)util.getObject("SubAssetManagementTbl", "subAssetManagementId", request.getParameter("subAssetManagementId"), 0, 0l);
			if(sam!=null)
				request.setAttribute("Bean", sam);

			request.setAttribute("buttonText","update");
		}
	}catch(Exception e){
		e.printStackTrace();
	}
	return mapping.findForward("display");
}

}
