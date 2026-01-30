package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterWardOccupancyTypeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})

public class WardOccupancyDBAction extends DispatchAction {

	org.apache.log4j.Logger log			=	Logger.getLogger(WardOccupancyDBAction.class);
	WardOccupancyDAO rdao= new WardOccupancyDAO();
	Utility util= Utility.getInstance();
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		MasterWardOccupancyTypeTbl bean			=			(MasterWardOccupancyTypeTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			boolean flag			=			rdao.getSaveValidation(bean);
			if(flag==false){   
				request.setAttribute("WardOccupancyStatus","This Ward Occupancy Code Record already exist");						
				return mapping.findForward("success");		    	    
			}else{
				MasterCountryTbl country	=	null;
				if(request.getParameter("countryId")!=null && !request.getParameter("countryId").equals("")){
					country			=	new MasterCountryTbl();
					
					country.setCountryId(Integer.parseInt(request.getParameter("countryId")));
					bean.setMasterCountryTbl(country);
				}
			    util.save(bean);
				
				request.setAttribute("WardOccupancyStatus","Ward Occupancy Code created successfully "+ bean.getBusinessTransactionType());		
				return mapping.findForward("success");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		request.setAttribute("WardOccupancyFormBean",null);
		request.setAttribute("WardOccupancyFormBean",null);
		return mapping.findForward("success");
	}	
	
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			MasterWardOccupancyTypeTbl bean  	=	null;
			String wardOccupancyId			=	request.getParameter("wardOccupancyId");
			if(request.getParameter("wardOccupancyId")!=null && !request.getParameter("wardOccupancyId").equals("")){
				bean     =	(MasterWardOccupancyTypeTbl)util.getObject("MasterWardOccupancyTypeTbl", "wardOccupancyId",wardOccupancyId,0 ,0);
			}
			request.setAttribute("WardOccupancyFormBean", bean);
			request.setAttribute("buttonText",new String("update"));				
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
		
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterWardOccupancyTypeTbl> wardoccupancyList		=	new ArrayList<MasterWardOccupancyTypeTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	rdao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		wardoccupancyList			=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = new JsonObject();				
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterWardOccupancyTypeTbl c : wardoccupancyList){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getWardOccupancyId()));
				if(c.getBusinessTransactionType()!=null ){				
					row.add(new JsonPrimitive(c.getBusinessTransactionType()));
				}else{
					row.add(new JsonPrimitive(""));
				}		
				if(c.getWardOccupancyTypeDesc()!=null ){
					row.add(new JsonPrimitive(c.getWardOccupancyTypeDesc()));	
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getMasterCountryTbl()!=null){
					row.add(new JsonPrimitive(c.getMasterCountryTbl().getCountryDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}	
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			out.flush();
			if(!response.isCommitted())
				return mapping.findForward("success");
			else
				return null;
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");		
			response.getWriter().print(e.getMessage());				
			return mapping.findForward("failure");
		}
	} 	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			
		MasterWardOccupancyTypeTbl wardoccupancybean				=	(MasterWardOccupancyTypeTbl)form;	
		TokenProcessor tp		=	TokenProcessor.getInstance();	
		if(tp.isTokenValid(request,true)) {	
			MasterCountryTbl country	  =   null;		
			if(request.getParameter("countryId")!=null && !request.getParameter("countryId").equals("")){	
				country	  =   new MasterCountryTbl();
				country.setCountryId(Integer.parseInt(request.getParameter("countryId")));
				wardoccupancybean.setMasterCountryTbl(country);
			}
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String wardOccupancyId					=	request.getParameter("wardOccupancyId");
			wardoccupancybean.setWardOccupancyId(Integer.parseInt(wardOccupancyId));
			String document_ID                      =   wardoccupancybean.getBusinessTransactionType();	 	 
			Object[] bean							=	rdao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterWardOccupancyTypeTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterWardOccupancyTypeTbl",bean,hibernateMetadata);		
			boolean isUpdate 						=	util.update(wardoccupancybean);
			if(isUpdate) {
				Object[] bean1						=	rdao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterWardOccupancyTypeTbl",bean1,hibernateMetadata);
				ArrayList updateList				=	new ArrayList();				
				int length							=	0;
				if(oldList.size()>=newList.size()) {
					length							=	oldList.size();
				}if(oldList.size()<newList.size()) {
					length							=	newList.size();
				}
				AuditHeaderConfigTbl  audit =  new AuditHeaderConfigTbl();
				for(int j=0;j<length;j++) {
					ArrayList oldtableList			=	(ArrayList)oldList.get(j);
					ArrayList newtableList			=	(ArrayList)newList.get(j);
					for(int k=0;k<newtableList.size();k++) {						
						audit.setDocumentId(document_ID);
						UserProfilesTbl user=null;
						HttpSession userSession							=	request.getSession(false);
						if(userSession.getAttribute("LoginUser")!=null){
							user									=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
						}
						audit.setUserProfilesTbl(user);
						long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
						Date resultdate 			= 	new Date(serverTime);
						audit.setGeneratedDate(resultdate);		
						if(oldtableList.get(0).equals(newtableList.get(0))) {							
							if(!oldtableList.get(k).equals(newtableList.get(k))) {								
								String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
								String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+document_ID+"#Update";		 
								updateList.add(detailDesc);
							}
						}else {							
							String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";			 
							updateList.add(detailDesc);
						}
					}
				}						
				if(updateList.size()>0) {	
					util.updateAudit(audit,updateList,request,"master_ward_occupancy_type_tbl");
				}	
				request.setAttribute("WardOccupancyStatus","Ward Occupancy Codes Updated successfully with Code : "+ wardoccupancybean.getBusinessTransactionType());	
			}
		}else{
			request.setAttribute("status","resubmit");	
			return mapping.findForward("reSubmit");	
		}
		return mapping.findForward("success");
	}		
}
