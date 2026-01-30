package com.cgsl.neura.assetManagement;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.AssetManagementTbl;
import com.cgsl.neura.bean.MasterAssetCompanyCodeTbl;
import com.cgsl.neura.bean.MasterAssetPartyNameTbl;
import com.cgsl.neura.bean.SubAssetAcquisitionTbl;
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

public class SubAssetAcquisitionDBAction   extends DispatchAction{
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(AssetManagementDBAction.class);
	AssetManagementDAO     dao              =   new   AssetManagementDAO();
	SimpleDateFormat timeFr1	=	new SimpleDateFormat("dd/MM/yyyy ");
	public ActionForward saveCreateSubAssetAcquisition(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try {
			SubAssetAcquisitionTbl subAssetAcquisitionTbl = new SubAssetAcquisitionTbl();
			
		    MasterAssetPartyNameTbl  masterAssetPartyNameTbl      =    null;
			MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl  =    null;
			SubAssetManagementTbl subAssetManagementTbl           =    null;
			AssetManagementTbl assetManagementTbl                 =    null;
		    
		    if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
		    	subAssetAcquisitionTbl.setAmount(Long.parseLong(request.getParameter("amount")));
		    }
		    if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
		    	assetManagementTbl = new AssetManagementTbl();
		    	assetManagementTbl.setAssetManagementId(Integer.parseInt(request.getParameter("assetName")));
		    	subAssetAcquisitionTbl.setAssetManagementTbl(assetManagementTbl);
		    	AssetManagementTbl s = (AssetManagementTbl)util.getObject("AssetManagementTbl","assetManagementId", "", Integer.parseInt(request.getParameter("assetName")), 0l);
		    	if(s!=null && s.getAssetManagementDesc()!=null) {
		    		subAssetAcquisitionTbl.setAssetAcquisitionDesc(s.getAssetManagementDesc());
		    	}
		    }
		    if(request.getParameter("subAssetName")!=null && !request.getParameter("subAssetName").equals("")){
		    	subAssetManagementTbl = new SubAssetManagementTbl();
		    	subAssetManagementTbl.setSubAssetManagementId(Integer.parseInt(request.getParameter("subAssetName")));
		    	subAssetAcquisitionTbl.setSubAssetManagementTbl(subAssetManagementTbl);
		    	SubAssetManagementTbl s = (SubAssetManagementTbl)util.getObject("SubAssetManagementTbl","subAssetManagementId", "", Integer.parseInt(request.getParameter("subAssetName")), 0l);
		    	if(s!=null && s.getSubAssetManagementDesc()!=null) {
		    		subAssetAcquisitionTbl.setSubAssetAcquisitionDesc(s.getSubAssetManagementDesc());
		    	}
		    }
		    if(request.getParameter("documentDate")!=null && !request.getParameter("documentDate").equals("")){
		    	subAssetAcquisitionTbl.setDocumentDate(util.convertStringToDateFormat(request.getParameter("documentDate")));
		    }
		    if(request.getParameter("postingDate")!=null && !request.getParameter("postingDate").equals("")){
		    	subAssetAcquisitionTbl.setPostingDate(util.convertStringToDateFormat(request.getParameter("postingDate")));
		    }
		    if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
		    	subAssetAcquisitionTbl.setExpiryDate(util.convertStringToDateFormat(request.getParameter("expiryDate")));
		    }
		   	if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
				masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
				masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
			}
		   	subAssetAcquisitionTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
		   	
			if(request.getParameter("partyName")!=null && !request.getParameter("partyName").equals("")){
				masterAssetPartyNameTbl						=	new MasterAssetPartyNameTbl();
				masterAssetPartyNameTbl.setAssetPartyId(Integer.parseInt(request.getParameter("partyName")));
			}
			subAssetAcquisitionTbl.setMasterAssetPartyNameTbl(masterAssetPartyNameTbl);
			
	    	boolean flag  =	 util.save(subAssetAcquisitionTbl);
	    	if(flag){
	    		request.setAttribute("status", " Sub Asset Acquisition saved Succesfully");
	    
	    	}
	

 }catch (Exception e) {
	e.printStackTrace();
	log.error(e);
}
return mapping.findForward("success");
}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<SubAssetAcquisitionTbl> list				=	new ArrayList<SubAssetAcquisitionTbl>();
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
			
			for(SubAssetAcquisitionTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				
				if(l.getSubAssetAcquisitionId()!=null && !l.getSubAssetAcquisitionId().equals(""))
					row.add(new JsonPrimitive(l.getSubAssetAcquisitionId()));
				else
					row.add(new JsonPrimitive(""));
				if(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()!=null &&!l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc().equals(""))
					row.add(new JsonPrimitive(l.getMasterAssetCompanyCodeTbl().getAssetCompanyCodeDesc()));
				else
					row.add(new JsonPrimitive(""));
				if(l.getMasterAssetPartyNameTbl().getAssetPartyDesc()!=null &&!l.getMasterAssetPartyNameTbl().getAssetPartyDesc().equals(""))
					row.add(new JsonPrimitive(l.getMasterAssetPartyNameTbl().getAssetPartyDesc()));
				else
					row.add(new JsonPrimitive(""));
				if(l.getAssetAcquisitionDesc()!=null && !l.getAssetAcquisitionDesc().equals(""))
					row.add(new JsonPrimitive(l.getAssetAcquisitionDesc()));
				else
					row.add(new JsonPrimitive(""));
				if(l.getSubAssetAcquisitionDesc()!=null && !l.getSubAssetAcquisitionDesc().equals(""))
					row.add(new JsonPrimitive(l.getSubAssetAcquisitionDesc()));
				else
					row.add(new JsonPrimitive(""));
				if(l.getAmount()!=null && !l.getAmount().equals(""))
					row.add(new JsonPrimitive(l.getAmount()));
				else
					row.add(new JsonPrimitive(""));
				if(l.getDocumentDate()!=null && l.getDocumentDate().toString()!="")
					row.add(new JsonPrimitive(timeFr1.format(l.getDocumentDate())));
				else
					row.add(new JsonPrimitive(""));
				if(l.getPostingDate()!=null && l.getPostingDate().toString()!="")
					row.add(new JsonPrimitive(timeFr1.format(l.getPostingDate())));
				else
					row.add(new JsonPrimitive(""));
				if(l.getExpiryDate()!=null && l.getExpiryDate().toString()!="")
					row.add(new JsonPrimitive(timeFr1.format(l.getExpiryDate())));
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
		    	return mapping.findForward("success2");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure2");
		}
	}
	
	
	public ActionForward displaySubAssetAquisition(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
		String subAssetAcquisitionId								=	 request.getParameter("subAssetAcquisitionId");
		if(subAssetAcquisitionId != null && subAssetAcquisitionId != "") {
			ArrayList<SubAssetAcquisitionTbl> list			=	dao.displaySubAssetAquisition(Integer.parseInt(subAssetAcquisitionId));
			Iterator<SubAssetAcquisitionTbl> it				=	list.iterator();
			while(it.hasNext()) {
				SubAssetAcquisitionTbl vo						=	(SubAssetAcquisitionTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	
	
	public ActionForward updateSubAssetAcquisition(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info("-----: updateSubAssetAcquisition Method :-----"+LoginUserInfo.getUserInfo(request));
			try{
				SubAssetAcquisitionTbl subAssetAcquisitionTbl = new SubAssetAcquisitionTbl();
				   
			    MasterAssetPartyNameTbl  masterAssetPartyNameTbl      = null;
				MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl  = null;
				SubAssetManagementTbl subAssetManagementTbl           = null;
				AssetManagementTbl assetManagementTbl                 = null;
				 if(request.getParameter("subAssetAcquisitionId")!=null && !request.getParameter("subAssetAcquisitionId").equals("")){
				    	subAssetAcquisitionTbl.setSubAssetAcquisitionId(Integer.parseInt((request.getParameter("subAssetAcquisitionId"))));
				    }
			    if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
			    	subAssetAcquisitionTbl.setAmount(Long.parseLong(request.getParameter("amount")));
			    }
			    if(request.getParameter("assetName")!=null && !request.getParameter("assetName").equals("")){
			    	assetManagementTbl = new AssetManagementTbl();
			    	assetManagementTbl.setAssetManagementId(Integer.parseInt(request.getParameter("assetName")));
			    	subAssetAcquisitionTbl.setAssetManagementTbl(assetManagementTbl);
			    	AssetManagementTbl s = (AssetManagementTbl)util.getObject("AssetManagementTbl","assetManagementId", "", Integer.parseInt(request.getParameter("assetName")), 0l);
			    	if(s!=null && s.getAssetManagementDesc()!=null) {
			    		subAssetAcquisitionTbl.setAssetAcquisitionDesc(s.getAssetManagementDesc());
			    	}
			    }
			    if(request.getParameter("subAssetName")!=null && !request.getParameter("subAssetName").equals("")){
			    	subAssetManagementTbl = new SubAssetManagementTbl();
			    	subAssetManagementTbl.setSubAssetManagementId(Integer.parseInt(request.getParameter("subAssetName")));
			    	subAssetAcquisitionTbl.setSubAssetManagementTbl(subAssetManagementTbl);
			    	SubAssetManagementTbl s = (SubAssetManagementTbl)util.getObject("SubAssetManagementTbl","subAssetManagementId", "", Integer.parseInt(request.getParameter("subAssetName")), 0l);
			    	if(s!=null && s.getSubAssetManagementDesc()!=null) {
			    		subAssetAcquisitionTbl.setSubAssetAcquisitionDesc(s.getSubAssetManagementDesc());
			    	}
			    }
			    if(request.getParameter("documentDate")!=null && !request.getParameter("documentDate").equals("")){
			    	subAssetAcquisitionTbl.setDocumentDate(util.convertStringToDateFormat(request.getParameter("documentDate")));
			    }
			    if(request.getParameter("postingDate")!=null && !request.getParameter("postingDate").equals("")){
			    	subAssetAcquisitionTbl.setPostingDate(util.convertStringToDateFormat(request.getParameter("postingDate")));
			    }
			    if(request.getParameter("expiryDate")!=null && !request.getParameter("expiryDate").equals("")){
			    	subAssetAcquisitionTbl.setExpiryDate(util.convertStringToDateFormat(request.getParameter("expiryDate")));
			    }
			   	if(request.getParameter("compayCode")!=null && !request.getParameter("compayCode").equals("")){
					masterAssetCompanyCodeTbl						=	new MasterAssetCompanyCodeTbl();
					masterAssetCompanyCodeTbl.setAssetCompanyCodeId(Integer.parseInt(request.getParameter("compayCode")));
				}
			   	subAssetAcquisitionTbl.setMasterAssetCompanyCodeTbl(masterAssetCompanyCodeTbl);
			   	
				if(request.getParameter("partyName")!=null && !request.getParameter("partyName").equals("")){
					masterAssetPartyNameTbl						=	new MasterAssetPartyNameTbl();
					masterAssetPartyNameTbl.setAssetPartyId(Integer.parseInt(request.getParameter("partyName")));
				}
				subAssetAcquisitionTbl.setMasterAssetPartyNameTbl(masterAssetPartyNameTbl);
				boolean updateFlag			=	util.update(subAssetAcquisitionTbl);
				if(updateFlag) {
					request.setAttribute("status","Sub Asset Acquisition Updates Successfully ");
					return mapping.findForward("success");
				} else{
					request.setAttribute("status","Failure To Update Sub Asset Acquisition");
					return mapping.findForward("failure");
				}
				
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
}
