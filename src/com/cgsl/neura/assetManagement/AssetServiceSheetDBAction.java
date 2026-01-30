package com.cgsl.neura.assetManagement;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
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

import com.cgsl.neura.bean.AssetManagementTbl;
import com.cgsl.neura.bean.AssetServiceSheetTbl;
import com.cgsl.neura.bean.MasterAssetClassTbl;
import com.cgsl.neura.bean.MasterAssetCompanyCodeTbl;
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

public class AssetServiceSheetDBAction extends DispatchAction{
	AssetServiceSheetDAO dao		    		= 	new AssetServiceSheetDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(AssetServiceSheetDBAction.class);
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
public ActionForward saveAssetServiceSheet(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	TokenProcessor tp		=	TokenProcessor.getInstance();
		try {
			if(tp.isTokenValid(request,true)) {
			AssetServiceSheetTbl assetServiceSheetTbl = new AssetServiceSheetTbl();
				MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
			    MasterAssetClassTbl masterAssetClassTbl                      =    null;
			    AssetManagementTbl  assetManagementTbl                       =    null;
			    if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
					masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
					masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
				}
				assetServiceSheetTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
				if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
					assetManagementTbl = new AssetManagementTbl();
					assetManagementTbl.setAssetManagementId(Integer.parseInt(request.getParameter("assetName")));
					assetServiceSheetTbl.setAssetManagementTbl(assetManagementTbl);
					AssetManagementTbl a = (AssetManagementTbl)util.getObject("AssetManagementTbl", "assetManagementId", "", Integer.parseInt(request.getParameter("assetName")), 0l);
					if(a!=null && a.getAssetManagementDesc()!=null)
					assetServiceSheetTbl.setAssetAcquisitionDesc(a.getAssetManagementDesc());
			    }
		
			  /* if(request.getParameter("warrantyear")!=null && !request.getParameter("warrantyear").equals("")){
			    	assetServiceSheetTbl.setWarranty(request.getParameter("warrantyear"));
			    }*/

			   if(request.getParameter("warrantyYear")!=null && !request.getParameter("warrantyYear").equals("")){
			    	assetServiceSheetTbl.setWarrantyYear(request.getParameter("warrantyYear"));
			    }
			   if(request.getParameter("warrantyMonth")!=null && !request.getParameter("warrantyMonth").equals("")){
			    	assetServiceSheetTbl.setWarrantyMonth(request.getParameter("warrantyMonth"));
			    }
			   if(request.getParameter("startDate")!=null && !request.getParameter("startDate").equals("")){
				   assetServiceSheetTbl.setServiceStartDate(util.convertStringToDateFormat(request.getParameter("startDate")));
			    }
			    if(request.getParameter("endDate")!=null && !request.getParameter("endDate").equals("")){
			    	assetServiceSheetTbl.setServiceEndDate(util.convertStringToDateFormat(request.getParameter("endDate")));
			    }
			   if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
			    	assetServiceSheetTbl.setServiceName(request.getParameter("serviceName"));
			    }
				
			   if(request.getParameter("mailId")!=null && !request.getParameter("mailId").equals("")){
			    	assetServiceSheetTbl.setMailId(request.getParameter("mailId"));
			    }
				
			   if(request.getParameter("contact")!=null && !request.getParameter("contact").equals("")){
			    	assetServiceSheetTbl.setContactNumber(request.getParameter("contact"));
			    }
				
				
		    	boolean flag  =	 util.save(assetServiceSheetTbl);
		    	if(flag){
		    		request.setAttribute("status", "Asset Service Sheet saved Succesfully");
		    
		    	}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		
		 }catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}

//for search

