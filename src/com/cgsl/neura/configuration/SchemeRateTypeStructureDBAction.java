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

import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterPayerCategoryTbl;
import com.cgsl.neura.bean.MasterSchemeDetailsTbl;
import com.cgsl.neura.bean.MasterSchemeStrucBillsTbl;
import com.cgsl.neura.bean.MasterSchemeStructureTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class SchemeRateTypeStructureDBAction  extends DispatchAction {
	
	SchemeRateTypeStructureDAO dao     		=   new SchemeRateTypeStructureDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(SchemeRateTypeStructureDBAction.class);
	SimpleDateFormat 		formatter 		=	new SimpleDateFormat(util.getDateFormat());
	
	public ActionForward saveSchemeRateTypeStructure(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSchemeStructureTbl bean				=  	(MasterSchemeStructureTbl) form;
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			int beanId								=	0;
			if(tp.isTokenValid(request,true)) {
				MasterSchemeDetailsTbl mst 			=	null;
				MasterPayerCategoryTbl	mpc			=	null;
				MsCustomerSpTbl mct				=	null;
				if(request.getParameter("schemeDetailsId") != null && !request.getParameter("schemeDetailsId").equals("")) {
					mst 			=	new MasterSchemeDetailsTbl();
					mst.setSchemeDetailsId(Integer.parseInt(request.getParameter("schemeDetailsId")));
					bean.setMasterSchemeDetailsTbl(mst);
				}
				if(request.getParameter("payerCategoryId") != null && !request.getParameter("payerCategoryId").equals("")) {
					mpc				=	new MasterPayerCategoryTbl();
					mpc.setPayerCategoryId(Integer.parseInt(request.getParameter("payerCategoryId")));
					bean.setMasterPayerCategoryTbl(mpc);
					bean.setMsCustomerSpTbl(null);
				}
				if(request.getParameter("payerId") != null && !request.getParameter("payerId").equals("")) {
					mct	=	new MsCustomerSpTbl();
					mct.setCustomerSpCode(request.getParameter("payerId"));
					bean.setMsCustomerSpTbl(mct);
					bean.setMasterPayerCategoryTbl(null);
				}
				
				if(request.getParameter("lowerLimit") != null && !request.getParameter("lowerLimit").equals("")) {
					bean.setLowerLimit(Double.parseDouble(request.getParameter("lowerLimit")));
				}
				if(request.getParameter("upperLimit") != null && !request.getParameter("upperLimit").equals("")) {
					bean.setUpperLimit(Double.parseDouble(request.getParameter("upperLimit")));
				}
				if(request.getParameter("point") != null && !request.getParameter("point").equals("")) {
					bean.setPoint(Double.parseDouble(request.getParameter("point")));
				}
				if(request.getParameter("discPerc") != null && !request.getParameter("discPerc").equals("")) {
					bean.setDiscPer(Integer.parseInt(request.getParameter("discPerc")));
				}
				
				if(request.getParameter("serviceCharges") != null && !request.getParameter("serviceCharges").equals("")) {
					bean.setServiceCharge(Double.parseDouble(request.getParameter("serviceCharges")));
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				
				ArrayList<MasterSchemeStructureTbl> plist	=  	dao.checkAvailableSchemeStructureDetails(bean);
				if(plist.size() == 0) {
					beanId									=	util.saveForID(bean);
					bean.setSchemeStructureId(beanId);
				}else{
					request.setAttribute("status","Scheme Rate Type Structure Already Exist");
				}
				int totRows							=	0;
				if(request.getParameter("schemeRateTypeStructureTblLength")!=null && !request.getParameter("schemeRateTypeStructureTblLength").equals("")){
					totRows								=	Integer.parseInt(request.getParameter("schemeRateTypeStructureTblLength"));
				}
				if(beanId!=0) {
					request.setAttribute("status","Scheme Rate Type Structure Done Successfully");
					MasterSchemeStrucBillsTbl beanDetails	= null;
					
					for(int i=1;i<=totRows;i++) {
						beanDetails					=	new MasterSchemeStrucBillsTbl();
						MasterBillHeadsTbl mbht		=	null;
						MasterDepartmentTbl mdt		=	null;
						beanDetails.setMasterSchemeStructureTbl(bean);
						if(request.getParameter("billHeadsId"+i) != null && !request.getParameter("billHeadsId"+i).equals("")) {
							mbht			=	new MasterBillHeadsTbl();
							
							mbht.setBillHeadsCode(request.getParameter("billHeadsId"+i));
							beanDetails.setMasterBillHeadsTbl(mbht);
						}
						if(request.getParameter("deptId"+i) != null && !request.getParameter("deptId"+i).equals("")) {
							mdt			=	new MasterDepartmentTbl();
							
							mdt.setDeptId(Integer.parseInt(request.getParameter("deptId"+i)));
							beanDetails.setMasterDepartmentTbl(mdt);
						}	
						if(request.getParameter("increment"+i) != null && !request.getParameter("increment"+i).equals("")) {
							beanDetails.setIncrementPer(Double.parseDouble(request.getParameter("increment"+i)));
						}
						if(request.getParameter("disc"+i) != null && !request.getParameter("disc"+i).equals("")) {
							beanDetails.setDiscountPer(Double.parseDouble(request.getParameter("disc"+i)));
						}
						if(request.getParameter("serviceCharges"+i) != null && !request.getParameter("serviceCharges"+i).equals("")) {
							beanDetails.setServiceCharge(Double.parseDouble(request.getParameter("serviceCharges"+i)));
						}
						util.save(beanDetails);
						
					}
				} else {
					request.setAttribute("status","Failed To Create Scheme Rate Type Structure Details");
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
	
	public ActionForward searchSchemeRateTypeStructure(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterSchemeStructureTbl> list		=	new ArrayList<MasterSchemeStructureTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSchemeRateTypeStructure(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterSchemeStructureTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getSchemeStructureId()));
				if(l.getMasterSchemeDetailsTbl()!=null){
					String rateType="";
					if(l.getMasterSchemeDetailsTbl().getMasterSchemeTbl()!=null){
						rateType=l.getMasterSchemeDetailsTbl().getMasterSchemeTbl().getSchemeDesc();
					}
					if(l.getMasterSchemeDetailsTbl().getMasterRateTypeTbl()!=null){
						rateType=rateType+"--"+l.getMasterSchemeDetailsTbl().getMasterRateTypeTbl().getRateTypeDesc();
					}
					if(l.getMasterSchemeDetailsTbl().getValidityFrom()!=null){
						rateType=rateType+"--"+util.convertDateFormat(l.getMasterSchemeDetailsTbl().getValidityFrom());
					}
					if(l.getMasterSchemeDetailsTbl().getValidityTo()!=null){
						rateType=rateType+"--"+util.convertDateFormat(l.getMasterSchemeDetailsTbl().getValidityTo());
					}
					row.add(new JsonPrimitive(rateType));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterPayerCategoryTbl() != null) {
					row.add(new JsonPrimitive(l.getMasterPayerCategoryTbl().getPayerCategoryDesc()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsCustomerSpTbl() != null) {
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getName1()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityFrom()!= null) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityFrom())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityTo()!= null) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityTo())));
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
	public ActionForward displaySchemeRateTypeStructure(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterSchemeStructureTbl bean		 =	new MasterSchemeStructureTbl();
			ArrayList<MasterSchemeStrucBillsTbl> beanDetails =	null;
			String schemeStructureId			 =	request.getParameter("schemeStructureId");
			if(schemeStructureId != null && !schemeStructureId.equals("")) {
				bean	=	(MasterSchemeStructureTbl)util.getObject("MasterSchemeStructureTbl", "schemeStructureId", schemeStructureId, 0, 0);
				beanDetails = util.tableDetails("MasterSchemeStrucBillsTbl", "masterSchemeStructureTbl.schemeStructureId", schemeStructureId);
			}
			request.setAttribute("formBean", bean);
			request.setAttribute("formBeanDetails", beanDetails);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	/**
	 * Update the scheme details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	
	public ActionForward updateSchemeRateTypeStructure(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterSchemeStructureTbl bean				=  	(MasterSchemeStructureTbl) form;
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				totRows								=	Integer.parseInt(request.getParameter("schemeRateTypeStructureTblLength"));
				boolean updateFlag 					=	false;
				MasterSchemeDetailsTbl mst 			=	null;
				MasterPayerCategoryTbl	mpc			= 	null;
				MsCustomerSpTbl mct				=	null; 
				if(request.getParameter("schemeStructureId") != null && !request.getParameter("schemeStructureId").equals("")) {
					bean.setSchemeStructureId(Integer.parseInt(request.getParameter("schemeStructureId")));
				}
				if(request.getParameter("schemeDetailsId") != null && !request.getParameter("schemeDetailsId").equals("")) {
					mst 			=	new MasterSchemeDetailsTbl();
					mst.setSchemeDetailsId(Integer.parseInt(request.getParameter("schemeDetailsId")));
					bean.setMasterSchemeDetailsTbl(mst);
				}
				if(request.getParameter("payerCategoryId") != null && !request.getParameter("payerCategoryId").equals("") ) {
					mpc				=	new MasterPayerCategoryTbl();
					mpc.setPayerCategoryId(Integer.parseInt(request.getParameter("payerCategoryId")));
					bean.setMasterPayerCategoryTbl(mpc);
					bean.setMsCustomerSpTbl(null);
				}
				if(request.getParameter("payerId") != null && !request.getParameter("payerId").equals("")) {
					mct	=	new MsCustomerSpTbl();
					mct.setCustomerSpCode(request.getParameter("payerId"));
					bean.setMsCustomerSpTbl(mct);
					bean.setMasterPayerCategoryTbl(null);
				}
				
				if(request.getParameter("lowerLimit") != null && !request.getParameter("lowerLimit").equals("")) {
					bean.setLowerLimit(Double.parseDouble(request.getParameter("lowerLimit")));
				}
				if(request.getParameter("upperLimit") != null && !request.getParameter("upperLimit").equals("")) {
					bean.setUpperLimit(Double.parseDouble(request.getParameter("upperLimit")));
				}
				if(request.getParameter("point") != null && !request.getParameter("point").equals("")) {
					bean.setPoint(Double.parseDouble(request.getParameter("point")));
				}
				if(request.getParameter("discPerc") != null && !request.getParameter("discPerc").equals("")) {
					bean.setDiscPer(Integer.parseInt(request.getParameter("discPerc")));
				}
				
				if(request.getParameter("serviceCharges") != null && !request.getParameter("serviceCharges").equals("")) {
					bean.setServiceCharge(Double.parseDouble(request.getParameter("serviceCharges")));
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("") ) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				ArrayList<MasterSchemeStructureTbl> plist	=  	dao.checkAvailableSchemeStructureUpdateDetails(bean);
				if(plist.size() == 0) {
					updateFlag									=	util.update(bean);
				}else{
					request.setAttribute("status","Scheme Rate Type Structure Already Exist");
				}
				if(request.getParameter("schemeRateTypeStructureTblLength")!=null && !request.getParameter("schemeRateTypeStructureTblLength").equals("")){
					totRows								=	Integer.parseInt(request.getParameter("schemeRateTypeStructureTblLength"));
				}
				if(updateFlag) {
					request.setAttribute("status","Scheme Rate Type Structure Header Details Updated Successfully");
					for(int i=1;i<=totRows;i++) {
						MasterSchemeStrucBillsTbl beanDetails	=	new MasterSchemeStrucBillsTbl();
						beanDetails.setMasterSchemeStructureTbl(bean);
						if(request.getParameter("schemeRtTypeDtlsId"+i) != null && !request.getParameter("schemeRtTypeDtlsId"+i).equals("")) {
							beanDetails.setSchemeStrucBillsId(Integer.parseInt(request.getParameter("schemeRtTypeDtlsId"+i)));
						}
						if(request.getParameter("billHeadsId"+i) != null && !request.getParameter("billHeadsId"+i).equals("")) {
							MasterBillHeadsTbl mbht			=	new MasterBillHeadsTbl();
							mbht.setBillHeadsCode(request.getParameter("billHeadsId"+i));
							beanDetails.setMasterBillHeadsTbl(mbht);
						}
						if(request.getParameter("deptId"+i) != null && !request.getParameter("deptId"+i).equals("")) {
							MasterDepartmentTbl mdt			=	new MasterDepartmentTbl();
							mdt.setDeptId(Integer.parseInt(request.getParameter("deptId"+i)));
							beanDetails.setMasterDepartmentTbl(mdt);
						}	
						if(request.getParameter("increment"+i) != null && !request.getParameter("increment"+i).equals("")) {
							beanDetails.setIncrementPer(Double.parseDouble(request.getParameter("increment"+i)));
						}
						if(request.getParameter("disc"+i) != null && !request.getParameter("disc"+i).equals("")) {
							beanDetails.setDiscountPer(Double.parseDouble(request.getParameter("disc"+i)));
						}
						if(request.getParameter("serviceCharges"+i) != null && !request.getParameter("serviceCharges"+i).equals("")) {
							beanDetails.setServiceCharge(Double.parseDouble(request.getParameter("serviceCharges"+i)));
						}
						
						if(beanDetails.getSchemeStrucBillsId()!=null){
							util.update(beanDetails);
						}else{
							util.save(beanDetails);
						}
					}
				} else {
					request.setAttribute("status","Failed To Update Scheme Rate Type Structure Details");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
}
