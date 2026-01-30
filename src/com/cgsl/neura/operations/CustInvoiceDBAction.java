package com.cgsl.neura.operations;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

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
import com.cgsl.neura.bean.CustomerInvoiceHeaderTbl;
import com.cgsl.neura.bean.CustomerInvoiceLineItemsTbl;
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
@SuppressWarnings({"unchecked","rawtypes"})
public class CustInvoiceDBAction  extends DispatchAction {	
	org.apache.log4j.Logger log			=	Logger.getLogger(CustInvoiceDBAction.class);
	Utility util						=	Utility.getInstance();
	CustInvoiceDAO dao					=	new CustInvoiceDAO();
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session						=	request.getSession(false);
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				CustomerInvoiceHeaderTbl bean			=	(CustomerInvoiceHeaderTbl)form;			
				MasterCurrencyTbl curr1					=	new MasterCurrencyTbl();
				MasterServiceEntityTbl ser				=	new MasterServiceEntityTbl();
				MasterTransactionTypesTbl tran1         =   new MasterTransactionTypesTbl();			
				
				if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
				}
				bean.setMasterServiceEntityTbl(ser);
				if(request.getParameter("currencyId")!=null && !request.getParameter("currencyId").equals("")){
					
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
					
					tran1.setTransactionTypeId(Integer.parseInt(request.getParameter("transactionTypeID")));
				}
				bean.setMasterTransactionTypesTbl(tran1);
				bean.setGeneratedDate(new Date());
				bean.setGeneratedBy(user.getUserName());			
				boolean saveFlag						=	false;
				boolean saveLineFlag					=	false;
				String id							=	"";
				int year 							= 	Calendar.getInstance().get(Calendar.YEAR);					
				id									=	util.getCurrentRunningNumber(2172, year, user.getMasterServiceEntityTbl().getServiceEntityId());
				if(id!=null && !id.equals("")){
					if(request.getParameter("period")!=null && !request.getParameter("period").equals("")){
						bean.setPeriod(Integer.parseInt(request.getParameter("period")));
					}
					if(request.getParameter("fiscalyear")!=null && !request.getParameter("fiscalyear").equals("")){
						bean.setFiscalYear(Integer.parseInt(request.getParameter("fiscalyear")));
					}	
					bean.setCustomerInvoiceHeaderId(id);
					saveFlag					=	util.save(bean);
					if(saveFlag){
						util.updateCurrentRunningNumber(2172, year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
						int length							=	0;
						if(request.getParameter("tablelength")!=null){
							length							=	Integer.parseInt(request.getParameter("tablelength"));									
						}
						MmfiTransHeaderPostTbl  mtp    =   new MmfiTransHeaderPostTbl();
						/*** -------------- setting values to mmfiTransaction posting table -------------- */
						mtp.setDocumentId(id);														
						mtp.setDocumentDate(bean.getDocumentDate());
						mtp.setPostingDate(bean.getPostingDate());
						if(request.getParameter("period")!=null && !request.getParameter("period").equals("")){
							mtp.setPeriod(Integer.parseInt(request.getParameter("period")));
						}
						if(request.getParameter("fiscalyear")!=null && !request.getParameter("fiscalyear").equals("")){
							mtp.setFiscalYear(Integer.parseInt(request.getParameter("fiscalyear")));
						}
						mtp.setMasterCurrencyTbl(curr1);									
						mtp.setMasterServiceEntityTbl(ser);														
						mtp.setGeneratedBy(user.getUserName());
						mtp.setGeneratedDate(new Date());
						util.save(mtp);
						if(length!=0){
						  long glId = 0;
						  for(int loop=1;loop<=length;loop++) {
							MasterCostCenterTbl cost				=	null;
							MasterProfitCenterTbl  profit           =   null;
							MasterAccountTypeTbl acc 				=   null;
							MasterGlAccountTbl glac					=	null;
							CustomerInvoiceLineItemsTbl line        =   new CustomerInvoiceLineItemsTbl();									
							line.setCustomerInvoiceHeaderTbl(bean);
							if(request.getParameter("postingKey"+loop)!=null && request.getParameter("postingKey"+loop)!=""){
								line.setPostingKey(request.getParameter("postingKey"+loop));
							}
							
							if(request.getParameter("accountType"+loop)!=null && request.getParameter("accountType"+loop)!=""){
								acc	=	new MasterAccountTypeTbl();
								acc.setAccountTypeId(Integer.parseInt(request.getParameter("accountType"+loop)));
							}
							line.setMasterAccountTypeTbl(acc);
							if(request.getParameter("glAccountId"+loop) != null && !request.getParameter("glAccountId"+loop).equalsIgnoreCase("")) {
								line.setAccountId(request.getParameter("glAccountId"+loop).toString());
								if(line.getMasterAccountTypeTbl().getAccountTypeId()==1011){
									glId    =  util.getReconIdFromVendorId(line.getAccountId());
								}else if(line.getMasterAccountTypeTbl().getAccountTypeId()==1010){
									glId    =  util.getReconIdFromCustomerId(line.getAccountId());
								 }else if(line.getMasterAccountTypeTbl().getAccountTypeId()==1013){
									 glId    =  util.getReconIdFromGLAccId(line.getAccountId());
								 }
							}
							if(request.getParameter("amount"+loop)!=null && request.getParameter("amount"+loop)!=""){
								line.setAmount(Double.parseDouble(request.getParameter("amount"+loop)));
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
						
							MasterGlAccountTbl  glacc = null;
							if(glId != 0) {
								glacc = new MasterGlAccountTbl();
								glacc.setGlAccountId(glId);
							}
							MmfiTransItemPostTbl  mItem    =   new MmfiTransItemPostTbl();
							mItem.setMasterGlAccountTbl(glacc);
							mItem.setMmfiTransHeaderPostTbl(mtp);
							if(request.getParameter("postingKey"+loop)!=null && request.getParameter("postingKey"+loop)!=""){
								mItem.setPostingKey(request.getParameter("postingKey"+loop));
							}
							if(request.getParameter("amount"+loop)!=null && request.getParameter("amount"+loop)!=""){
								mItem.setAmount(Double.parseDouble(request.getParameter("amount"+loop)));
							}
							mItem.setMasterGlAccountTblRecon(glac);
							mItem.setGeneratedBy(user.getUserName());
							mItem.setGeneratedDate(new Date());
							mItem.setMasterServiceEntityTbl(ser);
							mItem.setMasterCurrencyTbl(curr1);
							mItem.setMasterProfitCenterTbl(profit);
							mItem.setMasterCostCenterTbl(cost);																								
							 util.save(mItem);
						
							if(line.getMasterAccountTypeTbl().getAccountTypeId()==1010){
								AccountReceivableTbl accRevTbl	=	new AccountReceivableTbl();
								accRevTbl.setDocumentNo(id);
								accRevTbl.setDocumentDate(bean.getDocumentDate());
								accRevTbl.setPostingDate(bean.getPostingDate());
								accRevTbl.setPostingPeriod(bean.getPeriod());
								accRevTbl.setFisicalYear(bean.getFiscalYear());
								accRevTbl.setMasterServiceEntityTbl(ser);														
								accRevTbl.setGeneratedBy(user.getUserName());
								accRevTbl.setGeneratedDate(new Date());
								if(request.getParameter("amount"+loop)!=null && request.getParameter("amount"+loop)!=""){
									accRevTbl.setTotalAmount(Double.parseDouble(request.getParameter("amount"+loop)));
								}
								accRevTbl.setGeneratedBy(user.getUserName());
								accRevTbl.setGeneratedDate(new Date());
								accRevTbl.setMasterServiceEntityTbl(ser);
								accRevTbl.setMasterProfitCenterTbl(profit);
								accRevTbl.setMasterCostCenterTbl(cost);
								accRevTbl.setMasterTransactionTypesTbl(tran1);
								accRevTbl.setReconAccountId(line.getAccountId());
								accRevTbl.setReferenceNo(bean.getReference());
								MasterCustomerTbl custId	=	new MasterCustomerTbl();
								custId.setCustomerId(line.getAccountId());
								accRevTbl.setMasterCustomerTbl(custId);
								util.save(accRevTbl);
							}
					  }
					}		
					if(saveFlag && saveLineFlag) {
						request.setAttribute("status","Document ID "+bean.getCustomerInvoiceHeaderId()+" Succesfully Saved!");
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
	public ActionForward search1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList<CustomerInvoiceLineItemsTbl> list         =  dao.getCustomerInvoiceDetails();	
		Iterator it = list.iterator();
		CustomerInvoiceLineItemsTbl vo = null;
		while(it.hasNext()) {
			 vo = (CustomerInvoiceLineItemsTbl)it.next();		
		}
		request.setAttribute("vo", vo);
		request.setAttribute("list", list);
		JQueryDataTableParamModel param 		  = DataTablesParamUtility.getParam(request);
		String sEcho 							  =	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 							  =	new JsonArray(); //data that will be shown in the table
		iTotalRecords 							  =	list.size();
		List<CustomerInvoiceLineItemsTbl> inventory = new LinkedList<CustomerInvoiceLineItemsTbl>();
		for(CustomerInvoiceLineItemsTbl ed : list){
			if((ed.getCustomerInvoiceHeaderTbl() !=null && ed.getCustomerInvoiceHeaderTbl().getCustomerInvoiceHeaderId() != null &&  ed.getCustomerInvoiceHeaderTbl().getCustomerInvoiceHeaderId() .toString().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getCustomerInvoiceHeaderTbl() !=null && ed.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl() != null && ed.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityDesc().toLowerCase().contains(param.sSearch.toLowerCase()))				
					||(ed.getMasterGlAccountTbl()!=null &&  ed.getMasterGlAccountTbl().getGlAccountLongDesc() != null &&  ed.getMasterGlAccountTbl().getGlAccountLongDesc().toLowerCase().contains(param.sSearch.toLowerCase()))					
					||(ed.getAmount() !=0)			        
			        ||(ed.getPostingKey() != null)
			        ||(ed.getCustomerInvoiceHeaderTbl().getPeriod() != 0)
			        ||(ed.getCustomerInvoiceHeaderTbl().getFiscalYear() !=0)
			        ||(ed.getCustomerInvoiceHeaderTbl().getDocumentDate() != null)
			        ||(ed.getCustomerInvoiceHeaderTbl().getPostingDate() !=null)
			        ||(ed.getCustomerInvoiceHeaderTbl().getPeriod() !=0)
			        ||(ed.getCustomerInvoiceHeaderTbl() !=null && ed.getCustomerInvoiceHeaderTbl().getMasterCurrencyTbl().getCurrencyDesc() != null &&  ed.getCustomerInvoiceHeaderTbl().getMasterCurrencyTbl().getCurrencyDesc().toString().toLowerCase().contains(param.sSearch.toLowerCase()))){
				inventory.add(ed); // add episode that matches given search criterion
			}
		}
		iTotalDisplayRecords 					 =	inventory.size(); // number of episodes that match search criterion should be returned
		final int sortColumnIndex				 =	param.iSortColumnIndex;
		final int sortDirection 				 =	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(inventory, new Comparator<CustomerInvoiceLineItemsTbl>() {
			//@Override
			public int compare(CustomerInvoiceLineItemsTbl ed1, CustomerInvoiceLineItemsTbl ed2) {	
				switch(sortColumnIndex) {
					case 0:
						if(ed1.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl() !=null && ed2.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl() !=null){
							if(ed1.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityDesc() !=null && ed2.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityDesc()!=null){								
								return ed1.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityDesc().compareTo(ed2.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityDesc()) * sortDirection;
							}
						}else {
							return 0;
						}
					case 1:
						if(ed1.getMasterGlAccountTbl() !=null && ed2.getMasterGlAccountTbl() !=null){
							if(ed1.getMasterGlAccountTbl().getGlAccountCode() !=null && ed2.getMasterGlAccountTbl().getGlAccountCode()!=null){
								return ed1.getMasterGlAccountTbl().getGlAccountCode().compareTo(ed2.getMasterGlAccountTbl().getGlAccountCode()) * sortDirection;
							}
						}else{
							return 0;
						}						
				    case 2:
						if(ed1.getAmount()!=null){
							return ed1.getAmount().compareTo(ed2.getAmount()) * sortDirection;
						}else{
							return 0;
						}				    
				    case 3:
						if(ed1.getMasterGlAccountTbl() !=null && ed2.getMasterGlAccountTbl() !=null){
							if(ed1.getMasterGlAccountTbl().getGlAccountShortDesc()!=null && ed2.getMasterGlAccountTbl().getGlAccountShortDesc()!=null){
								return ed1.getMasterGlAccountTbl().getGlAccountShortDesc().compareTo(ed2.getMasterGlAccountTbl().getGlAccountShortDesc()) * sortDirection;
							}
						}else{
							return 0;
						}
				}				
				return 0;
			}
		});
		if(inventory.size() < param.iDisplayStart + param.iDisplayLength) {
			inventory 			= 	inventory.subList(param.iDisplayStart, inventory.size());
		} else {
			inventory 			= 	inventory.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(CustomerInvoiceLineItemsTbl ed : inventory) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getCustomerInvoiceHeaderTbl().getCustomerInvoiceHeaderId() !=null && ed.getCustomerInvoiceHeaderTbl().getCustomerInvoiceHeaderId()!= "" ){
					row.add(new JsonPrimitive(ed.getCustomerInvoiceHeaderTbl().getCustomerInvoiceHeaderId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl() != null && ed.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityId()!=0 ){
					row.add(new JsonPrimitive(ed.getCustomerInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//material Id
				if(ed.getMasterGlAccountTbl() !=null && ed.getMasterGlAccountTbl().getGlAccountCode() !=null){
					row.add(new JsonPrimitive(ed.getMasterGlAccountTbl().getGlAccountCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Materila Desc  
				if(ed.getMasterGlAccountTbl() !=null && !ed.getMasterGlAccountTbl().getGlAccountShortDesc().equals("")){
					row.add(new JsonPrimitive(ed.getMasterGlAccountTbl().getGlAccountShortDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getAmount() !=null){
					row.add(new JsonPrimitive(ed.getAmount()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCustomerInvoiceHeaderTbl().getFiscalYear() !=null && ed.getCustomerInvoiceHeaderTbl().getFiscalYear()!= 0 ){
					row.add(new JsonPrimitive(ed.getCustomerInvoiceHeaderTbl().getFiscalYear()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCustomerInvoiceHeaderTbl().getDocumentDate() != null){
					String docDate=util.convertDateFormat(ed.getCustomerInvoiceHeaderTbl().getDocumentDate());
					row.add(new JsonPrimitive(docDate));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCustomerInvoiceHeaderTbl().getPostingDate() !=null){
					String postDate=util.convertDateFormat(ed.getCustomerInvoiceHeaderTbl().getPostingDate());
					row.add(new JsonPrimitive(postDate));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCustomerInvoiceHeaderTbl().getPeriod() !=0){					
					row.add(new JsonPrimitive(ed.getCustomerInvoiceHeaderTbl().getPeriod()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getCustomerInvoiceHeaderTbl().getMasterCurrencyTbl() !=null && !ed.getCustomerInvoiceHeaderTbl().getMasterCurrencyTbl().getCurrencyDesc().equals("")){
					row.add(new JsonPrimitive(ed.getCustomerInvoiceHeaderTbl().getMasterCurrencyTbl().getCurrencyDesc()));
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	} 
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<CustomerInvoiceHeaderTbl> list	=	new ArrayList<CustomerInvoiceHeaderTbl>();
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
			
			for(CustomerInvoiceHeaderTbl l : list) {
				row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getCustomerInvoiceHeaderId()));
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
			ArrayList list								=	dao.displayCustomerInvoiceDetails(invoiceId);
			request.setAttribute("invoiceList",list);
			flag	=	util.getFlagfromTable("documentNo", "clearanceFlag", "AccountReceivableTbl", invoiceId);
			if(!flag){
				request.setAttribute("Enable","enable");
			}
			checkFlag = util.getFlagfromTable("customerInvoiceHeaderId", "reversibleFlag", "CustomerInvoiceHeaderTbl", invoiceId);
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
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session						=	request.getSession(false);
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				CustomerInvoiceHeaderTbl bean			=	(CustomerInvoiceHeaderTbl)form;			
				MasterCostCenterTbl cost				=	new MasterCostCenterTbl();
				MasterProfitCenterTbl  profit           =   new MasterProfitCenterTbl();
				MasterCurrencyTbl curr					=	new MasterCurrencyTbl();
				MasterServiceEntityTbl ser				=	new MasterServiceEntityTbl();
				MasterTransactionTypesTbl tran1         =   new MasterTransactionTypesTbl();				
				MasterAccountTypeTbl acc 				=   new MasterAccountTypeTbl();
				MasterGlAccountTbl glac					=	new MasterGlAccountTbl();				
				if(request.getParameter("currencyId")!=null && !request.getParameter("currencyId").equals("")){
					curr.setCurrencyId(Integer.parseInt(request.getParameter("currencyId")));
					bean.setMasterCurrencyTbl(curr);
				}				
				if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(ser);
				}				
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
					tran1.setTransactionTypeId(Integer.parseInt(request.getParameter("transactionTypeID")));
					bean.setMasterTransactionTypesTbl(tran1);
				}				
				bean.setGeneratedDate(new Date());
				bean.setGeneratedBy(user.getUserName());			
				boolean saveFlag						=	false;
				boolean saveLineFlag					=	false;
							bean.setPeriod(Integer.parseInt(request.getParameter("period")));
							bean.setFiscalYear(Integer.parseInt(request.getParameter("fiscalyear")));
							bean.setCustomerInvoiceHeaderId(request.getParameter("invoiceId"));
							saveFlag					=	util.update(bean);
							if(saveFlag){								
								int length							=	0;
								if(request.getParameter("tablelength")!=null){
									length							=	Integer.parseInt(request.getParameter("tablelength"));									
								}
							  if(length!=0){
								for(int loop=1;loop<=length;loop++) {									
									CustomerInvoiceLineItemsTbl line                =   new CustomerInvoiceLineItemsTbl();									
										line.setCustomerInvoiceHeaderTbl(bean);
										line.setCustomerInvoiceLineItemsId(Integer.parseInt(request.getParameter("lineItem"+loop)));
										line.setPostingKey(request.getParameter("postingKey"+loop));											
										acc.setAccountTypeId(Integer.parseInt(request.getParameter("accountType"+loop)));
										line.setMasterAccountTypeTbl(acc);										
										glac.setGlAccountId(Long.parseLong(request.getParameter("glAccountId"+loop)));
										line.setMasterGlAccountTbl(glac);
										line.setPostingKey(request.getParameter("postingKey"+loop));
										line.setAmount(Double.parseDouble(request.getParameter("amount"+loop)));     
										cost.setCostCenterId(Integer.parseInt(request.getParameter("costCenterId"+loop)));
										line.setMasterCostCenterTbl(cost);
										profit.setProfitCenterId(Integer.parseInt(request.getParameter("profitCenterId"+loop)));
										line.setMasterProfitCenterTbl(profit);										
										line.setGeneratedDate(new Date());									
										line.setGeneratedBy(user.getUserName());
										saveLineFlag	=	util.update(line);	
										/* -------------- setting values to mmfiTransaction posting table -------------- */
								}
								// 	Saving in MMFI Transaction table						
								
								}
							if(saveFlag && saveLineFlag) {
								request.setAttribute("status","Document ID "+bean.getCustomerInvoiceHeaderId()+" Succesfully Saved!");
							}else{
								request.setAttribute("status","Customer Invoice failed to generate");
							}
						}else{
							request.setAttribute("status","Failed to generate ID for Customer Invoice");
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
	
	public ActionForward cancel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try {
			boolean flag = util.genericUpdate("CustomerInvoiceHeaderTbl", "masterReversibleReasonTbl.reversibleReasonId", request.getParameter("reverseId"), "reversibleFlag", "1", "customerInvoiceHeaderId", request.getParameter("invoiceId"));
			if(flag){
				request.setAttribute("status","Customer invoice Cancelled");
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
			boolean flag = util.genericUpdate("CustomerInvoiceHeaderTbl", "masterReversibleReasonTbl.reversibleReasonId", request.getParameter("reverseId"), "reversibleFlag", "0", "customerInvoiceHeaderId", request.getParameter("invoiceId"));
			if(flag){
				request.setAttribute("status","Customer invoice Reverted Successfully ");
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
}
