package com.cgsl.neura.configuration;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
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
import com.cgsl.neura.bean.MasterCoaSeAssignmentTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class ChartOfAccountDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(ChartOfAccountDBAction.class);
	ChartOfAccountDAO dao						=	new ChartOfAccountDAO();
	Utility util                                =   Utility.getInstance();
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		ChartOfAccountsTbl glvo				=	(ChartOfAccountsTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterLanguageTbl masterLanguageTbl     =   new MasterLanguageTbl();
			int languageId                          =   Integer.parseInt(request.getParameter("languageId"));
			String controllingIntegration    = request.getParameter("controllingIntegration");
			if(request.getParameter("chartOfAccountsBlocked")!=null){
				glvo.setChartOfAccountsBlocked((byte)1);
			}else{
				glvo.setChartOfAccountsBlocked((byte)0);
			}
			
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			glvo.setGeneratedBy(genBy);
			glvo.setGeneratedTime(resultdate);
			
			masterLanguageTbl.setLanguageId(languageId);
			glvo.setMasterLanguageTbl(masterLanguageTbl);
			glvo.setControllingIntegration(controllingIntegration);
			boolean isGLAvail						=	dao.checkGLCodeAvailability(glvo);
			if(isGLAvail) {
				request.setAttribute("coaform",glvo);
				request.setAttribute("status","Chart Of Accounts already exist with this Code/Description");
			}else {
				boolean insert			=	util.save(glvo);
				if(insert) {
					request.setAttribute("status","Chart Of Accounts created Successfully with Code : "+glvo.getChartOfAccountsCode());
				}else {
					request.setAttribute("status","Failed to create Chart Of Accounts");
				}  
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}		
		return mapping.findForward("success");	
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			
		request.setAttribute("coaform",null);
			return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		Collection<ChartOfAccountsTbl> list	=	new ArrayList<ChartOfAccountsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCOA(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			
			for(ChartOfAccountsTbl c : list){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getChartOfAccountsId()));
				row.add(new JsonPrimitive(c.getChartOfAccountsCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getChartOfAccountsDesc().toUpperCase()));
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		ChartOfAccountsTbl glvo				=	(ChartOfAccountsTbl)form;
		String coa_Id							=	request.getParameter("chartOfAccountsId");
		ArrayList arrayList =util.tableDetails("ChartOfAccountsTbl", "chartOfAccountsId",coa_Id );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			glvo				=	(ChartOfAccountsTbl)it.next();
		}
		request.setAttribute("coaform", glvo);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		ChartOfAccountsTbl gvo				=	(ChartOfAccountsTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			boolean isCOAAvail						=	dao.checkGLCodeAvailability(gvo);
			MasterLanguageTbl masterLanguageTbl     =   new MasterLanguageTbl();
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String documentID					    =	gvo.getChartOfAccountsCode();
			String controllingIntegration    		= 	request.getParameter("controllingIntegration");
			int languageId                          =   Integer.parseInt(request.getParameter("languageId"));
			if(request.getParameter("chartOfAccountsBlocked")!=null){
				gvo.setChartOfAccountsBlocked((byte)1);
			}else{
				gvo.setChartOfAccountsBlocked((byte)0);
			}
			
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			gvo.setUpdatedBy(genBy);
			gvo.setUpdatedTime(resultdate);
			
			masterLanguageTbl.setLanguageId(languageId);
			gvo.setMasterLanguageTbl(masterLanguageTbl);
			gvo.setControllingIntegration(controllingIntegration);
			if (!isCOAAvail) {
				Object[] bean							=	dao.getMasterGLTblDetailsAudit(documentID);
				ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(ChartOfAccountsTbl.class);
				oldList 								= 	util.getValuesByTableName("ChartOfAccountsTbl",bean,hibernateMetadata);	
				boolean isUpdate 						=	util.update(gvo);
				if(isUpdate) {
					Object[] bean1						=	dao.getMasterGLTblDetailsAudit(documentID);
					newList 							= 	util.getValuesByTableName("ChartOfAccountsTbl",bean1,hibernateMetadata);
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
						    audit.setDocumentId(documentID);
							UserProfilesTbl user1=null;
							HttpSession userSession1							=	request.getSession(false);
							if(userSession.getAttribute("LoginUser")!=null){
								user									=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
							}
							audit.setUserProfilesTbl(user);
							long serverTime1			= 	System.currentTimeMillis(); // Get current server time.
							Date resultdate1 			= 	new Date(serverTime);
							audit.setGeneratedDate(resultdate);	
							if(oldtableList.get(1).equals(newtableList.get(1))) {						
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
						util.updateAudit(audit,updateList,request,"chart_of_accounts_tbl");
					}
					request.setAttribute("status","Chart Of Accounts Updated successfully with code : "+ gvo.getChartOfAccountsCode());
				}
			}else{
		    	 request.setAttribute("status","Chart Of Accounts Description Already Exist");
				 request.setAttribute("coaform",gvo);
				 request.setAttribute("buttonText","update");
				 return mapping.findForward("failure");
		     }
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
	/*****Assignment to service entity*****/
	
	public ActionForward saverCoaSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		MasterCoaSeAssignmentTbl seavo 	  =   (MasterCoaSeAssignmentTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		ChartOfAccountsTbl coa					  =    new ChartOfAccountsTbl();
		MasterServiceEntityTbl mse                    =    new MasterServiceEntityTbl();
		try {
			if(tp.isTokenValid(request,true)) {		
				if(request.getParameter("chartOfAccountsId")!=null && !request.getParameter("chartOfAccountsId").equals("")){
					coa.setChartOfAccountsId(Integer.parseInt(request.getParameter("chartOfAccountsId")));
					seavo.setChartOfAccountsTbl(coa);
				}
				String desc 						   = 	util.getCOANameFromId(seavo.getChartOfAccountsTbl().getChartOfAccountsId());
				boolean isAvail 					   = 	dao.checkRecordAvailability(seavo.getChartOfAccountsTbl().getChartOfAccountsId());
				boolean isServiceAvail =false;
				if(!isAvail) {
					String values[] 			       =	request.getParameterValues("ServiceEntityId");
					if(values.length>0) {
						for(int i=0;i<values.length;i++) {
							int ser_id=Integer.parseInt(values[i]);
							isServiceAvail= dao.checkRecordAvailabilityForSerEnt(ser_id) ;
							if(isServiceAvail) {
								request.setAttribute("status","Service Entity Already Assigned To Another Chart Of Accounts ");							
								request.setAttribute("SetoGLAssignBean",seavo);	
								return mapping.findForward("success");
							}
						}
					}
					if(values.length > 0 && isServiceAvail == false) {
						HttpSession session = request.getSession(false);
	                    UserProfilesTbl user = (UserProfilesTbl) session.getAttribute("LoginDetails");
	                    String genBy = util.getDoctorFullName(user.getEmpDetailsTbl());
	                    long serverTime = System.currentTimeMillis();
	                    java.util.Date resultDate = new java.util.Date(serverTime);
	                    
	                    seavo.setGeneratedBy(genBy);
	                    seavo.setGeneratedTime(resultDate);
	                    seavo.setUpdatedBy(null);
	                    seavo.setUpdatedTime(null);
						for(int i=0;i<values.length;i++) {
							mse.setServiceEntityId(Integer.parseInt(values[i]));
							seavo.setMasterServiceEntityTbl(mse);
							util.save(seavo);
						}
						request.setAttribute("status","Successfully Assigned Service Entities to Chart Of Accounts :"+desc);	
					}
				}else {
					request.setAttribute("status","Service Entities Exist for this Chart Of Accounts : "+desc);
					request.setAttribute("SetoGLAssignBean",seavo);	 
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
		
	public ActionForward resetCoaSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		request.setAttribute("SetoGLAssignBean",null);
		return mapping.findForward("success");
	}
	public ActionForward searchCoaSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			MasterCoaSeAssignmentTbl seavo				= 	(MasterCoaSeAssignmentTbl)form;
			ChartOfAccountsTbl coa								= 	 new ChartOfAccountsTbl();
			if(request.getParameter("chartOfAccountsId")!=null && !request.getParameter("chartOfAccountsId").equals("")){
				coa.setChartOfAccountsId(Integer.parseInt(request.getParameter("chartOfAccountsId")));
				seavo.setChartOfAccountsTbl(coa);
			}
			String desc 						= util.getCOANameFromId(seavo.getChartOfAccountsTbl().getChartOfAccountsId());
			String listOfParameters 			= 	dao.search(seavo);
			String listOfParametersId 			= 	dao.searchId(seavo);
			if(!listOfParameters.equals("")) {
				request.setAttribute("listOfParameters",listOfParameters);
				listOfParametersId = listOfParametersId.replaceAll("\\[|\\]", "");
				request.setAttribute("listOfParametersId",listOfParametersId);
				request.setAttribute("buttonText","update");
			}else {
				request.setAttribute("status","Service Entities not Assigned for Chart Of Accounts : "+desc);
			}
			request.setAttribute("SetoGLAssignBean",seavo);
			request.setAttribute("chartOfAccountsId2",seavo.getChartOfAccountsTbl().getChartOfAccountsId());
		}catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward updateCoaSeAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		MasterCoaSeAssignmentTbl seavo 	  =   (MasterCoaSeAssignmentTbl)form;
		ChartOfAccountsTbl coa					  =    new ChartOfAccountsTbl();
		MasterServiceEntityTbl mse                    =    new MasterServiceEntityTbl();
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("chartOfAccountsId")!=null && !request.getParameter("chartOfAccountsId").equals("")){
					coa.setChartOfAccountsId(Integer.parseInt(request.getParameter("chartOfAccountsId")));
					seavo.setChartOfAccountsTbl(coa);
				}
				String desc 						   = 	 util.getCOANameFromId(seavo.getChartOfAccountsTbl().getChartOfAccountsId());
				boolean isServiceAvail =false;
				String values[] 			       =	request.getParameterValues("ServiceEntityId");
				if(values.length>0) {
					Integer chartOfAccountsId = Integer.parseInt(request.getParameter("chartOfAccountsId"));
					for(int i=0;i<values.length;i++) {
						int ser_id=Integer.parseInt(values[i]);
						isServiceAvail= dao.checkRecordAvailabilityForSerEntUpdate(ser_id,chartOfAccountsId) ;
						if(isServiceAvail) {
							request.setAttribute("status","Service Entity Already Assigned To Another another Chart Of Accounts ");							
							request.setAttribute("SetoGLAssignBean",seavo);	
							return mapping.findForward("success");
						}
					}
				}
				dao.deleteMastrToSeAssign(seavo);
				if(values.length > 0 && isServiceAvail == false) {
					HttpSession session = request.getSession(false);
	                UserProfilesTbl user = (UserProfilesTbl) session.getAttribute("LoginDetails");
	                String updatedBy = util.getDoctorFullName(user.getEmpDetailsTbl());
	                long serverTime = System.currentTimeMillis();
	                java.util.Date updatedTime = new java.util.Date(serverTime);
	                
	                seavo.setUpdatedBy(updatedBy);
	                seavo.setUpdatedTime(updatedTime);
					for(int i=0;i<values.length;i++) {
						mse.setServiceEntityId(Integer.parseInt(values[i]));
						seavo.setMasterServiceEntityTbl(mse);
						util.save(seavo);
					}
					request.setAttribute("status","Successfully updated Service Entities to Chart Of Accounts :"+desc);	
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
	