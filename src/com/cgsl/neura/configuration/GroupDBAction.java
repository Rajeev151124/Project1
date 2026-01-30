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
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class GroupDBAction extends DispatchAction {
	GroupDAO dao       							=	new GroupDAO();
	Utility util 								= 	Utility.getInstance();
	org.apache.log4j.Logger log					=	Logger.getLogger(GroupDBAction.class);
	
	/**
     * @param Insert values into Group Table .
     * @return None.
     */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp					=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				MasterGroupTbl gvo              		=	(MasterGroupTbl)form;
				MasterCountryTbl   country            	=   new MasterCountryTbl();
				MasterStateTbl   	state             	=   new MasterStateTbl();
				MasterCurrencyTbl   currency            =   new MasterCurrencyTbl();
				MasterLanguageTbl  language             =   new MasterLanguageTbl();
				String countryId     					=   request.getParameter("countryId");	
				String stateId    	 					=   request.getParameter("stateId");	
				String currencyId     					=   request.getParameter("currencyId");	
				String languageId     					=   request.getParameter("languageId");	
				if(countryId != null && !countryId.equals("")) {
					country.setCountryId(Integer.parseInt(countryId));
					gvo.setMasterCountryTbl(country);
				}
				if(stateId != null && !stateId.equals("")) {
					state.setStateId(Integer.parseInt(stateId));
					gvo.setMasterStateTbl(state);
				}
				if(currencyId != null && !currencyId.equals("")) {
					currency.setCurrencyId(Integer.parseInt(currencyId));
					gvo.setMasterCurrencyTbl(currency);
				}
				if(languageId != null && !languageId.equals("")) {
					language.setLanguageId(Integer.parseInt(languageId));
					gvo.setMasterLanguageTbl(language);
				}
				gvo.setGroupCode(gvo.getGroupCode().toUpperCase());
				gvo.setGroupDesc(gvo.getGroupDesc().toUpperCase());
				boolean isGroupAvail					=	dao.checkGroupAvailability(gvo);
				if(!isGroupAvail) {
					boolean insert       				= 	util.save(gvo);
					if(insert) {
						request.setAttribute("status","Group created succesfully with Code : "+gvo.getGroupCode());
					}
				}else {
					request.setAttribute("status","Group Code/Description Already Exist");
					request.setAttribute("groupbean",gvo);
				}
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
     * @param Reset values into Group Table .
     * @return None.
     */
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		request.setAttribute("groupbean",null);
		request.setAttribute("list",null);
		return mapping.findForward("success");
	}
	
	/**
     * @param Search values into Group Table .
     * @return None.
     */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterGroupTbl> list			=	new ArrayList<MasterGroupTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchGroup(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 			= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterGroupTbl l : list) {
				JsonArray row 					= 	new JsonArray();
				row.add(new JsonPrimitive(l.getGroupId()));
				row.add(new JsonPrimitive(l.getGroupCode().toUpperCase()));
				row.add(new JsonPrimitive(l.getGroupDesc().toUpperCase()));
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 					= 	response.getWriter();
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
     * @param Display values into Group Table .
     * @return None.
     */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterGroupTbl gvo              		=	(MasterGroupTbl)form;
		gvo										=	dao.getGroupDetails(gvo);		
		request.setAttribute("groupbean", gvo);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	
	/**
     * @param Update values into Group Table .
     * @return None.
     */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		TokenProcessor tp					=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				MasterGroupTbl gvo              		=	(MasterGroupTbl)form;			
				ArrayList oldList						=	new ArrayList();
				ArrayList newList						=	new ArrayList();
				gvo.setGroupCode(gvo.getGroupCode().toUpperCase());
				gvo.setGroupDesc(gvo.getGroupDesc().toUpperCase());
				String documentID						=	gvo.getGroupCode();
				String countryId     					=   request.getParameter("countryId");	
				String stateId    	 					=   request.getParameter("stateId");	
				String currencyId     					=   request.getParameter("currencyId");	
				String languageId     					=   request.getParameter("languageId");		
				MasterCountryTbl   country            	=   new MasterCountryTbl();
				MasterStateTbl   state             		=   new MasterStateTbl();
				MasterCurrencyTbl   currency            =   new MasterCurrencyTbl();
				MasterLanguageTbl  language            	=   new MasterLanguageTbl();		
				if(countryId != null && !countryId.equals("")) {
					country.setCountryId(Integer.parseInt(countryId));
					gvo.setMasterCountryTbl(country);			
				}
				if(stateId != null && !stateId.equals("")) {
					state.setStateId(Integer.parseInt(stateId));
					gvo.setMasterStateTbl(state);			
				}
				if(currencyId != null && !currencyId.equals("")) {
					currency.setCurrencyId(Integer.parseInt(currencyId));
					gvo.setMasterCurrencyTbl(currency);			
				}
				if(languageId != null && !languageId.equals("")) {
					language.setLanguageId(Integer.parseInt(languageId));
					gvo.setMasterLanguageTbl(language);			
				}
				gvo.setGroupCode(gvo.getGroupCode().toUpperCase());
				gvo.setGroupDesc(gvo.getGroupDesc().toUpperCase());
				boolean isGroupAvail					=	dao.checkGroupAvailability(gvo);
				if(!isGroupAvail) {
					Object[] bean						=	dao.getGroupDetailsAudit(documentID);
					ClassMetadata hibernateMetadata		= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterGroupTbl.class);
					oldList 							= 	util.getValuesByTableName("MasterGroupTbl",bean,hibernateMetadata);		
					boolean isUpdate       				= 	util.update(gvo);
					if(isUpdate) {
						Object[] bean1					=	dao.getGroupDetailsAudit(documentID);
						newList 						= 	util.getValuesByTableName("MasterGroupTbl",bean1,hibernateMetadata);
						ArrayList updateList			=	new ArrayList();			
						int length						=	0;
						if(oldList.size()>=newList.size()) {
							length						=	oldList.size();
						}if(oldList.size()<newList.size()) {
							length						=	newList.size();
						}
						AuditHeaderConfigTbl  audit 	=  new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList		=	(ArrayList)oldList.get(j);
							ArrayList newtableList		=	(ArrayList)newList.get(j);
							for(int k=0;k<newtableList.size();k++) {					
							    audit.setDocumentId(documentID);
								UserProfilesTbl user	=	null;
								HttpSession userSession	=	request.getSession(false);
								if(userSession.getAttribute("LoginUser")!=null){
									user				=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
								}
								audit.setUserProfilesTbl(user);
								long serverTime 		= 	System.currentTimeMillis(); // Get current server time.
								Date resultdate 		= 	new Date(serverTime);
								audit.setGeneratedDate(resultdate);	
								if(oldtableList.get(4).equals(newtableList.get(4))) {						
									if(!oldtableList.get(k).equals(newtableList.get(k))) {							
										String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
										String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
										updateList.add(detailDesc);
									}
								}else {						
									String detailDesc	=	(oldtableList.get(k)).toString()+"#delete#";	 
									updateList.add(detailDesc);
								}
							}
						}					
						if(updateList.size()>0) {
							util.updateAudit(audit,updateList,request,"master_group_tbl");
						}						
						request.setAttribute("status","Group Updated succesfully with Code : "+gvo.getGroupCode());	
					}
				} else {
					request.setAttribute("status","Group Decsription Already Exist");
					request.setAttribute("groupbean",gvo);
					request.setAttribute("buttonText","update");
				}
			} else {
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}	
}