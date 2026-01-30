package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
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

import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterPayerRtDtlsTbl;
import com.cgsl.neura.bean.MasterPayerRtStrucTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class PayerRateTypeStructureDBAction  extends DispatchAction {
	
	
	PayerRateTypeStructureDAO dao     		=   new PayerRateTypeStructureDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(PayerRateTypeStructureDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat(util.getDateFormat());
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterPayerRtStrucTbl bean			=  	(MasterPayerRtStrucTbl) form;
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MsCustomerSpTbl mst 				=	null;
				MasterRateTypeTbl rtype 			=	null;
				if(request.getParameter("rateId") != null && !request.getParameter("rateId").equals("")) {
					mst 			=	new MsCustomerSpTbl();
					mst.setCustomerSpCode(request.getParameter("rateId"));
					bean.setMsCustomerSpTbl(mst);
				}
				if(request.getParameter("customerId") != null && !request.getParameter("customerId").equals("")) {
					mst 			=	new MsCustomerSpTbl();
					mst.setCustomerSpCode(request.getParameter("customerId"));
					bean.setMsCustomerSpTbl(mst);
				}
				if(request.getParameter("tpaCorporateId") != null && !request.getParameter("tpaCorporateId").equals("")) {
					mst 			=	new MsCustomerSpTbl();
					mst.setCustomerSpCode(request.getParameter("tpaCorporateId"));
					bean.setMsCustomerSpTbl(mst);
				}
				if(request.getParameter("rateTypeId") != null && !request.getParameter("rateTypeId").equals("")) {
					rtype	=	new MasterRateTypeTbl();
					rtype.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId")));
					bean.setMasterRateTypeTbl(rtype);
				}
				if(request.getParameter("serviceCharge") != null && !request.getParameter("serviceCharge").equals("")) {
					bean.setServiceCharge(Double.parseDouble(request.getParameter("serviceCharge")));
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				boolean checkFlag			=	true;
				ArrayList<MasterPayerRtStrucTbl> plist	=  	dao.checkPayerStructureDetails(bean);
				
				Iterator it=plist.iterator();
				while(it.hasNext()){
					MasterPayerRtStrucTbl st		=	(MasterPayerRtStrucTbl)it.next();
					if (st.getValidityTo()!=null) {
						if(bean.getValidityFrom().before(st.getValidityTo()) || bean.getValidityFrom().equals(st.getValidityTo())){
							checkFlag	=	false;
							request.setAttribute("status","Payer Rate Type Structure Already Exist");
							break;
						}
					}else {
						checkFlag	=	false;
						request.setAttribute("status","Payer Rate Type Structure Already Exist");
						break;
					}
				}
				
				if(checkFlag){
					boolean falg									=	util.save(bean);
					if(falg) {
						request.setAttribute("status","Paye rRate Type Structure Done Successfully");
						int totRows							=	0;
						if(request.getParameter("payerRatestrucLength")!=null && !request.getParameter("payerRatestrucLength").equals("")){
							totRows								=	Integer.parseInt(request.getParameter("payerRatestrucLength"));		
						}
						MasterPayerRtDtlsTbl beanDetails	=	null;
						for(int i=1;i<=totRows;i++) {
							beanDetails	=	new MasterPayerRtDtlsTbl();
							beanDetails.setMasterPayerRtStrucTbl(bean);
							MasterBillHeadsTbl mbhtHd		=	null;
							MasterDepartmentTbl mdt			=	null;
							if(request.getParameter("billHeadsId"+i) != null && !request.getParameter("billHeadsId"+i).equals("")) {
								mbhtHd			=	new MasterBillHeadsTbl();
								mbhtHd.setBillHeadsId(Long.parseLong(request.getParameter("billHeadsId"+i)));
								beanDetails.setMasterBillHeadsTbl(mbhtHd);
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
								
								beanDetails.setBhServiceChargePer(Double.parseDouble(request.getParameter("serviceCharges"+i)));
							}
							util.save(beanDetails);
							
						}
						
						int totChRows							=	0;
						if(request.getParameter("payerRatestrucChildLength")!=null && !request.getParameter("payerRatestrucChildLength").equals("")){
							totChRows								=	Integer.parseInt(request.getParameter("payerRatestrucChildLength"));		
						}
						MasterPayerRtDtlsTbl beanChDetails	=	null;
						for(int i=1;i<=totChRows;i++) {
							beanChDetails	=	new MasterPayerRtDtlsTbl();
							beanChDetails.setMasterPayerRtStrucTbl(bean);
							MasterBillHeadsTbl mbhtHd		=	null;
							if(request.getParameter("subBileHead"+i) != null && !request.getParameter("subBileHead"+i).equals("")) {
								mbhtHd			=	new MasterBillHeadsTbl();
								mbhtHd.setBillHeadsCode(request.getParameter("subBileHead"+i));
								beanChDetails.setMasterBillHeadsTbl(mbhtHd);
							}
							if(request.getParameter("subServiceCharges"+i) != null && !request.getParameter("subServiceCharges"+i).equals("")) {
								beanChDetails.setBhServiceChargePer(Double.parseDouble(request.getParameter("subServiceCharges"+i)));
							}
							util.save(beanChDetails);
							
						}
					} else {
						request.setAttribute("status","Failed To Create Payer Rate Type Structure Details");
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
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<MasterPayerRtStrucTbl> list1		=	new ArrayList<MasterPayerRtStrucTbl>();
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
			for(MasterPayerRtStrucTbl l : list1) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getPayerRtStrucId()));
				if(l.getMsCustomerSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getName1().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterRateTypeTbl() != null) {
					row.add(new JsonPrimitive(l.getMasterRateTypeTbl().getRateTypeDesc().toUpperCase()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityFrom()!= null && !l.getValidityFrom().equals("")) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityFrom())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityTo()!= null && !l.getValidityTo().equals("")) {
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
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			MasterPayerRtStrucTbl bean		 =	new MasterPayerRtStrucTbl();
			ArrayList<MasterPayerRtDtlsTbl> beanDetails =	null;
			ArrayList<MasterPayerRtDtlsTbl> beanChDetails =	null;
			String payerRtStrucId			 =	"";
			if(request.getParameter("payerRtStrucId")!=null && !request.getParameter("payerRtStrucId").equals("")){
				payerRtStrucId	=	request.getParameter("payerRtStrucId");
				bean			=	(MasterPayerRtStrucTbl)util.getObject("MasterPayerRtStrucTbl", "payerRtStrucId", payerRtStrucId, 0, 0);	
				beanDetails		=	dao.getBillHeadAndSubHeaddetails(payerRtStrucId, "billHeads");
				beanChDetails	=	dao.getBillHeadAndSubHeaddetails(payerRtStrucId, "billSubHeads");
			}
			request.setAttribute("payerBean",bean);
			request.setAttribute("payerRtDetailsList",beanDetails);
			request.setAttribute("payerRtDetailsChList",beanChDetails);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}

	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterPayerRtStrucTbl bean			=  	(MasterPayerRtStrucTbl) form;
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean updateFlag 					=	false;
				MsCustomerSpTbl mst 				=	null;
				MasterRateTypeTbl rtype 			=	null;
				if(request.getParameter("payerRtStrucId") != null && !request.getParameter("payerRtStrucId").equals("")) {
					bean.setPayerRtStrucId(Integer.parseInt(request.getParameter("payerRtStrucId")));
				}
				
				
				if(request.getParameter("rateId") != null && !request.getParameter("rateId").equals("")) {
					mst 			=	new MsCustomerSpTbl();
					mst.setCustomerSpCode(request.getParameter("rateId"));
					bean.setMsCustomerSpTbl(mst);
				}
				if(request.getParameter("customerId") != null && !request.getParameter("customerId").equals("")) {
					mst 			=	new MsCustomerSpTbl();
					mst.setCustomerSpCode(request.getParameter("customerId"));
					bean.setMsCustomerSpTbl(mst);
				}
				if(request.getParameter("tpaCorporateId") != null && !request.getParameter("tpaCorporateId").equals("")) {
					mst 			=	new MsCustomerSpTbl();
					mst.setCustomerSpCode(request.getParameter("tpaCorporateId"));
					bean.setMsCustomerSpTbl(mst);
				}
				if(request.getParameter("rateTypeId") != null && !request.getParameter("rateTypeId").equals("")) {
					rtype	=	new MasterRateTypeTbl();
					rtype.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId")));
					bean.setMasterRateTypeTbl(rtype);
				}
				
				if(request.getParameter("serviceCharge") != null && !request.getParameter("serviceCharge").equals("")) {
					bean.setServiceCharge(Double.parseDouble(request.getParameter("serviceCharge")));
				}
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				updateFlag									=	util.update(bean);
				
				if(updateFlag) {
					request.setAttribute("status","Payer Rate Type Structure Updated Successfully");
					MasterPayerRtDtlsTbl beanDetails	=	null;
					int totRows							=	0;
					if(request.getParameter("payerRatestrucLength")!=null && !request.getParameter("payerRatestrucLength").equals("")){
						totRows								=	Integer.parseInt(request.getParameter("payerRatestrucLength"));		
					}
					for(int i=1;i<=totRows;i++) {
						beanDetails	=	new MasterPayerRtDtlsTbl();
						beanDetails.setMasterPayerRtStrucTbl(bean);
						MasterBillHeadsTbl mbhtHd		=	null;
						MasterDepartmentTbl mdt			=	null;
						if(request.getParameter("payerRtDtlsId"+i) != null && !request.getParameter("payerRtDtlsId"+i).equals("")) {
							beanDetails.setPayerRtDtlsId(Integer.parseInt(request.getParameter("payerRtDtlsId"+i)));
						}
						if(request.getParameter("billHeadsId"+i) != null && !request.getParameter("billHeadsId"+i).equals("")) {
							mbhtHd			=	new MasterBillHeadsTbl();
							mbhtHd.setBillHeadsId(Long.parseLong(request.getParameter("billHeadsId"+i)));
							beanDetails.setMasterBillHeadsTbl(mbhtHd);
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
							
							beanDetails.setBhServiceChargePer(Double.parseDouble(request.getParameter("serviceCharges"+i)));
						}
						if(beanDetails.getPayerRtDtlsId()!=null && !beanDetails.getPayerRtDtlsId().equals("")){
							util.update(beanDetails);
						}else{
							util.save(beanDetails);
						}
						
					}
					
					int totChRows							=	0;
					if(request.getParameter("payerRatestrucChildLength")!=null && !request.getParameter("payerRatestrucChildLength").equals("")){
						totChRows								=	Integer.parseInt(request.getParameter("payerRatestrucChildLength"));		
					}
					MasterPayerRtDtlsTbl beanChDetails	=	null;
					for(int i=1;i<=totChRows;i++) {
						beanChDetails	=	new MasterPayerRtDtlsTbl();
						beanChDetails.setMasterPayerRtStrucTbl(bean);
						MasterBillHeadsTbl mbhtHd		=	null;
						if(request.getParameter("payerRtDtlsChId"+i)!=null && !request.getParameter("payerRtDtlsChId"+i).equalsIgnoreCase("")){
							beanChDetails.setPayerRtDtlsId(Integer.parseInt(request.getParameter("payerRtDtlsChId"+i)));
						}
						if(request.getParameter("subBileHead"+i) != null && !request.getParameter("subBileHead"+i).equals("")) {
							mbhtHd			=	new MasterBillHeadsTbl();
							mbhtHd.setBillHeadsCode(request.getParameter("subBileHead"+i));
							beanChDetails.setMasterBillHeadsTbl(mbhtHd);
						}
						if(request.getParameter("subServiceCharges"+i) != null && !request.getParameter("subServiceCharges"+i).equals("")) {
							beanChDetails.setBhServiceChargePer(Double.parseDouble(request.getParameter("subServiceCharges"+i)));
						}
						if(beanChDetails.getPayerRtDtlsId()!=null && !beanChDetails.getPayerRtDtlsId().equals("")){
							util.update(beanChDetails);
						}else{
							util.save(beanChDetails);
						}
					}
					
				} else {
					request.setAttribute("status","Failed To Create Payer Rate Type Structure Details");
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
