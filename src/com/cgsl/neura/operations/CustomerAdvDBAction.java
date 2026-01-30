package com.cgsl.neura.operations;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.AccountReceivableTbl;
import com.cgsl.neura.bean.CustomerAdvanceHeaderTbl;
import com.cgsl.neura.bean.CustomerAdvanceLineItemsTbl;
import com.cgsl.neura.bean.MasterAccountTypeTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterCustomerTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterProfitCenterTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.MmfiTransHeaderPostTbl;
import com.cgsl.neura.bean.MmfiTransItemPostTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class CustomerAdvDBAction  extends DispatchAction {	
	org.apache.log4j.Logger log			=	Logger.getLogger(CustomerAdvDBAction.class);
	Utility util						=	Utility.getInstance();
	CustomerAdvDAO dao						=	new CustomerAdvDAO();
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session						=	request.getSession(false);
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				CustomerAdvanceHeaderTbl bean			=	(CustomerAdvanceHeaderTbl)form;			
				MasterCurrencyTbl curr1					=	null;
				MasterServiceEntityTbl ser				=	null;
				MasterTransactionTypesTbl tran1         =   null;	
				MasterGlAccountTbl mglAcc				=	null;
				
				if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
					ser	=	new MasterServiceEntityTbl();
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
				}
				bean.setMasterServiceEntityTbl(ser);
				if(request.getParameter("currencyId")!=null && !request.getParameter("currencyId").equals("")){
					curr1	=	new MasterCurrencyTbl();
					curr1.setCurrencyId(Integer.parseInt(request.getParameter("currencyId")));
				}	
				bean.setMasterCurrencyTbl(curr1);
				if(request.getParameter("docDate")!=null && !request.getParameter("docDate").equals("")){
					bean.setDocumentDate(sdf.parse(request.getParameter("docDate")));
				}			
				if(request.getParameter("postDate")!=null && !request.getParameter("postDate").equals("")){
					bean.setPostingDate(sdf.parse(request.getParameter("postDate")));
				}
				if(request.getParameter("reference")!=null && !request.getParameter("reference").equals("")){
					bean.setReference(request.getParameter("reference"));
				}
				if(request.getParameter("transactionTypeID")!=null && !request.getParameter("transactionTypeID").equals("")){
					tran1	=	new MasterTransactionTypesTbl();
					tran1.setTransactionTypeId(Integer.parseInt(request.getParameter("transactionTypeID")));
				}
				bean.setMasterTransactionTypesTbl(tran1);
				if(request.getParameter("valueDate1")!=null && !request.getParameter("valueDate1").equals("")){
					bean.setValueDate(sdf.parse(request.getParameter("valueDate1")));
				}
				if(request.getParameter("splglAcc") != null && request.getParameter("splglAcc") != "") {
					bean.setSpecialGlAccountIndicator(request.getParameter("splglAcc"));
				}
				if(request.getParameter("accountgl") != null && request.getParameter("accountgl") != "") {
					mglAcc	=	new MasterGlAccountTbl();
					mglAcc.setGlAccountId(Long.parseLong(request.getParameter("accountgl")));
				}
				bean.setMasterGlAccountTbl(mglAcc);
				bean.setGeneratedDate(new Date());
				bean.setGeneratedBy(user.getUserName());			
				boolean saveFlag						=	false;
				boolean saveLineFlag					=	false;
					String id							=	"";
					int year 							= 	Calendar.getInstance().get(Calendar.YEAR);					
						id								=	util.getCurrentRunningNumber(2175, year, user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && !id.equals("")){
							if(request.getParameter("period")!=null && !request.getParameter("period").equals("")){
								bean.setPeriod(Integer.parseInt(request.getParameter("period")));
							}	
							if(request.getParameter("fiscalyear")!=null && !request.getParameter("fiscalyear").equals("")){
								bean.setFiscalYear(Integer.parseInt(request.getParameter("fiscalyear")));
							}	
							bean.setCustomerAdvanceHeaderId(id);
							saveFlag					=	util.save(bean);
							
							if(saveFlag){
								util.updateCurrentRunningNumber(2175, year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
								int length							=	0;
								if(request.getParameter("tablelength")!=null){
									length							=	Integer.parseInt(request.getParameter("tablelength"));									
								}
								MmfiTransHeaderPostTbl  mtp    =   new MmfiTransHeaderPostTbl();
								
								mtp.setDocumentId(id);														
								mtp.setDocumentDate(bean.getDocumentDate());
								mtp.setPostingDate(bean.getPostingDate());
								mtp.setPeriod(Integer.parseInt(request.getParameter("period")));
								mtp.setFiscalYear(Integer.parseInt(request.getParameter("fiscalyear")));									
								mtp.setMasterCurrencyTbl(curr1);									
								mtp.setMasterServiceEntityTbl(ser);														
								mtp.setGeneratedBy(user.getUserName());
								mtp.setGeneratedDate(new Date());
								util.save(mtp);
								
								Double extralineAmount	=	0.0;
								long glId = 0;
								for(int loop=1;loop<=length;loop++) {	
									MasterAccountTypeTbl acc 				=   null;
									MasterCostCenterTbl cost				=	null;
									MasterProfitCenterTbl  profit           =   null;
									MasterCustomerTbl	mcgl				=	null;
									CustomerAdvanceLineItemsTbl line        =   new CustomerAdvanceLineItemsTbl();									
									line.setCustomerAdvanceHeaderTbl(bean);
									if(request.getParameter("postingKey"+loop)!=null && request.getParameter("postingKey"+loop)!=""){
										line.setPostingKey(request.getParameter("postingKey"+loop));
									}
									if(request.getParameter("accountType"+loop)!=null && request.getParameter("accountType"+loop)!=""){
										acc	=	new MasterAccountTypeTbl();
										acc.setAccountTypeId(Integer.parseInt(request.getParameter("accountType"+loop)));
									}
									line.setMasterAccountTypeTbl(acc);
									if(request.getParameter("glAccountId"+loop)!=null && request.getParameter("glAccountId"+loop)!=""){
										mcgl	=	new MasterCustomerTbl();
										mcgl.setCustomerId(request.getParameter("glAccountId"+loop));
										glId	=	util.getReconIdFromCustomerId(mcgl.getCustomerId());
										
										
									}
									line.setMasterCustomerTbl(mcgl);
									if(request.getParameter("amount"+loop)!=null && request.getParameter("amount"+loop)!=""){
										line.setAmount(Double.parseDouble(request.getParameter("amount"+loop)));
										extralineAmount	=	extralineAmount	+	Double.parseDouble(request.getParameter("amount"+loop));
									}
									if(request.getParameter("costCenterId"+loop) != null && request.getParameter("costCenterId"+loop) != "") {
										cost	=	new MasterCostCenterTbl();
										cost.setCostCenterId(Integer.parseInt(request.getParameter("costCenterId"+loop)));
									}
									line.setMasterCostCenterTbl(cost);
									if(request.getParameter("profitCenterId"+loop) != null && request.getParameter("profitCenterId"+loop) != "") {
										profit	=	new MasterProfitCenterTbl();
										profit.setProfitCenterId(Integer.parseInt(request.getParameter("profitCenterId"+loop)));
									}
																	
									line.setMasterProfitCenterTbl(profit);
									line.setGeneratedDate(new Date());									
									line.setGeneratedBy(user.getUserName());
									saveLineFlag	=	util.save(line);
									
									MmfiTransItemPostTbl  mItem    =   new MmfiTransItemPostTbl();
									mItem.setMmfiTransHeaderPostTbl(mtp);
									mItem.setPostingKey(request.getParameter("postingKey"+loop));
									MasterGlAccountTbl  glc = null;
									if(glId != 0) {
										glc = new MasterGlAccountTbl();
										glc.setGlAccountId(glId);
									}
									mItem.setMasterGlAccountTbl(glc);
									mItem.setAmount(Double.parseDouble(request.getParameter("amount"+loop)));
									mItem.setGeneratedBy(user.getUserName());
									mItem.setGeneratedDate(new Date());
									mItem.setMasterServiceEntityTbl(ser);
									mItem.setMasterCurrencyTbl(curr1);
									mItem.setMasterProfitCenterTbl(profit);
									mItem.setMasterCostCenterTbl(cost);																								
									util.save(mItem);
									
									
									if(loop==length){
										MmfiTransItemPostTbl  mItem1    =   new MmfiTransItemPostTbl();
										mItem1.setMmfiTransHeaderPostTbl(mtp);
										mItem1.setPostingKey("Debit");												
										mItem1.setMasterGlAccountTbl(bean.getMasterGlAccountTbl());												
										mItem1.setAmount(extralineAmount);
										mItem1.setGeneratedBy(user.getUserName());
										mItem1.setGeneratedDate(new Date());
										mItem1.setMasterServiceEntityTbl(ser);
										mItem1.setMasterCurrencyTbl(curr1);
										mItem1.setMasterProfitCenterTbl(profit);
										mItem1.setMasterCostCenterTbl(cost);	
									    util.save(mItem1);	
										
									}
									//Extra new table saving
									AccountReceivableTbl accRevTbl	=	new AccountReceivableTbl();
									accRevTbl.setDocumentNo(id);
									accRevTbl.setFisicalYear(bean.getFiscalYear());
									accRevTbl.setPostingPeriod(bean.getPeriod());												
									accRevTbl.setDocumentDate(bean.getDocumentDate());
									accRevTbl.setPostingDate(bean.getPostingDate());
									accRevTbl.setReferenceNo(bean.getReference());
									accRevTbl.setReconAccountId(bean.getMasterGlAccountTbl().getGlAccountId().toString());
									accRevTbl.setTotalAmount(Double.parseDouble(request.getParameter("amount"+loop)));
									accRevTbl.setGeneratedBy(user.getUserName());
									accRevTbl.setGeneratedDate(new Date());
									accRevTbl.setMasterServiceEntityTbl(ser);
									accRevTbl.setMasterTransactionTypesTbl(tran1);
									accRevTbl.setMasterProfitCenterTbl(profit);
									accRevTbl.setMasterGlAccountTbl(glc);
									accRevTbl.setSpecialGlIndicator(bean.getSpecialGlAccountIndicator());
									accRevTbl.setMasterCostCenterTbl(cost);
									accRevTbl.setMasterCustomerTbl(mcgl);
									util.save(accRevTbl);
									
								}
							// 	Saving in MMFI Transaction table						
							if(saveFlag && saveLineFlag) {
								request.setAttribute("status","Document ID "+bean.getCustomerAdvanceHeaderId()+" Succesfully Saved!");
							}else{
								request.setAttribute("status","Customer Invoice failed to generate");
							}
						}else{
							request.setAttribute("status","Failed to generate ID for Customer Invoice");
						}					
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<CustomerAdvanceHeaderTbl> list	=	new ArrayList<CustomerAdvanceHeaderTbl>();
		String fromDate1							=	request.getParameter("fromDate");
		String toDate1								=	request.getParameter("toDate");
		Date fromDate								=	null;
		Date toDate									=	null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();
			JsonArray row 					=	null;
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(CustomerAdvanceHeaderTbl l : list) {
				row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getCustomerAdvanceHeaderId()));
				if(l.getMasterServiceEntityTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterServiceEntityTbl().getServiceEntityDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterTransactionTypesTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterTransactionTypesTbl().getTransactionTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPostingDate()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(l.getPostingDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPeriod()!=null){
					row.add(new JsonPrimitive(l.getPeriod()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getFiscalYear()!=null){
					row.add(new JsonPrimitive(l.getFiscalYear()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterCurrencyTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterCurrencyTbl().getCurrencyDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			e.printStackTrace();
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
	 * @return patient bean
	 * @throws Exception
	 */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		boolean flag	=	false;
		boolean checkFlag	=	false;
		try{			
			String invoiceId						    =	request.getParameter("invoiceId");	
			ArrayList<CustomerAdvanceLineItemsTbl> list	=	dao.displayCustomerAdvanceDetails(invoiceId);
			request.setAttribute("invoiceList",list);
			flag	=	util.getFlagfromTable("documentNo", "clearanceFlag", "AccountReceivableTbl", invoiceId);
			if(!flag){
				request.setAttribute("Enable","enable");
			}
			checkFlag = util.getFlagfromTable("customerAdvanceHeaderId", "reversibleFlag", "CustomerAdvanceHeaderTbl", invoiceId);
			if(!checkFlag){
				request.setAttribute("canVal","cancel");
			}else{
				request.setAttribute("canVal","");
			}
			ArrayList<MmfiTransItemPostTbl> listMMFI	=	util.tableDetails("MmfiTransItemPostTbl", "mmfiTransHeaderPostTbl.documentId", invoiceId);
			request.setAttribute("mmfiList",listMMFI);
			request.setAttribute("buttonText","update");
			
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("display");
	}
	public ActionForward cancel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			boolean flag = util.genericUpdate("CustomerAdvanceHeaderTbl", "masterReversibleReasonTbl.reversibleReasonId", request.getParameter("reverseId"), "reversibleFlag", "1", "customerAdvanceHeaderId", request.getParameter("invoiceId"));
			if(flag){
				request.setAttribute("status","Customer Advance Cancelled");
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward revert(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			boolean flag = util.genericUpdate("CustomerAdvanceHeaderTbl", "masterReversibleReasonTbl.reversibleReasonId", request.getParameter("reverseId"), "reversibleFlag", "0", "customerAdvanceHeaderId", request.getParameter("invoiceId"));
			if(flag){
				request.setAttribute("status","Customer Advance Reverted Successfully ");
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			boolean flag = util.genericUpdate("CustomerAdvanceHeaderTbl", "text", request.getParameter("text"), "", "", "customerAdvanceHeaderId", request.getParameter("invoiceId"));
			if(flag){
				request.setAttribute("status","Customer Advance Updated Successfully");
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
}
