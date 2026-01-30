package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterPayerCategoryTbl;
import com.cgsl.neura.bean.MasterSchemeDetailsTbl;
import com.cgsl.neura.bean.MasterSchemeServicePackTbl;
import com.cgsl.neura.bean.MasterSchemeSpDtlsTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class SchemeServicePackageDBAction  extends DispatchAction {
	SchemeServicePackageDAO dao     				=   new SchemeServicePackageDAO();
	Utility	util									=	Utility.getInstance();
	org.apache.log4j.Logger log						=	Logger.getLogger(SchemeServicePackageDBAction.class);
	SimpleDateFormat 		formatter 				=	 new SimpleDateFormat(util.getDateFormat());
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSchemeServicePackTbl bean				=  	(MasterSchemeServicePackTbl) form;
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			boolean flag							=	false;
			if(tp.isTokenValid(request,true)) {
				boolean saveFlag 					=	false;
				MsCustomerSpTbl mst 				=	null;
				MasterPayerCategoryTbl payCat		=	null;
				MasterSchemeDetailsTbl scheme		=	null;
				if(request.getParameter("customerId") != null && !request.getParameter("customerId").equals("")) {
					mst 							=	new MsCustomerSpTbl();
					mst.setCustomerSpCode(request.getParameter("customerId"));
					bean.setMsCustomerSpTbl(mst);
				}
				if(request.getParameter("payerCategory") != null && !request.getParameter("payerCategory").equals("")) {
					payCat 							=	new MasterPayerCategoryTbl();
					payCat.setPayerCategoryId(Integer.parseInt(request.getParameter("payerCategory")));
					bean.setMasterPayerCategoryTbl(payCat);
				}
				if(request.getParameter("scheme") != null && !request.getParameter("scheme").equals("")) {
					scheme 			=	new MasterSchemeDetailsTbl();
					scheme.setSchemeDetailsId(Integer.parseInt(request.getParameter("scheme")));
					bean.setMasterSchemeDetailsTbl(scheme);
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				ArrayList<MasterSchemeServicePackTbl> plist	=  	dao.checkSchemeServicePackageDetails(bean);
				if(plist.size() == 0) {
					flag								=	util.save(bean);
				}else{
					request.setAttribute("status","Scheme Service Package Already Exist");
				}
				int totRows							=	0;
				if(request.getParameter("schemeServicePackLength")!=null && !request.getParameter("schemeServicePackLength").equals("")){
					totRows								=	Integer.parseInt(request.getParameter("schemeServicePackLength"));		
				}
				if(flag) {
					MasterSchemeSpDtlsTbl beanDetails	=	null;
					for(int i=1;i<=totRows;i++) {
						beanDetails	=	new MasterSchemeSpDtlsTbl();
						beanDetails.setMasterSchemeServicePackTbl(bean);
						MsMatServiceHeaderSpTbl service	=	null;
						if(request.getParameter("serviceId"+i) != null && !request.getParameter("serviceId"+i).equals("")) {
							service			=	new MsMatServiceHeaderSpTbl();
							service.setMaterialServiceSpId(request.getParameter("serviceId"+i));
							beanDetails.setMsMatServiceHeaderSpTbl(service);
						}
						if(request.getParameter("increment"+i) != null && !request.getParameter("increment"+i).equals("")) {
							beanDetails.setIncrementPer(Double.parseDouble(request.getParameter("increment"+i)));
						}
						
						if(request.getParameter("disc"+i) != null && !request.getParameter("disc"+i).equals("")) {
							beanDetails.setDiscountPer(Double.parseDouble(request.getParameter("disc"+i)));
						}
						
						saveFlag						=	util.save(beanDetails);
						
					}
				} 
				if(saveFlag){
					request.setAttribute("status","Scheme Service Package Done Successfully");
				}else {
					request.setAttribute("status","Failed To Create Scheme Service Package Details");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterSchemeSpDtlsTbl> list1		=	new ArrayList<MasterSchemeSpDtlsTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list1					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			for(MasterSchemeSpDtlsTbl l : list1) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getMasterSchemeServicePackTbl().getSchemeServicePackId()));
				if(l.getMasterSchemeServicePackTbl().getMasterSchemeSpDtlsTbls()!=null && l.getMasterSchemeServicePackTbl().getMasterSchemeDetailsTbl()!=null && l.getMasterSchemeServicePackTbl().getMasterSchemeDetailsTbl().getMasterSchemeTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterSchemeServicePackTbl().getMasterSchemeDetailsTbl().getMasterSchemeTbl().getSchemeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getMasterSchemeServicePackTbl().getMasterPayerCategoryTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterSchemeServicePackTbl().getMasterPayerCategoryTbl().getPayerCategoryDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getMasterSchemeServicePackTbl().getMsCustomerSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterSchemeServicePackTbl().getMsCustomerSpTbl().getName1()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsMatServiceHeaderSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterSchemeServicePackTbl().getValidityFrom()!= null && !l.getMasterSchemeServicePackTbl().getValidityFrom().equals("")) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getMasterSchemeServicePackTbl().getValidityFrom())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterSchemeServicePackTbl().getValidityTo()!= null && !l.getMasterSchemeServicePackTbl().getValidityTo().equals("")) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getMasterSchemeServicePackTbl().getValidityTo())));
				} else {
					row.add(new JsonPrimitive(""));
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
			//e.printStackTrace();
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	/**
	 * Display scheme details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterSchemeServicePackTbl bean		 =	new MasterSchemeServicePackTbl();
			ArrayList<MasterSchemeSpDtlsTbl> beanDetails =	null;
			String schemeServicePackId			 =	"";
			if(request.getParameter("schemeServicePackId")!=null && !request.getParameter("schemeServicePackId").equals("")){
				schemeServicePackId	=	request.getParameter("schemeServicePackId");
				bean			=	(MasterSchemeServicePackTbl)util.getObject("MasterSchemeServicePackTbl", "schemeServicePackId", schemeServicePackId, 0, 0);	
				beanDetails		=	util.tableDetails("MasterSchemeSpDtlsTbl", "masterSchemeServicePackTbl.schemeServicePackId",schemeServicePackId );
			}
			request.setAttribute("schemeBean",bean);
			request.setAttribute("schemeRtDetailsList",beanDetails);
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
	 * @return
	 * @throws Exception
	 */
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSchemeServicePackTbl bean			=  	(MasterSchemeServicePackTbl) form;
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean updateFlag 					=	false;
				MsCustomerSpTbl mst 				=	null;
				MasterPayerCategoryTbl payCat		=	null;
				MasterSchemeDetailsTbl scheme		=	null;
				if(request.getParameter("customerId") != null && !request.getParameter("customerId").equals("")) {
					mst 							=	new MsCustomerSpTbl();
					mst.setCustomerSpCode(request.getParameter("customerId"));
					bean.setMsCustomerSpTbl(mst);
				}
				if(request.getParameter("payerCategory") != null && !request.getParameter("payerCategory").equals("")) {
					payCat 							=	new MasterPayerCategoryTbl();
					payCat.setPayerCategoryId(Integer.parseInt(request.getParameter("payerCategory")));
					bean.setMasterPayerCategoryTbl(payCat);
				}
				if(request.getParameter("scheme") != null && !request.getParameter("scheme").equals("")) {
					scheme 			=	new MasterSchemeDetailsTbl();
					scheme.setSchemeDetailsId(Integer.parseInt(request.getParameter("scheme")));
					bean.setMasterSchemeDetailsTbl(scheme);
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				ArrayList<MasterSchemeServicePackTbl> plist	=  	dao.checkSchemeServicePackageDetails(bean);
				if(plist.size() == 0) {
					updateFlag									=	util.update(bean);
				}else{
					request.setAttribute("status","Scheme Service Package Already Exist");
				}
				int totRows							=	0;
				if(request.getParameter("schemeServicePackLength")!=null && !request.getParameter("schemeServicePackLength").equals("")){
					totRows								=	Integer.parseInt(request.getParameter("schemeServicePackLength"));		
				}
				boolean childFlag	=	false;
				if(updateFlag) {
					MasterSchemeSpDtlsTbl beanDetails	=	null;
					for(int i=1;i<=totRows;i++) {
						beanDetails	=	new MasterSchemeSpDtlsTbl();
						beanDetails.setMasterSchemeServicePackTbl(bean);
						MsMatServiceHeaderSpTbl service	=	null;
						if(request.getParameter("schemeSpDtlsId"+i) != null && !request.getParameter("schemeSpDtlsId"+i).equals("")) {
							beanDetails.setSchemeSpDtlsId(Integer.parseInt(request.getParameter("schemeSpDtlsId"+i)));
						}
						if(request.getParameter("serviceId"+i) != null && !request.getParameter("serviceId"+i).equals("")) {
							service			=	new MsMatServiceHeaderSpTbl();
							service.setMaterialServiceSpId(request.getParameter("serviceId"+i));
							beanDetails.setMsMatServiceHeaderSpTbl(service);
						}
						if(request.getParameter("increment"+i) != null && !request.getParameter("increment"+i).equals("")) {
							beanDetails.setIncrementPer(Double.parseDouble(request.getParameter("increment"+i)));
						}
					
						if(request.getParameter("disc"+i) != null && !request.getParameter("disc"+i).equals("")) {
							beanDetails.setDiscountPer(Double.parseDouble(request.getParameter("disc"+i)));
						}
						
						if(beanDetails.getSchemeSpDtlsId()!=null){
							childFlag						=	util.update(beanDetails);
						}else{
							childFlag						=	util.save(beanDetails);
						}
						
					}
				}
				if(childFlag){     
					request.setAttribute("status","Scheme Service Package Updated Successfully");
				}else {
					request.setAttribute("status","Failed To Update Scheme Service Package Details");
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
}