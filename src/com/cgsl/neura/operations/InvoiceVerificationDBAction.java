package com.cgsl.neura.operations;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.ChartOfAccountsTbl;
import com.cgsl.neura.bean.GoodsReceiveItemTbl;
import com.cgsl.neura.bean.IncomingInvoiceHeaderTbl;
import com.cgsl.neura.bean.IncomingInvoiceItemTbl;
import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.bean.MasterPaymentTermsLineitemTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MmfiTransactionPostingTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * Jan 24, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"rawtypes","unchecked"})
public class InvoiceVerificationDBAction extends DispatchAction{
	org.apache.log4j.Logger log					=	Logger.getLogger(InvoiceVerificationDBAction.class);
	InvoiceVerificationDAO dao=new InvoiceVerificationDAO();
	Utility util = Utility.getInstance();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward fetch(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			String poid=request.getParameter("poID");
			ArrayList all=new ArrayList();
			IncomingInvoiceHeaderTbl fetchbean=(IncomingInvoiceHeaderTbl)form;
			MasterTransactionTypesTbl tran=new MasterTransactionTypesTbl();
			fetchbean.setDocumentId(poid);
			String poname=request.getParameter("search");
			String conformTransaction=request.getParameter("transaction");
			tran.setTransactionTypeId(Integer.parseInt(conformTransaction));
			fetchbean.setMasterTransactionTypesTbl(tran);
			request.setAttribute("Invoicebean", fetchbean);
			// For Searching through Purchase Order
			if(conformTransaction.equals("1068")){
				ArrayList transactionlist=dao.getTransactionDetailsForInvoice();
				if(transactionlist.size()>0){
					if(poname.equals("PurchaseOrder")){
						all=dao.getDetailsFromGoods(fetchbean,"purchaseOrder");
					}
					if(poname.equals("DeliveryChallana")){
						all=dao.getDetailsFromGoods(fetchbean,"deliveryChallan");
					}
					ArrayList tempArray=new ArrayList();
					if(all.size()!=0){
						for(int i=0;i<all.size();i++){
							IncomingInvoiceHeaderTbl InvoiceVO=(IncomingInvoiceHeaderTbl)all.get(i);
							fetchbean.setServiceEntity(InvoiceVO.getServiceEntity());
							fetchbean.setMasterVendorTbl(InvoiceVO.getMasterVendorTbl());
							fetchbean.setGl(InvoiceVO.getGl());
							request.removeAttribute("Invoicebean");
							request.setAttribute("Invoicebean", fetchbean);
							if(InvoiceVO.getStatus()==0){
								tempArray.add(all.get(i));
							}
						}
						if(tempArray.size()>0){
							all.clear();
							all.addAll(tempArray);
							request.setAttribute("InvoiceList", all);
							request.setAttribute("transactionlist", transactionlist);
						}else{
							request.setAttribute("status","Invoice Already Created");
							return mapping.findForward("success");
						}
					}else{
						request.setAttribute("status","No Records Found");
					}
				} else{
					request.setAttribute("status","Error in GL Account");
					return mapping.findForward("success");
				}
			}
			if(conformTransaction.equals("1067")){
				ArrayList transactionlist=dao.getTransactionDetailsForCreditNote();	
				if(transactionlist!=null && transactionlist.size()>0){
					if(poname.equals("PurchaseOrder")){
						all=dao.selectFromDbForInvoiceINVC(fetchbean);
						ArrayList tempArray=new ArrayList();
						if(all.size()!=0){
							for(int i=0;i<all.size();i++){
								IncomingInvoiceHeaderTbl InvoiceVO=(IncomingInvoiceHeaderTbl)all.get(i);
								fetchbean.setServiceEntity(InvoiceVO.getServiceEntity());
								fetchbean.setMasterVendorTbl(InvoiceVO.getMasterVendorTbl());
								request.removeAttribute("Invoicebean");
								request.setAttribute("Invoicebean", fetchbean);
								if(InvoiceVO.getStatus()==0){
									tempArray.add(all.get(i));	
								}
								all.remove(i);
							}
							if(tempArray.size()>0){
								all.clear();
								all.addAll(tempArray);
							}else{
								request.setAttribute("status","Credit Note Already Created");
								return mapping.findForward("success");
							}
							request.setAttribute("transactionlist", transactionlist);
							request.setAttribute("InvoiceList", all);
						}
					}
					if(all.size()>0){
						fetchbean=dao.selectHeaderDetailsFromDbForInvoiceINVC(fetchbean);
						request.setAttribute("InvoiceHeaderDetails",fetchbean);
					}else{
						request.setAttribute("status","Record Not Found");
					}
				}else{
					request.setAttribute("status","Error in GL Account");
				}
			}
			return mapping.findForward("success");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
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
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat tsdf=new SimpleDateFormat("yyyy-MM-dd");
				HttpSession session						=	request.getSession(false);
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				IncomingInvoiceHeaderTbl bean=(IncomingInvoiceHeaderTbl)form;
				MasterTransactionTypesTbl tran=new MasterTransactionTypesTbl();
				MasterPaymentTermsLineitemTbl payLine=new MasterPaymentTermsLineitemTbl();
				MasterVendorTbl vendor=new MasterVendorTbl();
				if(request.getParameter("paymentTerms")!=null && !request.getParameter("paymentTerms").equals("")){
					payLine.setTermsLineitemId(Integer.parseInt(request.getParameter("paymentTerms")));
					bean.setMasterPaymentTermsLineitemTbl(payLine);
				}
				if(request.getParameter("transaction")!=null && !request.getParameter("transaction").equals("")){
					tran.setTransactionTypeId(Integer.parseInt(request.getParameter("transaction")));
					bean.setMasterTransactionTypesTbl(tran);
				}
				if(request.getParameter("vendorID")!=null && !request.getParameter("vendorID").equals("")){
					vendor.setVendorId(request.getParameter("vendorID"));
					bean.setMasterVendorTbl(vendor);
				}
				if(request.getParameter("poID")!=null && !request.getParameter("poID").equals("")){
					bean.setDocumentId(request.getParameter("poID"));
				}
				if(request.getParameter("transaction")!=null && !request.getParameter("transaction").equals("")){
					String transaction="";
					int tranId=Integer.parseInt(request.getParameter("transaction"));
					if(tranId==1067){
						transaction="INVC";
					}else if(tranId==1068){
						transaction="INVP";
					}else if(tranId==1069){
						transaction="INSD";
					}else if(tranId==1070){
						transaction="INSC";
					}
					bean.setTransaction(transaction);
				}
				if(request.getParameter("invDate")!=null && !request.getParameter("invDate").equals("")){
					bean.setInvoiceDate(sdf.parse(request.getParameter("invDate")));
				}
				if(request.getParameter("postDate")!=null && !request.getParameter("postDate").equals("")){
					bean.setPostingDate(sdf.parse(request.getParameter("postDate")));
				}
				if(request.getParameter("baseDate")!=null && !request.getParameter("baseDate").equals("")){
					bean.setBaseLineDate(sdf.parse(request.getParameter("baseDate")));
				}
				if(request.getParameter("dueDate")!=null && !request.getParameter("dueDate").equals("")){
					bean.setDueOnDate(sdf.parse(request.getParameter("dueDate")));
				}
				if(request.getParameter("payAmount")!=null && !request.getParameter("payAmount").equals("")){
					bean.setBalance(Double.parseDouble(request.getParameter("payAmount")));
				}
				bean.setGeneratedDate(new Date());
				bean.setGeneratedTime(new Date());
				bean.setGeneratedBy(genBy);
				MasterMmfiIntegrationTbl mmfi=new MasterMmfiIntegrationTbl();
				mmfi=util.getTransactionDetailsMMFI(user,bean.getTransaction(),0);
				if(mmfi!=null){
					ArrayList fiscalList=util.getOpenClosePeriodStatus(user,mmfi.getMasterGlAccountTblByCreditGlAccountId().getMasterAccountTypeTbl().getAccountTypeId(),tsdf.format(bean.getPostingDate()));
					if(fiscalList!=null && fiscalList.size()>0){
				 		int period=0;
						int pyear=0;
						Iterator itf=fiscalList.iterator();
						while(itf.hasNext()){
							Object[] obj	=	(Object[])itf.next();
							period			=	Integer.parseInt(obj[0].toString());
							pyear			=	Integer.parseInt(obj[1].toString());
						}
						String id="";
						boolean saveFlag=false;
						boolean saveitemFlag=false;
						int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
						int size=0;
						if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
							size=Integer.parseInt(request.getParameter("tablelength"));
						}
						if(size!=0){
							id									=	util.getCurrentRunningNumber(tran.getTransactionTypeId(), year, user.getMasterServiceEntityTbl().getServiceEntityId());
							if(id!=null && !id.equals("")){
								bean.setIncomingInvoiceId(id);
								saveFlag=util.save(bean);
								if(saveFlag){
									util.updateCurrentRunningNumber(tran.getTransactionTypeId(), year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
									for(int j=1;j<=size;j++){
										if(request.getParameter("nar"+j)!=null)
											if(request.getParameter("nar"+j).equals("on")){
												IncomingInvoiceItemTbl line=new IncomingInvoiceItemTbl();	
												line.setIncomingInvoiceHeaderTbl(bean);
												if(bean.getTransaction().equals("INVP")){
													line.setQuantity(Integer.parseInt(request.getParameter("qty"+j)));
												}else if(bean.getTransaction().equals("INVC")){
													line.setQuantity(Integer.parseInt(request.getParameter("returnQty"+j)));
												}else{
													line.setQuantity(Integer.parseInt(request.getParameter("qty"+j)));
												}
												line.setAmount(Double.parseDouble(request.getParameter("netprice"+j)));
												line.setLineItemNo(Integer.parseInt(request.getParameter("lineItemNo"+j)));
												line.setDocumentId(bean.getDocumentId());
												line.setMaterialDocID(request.getParameter("materialDocumentID"+j));
												line.setCreditNoteStatus(false);
												saveitemFlag=util.save(line);
												if(saveitemFlag){
													dao.updateStatus(bean.getTransaction(),line);
												}
											}	  
									}
									
									ChartOfAccountsTbl chart=new ChartOfAccountsTbl();
									String invoiceID=bean.getIncomingInvoiceId();
									MmfiTransactionPostingTbl post=new MmfiTransactionPostingTbl();	
									post.setMasterMovementTypeTbl(mmfi.getMasterMovementTypeTbl());
									post.setMasterValuationClassTbl(mmfi.getMasterValuationClassTbl());
									post.setMasterGroupTbl(mmfi.getMasterGroupTbl());
									post.setDocumentId(invoiceID);
									post.setMasterServiceEntityTbl(mmfi.getMasterServiceEntityTbl());
									Hashtable ht	= 	util.getGeneralLedgerDesc(post.getMasterServiceEntityTbl().getServiceEntityId());
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer cid		=	0; 
									for(int i=0;i<listOfIds.size();i++) {
										cid 			= 	Integer.parseInt(listOfIds.get(i).toString());
									}
									chart.setChartOfAccountsId(cid);
									post.setChartOfAccountsTbl(chart);
									post.setMasterTransactionTypesTbl(mmfi.getMasterTransactionTypesTbl());
									post.setDebitPostingKey(mmfi.getDebitPostingKey()); 
									post.setCreditPostingKey(mmfi.getCreditPostingKey());
									post.setMasterGlAccountTblByDebitGlAccountId(mmfi.getMasterGlAccountTblByDebitGlAccountId());
									post.setMasterGlAccountTblByCreditGlAccountId(mmfi.getMasterGlAccountTblByCreditGlAccountId()); 
									post.setMasterAccountKeyTbl(mmfi.getMasterAccountKeyTbl());
									post.setCreditAmount(bean.getPayAmount());
									post.setMasterLocationTbl(mmfi.getMasterLocationTbl());
									post.setDebitAmount(bean.getPayAmount());
									post.setGeneratedDate(new Date());
									post.setGeneratedBy(genBy);
									post.setPostingDate(bean.getPostingDate());
									post.setDocumentDate(new Date());
									post.setFiscalYear(pyear);
									post.setPeriod(period);
									post.setMasterCurrencyTbl(mmfi.getMasterGroupTbl().getMasterCurrencyTbl());
									boolean transactioFlag=util.save(post);
									if(transactioFlag){							
										request.setAttribute("status","Invoice Verification Verified Successfully " +post.getDocumentId());
									}
								}else{
									request.setAttribute("status","Invoice Verification failed");
								}
							}else{
								request.setAttribute("status","Failed to Generate Transaction Id");
							}
						}else{
							request.setAttribute("status","There are no items to save");
						}
					}else{
						request.setAttribute("status","Posting period closed");
					}
				}else{
					request.setAttribute("status","Account Determination is not Created");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	} 
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward searchDeliveryNo(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList<GoodsReceiveItemTbl> list		=	new ArrayList<GoodsReceiveItemTbl>();
		list										=	util.search("GoodsReceiveItemTbl");
		JQueryDataTableParamModel param 			= 	DataTablesParamUtility.getParam(request);
		String sEcho 								= 	param.sEcho;
		int iTotalRecords; 
		int iTotalDisplayRecords; //value will be set when code filters poList by keyword
		JsonArray data 								= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 								= 	list.size();
		List<GoodsReceiveItemTbl> poList 			= 	new LinkedList<GoodsReceiveItemTbl>();
		for(GoodsReceiveItemTbl l : list){
			if(l.getGoodsReceiveHeaderTbl()!=null &&  l.getGoodsReceiveHeaderTbl().getChallanNo().toLowerCase().contains(param.sSearch.toLowerCase())
					||
					(l.getGoodsReceiveHeaderTbl().getGeneratedDate() !=null && util.convertDateFormat(l.getGoodsReceiveHeaderTbl().getGeneratedDate()).toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					l.getGoodsReceiveHeaderTbl() !=null && l.getGoodsReceiveHeaderTbl().getDocumentId()!=null && l.getGoodsReceiveHeaderTbl().getDocumentId().toString().toLowerCase().contains(param.sSearch.toLowerCase())
					||
					(l.getMsMatServiceHeaderSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getMaterialDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getMasterLocationTbl().getLocationDesc()!=null && l.getMasterLocationTbl().getLocationDesc().toString() .toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getMasterStoreTbl().getStoreDesc() !=null && l.getMasterStoreTbl().getStoreDesc().toString().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getMasterVendorTbl()!= null && l.getMasterVendorTbl().getVendorDesc().toString().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getGoodsReceiveHeaderTbl()!= null && l.getGoodsReceiveHeaderTbl().getMaterialDocumentId().toString().toLowerCase().contains(param.sSearch.toLowerCase()))) {
				poList.add(l); 
			}
		}
		iTotalDisplayRecords 						= 	poList.size(); // number of poList that match search criterion should be returned
		final int sortColumnIndex 					= 	param.iSortColumnIndex;
		final int sortDirection 					= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(poList, new Comparator<GoodsReceiveItemTbl>() {
			//@Override
			public int compare(GoodsReceiveItemTbl loc1, GoodsReceiveItemTbl loc2) {	
				switch(sortColumnIndex) {
				case 0:
					return loc1.getGoodsReceiveHeaderTbl().getChallanNo().compareTo(loc2.getGoodsReceiveHeaderTbl().getChallanNo()) * sortDirection;
				case 1:
						if(loc1.getGoodsReceiveHeaderTbl().getGeneratedDate()==null){
							return loc1.getGoodsReceiveHeaderTbl().getGeneratedDate().compareTo(loc2.getGoodsReceiveHeaderTbl().getGeneratedDate()) * sortDirection;
						}else{
							return 0;
						}
				case 2:
						if(loc1.getGoodsReceiveHeaderTbl().getDocumentId()!=null){
							return loc1.getGoodsReceiveHeaderTbl().getDocumentId().compareTo(loc2.getGoodsReceiveHeaderTbl().getDocumentId()) * sortDirection;
						}else{
							return 0;
						}
					
				case 3:
					return loc1.getMsMatServiceHeaderSpTbl().getMaterialDesc().compareTo(loc2.getMsMatServiceHeaderSpTbl().getMaterialDesc()) * sortDirection;
				case 4:
					return loc1.getMasterLocationTbl().getLocationDesc().compareTo(loc2.getMasterLocationTbl().getLocationDesc()) * sortDirection;
				case 5:
					return loc1.getMasterStoreTbl().getStoreDesc().compareTo(loc2.getMasterStoreTbl().getStoreDesc()) * sortDirection;
				case 6:
					return loc1.getMasterVendorTbl().getVendorDesc().compareTo(loc2.getMasterVendorTbl().getVendorDesc()) * sortDirection;
				case 7:
					return loc1.getGoodsReceiveHeaderTbl().getMaterialDocumentId().compareTo(loc2.getGoodsReceiveHeaderTbl().getMaterialDocumentId()) * sortDirection;
				
				}
				return 0;
			}
		});
		if(poList.size() < param.iDisplayStart + param.iDisplayLength) {
			poList 									= 	poList.subList(param.iDisplayStart, poList.size());
		} else {
			poList 									= 	poList.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse 				= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			@SuppressWarnings("unused")
			DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
			for(GoodsReceiveItemTbl l : poList) {
				JsonArray row 						= 	new JsonArray();
				row.add(new JsonPrimitive(l.getGoodsReceiveHeaderTbl().getChallanNo()));
				if(l.getGoodsReceiveHeaderTbl().getGeneratedDate()!=null){
					String date						=	util.convertDateFormat(l.getGoodsReceiveHeaderTbl().getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGoodsReceiveHeaderTbl().getDocumentId()!=null){
					row.add(new JsonPrimitive(l.getGoodsReceiveHeaderTbl().getDocumentId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMaterialServiceDesc()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterLocationTbl() !=null){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterStoreTbl()  !=null){
					row.add(new JsonPrimitive(l.getMasterStoreTbl().getStoreId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterVendorTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterVendorTbl().getVendorDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(l.getGoodsReceiveHeaderTbl().getMaterialDocumentId()));
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 						= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
 }