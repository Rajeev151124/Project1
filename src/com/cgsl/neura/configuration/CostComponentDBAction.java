package com.cgsl.neura.configuration;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;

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

import com.cgsl.neura.bean.AssignCostComponentValuationClassTbl;
import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.CcGlAccountAssignmentTbl;
import com.cgsl.neura.bean.MasterCostComponentStructureTbl;
import com.cgsl.neura.bean.MasterCostComponentTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterValuationClassTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * 
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public class CostComponentDBAction extends DispatchAction{
	org.apache.log4j.Logger log	=	Logger.getLogger(CostComponentDBAction.class);
	CostComponentDAO dao = new CostComponentDAO();
	Utility util=Utility.getInstance();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return messsage
	 * @throws Exception
	 */
	public ActionForward saveCostCompStructure(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterCostComponentStructureTbl bean=(MasterCostComponentStructureTbl)form;
				boolean flag=dao.checkCostComponentStructureAvailability(bean);
				String s="";
				if(flag==true){
					s="Record already exist";
					request.setAttribute("message",s);						
				}else{
					util.save(bean); 
					s="Created successfully with "+ bean.getCostComponentStructureDesc();						  
					request.setAttribute("message",s);						
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		Collection<MasterCostComponentStructureTbl> list	=	new ArrayList<MasterCostComponentStructureTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCCPStructure(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(MasterCostComponentStructureTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getCostComponentStructureId()));
				row.add(new JsonPrimitive(l.getCostComponentStructureCode().toUpperCase()));
				row.add(new JsonPrimitive(l.getCostComponentStructureDesc().toUpperCase()));
				data.add(row);
			}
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return MasterCostComponentStructureTbl object
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			MasterCostComponentStructureTbl bean=(MasterCostComponentStructureTbl)form;
			bean=dao.getCostComponentStructureDetails(bean);
	 	    request.setAttribute("buttonText",new String("update"));
	 		request.setAttribute("formBean",bean);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updateCostCompStructure(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				String s					=	 "";
				MasterCostComponentStructureTbl bean   	=	(MasterCostComponentStructureTbl)form;
				ArrayList oldList				=	new ArrayList();
				HttpSession	session				=	request.getSession(false);
				ArrayList newList				=	new ArrayList();
				String documentID				=	bean.getCostComponentStructureCode();
				boolean checkFlag			=	dao.checkCostComponentStructureAvailability(bean);
				if(checkFlag==true){
					s="Cmponent Structure Alredy exists with desc"+ bean.getCostComponentStructureDesc();						  
					request.setAttribute("message",s);
					request.setAttribute("formBean",bean);
					return mapping.findForward("failure");
				}else{
					Object[] obj					=	dao.getCostComponentStructureDetailsAudit(documentID);
				    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterCostComponentStructureTbl.class);
				    oldList 						= 	util.getValuesByTableName("MasterCostComponentStructureTbl",obj,hibernateMetadata);		
				    boolean flag					=	 util.update(bean);
					if(flag==true){
						Object[] obj1				=	dao.getCostComponentStructureDetailsAudit(documentID);
				    	newList 					= 	util.getValuesByTableName("MasterCostComponentStructureTbl",obj1,hibernateMetadata);
				    	ArrayList updateList		=	new ArrayList();			
						int length					=	0;
						if(oldList.size()>=newList.size()) {
							length					=	oldList.size();
						}if(oldList.size()<newList.size()) {
							length					=	newList.size();
						}
						AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList	=	(ArrayList)oldList.get(j);
							ArrayList newtableList	=	(ArrayList)newList.get(j);
							for(int k=0;k<newtableList.size();k++) {					
							    audit.setDocumentId(documentID);
								UserProfilesTbl user=	null;
								if(session.getAttribute("LoginUser")!=null){
									user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
								}
								audit.setUserProfilesTbl(user);
								long serverTime 	= 	System.currentTimeMillis(); // Get current server time.
								Date resultdate 	= 	new Date(serverTime);
								audit.setGeneratedDate(resultdate);	
								if(oldtableList.get(0).equals(newtableList.get(0))) {						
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
							util.updateAudit(audit,updateList,request,"master_cost_component_structure_tbl");
						}
						s							=	"Updated successfully "+bean.getCostComponentStructureDesc();
						request.setAttribute("message",s);
						return mapping.findForward("success");
					}
					else{
						s						=	"Updation failed";
						request.setAttribute("message",bean);
						request.setAttribute("status",s);
						return mapping.findForward("failure");
					}
				}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}	
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}		
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward saveCostComponent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		MasterCostComponentTbl bean=(MasterCostComponentTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterCostComponentStructureTbl cost= new MasterCostComponentStructureTbl();
			if(request.getParameter("costStructId")!=null && !request.getParameter("costStructId").equals("")){
				cost.setCostComponentStructureId(Integer.parseInt(request.getParameter("costStructId")));
				bean.setMasterCostComponentStructureTbl(cost);
			}
			boolean flag=dao.checkCostComponentAvailability(bean);
			String s="";
			if(flag==true){ 
				s="Record already exist";
				request.setAttribute("message",s);						
				return mapping.findForward("success");		    	    
			}else{
				util.save(bean); 
				s="Created successfully "+ bean.getCostComponentDesc();						  
				request.setAttribute("message",s);						
				return mapping.findForward("success");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward searchCostComponent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		Collection<MasterCostComponentTbl> list	=	new ArrayList<MasterCostComponentTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCCP(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterCostComponentTbl l : list) {
				String desc="";
				if(l.getMasterCostComponentStructureTbl()!=null){
					desc=l.getMasterCostComponentStructureTbl().getCostComponentStructureDesc();
				}
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getCostComponentId()));
				row.add(new JsonPrimitive(l.getCostComponentCode().toUpperCase()));
				row.add(new JsonPrimitive(l.getCostComponentDesc().toUpperCase()));
				row.add(new JsonPrimitive(desc));
				data.add(row);
			}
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return MasterCostComponentTbl object
	 * @throws Exception
	 */
	public ActionForward displayCostComponent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			MasterCostComponentTbl bean=(MasterCostComponentTbl)form;
			bean=dao.getCostComponentDetails(bean);
	 	    request.setAttribute("buttonText",new String("update"));
	 		request.setAttribute("formBean",bean);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updateCostComponent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				String s					=	 "";
				MasterCostComponentTbl bean   	=	(MasterCostComponentTbl)form;
				MasterCostComponentStructureTbl cost= new MasterCostComponentStructureTbl();
				if(request.getParameter("costStructId")!=null && !request.getParameter("costStructId").equals("")){
					cost.setCostComponentStructureId(Integer.parseInt(request.getParameter("costStructId")));
					bean.setMasterCostComponentStructureTbl(cost);
				}
				ArrayList oldList				=	new ArrayList();
				HttpSession	session				=	request.getSession(false);
				ArrayList newList				=	new ArrayList();
				String documentID				=	bean.getCostComponentCode();
				boolean checkFlag			=	dao.checkCostComponentAvailability(bean);
				if(checkFlag==true){
					s="Component Already exists with desc"+ bean.getCostComponentDesc();						  
					request.setAttribute("message",s);
					request.setAttribute("formBean",bean);
					return mapping.findForward("failure");
				}else{
					Object[] obj					=	dao.getCostComponentDetailsAudit(documentID);
				    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterCostComponentTbl.class);
				    oldList 						= 	util.getValuesByTableName("MasterCostComponentTbl",obj,hibernateMetadata);		
				    boolean flag					=	 util.update(bean);
					if(flag==true){
						Object[] obj1				=	dao.getCostComponentDetailsAudit(documentID);
				    	newList 					= 	util.getValuesByTableName("MasterCostComponentTbl",obj1,hibernateMetadata);
				    	ArrayList updateList		=	new ArrayList();			
						int length					=	0;
						if(oldList.size()>=newList.size()) {
							length					=	oldList.size();
						}if(oldList.size()<newList.size()) {
							length					=	newList.size();
						}
						AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList	=	(ArrayList)oldList.get(j);
							ArrayList newtableList	=	(ArrayList)newList.get(j);
							for(int k=0;k<newtableList.size();k++) {					
							    audit.setDocumentId(documentID);
								UserProfilesTbl user=	null;
								if(session.getAttribute("LoginUser")!=null){
									user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
								}
								audit.setUserProfilesTbl(user);
								long serverTime 	= 	System.currentTimeMillis(); // Get current server time.
								Date resultdate 	= 	new Date(serverTime);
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
							util.updateAudit(audit,updateList,request,"master_cost_component_tbl");
						}
						s							=	"Updated successfully "+bean.getCostComponentDesc();
						request.setAttribute("message",s);
						return mapping.findForward("success");
					}
					else{
						s						=	"Updation failed";
						request.setAttribute("message",bean);
						request.setAttribute("status",s);
						return mapping.findForward("failure");
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
			return mapping.findForward("failure");
		}		
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward saveCostCompToGLAccAssign(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		try{
			CcGlAccountAssignmentTbl bean=(CcGlAccountAssignmentTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterServiceEntityTbl serviceEntity=new MasterServiceEntityTbl();
				MasterGlAccountTbl glAccount=new MasterGlAccountTbl();
				MasterCostComponentTbl costComp=new MasterCostComponentTbl();
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					serviceEntity.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(serviceEntity);
				}
				if(request.getParameter("glAccount")!=null && !request.getParameter("glAccount").equals("")){
					glAccount.setGlAccountId(Long.parseLong(request.getParameter("glAccount")));
					bean.setMasterGlAccountTbl(glAccount);
				}
				if(request.getParameter("costComp")!=null && !request.getParameter("costComp").equals("")){
					costComp.setCostComponentId(Integer.parseInt(request.getParameter("costComp")));
					bean.setMasterCostComponentTbl(costComp);
				}
				boolean flag=dao.checkCostCompToGLAccAssignAvailability(bean);
				String s="";
				if(flag==true){
					s="Service Entity has already Cost Component";
					request.setAttribute("message",s);						
				}else{
					util.save(bean); 
					s="Assigned successfully";						  
					request.setAttribute("message",s);						
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward searchCostCompToGLAccAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<CcGlAccountAssignmentTbl> list	=	new ArrayList<CcGlAccountAssignmentTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCCPToGL(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(CcGlAccountAssignmentTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getCcGlAccountAssignmentId()));
				row.add(new JsonPrimitive(l.getMasterServiceEntityTbl().getServiceEntityDesc()));
				row.add(new JsonPrimitive(l.getMasterGlAccountTbl().getGlAccountLongDesc()));
				row.add(new JsonPrimitive(l.getMasterCostComponentTbl().getCostComponentDesc()));
				data.add(row);
			}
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return CcGlAccountAssignmentTbl object
	 * @throws Exception
	 */
	public ActionForward displayCostCompToGLAccAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			CcGlAccountAssignmentTbl bean=(CcGlAccountAssignmentTbl)form;
			bean=dao.getCostComponentToGlAccAssignDetails(bean);
	 	    request.setAttribute("buttonText",new String("update"));
	 		request.setAttribute("formBean",bean);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updateCostCompToGLAccAssign(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		try{
			CcGlAccountAssignmentTbl bean=(CcGlAccountAssignmentTbl)form;
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterServiceEntityTbl serviceEntity=new MasterServiceEntityTbl();
				MasterGlAccountTbl glAccount=new MasterGlAccountTbl();
				MasterCostComponentTbl costComp=new MasterCostComponentTbl();
				if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
					serviceEntity.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(serviceEntity);
				}
				if(request.getParameter("glAccountId")!=null && !request.getParameter("glAccountId").equals("")){
					glAccount.setGlAccountId(Long.parseLong(request.getParameter("glAccountId")));
					bean.setMasterGlAccountTbl(glAccount);
				}
				if(request.getParameter("costComp")!=null && !request.getParameter("costComp").equals("")){
					costComp.setCostComponentId(Integer.parseInt(request.getParameter("costComp")));
					bean.setMasterCostComponentTbl(costComp);
				}
				String s="";
				util.update(bean); 
				s="Updated successfully";						  
				request.setAttribute("message",s);		
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveCostToValAssign(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session					=	request.getSession(false);
				UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy						=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				boolean saveFlag					=	false;
				int genRows								=	0;
				if(!request.getParameter("acDtTablelength").equals("")) {
					genRows								=	Integer.parseInt(request.getParameter("acDtTablelength"));
				}
				if(genRows!=0){
					for(int i=0;i<genRows;i++) {
						AssignCostComponentValuationClassTbl bean	=	new AssignCostComponentValuationClassTbl();
						MasterCostComponentTbl cost		=	new MasterCostComponentTbl();
						MasterValuationClassTbl val		=	new MasterValuationClassTbl();
						MasterGlAccountTbl cgl			=	new MasterGlAccountTbl();
						MasterGlAccountTbl dgl			=	new MasterGlAccountTbl();
						if(request.getParameter("txtRow"+i)!=null && !request.getParameter("txtRow"+i).equals("")){
							if(request.getParameter("valuationClassId"+i)!=null && !request.getParameter("valuationClassId"+i).equals("")){
								val.setValuationClassId(Integer.parseInt(request.getParameter("valuationClassId"+i)));
								bean.setMasterValuationClassTbl(val);
							}
							if(request.getParameter("valGlAcId"+i)!=null && !request.getParameter("valGlAcId"+i).equals("")){
								cgl.setGlAccountId(Long.parseLong(request.getParameter("valGlAcId"+i)));
								bean.setMasterGlAccountTblByValuationGlAccountId(cgl);
							}
							if(request.getParameter("costCompId"+i)!=null && !request.getParameter("costCompId"+i).equals("")){
								cost.setCostComponentId(Integer.parseInt(request.getParameter("costCompId"+i)));
								bean.setMasterCostComponentTbl(cost);
							}
							if(request.getParameter("costGlAcId"+i)!=null && !request.getParameter("costGlAcId"+i).equals("")){
								dgl.setGlAccountId(Long.parseLong(request.getParameter("costGlAcId"+i)));
								bean.setMasterGlAccountTblByCostComponentGlAccountId(dgl);
							}
							if(request.getParameter("valuationClassId"+i)!=null && !request.getParameter("valuationClassId"+i).equals("") && 
								request.getParameter("valGlAcId"+i)!=null && !request.getParameter("valGlAcId"+i).equals("") &&
								request.getParameter("costCompId"+i)!=null && !request.getParameter("costCompId"+i).equals("") &&
								request.getParameter("costGlAcId"+i)!=null && !request.getParameter("costGlAcId"+i).equals("")){
								boolean flag			=	dao.checkRecordAvailability(bean);
								if(flag){
									bean.setGeneratedBy(genBy);
									saveFlag			=	util.save(bean);
								}
							}else{
								request.setAttribute("status","Failed to save");
							}
						}
					}
					if(saveFlag){
						request.setAttribute("status","Saved Successfully ");
					}else{
						request.setAttribute("status","Failed to save");
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
				log.error(e);
		}	
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward searchCostCompTOValAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<AssignCostComponentValuationClassTbl> list	=	new ArrayList<AssignCostComponentValuationClassTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCCTOValAssign(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(AssignCostComponentValuationClassTbl c : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(c.getAssignCostComponentValuationId()));
				row.add(new JsonPrimitive(c.getMasterValuationClassTbl().getValuationClassDesc()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByValuationGlAccountId().getGlAccountShortDesc()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByValuationGlAccountId().getGlAccountCode()));
				row.add(new JsonPrimitive(c.getMasterCostComponentTbl().getCostComponentDesc()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByCostComponentGlAccountId().getGlAccountShortDesc()));
				row.add(new JsonPrimitive(c.getMasterGlAccountTblByCostComponentGlAccountId().getGlAccountCode()));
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return AssignCostComponentValuationClassTbl object
	 * @throws Exception
	 */
	public ActionForward displayCostCompTOValAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			AssignCostComponentValuationClassTbl bean	=	(AssignCostComponentValuationClassTbl)form;
			bean										=	dao.displayCostCompTOValAssign(bean);
			request.setAttribute("formBean",bean);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward updateCostToValAssign(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		
		try{
			AssignCostComponentValuationClassTbl bean		=	(AssignCostComponentValuationClassTbl)form;	
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session=request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				boolean updateFlag				=	false;
				MasterCostComponentTbl cost		=	new MasterCostComponentTbl();
				MasterValuationClassTbl val		=	new MasterValuationClassTbl();
				MasterGlAccountTbl cgl			=	new MasterGlAccountTbl();
				MasterGlAccountTbl dgl			=	new MasterGlAccountTbl();
				if(request.getParameter("valuationClassId")!=null && !request.getParameter("valuationClassId").equals("")){
					val.setValuationClassId(Integer.parseInt(request.getParameter("valuationClassId")));
					bean.setMasterValuationClassTbl(val);
				}
				if(request.getParameter("valGlAcId")!=null && !request.getParameter("valGlAcId").equals("")){
					cgl.setGlAccountId(Long.parseLong(request.getParameter("valGlAcId")));
					bean.setMasterGlAccountTblByValuationGlAccountId(cgl);
				}
				if(request.getParameter("costCompId")!=null && !request.getParameter("costCompId").equals("")){
					cost.setCostComponentId(Integer.parseInt(request.getParameter("costCompId")));
					bean.setMasterCostComponentTbl(cost);
				}
				if(request.getParameter("costGlAcId")!=null && !request.getParameter("costGlAcId").equals("")){
					dgl.setGlAccountId(Long.parseLong(request.getParameter("costGlAcId")));
					bean.setMasterGlAccountTblByCostComponentGlAccountId(dgl);
				}
				if(request.getParameter("valuationClassId")!=null && !request.getParameter("valuationClassId").equals("") && 
					request.getParameter("valGlAcId")!=null && !request.getParameter("valGlAcId").equals("") &&
					request.getParameter("costCompId")!=null && !request.getParameter("costCompId").equals("") &&
					request.getParameter("costGlAcId")!=null && !request.getParameter("costGlAcId").equals("")){
					bean.setGeneratedBy(genBy);
					updateFlag			=	util.update(bean);
				}else{
					request.setAttribute("status","Failed to save");
				}
				if(updateFlag){
					request.setAttribute("status","Updated Successfully");
				}else{
					request.setAttribute("status","Failed to update");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}	
		return mapping.findForward("success");
	}
	
	/**
	 * To Reset the COst Component Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}
  }