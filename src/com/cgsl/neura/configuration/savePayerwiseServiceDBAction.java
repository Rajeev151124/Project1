package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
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

import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MsCustAcctGrpSpTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PayerWiseServicesTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class savePayerwiseServiceDBAction extends DispatchAction {
	
	Utility util 							= 	Utility.getInstance();
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	org.apache.log4j.Logger log	            =	Logger.getLogger(savePayerwiseServiceDBAction.class);
	int totRows								=	0;
	int qtyRows								=	0;
	PayerWiseServiceDAO dao           	    =   new PayerWiseServiceDAO();
	
	public ActionForward savePayerWiseAlias(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
	try{
		HttpSession session							=	request.getSession(false);
		PayerWiseServicesTbl pwsdbean =  new PayerWiseServicesTbl();
		MsCustAcctGrpSpTbl mcgt		  = null;
		MsCustomerSpTbl mcst          = null;
		MasterBillHeadsTbl mbht       = null;
		MsMatServiceHeaderSpTbl msht  = null;
		String genBy								=	"";
		long serverTime 							=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 					=	new java.util.Date(serverTime);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		genBy					=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null){
			genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		boolean saveflag=false;
	if(request.getParameter("customerGroup1")!=null && !request.getParameter("customerGroup1").equals("")) {
		mcgt	=new MsCustAcctGrpSpTbl();
		mcgt.setCustAcctGrpSpCode(request.getParameter("customerGroup1"));
	}
	pwsdbean.setMsCustAcctGrpSpTbl(mcgt);
	if(request.getParameter("payerplan1")!=null && !request.getParameter("payerplan1").equals("")) {
		mcst=new  MsCustomerSpTbl();
		mcst.setCustomerSpCode(request.getParameter("payerplan1"));
		pwsdbean.setMsCustomerSpTbl(mcst);
	}
	pwsdbean.setMsCustomerSpTbl(mcst);
	
	if(request.getParameter("payerWiseServiceAliasLength")!=null && !request.getParameter("payerWiseServiceAliasLength").equals("")) {
		totRows					=	Integer.parseInt(request.getParameter("payerWiseServiceAliasLength"));
	}
	for(int i=1;i<=totRows;i++) {
		
	if(request.getParameter("billhead"+i)!=null && !request.getParameter("billhead"+i).equals("")) {
		mbht= new MasterBillHeadsTbl();
		mbht.setBillHeadsId(Long.parseLong(request.getParameter("billhead"+i)));
		pwsdbean.setMasterBillHeadsTbl(mbht);
	}
	if(request.getParameter("procedureId"+i)!=null && !request.getParameter("procedureId"+i).equals("")) {
		msht= new MsMatServiceHeaderSpTbl();
		msht.setMaterialServiceSpId(request.getParameter("procedureId"+i));
	}
	pwsdbean.setMsMatServiceHeaderSpTbl(msht);
	if(request.getParameter("remark"+i)!=null && !request.getParameter("remark"+i).equals("")) {
		pwsdbean.setServiceAliasCode(request.getParameter("remark"+i));
	}
	
	if(request.getParameter("remark1"+i)!=null && !request.getParameter("remark1"+i).equals("")) {
		pwsdbean.setServiceAliasName(request.getParameter("remark1"+i));
	}
	
	if(request.getParameter("description"+i) != null && request.getParameter("description"+i).equalsIgnoreCase("on")) {
		pwsdbean.setActiveFlag("1");
	}else{
		pwsdbean.setActiveFlag("0");
	}
	
	pwsdbean.setGeneratedBy(genBy);
	pwsdbean.setGeneratedDate(resultdate);
	pwsdbean.setServiceAliasName(pwsdbean.getServiceAliasName());
	pwsdbean.setServiceAliasCode(pwsdbean.getServiceAliasCode());
	saveflag       	= 	util.save(pwsdbean);
}
	
	
	if(saveflag) {
		request.setAttribute("status","payerwise save alias name change sucessfully with id: "+pwsdbean.getPayerWiseServicesId());
	}else{
		request.setAttribute("status","Failed To save alias name");
	}
	
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("failure");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<PayerWiseServicesTbl> list		=	new ArrayList<PayerWiseServicesTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(PayerWiseServicesTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.getMasterBillHeadsTbl()!=null && l.getMasterBillHeadsTbl().getBillHeadsId()!=null){
				row.add(new JsonPrimitive(l.getMasterBillHeadsTbl().getBillHeadsId()));
				}
				if(l.getMasterBillHeadsTbl()!=null && l.getMasterBillHeadsTbl().getBillHeadsDesc()!=null)
				{
				row.add(new JsonPrimitive(l.getMasterBillHeadsTbl().getBillHeadsDesc().toUpperCase()));
				}
				if(l.getMsMatServiceHeaderSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}
				if(l.getMsMatServiceHeaderSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}
				if(l.getServiceAliasCode()!=null){
					row.add(new JsonPrimitive(l.getServiceAliasCode()));
				}
				if(l.getServiceAliasName()!=null){
				row.add(new JsonPrimitive(l.getServiceAliasName()));
				}
				if(l.getMsCustomerSpTbl()!=null &&l.getMsCustomerSpTbl().getName1()!=null){
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getName1()));	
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String billHeadsId								=	 request.getParameter("billHeadsId");
		String billHeadsService								=	 request.getParameter("billHeadsService");
		String serviceCodeId								=	 request.getParameter("serviceCodeId");
		String serviceNameId								=	 request.getParameter("serviceNameId");
		String AliasserviceCode								=	 request.getParameter("AliasserviceCode");
		String AliasserviceName								=	 request.getParameter("AliasserviceName");
		
		if(billHeadsId != null && !billHeadsId.equals("") && billHeadsService != null && !billHeadsService.equals("")  && serviceCodeId != null && !serviceCodeId.equals("")   && serviceNameId != null && !serviceNameId.equals("") && AliasserviceCode != null && !AliasserviceCode.equals("") && AliasserviceName != null && !AliasserviceName.equals("") ) {
			ArrayList<PayerWiseServicesTbl> list			=	dao.display(billHeadsId,billHeadsService,serviceCodeId,serviceNameId,AliasserviceCode,AliasserviceName);
			Iterator<PayerWiseServicesTbl> it				=	list.iterator();
			while(it.hasNext()) {
				PayerWiseServicesTbl vo						=	(PayerWiseServicesTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	public ActionForward updatePayerWiseAlias(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
	try{
		HttpSession session							=	request.getSession(false);
		PayerWiseServicesTbl pwsdbean =  null;
		MsCustAcctGrpSpTbl mcgt		  = null;
		MsCustomerSpTbl mcst          = null;
		MasterBillHeadsTbl mbht       = null;
		MsMatServiceHeaderSpTbl msht  = null;
		String genBy								=	"";
		long serverTime 							=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 					=	new java.util.Date(serverTime);
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		genBy					=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null){
			genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		boolean saveflag=false;
		if(request.getParameter("payerWiseServiceAliasLength")!=null && !request.getParameter("payerWiseServiceAliasLength").equals("")) {
			totRows					=	Integer.parseInt(request.getParameter("payerWiseServiceAliasLength"));
		}
		for(int i=1;i<=totRows;i++) {
			pwsdbean = new PayerWiseServicesTbl();
			if(request.getParameter("payerservicesId"+i)!=null && !request.getParameter("payerservicesId"+i).equals("")) {
				pwsdbean.setPayerWiseServicesId(Integer.parseInt(request.getParameter("payerservicesId"+i)));
				pwsdbean.setUpdatedBy(genBy);
				pwsdbean.setUpdatedDate(resultdate);
			}else{
				pwsdbean.setGeneratedBy(genBy);
				pwsdbean.setGeneratedDate(resultdate);
			}
			if(request.getParameter("customerGroupHidden")!=null && !request.getParameter("customerGroupHidden").equals("")) {
				mcgt	= new MsCustAcctGrpSpTbl();
				mcgt.setCustAcctGrpSpCode(request.getParameter("customerGroupHidden"));
			}
			pwsdbean.setMsCustAcctGrpSpTbl(mcgt);
			if(request.getParameter("payerplanHidden")!=null && !request.getParameter("payerplanHidden").equals("")) {
				mcst=new  MsCustomerSpTbl();
				mcst.setCustomerSpCode(request.getParameter("payerplanHidden"));
			}
			pwsdbean.setMsCustomerSpTbl(mcst);
			if(request.getParameter("billhead"+i)!=null && !request.getParameter("billhead"+i).equals("")) {
				mbht= new MasterBillHeadsTbl();
				mbht.setBillHeadsId(Long.parseLong(request.getParameter("billhead"+i)));
			}
			pwsdbean.setMasterBillHeadsTbl(mbht);
			if(request.getParameter("procedureId"+i)!=null && !request.getParameter("procedureId"+i).equals("")) {
				msht= new MsMatServiceHeaderSpTbl();
				msht.setMaterialServiceSpId(request.getParameter("procedureId"+i));
			}
			pwsdbean.setMsMatServiceHeaderSpTbl(msht);
			if(request.getParameter("remark"+i)!=null && !request.getParameter("remark"+i).equals("")) {
				pwsdbean.setServiceAliasCode(request.getParameter("remark"+i));
			}
			
			if(request.getParameter("remark1"+i)!=null && !request.getParameter("remark1"+i).equals("")) {
				pwsdbean.setServiceAliasName(request.getParameter("remark1"+i));
			}
			if(request.getParameter("description"+i) != null && request.getParameter("description"+i).equalsIgnoreCase("on")) {
				pwsdbean.setActiveFlag("1");
			}else{
				pwsdbean.setActiveFlag("0");
			}
			saveflag       	= 	util.update(pwsdbean);
		}
		
		
		if(saveflag) {
			request.setAttribute("status","payerwise Service alias update sucessfully with id: "+pwsdbean.getPayerWiseServicesId());
		}else{
			request.setAttribute("status","Failed To update  alias name");
		}
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("failure");
	}
		
}
	
