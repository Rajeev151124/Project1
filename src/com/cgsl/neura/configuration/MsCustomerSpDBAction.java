package com.cgsl.neura.configuration;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterPayerInsuranceTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;


public class MsCustomerSpDBAction extends DispatchAction {	
	Utility	util				=	new Utility();
	SimpleDateFormat sdf	    =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	MsCustomerSpDAO dao      =   new MsCustomerSpDAO();
	org.apache.log4j.Logger log	=	Logger.getLogger(MsCustomerSpDBAction.class);
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try {
			boolean saveFlag 					=	false;
			MasterPayerInsuranceTbl bean 				= new MasterPayerInsuranceTbl();
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				
				if(request.getParameter("payerInsuranceCode")!=null && !request.getParameter("payerInsuranceCode").equals("")){
					bean.setPayerInsuranceCode(request.getParameter("payerInsuranceCode").toUpperCase());
					}
				else{
					bean.setPayerInsuranceCode("");
				}
				if(request.getParameter("payerInsuranceDesc")!=null && !request.getParameter("payerInsuranceDesc").equals("")){
					bean.setPayerInsuranceDesc(request.getParameter("payerInsuranceDesc").toUpperCase());
					}
				else{
					bean.setPayerInsuranceDesc("");
				}
				
				if(request.getParameter("companyName")!=null && !request.getParameter("companyName").equals("")){
					bean.setaddress(request.getParameter("companyName").toUpperCase());
					}
				else{
					bean.setaddress("");
				}
				
				boolean checkFlag = true;
				if (checkFlag) {
					saveFlag			 =	dao.save(bean);
					if(saveFlag) {    
						request.setAttribute("status","MS Customer Created Successfully");
					} else {
						request.setAttribute("status","MS Customer Details Already Exist");
					}
				}else{
					if(checkFlag==false){
						request.setAttribute("status","MS Customer Details Already Exist");
					}
					else{
						request.setAttribute("status","Failed To Create MS Customer Details");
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
	@SuppressWarnings("unchecked")
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterPayerInsuranceTbl> list			=	new ArrayList<MasterPayerInsuranceTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCustomer(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
	
		try {
			JsonObject jsonResponse 			= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterPayerInsuranceTbl l : list) {
				JsonArray row 					= 	new JsonArray();
				if(l.getPayerInsuranceCode()!=null){
				row.add(new JsonPrimitive(l.getPayerInsuranceCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPayerInsuranceDesc()!=null){
				row.add(new JsonPrimitive(l.getPayerInsuranceDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getaddress()!=null){
				row.add(new JsonPrimitive(l.getaddress().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));	
				}
				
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
     * @param Display values into MasterPayerInsuranceTbl .
     * @return None.
     */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterPayerInsuranceTbl cvo              		=	(MasterPayerInsuranceTbl)form;
		cvo										=	dao.getMsCustomerDetails(cvo);		
		request.setAttribute("msCustomerSpBean", cvo);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	
	/**
     * @param Update values into Group Table .
     * @return None.
     */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try{
			
			boolean isUpdate = false;
			MasterPayerInsuranceTbl bean =	(MasterPayerInsuranceTbl)util.getObject("MasterPayerInsuranceTbl", "payerInsuranceCode", request.getParameter("payerInsuranceCode").toString(), 0, 0l);
				if(bean!=null){
					if(request.getParameter("payerInsuranceDesc")!=null && !request.getParameter("payerInsuranceDesc").equals("")){
						bean.setPayerInsuranceDesc(request.getParameter("payerInsuranceDesc").toUpperCase());
						}
					else{
						bean.setPayerInsuranceDesc("");
					}
					if(request.getParameter("companyName")!=null && !request.getParameter("companyName").equals("")){
						bean.setaddress(request.getParameter("companyName").toUpperCase());
						}
					else{
						bean.setaddress("");
					}
					bean.setPayerInsuranceCode(bean.getPayerInsuranceCode().toUpperCase());
					
					 isUpdate       				= 	util.update(bean);
				}
					if(isUpdate) {
						request.setAttribute("status","MS Customer Updated succesfully with Code : "+bean.getPayerInsuranceCode());	
						 request.setAttribute("buttonText","update");
					} else {
						request.setAttribute("status","MS Customer Updated Failed ");
					} 
					return mapping.findForward("failure");
		
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}	
}