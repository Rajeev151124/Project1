package com.cgsl.neura.master;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MsCustAcctGrpSpTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"rawtypes", "unchecked"})
public class CustomerMasterDBAction extends DispatchAction {	
	CustomerMasterDAO dao     				=   new CustomerMasterDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(CustomerMasterDBAction.class);

	/**
	 * To create Customer Master
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */

	public ActionForward createCustomerMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MsCustomerSpTbl bean				=  	(MsCustomerSpTbl) form;
			MsCustAcctGrpSpTbl mcg			=	null;
			if(request.getParameter("customerGroup") != null && request.getParameter("customerGroup") != "") {
				mcg = new MsCustAcctGrpSpTbl();
				mcg.setCustAcctGrpSpCode(request.getParameter("customerGroup"));
			}
			bean.setMsCustAcctGrpSpTbl(mcg);
			if(request.getParameter("name1") != null && request.getParameter("name1") != "") {
				bean.setName2(request.getParameter("name1"));
			}
			MasterCountryTbl mct				= 	null;
			if(request.getParameter("country") != null && request.getParameter("country") != "") {
				mct = new MasterCountryTbl();
				mct.setCountryId(Integer.parseInt(request.getParameter("country")));
			}
			bean.setMasterCountryTbl(mct);
			MasterStateTbl mst					=	null;
			if(request.getParameter("state") != null && request.getParameter("state") != "") {
				mst					=	new MasterStateTbl();
				mst.setStateId(Integer.parseInt(request.getParameter("state")));
			}
			bean.setMasterStateTbl(mst);
			ArrayList<MsCustomerSpTbl> list	=  	dao.checkAvailableCustomer(bean);
			if(list.size() == 0) {
				bean.setCustomerSpCode(bean.getCustomerSpCode().toUpperCase());
				bean.setName1(bean.getName1().toUpperCase());
				bean.setName2(bean.getName2().toUpperCase());
				boolean saveFlag				=	util.save(bean);
				if(saveFlag) {
					request.setAttribute("status","Customer Created Successfully with Id : "+bean.getCustomerSpCode());
					return mapping.findForward("success");
				}
			}else {
				request.setAttribute("status","Customer Code/Description Already Exist");
				request.setAttribute("formBean",bean);
				request.setAttribute("exist","exist");
			}	
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("failure");
	}
	
	public ActionForward searchCustomerMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MsCustomerSpTbl> list	=	new ArrayList<MsCustomerSpTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchCM(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
					}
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
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	/**
	 * To Search Customer Master.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	
	public ActionForward displayCustomerMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String customerSpCode					=	 request.getParameter("customerSpCode");
		if(customerSpCode != null && customerSpCode != "") {
			ArrayList<MsCustomerSpTbl> list	=	dao.displayMsCustomerMaster(customerSpCode);
			Iterator<MsCustomerSpTbl> it	=	list.iterator();
			while(it.hasNext()) {
				MsCustomerSpTbl vo		=	(MsCustomerSpTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	/**
	 * To Update the Customer Master.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	
	public ActionForward updateCustomerMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MsCustomerSpTbl bean				=	(MsCustomerSpTbl) form;
			ArrayList<MsCustomerSpTbl> list	=	new ArrayList<MsCustomerSpTbl>();
			bean.setCustomerSpCode(request.getParameter("customerSpCode"));
			MsCustAcctGrpSpTbl mcg			=	null;
			if(request.getParameter("customerGroup") != null && request.getParameter("customerGroup") != "") {
				mcg			=	new MsCustAcctGrpSpTbl();
				mcg.setCustAcctGrpSpCode(request.getParameter("customerGroup"));
			}
			bean.setMsCustAcctGrpSpTbl(mcg);
			if(request.getParameter("name1") != null && request.getParameter("name1") != "") {
				bean.setName2(request.getParameter("name1"));
			}
			MasterCountryTbl mct				= 	null;
			if(request.getParameter("country") != null && request.getParameter("country") != "") {
				mct				= 	new MasterCountryTbl();
				mct.setCountryId(Integer.parseInt(request.getParameter("country")));
			}
			bean.setMasterCountryTbl(mct);
			MasterStateTbl mst					=	null;
			if(request.getParameter("state") != null && request.getParameter("state") != "") {
				mst					=	new MasterStateTbl();
				mst.setStateId(Integer.parseInt(request.getParameter("state")));
			}
			bean.setMasterStateTbl(mst);
			String name = util.getSingleColumnFromTblWithTwoConditions("name1", "MsCustomerSpTbl", "customerSpCode", bean.getCustomerSpCode(), "", "");
			if(name.equals(bean.getName1())){
			}else{
				list	=  	dao.checkAvailableCustomerUpdate(bean);
			}
			bean.setCustomerSpCode(bean.getCustomerSpCode().toUpperCase());
			bean.setName1(bean.getName1().toUpperCase());
			bean.setName2(bean.getName2().toUpperCase());
			
				if(list.size()==0){
				    boolean isUpdate       			= 	util.update(bean);
				    if(isUpdate) {
				    	
						request.setAttribute("status","Customer Updated succesfully with Id : "+bean.getCustomerSpCode());	
					}
				}else{
					request.setAttribute("status","Customer Description Already Exist");
					request.setAttribute("formBean",bean);
					request.setAttribute("buttonText","update");
					return mapping.findForward("failure");
				}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("failure");
	}
	/**
	 * To Reset the Customer Master Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		return mapping.findForward("success");
	}
}