public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	log.info("-----:  searchUpdateAssetSheet Method :-----"+LoginUserInfo.getUserInfo(request));
	Collection<AssetServiceSheetTbl> list		=	new ArrayList<AssetServiceSheetTbl>();
	JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
	String sEcho 									= 	param.sEcho;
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
		int i=1;
		for(AssetServiceSheetTbl l : list) {
			JsonArray row 				= 	new JsonArray();
			row.add(new JsonPrimitive(i));
			if(l.getAssetServiceSheetid()!=null && !l.getAssetServiceSheetid().equals("")){
				row.add(new JsonPrimitive(l.getAssetServiceSheetid()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			if(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()!=null && !l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc().equals("")){
				row.add(new JsonPrimitive(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			
			if(l.getAssetAcquisitionDesc()!=null && !l.getAssetAcquisitionDesc().equals("")){
				row.add(new JsonPrimitive(l.getAssetAcquisitionDesc()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getWarrantyYear()!=null && !l.getWarrantyYear().equals("")){
				row.add(new JsonPrimitive(l.getWarrantyYear()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getWarrantyMonth()!=null && !l.getWarrantyMonth().equals("")){
				row.add(new JsonPrimitive(l.getWarrantyMonth()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getServiceStartDate()!=null && !l.getServiceStartDate().equals("")){
				row.add(new JsonPrimitive(sdf.format(l.getServiceStartDate())));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getServiceEndDate()!=null && !l.getServiceEndDate().equals("")){
				row.add(new JsonPrimitive(sdf.format(l.getServiceEndDate())));
				
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getServiceName()!=null && !l.getServiceName().equals("")){
				row.add(new JsonPrimitive(l.getServiceName()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getMailId()!=null && !l.getMailId().equals("")){
				row.add(new JsonPrimitive(l.getMailId()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			if(l.getContactNumber()!=null && !l.getContactNumber().equals("")){
				row.add(new JsonPrimitive(l.getContactNumber()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			data.add(row);
			i++;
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
//display
public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
	String assetservicesheetid								=	 request.getParameter("assetservicesheetid");	
	if(assetservicesheetid != null && assetservicesheetid != "") {
		ArrayList<AssetServiceSheetTbl> list			=	dao.display(Integer.parseInt(request.getParameter("assetservicesheetid")));
		System.out.println("--------------list size ibn dispaly------"+list.size());
		Iterator<AssetServiceSheetTbl> it				=	list.iterator();
		while(it.hasNext()) {
			AssetServiceSheetTbl sch						=	(AssetServiceSheetTbl) it.next();
			System.out.println("------sch----"+sch.getAssetServiceSheetid());
			request.setAttribute("formBean", sch);
			request.setAttribute("buttonText","update");
		}
	}
	return mapping.findForward("display");
}

//update
public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) throws Exception {
	log.info("-----: update Method :-----"+LoginUserInfo.getUserInfo(request));
	TokenProcessor tp				   =	TokenProcessor.getInstance();
	AssetServiceSheetTbl assetServiceSheetTbl = new AssetServiceSheetTbl();
	MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl         =    null;
	AssetManagementTbl assetManagementTbl                        =    null;
	MasterAssetClassTbl masterAssetClassTbl                      =    null;

	try {
		if(tp.isTokenValid(request,true)) {
			 if(request.getParameter("assetservicesheetid")!=null && !request.getParameter("assetservicesheetid").equals("")){			    	
				 assetServiceSheetTbl = (AssetServiceSheetTbl)util.getObject("AssetServiceSheetTbl", "assetServiceSheetid", request.getParameter("assetservicesheetid"), 0, 0l);
			  }
			 if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
					masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
					masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
				}
				assetServiceSheetTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
				if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
					assetManagementTbl = new AssetManagementTbl();
					assetManagementTbl.setAssetManagementId(Integer.parseInt(request.getParameter("assetName")));
					assetServiceSheetTbl.setAssetManagementTbl(assetManagementTbl);
					AssetManagementTbl a = (AssetManagementTbl)util.getObject("AssetManagementTbl", "assetManagementId", "", Integer.parseInt(request.getParameter("assetName")), 0l);
					if(a!=null && a.getAssetManagementDesc()!=null)
					assetServiceSheetTbl.setAssetAcquisitionDesc(a.getAssetManagementDesc());
			    }
	       
		  if(request.getParameter("warrantyYear")!=null && !request.getParameter("warrantyYear").equals("")){
		    	assetServiceSheetTbl.setWarrantyYear(request.getParameter("warrantyYear"));
		    }
		   if(request.getParameter("warrantyMonth")!=null && !request.getParameter("warrantyMonth").equals("")){
		    	assetServiceSheetTbl.setWarrantyMonth(request.getParameter("warrantyMonth"));
		    }
		   
		   
		   if(request.getParameter("startDate")!=null && !request.getParameter("startDate").equals("")){
			   assetServiceSheetTbl.setServiceStartDate(util.convertStringToDateFormat(request.getParameter("startDate")));
			   
		    }
		    if(request.getParameter("endDate")!=null && !request.getParameter("endDate").equals("")){
		    	assetServiceSheetTbl.setServiceEndDate(util.convertStringToDateFormat(request.getParameter("endDate")));
		    }
		   if(request.getParameter("serviceName")!=null && !request.getParameter("serviceName").equals("")){
		    	assetServiceSheetTbl.setServiceName(request.getParameter("serviceName"));
		    }
			
		   if(request.getParameter("mailId")!=null && !request.getParameter("mailId").equals("")){
		    	assetServiceSheetTbl.setMailId(request.getParameter("mailId"));
		    }
			
		   if(request.getParameter("contact")!=null && !request.getParameter("contact").equals("")){
		    	assetServiceSheetTbl.setContactNumber(request.getParameter("contact"));
		    }
			
			
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				
				boolean flag = util.update(assetServiceSheetTbl);
				if(flag){
				      request.setAttribute("status", " AssetSheet Updated Successfully" );
			        }else{
						request.setAttribute("status"," Failed TO Update");
					}
		}
		
	}catch (JsonIOException e) {
		util.printStackTraceMessage(e);
		log.error(e);
		return mapping.findForward("failure");
	}
	return mapping.findForward("success");
}


}
