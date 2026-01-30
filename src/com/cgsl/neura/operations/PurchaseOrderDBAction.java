package com.cgsl.neura.operations;

import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Random;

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
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterAccountAssignmentTbl;
import com.cgsl.neura.bean.MasterBuyingGroupTbl;
import com.cgsl.neura.bean.MasterConditionTypesTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterGstTaxTbl;
import com.cgsl.neura.bean.MasterItemCategoryTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterPaymentTermsHeaderTbl;
import com.cgsl.neura.bean.MasterPurchaseUnitTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterServiceTaxTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterTaxTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PoitemAccountAssignmentTbl;
import com.cgsl.neura.bean.PoitemConditionTbl;
import com.cgsl.neura.bean.PurchaseOrderItemTbl;
import com.cgsl.neura.bean.PurchaseOrderTbl;
import com.cgsl.neura.bean.PurchaseRequistionItemTbl;
import com.cgsl.neura.bean.RequestForQuotationItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.VendorContractItemTbl;
import com.cgsl.neura.bean.autoPoIndentVO;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

/**
 * Jan 18, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class PurchaseOrderDBAction extends DispatchAction {
	org.apache.log4j.Logger log					=	Logger.getLogger(PurchaseOrderDBAction.class);
	PurchaseOrderDAO dao 						= 	new PurchaseOrderDAO();
	Utility util								=	Utility.getInstance();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			int i 										= 	0;
			ArrayList list 								= 	new ArrayList();
			ArrayList PRlist 							= 	new ArrayList();
			ArrayList RFQlist 							= 	new ArrayList();
			ArrayList CTlist 							= 	new ArrayList();
			ArrayList poItem							=	new ArrayList();
			PurchaseOrderTbl bean 						= 	new PurchaseOrderTbl();
			int totalLength;
			int prSelect=0, rfqSelect=0, ctSelect=0, directSelect=0;
			String prNo="0", rfqNo="0", ctNo="0";
			if (request.getParameter("check").equals("PR")) {
				prSelect++;
				prNo	 								= 	"'"+request.getParameter("prfID")+"'";
			}
			if (request.getParameter("check").equals("RFQ")) {
				rfqSelect++;
				rfqNo 									= 	"'"+request.getParameter("prfID")+"'";
			}
			if (request.getParameter("check").equals("Contract")) {
				ctSelect++;
				ctNo 									= 	"'"+request.getParameter("prfID")+"'";
			}
			if (request.getParameter("check").equalsIgnoreCase("Direct")) {
				directSelect++;
			}
			poItem.add(request.getParameter("check"));
			poItem.add(request.getParameter("prfID"));
			if (request.getParameter("tablelength")!=null) {
				int tableLength 						=	Integer.parseInt(request.getParameter("tablelength"));
				if (tableLength > 0) {
					for (i = 0; i < tableLength - 1; i++) {
						if (request.getParameter("check1" + i).equalsIgnoreCase("PR")) {
							prSelect++;
							if(prNo.equals("0")){
								prNo 					= 	"'" + request.getParameter("prfID" + i)+"'";
							}else{
								prNo 					= 	prNo + ",'" + request.getParameter("prfID" + i)+"'";
							}
						}
						if (request.getParameter("check1" + i).equalsIgnoreCase("RFQ")) {
							rfqSelect++;
							if(rfqNo.equals("0")){
								rfqNo 					= 	"'" + request.getParameter("prfID" + i)+"'";
							}else{
								rfqNo 					= 	rfqNo + ",'" + request.getParameter("prfID" + i)+"'";
							}
						}
						if (request.getParameter("check1" + i).equalsIgnoreCase("Contract")) {
							ctSelect++;
							if(ctNo.equals("0")){
								ctNo 					=	"'" + request.getParameter("prfID" + i)+"'";
							}else{
								ctNo 					= 	ctNo + ",'" + request.getParameter("prfID" + i)+"'";
							}
						}
						if (request.getParameter("check1" + i).equalsIgnoreCase("Direct")) {
							directSelect++;
						}
						poItem.add(request.getParameter("check1"+ i));
						poItem.add(request.getParameter("prfID"+ i));
					}
				}
			}
			if(prSelect>0){
				PRlist 									= 	dao.selectPurchaseRequestItemList(prNo); 
				Iterator it								=	PRlist.iterator();
				Double amt=0.0, qty=0.0,price=0.0;
				
				while(it.hasNext()){
					PurchaseRequistionItemTbl pitem		=	(PurchaseRequistionItemTbl)it.next();
					bean.setMasterBuyingGroupTbl(pitem.getMasterBuyingGroupTbl());
					bean.setMasterPurchaseUnitTbl(pitem.getMasterPurchaseUnitTbl());
					bean.setMasterVendorTbl(pitem.getMasterVendorTbl());
					PurchaseOrderItemTbl item			=	new PurchaseOrderItemTbl();
					item.setMasterAccountAssignmentTbl(pitem.getMasterAccountAssignmentTbl());
					item.setMasterItemCategoryTbl(pitem.getMasterItemCategoryTbl());
					item.setMsMatServiceHeaderSpTbl(pitem.getMsMatServiceHeaderSpTbl());
					item.setMasterLocationTbl(pitem.getMasterLocationTbl());
					item.setMasterStoreTbl(pitem.getMasterStoreTbl());
					item.setMasterMaterialGroupSpTbl(pitem.getMasterMaterialGroupSpTbl());
					item.setMasterUomTbl(pitem.getMasterUomTbl());
					item.setDocumentId(pitem.getPurchaseRequistionTbl().getPrId());
					item.setTransactionId("PR");
					item.setLineItemNo(pitem.getLineItemNo());
					item.setQuantity(pitem.getQuantity());
					qty=pitem.getQuantity();
					item.setDeliveryDate(pitem.getDeliveryDate());
					item.setPack(pitem.getPack());
					item.setTotQty(pitem.getTotQty());
					//Divya fetching amount value		
					if(!pitem.getTotvalue().equals("")){	
						item.setAmount(Double.parseDouble(pitem.getTotvalue()));
						amt=Double.parseDouble(pitem.getTotvalue());
					}
					price=amt/qty;
					item.setPrice(price);
					list.add(item);
				}
			}
			if(rfqSelect>0){				
				RFQlist 								= 	dao.selectRFQItemList(rfqNo);		// for getting RFQ List
				Iterator it								=	RFQlist.iterator();
				while(it.hasNext()){
					RequestForQuotationItemTbl pitem	=	(RequestForQuotationItemTbl)it.next();
					bean.setMasterBuyingGroupTbl(pitem.getRequestForQuotationTbl().getMasterBuyingGroupTbl());
					bean.setMasterPurchaseUnitTbl(pitem.getRequestForQuotationTbl().getMasterPurchaseUnitTbl());
					bean.setMasterVendorTbl(pitem.getRequestForQuotationTbl().getMasterVendorTbl());
					bean.setMasterServiceEntityTbl(pitem.getRequestForQuotationTbl().getMasterServiceEntityTbl());
					PurchaseOrderItemTbl item			=	new PurchaseOrderItemTbl();
					item.setMasterAccountAssignmentTbl(pitem.getMasterAccountAssignmentTbl());
					item.setMasterItemCategoryTbl(pitem.getMasterItemCategoryTbl());
					item.setMsMatServiceHeaderSpTbl(pitem.getMsMatServiceHeaderSpTbl());
					item.setMasterLocationTbl(pitem.getMasterLocationTbl());
					item.setMasterStoreTbl(pitem.getMasterStoreTbl());
					item.setMasterMaterialGroupSpTbl(pitem.getMasterMaterialGroupSpTbl());
					item.setMasterUomTbl(pitem.getMasterUomTbl());
					item.setDocumentId(pitem.getRequestForQuotationTbl().getRfqId());
					item.setTransactionId("RFQ");
					item.setLineItemNo(pitem.getLineItemNo());
					item.setPrice(pitem.getPrice());
					//item.setQuantity(pitem.getQuantity());
					item.setDeliveryDate(pitem.getDeliveryDate());
					list.add(item);
				}
			}
			if(ctSelect>0){
				CTlist 									= 	dao.searchContractItemList(ctNo);		// for getting Contract List
				Iterator it								=	CTlist.iterator();
				while(it.hasNext()){
					VendorContractItemTbl pitem			=	(VendorContractItemTbl)it.next();
					bean.setMasterPurchaseUnitTbl(pitem.getVendorContractHeaderTbl().getMasterPurchaseUnitTbl());
					bean.setMasterBuyingGroupTbl(pitem.getVendorContractHeaderTbl().getMasterBuyingGroupTbl());
					bean.setMasterVendorTbl(pitem.getVendorContractHeaderTbl().getMasterVendorTbl());
					bean.setMasterServiceEntityTbl(pitem.getVendorContractHeaderTbl().getMasterServiceEntityTbl());
					PurchaseOrderItemTbl item			=	new PurchaseOrderItemTbl();
					item.setMasterAccountAssignmentTbl(pitem.getMasterAccountAssignmentTbl());
					item.setMasterItemCategoryTbl(pitem.getMasterItemCategoryTbl());
					item.setMsMatServiceHeaderSpTbl(pitem.getMsMatServiceHeaderSpTbl());
					item.setMasterLocationTbl(pitem.getMasterLocationTbl());
					item.setMasterStoreTbl(pitem.getMasterStoreTbl());
					item.setMasterMaterialGroupSpTbl(pitem.getMasterMaterialGroupSpTbl());
					item.setMasterUomTbl(pitem.getMasterUomTblByQuantityUomId());
					item.setDocumentId(pitem.getVendorContractHeaderTbl().getContractId());
					item.setTransactionId("Contract");
					item.setLineItemNo(pitem.getLineItemNo());
					item.setPrice(pitem.getPrice());
					//item.setQuantity(pitem.getQuantity());
					item.setDeliveryDate(new Date());
					list.add(item);
				}
			}
			request.setAttribute("pbean",bean);				
			request.setAttribute("list", list);	
			request.setAttribute("htPOItems",poItem);
			totalLength									=	directSelect+list.size();
			String totLength=String.valueOf(totalLength);
			request.setAttribute("totalpoLength",totLength);		
			request.setAttribute("abc","abc");
			return mapping.findForward("success");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
			return mapping.findForward("success");
		}
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward savePO(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session								=	request.getSession(false);
		ArrayList list									=	new ArrayList();
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PurchaseOrderTbl bean						=	(PurchaseOrderTbl)form;
				SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
				MasterVendorTbl vendor						=	new MasterVendorTbl();
				MasterServiceEntityTbl ser					=	new MasterServiceEntityTbl();
				MasterBuyingGroupTbl buyGrp					=	new MasterBuyingGroupTbl();
				MasterPurchaseUnitTbl pur					=	new MasterPurchaseUnitTbl();
				MasterPaymentTermsHeaderTbl payHead			=	new MasterPaymentTermsHeaderTbl();
				MasterItemCategoryTbl item					=	new MasterItemCategoryTbl();
				MasterAccountAssignmentTbl acc				=	new MasterAccountAssignmentTbl();
				UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
					vendor.setVendorId(request.getParameter("vendor"));
					bean.setMasterVendorTbl(vendor);
				}
				if(request.getParameter("payment")!=null && !request.getParameter("payment").equals("")){
					payHead.setPaymentTermsId(Integer.parseInt(request.getParameter("payment")));
					bean.setMasterPaymentTermsHeaderTbl(payHead);
				}
				if(request.getParameter("buyGrp")!=null && !request.getParameter("buyGrp").equals("")){
					buyGrp.setBuyingGroupId(Integer.parseInt(request.getParameter("buyGrp")));
					bean.setMasterBuyingGroupTbl(buyGrp);
				}
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("purUnit")!=null && !request.getParameter("purUnit").equals("")){
					pur.setPurchaseUnitId(Integer.parseInt(request.getParameter("purUnit")));
					bean.setMasterPurchaseUnitTbl(pur);
				}
				if(request.getParameter("acctAssgn")!=null && !request.getParameter("acctAssgn").equals("")){
					acc.setAccountAssignmentId(Integer.parseInt(request.getParameter("acctAssgn")));
					bean.setMasterAccountAssignmentTbl(acc);
				}
				if(request.getParameter("itemCat")!=null && !request.getParameter("itemCat").equals("")){
					item.setItemCategoryId(Integer.parseInt(request.getParameter("itemCat")));
					bean.setMasterItemCategoryTbl(item);
				}
				if(request.getParameter("docDate")!=null && !request.getParameter("docDate").equals("")){
					bean.setDocumentDate(sdf.parse(request.getParameter("docDate")));
				}
				if(request.getParameter("termsConditions")!=null && !request.getParameter("termsConditions").equals("")){
					bean.setTermsAndConditions(request.getParameter("termsConditions"));
				}
				if(request.getParameter("grandTot")!=null && !request.getParameter("grandTot").equals("")){
					bean.setGrandTotal(Double.parseDouble(request.getParameter("grandTot")));					
				}else{
					bean.setGrandTotal(0.00);
				}
				if(request.getParameter("disTot")!=null && !request.getParameter("disTot").equals("")){
					bean.setDisAmt(Double.parseDouble(request.getParameter("disTot")));
				}else{
					bean.setDisAmt(0.00);
				}
				if(request.getParameter("totAfterDisc")!=null && !request.getParameter("totAfterDisc").equals("")){
					bean.setTotalAmount(Double.parseDouble(request.getParameter("totAfterDisc")));
				}else{
					bean.setTotalAmount(0.00);
				}
				if(request.getParameter("vatTot")!=null && !request.getParameter("vatTot").equals("")){
					bean.setVatAmount(Double.parseDouble(request.getParameter("vatTot")));					
				}else{
					bean.setVatAmount(0.00);
				}
				if(request.getParameter("serviceTot")!=null && !request.getParameter("serviceTot").equals("")){
					bean.setServiceAmount(Double.parseDouble(request.getParameter("serviceTot")));					
				}else{
					bean.setServiceAmount(0.00);
				}
				if(request.getParameter("handlingCharges")!=null && !request.getParameter("handlingCharges").equalsIgnoreCase("")){
					bean.setHandlingCharges(Double.parseDouble(request.getParameter("handlingCharges").toString()));
				}else{
					bean.setHandlingCharges(0.00);
				}
				if(request.getParameter("others")!=null && !request.getParameter("others").equals("")){
					bean.setOtherCharges(Double.parseDouble(request.getParameter("others")));					
				}else {
					bean.setOtherCharges(0.00);
				}
				if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")) {
					bean.setAmount(Double.parseDouble(request.getParameter("totAmt")));					
				}else{
					bean.setAmount(0.00);
				}
				//billwise discount amount
				if(request.getParameter("disAmt")!=null && !request.getParameter("disAmt").equals("")) {
					bean.setBillwiseDisAmount(Double.parseDouble(request.getParameter("disAmt")));					
				}else {
					bean.setBillwiseDisAmount(0.00);
				}
				//Bill wise amount after discount
				if(request.getParameter("amtAfterDisc")!=null && !request.getParameter("amtAfterDisc").equals("")){
					bean.setAmtAfterDisc(Double.parseDouble(request.getParameter("amtAfterDisc")));
				}else {
					bean.setAmtAfterDisc(0.00);
				}
				//end by rajababu(jaysree)
				bean.setGeneratedDate(new Date());
				bean.setGeneratedTime(new Date());
				bean.setGeneratedBy(genBy);
				//for adding ipaddress into tbl by kapil
				bean.setIpAddress(Utility.getClientIpAddress(request));
				//added cgst,igst and sgst to save gst values in purchase order tbl		
				if(request.getParameter("sgstTot")!=null && !request.getParameter("sgstTot").equals("")){		
					bean.setSgSTAmt(Double.parseDouble(request.getParameter("sgstTot")));		
				}else{		
					bean.setSgSTAmt(0.00);		
				}		
				if(request.getParameter("cgstTot")!=null && !request.getParameter("cgstTot").equals("")){		
					bean.setCgSTAmt(Double.parseDouble(request.getParameter("cgstTot")));		
				}else{		
					bean.setCgSTAmt(0.00);		
				}		
				if(request.getParameter("igstTot")!=null && !request.getParameter("igstTot").equals("")){		
					bean.setIgSTAmt(Double.parseDouble(request.getParameter("igstTot")));		
				}else{		
					bean.setIgSTAmt(0.00);		
				}
				String id									=	"";
				int year 									= 	Calendar.getInstance().get(Calendar.YEAR);
				boolean saveFlag							=	false;
				boolean saveItemFlag						=	false;
				int totRows	=	0;
				if (request.getParameter("tablelength") !=null && !request.getParameter("tablelength").equals("")) {
					totRows 								= 	Integer.parseInt(request.getParameter("tablelength"));
				}
				int totalList	=	0;
				if (session.getAttribute("polist") != null) {
					list 									= 	(ArrayList) session.getAttribute("polist");
				}
				if(totRows==0){
					totalList								=	list.size();
				}else{
					totalList								=	totRows;
				}
				if(totalList!=0){
					//id										=	util.getCurrentRunningNumber(1064, year, user.getMasterServiceEntityTbl().getServiceEntityId());
					synchronized(this){
						id	=	util.getCurrentRunningNumberAndUpdateWithYearForERP(1064,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					}
					if(id!=null && !id.equals("")){
						bean.setPoId(id);
						saveFlag							=	util.save(bean);
						if(saveFlag){
							for(int i=1;i<=totalList;i++){
								if(request.getParameter("line"+i)!=null && (request.getParameter("line"+i).toString().equals("yes") || request.getParameter("line"+i).toString().equals("on"))){
									PurchaseOrderItemTbl lbean					=	new PurchaseOrderItemTbl();
									MasterAccountAssignmentTbl acc1				=	new MasterAccountAssignmentTbl();
									MasterItemCategoryTbl item1					=	new MasterItemCategoryTbl();
									/*MasterMaterialServiceHeaderTbl matService	=	new MasterMaterialServiceHeaderTbl();*/
									MsMatServiceHeaderSpTbl matService			=	new MsMatServiceHeaderSpTbl();
									MasterUomTbl uom							=	new MasterUomTbl();
									MasterLocationTbl loc						=	new MasterLocationTbl();
									MasterStoreTbl store						=	null;
									MasterMaterialGroupSpTbl matSerGrp				=	new MasterMaterialGroupSpTbl();
									//added declaration to  save cgst,sgst and igst id in purchase order item tbl
									MasterGstTaxTbl sgtt 						= 	null;
									MasterGstTaxTbl cgtt 						= 	null;
									MasterGstTaxTbl igtt 						= 	null;
									lbean.setPurchaseOrderTbl(bean);
									lbean.setMasterBuyingGroupTbl(bean.getMasterBuyingGroupTbl());
									lbean.setLineItemNo(i);
									lbean.setIsItemUpdated(true);
									if(request.getParameter("prID"+1)!=null && !request.getParameter("prID"+1).equals("")){
										lbean.setDocumentId(request.getParameter("prID"+1));
									}else{
										lbean.setDocumentId("");
									}
									if(request.getParameter("desc"+1)!=null && !request.getParameter("desc"+1).equals("")){
										lbean.setTransactionId(request.getParameter("desc"+1));
									}
									if(request.getParameter("acctAssgn")!=null && !request.getParameter("acctAssgn").equals("")){
										acc1.setAccountAssignmentId(Integer.parseInt(request.getParameter("acctAssgn")));
									}
									lbean.setMasterAccountAssignmentTbl(acc1);
									if(request.getParameter("itemCat")!=null && !request.getParameter("itemCat").equals("")){
										item1.setItemCategoryId(Integer.parseInt(request.getParameter("itemCat")));
									}
									lbean.setMasterItemCategoryTbl(item1);
									if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
										matService.setMaterialServiceSpId(request.getParameter("matId"+i));
									}
									lbean.setMsMatServiceHeaderSpTbl(matService);
									if(request.getParameter("matDesc"+i)!=null && !request.getParameter("matDesc"+i).equals("")){
										lbean.setMaterialServiceDesc(request.getParameter("matDesc"+i));
									}
									
									if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
										lbean.setQuantity(Double.parseDouble(request.getParameter("quantity"+i)));
									}else{
										lbean.setQuantity(0.00);
									}
									if(request.getParameter("Freequantity"+i)!=null && !request.getParameter("Freequantity"+i).equals("")){
										lbean.setFreeQuantity(Double.parseDouble(request.getParameter("Freequantity"+i)));
									}else{
										lbean.setFreeQuantity(0.00);
									}
									//Pack
									if(request.getParameter("pack"+i)!=null && !request.getParameter("pack"+i).equals("")){
										lbean.setPack(Integer.parseInt(request.getParameter("pack"+i)));
									}else{
										lbean.setPack(0);
									}
									//Tot Qty
									if(request.getParameter("totQty"+i)!=null && !request.getParameter("totQty"+i).equals("")){
										lbean.setTotQty(Double.parseDouble(request.getParameter("totQty"+i)));
									}else{
										lbean.setTotQty(0.00);
									}
									if(request.getParameter("netPrice"+i)!=null && !request.getParameter("netPrice"+i).equals("")){
										lbean.setPrice(Double.parseDouble(request.getParameter("netPrice"+i)));
									}
									if(request.getParameter("amount"+i)!=null && !request.getParameter("amount"+i).equals("")){
										lbean.setAmount(Double.parseDouble(request.getParameter("amount"+i)));
									}else{
										lbean.setAmount(0.00);
									}
									if(request.getParameter("discount"+i)!=null && !request.getParameter("discount"+i).equals("")) {
										lbean.setDiscountPercentage(Double.parseDouble(request.getParameter("discount"+i)));
									}else{
										lbean.setDiscountPercentage(0.00);
									}
									MasterTaxTbl tax = null;
									if(request.getParameter("taxId"+i)!=null && !request.getParameter("taxId"+i).equals("")){
										tax = new MasterTaxTbl();
										tax.setTaxId(Integer.parseInt(request.getParameter("taxId"+i)));
										lbean.setMasterTaxTbl(tax);
									}
									if(request.getParameter("discountAmt"+i)!=null && !request.getParameter("discountAmt"+i).equals("")) {
										lbean.setDiscountAmount(Double.parseDouble(request.getParameter("discountAmt"+i)));
									}else{
										lbean.setDiscountAmount(0.00);
									}
									if(request.getParameter("vatPrice"+i)!=null && !request.getParameter("vatPrice"+i).equals("")) {
										lbean.setVatPrice(Double.parseDouble(request.getParameter("vatPrice"+i)));
									}else{
										lbean.setVatPrice(0.00);
									}
									if(request.getParameter("subTotal"+i)!=null && !request.getParameter("subTotal"+i).equals("")) {
										lbean.setSubTotal(Double.parseDouble(request.getParameter("subTotal"+i)));
									}else{
										lbean.setSubTotal(0.00);
									}
									//start of varshini
									MasterServiceTaxTbl servicetax = new MasterServiceTaxTbl();
									if(request.getParameter("serviceTaxId"+i)!=null && !request.getParameter("serviceTaxId"+i).equals("")){
										servicetax.setServiceTaxId(Integer.parseInt(request.getParameter("serviceTaxId"+i)));
										lbean.setMasterServiceTaxTbl(servicetax);
									}
									if(request.getParameter("serviceVatPrice"+i)!=null && !request.getParameter("serviceVatPrice"+i).equals("")) {
										lbean.setServiceVatPrice(Double.parseDouble(request.getParameter("serviceVatPrice"+i)));
									}else{
										lbean.setServiceVatPrice(0.00);
									}
									if(request.getParameter("serviceSubTotal"+i)!=null && !request.getParameter("serviceSubTotal"+i).equals("")) {
										lbean.setServiceSubTotal(Double.parseDouble(request.getParameter("serviceSubTotal"+i)));
									}
									//serviceGstTot
									if(request.getParameter("serviceGstTot"+i)!=null && !request.getParameter("serviceGstTot"+i).equals("")) {
									lbean.setServiceSubTotal(Double.parseDouble(request.getParameter("serviceGstTot"+i)));
									}
									//end of varshini
									if(lbean.getQuantity()!=null && lbean.getPrice()!=null){
										lbean.setPoAmount(lbean.getQuantity()*lbean.getPrice());
									}else{
										lbean.setPoAmount(0.00);
									}
									//end by rajababu(jaysree)
									
									if(request.getParameter("delDate"+i)!=null && !request.getParameter("delDate"+i).equals("")){
										lbean.setDeliveryDate((sdf.parse(request.getParameter("delDate"+i))));
									}
									if(request.getParameter("unitOfMeas"+i)!=null && !request.getParameter("unitOfMeas"+i).equals("")){
										uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas"+i)));
										lbean.setMasterUomTbl(uom);
									}
									if(request.getParameter("matGrp"+i)!=null && !request.getParameter("matGrp"+i).equals("")){
										matSerGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrp"+i)));
										lbean.setMasterMaterialGroupSpTbl(matSerGrp);
									}
									if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
										loc.setLocationId(Integer.parseInt(request.getParameter("location"+i)));
										lbean.setMasterLocationTbl(loc);
									}
									if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equals("")){
										store	=	new MasterStoreTbl();
										store.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
										lbean.setMasterStoreTbl(store);
									}
									//added conditions to save each item wise cgst,sgst and igst values in purchase order item tbl by Ravi
									if(request.getParameter("sgstId"+i)!=null && !request.getParameter("sgstId"+i).equals("")){
										sgtt	=	new MasterGstTaxTbl();
										sgtt.setGstTaxId(Integer.parseInt(request.getParameter("sgstId"+i)));
										lbean.setSgstTaxId(sgtt);
									}
									if(request.getParameter("cgstId"+i)!=null && !request.getParameter("cgstId"+i).equals("")){
										cgtt	=	new MasterGstTaxTbl();
										cgtt.setGstTaxId(Integer.parseInt(request.getParameter("cgstId"+i)));
										lbean.setCgstTaxId(cgtt);
									}
									if(request.getParameter("igstId"+i)!=null && !request.getParameter("igstId"+i).equals("")){
										igtt	=	new MasterGstTaxTbl();
										igtt.setGstTaxId(Integer.parseInt(request.getParameter("igstId"+i)));
										lbean.setIgstTaxId(igtt);
									}
									if(request.getParameter("cgstAmt"+i)!=null && !request.getParameter("cgstAmt"+i).equals("")){
										lbean.setCgstServiceAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
									}else{
										lbean.setCgstServiceAmt(0.00);
									}
									if(request.getParameter("sgstAmt"+i)!=null && !request.getParameter("sgstAmt"+i).equals("")){
										lbean.setSgstServiceAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
									}else{
										lbean.setSgstServiceAmt(0.00);
									}
									if(request.getParameter("igstAmt"+i)!=null && !request.getParameter("igstAmt"+i).equals("")){
										lbean.setIgstServiceAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
									}else{
										lbean.setIgstServiceAmt(0.00);
									}
									saveItemFlag								=	util.save(lbean);
									PoitemConditionTbl con						=	new PoitemConditionTbl();
									if(request.getParameter("condTypeAmount"+i)!=null && !request.getParameter("condTypeAmount"+i).equals("") && !request.getParameter("condTypeAmount"+i).equals("null")){
										con.setAmount(Double.parseDouble(request.getParameter("condTypeAmount"+i)));
									}
									if(request.getParameter("condTypeValue"+i)!=null && !request.getParameter("condTypeValue"+i).equals("")){
										con.setConditionValue(Double.parseDouble(request.getParameter("condTypeValue"+i)));
									}
									con.setLineItemNo(lbean.getLineItemNo());
									con.setPurchaseOrderTbl(bean);
									//For Saving first line item
									if(request.getParameter("condTypeAmount"+i)!=null && !request.getParameter("condTypeAmount"+i).equals("") && !request.getParameter("condTypeAmount"+i).equals("null") && request.getParameter("condTypeValue"+i)!=null && !request.getParameter("condTypeValue"+i).equals("")){
										util.save(con);
									}
									if(request.getParameter("glAccount"+i)!=null && !request.getParameter("glAccount"+i).equals("")){
										int conAcc											=	0;
										if(request.getParameter("externalTblLength"+i)!=null && !request.getParameter("externalTblLength"+i).equals("")){
											conAcc=Integer.parseInt(request.getParameter("externalTblLength"+i));
										}
										if(conAcc!=0){
											for(int condAc=1;condAc<=conAcc;condAc++){
												PoitemAccountAssignmentTbl poAcc		=	new PoitemAccountAssignmentTbl();
												MasterCostCenterTbl cost				=	new MasterCostCenterTbl();
												MsMatServiceHeaderSpTbl matSer			=	new MsMatServiceHeaderSpTbl();
												MasterUomTbl aUom						=	new MasterUomTbl();
												MasterGlAccountTbl glAcc				=	new MasterGlAccountTbl();
												poAcc.setLineItemNo(lbean.getLineItemNo());
												poAcc.setMasterAccountAssignmentTbl(lbean.getMasterAccountAssignmentTbl());
												if(request.getParameter("costID"+i)!=null && !request.getParameter("costID"+i).equals("")){
													cost.setCostCenterId(Integer.parseInt(request.getParameter("costID"+i)));
													poAcc.setMasterCostCenterTbl(cost);
												}
												if(request.getParameter("glAccount"+i)!=null && !request.getParameter("glAccount"+i).equals("")){
													glAcc.setGlAccountId(Long.parseLong(request.getParameter("glAccount"+i)));
													poAcc.setMasterGlAccountTbl(glAcc);
												}
												if(request.getParameter("condAccCheck"+i+condAc)!=null && request.getParameter("condAccCheck"+i+condAc).equalsIgnoreCase("on")) {
													if(request.getParameter("grossPrice"+i+condAc)!=null && !request.getParameter("grossPrice"+i+condAc).equals("")){
														poAcc.setGrossPrice(Double.parseDouble(request.getParameter("grossPrice"+i+condAc)));
													}
													if(request.getParameter("uuom"+i+condAc)!=null && !request.getParameter("uuom"+i+condAc).equals("")){
														aUom.setUomId(Integer.parseInt(request.getParameter("uuom"+i+condAc)));
														poAcc.setMasterUomTbl(aUom);
													}
													if(request.getParameter("txtRow"+i+condAc)!=null && !request.getParameter("txtRow"+i+condAc).equals("")){
														matSer.setMaterialServiceSpId(request.getParameter("txtRow"+i+condAc));
														poAcc.setMsMatServiceHeaderSpTbl(matSer);
													}
													poAcc.setPurchaseOrderTbl(bean);
													if(request.getParameter("costExtSerQuantity"+i+condAc)!=null && !request.getParameter("costExtSerQuantity"+i+condAc).equals("")){
														poAcc.setQuantity(Integer.parseInt(request.getParameter("costExtSerQuantity"+i+condAc)));
													}else{
														if(request.getParameter("assetQuantity"+i) !=null && !request.getParameter("assetQuantity"+i).equals("")){
															poAcc.setQuantity(Integer.parseInt(request.getParameter("assetQuantity"+i)));
														}
													}
													util.save(poAcc);
												}else{
													util.save(poAcc);
												}
											}
										}
									}
								}
							}
						}
					}
				}
				if(saveFlag && saveItemFlag){
					request.setAttribute("status","Purchase Order Generated successfully with id:-"+id);
					request.setAttribute("purchaseOrderId",id);
				}else{
					request.setAttribute("status","Failed to create purchase Order");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e)	{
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
	//added by balu 02/09/2020
	
	public ActionForward searchPurchaseOrder(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<PurchaseOrderItemTbl> list		=	new ArrayList<PurchaseOrderItemTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPO(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 				= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);

			for(PurchaseOrderItemTbl l : list) {
				JsonArray row 						= 	new JsonArray();
				row.add(new JsonPrimitive(l.getPurchaseOrderTbl().getPoId()));
				if(l.getPurchaseOrderTbl().getGeneratedDate()!=null){
					String date						=	util.convertDateFormat(l.getPurchaseOrderTbl().getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getMsMatServiceHeaderSpTbl()!=null && !l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMaterialServiceDesc()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//hsn code
				if(l.getMsMatServiceHeaderSpTbl()!=null && l.getMsMatServiceHeaderSpTbl().getHsnCode()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getHsnCode()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPurchaseOrderTbl().getMasterVendorTbl()!=null){
					row.add(new JsonPrimitive(l.getPurchaseOrderTbl().getMasterVendorTbl().getVendorDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPurchaseOrderTbl().getMasterServiceEntityTbl()!=null){
					row.add(new JsonPrimitive(l.getPurchaseOrderTbl().getMasterServiceEntityTbl().getServiceEntityDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterLocationTbl() !=null){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterStoreTbl()  !=null){
					row.add(new JsonPrimitive(l.getMasterStoreTbl().getStoreDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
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
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward poIDSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList poItemList 					= 	new ArrayList();
			ArrayList poCondList 					= 	new ArrayList();
			ArrayList poAccountList 				= 	new ArrayList();
			ArrayList accList 						= 	new ArrayList();
			String poID 							= 	request.getParameter("poID");
			PurchaseOrderTbl pbean 					= 	new PurchaseOrderTbl();
			pbean									=	dao.searchPurchaseOrderHeader(poID);
			poItemList								=	dao.searchPurchaseorderItemList(poID);
			poCondList								=	dao.searchPoConditionList(poID);
			accList									=	dao.searchPoAccountList(poID);
			Iterator it								=	accList.iterator();
			while(it.hasNext()){
				PoitemAccountAssignmentTbl p		=	(PoitemAccountAssignmentTbl)it.next();
				if(p.getLineItemNo()!=null){
					p.setPoLine(p.getLineItemNo());
				}
				poAccountList.add(p);
			}
			if(poItemList.size()>0){
				request.setAttribute("pbean",pbean);
				request.setAttribute("POList", poItemList);
				request.setAttribute("poAccountList", poAccountList);
				request.setAttribute("poCondList", poCondList);
				request.setAttribute("abc","abc");
			}else{
				request.setAttribute("status","No Records Found");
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
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updatePO(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			if(tp.isTokenValid(request,true)) {
				PurchaseOrderTbl bean 								= 	new PurchaseOrderTbl();
				HttpSession session									=	request.getSession(false);
				ArrayList list										=	new ArrayList();		
				SimpleDateFormat sdf								=	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat tsdf								=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				MasterVendorTbl vendor								=	null;
				MasterServiceEntityTbl ser							=	null;
				MasterBuyingGroupTbl buyGrp							=	null;
				MasterPurchaseUnitTbl pur							=	null;
				MasterPaymentTermsHeaderTbl payHead					=	null;
				MasterItemCategoryTbl item							=	null;
				MasterAccountAssignmentTbl acc						=	null;
				//added by varshini
				UserProfilesTbl user		      					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				        				=	user.getUserName()+"-";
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
				if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
					vendor	=	new MasterVendorTbl();
					vendor.setVendorId(request.getParameter("vendor"));
				}
				bean.setMasterVendorTbl(vendor);
				if(request.getParameter("payment")!=null && !request.getParameter("payment").equals("")){
					payHead	=	new MasterPaymentTermsHeaderTbl();
					payHead.setPaymentTermsId(Integer.parseInt(request.getParameter("payment")));
				}
				bean.setMasterPaymentTermsHeaderTbl(payHead);
				if(request.getParameter("buyGrp")!=null && !request.getParameter("buyGrp").equals("")){
					buyGrp							=	new MasterBuyingGroupTbl();
					buyGrp.setBuyingGroupId(Integer.parseInt(request.getParameter("buyGrp")));
				}
				bean.setMasterBuyingGroupTbl(buyGrp);
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					ser	=	new MasterServiceEntityTbl();
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				}
				bean.setMasterServiceEntityTbl(ser);
				if(request.getParameter("purUnit")!=null && !request.getParameter("purUnit").equals("")){
					pur	=	new MasterPurchaseUnitTbl();
					pur.setPurchaseUnitId(Integer.parseInt(request.getParameter("purUnit")));
				}
				bean.setMasterPurchaseUnitTbl(pur);
				if(request.getParameter("acctAssgn")!=null && !request.getParameter("acctAssgn").equals("")){
					acc = new MasterAccountAssignmentTbl();;
					acc.setAccountAssignmentId(Integer.parseInt(request.getParameter("acctAssgn")));
				}
				bean.setMasterAccountAssignmentTbl(acc);
				if(request.getParameter("itemCat")!=null && !request.getParameter("itemCat").equals("")){
					item =	new MasterItemCategoryTbl();
					item.setItemCategoryId(Integer.parseInt(request.getParameter("itemCat")));	
				}
				bean.setMasterItemCategoryTbl(item);
				if(request.getParameter("docDate")!=null && !request.getParameter("docDate").equals("")){
					bean.setDocumentDate(sdf.parse(request.getParameter("docDate")));
				}
				if(request.getParameter("genDate")!=null && !request.getParameter("genDate").equals("")){
					bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("genTime")!=null && !request.getParameter("genTime").equals("")){
					bean.setGeneratedTime(tsdf.parse(request.getParameter("genTime")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				if(request.getParameter("poID")!=null && !request.getParameter("poID").equals("")){
					bean.setPoId(request.getParameter("poID"));
				}
				//added by varshini
				if(request.getParameter("termsConditions")!=null && !request.getParameter("termsConditions").equals("")){
					bean.setTermsAndConditions(request.getParameter("termsConditions"));
				}
				if(request.getParameter("grandTot")!=null && !request.getParameter("grandTot").equals("")){
					bean.setGrandTotal(Double.parseDouble(request.getParameter("grandTot")));					
				}else{
					bean.setGrandTotal(0.00);
				}
				if(request.getParameter("disTot")!=null && !request.getParameter("disTot").equals("")){
					bean.setDisAmt(Double.parseDouble(request.getParameter("disTot")));
				}else{
					bean.setDisAmt(0.00);
				}
				if(request.getParameter("totAfterDisc")!=null && !request.getParameter("totAfterDisc").equals("")){
					bean.setTotalAmount(Double.parseDouble(request.getParameter("totAfterDisc")));
				}else{
					bean.setTotalAmount(0.00);
				}
				if(request.getParameter("vatTot")!=null && !request.getParameter("vatTot").equals("")){
					bean.setVatAmount(Double.parseDouble(request.getParameter("vatTot")));					
				}else{
					bean.setVatAmount(0.00);
				}
				if(request.getParameter("serviceTot")!=null && !request.getParameter("serviceTot").equals("")){
					bean.setServiceAmount(Double.parseDouble(request.getParameter("serviceTot")));					
				}else{
					bean.setServiceAmount(0.00);
				}
				if(request.getParameter("handlingCharges")!=null && !request.getParameter("handlingCharges").equalsIgnoreCase("")){
					bean.setHandlingCharges(Double.parseDouble(request.getParameter("handlingCharges").toString()));
				}else{
					bean.setHandlingCharges(0.00);
				}
				if(request.getParameter("others")!=null && !request.getParameter("others").equals("")){
					bean.setOtherCharges(Double.parseDouble(request.getParameter("others")));					
				}else {
					bean.setOtherCharges(0.00);
				}
				if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")) {
					bean.setAmount(Double.parseDouble(request.getParameter("totAmt")));					
				}else{
					bean.setAmount(0.00);
				}//end
				//added cgst,igst and sgst to save gst values in purchase order tbl
				if(request.getParameter("sgstTot")!=null && !request.getParameter("sgstTot").equals("")){
					bean.setSgSTAmt(Double.parseDouble(request.getParameter("sgstTot")));
				}else{
					bean.setSgSTAmt(0.00);
				}
				if(request.getParameter("cgstTot")!=null && !request.getParameter("cgstTot").equals("")){
					bean.setCgSTAmt(Double.parseDouble(request.getParameter("cgstTot")));
				}else{
					bean.setCgSTAmt(0.00);
				}
				if(request.getParameter("igstTot")!=null && !request.getParameter("igstTot").equals("")){
					bean.setIgSTAmt(Double.parseDouble(request.getParameter("igstTot")));
				}else{
					bean.setIgSTAmt(0.00);
				}
				if (session.getAttribute("poList") != null) {
					list 	= 	(ArrayList) session.getAttribute("poList");
				}
				boolean updateFlag		=	false;
				boolean updateItemFlag	=	false;
				if(list!=null && list.size()>0){
					int size	=	list.size();
					
					updateFlag	=	util.update(bean);
					PurchaseOrderItemTbl lbean	=	null;
					for(int i=1;i<=size;i++){
						lbean		=	new PurchaseOrderItemTbl();
						MsMatServiceHeaderSpTbl matService			=	null;
						MasterUomTbl uom							=	null;
						MasterLocationTbl loc						=	null;
						MasterStoreTbl store						=	null;
						MasterTaxTbl mtax							=   null;
						MasterMaterialGroupSpTbl matSerGrp			=	null;
						MasterServiceTaxTbl servicetax 				=	null;
						String cancelReason 						=	"";
						//added declaration to  save cgst,sgst and igst id in purchase order item tbl
						MasterGstTaxTbl sgtt 						= 	null;
						MasterGstTaxTbl cgtt 						= 	null;
						MasterGstTaxTbl igtt 						= 	null;
						lbean.setPurchaseOrderTbl(bean);
						lbean.setMasterBuyingGroupTbl(bean.getMasterBuyingGroupTbl());
						
						if(request.getParameter("line"+i)!=null && !request.getParameter("line"+i).toString().equals("") && !request.getParameter("line"+i).toString().equals("no")){
							
							if(request.getParameter("lineNo"+i)!=null && !request.getParameter("lineNo"+i).equals("")){
								lbean.setLineItemNo(Integer.parseInt(request.getParameter("lineNo"+i)));
							}
							if(request.getParameter("prID"+i)!=null && !request.getParameter("prID"+i).equals("")){
								lbean.setDocumentId(request.getParameter("prID"+i));
							}else{
								lbean.setDocumentId("");
							}
							if(request.getParameter("desc"+1)!=null && !request.getParameter("desc"+1).equals("")){
								lbean.setTransactionId(request.getParameter("desc"+1));
							}
							if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
								matService		=	new MsMatServiceHeaderSpTbl();
								matService.setMaterialServiceSpId(request.getParameter("matId"+i));
								
							}
							lbean.setMsMatServiceHeaderSpTbl(matService);
							if(request.getParameter("matDesc"+i)!=null && !request.getParameter("matDesc"+i).equals("")){
								lbean.setMaterialServiceDesc(request.getParameter("matDesc"+i));
							}
							if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
								lbean.setQuantity(Double.parseDouble(request.getParameter("quantity"+i)));
							}
							if(request.getParameter("Freequantity"+i)!=null && !request.getParameter("Freequantity"+i).equals("")){
								lbean.setFreeQuantity(Double.parseDouble(request.getParameter("Freequantity"+i)));
							}
							//pack
							if(request.getParameter("pack"+i)!=null && !request.getParameter("pack"+i).equals("")){
								lbean.setPack(Integer.parseInt(request.getParameter("pack"+i)));
							}else{
								lbean.setPack(0);
							}
							//Tot Qty
							if(request.getParameter("totQty"+i)!=null && !request.getParameter("totQty"+i).equals("")){
								lbean.setTotQty(Double.parseDouble(request.getParameter("totQty"+i)));
							}else{
								lbean.setTotQty(0.00);
							}
							if(request.getParameter("netPrice"+i)!=null && !request.getParameter("netPrice"+i).equals("")){
								lbean.setPrice(Double.parseDouble(request.getParameter("netPrice"+i)));
							}
							if(request.getParameter("amount"+i)!=null && !request.getParameter("amount"+i).equals("")){
								lbean.setAmount(Double.parseDouble(request.getParameter("amount"+i)));
							}
							if(request.getParameter("discount"+i)!=null && !request.getParameter("discount"+i).equals("")){
								lbean.setDiscountPercentage(Double.parseDouble(request.getParameter("discount"+i)));
							}
							if(request.getParameter("discountAmt"+i)!=null && !request.getParameter("discountAmt"+i).equals("")){
								lbean.setDiscountAmount(Double.parseDouble(request.getParameter("discountAmt"+i)));
							}
							if(request.getParameter("taxId"+i)!=null && !request.getParameter("taxId"+i).equals("")){
								mtax	=   new MasterTaxTbl();
								mtax.setTaxId(Integer.parseInt(request.getParameter("taxId"+i)));
							}
							lbean.setMasterTaxTbl(mtax);
							if(request.getParameter("vatPrice"+i)!=null && !request.getParameter("vatPrice"+i).equals("")){
								lbean.setVatPrice(Double.parseDouble(request.getParameter("vatPrice"+i)));
							}
							if(request.getParameter("subTotal"+i)!=null && !request.getParameter("subTotal"+i).equals("")){
								lbean.setSubTotal(Double.parseDouble(request.getParameter("subTotal"+i)));
							}
							//start of varshini
							if(request.getParameter("serviceTaxId"+i)!=null && !request.getParameter("serviceTaxId"+i).equals("")){
								servicetax = new MasterServiceTaxTbl();
								servicetax.setServiceTaxId(Integer.parseInt(request.getParameter("serviceTaxId"+i)));
							}
							lbean.setMasterServiceTaxTbl(servicetax);
							if(request.getParameter("serviceSubTotal"+i)!=null && !request.getParameter("serviceSubTotal"+i).equals("")) {
								lbean.setServiceSubTotal(Double.parseDouble(request.getParameter("serviceSubTotal"+i)));
							}
							if(request.getParameter("serviceVatPrice"+i)!=null && !request.getParameter("serviceVatPrice"+i).equals("")) {
								lbean.setServiceVatPrice(Double.parseDouble(request.getParameter("serviceVatPrice"+i)));
							}
							//end of varshini
							//serviceGstTot
							if(request.getParameter("serviceGstTot"+i)!=null && !request.getParameter("serviceGstTot"+i).equals("")) {
								lbean.setServiceSubTotal(Double.parseDouble(request.getParameter("serviceGstTot"+i)));
							}
							if(lbean.getQuantity()!=null && lbean.getPrice()!=null){
								lbean.setPoAmount(lbean.getQuantity()*lbean.getPrice());
							}else{
								lbean.setPoAmount(0.00);
							}
							if(request.getParameter("delDate"+i)!=null && !request.getParameter("delDate"+i).equals("")){
								lbean.setDeliveryDate((sdf.parse(request.getParameter("delDate"+i))));
							}
							if(request.getParameter("unitOfMeas"+i)!=null && !request.getParameter("unitOfMeas"+i).equals("")){
								uom		=	new MasterUomTbl();
								uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas"+i)));
							}
							lbean.setMasterUomTbl(uom);
							if(request.getParameter("matGrp"+i)!=null && !request.getParameter("matGrp"+i).equals("")){
								matSerGrp	=	new MasterMaterialGroupSpTbl();
								matSerGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrp"+i)));
							}
							lbean.setMasterMaterialGroupSpTbl(matSerGrp);
							if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
								loc		=	new MasterLocationTbl();
								loc.setLocationId(Integer.parseInt(request.getParameter("location"+i)));
							}
							lbean.setMasterLocationTbl(loc);
							if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equals("")){
								store	=	new MasterStoreTbl();
								store.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
							}
							lbean.setMasterStoreTbl(store);
							
							//added conditions to save each item wise cgst,sgst and igst values in purchase order item tbl by Ravi
							if(request.getParameter("sgstId"+i)!=null && !request.getParameter("sgstId"+i).equals("")){
								sgtt	=	new MasterGstTaxTbl();
								sgtt.setGstTaxId(Integer.parseInt(request.getParameter("sgstId"+i)));
								lbean.setSgstTaxId(sgtt);
							}
							if(request.getParameter("cgstId"+i)!=null && !request.getParameter("cgstId"+i).equals("")){
								cgtt	=	new MasterGstTaxTbl();
								cgtt.setGstTaxId(Integer.parseInt(request.getParameter("cgstId"+i)));
								lbean.setCgstTaxId(cgtt);
							}
							if(request.getParameter("igstId"+i)!=null && !request.getParameter("igstId"+i).equals("")){
								igtt	=	new MasterGstTaxTbl();
								igtt.setGstTaxId(Integer.parseInt(request.getParameter("igstId"+i)));
								lbean.setIgstTaxId(igtt);
							}
							if(request.getParameter("cgstAmt"+i)!=null && !request.getParameter("cgstAmt"+i).equals("")){
								lbean.setCgstServiceAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
							}else{
								lbean.setCgstServiceAmt(0.00);
							}
							if(request.getParameter("sgstAmt"+i)!=null && !request.getParameter("sgstAmt"+i).equals("")){
								lbean.setSgstServiceAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
							}else{
								lbean.setSgstServiceAmt(0.00);
							}
							if(request.getParameter("igstAmt"+i)!=null && !request.getParameter("igstAmt"+i).equals("")){
								lbean.setIgstServiceAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
							}else{
								lbean.setIgstServiceAmt(0.00);
							}
							
							if(request.getParameter("line"+i)!=null){
								lbean.setIsItemUpdated(true);
								updateItemFlag							=	util.update(lbean);
							}
							
							int conLen									=	0;
							if(request.getParameter("conditionTableLength"+i)!=null && !request.getParameter("conditionTableLength"+i).equals("")){
								conLen									=	Integer.parseInt(request.getParameter("conditionTableLength"+i));
							}
							for(int condIt=1;condIt<conLen;condIt++){
								if(request.getParameter("condType"+i+condIt) !=null && !request.getParameter("condType"+i+condIt).equalsIgnoreCase("") && request.getParameter("condTypeAmount"+i+condIt) !=null && !request.getParameter("condTypeAmount"+i+condIt).equals("")){
									PoitemConditionTbl conLine=new PoitemConditionTbl();
									MasterConditionTypesTbl conTypeLine=new MasterConditionTypesTbl();
									if(request.getParameter("condType"+i+condIt)!=null && !request.getParameter("condType"+i+condIt).equals("")){
										conTypeLine.setConditionTypesId(Integer.parseInt(request.getParameter("condType"+i+condIt)));
										conLine.setMasterConditionTypesTbl(conTypeLine);
									}
									if(request.getParameter("condTypeAmount"+i+condIt)!=null && !request.getParameter("condTypeAmount"+i+condIt).equals("")){
										conLine.setAmount(Double.parseDouble(request.getParameter("condTypeAmount"+i+condIt)));
									}
									if(request.getParameter("condTypeValue"+i+condIt)!=null && !request.getParameter("condTypeValue"+i+condIt).equals("")){
										conLine.setConditionValue(Double.parseDouble(request.getParameter("condTypeValue"+i+condIt)));
									}	
									conLine.setLineItemNo(Integer.parseInt(request.getParameter("lineItemCond"+i)));
									conLine.setPurchaseOrderTbl(bean);
									if(request.getParameter("conditionID"+i+condIt)!=null && !request.getParameter("conditionID"+i+condIt).equals("")){
										conLine.setPoitemConditionId(Integer.parseInt(request.getParameter("conditionID"+i+condIt)));		
									}
									if(conLine.getPoitemConditionId()!=null){
										util.update(conLine);
									}else{
										util.save(conLine);
									}
								}
							}
							PoitemAccountAssignmentTbl poAcc			=	new PoitemAccountAssignmentTbl();
							MasterCostCenterTbl cost					=	new MasterCostCenterTbl();
							MsMatServiceHeaderSpTbl matSer				=	new MsMatServiceHeaderSpTbl();
							MasterUomTbl aUom							=	new MasterUomTbl();
							MasterGlAccountTbl glAcc					=	new MasterGlAccountTbl();
							poAcc.setMasterAccountAssignmentTbl(lbean.getMasterAccountAssignmentTbl());
							poAcc.setCoArea(request.getParameter("coarea"+i));
							if(request.getParameter("lineItemAccount"+i)!=null && !request.getParameter("lineItemAccount"+i).equals("")){
								poAcc.setLineItemNo(Integer.parseInt(request.getParameter("lineItemAccount"+i)));
								if(request.getParameter("costID"+i)!=null && !request.getParameter("costID"+i).equals("")){
									cost.setCostCenterId(Integer.parseInt(request.getParameter("costID"+i)));
									poAcc.setMasterCostCenterTbl(cost);
								}
								if(request.getParameter("glAccount"+i)!=null && !request.getParameter("glAccount"+i).equals("")){
									glAcc.setGlAccountId(Long.parseLong(request.getParameter("glAccount"+i)));
									poAcc.setMasterGlAccountTbl(glAcc);
								}
								if(request.getParameter("grossPrice"+i)!=null && !request.getParameter("grossPrice"+i).equals("")){
									poAcc.setGrossPrice(Double.parseDouble(request.getParameter("grossPrice"+i)));
								}				
								if(request.getParameter("uuom"+i)!=null && !request.getParameter("uuom"+i).equals("")){
									aUom.setUomId(Integer.parseInt(request.getParameter("uuom"+i)));
									poAcc.setMasterUomTbl(aUom);
								}
								if(request.getParameter("txtRow1"+i)!=null && !request.getParameter("txtRow1"+i).equals("")){
									matSer.setMaterialServiceSpId(request.getParameter("txtRow1"+i));
									poAcc.setMsMatServiceHeaderSpTbl(matSer);
								}
								poAcc.setPurchaseOrderTbl(bean);		
								if(request.getParameter("costExtSerQuantity"+i)!=null && !request.getParameter("costExtSerQuantity"+i).equals("")){
									poAcc.setQuantity(Integer.parseInt(request.getParameter("costExtSerQuantity"+i)));
								}else{
									if(request.getParameter("assetQuantity"+i) !=null && !request.getParameter("assetQuantity"+i).equals("")){
										poAcc.setQuantity(Integer.parseInt(request.getParameter("assetQuantity"+i)));
									}
								}
								if(request.getParameter("accountAssgnID"+i)!=null && !request.getParameter("accountAssgnID"+i).equals("")){
									poAcc.setPoitemAccountAssignmentId(Integer.parseInt(request.getParameter("accountAssgnID"+i)));	
									util.update(poAcc);
								}else{
									util.save(poAcc);
								}
							}
					  }else{
							lbean.setIsItemUpdated(false);
							if(request.getParameter("cancelReason"+i)!=null && !request.getParameter("cancelReason"+i).equals("")) {
								cancelReason = request.getParameter("cancelReason"+i);
							}
							PurchaseOrderItemTbl purchaseOrderItemTbl	=	(PurchaseOrderItemTbl)util.getObjectWithTwoConditions("PurchaseOrderItemTbl","purchaseOrderTbl.poId", request.getParameter("poID"+i),"lineItemNo", request.getParameter("lineNo"+i));
							if(purchaseOrderItemTbl!=null){
								purchaseOrderItemTbl.setIsDelete((byte)1);
								purchaseOrderItemTbl.setIsItemUpdated(false);
								purchaseOrderItemTbl.setCancelReason(cancelReason);
								purchaseOrderItemTbl.setCancelledDate(resultdate);
								purchaseOrderItemTbl.setCancelledBy(genBy);
								updateItemFlag	=	util.update(purchaseOrderItemTbl);
							}	
							
					   }
					}
				}
				if(updateFlag && updateItemFlag){
					request.setAttribute("status","Purchase Order Updated Successfully with id:-"+bean.getPoId());
				}else{
					request.setAttribute("status","Failed to Update Purchase Order with id:-"+bean.getPoId());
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
	 * @return message
	 * @throws Exception
	 */
	public ActionForward printPO(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String forward = "success";
		try{
			String poId 								= 	request.getParameter("tempId");
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				request.setAttribute("fromDate",request.getParameter("fromDate"));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				request.setAttribute("toDate",request.getParameter("toDate"));
			}
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("") && request.getParameter("requestFrom").equalsIgnoreCase("PoReprint")){
				forward = "poReprint";
			}
			Random random = new Random();
			int random4Digits = random.nextInt(9000)+1000;

			PurchaseOrderTbl pbean 	= 	null;
			pbean					=	dao.searchPurchaseOrderHeader(poId);
			String termsCond		=	"";
			String vendorName		=	"";
			String vendorGST		=	"";
			DecimalFormat df 		= 	new DecimalFormat("#0.00");
			SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
			String genDate		=	"";
			if(pbean!=null && pbean.getGeneratedDate()!=null){
				genDate = sd.format(pbean.getGeneratedDate());
			}
			ArrayList polist 		= 	dao.searchPurchaseorderItemList(poId);
			Document document 		= 	new Document(PageSize.A4, 50, 50, 30, 30);
			String str 				= 	request.getRealPath("/");
			str 					= 	str+"/Prints/"+random4Digits+"PO"+poId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			
			document.open();
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa1 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);
			n1M1.addElement(pa1);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
			document.add(new Paragraph("\n"));
			float[] widths1={0.70f,0.30f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			Paragraph a3 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a4 =	new  Paragraph("Date:"+genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			a4.setAlignment(Paragraph.ALIGN_RIGHT);
			table1.addCell(a3);
			table1.addCell(a4);
			
			Paragraph a5 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a6 =	new  Paragraph("PO NO :"+poId,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a5);
			table1.addCell(a6);
			
			Paragraph a8 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a8);
			document.add(table1);
			document.add(new Paragraph("\n"));
			
			if(pbean!=null && pbean.getMasterVendorTbl()!=null && pbean.getMasterVendorTbl().getVendorDesc()!=null){
				vendorName = pbean.getMasterVendorTbl().getVendorDesc();
			}
			if(pbean!=null && pbean.getMasterVendorTbl()!=null && pbean.getMasterVendorTbl().getTinNo()!=null){
				vendorGST = "(GSTIN No. : "+pbean.getMasterVendorTbl().getTinNo()+" )";
			}
			Paragraph pa10 = new Paragraph(""+vendorName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pa10.setAlignment(Element.ALIGN_CENTER);
			document.add(pa10);
			Paragraph pa2 = new Paragraph("");
			if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
				 pa2 = new Paragraph(""+vendorGST,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			}
			pa2.setAlignment(Element.ALIGN_CENTER);
			document.add(pa2);
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("Dear Sir,",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK)));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\t\t\t\t\t\t\t\t\t\t\t\t\t Sub :- Supply of items required for our hospital",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK)));
			document.add(new Paragraph("\t\t\t\t\t\t\t\t\t\t\t\t\t We are pleased to place purchase orders for supply of the following items.",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK)));
			
	
			document.add(new Paragraph("\n"));
			
			PdfPTable table8;
			PdfPTable table3;
			PdfPTable tableEmpty;
			if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
				float[] widths111={0.13f,0.3f,0.160f,0.180f,0.180f,0.180f,0.180f,0.200f,0.180f,0.175f,0.175f,0.200f,0.200f,0.190f,0.200f,0.190f,0.200f,0.200f};
				float[] emptyWidths={0.13f,0.3f,0.160f,0.180f,0.180f,0.180f,0.180f,0.200f,0.180f,0.175f,0.175f,0.400f,0.390f,0.390f,0.200f};
				 table8 = new PdfPTable(widths111);
				table8.setWidthPercentage(100);
				table3 = new PdfPTable(widths111);
				table3.setWidthPercentage(100);
				tableEmpty = new PdfPTable(emptyWidths);
				tableEmpty.setWidthPercentage(100);
			}else{
				float[] widths11={0.13f,0.3f,0.160f,0.160f,0.120f,0.200f,0.140f,0.230f,0.160f,0.200f,0.155f,0.200f,0.125f,0.200f};
				table8 = new PdfPTable(widths11);
				table8.setWidthPercentage(100);
				table3 = new PdfPTable(widths11);
				table3.setWidthPercentage(100);
				tableEmpty = new PdfPTable(widths11);
				tableEmpty.setWidthPercentage(100);
			}
			
			
			PdfPCell  e1 = new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("Material Desc",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Qty",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e31 = new PdfPCell(new Paragraph("Free Qty",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e32 = new PdfPCell(new Paragraph("Pack",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e33 = new PdfPCell(new Paragraph("Tot Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Rate/Unit" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Amt(Rs)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Dis(%)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Dis Amt(Rs)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  e8,e10,e11,e13,e14 = null,e15 = null,e16 = null,e17=null;
			if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
				  e17 = new PdfPCell(new Paragraph("HSN Code",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				  e8 = new PdfPCell(new Paragraph("%",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				  e10 = new PdfPCell(new Paragraph("Amt" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				  e11 = new PdfPCell(new Paragraph("(%)",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				  e13 = new PdfPCell(new Paragraph("Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				  e14 = new PdfPCell(new Paragraph("(%)",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				  e15 = new PdfPCell(new Paragraph("Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				  e16 = new PdfPCell(new Paragraph("Tot Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				  e17.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  e14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  e15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  e16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				  e1.disableBorderSide(Rectangle.TOP);
				  e2.disableBorderSide(Rectangle.TOP);
				  e3.disableBorderSide(Rectangle.TOP);
				  e31.disableBorderSide(Rectangle.TOP);
				  e32.disableBorderSide(Rectangle.TOP);
				  e33.disableBorderSide(Rectangle.TOP);
				  e4.disableBorderSide(Rectangle.TOP);
				  e5.disableBorderSide(Rectangle.TOP);
				  e6.disableBorderSide(Rectangle.TOP);
				  e7.disableBorderSide(Rectangle.TOP);
				  e17.disableBorderSide(Rectangle.TOP);
				  e16.disableBorderSide(Rectangle.TOP);
			}else{
				  e8 = new PdfPCell(new Paragraph("VAT Tax(%)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				  e10 = new PdfPCell(new Paragraph("Value With VAT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				  e11 = new PdfPCell(new Paragraph("Serv Tax(%)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				  e13 = new PdfPCell(new Paragraph("Serv Tax Value With VAT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
				  
			}
			
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e31.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e32.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e33.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
			table8.addCell(e1);
			table8.addCell(e2);
			if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
			table8.addCell(e17);//hsn code
			}
			table8.addCell(e3);
			table8.addCell(e31);
			table8.addCell(e32);
			table8.addCell(e33);
			table8.addCell(e4);
			table8.addCell(e5);
			table8.addCell(e6);
			table8.addCell(e7);
			table8.addCell(e11);
			table8.addCell(e13);
			
			table8.addCell(e8);
			table8.addCell(e10);
			if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
			table8.addCell(e14);
			table8.addCell(e15);
			table8.addCell(e16);
				PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				d1.disableBorderSide(Rectangle.BOTTOM);
				cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(cg);
				tableEmpty.addCell(sg);
				tableEmpty.addCell(ig);
				tableEmpty.addCell(d1);
				document.add(tableEmpty);
				  
			}
			document.add(table8);
		
			if(polist!=null && polist.size()>0){
					java.util.Iterator it 		= 	polist.iterator();
					PurchaseOrderItemTbl bean 	= 	null;
					int i 						=	1;
					double 		totalAmt    	= 	0.00; 
					Integer 	pack     		= 	0; 
					double  	discAmt   		=	0.00;
					double  	grandTotal   	=	0.00;
					double  	grandDisc   	=	0.00;
					double  	grandVat   		=	0.00;
					double  	grandServTax   	=	0.00;
					double  	grandFinal   	=	0.00;
					double 		frieght 		=	0.00;
					double		handlingCharges	=	0.00;
					//added declaration to save cgst,sgst and igst grandtotals		
					double 		grandSgstFinal	=	0.00;		
					double 		grandCgstFinal	=	0.00;		
					double 		grandIgstFinal	= 	0.00;
					while(it.hasNext()){
						String matDesc		=	"";
						double quantity		=	0.0;
						double freeQty		=	0.0;
						double totQty   	= 	0.0;
						double rate			=	0.0;
						double amt			=	0.0;
						double disPer		=	0.0;
						double discAmt1 	=	0.0;
						double vatTax		=	0.0;
						double vamt			=	0.0;
						double valueWithVat =	0.0;
						double serviceTax	=	0.0;
						double serAmt		=	0.0;
						double serviceValue1=	0.0;
						double total		=	0;
						//added declarations to display sgst,cgst and igst id's and amounts in prints 		
									
						double sgstTax 		=   0.0;		
						double sgstamt 		=   0.0;		
						double cgstTax 		=   0.0;		
						double cgstamt 		=   0.0;		
						double igstamt		=	0.0;		
						double igstTax		=	0.0;		
						double totgstval	=   0.0;
						bean 				= 	(PurchaseOrderItemTbl)it.next();
						//mat desc
						if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
							matDesc	=	bean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}	
						//quantity
						if(bean.getQuantity()!=null){
							quantity	=	bean.getQuantity();
						}
						if(bean.getFreeQuantity()!=null){
							freeQty	=	bean.getFreeQuantity();
						}
						if(bean.getPack()!=null){
							pack	=	bean.getPack();
						}
						if(bean.getTotQty()!=null){
							totQty	=	bean.getTotQty();
						}
						//rate
						if(bean.getPrice()!=null){
							rate	=	bean.getPrice();
						}
						//amt
						if(bean.getAmount()!=null){
							amt =bean.getAmount();
						}
						//discount %
						if(bean.getDiscountPercentage()!=null){
							disPer	=	bean.getDiscountPercentage();
						}
						//Discount Amt
						if(bean.getDiscountAmount()!=null){
							discAmt1 = bean.getDiscountAmount();
						}
						//vat tax %
						if(bean.getMasterTaxTbl()!=null && bean.getMasterTaxTbl().getTaxRate()!=null){
							vatTax = bean.getMasterTaxTbl().getTaxRate();
						}
						//vat amt
						if(bean.getVatPrice()!=null){
							vamt = bean.getVatPrice();
						}
						//value with vat
						if(bean.getSubTotal()!=null){
							valueWithVat = bean.getSubTotal();
						}
						//service tax
						if(bean.getMasterServiceTaxTbl()!=null && bean.getMasterServiceTaxTbl().getServiceTaxRate()!=null){
							serviceTax = bean.getMasterServiceTaxTbl().getServiceTaxRate();
						}
						if(bean.getServiceVatPrice()!=null){
							serAmt = bean.getServiceVatPrice();
						 }
						//service value
						if(bean.getServiceSubTotal() !=null ){
							serviceValue1 = bean.getServiceSubTotal();
						}
						//added condtion to display sgst,cgst and igst percents and amounts		
						//sgst		
						if(bean.getSgstTaxId()!=null && bean.getSgstTaxId().getGstTaxId()!=null){		
							sgstTax 	= 	bean.getSgstTaxId().getTaxRate();		
						}		
						if(bean.getSgstServiceAmt()!=null && bean.getSgstServiceAmt()>0){		
							sgstamt		=	bean.getSgstServiceAmt();		
						}		
						//cgst		
						if(bean.getCgstTaxId()!=null && bean.getCgstTaxId().getGstTaxId()!=null){		
							cgstTax 	=	bean.getCgstTaxId().getTaxRate();		
						}		
						if(bean.getCgstServiceAmt()!=null && bean.getCgstServiceAmt()>0){		
							cgstamt		=	bean.getCgstServiceAmt();		
						}		
								
						//Igst		
						if(bean.getIgstTaxId()!=null && bean.getIgstTaxId().getGstTaxId()!=null){		
							igstTax 	=	bean.getIgstTaxId().getTaxRate();		
						}		
						if(bean.getIgstServiceAmt()!=null && bean.getIgstServiceAmt()>0){		
							igstamt		=	bean.getIgstServiceAmt();		
						}
						if(bean.getPrice()!=null && bean.getQuantity()!=null){
							total 						= 	bean.getPrice() * bean.getQuantity();
							totalAmt 					= 	totalAmt + (total-discAmt);	
						}
						if(i==1){
							frieght 	=	0.00;
							if(bean.getPurchaseOrderTbl().getOtherCharges()!=null && bean.getPurchaseOrderTbl().getOtherCharges()!=0.0){
								frieght 	=	bean.getPurchaseOrderTbl().getOtherCharges();
							}
							handlingCharges	=	0.00;
							if(bean.getPurchaseOrderTbl().getHandlingCharges()!=null && bean.getPurchaseOrderTbl().getHandlingCharges()>0){
								handlingCharges 	=	bean.getPurchaseOrderTbl().getHandlingCharges();
							}
						}
						discAmt		=	discAmt1;
						grandTotal = grandTotal+total;
						grandDisc = grandDisc+discAmt1;
						grandVat = grandVat+vamt;
						grandServTax = grandServTax+serAmt;
						grandSgstFinal = grandSgstFinal+sgstamt;		
						grandCgstFinal = grandCgstFinal+cgstamt;		
						grandIgstFinal = grandIgstFinal+igstamt;		
						totgstval	   = (total-discAmt+sgstamt+cgstamt+igstamt);		
								
						//hsncode		
						String hsnCode="";		
						if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !bean.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){		
							hsnCode = bean.getMsMatServiceHeaderSpTbl().getHsnCode().toString();		
						}
						PdfPCell f0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f1 =	new PdfPCell(new  Paragraph(""+matDesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f11 = null;		
						//if(bean.getSgstServiceAmt()!=null && bean.getSgstServiceAmt()>=0){		
						if(bean.getSgstTaxId()!=null || bean.getIgstTaxId()!=null){		
							 f11 =	new PdfPCell(new  Paragraph(""+hsnCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));		
						}
						PdfPCell f2 =	new PdfPCell(new  Paragraph(""+quantity,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f21 =	new PdfPCell(new  Paragraph(""+freeQty,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f22 =	new PdfPCell(new  Paragraph(""+pack,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f23 =	new PdfPCell(new  Paragraph(""+totQty,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f3 =	new PdfPCell(new  Paragraph(""+rate,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f4 =	new PdfPCell(new  Paragraph(""+df.format(amt+discAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f5 =	new PdfPCell(new  Paragraph(""+disPer,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f6 =	new PdfPCell(new  Paragraph(""+df.format(discAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						PdfPCell f7,f9,f10,f12,f13 = null,f14 = null,f15 = null;
						
						if(bean.getSgstTaxId()!=null || bean.getIgstTaxId()!=null){
							 f7 =	new PdfPCell(new  Paragraph(""+sgstTax,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							 f9 =	new PdfPCell(new  Paragraph(""+df.format(sgstamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							 f10 =	new PdfPCell(new  Paragraph(""+cgstTax,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							 f12 =	new PdfPCell(new  Paragraph(""+df.format(cgstamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							 
							 f13 =	new PdfPCell(new  Paragraph(""+igstTax,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							 f14 =	new PdfPCell(new  Paragraph(""+df.format(igstamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							 f15 =	new PdfPCell(new  Paragraph(""+df.format(totgstval),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							
							 f11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							 f13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							 f14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
							 f15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						}else{
							 f7 =	new PdfPCell(new  Paragraph(""+vatTax,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							 f9 =	new PdfPCell(new  Paragraph(""+df.format(valueWithVat),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							 f10 =	new PdfPCell(new  Paragraph(""+serviceTax,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
							 f12 =	new PdfPCell(new  Paragraph(""+df.format(serviceValue1),FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
						}
						f0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f23.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						f12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						
						table3.addCell(f0);
						table3.addCell(f1);
					if(bean.getSgstTaxId()!=null || bean.getIgstTaxId()!=null){
						table3.addCell(f11); 
					}
						table3.addCell(f2);
						table3.addCell(f21);
						table3.addCell(f22);
						table3.addCell(f23);
						table3.addCell(f3);
						table3.addCell(f4);
						table3.addCell(f5);
						table3.addCell(f6);
						
						table3.addCell(f10);
						table3.addCell(f12);
						table3.addCell(f7);
						table3.addCell(f9);
						if(bean.getSgstTaxId()!=null || bean.getIgstTaxId()!=null){
							table3.addCell(f13);
							table3.addCell(f14);
							table3.addCell(f15);
							 
						}
						i++;
					}
					if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
						grandFinal = (grandTotal-grandDisc)+grandCgstFinal+grandSgstFinal+grandIgstFinal;	
					}else{
						grandFinal = (grandTotal-grandDisc)+grandVat+grandServTax;
					}
					document.add(table3);
					document.add(new Paragraph("\n"));
					
					float[] widthsDR1={0.40f,0.30f,0.15f};
					PdfPTable table21 = new PdfPTable(widthsDR1);        
					table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table21.setWidthPercentage(100);
					
					PdfPCell  m11  =new PdfPCell(new Paragraph("1.Free delivery at our hospital",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  m21  =new PdfPCell(new Paragraph("Total Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					m31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					m31.disableBorderSide(Rectangle.BOX);
					m21.disableBorderSide(Rectangle.BOX);
					m11.disableBorderSide(Rectangle.BOX);
					table21.addCell(m11);
					table21.addCell(m21);
					table21.addCell(m31);
					
					PdfPCell  n11 =new PdfPCell(new Paragraph("2.Delivery: Immediate",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell  n21 =new PdfPCell(new Paragraph("DiscountAmount(Rs) ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell  n31 =new PdfPCell(new Paragraph(""+df.format(grandDisc),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					n31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					n31.disableBorderSide(Rectangle.BOX);
					n21.disableBorderSide(Rectangle.BOX);
					n11.disableBorderSide(Rectangle.BOX);
					table21.addCell(n11);
					table21.addCell(n21);
					table21.addCell(n31);
					PdfPCell n2;
					PdfPCell  n3;
					PdfPCell  n1 =new PdfPCell(new Paragraph("3.Our DL No.TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
						  n2 =new PdfPCell(new Paragraph("CGST Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}else{
						  n2 =new PdfPCell(new Paragraph("VAT Amount(Rs) ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}
					if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
							n3 =new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}else{
						 n3 =new PdfPCell(new Paragraph(""+df.format(grandVat),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}
					n3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					n3.disableBorderSide(Rectangle.BOX);
					n2.disableBorderSide(Rectangle.BOX);
					n1.disableBorderSide(Rectangle.BOX);
					table21.addCell(n1);
					table21.addCell(n2);
					table21.addCell(n3);
					PdfPCell o1, o2,o3;
					if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
						o1 =new PdfPCell(new Paragraph("4.Our GSTIN: 36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					}else{
						o1 =new PdfPCell(new Paragraph("4.Our Tin No: 36899324650",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					}
					
					if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
						  o2 =new PdfPCell(new Paragraph("SGST Amount(Rs) ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}else{
						  o2 =new PdfPCell(new Paragraph("Service Tax Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}
					if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
						o3 =new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}else{
						  o3 =new PdfPCell(new Paragraph(""+df.format(grandServTax),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					}
					o3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table21.addCell(o1);
					table21.addCell(o2);
					table21.addCell(o3);
					
					//added code to display total Igst amount
					if(pbean!=null && (pbean.getSgSTAmt()!=null || pbean.getIgSTAmt()!=null)){
						PdfPCell ppp11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell ppp21  =new PdfPCell(new Paragraph("IGST Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell ppp31  =new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						ppp31.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
						ppp31.disableBorderSide(Rectangle.BOX);
						ppp21.disableBorderSide(Rectangle.BOX);
						ppp11.disableBorderSide(Rectangle.BOX);
						table21.addCell(ppp11);
						table21.addCell(ppp21);
						table21.addCell(ppp31);
					}
					
					PdfPCell ppp1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell ppp2  =new PdfPCell(new Paragraph("Handling Charges",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell ppp3  =new PdfPCell(new Paragraph(""+df.format(handlingCharges),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					ppp3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					ppp3.disableBorderSide(Rectangle.BOX);
					ppp2.disableBorderSide(Rectangle.BOX);
					ppp1.disableBorderSide(Rectangle.BOX);
					table21.addCell(ppp1);
					table21.addCell(ppp2);
					table21.addCell(ppp3);
					
					PdfPCell pp1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell pp2  =new PdfPCell(new Paragraph("Frieght",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell pp3  =new PdfPCell(new Paragraph(""+df.format(frieght),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					pp3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					pp3.disableBorderSide(Rectangle.BOX);
					pp2.disableBorderSide(Rectangle.BOX);
					pp1.disableBorderSide(Rectangle.BOX);
					table21.addCell(pp1);
					table21.addCell(pp2);
					table21.addCell(pp3);
					
					PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
					PdfPCell p2  =new PdfPCell(new Paragraph("Po Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					PdfPCell p3  =new PdfPCell(new Paragraph(""+df.format(grandFinal+frieght+handlingCharges),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
					p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					p3.disableBorderSide(Rectangle.BOX);
					p2.disableBorderSide(Rectangle.BOX);
					p1.disableBorderSide(Rectangle.BOX);
					table21.addCell(p1);
					table21.addCell(p2);
					table21.addCell(p3);
					
					document.add(table21);
			}
			document.add(new Paragraph("\n"));
			if(pbean!=null && pbean.getTermsAndConditions()!=null && !pbean.getTermsAndConditions().equals("") ){
				document.add(new Paragraph("Terms & Conditions"));
				//terms and conditions
				termsCond = pbean.getTermsAndConditions();
				float[] widths4={0.9f};
				PdfPTable table4 = new PdfPTable(widths4);
				table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table4.setWidthPercentage(100);
				Paragraph tb4 = new Paragraph(""+termsCond,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				tb4.setAlignment(PdfPCell.ALIGN_LEFT);
				table4.addCell(tb4);
				document.add(table4);
				
				String header="Please accept and acknowledge the same.";
				Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				pForm.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(pForm);
			}
			document.add(new Paragraph("\n"));
		
			Paragraph pForm11			=	new Paragraph("Thanking You" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			pForm11.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(pForm11);
			document.add(new Paragraph("",FontFactory.getFont(FontFactory.COURIER_BOLD,11)));
			
			Paragraph pForm2			=	new Paragraph(util.getHospitalFullName() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.BOLD,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(pForm2);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			Paragraph pForm3			=	new Paragraph("Authorized Signatory" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,13,Font.BOLD,Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(pForm3);
			document.close();
			response.setContentType("APPLICATION/pdf");
			request.setAttribute("printPoId",random4Digits+"-"+poId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed to print purchase order");
		}
		request.setAttribute("Display","nodisplay");
		return mapping.findForward(forward);
	}
	public ActionForward poReprintSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<PurchaseOrderTbl> list	=	new ArrayList<PurchaseOrderTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.poReprintSearch(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();//episode.size(); // number of episodes that match search criterion should be returned
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 				=null;
			if(list!=null && list.size()>0){
				for(PurchaseOrderTbl l : list) {
					row 				= 	new JsonArray();
					row.add(new JsonPrimitive(l.getPoId()));
					row.add(new JsonPrimitive(l.getMasterVendorTbl().getVendorDesc()));
					row.add(new JsonPrimitive(l.getAmount()));//net amount(total amount-discountamount+vatamount+servicetaxamount+freight)
					row.add(new JsonPrimitive(l.getGeneratedBy()));
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
					data.add(row);
				}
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//Added by varshini for omega 
	public ActionForward searchPreviousMaterialMrpSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Collection<PurchaseOrderItemTbl> list			=	null;
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		SimpleDateFormat tsdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String matId="";
		
		if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
			matId = request.getParameter("materialId");
		}
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSFS(pageNo, 10,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,matId);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			JsonObject jsonResponse 							= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			if(list!=null && list.size()>0){
				for(PurchaseOrderItemTbl l : list) {
					JsonArray row 	= 	new JsonArray();
					if(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){ //mat id
						row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){ //mat name
						row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialDesc().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getPurchaseOrderTbl().getMasterVendorTbl()!=null){//vendor
						row.add(new JsonPrimitive(l.getPurchaseOrderTbl().getMasterVendorTbl().getVendorDesc().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getPrice()!=null){//mrp
						row.add(new JsonPrimitive(l.getPrice().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getPurchaseOrderTbl().getGeneratedTime()!=null){//generated date
						row.add(new JsonPrimitive(tsdf.format((Date)l.getPurchaseOrderTbl().getGeneratedTime())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getCgstTaxId()!=null && !l.getCgstTaxId().equals("")){
						row.add(new JsonPrimitive(l.getCgstTaxId().getTaxRate().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getSgstTaxId()!=null && !l.getSgstTaxId().equals("")){
						row.add(new JsonPrimitive(l.getSgstTaxId().getTaxRate().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getIgstTaxId()!=null && !l.getIgstTaxId().equals("")){
						row.add(new JsonPrimitive(l.getIgstTaxId().getTaxRate().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getDiscountPercentage()!=null){
						row.add(new JsonPrimitive(l.getDiscountPercentage().toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					data.add(row);
				}
				list.clear();
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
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
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
	}
	//added by saipriya for auto po
	public ActionForward saveAutoPo(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		autoPoIndentVO bean		=  	null;
		ArrayList<autoPoIndentVO>	al	= new ArrayList<autoPoIndentVO>();
		HttpSession session			    =	request.getSession(false);
		UserProfilesTbl user		    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				    =	util.getDoctorFullName(user.getEmpDetailsTbl());
		long serverTime 			    =	System.currentTimeMillis();
		java.util.Date resultdate 	    =	new java.util.Date(serverTime);
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				int totRows							=	0;
				totRows								=	Integer.parseInt(request.getParameter("servicePackageRateTblLength"));
				synchronized (this) {
					
						if(totRows != 0) {
						for(int i=1;i<=totRows;i++) {
							bean	=	new 	autoPoIndentVO();
							if(request.getParameter("checkVal"+i)!=null && request.getParameter("checkVal"+i).equalsIgnoreCase("on")){
								
								if(request.getParameter("materialId"+i) != null && !request.getParameter("materialId"+i).equals("")) {
									bean.setMaterialServiceSpId(request.getParameter("materialId"+i));
								}
								if(request.getParameter("materialDesc"+i) != null && !request.getParameter("materialDesc"+i).equals("")) {
									bean.setMaterialDesc(request.getParameter("materialDesc"+i));
								}
								if(request.getParameter("uom"+i) != null && !request.getParameter("uom"+i).equals("")) {
									bean.setUomDesc(request.getParameter("uom"+i));
								}
								if(request.getParameter("actualQty"+i) != null && !request.getParameter("actualQty"+i).equals("")) {
									bean.setTotInventoryQty(request.getParameter("actualQty"+i));
								}
								if(request.getParameter("minQty"+i) != null && !request.getParameter("minQty"+i).equals("")) {
									bean.setMinQtyInReOrder(request.getParameter("minQty"+i));
									int a=0;
									int b=0;
									int c=0;
									a=Integer.parseInt(request.getParameter("minQty"+i));
									b=Integer.parseInt(request.getParameter("actualQty"+i));
									c=a-b;
									bean.setReqQtyCalu(c);
								}
								if(request.getParameter("materialGrpSpId"+i) != null && !request.getParameter("materialGrpSpId"+i).equals("")) {
									bean.setMaterialGroupSpId(request.getParameter("materialGrpSpId"+i));
								}
								bean.setLocationId(request.getParameter("location"));
								bean.setStoreId(request.getParameter("store"));
								
								al.add(bean);
								}
							}
						}
					}
				}
			if(al!=null && al.size()>0){
				request.setAttribute("autoListOfPoItems",al);
				request.setAttribute("autoPoUserName",genBy);
				request.setAttribute("autoPoGenDate",resultdate);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("poRedirect");
	}
}