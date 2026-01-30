package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterPayerCategoryTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class PayerCategoryDBAction extends DispatchAction{

	PayerCategoryDAO rdao= new PayerCategoryDAO();
	Utility util= Utility.getInstance();
public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	
	MasterPayerCategoryTbl bean			=	(MasterPayerCategoryTbl)form;
	TokenProcessor tp					=	TokenProcessor.getInstance();
	if(tp.isTokenValid(request,true)) {
		boolean flag								=			rdao.getSaveValidation(bean);
		if(flag==false){   
			request.setAttribute("PayerCategoryStatus","This Payer Category Code Record already exist");						
			return mapping.findForward("success");		    	    
		}else{
			util.save(bean);
			request.setAttribute("PayerCategoryStatus","Payer Category Code created successfully "+ bean.getPayerCategoryCode());		
			return mapping.findForward("success");
		}
	}else{
		request.setAttribute("status","resubmit");
		return mapping.findForward("reSubmit");
	}
 }
public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	
	request.setAttribute("PayerCategoryFormBean",null);
	request.setAttribute("PayerCategoryFormBean",null);
	return mapping.findForward("success");
}

public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	
	MasterPayerCategoryTbl bean			=	(MasterPayerCategoryTbl)form;
	String payerCategoryId							=	request.getParameter("payerCategoryId");
	ArrayList arrayList =util.tableDetails("MasterPayerCategoryTbl", "payerCategoryId",payerCategoryId );
	Iterator it				=	arrayList.iterator();
	while(it.hasNext()) {
		bean				=	(MasterPayerCategoryTbl)it.next();
	}
	request.setAttribute("PayerCategoryFormBean", bean);
	request.setAttribute("buttonText",new String("update"));						
	return mapping.findForward("display");
}

public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	
	Collection<MasterPayerCategoryTbl> payercategoryList		=	new ArrayList<MasterPayerCategoryTbl>();
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	rdao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
	payercategoryList			=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			
			for(MasterPayerCategoryTbl c : payercategoryList){
				JsonArray row = new JsonArray();
					row.add(new JsonPrimitive(c.getPayerCategoryId()));
				if(c.getPayerCategoryCode()!=null ){
					row.add(new JsonPrimitive(c.getPayerCategoryCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getPayerCategoryDesc()!=null ){
					row.add(new JsonPrimitive(c.getPayerCategoryDesc()));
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
	
	MasterPayerCategoryTbl payercategorybean				=	(MasterPayerCategoryTbl)form;
	TokenProcessor tp		=	TokenProcessor.getInstance();
	if(tp.isTokenValid(request,true)) {
		ArrayList oldList						=	new ArrayList();
		ArrayList newList						=	new ArrayList();
		String payerCategoryId					=	request.getParameter("payerCategoryId");
		payercategorybean.setPayerCategoryId(Integer.parseInt(payerCategoryId));
		String document_ID                      =   payercategorybean.getPayerCategoryCode();  
		Object[] bean							=	rdao.getMasterRSCTblDetailsAudit(document_ID);
		ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterPayerCategoryTbl.class);
		oldList 								= 	util.getValuesByTableName("MasterPayerCategoryTbl",bean,hibernateMetadata);	
		boolean isUpdate 						=	util.update(payercategorybean);
		if(isUpdate) {
			Object[] bean1						=	rdao.getMasterRSCTblDetailsAudit(document_ID);
			newList 							= 	util.getValuesByTableName("MasterPayerCategoryTbl",bean1,hibernateMetadata);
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
				util.updateAudit(audit,updateList,request,"master_payer_category_tbl");
			}
			request.setAttribute("PayerCategoryStatus","Payer Category Codes Updated successfully with Code : "+ payercategorybean.getPayerCategoryCode());
		}
	}else{
		request.setAttribute("status","resubmit");
		return mapping.findForward("reSubmit");
	}
	return mapping.findForward("success");
}	

}
