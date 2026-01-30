package com.cgsl.neura.configuration;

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

import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterDivisionTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterReferenceMediumTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.SalesOrganizationTbl;
import com.cgsl.neura.bean.SalesorgDivAssgmntTbl;
import com.cgsl.neura.bean.SalesorgRefmediumAssgmntTbl;
import com.cgsl.neura.bean.SeSalesorgAssgmntTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked"})
public class SalesOrganizationDBAction extends DispatchAction  {	
	SalesOrganizationDAO dao     			=   new SalesOrganizationDAO();
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	org.apache.log4j.Logger log				=	Logger.getLogger(SalesOrganizationDBAction.class);	
	/**
     * To Save Sale.
     * @return Action Forward object.
     */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				SalesOrganizationTbl bean	=  	(SalesOrganizationTbl) form;
				HttpSession session			=	request.getSession(false);
				bean.setSalesOrganizationId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDateTime(null);
				boolean flag	=  	dao.checkAvailability(bean);			
				MasterCurrencyTbl curr  				=	new MasterCurrencyTbl();	
				String currId     						=   request.getParameter("currencyId");
				if(currId != null && currId != "") {
					curr.setCurrencyId(Integer.parseInt(currId));
			    	bean.setMasterCurrencyTbl(curr);
				}
				if(flag) {
					boolean saveFlag			=	util.save(bean);
					
					if(saveFlag) {
						request.setAttribute("status","Sales Organization Created Successfully with Code : "+bean.getSalesOrganizationCode());
						return mapping.findForward("success");
					}
				} else {
					request.setAttribute("status","Sales Organization Code/Description Already Exist");
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}	
		return mapping.findForward("failure");
	}	
	/**
     * To Search Sale.
     * @return Action Forward object.
     */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<SalesOrganizationTbl> list	=	new ArrayList<SalesOrganizationTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSO(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(SalesOrganizationTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getSalesOrganizationId()));
				if(l.getSalesOrganizationCode()!=null){
					row.add(new JsonPrimitive(l.getSalesOrganizationCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getSalesOrganizationDesc()!=null){
					row.add(new JsonPrimitive(l.getSalesOrganizationDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}		
	/**
     * To Display Location Details.
     * @return Action Forward object.
     */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String salesOrganizationId					=	 request.getParameter("salesOrganizationId");
		if(salesOrganizationId != null && salesOrganizationId != "") {
			ArrayList<SalesOrganizationTbl> locList=	dao.displaySaleOrg(Integer.parseInt(salesOrganizationId));
			Iterator<SalesOrganizationTbl> it	   =	locList.iterator();
			while(it.hasNext()) {
				SalesOrganizationTbl vo		=	(SalesOrganizationTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	/**
     * To Update the Location.
     * @return Action Forward object.
     */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try {
			if(tp.isTokenValid(request,true)) {
			SalesOrganizationTbl bean			=	(SalesOrganizationTbl) form;
			MasterCurrencyTbl curr  			=	new MasterCurrencyTbl();	
			String currId     					=   request.getParameter("currencyId");
			if(currId != null && currId != "") {
				curr.setCurrencyId(Integer.parseInt(currId));
		    	bean.setMasterCurrencyTbl(curr);
			}
			boolean flag	=  	dao.checkAvailability(bean);
		    if(flag) {
		    	HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setUpdatedBy(genBy);
				bean.setUpdatedDateTime(resultdate);
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
					bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				boolean saveFlag			=	util.update(bean);
				
				if(saveFlag) {
					request.setAttribute("status","Sales Organization Updated Successfully With Code: "+bean.getSalesOrganizationCode());
				}else{
					request.setAttribute("status","Sales Organization Failed TO Update");
				}
			} else {
				
				request.setAttribute("status","Sales Organization Already Exist");
			} 
			return mapping.findForward("failure");
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		     }
	}catch(Exception e){
          util.printStackTraceMessage(e);
          log.error(e);
	}
	return mapping.findForward("success");
 }
	/**
     * To Reset the Location Details.
     * @return Action Forward object.
     */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}			
	/**
     * To Save Location to Service Entity Assignment.
     * @return Action Forward object.
     */
	public ActionForward saveSalesToSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		boolean flag						=	false;
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				SeSalesorgAssgmntTbl bean		= 	(SeSalesorgAssgmntTbl) form;
				SalesOrganizationTbl sales 		= 	new SalesOrganizationTbl();
				MasterServiceEntityTbl se 		=	new MasterServiceEntityTbl();
				MasterLocationTbl loc			=	new MasterLocationTbl();
				if(request.getParameter("serviceEntityId")!= null && request.getParameter("serviceEntityId")!= "") {
					se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(se);
				}
				if(request.getParameter("locationId")!= null && request.getParameter("locationId")!= "") {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("salesOrgId")!= null && request.getParameter("salesOrgId")!= "") {
					sales.setSalesOrganizationId(Integer.parseInt(request.getParameter("salesOrgId")));
					bean.setSalesOrganizationTbl(sales);
				}
				flag					=	dao.isSalesAssignedToSe(bean);
				if(flag) {
					request.setAttribute("status","Sales Org Already Assigned To Another Service Entity");							
					request.setAttribute("formBean",bean);	
					return mapping.findForward("success");
				}else{
					boolean saveFlag=util.save(bean);
					if(saveFlag){
						request.setAttribute("status","Sales Org Assigned to ServiceEntity Sucessfully");
					}else{
						request.setAttribute("status","Failed to Assign Sales Org  to ServiceEntity");
						request.setAttribute("formBean",bean);
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			e.printStackTrace();
			request.setAttribute("status","Failed to assign Sales Orgs");	
		}
	    return mapping.findForward("success");
	}	
	/**
     * To Search Location to Service Entity Assignment.
     * @return Action Forward object.
     */
	public ActionForward searchSalesToSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			SeSalesorgAssgmntTbl bean		= 	(SeSalesorgAssgmntTbl) form;
			MasterServiceEntityTbl se 		=	new MasterServiceEntityTbl();
			MasterLocationTbl loc			=	new MasterLocationTbl();
			if(request.getParameter("serviceEntityId")!= null && request.getParameter("serviceEntityId")!= "") {
				se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
				bean.setMasterServiceEntityTbl(se);
			}
			if(request.getParameter("locationId")!= null && request.getParameter("locationId")!= "") {
				loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
				bean.setMasterLocationTbl(loc);
			}
			bean							=	dao.searchSalesToSeAssign(bean);
			if(bean!=null) {
				request.setAttribute("buttonText","update");
			} else {
				request.setAttribute("status","Sales Orgs are not Assigned for this ServiceEntity");	
			}
			request.setAttribute("formBean",bean);
		} catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}	
	/**
     * To Update Location to Service Entity Assignment.
     * @return Action Forward object.
     */
	public ActionForward updateSalesToSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				SeSalesorgAssgmntTbl bean	    =	(SeSalesorgAssgmntTbl) form;
				SalesOrganizationTbl sales 		= 	new SalesOrganizationTbl();
				MasterServiceEntityTbl se 		=	new MasterServiceEntityTbl();
				MasterLocationTbl loc			=	new MasterLocationTbl();
				if(request.getParameter("serviceEntityId")!= null && request.getParameter("serviceEntityId")!= "") {
					se.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(se);
				}
				if(request.getParameter("locationId")!= null && request.getParameter("locationId")!= "") {
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("salesOrgId")!= null && request.getParameter("salesOrgId")!= "") {
					sales.setSalesOrganizationId(Integer.parseInt(request.getParameter("salesOrgId")));
					bean.setSalesOrganizationTbl(sales);
				}
				boolean flag					=	dao.isSalesAssignedToSe(bean);
				if(flag){
					request.setAttribute("status","Sales Org Already Assigned To Another Service Entity");
					request.setAttribute("formBean",bean);	
				}else{
					util.update(bean);
					request.setAttribute("status","Successfully Updated the Sales Orgs to Service Entity");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			e.printStackTrace();
			request.setAttribute("status","Failed to assign Sales Orgs");
		}
		return mapping.findForward("success");
	}	
	/**
	 * Govindaraju
	 * salesorg to division assignment methods
	 */
	public ActionForward saverSalesDivAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		SalesorgDivAssgmntTbl seavo 	  =   (SalesorgDivAssgmntTbl)form;
		SalesOrganizationTbl coa					  =    new SalesOrganizationTbl();
		MasterDivisionTbl mse                    =    new MasterDivisionTbl();
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("salesOrganizationId")!=null && !request.getParameter("salesOrganizationId").equals("")){
		    		coa.setSalesOrganizationId(Integer.parseInt(request.getParameter("salesOrganizationId")));
		    		seavo.setSalesOrganizationTbl(coa);
				}
		    	boolean isAvail 					   = 	dao.checkRecordAvailability(seavo.getSalesOrganizationTbl().getSalesOrganizationId());
		    	boolean isServiceAvail =false;
		    	if(!isAvail) {
		    		String values[] 			       =	request.getParameterValues("divisionId");
		    		if(values.length>0) {
		    			for(int i=0;i<values.length;i++) {
		    				int ser_id=Integer.parseInt(values[i]);
		    				isServiceAvail= dao.checkRecordAvailabilityDivEnt(ser_id) ;
		    				if(isServiceAvail) {
		    					request.setAttribute("status","Divisions Already Assigned To Another Sales Organizations ");							
		    					request.setAttribute("OrgDivAsgnBean",seavo);	
		    					return mapping.findForward("success");
		    				}
		    			}
		    		}
		    		if(values.length > 0 && isServiceAvail == false) {
		    			for(int i=0;i<values.length;i++) {
		    				mse.setDivisionId(Integer.parseInt(values[i]));
		    				seavo.setMasterDivisionTbl(mse);
		    				util.save(seavo);
		    			}
		    			request.setAttribute("status","Successfully Assigned Divisions to Sales Organigation ");	
		    		}
		    	}else {
		    		request.setAttribute("status","Sales Organigations Exist for this Divisions : ");
		    		request.setAttribute("OrgDivAsgnBean",seavo);	 
		    	}
		    }else{
		    	request.setAttribute("status","resubmit");
		    	return mapping.findForward("reSubmit");
		    }
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
   }
	
	public ActionForward resetDivSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		request.setAttribute("OrgDivAsgnBean",null);
	   	return mapping.findForward("success");
	}
	public ActionForward searchOrgDivAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			SalesorgDivAssgmntTbl seavo				= 	(SalesorgDivAssgmntTbl)form;
			SalesOrganizationTbl coa								= 	 new SalesOrganizationTbl();
			if(request.getParameter("salesOrganizationId")!=null && !request.getParameter("salesOrganizationId").equals("")){
				coa.setSalesOrganizationId(Integer.parseInt(request.getParameter("salesOrganizationId")));
				seavo.setSalesOrganizationTbl(coa);
			}
			String desc 						= util.getSalesNameFromId(seavo.getSalesOrganizationTbl().getSalesOrganizationId());
			String listOfParameters 			= 	dao.search(seavo);
			if(!listOfParameters.equals("")) {
				request.setAttribute("listOfParameters",listOfParameters);
				request.setAttribute("buttonText","update");
			}else {
				request.setAttribute("status","Divisions not Assigned for Sales Organization : "+desc);
			}
			request.setAttribute("OrgDivAsgnBean",seavo);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	public ActionForward updateOrgDivSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	    
	    SalesorgDivAssgmntTbl seavo 	  =   (SalesorgDivAssgmntTbl)form;
	    SalesOrganizationTbl coa					  =    new SalesOrganizationTbl();
	    MasterDivisionTbl mse                    =    new MasterDivisionTbl();
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("salesOrganizationId")!=null && !request.getParameter("salesOrganizationId").equals("")){
					coa.setSalesOrganizationId(Integer.parseInt(request.getParameter("salesOrganizationId")));
					seavo.setSalesOrganizationTbl(coa);
				}
				String desc 						   = 	 util.getSalesNameFromId(seavo.getSalesOrganizationTbl().getSalesOrganizationId());
				boolean isServiceAvail =false;
				String values[] 			       =	request.getParameterValues("divisionId");
		       		if(values.length>0) {
		       			Integer salesOrganizationId = Integer.parseInt(request.getParameter("salesOrganizationId"));
		       			for(int i=0;i<values.length;i++) {
		       				int div_id=Integer.parseInt(values[i]);
		       				isServiceAvail= dao.checkRecordAvailabilityForSalesEntUpdate(div_id,salesOrganizationId) ;
		       				if(isServiceAvail) {
								request.setAttribute("status","Division Entity Already Assigned To Another another Sales Organization ");							
								request.setAttribute("OrgDivAsgnBean",seavo);	
								return mapping.findForward("success");
							}
		       			}
		       		}
		       		dao.deleteMastrToSeAssign(seavo);
		       		if(values.length > 0 && isServiceAvail == false) {
					   	for(int i=0;i<values.length;i++) {
					   		mse.setDivisionId(Integer.parseInt(values[i]));
		       				seavo.setMasterDivisionTbl(mse);
		       				util.save(seavo);
						}
						request.setAttribute("status","Successfully updated Division Entities to Sales Organization :"+desc);	
					}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	/**
	 * Govindaraju
	 * salesorg to Reference medium assignment methods
	 */
	public ActionForward saverSalesRefAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	    
	    SalesorgRefmediumAssgmntTbl seavo 	  =   (SalesorgRefmediumAssgmntTbl)form;
	    SalesOrganizationTbl coa					  =    new SalesOrganizationTbl();
	    MasterReferenceMediumTbl mse                    =    new MasterReferenceMediumTbl();
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("salesOrganizationId")!=null && !request.getParameter("salesOrganizationId").equals("")){
					coa.setSalesOrganizationId(Integer.parseInt(request.getParameter("salesOrganizationId")));
					seavo.setSalesOrganizationTbl(coa);
				}
				String desc 						   = 	 util.getSalesNameFromId(seavo.getSalesOrganizationTbl().getSalesOrganizationId());
				boolean isAvail 					   = 	dao.checkRecordAvailabilityRef(seavo.getSalesOrganizationTbl().getSalesOrganizationId());
				boolean isServiceAvail =false;
				if(!isAvail) {
		       		String values[] 			       =	request.getParameterValues("referenceId");
		       		if(values.length>0) {
		       			for(int i=0;i<values.length;i++) {
		       				int ser_id=Integer.parseInt(values[i]);
		       				isServiceAvail= dao.checkRecordAvailabilityRefMed(ser_id) ;
		       				if(isServiceAvail) {
								request.setAttribute("status","Reference Medium already assigned to another Sales Organizations ");							
								request.setAttribute("OrgRefAsgnBean",seavo);	
								return mapping.findForward("success");
							}
		       			}
		       		}
		       		if(values.length > 0 && isServiceAvail == false) {
					   	for(int i=0;i<values.length;i++) {
					   		mse.setReferenceId(Integer.parseInt(values[i]));
		       				seavo.setMasterReferenceMediumTbl(mse);
		       				util.save(seavo);
					   	}
					   	request.setAttribute("status","Successfully Assigned Reference Medium to Sales Organigation :"+desc);	
		       		}
				}else {
					request.setAttribute("status","Sales Organigations Exist for this Reference Medium  ");
		       		request.setAttribute("OrgRefAsgnBean",seavo);	 
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward resetRefSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		request.setAttribute("OrgRefAsgnBean",null);
	   	return mapping.findForward("success");
	}
	
	public ActionForward searchOrgRefAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			SalesorgRefmediumAssgmntTbl seavo				= 	(SalesorgRefmediumAssgmntTbl)form;
			SalesOrganizationTbl coa								= 	 new SalesOrganizationTbl();
			if(request.getParameter("salesOrganizationId")!=null && !request.getParameter("salesOrganizationId").equals("")){
				coa.setSalesOrganizationId(Integer.parseInt(request.getParameter("salesOrganizationId")));
				seavo.setSalesOrganizationTbl(coa);
			}
			String desc 						= util.getSalesNameFromId(seavo.getSalesOrganizationTbl().getSalesOrganizationId());
			String listOfParameters 			= 	dao.search1(seavo);
			if(!listOfParameters.equals("")) {
				request.setAttribute("listOfParameters",listOfParameters);
				request.setAttribute("buttonText","update");
			}else {
				request.setAttribute("status","Reference Medium  not assigned for Sales Organization :"+desc);
			}
			request.setAttribute("OrgRefAsgnBean",seavo);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward updateOrgRefSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	    
	    SalesorgRefmediumAssgmntTbl seavo 	  =   (SalesorgRefmediumAssgmntTbl)form;
	    SalesOrganizationTbl coa					  =    new SalesOrganizationTbl();
	    MasterReferenceMediumTbl mse                    =    new MasterReferenceMediumTbl();
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("salesOrganizationId")!=null && !request.getParameter("salesOrganizationId").equals("")){
					coa.setSalesOrganizationId(Integer.parseInt(request.getParameter("salesOrganizationId")));
					seavo.setSalesOrganizationTbl(coa);
				}
				String desc 						   = 	 util.getSalesNameFromId(seavo.getSalesOrganizationTbl().getSalesOrganizationId());
				boolean isServiceAvail =false;
		       		String values[] 			       =	request.getParameterValues("referenceId");
		       		if(values.length>0) {
		       			Integer salesOrganizationId = Integer.parseInt(request.getParameter("salesOrganizationId"));
		       			for(int i=0;i<values.length;i++) {
		       				int ref_id=Integer.parseInt(values[i]);
		       				isServiceAvail= dao.checkRecordAvailabilityForSalesREfUpdate(ref_id,salesOrganizationId) ;
		       				if(isServiceAvail) {
								request.setAttribute("status","Reference Medium already assigned to another Sales Organization ");							
								request.setAttribute("OrgRefAsgnBean",seavo);	
								return mapping.findForward("success");
							}
		       			}
		       		}
		       		dao.deleteMastrToSeRefAssign(seavo);
		       		if(values.length > 0 && isServiceAvail == false) {
					   	for(int i=0;i<values.length;i++) {
					   		mse.setReferenceId(Integer.parseInt(values[i]));
		       				seavo.setMasterReferenceMediumTbl(mse);
		       				util.save(seavo);
						}
						request.setAttribute("status","Successfully updated Reference Medium  to Sales Organization :"+desc);	
					}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
}