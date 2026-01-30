package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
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
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterInsuranceCompanyTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked",	"rawtypes"})
public class InsuranceCompanyDBAction extends DispatchAction {
	InsuranceCompanyDAO rdao= new InsuranceCompanyDAO();
	Utility util= Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(InsuranceCompanyDBAction.class);
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		MasterInsuranceCompanyTbl bean			=			(MasterInsuranceCompanyTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			boolean flag								=			rdao.getSaveValidation(bean);
			if(flag==false){ 		  
				request.setAttribute("InsuranceCompanyStatus","This Insurance Company Code Record already exist");							
				return mapping.findForward("success");			    	    
			}else{	
				util.save(bean);
				request.setAttribute("InsuranceCompanyStatus","Insurance Company Code created successfully "+ bean.getInsuranceCompanyCode());					
				return mapping.findForward("success");
			}	
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
			}
		}
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		request.setAttribute("InsuranceCompanyFormBean",null);
		request.setAttribute("InsuranceCompanyFormBean",null);
		return mapping.findForward("success");
		}
		
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterInsuranceCompanyTbl bean			=	(MasterInsuranceCompanyTbl)form;
		String insuranceCompanyId	=	request.getParameter("insuranceCompanyId");
		ArrayList arrayList =util.tableDetails("MasterInsuranceCompanyTbl", "insuranceCompanyId",insuranceCompanyId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(MasterInsuranceCompanyTbl)it.next();
		}
		request.setAttribute("InsuranceCompanyFormBean", bean);
		request.setAttribute("buttonText",new String("update"));							
		return mapping.findForward("display");
	}
		
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterInsuranceCompanyTbl> insurancecompanyList		=	new ArrayList<MasterInsuranceCompanyTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	rdao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		insurancecompanyList	=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			
			for(MasterInsuranceCompanyTbl c : insurancecompanyList){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getInsuranceCompanyId()));
				if(c.getInsuranceCompanyCode()!=null ){
					row.add(new JsonPrimitive(c.getInsuranceCompanyCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getInsuranceCompanyType()!=null ){
					row.add(new JsonPrimitive(c.getInsuranceCompanyType()));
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
		
		MasterInsuranceCompanyTbl insurancecompanybean				=	(MasterInsuranceCompanyTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String insuranceCompanyId					=	request.getParameter("insuranceCompanyId");
			insurancecompanybean.setInsuranceCompanyId(Integer.parseInt(insuranceCompanyId));
			String document_ID                      =   insurancecompanybean.getInsuranceCompanyCode();	  
			Object[] bean							=	rdao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterInsuranceCompanyTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterInsuranceCompanyTbl",bean,hibernateMetadata);			
			boolean isUpdate 						=	util.update(insurancecompanybean);
			if(isUpdate) {
				Object[] bean1						=	rdao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterInsuranceCompanyTbl",bean1,hibernateMetadata);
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
						HttpSession userSession		=	request.getSession(false);
						if(userSession.getAttribute("LoginUser")!=null){
							user					=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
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
					util.updateAudit(audit,updateList,request,"master_insurance_company_tbl");
				}
				request.setAttribute("InsuranceCompanyStatus","Insurance Company Updated successfully with Code : "+ insurancecompanybean.getInsuranceCompanyCode());
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");		
	}		
}
	