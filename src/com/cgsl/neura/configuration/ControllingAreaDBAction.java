package com.cgsl.neura.configuration;
import java.io.IOException;
import java.io.PrintWriter;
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
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.ChartOfAccountsTbl;
import com.cgsl.neura.bean.MasterControlAreaTbl;
import com.cgsl.neura.bean.MasterControlAssgnmtTbl;
import com.cgsl.neura.bean.MasterCostCenterHierarchyTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterFyVariantTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
/**
 * To Save ControllingArea.
 * @return Action Forward object.
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class ControllingAreaDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(ControllingAreaDBAction.class);
	ControllingAreaDAO dao					=	new ControllingAreaDAO();
	Utility   util 							= 	Utility.getInstance();
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterControlAreaTbl mvco			=	(MasterControlAreaTbl)form;	
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterServiceEntityTbl msetbl 		=    new MasterServiceEntityTbl();
			MasterCurrencyTbl currency		    =    new MasterCurrencyTbl();
			ChartOfAccountsTbl mgl         		=    new ChartOfAccountsTbl();
			MasterFyVariantTbl     mfy          =    new MasterFyVariantTbl();	
			MasterCostCenterHierarchyTbl cost	=    new MasterCostCenterHierarchyTbl();
			if(request.getParameter("serviceEntity") != null && request.getParameter("serviceEntity")!= "") {
				msetbl.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				mvco.setMasterServiceEntityTbl(msetbl);
			}
			if(request.getParameter("currencyType") != null && request.getParameter("currencyType")!= "") {
				currency.setCurrencyId(Integer.parseInt(request.getParameter("currencyType")));
				mvco.setMasterCurrencyTbl(currency);
			}
			if(request.getParameter("chartOfAccountsId") != null && request.getParameter("chartOfAccountsId")!= "") {
				mgl.setChartOfAccountsId(Integer.parseInt(request.getParameter("chartOfAccountsId")));
				mvco.setChartOfAccountsTbl(mgl);
			}
			if(request.getParameter("fiscalYearVariantID") != null && request.getParameter("fiscalYearVariantID")!= "") {
				mfy.setFyVariantId(Integer.parseInt(request.getParameter("fiscalYearVariantID")));
				mvco.setMasterFyVariantTbl(mfy);
			}
			if(request.getParameter("costCenterHierarchyId") != null && request.getParameter("costCenterHierarchyId")!= "") {
				cost.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHierarchyId")));
				mvco.setMasterCostCenterHierarchyTbl(cost);
			}
			
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			mvco.setGeneratedBy(genBy);
			mvco.setGeneratedTime(resultdate);
			
			boolean isAAAvail 					= 	dao.checkAACodeAvailability(mvco); 
			if(!isAAAvail) {
				boolean insert 					= 	util.save(mvco);
				if(insert) {
					request.setAttribute("message","Controlling Area Code created succesfully with Code : "+mvco.getControlAreaCode());
					
				}else{
					request.setAttribute("message","Failed to Create Controlling Area Code");
				}
			}else{
				request.setAttribute("message","Controlling Area Code Already Exist");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		request.setAttribute("cAform",null);
		request.setAttribute("ControllingAreaBean",null);
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		Collection<MasterControlAreaTbl> mval_list	=	new ArrayList<MasterControlAreaTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCA(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		mval_list				=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(MasterControlAreaTbl c : mval_list){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getControlAreaId()));
				row.add(new JsonPrimitive(c.getControlAreaCode()));
				row.add(new JsonPrimitive(c.getControlAreaDesc()));
				row.add(new JsonPrimitive(c.getMasterServiceEntityTbl().getServiceEntityDesc()));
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
	
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterControlAreaTbl mvco		=	(MasterControlAreaTbl)form;
		String accass_Id				=	request.getParameter("controlAreaId");		
		ArrayList arrayList =util.tableDetails("MasterControlAreaTbl", "controlAreaId",accass_Id );			
		Iterator it						=	arrayList.iterator();
		while(it.hasNext()) {
			 mvco			    		=	(MasterControlAreaTbl)it.next();
		}
		request.setAttribute("cAform", mvco);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterControlAreaTbl mvco			=	(MasterControlAreaTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterControlAreaTbl> list	=  	dao.checkAvailableControlArea(mvco);		
			MasterServiceEntityTbl msetbl 		=    new MasterServiceEntityTbl();
			MasterCurrencyTbl currency		    =    new MasterCurrencyTbl();
			ChartOfAccountsTbl mgl         		=    new ChartOfAccountsTbl();
			MasterFyVariantTbl     mfy          =    new MasterFyVariantTbl();	
			MasterCostCenterHierarchyTbl cost	=    new MasterCostCenterHierarchyTbl();
			ArrayList oldList					=	new ArrayList();
			ArrayList newList					=	new ArrayList();		
			if (request.getParameter("controlAreaId")!=null && request.getParameter("controlAreaId")!="") {
				int ass_id =Integer.parseInt(request.getParameter("controlAreaId"));
				mvco.setControlAreaId(ass_id);
			}
			if(request.getParameter("serviceEntity") != null && request.getParameter("serviceEntity")!= "") {
				msetbl.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				mvco.setMasterServiceEntityTbl(msetbl);
			}
			if(request.getParameter("currencyType") != null && request.getParameter("currencyType")!= "") {
				currency.setCurrencyId(Integer.parseInt(request.getParameter("currencyType")));
				mvco.setMasterCurrencyTbl(currency);
			}
			if(request.getParameter("chartOfAccountsId") != null && request.getParameter("chartOfAccountsId")!= "") {
				mgl.setChartOfAccountsId(Integer.parseInt(request.getParameter("chartOfAccountsId")));
				mvco.setChartOfAccountsTbl(mgl);
			}
			if(request.getParameter("fiscalYearVariantID") != null && request.getParameter("fiscalYearVariantID")!= "") {
				mfy.setFyVariantId(Integer.parseInt(request.getParameter("fiscalYearVariantID")));
				mvco.setMasterFyVariantTbl(mfy);
			}
			if(request.getParameter("costCenterHierarchyId") != null && request.getParameter("costCenterHierarchyId")!= "") {
				cost.setCostCenterHierarchyId(Integer.parseInt(request.getParameter("costCenterHierarchyId")));
				mvco.setMasterCostCenterHierarchyTbl(cost);
			}
			
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			mvco.setUpdatedBy(genBy);
			mvco.setUpdatedDateTime(resultdate);
			
			String documentID					    =	mvco.getControlAreaCode();
			if(list.size() == 0) {
			Object[] bean							=	dao.getMasterContAreaTblDetailsAudit(documentID); 
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterControlAreaTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterControlAreaTbl",bean,hibernateMetadata);	
			boolean isUpdate 						=	util.update(mvco);
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterContAreaTblDetailsAudit(documentID);
				newList 							= 	util.getValuesByTableName("MasterControlAreaTbl",bean1,hibernateMetadata);
				ArrayList updateList				=	new ArrayList();			
				int length							=	0;
				if(oldList.size()>=newList.size()) {
					length							=	oldList.size();
				}if(oldList.size()<newList.size()) {
					length							=	newList.size();
				}
				AuditHeaderConfigTbl  audit         =  new AuditHeaderConfigTbl();
				for(int j=0;j<length;j++) {
					ArrayList oldtableList			=	(ArrayList)oldList.get(j);
					ArrayList newtableList			=	(ArrayList)newList.get(j);
					for(int k=0;k<newtableList.size();k++) {					
					    audit.setDocumentId(documentID);
						UserProfilesTbl user1=null;
						HttpSession userSession1		=	request.getSession(false);
						if(userSession.getAttribute("LoginUser")!=null){
							user1					=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
						}
						audit.setUserProfilesTbl(user);
						long serverTime1 			= 	System.currentTimeMillis();
						Date resultdate1 			= 	new Date(serverTime);
						audit.setGeneratedDate(resultdate);	
						if(oldtableList.get(5).equals(newtableList.get(5))) {						
							if(!oldtableList.get(k).equals(newtableList.get(k))) {							
								String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
								String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
								updateList.add(detailDesc);
							}
						}else {						
							String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
							updateList.add(detailDesc);
						}
					}
				}					
				if(updateList.size()>0) {
					util.updateAudit(audit,updateList,request,"master_control_area_tbl");
					}
				request.setAttribute("message","Controlling Area Updated successfully with code : "+ mvco.getControlAreaCode());
			 }
			}else{
		    	request.setAttribute("message","Controlling Area Description Already Exist");
				request.setAttribute("cAform",mvco);
				request.setAttribute("buttonText","update");
				return mapping.findForward("failure");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}	
	
/*
 * Controlling Area Assignment to service entity
 */	
	
	public ActionForward saverCaSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	    
		MasterControlAssgnmtTbl seavo 	              =   (MasterControlAssgnmtTbl)form;
	    MasterControlAreaTbl coa					  =    new MasterControlAreaTbl();
		MasterServiceEntityTbl mse                    =    new MasterServiceEntityTbl();
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("controlAreaId")!=null && !request.getParameter("controlAreaId").equals("")){
					coa.setControlAreaId(Integer.parseInt(request.getParameter("controlAreaId")));
					seavo.setMasterControlAreaTbl(coa);
				}
				String desc 						   = 	util.getCANameFromId(seavo.getMasterControlAreaTbl().getControlAreaId());
				boolean isAvail 					   = 	dao.checkRecordAvailability(seavo.getMasterControlAreaTbl().getControlAreaId());
				boolean isServiceAvail =false;
				if(!isAvail) {
					String values[] 			       =	request.getParameterValues("ServiceEntityId");
					if(values.length>0) {
						for(int i=0;i<values.length;i++) {
			       			int ser_id=Integer.parseInt(values[i]);
			       			isServiceAvail= dao.checkRecordAvailabilityForSerEnt(ser_id);
			       			if(isServiceAvail) {
								request.setAttribute("status","Service Entity Already Assigned To Another Controlling Area ");							
								request.setAttribute("SetoCAAssignBean",seavo);	
								return mapping.findForward("success");
							}
						}
					}
					if(values.length > 0 && isServiceAvail == false) {
						for(int i=0;i<values.length;i++) {
						   	mse.setServiceEntityId(Integer.parseInt(values[i]));
			       			seavo.setMasterServiceEntityTbl(mse);
			       			util.save(seavo);
						}
						request.setAttribute("status","Successfully Assigned Service Entities to Controlling Area :"+desc);	
					}
				}else {
					request.setAttribute("status","Service Entities Exist for this Controlling Area : "+desc);
					request.setAttribute("SetoCAAssignBean",seavo);	 
				}	
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward resetCaSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		request.setAttribute("SetoCAAssignBean",null);
		return mapping.findForward("success");
	}
	public ActionForward searchCaSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
		MasterControlAssgnmtTbl seavo		= 	(MasterControlAssgnmtTbl)form;
		MasterControlAreaTbl coa			= 	 new MasterControlAreaTbl();
		if(request.getParameter("controlAreaId")!=null && !request.getParameter("controlAreaId").equals("")){
			coa.setControlAreaId(Integer.parseInt(request.getParameter("controlAreaId")));
			seavo.setMasterControlAreaTbl(coa);
		}
		String desc 						= util.getCANameFromId(seavo.getMasterControlAreaTbl().getControlAreaId());
		String listOfParameters 			= 	dao.search(seavo);
		if(!listOfParameters.equals("")) {
			request.setAttribute("listOfParameters",listOfParameters);
			request.setAttribute("buttonText","update");
		}else {
			request.setAttribute("status","Service Entities not Assigned for Controlling Area : "+desc);
		}
		request.setAttribute("SetoCAAssignBean",seavo);
		}catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward updateCaSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		MasterControlAssgnmtTbl seavo 	       =   (MasterControlAssgnmtTbl)form;
		MasterControlAreaTbl coa			   =    new MasterControlAreaTbl();
		MasterServiceEntityTbl mse             =    new MasterServiceEntityTbl();
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("controlAreaId")!=null && !request.getParameter("controlAreaId").equals("")) {
					coa.setControlAreaId(Integer.parseInt(request.getParameter("controlAreaId")));
					seavo.setMasterControlAreaTbl(coa);
				}
				String desc 				   = 	 util.getCANameFromId(seavo.getMasterControlAreaTbl().getControlAreaId());
				boolean isServiceAvail         = false;
	       		String values[] 		   =	request.getParameterValues("ServiceEntityId");
	       		if(values.length>0) {
	       			Integer controlAreaId = Integer.parseInt(request.getParameter("controlAreaId"));
	       			for(int i=0;i<values.length;i++) {
	       				int ser_id=Integer.parseInt(values[i]);
	       				isServiceAvail= dao.checkRecordAvailabilityForSerEntUpdate(ser_id,controlAreaId);
	       				if(isServiceAvail) {
							request.setAttribute("status","Service Entity Already Assigned To Another another Controlling Area");							
							request.setAttribute("SetoCAAssignBean",seavo);	
							return mapping.findForward("success");
	       				}
	       			}
	       		}
	       		dao.deleteMastrToSeAssign(seavo); 
	       		if(values.length > 0 && isServiceAvail == false) {
	       			for(int i=0;i<values.length;i++) {
				   		mse.setServiceEntityId(Integer.parseInt(values[i]));
	       				seavo.setMasterServiceEntityTbl(mse);
	       				util.save(seavo);
				   	}
				   	request.setAttribute("status","Successfully updated Service Entities to Controlling Area :"+desc);	
	       		}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");		
	}
}
	
	

	
	
