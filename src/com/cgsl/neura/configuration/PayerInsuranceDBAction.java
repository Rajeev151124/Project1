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
import com.cgsl.neura.bean.MasterPayerInsuranceTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author anil.kumar
 *
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class PayerInsuranceDBAction extends DispatchAction {
	org.apache.log4j.Logger log		=	Logger.getLogger(PayerInsuranceDBAction.class);
	PayerInsuranceDAO dao			= 	new PayerInsuranceDAO();
	Utility util					= 	Utility.getInstance();
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return String
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		MasterPayerInsuranceTbl bean			=			(MasterPayerInsuranceTbl)form;
		bean.setPayerInsuranceCode(bean.getPayerInsuranceCode().toUpperCase());
		bean.setPayerInsuranceDesc(bean.getPayerInsuranceDesc().toUpperCase());
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			boolean flag								=			dao.getSaveValidation(bean);
			if(flag==false){ 		  
				request.setAttribute("status","This Insurance Company Code Record already exist");							
				return mapping.findForward("success");			    	    
			}else{	
				util.save(bean);
				request.setAttribute("status","Insurance Company Code created successfully "+ bean.getPayerInsuranceCode());					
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
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		request.setAttribute("InsuranceCompanyFormBean",null);
		request.setAttribute("InsuranceCompanyFormBean",null);
		return mapping.findForward("success");
	}
		
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterPayerInsuranceTbl bean			=	(MasterPayerInsuranceTbl)form;
		String payerInsuranceCode							=	request.getParameter("payerInsuranceCode");
		ArrayList arrayList =util.tableDetails("MasterPayerInsuranceTbl", "payerInsuranceCode",payerInsuranceCode );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(MasterPayerInsuranceTbl)it.next();
		}
		request.setAttribute("InsuranceCompanyFormBean", bean);
		request.setAttribute("buttonText",new String("update"));							
		return mapping.findForward("display");
	}
		
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterPayerInsuranceTbl> insurancecompanyList		=	new ArrayList<MasterPayerInsuranceTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterPayerInsuranceTbl c : insurancecompanyList){
				JsonArray row = new JsonArray();
				if(c.getPayerInsuranceCode()!=null ){
					row.add(new JsonPrimitive(c.getPayerInsuranceCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getPayerInsuranceDesc()!=null ){
					row.add(new JsonPrimitive(c.getPayerInsuranceDesc()));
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {	
		
		MasterPayerInsuranceTbl insurancecompanybean				=	(MasterPayerInsuranceTbl)form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String insuranceCompanyId					=	request.getParameter("payerInsuranceCode");
			insurancecompanybean.setPayerInsuranceCode(insuranceCompanyId);
			String document_ID                      =   insurancecompanybean.getPayerInsuranceCode();	  
			Object[] bean							=	dao.getMasterRSCTblDetailsAudit(document_ID);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterPayerInsuranceTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterPayerInsuranceTbl",bean,hibernateMetadata);			
			boolean isUpdate 						=	util.update(insurancecompanybean);
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterRSCTblDetailsAudit(document_ID);
				newList 							= 	util.getValuesByTableName("MasterPayerInsuranceTbl",bean1,hibernateMetadata);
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
				request.setAttribute("status","Insurance Company Updated successfully with Code : "+ insurancecompanybean.getPayerInsuranceCode());
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");		
	}		
}
	