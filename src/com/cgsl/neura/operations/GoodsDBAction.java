package com.cgsl.neura.operations;

import java.io.File;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Session;
import org.hibernate.exception.ConstraintViolationException;

import com.cgsl.neura.bean.GoodsInventoryReceivedInputVO;
import com.cgsl.neura.bean.GoodsIssueHeaderTbl;
import com.cgsl.neura.bean.GoodsIssueItemTbl;
import com.cgsl.neura.bean.GoodsReceiveHeaderTbl;
import com.cgsl.neura.bean.GoodsReceiveItemTbl;
import com.cgsl.neura.bean.GrGiTpCancellationTbl;
import com.cgsl.neura.bean.GrGiTpReturnTbl;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.ItemWiseReturnHeaderTbl;
import com.cgsl.neura.bean.ItemWiseReturnTbl;
import com.cgsl.neura.bean.MasterAccountKeyTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterGstTaxTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGeneralTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterMaterialStoreTbl;
import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.bean.MasterMovementTypeTbl;
import com.cgsl.neura.bean.MasterProfitCenterTbl;
import com.cgsl.neura.bean.MasterStockTypeTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.MasterValuationClassTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MaterialDocumentId;
import com.cgsl.neura.bean.MmfiTransactionPostingTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PurchaseOrderItemTbl;
import com.cgsl.neura.bean.ReservationItemTbl;
import com.cgsl.neura.bean.TransferPostingHeaderTbl;
import com.cgsl.neura.bean.TransferPostingItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.NeuraConstants;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})	
public class GoodsDBAction  extends DispatchAction {
	org.apache.log4j.Logger log					=	Logger.getLogger(GoodsDBAction.class);
	Utility util 								=	Utility.getInstance();
	GoodsDAO  dao                               =   new GoodsDAO();
  public ActionForward fetchGoodsReceived(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	  		ArrayList list                      = null;
	  		ArrayList stokeTypeList             = null; 
	  		ArrayList movementTypeList          = null;
	  		ArrayList inventoryVendorList       = null;
		try {
			HttpSession sessobj 				=	request.getSession(false);
			GoodsInventoryReceivedInputVO bean 	=	(GoodsInventoryReceivedInputVO) form;

			if(request.getParameter("transaction").equals("Goods Receive")) {
				list 							=	dao.fetGoods(bean.getPoid());
				if(list!=null &&  list.size()>0){
					sessobj.setAttribute("gdsreceived", list);
					sessobj.setAttribute("invoiceno", new String("" + bean.getPoid()));
					for(int i=0;i<list.size();i++){
						GoodsInventoryReceivedInputVO p	=	(GoodsInventoryReceivedInputVO)	list.get(i);
						request.setAttribute("vendId", p.getVendorid());
						break;
					}
				}else{
					 request.setAttribute("mess","No Records Found");
				}
				
				sessobj.setAttribute("transactionitem", "Goods Receive");
				sessobj.setAttribute("transactionspecification","Goods Receive");
				sessobj.setAttribute("refdoctype", "Purchase Order");
				sessobj.setAttribute("invoiceno",new String("" + bean.getPoid()));
			}
			stokeTypeList						=	dao.getStokeTypeList();
			if(stokeTypeList!=null && stokeTypeList.size()>0){
				sessobj.setAttribute("StockTypeList", stokeTypeList);
			}
			movementTypeList       				=	dao.getmovementTypeList(bean.getTransaction());
			if(movementTypeList!=null && movementTypeList.size()>0){
				sessobj.setAttribute("MovementTypeList", movementTypeList);
			}
			inventoryVendorList	=	dao.getVendorList();
			if(inventoryVendorList!=null && inventoryVendorList.size()>0){
				sessobj.setAttribute("InventoryVendorList", inventoryVendorList);
			}
		
	} catch (Exception e) {
		util.printStackTraceMessage(e);
		log.error(e);
	}
		return mapping.findForward("success");
}
  
  public ActionForward saveGoodsReceive(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception {
  		String rectId		=	"";
  		String EmpCode      =   "";
  		try {
  			TokenProcessor tp		=	TokenProcessor.getInstance();
  			if(tp.isTokenValid(request,true)) {
  				GoodsInventoryReceivedInputVO bean  	=	(GoodsInventoryReceivedInputVO) form;
  				HttpSession session		  	 =	request.getSession(false);
  				UserProfilesTbl user	     =	(UserProfilesTbl)session.getAttribute("LoginDetails");
  				String genBy				 =	user.getUserName()+"-";
  				Integer storeIdforloginuser  = 0;
  				if(user.getMasterStoreTbl()!=null){
  					storeIdforloginuser  =  user.getMasterStoreTbl().getStoreId();
  				}
  				if(user.getEmpDetailsTbl()!=null ){
  					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
  				}
  				if(user!=null){
  				  EmpCode=user.getEmpDetailsTbl().getEmpCode();
  				}
  				Date date											=	new Date(System.currentTimeMillis());  
  				int year 											=	Calendar.getInstance().get(Calendar.YEAR);
  				/** -------------- saving Goods Header Table----------------- */
  				MasterMovementTypeTbl  mmt                          =   null;
  				MasterStockTypeTbl mst                              =   null; 
  				MsMatServiceHeaderSpTbl mmsh                	 	=   null;
  				MasterMaterialGroupSpTbl msmg                  		=   null;
  				MasterLocationTbl   mlt                             =   null;
  				MasterUomTbl      mut                               =   null;
  				MasterVendorTbl   mvt                               =   null;
  				MasterValuationClassTbl mct                         =   null;
  				GoodsReceiveHeaderTbl    goodsHeader                =	new GoodsReceiveHeaderTbl();
  				if(bean.getPoid()!=null && !bean.getPoid().equalsIgnoreCase("")){
  					goodsHeader.setDocumentId(bean.getPoid());
  				}else{
  					goodsHeader.setDocumentId("0");
  				}
  				goodsHeader.setTransactionId("PO");
  				goodsHeader.setDocumentDate(date);
  				goodsHeader.setPostingDate(date);
  				goodsHeader.setGeneratedDate(date);
  				goodsHeader.setGeneratedTime(date);
  				goodsHeader.setGeneratedBy(genBy);
  				goodsHeader.setApprovalFlag((byte)0);
				goodsHeader.setDisApprovalFlag((byte)0);

				if(request.getParameter("refDocType")!=null && !request.getParameter("refDocType").equalsIgnoreCase("")){
					goodsHeader.setRefDocType(request.getParameter("refDocType"));
				}
  				if(bean.getMovementTypeId()!=null){
  					mmt          =   new MasterMovementTypeTbl();
  					mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
  					goodsHeader.setMasterMovementTypeTbl(mmt);
  				}else{
  					goodsHeader.setMasterMovementTypeTbl(mmt);
  				}
  				if(request.getParameter("deliveryno")!=null && !request.getParameter("deliveryno").equalsIgnoreCase("")){
  					goodsHeader.setChallanNo(request.getParameter("deliveryno"));
  				}
  				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
  					goodsHeader.setPaymentMode(request.getParameter("paymentMode"));
  				}
  				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
  					goodsHeader.setRemarks(request.getParameter("remarks").toString());
  				}//comment for approval
				MasterVendorTbl	vendorObj	=	null;
				if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equals("")){
					vendorObj	=	(MasterVendorTbl)util.getObject("MasterVendorTbl", "vendorId", request.getParameter("recvendorid").toString(), 0,0);
					goodsHeader.setMasterVendorTbl(vendorObj);
				}
  				if(request.getParameter("grandTot")!=null && !request.getParameter("grandTot").equalsIgnoreCase("")){
  					goodsHeader.setGrossAmount(Double.parseDouble(request.getParameter("grandTot").toString()));
  				}
  				if(request.getParameter("disTot")!=null && !request.getParameter("disTot").equalsIgnoreCase("")){
  					goodsHeader.setTotdisAmt(Double.parseDouble(request.getParameter("disTot").toString()));
  				}
  				if(request.getParameter("handlingCharges")!=null && !request.getParameter("handlingCharges").equalsIgnoreCase("")){
  					goodsHeader.setHandlingCharges(Double.parseDouble(request.getParameter("handlingCharges").toString()));
  				}
  				
  				if(request.getParameter("sgstTot")!=null && !request.getParameter("sgstTot").equalsIgnoreCase("")){
  					goodsHeader.setTotalSgstAmt(Double.parseDouble(request.getParameter("sgstTot").toString()));
  				}else{
  					goodsHeader.setTotalSgstAmt(0.00);
  				}
  				if(request.getParameter("cgstTot")!=null && !request.getParameter("cgstTot").equalsIgnoreCase("")){
  					goodsHeader.setTotalCgstAmt(Double.parseDouble(request.getParameter("cgstTot").toString()));
  				}else{
  					goodsHeader.setTotalCgstAmt(0.00);
  				}
  				if(request.getParameter("igstTot")!=null && !request.getParameter("igstTot").equalsIgnoreCase("")){
  					goodsHeader.setTotalIgstAmt(Double.parseDouble(request.getParameter("igstTot").toString()));
  				}else{
  					goodsHeader.setTotalIgstAmt(0.00);
  				}
  				if(request.getParameter("others")!=null && !request.getParameter("others").equalsIgnoreCase("")){
  					goodsHeader.setFreight(Double.parseDouble(request.getParameter("others").toString()));
  				}
  				if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equalsIgnoreCase("")){
  					goodsHeader.setNetAmt(Double.parseDouble(request.getParameter("totAmt").toString()));
  				}
  				if(request.getParameter("grnTotalPrice")!=null && !request.getParameter("grnTotalPrice").equalsIgnoreCase("")){
  					goodsHeader.setGrnGrossAmount(Double.parseDouble(request.getParameter("grnTotalPrice").toString()));
  				}
  				if(request.getParameter("invoiceDate")!=null && !request.getParameter("invoiceDate").equalsIgnoreCase("")){
  					goodsHeader.setInvoiceDate(util. convertStringToDateFormat(request.getParameter("invoiceDate")));
  				}
  				goodsHeader.setInvoiceStatus((byte) 0);
  				goodsHeader.setIpAddress(Utility.getClientIpAddress(request));
  				String id =	"";
  				boolean saveflag=false;
  				synchronized(this){
  					if(storeIdforloginuser==1002){
  						id = util.getCurrentRunningNumberAndUpdateWithYearForERP(2530,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
  					}else{
  						id = util.getCurrentRunningNumberAndUpdateWithYearForERP(1065,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
  					}
  					if(id!=null && !id.equalsIgnoreCase("")){
  						goodsHeader.setMaterialDocumentId(id);
  						try {
  							saveflag	=	util.save(goodsHeader); 
  						}catch(Exception e) {
  							
  				  			util.printStackTraceMessage(e);
  				  			log.error(e);
  				  			
  						}
  						
  					}else {
  						request.setAttribute("mess","Failed to Generate GRN ID");
  					}
  				}
  				
  				
  				/*** ------------- goods Header saving finished------------------- */
  				//goods line items code
  				int minNo = 0;
  				int maxNo = 0;
  				if(request.getParameter("minLineNo")!=null &&! request.getParameter("minLineNo").equals("")){
  					minNo = Integer.parseInt(request.getParameter("minLineNo"));
  				}
  				if(request.getParameter("maxLineNo")!=null &&! request.getParameter("maxLineNo").equals("")){
  					maxNo = Integer.parseInt(request.getParameter("maxLineNo"));
  				}
  				if(saveflag){
  						
  							 GoodsReceiveItemTbl    goodsItem  =   null;
  							 MasterStoreTbl    mstt            =   null;
  							 
  							 for(int i=minNo;i<=maxNo;i++){
  								 if (request.getParameter("lineNo" + i)	!= null && request.getParameter("lineNo" + i).equals("on")){
  									 	double totalQty	=	0.00;
  									 	double freeQty	=	0.00;
  									 	int pack		=	0;
  									 	Integer stid	=	0;
  									 	String poId=""; String locationId=""; String storeId=""; String matId="";
  									 	MasterGstTaxTbl sgtt= null;
  									 	MasterGstTaxTbl cgtt= null;
  									 	MasterGstTaxTbl igtt= null;
  									 	goodsItem		=	new GoodsReceiveItemTbl();
  									 	goodsItem.setGoodsReceiveHeaderTbl(goodsHeader);
  									 	goodsItem.setLineItemNo((int)i);
  									 	if(request.getParameter("qtyUoE" + i)!=null && !request.getParameter("qtyUoE" + i).equalsIgnoreCase("") ){
  									 		goodsItem.setQtyUEntrySkuDeliver(Double.parseDouble(request.getParameter("qtyUoE" + i)));
  									 	}
  									 	Double totQtyDel	=	0.0;
  									 	if(request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered" + i).equalsIgnoreCase("") ){
  									 		totQtyDel=Double.parseDouble(request.getParameter("qtyDelivered" + i));
  									 		goodsItem.setPoQuantity(totQtyDel);
  									 	}else{
  									 		goodsItem.setPoQuantity(totQtyDel);
  									 	}
  									 	if(request.getParameter("pack" + i)!=null && !request.getParameter("pack" +i).equalsIgnoreCase("") ){
  									 		pack	=	Integer.parseInt(request.getParameter("pack" + i));
  											goodsItem.setPack(pack);									
  										}
  									 	if(request.getParameter("rate" + i)!=null && !request.getParameter("rate" + i).equalsIgnoreCase("") ){
  											goodsItem.setSaleRate(Double.parseDouble(request.getParameter("rate" + i)));
  										}else{
  											goodsItem.setSaleRate(0.00);
  										}
  										if(request.getParameter("poAmount" + i)!=null && !request.getParameter("poAmount" + i).equalsIgnoreCase("") ){
  											goodsItem.setPoAmount(Double.parseDouble(request.getParameter("poAmount" + i)));
  										}
  										if(request.getParameter("purcRate" + i)!=null && !request.getParameter("purcRate" + i).equalsIgnoreCase("") ){
  											goodsItem.setPurcRate(Double.parseDouble(request.getParameter("purcRate" + i)));
  										}
  										if(request.getParameter("totQtyWithFreeQty" + i)!=null && !request.getParameter("totQtyWithFreeQty" + i).equalsIgnoreCase("") ){
  											goodsItem.setTotQtyReceived(Double.parseDouble(request.getParameter("totQtyWithFreeQty" + i)));
  										}
  										if(request.getParameter("qtyreceived" + i)!=null && !request.getParameter("qtyreceived" + i).equalsIgnoreCase("") ){
  								 			double	qty			=	Double.parseDouble(request.getParameter("qtyreceived" + i));
  								 			//with out free quantity is acctualQty
  								 			goodsItem.setAcctualQty(qty);
  								 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
  								 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
  								 			}
  								 			//Free qty
  								 			goodsItem.setFreeQuantity(freeQty);
  								 			totalQty	=	qty+freeQty;
  								 			//Total qty with free qunatity 
  								 			if(pack>0){
  								 				goodsItem.setQtyReceived(totalQty*pack);
  								 			}else{
  								 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
  								 			}
  								 		}else{
  								 			double	qty			=	0.00;
  								 			goodsItem.setAcctualQty(qty);
  								 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
  								 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
  								 			}
  								 			goodsItem.setFreeQuantity(freeQty);
  								 			totalQty	=	qty+freeQty;
  								 			//Total qty with free qunatity 
  								 			if(pack>0){
  								 				goodsItem.setQtyReceived(totalQty*pack);
  								 			}else{
  								 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
  								 			}
  								 		}
  								 		if(request.getParameter("stockid" + i)!=null && !request.getParameter("stockid" + i).equalsIgnoreCase("") ){
  								 			stid	=	Integer.parseInt(request.getParameter("stockid" + i));
  								 			mst 	=   new MasterStockTypeTbl();
  								 			mst.setStockTypeId(stid);
  								 			goodsItem.setMasterStockTypeTbl(mst);
  								 		}else{
  								 			goodsItem.setMasterStockTypeTbl(mst);
  								 		}
  								 		if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("") ){
  								 			goodsItem.setBatchNo(request.getParameter("batchNo" + i));
  								 		}
  								 		if(request.getParameter("mrp" + i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("") ){
  								 			goodsItem.setMrp(Double.parseDouble(request.getParameter("mrp" + i)));
  								 		}
  								 		goodsItem.setAmount(goodsItem.getMrp());
  								 		if(request.getParameter("expirydate" + i)!=null && !request.getParameter("expirydate" + i).equalsIgnoreCase("")){
  											goodsItem.setExpiryDate(util. convertStringToDateFormat(request.getParameter("expirydate" + i)));
  										}
  								 		if(request.getParameter("dicountPercentage" + i)!=null && !request.getParameter("dicountPercentage" + i).equalsIgnoreCase("") ){
  								 			goodsItem.setDiscountPercentage(Double.parseDouble(request.getParameter("dicountPercentage" + i)));
  								 		}
  								 		if(request.getParameter("discount" + i)!=null && !request.getParameter("discount" + i).equalsIgnoreCase("") ){
  								 			goodsItem.setDiscountAmt(Double.parseDouble(request.getParameter("discount" + i)));
  								 		}
  								 		if(request.getParameter("vatPercentage" + i)!=null && !request.getParameter("vatPercentage" + i).equalsIgnoreCase("") ){
  								 			goodsItem.setVatPercentage(Double.parseDouble(request.getParameter("vatPercentage" + i)));
  								 		}
  								 		if(request.getParameter("vatPrice" + i)!=null && !request.getParameter("vatPrice" + i).equalsIgnoreCase("") ){
  								 			goodsItem.setVatPrice(Double.parseDouble(request.getParameter("vatPrice" + i)));
  								 		}
  								 		
  								 		if(request.getParameter("serviceTaxPercentage" + i)!=null && !request.getParameter("serviceTaxPercentage" + i).equalsIgnoreCase("") ){
  								 			goodsItem.setServiceTaxPercentage(Double.parseDouble(request.getParameter("serviceTaxPercentage" + i)));
  								 		}
  								 		if(request.getParameter("serviceTaxAmt" + i)!=null && !request.getParameter("serviceTaxAmt" + i).equalsIgnoreCase("") ){
  								 			goodsItem.setServiceTaxAmt(Double.parseDouble(request.getParameter("serviceTaxAmt" + i)));
  								 		}
								 		if(request.getParameter("sgstid"+i)!=null && !request.getParameter("sgstid"+i).equals("")){
											 sgtt = new MasterGstTaxTbl();
											sgtt.setGstTaxId(Integer.parseInt(request.getParameter("sgstid"+i)));
											goodsItem.setSgstpercentage(sgtt);
										}
								 		if(request.getParameter("Sgstamount" + i)!=null && !request.getParameter("Sgstamount" + i).equalsIgnoreCase("") ){
								 			goodsItem.setSgstamount(Double.parseDouble(request.getParameter("Sgstamount" + i)));
								 		}else{
								 			goodsItem.setSgstamount(0.00);
								 		}
								 		
								 		if(request.getParameter("cgstid"+i)!=null && !request.getParameter("cgstid"+i).equals("")){
								 			cgtt  = new MasterGstTaxTbl();
								 			cgtt.setGstTaxId(Integer.parseInt(request.getParameter("cgstid"+i)));
											goodsItem.setCgstpercentage(cgtt);
										}
								 		
								 		if(request.getParameter("Cgstamount" + i)!=null && !request.getParameter("Cgstamount" + i).equalsIgnoreCase("") ){
								 			goodsItem.setCgstamount(Double.parseDouble(request.getParameter("Cgstamount" + i)));
								 		}else{
								 			goodsItem.setCgstamount(0.00);
								 		}
								 		
								 		if(request.getParameter("igstid"+i)!=null && !request.getParameter("igstid"+i).equals("")){
								 			igtt  = new MasterGstTaxTbl();
								 			igtt.setGstTaxId(Integer.parseInt(request.getParameter("igstid"+i)));
											goodsItem.setIgstpercentage(igtt);
										}
								 		if(request.getParameter("Igstamount" + i)!=null && !request.getParameter("Igstamount" + i).equalsIgnoreCase("") ){
								 			goodsItem.setIgstamount(Double.parseDouble(request.getParameter("Igstamount" + i)));
								 		}else{
								 			goodsItem.setIgstamount(0.00);
								 		}
  								 		if(request.getParameter("matId"+ i)!=null && !request.getParameter("matId"+ i).equals("")){
  								 			matId = request.getParameter("matId"+ i);
  								 			mmsh   =   new MsMatServiceHeaderSpTbl();
  								 			mmsh.setMaterialServiceSpId(matId);
  								 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
  								 		}else{
  								 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
  								 		}
  								 		if(request.getParameter("materialdesc"+ i)!=null && !request.getParameter("materialdesc"+ i).equals("")){
  								 			goodsItem.setMaterialServiceDesc(request.getParameter("materialdesc"+ i));
  								 		}
  								 		if(request.getParameter("materialGroup"+ i)!=null && !request.getParameter("materialGroup"+ i).equals("")){
  								 			msmg    =   new MasterMaterialGroupSpTbl();
  								 			msmg.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroup"+ i)));
  								 			goodsItem.setMasterMaterialGroupSpTbl(msmg); 
  								 		}
  								 		if(request.getParameter("locationid"+ i)!=null && !request.getParameter("locationid"+ i).equals("")){
  								 			locationId = request.getParameter("locationid"+ i);
  								 			mlt    =   new MasterLocationTbl();
  								 			mlt.setLocationId(Integer.parseInt(locationId));
  								 			goodsItem.setMasterLocationTbl(mlt);
  								 		}
  								 		if(request.getParameter("quantityOrdered"+ i)!=null && !request.getParameter("quantityOrdered"+ i).equals("")){
  								 			goodsItem.setPoQuantity(Double.parseDouble(request.getParameter("quantityOrdered"+ i)));
  								 		}
  								 		if(request.getParameter("uom"+ i)!=null && !request.getParameter("uom"+ i).equals("")){
  								 			mut   =   new MasterUomTbl();
  								 			mut.setUomId(Integer.parseInt(request.getParameter("uom"+ i)));
  								 			goodsItem.setMasterUomTbl(mut);
  								 		}
  								 		if(request.getParameter("storeId"+ i)!=null && !request.getParameter("storeId"+ i).equals("")){
  								 			storeId = request.getParameter("storeId"+ i);
  								 			mstt      =   new MasterStoreTbl();
  								 			mstt.setStoreId(Integer.parseInt(storeId));
  								 			goodsItem.setMasterStoreTbl(mstt);
  								 		}
  								 		if(request.getParameter("vendorId"+ i)!=null && !request.getParameter("vendorId"+ i).equals("")){
  								 			mvt   =   new MasterVendorTbl();
  								 			mvt.setVendorId(request.getParameter("vendorId"+ i));
  								 			goodsItem.setMasterVendorTbl(mvt);
  								 		}
  								 		if(request.getParameter("valuationClassId"+ i)!=null && !request.getParameter("valuationClassId"+ i).equals("")){
  								 			mct   =   new MasterValuationClassTbl();
  								 			mct.setValuationClassId(Integer.parseInt(request.getParameter("valuationClassId"+ i)));
  								 			goodsItem.setMasterValuationClassTbl(mct);
  								 		}
  								 		if(request.getParameter("poId"+ i)!=null && !request.getParameter("poId"+ i).equals("")){
  								 			poId = request.getParameter("poId"+ i);
  								 		}
  								 		goodsItem.setQtyDeliverd(0.00);
  								 		goodsItem.setStatus("open");
  								 		goodsItem.setReturnFlag((byte)0);
  								 		goodsItem.setReturnQty(0.00);
  								 		goodsItem.setLineItemNo((int)i);
  									 	goodsItem.setIsDeleted((byte)0);
  									 	goodsItem.setIsApproved((byte)0);
  									 	goodsItem.setIsDisApproved((byte)0);
  								 		goodsItem.setDateOfProduction(util.convertStringToDateFormat(request.getParameter("dateofpro" + i)));
  								 	    util.save(goodsItem);
  								 		//Issue With RC Value Updating So Commented By Gopi On 26th Sep 2022 
  								 		
  								 		//here receiving qty may be less than po qty
  								 		if(goodsItem.getAcctualQty()!=null && (goodsItem.getAcctualQty()<= totQtyDel)){
  								 			dao.updatePurchaseOrderFlag(i,bean.getPoid());
  								 		}
  								 		/*** goods Items saving completed ******/
  										ArrayList<PurchaseOrderItemTbl> list1	=   null;
  										ArrayList<MasterMaterialStoreTbl> list2 =   null;
  										ArrayList<MsMatServiceHeaderSpTbl> list3=   null;
  										list1		=	dao.getPurchaseOrderItem(poId, i); 
  										if(list1!=null && list1.size()>=0){
  											int itemcatno 					=	0;		
  									 		String matserviceid             =   "";
  											String price_control 			=	"";
  											double mov_price 				=	0;
  											int  std_price 					= 	0 ;
  											int  act_price 					=	0;
  											int unres 						=	0;
  											int qly 						=	0;
  											int con_unres 					= 	0;
  											int con_qly 					= 	0;
  											int totqty 						=	0;
  											double totprice 				=	0;
  											double matprice					=	0;
  											Iterator<PurchaseOrderItemTbl> it1     =	list1.iterator();
  											while(it1.hasNext()){
  												PurchaseOrderItemTbl pu    = (PurchaseOrderItemTbl) it1.next();
  												if(pu.getMasterItemCategoryTbl()!=null){
  													itemcatno     =	pu.getMasterItemCategoryTbl().getItemCategoryId();
  												}
  												matserviceid      = pu.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
  												if(pu.getPrice()!=null){
  													matprice          =	pu.getPrice();
  												}
  											}
  											list2				 = dao.getMaterialStore(matserviceid, locationId, storeId);
  											if(list2!=null && list2.size()>0){
  												Iterator<MasterMaterialStoreTbl> it2   = list2.iterator();
  												while(it2.hasNext()){
  													MasterMaterialStoreTbl mms   = (MasterMaterialStoreTbl) it2.next();
  													if(mms.getTotalStock()!=null){
  														totqty 				   =  mms.getTotalStock() ;
  													}	
  													if(mms.getStoreStockInUnrestricted()!=null){
  														unres 				   =  mms.getStoreStockInUnrestricted();
  													}
  													if(mms.getStoreStockInQuality()!=null){
  														qly 				   =  mms.getStoreStockInQuality();
  													}	
  													if(mms.getStoreStockInConsignmentUnrestricted()!=null){
  														con_unres 			   =  mms.getStoreStockInConsignmentUnrestricted();
  													}	
  													if(mms.getStoreStockInConsignmentQuality()!=null){
  														con_qly 			   =  mms.getStoreStockInConsignmentQuality();
  													}	
  												}
  												list2.clear();
  											}	
  											list3    = dao.getMasterMaterialServiceHeader(matserviceid);
  											if(list3!=null && list3.size()>0){
  												Iterator<MsMatServiceHeaderSpTbl> i4      =	list3.iterator();
  												while(i4.hasNext()){
  													MsMatServiceHeaderSpTbl mmsht=(MsMatServiceHeaderSpTbl)i4.next();
  													if(mmsht.getPriceControl()!=null && mmsht.getPriceControl().equalsIgnoreCase("")){
  														price_control 			=  mmsht.getPriceControl(); 
  													}
  													if(mmsht.getMovingPrice()!=null && !mmsht.getMovingPrice().equals("")){
  														mov_price               =  mmsht.getMovingPrice();
  													}
  												}
  												list3.clear();
  											}
  											if (price_control.equalsIgnoreCase("Moving Average Price")|| price_control.equalsIgnoreCase("price_control")) {
  												act_price 				=	(int) mov_price;
  											} else {
  												act_price 				=	std_price;
  											}
  											if (itemcatno == 1001) {
  												if (stid == 1001) {
  														con_unres += totalQty;
  												} else {
  														con_qly += totalQty;
  												}
  											} else {
  												if (stid == 1001) {
  													unres += totalQty;
  												} else {
  													qly += totalQty;
  												}
  											}
  											totqty 							=	totqty + (int)totalQty;
  											totprice 						=	(act_price * (unres + qly));
  											double valuenew					=	0;
  											double pricenew					=	0;
  							 				valuenew						=	totprice+(matprice*totalQty)	;
  											pricenew						=	 valuenew;
  											if(totalQty>0){
  												pricenew					=	(valuenew/totalQty);
  											}
  											totprice						=	(pricenew * (unres + qly));
  											dao.getUpdateMasterMaterialStore(totqty,unres,qly,con_unres,con_qly,totprice,matserviceid,storeId);
  											dao.getUpdateMasterMaterialGeneral(unres,qly,con_unres,con_qly,totprice,matserviceid,locationId);
  											
  										}      
  								   } //line no loop
  							 } // end of for loop
  						 request.setAttribute("mess","Successfully Created,:Material Documentid:" + id);
  						 rectId	=	dao.printForGoodsReceiveWithPR(id,request,EmpCode);
  						 request.setAttribute("grnreceiptId", rectId);
  						 session.setAttribute("gdsreceived", null);
  						 session.setAttribute("transactionitem", null);
  						 session.setAttribute("transactionspecification",null);
  						 session.setAttribute("refdoctype", null);
  						 session.setAttribute("StockTypeList",null);
  						 session.setAttribute("invoiceno",null);
  						 session.setAttribute("MovementTypeList", null);
  					}else{
  						request.setAttribute("mess","Failed to generate GRN ID");
  				     }
  				
  			}else{ //token if
  				request.setAttribute("status","resubmit");
  				return mapping.findForward("reSubmit");
  			}		
  		} catch (Exception e) {
  			request.setAttribute("mess","Failed to save the GRN");
  			util.printStackTraceMessage(e);
  			log.error(e);
  		}
  	  return mapping.findForward("success");	
 }
 
public ActionForward fetchGROthers(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	  try{
		  	HttpSession sessobj 				=	request.getSession();
		  	GoodsInventoryReceivedInputVO bean 	=	(GoodsInventoryReceivedInputVO) form;
		  	ArrayList valuationList             =   new ArrayList();
		  	ArrayList movementList              =   new ArrayList();
		  	ArrayList profitCenterList          =   new ArrayList();
		  	ArrayList stokeTypeList             =   new ArrayList(); 
		  	ArrayList costCenterList            =   new ArrayList();
		  	ArrayList transferStoreList         =   new ArrayList();
		  	ArrayList locationList              =   new ArrayList();
		  	ArrayList vendorList                =   new ArrayList();
			if (request.getParameter("transaction").equals("Goods Receive")) {
					valuationList               =   dao.getMasterValuationList();
					movementList                =   dao.getmovementTypeList(bean.getTransaction());
					profitCenterList            =   dao.getProfitCenterList();
					stokeTypeList               =   dao.getStokeTypeList();
					costCenterList				=   dao.getCostCenterList();
					if(valuationList.size()!=0){
						sessobj.setAttribute("valuationClass", valuationList);
					}
					if(profitCenterList.size()!=0){
						sessobj.setAttribute("ProfitCenterList", profitCenterList);
					}
					if(stokeTypeList.size()!=0){
						sessobj.setAttribute("StockTypeList", stokeTypeList);
					}
					if(movementList.size()!=0){
						sessobj.setAttribute("MovementTypeList", movementList);
					}
					if(costCenterList.size()!=0){
						sessobj.setAttribute("CostCenterList", costCenterList);
					}
					/*** -----------  getting store List ---------------        */
					transferStoreList           =   dao.getStoreList();
					if(transferStoreList.size()!=0){
						sessobj.setAttribute("transferStoreList", transferStoreList);
					}
					/*** -----------  getting Location List ---------------        */
					locationList				=    dao.getLocationList();
					if(locationList!=null){
						sessobj.setAttribute("InventoryLocationList", locationList);
					}
					
					/*** -----------  getting vendor List ---------------        */
					vendorList					 =	dao.getVendorList();	
					if(vendorList.size()!=0){
						sessobj.setAttribute("InventoryVendorList", vendorList);
					}
					sessobj.setAttribute("transactionitem", "Goods Receive");
					sessobj.setAttribute("transactionspecification","Goods ReceiveOthers");
					sessobj.setAttribute("refdoctype", "Others");
					sessobj.setAttribute("invoiceno","");
			}		
	  }catch (Exception e) {
		  util.printStackTraceMessage(e);
			log.error(e);
	  }return mapping.findForward("success");
  } 
  public ActionForward saveGoodsReceiveOthers(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
	  String	rectId  =   "";
	  try{
		  TokenProcessor tp		=	TokenProcessor.getInstance();
		  if(tp.isTokenValid(request,true)) {
			  	GoodsInventoryReceivedInputVO bean 		=	 (GoodsInventoryReceivedInputVO) form;
			  	HttpSession session						=	 request.getSession(false);
				UserProfilesTbl user					=	 (UserProfilesTbl)session.getAttribute("LoginDetails");
				Integer storeIdforloginuser             =0;
				if(user != null  && user.getMasterStoreTbl()!= null && user.getMasterStoreTbl().getStoreId() != null)
				storeIdforloginuser 			= 	  user.getMasterStoreTbl().getStoreId();
				bean.setPoid("0");
			
				//Commented MMFI Integration logic 
				boolean saveGoodsFlag =	true;
				/**** ---------------------  saving Goods Header ----------------------- */
				if(saveGoodsFlag){
					try{

						GoodsReceiveHeaderTbl    goodsHeader                =	new GoodsReceiveHeaderTbl();
						GoodsReceiveItemTbl    goodsItem                    =   null;
						MasterMovementTypeTbl  mmt                        	=	null;
						MasterStockTypeTbl mst                            	=	null;
						MsMatServiceHeaderSpTbl mmsh                		=   null;
						MasterMaterialGroupSpTbl msmg                  		=   null;
						MasterLocationTbl   mlt                             =   null;
						MasterUomTbl      mut                               =   null;
						MasterStoreTbl    mstt                              =   null;
						MasterVendorTbl   mvt                               =   null;
						MasterValuationClassTbl mvc1                        =   null;
						InventoryBatchTbl inventory                         =   null;
						if(request.getParameter("deliveryno")!=null && !request.getParameter("deliveryno").equalsIgnoreCase("")){
							goodsHeader.setChallanNo(request.getParameter("deliveryno"));
						}
						if(bean.getPoid()!=null && !bean.getPoid().equalsIgnoreCase("")){
							goodsHeader.setDocumentId(bean.getPoid());
						}else{
							goodsHeader.setDocumentId("0");
						}
						Date date											=	new Date();  
						int year 											=	Calendar.getInstance().get(Calendar.YEAR);
						goodsHeader.setDocumentDate(date);
						goodsHeader.setPostingDate(date);
						goodsHeader.setGeneratedDate(date);
						Calendar cal1 										=	Calendar.getInstance();
						cal1.getTime();
						goodsHeader.setGeneratedTime(cal1.getTime());
						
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
						goodsHeader.setGeneratedBy(genBy);
						goodsHeader.setInvoiceStatus((byte)0);
						goodsHeader.setIpAddress(Utility.getClientIpAddress(request));
						if(bean.getMaterialId()!=null){
							mmt                          =   new MasterMovementTypeTbl();
							mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
							goodsHeader.setMasterMovementTypeTbl(mmt);
						}
						if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equals("") ){
				 			mvt        =   new MasterVendorTbl();
				 			mvt.setVendorId(request.getParameter("recvendorid"));
				 			goodsHeader.setMasterVendorTbl(mvt);
				 		}
						String id =null;
						synchronized(this){
							if(storeIdforloginuser==1002){
								id = util.getCurrentRunningNumberAndUpdateWithYearForERP(2530,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							}else{
								id = util.getCurrentRunningNumberAndUpdateWithYearForERP(1065,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							}
						}
						boolean saveflag                                    =	false;
						if(id!=null && !id.equalsIgnoreCase("")){
							goodsHeader.setMaterialDocumentId(id);
							try {
	  							saveflag	=	util.save(goodsHeader); 
	  						}catch(Exception e) {
	  							
	  				  			util.printStackTraceMessage(e);
	  				  			log.error(e);
	  				  			
	  						}
							//saveflag = util.save(goodsHeader); 
						}else {
	  						request.setAttribute("mess","Failed to Generate GRN ID");
	  					}
					  /*** -------------------------- saving Goods Header completed --------------  */
						if(saveflag){
							/*** -----------------   start saving Goods Items -------------  */	
						 int tablelength 									=	0;
						 if (request.getParameter("goodreceiveotherslen") != null) {
							tablelength 								=	Integer.parseInt(request.getParameter("goodreceiveotherslen").toString());
						 }
						 if (tablelength != 0) {
							for (int i = 1; i <= tablelength; i++) {
								int j =1;
								double avarageAmountPerQty =0;
								if (request.getParameter("grnoother" + i) != null)
									if (request.getParameter("grnoother" + i).equals("on")){
										goodsItem  = new GoodsReceiveItemTbl();
										goodsItem.setGoodsReceiveHeaderTbl(goodsHeader);
										GoodsInventoryReceivedInputVO viVO1  =	new GoodsInventoryReceivedInputVO();
										goodsItem.setLineItemNo(i);
										if(request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered" + i).equalsIgnoreCase("") ){
											goodsItem.setQtyUEntrySkuDeliver(Double.parseDouble(request.getParameter("qtyDelivered" + i)));
								 		}
										goodsItem.setQtyReceived(0.00);
										goodsItem.setStatus("open");
										if(request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered" + i).equalsIgnoreCase("") ){
											goodsItem.setQtyDeliverd(Double.parseDouble(request.getParameter("qtyDelivered" + i))); 
								 		}
										if(request.getParameter("stockid" + i)!=null && !request.getParameter("stockid" + i).equalsIgnoreCase("") ){
											mst                      =   new MasterStockTypeTbl(); 
								 			mst.setStockTypeId(Integer.parseInt(request.getParameter("stockid" + i)));
								 			goodsItem.setMasterStockTypeTbl(mst);
								 		}
										if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("")){
											goodsItem.setBatchNo(request.getParameter("batchNo" + i));
										}
										if(request.getParameter("mrp" + i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("")){
											goodsItem.setMrp(Double.parseDouble(request.getParameter("mrp" + i)));
										}
										//Added By Sireesha For Saving Expiry Date in Goods Rececive Item Tbl
										if(request.getParameter("expirydate" + i)!=null && !request.getParameter("expirydate" + i).equalsIgnoreCase("")){
											goodsItem.setExpiryDate(util. convertStringToDateFormat(request.getParameter("expirydate" + i)));
										}
										if(request.getParameter("vatprice" + i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("")){
											goodsItem.setVatPrice(Double.parseDouble(request.getParameter("vatprice" + i).trim()));
										}
										if(request.getParameter("costcenter" + i)!=null && !request.getParameter("costcenter" + i).equalsIgnoreCase("")){
											goodsItem.setCenterId(Integer.parseInt(request.getParameter("costcenter" + i).trim()));
										}
										if(request.getParameter("costamount" + i)!=null && !request.getParameter("costamount" + i).equalsIgnoreCase("") &&  request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered" + i).equalsIgnoreCase("")){
											if(Integer.parseInt(request.getParameter("qtyDelivered" + i).trim())>0){
												avarageAmountPerQty = Double.parseDouble(request.getParameter("costamount" + i).trim())/Double.parseDouble(request.getParameter("qtyDelivered" + i).trim());
												goodsItem.setAmount(avarageAmountPerQty);
											}
										}
										if(request.getParameter("costprofit" + i)!=null && !request.getParameter("costprofit" + i).equalsIgnoreCase("")){
											MasterProfitCenterTbl msprofit = new MasterProfitCenterTbl();
											msprofit.setProfitCenterId(Integer.parseInt(request.getParameter("costprofit" + i)));
											goodsItem.setMasterProfitCenterTbl(msprofit);
										}		
										if(request.getParameter("materialid" + i)!=null && !request.getParameter("materialid" + i).equalsIgnoreCase("") ){
											mmsh                	=   new MsMatServiceHeaderSpTbl();
								 			mmsh.setMaterialServiceSpId(request.getParameter("materialid" + i));
								 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
								 		}
								 		goodsItem.setMaterialServiceDesc(request.getParameter("materialname" + i));
								 		if(request.getParameter("matgrpid" + i)!=null && !request.getParameter("matgrpid" + i).equalsIgnoreCase("") ){
								 			msmg                  		=   new MasterMaterialGroupSpTbl();
								 			msmg.setMaterialGroupSpId(Long.parseLong(request.getParameter("matgrpid" + i))) ; //setMaterialServiceId(Integer.parseInt(viVO1.getMaterialId()));
								 			goodsItem.setMasterMaterialGroupSpTbl(msmg); 
								 		}
								 		if(request.getParameter("locationidnew" + i)!=null && !request.getParameter("locationidnew" + i).equalsIgnoreCase("") ){
								 			 mlt     =   new MasterLocationTbl();
								 			mlt.setLocationId(Integer.parseInt(request.getParameter("locationidnew" + i)));
								 			goodsItem.setMasterLocationTbl(mlt);
								 		}
								 		if(request.getParameter("uomid" + i)!=null && !request.getParameter("uomid" + i).equalsIgnoreCase("") ){
								 			mut                               =   new MasterUomTbl();
								 			mut.setUomId(Integer.parseInt(request.getParameter("uomid" + i)));
								 			goodsItem.setMasterUomTbl(mut);
								 		}	
								 		if(request.getParameter("recotherstoreid" + i)!=null && !request.getParameter("recotherstoreid" + i).equalsIgnoreCase("") ){
								 			mstt       =   new MasterStoreTbl();
								 			mstt.setStoreId(Integer.parseInt(request.getParameter("recotherstoreid" + i)));
								 			goodsItem.setMasterStoreTbl(mstt);
								 		}
								 		if(j==2){
								 				j++;
								 			if(request.getParameter("dateofpro" + j)!=null && !request.getParameter("dateofpro" + j).equalsIgnoreCase("")){
								 				goodsItem.setDateOfProduction(util. convertStringToDateFormat(request.getParameter("dateofpro" + j)));
								 			}
								 		}else{
								 			if(request.getParameter("dateofpro" + j)!=null && !request.getParameter("dateofpro" + j).equalsIgnoreCase("")){
								 				goodsItem.setDateOfProduction(util. convertStringToDateFormat(request.getParameter("dateofpro" + j)));
								 			}
								 		}
								 		Integer valuationID   		    = dao.getValuationClassID(request.getParameter("materialid" + i));
								 		if(valuationID!=null && valuationID>0){
								 			mvc1                        =   new MasterValuationClassTbl();
									 		mvc1.setValuationClassId(valuationID);
									 		goodsItem.setMasterValuationClassTbl(mvc1);
								 		}else{
								 			goodsItem.setMasterValuationClassTbl(mvc1);
								 		}
								 		
								 		if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equals("") ){
								 			mvt        =   new MasterVendorTbl();
								 			mvt.setVendorId(request.getParameter("recvendorid"));
								 			goodsItem.setMasterVendorTbl(mvt);
								 		}
								 		goodsItem.setPoQuantity(0.0);
								 	    util.save(goodsItem);
								 	  
								 	    //end by rajababu for update standard price
								 		/*** -----------------  Goods Item saved completed -------------------- */
								 		int itemcatno 					=	0;		
								 		String matserviceid             ="";
										String price_control 			=	"";
										double mov_price 				=	0;
										double  std_price 				= 	0 ;
										double  act_price 				=	0;
										int unres 						=	0;
										int qly 						=	0;
										int con_unres 					= 	0;
										int con_qly 					= 	0;
										int totqty 						=	0;
										int TotalSelfLife 				=	0;
										double totprice 				=	0;
										ArrayList<MasterMaterialStoreTbl> list2    =   null;
										ArrayList<MsMatServiceHeaderSpTbl> list4   =   null;
										itemcatno 						=	1002;
										matserviceid 					=	request.getParameter("materialid" + i);
										list2					    =	dao.getMaterialStore(matserviceid, request.getParameter("locationidnew" + i), request.getParameter("recotherstoreid" + i));
										if(list2!=null && list2.size()>0){
											Iterator<MasterMaterialStoreTbl> it2   =	list2.iterator();
												while(it2.hasNext()){
													MasterMaterialStoreTbl mms   = (MasterMaterialStoreTbl) it2.next();
													if(mms.getTotalStock()!=null){
														totqty 				   =	mms.getTotalStock() ;
													}
													if(mms.getStoreStockInUnrestricted()!=null){
														unres 				   =	mms.getStoreStockInUnrestricted();
													}	
													if(mms.getStoreStockInQuality()!=null){
														qly 				   =	mms.getStoreStockInQuality();
													}	
													if(mms.getStoreStockInConsignmentUnrestricted()!=null){
														con_unres 			   =	mms.getStoreStockInConsignmentUnrestricted();
													}	
													if(mms.getStoreStockInConsignmentQuality()!=null){
														con_qly 			   =	mms.getStoreStockInConsignmentQuality();
													}	
													if(mms.getMinimumRemainingSelfLife()!=null){
													}	
													if(mms.getTotalSelfLife()!=null){
														TotalSelfLife 		   =	mms.getTotalSelfLife();
													}	
													
												}
										}
										list4                           =	dao.getMasterMaterialServiceHeader(matserviceid);
										if(list4!=null && list4.size()>0){
											Iterator<MsMatServiceHeaderSpTbl> i4     =	list4.iterator();
											while(i4.hasNext()){
												MsMatServiceHeaderSpTbl mmsht=(MsMatServiceHeaderSpTbl)i4.next();
												if(mmsht.getPriceControl()!=null && mmsht.getPriceControl().equalsIgnoreCase("")){
													price_control 			=	mmsht.getPriceControl(); 
												}
												if(mmsht.getMovingPrice()!=null && !mmsht.getMovingPrice().equals("")){
													mov_price               =	mmsht.getMovingPrice();
												}
												if(mmsht.getStandaredPrice()!=null && !mmsht.getStandaredPrice().equals("")){
													std_price             	=	mmsht.getStandaredPrice();
												}
											}
										}
										if (price_control.equals("Moving Average Price")|| price_control == "price_control") {
											act_price 					=	(int) mov_price;
										} else {
											act_price 					=	std_price;
										}
										int  stid						=	0;
										int  qtyreceived           		=	0;
										if(request.getParameter(("qtyDelivered" + i))!=null && !request.getParameter(("qtyDelivered" + i)).equalsIgnoreCase("")){
											 qtyreceived 				=	Integer.parseInt(request.getParameter(("qtyDelivered" + i)).toString());
										}
										if(request.getParameter("stockid" + i)!=null && !request.getParameter("stockid" + i).equalsIgnoreCase("")){
											 stid 						=	Integer.parseInt(request.getParameter("stockid" + i).toString());
										}
										if (itemcatno == 1001) {
												if (stid == 1001) {
														con_unres += qtyreceived;
												} else {
														con_qly += qtyreceived;
												}
										} else {
											if (stid == 1001) {
												unres += qtyreceived;
											} else {
												qly += qtyreceived;
											}
										}
										totqty 							=	totqty + qtyreceived;
										totprice =(act_price * (con_unres + con_qly + unres + qly));
										/*** --------------- getting  valuation class ------------------      */
										
											dao.getUpdateMasterMaterialStore(totqty,unres,qly,con_unres,con_qly,totprice,matserviceid,request.getParameter("recotherstoreid" + i));
											dao.getUpdateMasterMaterialGeneral(unres,qly,con_unres,con_qly,totprice,matserviceid,viVO1.getLocationid());
											   //Added by rajababu for updating quality for inventory batch
											    String	batchNo  ="";
											    String storeId = "";
											    String locationId = "";
											    String materialId = "";
											    String finalexpDate ="";
											    if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("")){
											    	batchNo = request.getParameter("batchNo" + i);
												}
		                                        if(request.getParameter("materialid" + i)!=null && !request.getParameter("materialid" + i).equalsIgnoreCase("") ){
		                                        	materialId = request.getParameter("materialid" + i);
										 		}
	                                         	if(request.getParameter("locationidnew" + i)!=null && !request.getParameter("locationidnew" + i).equalsIgnoreCase("") ){
	                                         		locationId = request.getParameter("locationidnew" + i);
										 		}
		                                        if(request.getParameter("recotherstoreid" + i)!=null && !request.getParameter("recotherstoreid" + i).equalsIgnoreCase("") ){
		                                        	storeId = request.getParameter("recotherstoreid" + i);
										 		}								
												if(request.getParameter("expirydate"+i)!=null && !request.getParameter("expirydate"+i).equals("")){
													String expdate = request.getParameter("expirydate"+i);
													SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
													SimpleDateFormat sdf2   = new SimpleDateFormat("dd/MM/yyyy");
													Date   expDate          = sdf2.parse(expdate);
												    finalexpDate            = sdf1.format(expDate);									         										          
												}
												InventoryBatchTbl inventorybatch = dao.isRecordInventoryBatch(materialId,batchNo,locationId,storeId,finalexpDate);
												if(inventorybatch!=null){
													if(inventorybatch.getMaterialDocumentId()!=null && !inventorybatch.getMaterialDocumentId().equals("")){
														if(request.getParameter("qtyDelivered"+ i)!=null && !request.getParameter("qtyDelivered"+ i).equalsIgnoreCase("")){
															inventorybatch.setQuantity(Integer.parseInt(request.getParameter("qtyDelivered"+ i))+inventorybatch.getQuantity());
														}
														if(request.getParameter("mrp" + i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("")){
															inventorybatch.setMrp(Double.parseDouble(request.getParameter("mrp" + i)));
														}
														util.update(inventorybatch);
													}
												}else{											    	
											    	/**** -------------------  saving Inventory Batch Table start ----------------------------      */
													inventory                         =   new InventoryBatchTbl();
													inventory.setMaterialDocumentId(id);
													if(request.getParameter("materialid" + i)!=null && !request.getParameter("materialid" + i).equalsIgnoreCase("") ){
														mmsh                		=   new MsMatServiceHeaderSpTbl();
											 			mmsh.setMaterialServiceSpId(request.getParameter("materialid" + i));
											 			inventory.setMsMatServiceHeaderSpTbl(mmsh);
											 		}
													if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("")){
														inventory.setBatchNo(request.getParameter("batchNo" + i));
													}
													if(request.getParameter("mrp" + i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("")){
														inventory.setMrp(Double.parseDouble(request.getParameter("mrp" + i)));
													}
													if(request.getParameter("vatprice" + i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("")){
														inventory.setVatPrice(Double.parseDouble(request.getParameter("vatprice" + i)));
													}
													inventory.setGeneratedDate(date);
													Calendar cal = Calendar.getInstance();
													cal.getTime();
													inventory.setGeneratedTime(cal.getTime());
													inventory.setGeneratedBy(genBy);
													inventory.setIsSale((byte)0);
													inventory.setIssueQuantity(0);
													/*** --------- setting Expire date  in inventory table -------------*/
												
													if(request.getParameter("qtyDelivered" + viVO1.getLineId())!=null && !request.getParameter("qtyDelivered" + viVO1.getLineId()).equalsIgnoreCase("")){
														inventory.setQuantity(Integer.parseInt(request.getParameter("qtyDelivered" + viVO1.getLineId())));
													}
													String inputDate="";
													if(j==2){
										 				j++;
										 				if(request.getParameter("dateofpro" + j)!=null && !request.getParameter("dateofpro" + j).equalsIgnoreCase("")){
										 					inventory.setProductionDate(util. convertStringToDateFormat(request.getParameter("dateofpro" + j)));
										 					inputDate	=	request.getParameter("dateofpro" + j);
										 				}
													}else{
														if(request.getParameter("dateofpro" + j)!=null && !request.getParameter("dateofpro" + j).equalsIgnoreCase("")){
															inventory.setProductionDate(util. convertStringToDateFormat(request.getParameter("dateofpro" + j)));
															inputDate	=	request.getParameter("dateofpro" + j);
														}
										 		   }
													java.util.Date dop=new Date();
													String dateop[]=inputDate.split("/");
													dop.setDate(Integer.parseInt(dateop[0]));
													dop.setMonth(Integer.parseInt(dateop[1])-1);
													dop.setYear(Integer.parseInt(dateop[2])-1900);
													Calendar cdop = Calendar.getInstance();
													cdop.set(Integer.parseInt(dateop[2]),Integer.parseInt(dateop[1])-1,Integer.parseInt(dateop[0]));
													Date dt = cdop.getTime();
													Calendar c = Calendar.getInstance();
													c.setTime(dt);
													c.add(Calendar.DATE,TotalSelfLife);
													Date dt1 = c.getTime();
													SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
													inventory.setExpDate(sdf.parse(sdf.format(dt1)));
													if(request.getParameter("expirydate"+i)!=null && !request.getParameter("expirydate"+i).equals("")){
														inventory.setExpDate(util.convertStringToDateFormat(request.getParameter("expirydate"+i)));
													}
													if(request.getParameter("locationidnew" + i)!=null && !request.getParameter("locationidnew" + i).equalsIgnoreCase("") ){
														 mlt          =   new MasterLocationTbl();
											 			mlt.setLocationId(Integer.parseInt(request.getParameter("locationidnew" + i)));
											 			inventory.setMasterLocationTbl(mlt);
											 		}
													if(request.getParameter("recotherstoreid" + i)!=null && !request.getParameter("recotherstoreid" + i).equalsIgnoreCase("") ){
														mstt    =   new MasterStoreTbl();
											 			mstt.setStoreId(Integer.parseInt(request.getParameter("recotherstoreid" + i)));
											 			inventory.setMasterStoreTbl(mstt);
											 		}
													if(request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered" + i).equalsIgnoreCase("") ){
														inventory.setQuantity(Integer.parseInt(request.getParameter("qtyDelivered" + i)));
											 		}
													util.save(inventory);
													request.setAttribute("mess","Successfully Created,:Material Documentid:"+id);
													rectId	=	dao.printForGoodsReceiveWithOthers(id,request); 
													request.setAttribute("grnothersreceiptId", rectId);
												}	
											//end by rajababu for updating quality for inventory batch		
								  }
								j++;
							}		
						  }
						}else {
	  						request.setAttribute("mess","Failed to Generate GRN ID");
	  					}	                      // mmfi condition close
						
				}catch (Exception e) {
					util.printStackTraceMessage(e);
					log.error(e);
				}
			}
				 		
		  }else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
  		}catch (Exception e) {
  			util.printStackTraceMessage(e);
			log.error(e);
  		}
  		return mapping.findForward("success");
  	}	
  		
  public ActionForward fetchGoodsIssued(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	  ArrayList list                      		=	new ArrayList();
	  ArrayList reversionList                   =   new ArrayList();   
	  ArrayList inventoryList                   =   new ArrayList();
	  ArrayList  list2                          =   new ArrayList();
	  ArrayList stokeTypeList          		   	=	new ArrayList(); 
	  ArrayList movementTypeList          		=	new ArrayList();
	  try{
		  HttpSession sessobj 					=	request.getSession();
		  GoodsInventoryReceivedInputVO bean 	=	(GoodsInventoryReceivedInputVO) form;
		  if (request.getParameter("transaction")!=null &&  request.getParameter("transaction").equals("Goods Receive")) {
			  list 							=	dao.fetGoods(bean.getPoid());
			  if(list.size()>0){
				  sessobj.setAttribute("gdsreceived", list);
				  sessobj.setAttribute("invoiceno", new String("" + bean.getPoid()));
			  }
			  sessobj.setAttribute("transactionitem", "Goods Receive");
		  }
		  if (request.getParameter("transaction").equals("Goods Issue")) {
			   reversionList					=	dao.fetchGoodswrtReservation(bean.getPoid());
			   Iterator it                      =	reversionList.iterator();
			   while(it.hasNext()){
				   ReservationItemTbl rit       =	(ReservationItemTbl)it.next();
				   if(rit.getReservationHeaderTbl()!=null){
				    	if(rit.getReservationHeaderTbl().getMasterMovementTypeTbl()!=null){
				    		request.setAttribute("resmovementtypeid",rit.getReservationHeaderTbl().getMasterMovementTypeTbl().getMovementTypeId());
				    	}	
				    }
				   /*** ------------- getting Inventory List -------------------*/
				   inventoryList               = dao.getInventoryList(rit.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),rit.getMasterStoreTblByItem().getStoreId());
				   Iterator inventoryIterator  = inventoryList.iterator();
				   while(inventoryIterator.hasNext()){
					   InventoryBatchTbl inventoryBean 	   =	(InventoryBatchTbl) inventoryIterator.next();
					   GoodsInventoryReceivedInputVO bean1 =	new GoodsInventoryReceivedInputVO();
					   if(rit.getReservationHeaderTbl()!=null){
						   if(rit.getReservationHeaderTbl().getReservationId()!=null){
							   bean1.setPoid(rit.getReservationHeaderTbl().getReservationId());
						   }
					   }
					   bean1.setLineId(rit.getLineItemId());
					   if(rit.getMsMatServiceHeaderSpTbl()!=null){
						   if(rit.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){	
							   bean1.setMaterialId(rit.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"");
						   }	   
					   }
					   if(rit.getMsMatServiceHeaderSpTbl()!=null){
						   if(rit.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){	
							   bean1.setMaterialDesc(rit.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						   }	   
					   }
					   if(rit.getMasterUomTbl()!=null){
						   if(rit.getMasterUomTbl().getUomDesc()!=null){
							   bean1.setUomdesc(rit.getMasterUomTbl().getUomDesc());
						   }
					   }
					   if(rit.getMasterLocationTbl()!=null){
						   if(rit.getMasterLocationTbl().getLocationDesc()!=null){
							   bean1.setLocation(rit.getMasterLocationTbl().getLocationDesc());
						   }
					   }
					   if(rit.getMasterStoreTblByItem()!=null){
						   if(rit.getMasterStoreTblByItem().getStoreDesc()!=null){
							   bean1.setStore(rit.getMasterStoreTblByItem().getStoreDesc());
						   }
					   }
					   if(rit.getQantity()!=null){
						   bean1.setQuantityOrdered(Double.parseDouble(rit.getQantity().toString()));
					   }
					   if(rit.getMasterLocationTbl()!=null){
						   if(rit.getMasterLocationTbl().getLocationId()!=null){
							   bean1.setLocationid(rit.getMasterLocationTbl().getLocationId()+"");
						   }
					   }
					   if(rit.getMasterUomTbl()!=null){
						   if(rit.getMasterUomTbl().getUomId()!=null){
							   bean1.setUom(rit.getMasterUomTbl().getUomId()+"");
						   }
					   }
					   if(rit.getMasterStoreTblByItem()!=null){
						   if(rit.getMasterStoreTblByItem().getStoreId()!=null){
							   bean1.setStoreid(rit.getMasterStoreTblByItem().getStoreId()+"");
						   }
					   }
					   if(inventoryBean.getBatchNo()!=null){
						   bean1.setBatchNo(inventoryBean.getBatchNo());
					   }
					   if(inventoryBean.getQuantity()!=null){
						   bean1.setBatchQty(inventoryBean.getQuantity()-inventoryBean.getIssueQuantity());
					   }
					   if(rit.getMasterCostCenterTbl()!=null){
						   if(rit.getMasterCostCenterTbl().getCostCenterId()!=null){
							   bean1.setCostcenterid(rit.getMasterCostCenterTbl().getCostCenterId()+"");
						   }
					   }
					   if(rit.getMasterCostCenterTbl()!=null){
						   if(rit.getMasterCostCenterTbl().getCostCenterShortDesc()!=null){
							   bean1.setCostcenterdesc(rit.getMasterCostCenterTbl().getCostCenterShortDesc());
						   }
					   }
					   list2.add(bean1);
				   }
			   }
			    stokeTypeList						=	dao.getStokeTypeList();
				if(stokeTypeList.size()!=0){
					sessobj.setAttribute("StockTypeList", stokeTypeList);
				}
				movementTypeList       				=	dao.getmovementTypeList(bean.getTransaction());
				if(movementTypeList.size()!=0){
					sessobj.setAttribute("MovementTypeList", movementTypeList);
				}
			    sessobj.setAttribute("gdsissued", list2);
				sessobj.setAttribute("invoiceno",new String("" + bean.getPoid()));
				sessobj.setAttribute("transactionitem", "Goods Issue");
				sessobj.setAttribute("transactionspecification", "Goods Issue");
				sessobj.setAttribute("refdoctype", "Reservation");
			}
		   
	  }catch (Exception e) {
		  util.printStackTraceMessage(e);
			log.error(e);
	}
	  return mapping.findForward("success");
  }
  
  
  /*** --------------- GOODS ISSUE SAVING -----------------*/
  
  public ActionForward saveGoodsissue(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
	  try{
		  TokenProcessor tp		=	TokenProcessor.getInstance();
		  if(tp.isTokenValid(request,true)) {
			  GoodsInventoryReceivedInputVO bean  				  =		(GoodsInventoryReceivedInputVO) form;
			  MasterMovementTypeTbl       mmt                     =		 new MasterMovementTypeTbl();
			  GoodsIssueHeaderTbl goodIssueHeaderTbl              = 	 new GoodsIssueHeaderTbl();
			  GoodsIssueItemTbl goodItemTbl                       = 	 new GoodsIssueItemTbl();
			  HttpSession session								  =		 request.getSession(false);
			  UserProfilesTbl user							  =	    (UserProfilesTbl)session.getAttribute("LoginDetails");
			  boolean  saveGoodsIssueFlag                         =	false;
			  int movementid 										=	0;
			  if (request.getParameter("movementTypeId") != null && !request.getParameter("movementTypeId").equals("")){
				  movementid 									=	Integer.parseInt(request.getParameter("movementTypeId").toString());	
			  }
			  /*** Before saving Goods Issue Header table we have to Check one Condition -----------------*/
			  ArrayList 	goodsIssueList 							=	new ArrayList();
			  HttpSession sessobj 								=	request.getSession();
			  if (sessobj.getAttribute("gdsissued") != null) {
				  goodsIssueList 									=	(ArrayList) sessobj.getAttribute("gdsissued");
			  }
			  if(goodsIssueList!=null &&   goodsIssueList.size()>0){
				  int i 											=	1;
				  Iterator it                                     = goodsIssueList.iterator();
				  while(it.hasNext()){
					  GoodsInventoryReceivedInputVO viVO1 		=	(GoodsInventoryReceivedInputVO) it.next();
					  
					  if(viVO1.getMaterialId()!=null && !viVO1.getMaterialId().equalsIgnoreCase("")){
						  Integer valuationID   = dao.getValuationClassID(viVO1.getMaterialId());	
						  if(viVO1.getLocationid()!=null && !viVO1.getLocationid().equalsIgnoreCase("")){
							  if(movementid!=0 ){
								  MasterMmfiIntegrationTbl   mmfi = dao.getMasterMmfi(viVO1.getLocationid(),movementid, valuationID,"1075");
								  ArrayList list   ;
								  if(mmfi!=null){
									  if(mmfi.getMasterGlAccountTblByCreditGlAccountId()!=null){
										  list  =	util.getOpenClosePeriodStatus(user, mmfi.getMasterGlAccountTblByDebitGlAccountId().getMasterAccountTypeTbl().getAccountTypeId(), null);
										  if(list!=null && list.size()>0){
											  saveGoodsIssueFlag 	=	true;
										  }else{
											  request.setAttribute("mess","MMFI integration not done ");
											  return mapping.findForward("success");
										  }
									  }
								  } 
							  }else{
								  request.setAttribute("mess","MMFI integration not done ");
								  return mapping.findForward("success");
							  }
						  }
					  }else{
						  request.setAttribute("mess","MMFI integration not don ");
						  return mapping.findForward("success");
					  }
				  }
			  }
			  if(saveGoodsIssueFlag){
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
				  Date date											=	new Date();  
				  int year 											=	Calendar.getInstance().get(Calendar.YEAR);
				  if(bean.getPoid()!=null && !bean.getPoid().equalsIgnoreCase("")){
					  goodIssueHeaderTbl.setDocumentId(bean.getPoid());
				  }
				  goodIssueHeaderTbl.setTransactionId("RESERVATION");
				  if(bean.getMovementTypeId()!=null && !bean.getMovementTypeId().equalsIgnoreCase("")){
					  mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
					  goodIssueHeaderTbl.setMasterMovementTypeTbl(mmt);
				  }
				  goodIssueHeaderTbl.setGeneratedDate(date);
				  goodIssueHeaderTbl.setGeneratedBy(genBy);
				  Calendar cal1 										=	Calendar.getInstance();
				  cal1.getTime();
				  goodIssueHeaderTbl.setGeneratedTime(cal1.getTime());
				  String id 											=	util.getCurrentRunningNumber(1075,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				  boolean saveFlag                                    =	false;
				  if(id!=null && !id.equalsIgnoreCase("")){
					  goodIssueHeaderTbl.setMaterialDocumentId(id);
					  util.updateCurrentRunningNumber(1075,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
					  saveFlag                                        = util.save(goodIssueHeaderTbl);
				  }
				  /*** --------------- saving Goods Issue Header done ------------			 */
				  if(saveFlag){
					  /** ---------- saving Goods Issue Items start ------------			 */	
					  goodItemTbl.setGoodsIssueHeaderTbl(goodIssueHeaderTbl);
					  ArrayList al11 								=	new ArrayList();
					  if (sessobj.getAttribute("gdsissued") != null) {
						  al11 = (ArrayList) sessobj.getAttribute("gdsissued");
					  }
					  MsMatServiceHeaderSpTbl mmsh       		= new MsMatServiceHeaderSpTbl();
					  MasterUomTbl mut                          = new MasterUomTbl();
					  MasterStoreTbl mst                        = new MasterStoreTbl();
					  MasterLocationTbl mlt                     = new MasterLocationTbl();
					  MasterStockTypeTbl mstt                   = new MasterStockTypeTbl();
					  MmfiTransactionPostingTbl  mtp            = new MmfiTransactionPostingTbl();
					  MasterValuationClassTbl mvct              = new MasterValuationClassTbl();
					  int i 						        =	1;
					  Iterator it 		=	al11.iterator();
					  while (it.hasNext()) {
						  GoodsInventoryReceivedInputVO viVO1 =	(GoodsInventoryReceivedInputVO) it.next();
						  if (request.getParameter("lineissue" + i) != null)
							  if (request.getParameter("lineissue" + i).equals("on")) {
								  int qtyreceived1 	=	Integer.parseInt(request.getParameter("qtyissueDelivered" + i));
								  int bat_qty			=	0;
								  InventoryBatchTbl in	=	new InventoryBatchTbl();
								  in					=	dao.getQuantityFromInventory(viVO1.getMaterialId(),viVO1.getBatchNo(),viVO1.getStoreid(),qtyreceived1);
								  if(in!=null){
									  bat_qty       		=   (in.getQuantity()-in.getIssueQuantity());
									  if (bat_qty >= 0) {
										  bat_qty 		=	 bat_qty - qtyreceived1;
									  } 
											/*** ----------- Updating Issue Quantity Inventory Batch table  ----------------*/
										dao.getUpdateIssueQuantiy(qtyreceived1,viVO1.getMaterialId(),viVO1.getBatchNo(),in.getMaterialDocumentId());
										/*** --------setting values to Goods Issue table --------*/
										goodItemTbl.setLineItemNo((int)viVO1.getLineId());
										if(viVO1.getMaterialId()!=null && !viVO1.getMaterialId().equalsIgnoreCase("")){
											mmsh.setMaterialServiceSpId(viVO1.getMaterialId());
											mmsh.setMaterialDesc(viVO1.getMaterialDesc());
											goodItemTbl.setMsMatServiceHeaderSpTbl(mmsh);
										}
										if(viVO1.getQuantityOrdered()!=0){
											goodItemTbl.setQuantity((Double)viVO1.getQuantityOrdered());
										}
										if(viVO1.getUom()!=null){
											mut.setUomId(Integer.parseInt(viVO1.getUom()));
											goodItemTbl.setMasterUomTbl(mut);
										}
										if(viVO1.getStoreid()!=null){
											mst.setStoreId(Integer.parseInt(viVO1.getStoreid()));
											goodItemTbl.setMasterStoreTbl(mst);
										}
										if(viVO1.getLocationid()!=null ){
											mlt.setLocationId(Integer.parseInt(viVO1.getLocationid()));
											goodItemTbl.setMasterLocationTbl(mlt);
										}
										if(viVO1.getBatchNo()!=null && !viVO1.getBatchNo().equalsIgnoreCase("")){
											goodItemTbl.setBatchNo(viVO1.getBatchNo());
										}
										if(request.getParameter("qtyissueUoE" + i)!=null && !request.getParameter("qtyissueUoE" + i).equalsIgnoreCase("")){
											goodItemTbl.setQtyUEntrySkuDeliver(Integer.parseInt(request.getParameter("qtyissueUoE" + i)));
										}
										if(request.getParameter("qtyissuereceived" + i)!=null && !request.getParameter("qtyissuereceived" + i).equalsIgnoreCase("")){
											goodItemTbl.setQtyReceived(Integer.parseInt(request.getParameter("qtyissuereceived" + i)));
										}
										if(request.getParameter("qtyissueDelivered" + i)!=null && !request.getParameter("qtyissueDelivered" + i).equalsIgnoreCase("")){
											goodItemTbl.setQtyDeliverd(Integer.parseInt(request.getParameter("qtyissueDelivered" + i)));
										}
										if(request.getParameter("issuestockid" + i)!=null && !request.getParameter("issuestockid" + i).equalsIgnoreCase("")) {
											mstt.setStockTypeId(Integer.parseInt(request.getParameter("issuestockid" + i)));
											goodItemTbl.setMasterStockTypeTbl(mstt);
										}
										String matserviceid         ="";
										String fromStoreid			=	"";
										String fromLocid				=	"";
										Integer Val_class				=	dao.getValuationClassID(viVO1.getMaterialId());
										if(Val_class!=0){
											mvct.setValuationClassId(Val_class);
											goodItemTbl.setMasterValuationClassTbl(mvct);
										}
										util.save(goodItemTbl);
										/*** --------------- saving for good Item completed ------*/
										ArrayList<ReservationItemTbl> reservationList      = new ArrayList<ReservationItemTbl>();
										int itemcatno 				=	0;
										String price_control 		=	"";
										double mov_price 			=	0;
										double std_price 			=	0 ;
										double act_price 			=	0;
										int unres 					=	0;
										int	qly 					=	0;
										int 	con_unres 				=	0;
										int 	con_qly 				=	0;
										int 	totqty 					=	0;
										double totprice 				=	0;
										reservationList              =	dao.getReservationList(viVO1.getPoid(),(int)viVO1.getLineId());
										Iterator it1                 =	reservationList.iterator();
										ArrayList list2              =   new ArrayList();
										ArrayList list4              =   new ArrayList();
										while(it1.hasNext()){
											ReservationItemTbl resBean  =	(ReservationItemTbl)it1.next();
											if(resBean.getMasterItemCategoryTbl()!=null){
												itemcatno           = resBean.getMasterItemCategoryTbl().getItemCategoryId();
											}
											if(resBean.getMsMatServiceHeaderSpTbl() !=null){
												matserviceid           =  resBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
											}
											if(resBean.getReservationHeaderTbl() !=null && resBean.getMasterStoreTblByItem() !=null && resBean.getMasterStoreTblByItem().getStoreId() !=null){
												fromStoreid           =  resBean.getMasterStoreTblByItem().getStoreId().toString();
											}
											if(resBean.getReservationHeaderTbl() !=null && resBean.getReservationHeaderTbl().getMasterStoreTbl() !=null &&  resBean.getReservationHeaderTbl().getMasterStoreTbl().getStoreId() !=null ){
											}
											if(resBean.getMasterLocationTbl() !=null && resBean.getMasterLocationTbl().getLocationId()!=null ){
												fromLocid           =  resBean.getMasterLocationTbl().getLocationId().toString();
											}
											if(resBean.getReservationHeaderTbl()!=null && resBean.getReservationHeaderTbl().getMasterLocationTblByReceivingLocationId() !=null && resBean.getReservationHeaderTbl().getMasterLocationTblByReceivingLocationId().getLocationId() !=null  ){
											}
										}
										/*** -------- checking Centrol store ------------ */
										list2					    =	dao.getMaterialStore(matserviceid, fromLocid, fromStoreid);
										Iterator it2                =	list2.iterator();
										while(it2.hasNext()){
											MasterMaterialStoreTbl mms   = (MasterMaterialStoreTbl) it2.next();
											if(mms.getTotalStock()!=null){
												totqty 				   =	mms.getTotalStock() ;
											}
											if(mms.getStoreStockInUnrestricted()!=null){
												unres 				   =	mms.getStoreStockInUnrestricted();
											}	
											if(mms.getStoreStockInQuality()!=null){
												qly 				   =	mms.getStoreStockInQuality();
											}	
											if(mms.getStoreStockInConsignmentUnrestricted()!=null){
												con_unres 			   =	mms.getStoreStockInConsignmentUnrestricted();
											}	
											if(mms.getStoreStockInConsignmentQuality()!=null){
												con_qly 			   =	mms.getStoreStockInConsignmentQuality();
											}	
										}
										list4                = dao.getMasterMaterialServiceHeader(matserviceid);
										Iterator i4                     =	list4.iterator();
										while(i4.hasNext()){
											MsMatServiceHeaderSpTbl mmsht=(MsMatServiceHeaderSpTbl)i4.next();
											if(mmsht.getPriceControl()!=null && mmsht.getPriceControl().equalsIgnoreCase("")){
												price_control 			=	mmsht.getPriceControl(); 
											}
											if(mmsht.getMovingPrice()!=null && !mmsht.getMovingPrice().equals("")){
												mov_price               =	mmsht.getMovingPrice();
											}
											if(mmsht.getStandaredPrice()!=null && !mmsht.getStandaredPrice().equals("")){
												std_price             	=	mmsht.getStandaredPrice();
											}
										}
										if (price_control.equals("Moving Average Price")|| price_control == "price_control") {
											act_price 					=	(int) mov_price;
										} else {
											act_price 					=	std_price;
										}
										itemcatno 						=	1001;
										int qtyreceived 				=	Integer.parseInt(request.getParameter("qtyissueDelivered" + i).toString());
										int stid 						=	Integer.parseInt(request.getParameter("issuestockid" + i).toString());
										if(bean.getMovementTypeId().equals("114")){			
											if (itemcatno == 1001) {
												if (stid == 1001) {
													if (con_unres != 0)
														con_unres -= qtyreceived;
												} else {
													if (con_qly != 0)
														con_qly -= qtyreceived;
												}
											}
										}else{
											if (itemcatno == 1001) {
												if (stid == 1001) {
													if (con_unres != 0)
														con_unres -= qtyreceived;
												}else {
													if (con_qly != 0)
														con_qly -= qtyreceived;
												}
											}else {
												if (stid == 1001) {
													if (unres != 0)
														unres -= qtyreceived;
												} else {
													if (qly != 0)
														qly -= qtyreceived;
												}
											}									
										}
										if (totqty != 0)
											totqty	 = totqty - qtyreceived;
										totprice = (act_price * totqty);
										/*** ------- getting valuation class */
										MasterLocationTbl mlt1      	=   new MasterLocationTbl();
										MasterValuationClassTbl mvc     =   new MasterValuationClassTbl();
										MasterAccountKeyTbl mat         =   new MasterAccountKeyTbl();
										MasterTransactionTypesTbl  mtt  =   new MasterTransactionTypesTbl();
										MasterMovementTypeTbl mmt1      =   new MasterMovementTypeTbl();
										if(Val_class!=0){
											double Camt 				=	0;
											double  Damt 				=	0;
											Camt 						=	(act_price * qtyreceived);
											Damt 						=	Camt;
											MasterMmfiIntegrationTbl bean1 =	dao.getMasterMmfiObject(viVO1.getLocationid(), bean.getMovementTypeId(), Val_class);
											
											mtp.setDocumentId(id);
											if(viVO1.getLocationid()!=null && !viVO1.getLocationid().equalsIgnoreCase("")){
												mlt1.setLocationId(Integer.parseInt(viVO1.getLocationid()));
												mtp.setMasterLocationTbl(mlt1);
											}
											mvc.setValuationClassId(Val_class);
											mtp.setMasterValuationClassTbl(mvc);
											if(bean1.getMasterAccountKeyTbl()!=null){
												mat.setAccountKeyId(bean1.getMasterAccountKeyTbl().getAccountKeyId());
											}
											mtp.setMasterAccountKeyTbl(mat);
											if(bean1.getMasterTransactionTypesTbl()!=null){
												mtt.setTransactionTypeId(bean1.getMasterTransactionTypesTbl().getTransactionTypeId());
											}
											mtp.setMasterTransactionTypesTbl(mtt);
											mmt1.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
											mtp.setMasterMovementTypeTbl(mmt1);
											if(bean1.getMasterGlAccountTblByDebitGlAccountId()!=null){
												mtp.setMasterGlAccountTblByDebitGlAccountId(bean1.getMasterGlAccountTblByDebitGlAccountId());
											}
											mtp.setDebitPostingKey("Debit");
											mtp.setDebitAmount(Damt);
											if(bean1.getMasterGlAccountTblByCreditGlAccountId()!=null){
												mtp.setMasterGlAccountTblByCreditGlAccountId(bean1.getMasterGlAccountTblByCreditGlAccountId());
											}	
											mtp.setCreditPostingKey("Credit");
											mtp.setCreditAmount(Camt);
											util.save(mtp);
											dao.getUpdateMasterMaterialStoreFromGoodsIssue(totqty,unres,qly,con_unres,con_qly,totprice,matserviceid,Integer.parseInt(fromLocid),Integer.parseInt(fromStoreid));

										}
										i++;		
								  }
								  
							  }
						  request.setAttribute("mess","Successfully Created,:Material Documentid:"+id);
						  sessobj.setAttribute("gdsissued",null);
						  sessobj.setAttribute("invoiceno",null);
						  session.setAttribute("transactionitem", null);
						  session.setAttribute("transactionspecification",null);
						  session.setAttribute("refdoctype", null);
						  session.setAttribute("StockTypeList",null);
						  session.setAttribute("invoiceno",null);
						  session.setAttribute("MovementTypeList", null);
					  }
				  }
			  }
		  }else{
			  request.setAttribute("status","resubmit");
			  return mapping.findForward("reSubmit");
		  }
	  }catch (Exception e) {
		  util.printStackTraceMessage(e);
			log.error(e);
	  }
	  return mapping.findForward("success");
  }// end  of the good issue save		
  
  /*** ---------- fetching Goods Issues Others -------    ----------*/
public ActionForward fetchGoodsIssuedOthers(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	 try{
		 	HttpSession sessobj 						=	request.getSession();
			GoodsInventoryReceivedInputVO bean 			=	(GoodsInventoryReceivedInputVO) form;
			ArrayList valuationList 					=	new ArrayList();
			ArrayList movementTypeList          		=	new ArrayList();
			ArrayList profitCenterList          		=	new ArrayList();
			ArrayList stokeTypeList          		   	=	new ArrayList(); 
			ArrayList costCenterList           			=	new ArrayList();
			ArrayList transferStoreList         		=   new ArrayList();
			ArrayList locationList              		=   new ArrayList();
			ArrayList vendorList               			=   new ArrayList();
			if (request.getParameter("transaction").equals("Goods Issue")) {
				sessobj.setAttribute("invoiceno",new String("" + bean.getPoid()));
				sessobj.setAttribute("transactionitem", "Goods Issue");
				sessobj.setAttribute("transactionspecification","Goods IssueOthers");
				sessobj.setAttribute("refdoctype", "Others");
				valuationList                           =	dao.getValuationList();
				sessobj.setAttribute("valuationClass", valuationList);
				movementTypeList       					=	dao.getmovementTypeList(bean.getTransaction());
				profitCenterList           				=   dao.getProfitCenterList();
				if(movementTypeList.size()!=0){
					sessobj.setAttribute("MovementTypeList", movementTypeList);
				}
				sessobj.setAttribute("ProfitCenterList", profitCenterList);
				stokeTypeList							=	dao.getStokeTypeList();
				if(stokeTypeList.size()!=0){
					sessobj.setAttribute("StockTypeList", stokeTypeList);
				}
				costCenterList							=   dao.getCostCenterList();
				if(costCenterList.size()!=0){
					sessobj.setAttribute("CostCenterList", costCenterList);
				}
				transferStoreList          				 =   dao.getStoreList();
				if(transferStoreList.size()!=0){
					sessobj.setAttribute("transferStoreList", transferStoreList);
				}
				locationList							=    dao.getLocationList();
				if(locationList!=null){
					sessobj.setAttribute("InventoryLocationList", locationList);
				}
				vendorList					 =	dao.getVendorList();	
				if(vendorList.size()!=0){
					sessobj.setAttribute("InventoryVendorList", vendorList);
				}
			}
	 }catch (Exception e) {
		 util.printStackTraceMessage(e);
			log.error(e);
	}
		return mapping.findForward("success");
  }
  
  /*** ------------  saving Goods issue others  ----------------------------------------*/
  
  public ActionForward saveGoodsissueOthers(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	  try{
		  TokenProcessor tp		=	TokenProcessor.getInstance();
		  if(tp.isTokenValid(request,true)) { 
		  	  GoodsInventoryReceivedInputVO bean 					=	(GoodsInventoryReceivedInputVO) form;
			  int tablelength1 										=	0;
			  if (request.getParameter("gissueothertablelen") != null) {
					tablelength1 									=	Integer.parseInt(request.getParameter("gissueothertablelen").toString());
			  }
			  //*** -------------- before saving Goods issue Header  tables  we need to check Condition ------------- *//*
			  HttpSession session									=	request.getSession(false);
			  UserProfilesTbl user									=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			  boolean saveGoodsFlag                   				=	false;
			  GoodsIssueHeaderTbl goodIssueHeaderTbl                =   new GoodsIssueHeaderTbl();
			  GoodsIssueItemTbl goodsItem                           =   new GoodsIssueItemTbl();
			  if (tablelength1 != 0) {
				  String matserviceid 								=	""; 
					for (int i = 1; i <= tablelength1; i++) {
								if(request.getParameter("materialid" + i)!=null && !request.getParameter("materialid" + i).equalsIgnoreCase("") ){
									matserviceid =request.getParameter("materialid" + i);
									/*** --  getting valuation Class ID -- */
									 Integer valuationID   			=	 dao.getValuationClassID(matserviceid);	
									//*** --- getting MMFI Integration Table Object -----  *//*
									 if(request.getParameter("locationidnew" + i)!=null && !request.getParameter("locationidnew" + i).equalsIgnoreCase("") ){
										 if(bean.getMovementTypeId()!=null && !bean.getMovementTypeId().equalsIgnoreCase("")){
											 if(valuationID!=null){
												 MasterMmfiIntegrationTbl   mmfi = dao.getMasterMmfi(request.getParameter("locationidnew" + i),Integer.parseInt(bean.getMovementTypeId()), valuationID,"1075");
												 ArrayList list   				 = new ArrayList()	;
												 if(mmfi!=null){
												 if(mmfi.getMasterGlAccountTblByDebitGlAccountId()!=null){
													 	list  		 =	util.getOpenClosePeriodStatus(user, mmfi.getMasterGlAccountTblByDebitGlAccountId().getMasterAccountTypeTbl().getAccountTypeId(), null);
													 	if(list!=null && list.size()>0){
													 		saveGoodsFlag 		=	true;
													 	}else{
													 		request.setAttribute("mess","MMFI integration not done ");
													 		return mapping.findForward("success");
													 	}
												   }
												 } else{
													 request.setAttribute("mess","MMFI integration not done ");
													 return mapping.findForward("success");
												 }
											 }
										 }
									 }
								}else{
									request.setAttribute("mess","MMFI integration not done ");
									break;
								}
							}
			  			}// end of the  table length 
			  			if(saveGoodsFlag){
							MasterMovementTypeTbl mmt                           =	new MasterMovementTypeTbl();
							MasterStockTypeTbl mst                              =   new MasterStockTypeTbl(); 
							MsMatServiceHeaderSpTbl mmsh                		 =   new MsMatServiceHeaderSpTbl();
							MasterLocationTbl   mlt                             =   new MasterLocationTbl();
							MasterUomTbl      mut                               =   new MasterUomTbl();
							MasterStoreTbl    mstt                              =   new MasterStoreTbl();
							MmfiTransactionPostingTbl  mtp                      =   new MmfiTransactionPostingTbl();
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
							Date date											=	new Date();  
							int year 											=	Calendar.getInstance().get(Calendar.YEAR);
							if(bean.getPoid()!=null && !bean.getPoid().equalsIgnoreCase("")){
								goodIssueHeaderTbl.setDocumentId(bean.getPoid());
							}
							goodIssueHeaderTbl.setTransactionId("OTHER");
							if(bean.getMovementTypeId()!=null && !bean.getMovementTypeId().equalsIgnoreCase("")){
								mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
								goodIssueHeaderTbl.setMasterMovementTypeTbl(mmt);
							}
							goodIssueHeaderTbl.setGeneratedDate(date);
							goodIssueHeaderTbl.setGeneratedBy(genBy);
							goodIssueHeaderTbl.setDocumentId("");
							Calendar cal1 										=	Calendar.getInstance();
							cal1.getTime();
							goodIssueHeaderTbl.setGeneratedTime(cal1.getTime());
							//added by rajababu for synchronized
							String id =null;
							synchronized(this){
							      id 									        =	dao.getCurrentRunningAndUpdateNumberGrnOthers(1065,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							}
							boolean saveFlag                                    =	false;
							if(id!=null && !id.equalsIgnoreCase("")){
								goodIssueHeaderTbl.setMaterialDocumentId(id);
								saveFlag                                        =	util.save(goodIssueHeaderTbl);
							}
							//** ---------- saving Goods Issue Items start ------------			 *//*	
							if(saveFlag){
								util.updateCurrentRunningNumber(1075,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								 goodsItem.setGoodsIssueHeaderTbl(goodIssueHeaderTbl);
								 int tablelength 								=	0;
								 if (request.getParameter("gissueothertablelen") != null) {
										tablelength 							=	Integer.parseInt(request.getParameter("gissueothertablelen"));
									}
								/*** --------- setting values to Goods Issue Item table --------------*/
								 if (tablelength != 0) {
										for (int i = 1; i <= tablelength; i++) {  
											if (request.getParameter("ginoother" + i) != null)
												if (request.getParameter("ginoother" + i).equals("on")) {
													if(request.getParameter("materialid" + i)!=null && !request.getParameter("materialid" + i).equalsIgnoreCase("")){
														mmsh.setMaterialServiceSpId(request.getParameter("materialid" + i));
														goodsItem. setMsMatServiceHeaderSpTbl(mmsh);
													}
													if(request.getParameter("materialname" + i)!=null && !request.getParameter("materialname" + i).equalsIgnoreCase("")){
														mmsh.setMaterialDesc(request.getParameter("materialname" + i));
														goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
													}
													if(request.getParameter("uomid" + i)!=null && !request.getParameter("uomid" + i).equalsIgnoreCase("")){
														mut.setUomId(Integer.parseInt(request.getParameter("uomid" + i)));
														goodsItem.setMasterUomTbl(mut);
													}
													if(request.getParameter("recotherstoreid" + i)!=null && !request.getParameter("recotherstoreid" + i).equalsIgnoreCase("")){
														mstt.setStoreId(Integer.parseInt(request.getParameter("recotherstoreid" + i)));
														goodsItem.setMasterStoreTbl(mstt);
													}
													if(request.getParameter("locationidnew" + i)!=null && !request.getParameter("locationidnew" + i).equalsIgnoreCase("")){
														mlt.setLocationId(Integer.parseInt(request.getParameter("locationidnew" + i)));
														goodsItem.setMasterLocationTbl(mlt);
													}
													if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("")){
														goodsItem.setBatchNo(request.getParameter("batchNo" + i));
													}
													if(request.getParameter("qtyDelivered"+i)!=null && !request.getParameter("qtyDelivered"+i).equalsIgnoreCase("")){
														goodsItem.setQtyDeliverd(Integer.parseInt(request.getParameter("qtyDelivered"+i)));
													}
													if(request.getParameter("stockid" + i)!=null && !request.getParameter("stockid" + i).equalsIgnoreCase("")){
														mst.setStockTypeId(Integer.parseInt(request.getParameter("stockid" + i)));
														goodsItem.setMasterStockTypeTbl(mst);
													}
													if(request.getParameter("costcenter" + i)!=null && !request.getParameter("costcenter" + i).equalsIgnoreCase("")){
														MasterCostCenterTbl msc = new MasterCostCenterTbl();
														msc.setCostCenterId(Integer.parseInt(request.getParameter("costcenter" + i)));
														goodsItem.setMasterCostCenterTbl(msc);
													}	
													goodsItem.setLineItemNo(i);
													//added by rajababu for pickup standard price
													MsMatServiceHeaderSpTbl msmatService = dao.updateStandardPrice(request.getParameter("materialid" + i).toString());
												 	  if(msmatService!=null){
												 	      Double standardpPrice = msmatService.getStandaredPrice();
												 	      if(request.getParameter("qtyDelivered"+i)!=null && !request.getParameter("qtyDelivered"+i).equalsIgnoreCase("")){
												 	         Double Amount         = standardpPrice * (Long.parseLong(request.getParameter("qtyDelivered"+i)));
												 	         goodsItem.setAmount(Amount);
												 	     }else{
												 		     goodsItem.setAmount(standardpPrice);
												 		   
												 	   }	
												 	 }
												 	  //end by rajababu for pickup standard price   
													util.save(goodsItem);
													/*** ------------ goods issue other saving done --------*/
													GoodsInventoryReceivedInputVO viVO1 	=	new GoodsInventoryReceivedInputVO();
													ArrayList<ReservationItemTbl> reversionList  =   new ArrayList<ReservationItemTbl>(); 
													ArrayList list3                              =	 new ArrayList();
													ArrayList list5                              =   new ArrayList();
													MmfiTransactionPostingTbl  mtpt              =   new MmfiTransactionPostingTbl();
													MasterLocationTbl mlt1         				 =   new MasterLocationTbl();
													MasterValuationClassTbl mvc     			 =   new MasterValuationClassTbl();
													MasterAccountKeyTbl mat         			 =	 new MasterAccountKeyTbl();
													MasterTransactionTypesTbl  mtt  			 =   new MasterTransactionTypesTbl();
													MasterMovementTypeTbl mmt1      			 =   new MasterMovementTypeTbl();
													viVO1.setLineId(i);
													viVO1.setPoid(bean.getPoid());
													if(request.getParameter("recotherstoreid" + i)!=null && !request.getParameter("recotherstoreid" + i).equalsIgnoreCase("")){
														viVO1.setStoreid(request.getParameter("recotherstoreid" + i));
													}
													if(request.getParameter("locationidnew" + i)!=null && !request.getParameter("locationidnew" + i).equalsIgnoreCase("")){
														viVO1.setLocationid(request.getParameter("locationidnew" + i));
													}	
													viVO1.setProfitCenter("0");
													if(request.getParameter("materialid" + i)!=null && !request.getParameter("materialid" + i).equalsIgnoreCase("")){
														viVO1.setMaterialId(request.getParameter("materialid" + i));
													}
													if(request.getParameter("materialname" + i)!=null && !request.getParameter("materialname" + i).equalsIgnoreCase("")){
														viVO1.setMaterialDesc(request.getParameter("materialname" + i));
													}
													if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("")){
														viVO1.setBatchNo(request.getParameter("batchNo" + i));
													}	
													int bat_qty 					=	0;
													/*** -------- is center store is there are not ---------*/
													int qtyreceived1 				=	0;
													String matDocId					=	"";
													if(request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered"+i).equalsIgnoreCase("")){
														qtyreceived1 				=	Integer.parseInt(request.getParameter("qtyDelivered"+i).toString());
													}
													if(request.getParameter("materialDocumentID" + i)!=null && !request.getParameter("materialDocumentID"+i).equalsIgnoreCase("")){
														matDocId 				=	request.getParameter("materialDocumentID"+i).toString();
													}
													if (bat_qty >= 0) {
														bat_qty 					=	bat_qty - qtyreceived1;
													} 
												 /*** --- upate inventory batch -------------*/
													dao.getUpdateInventory(qtyreceived1,viVO1.getMaterialId(),viVO1.getBatchNo(),Integer.parseInt(request.getParameter("locationidnew" + i)), Integer.parseInt(request.getParameter("recotherstoreid" + i)),matDocId);	
												 int itemcatno 						=	0;
												 String matserviceid                = "";
												 String price_control 				=	"";
												 double mov_price 					=	0;
												 double std_price 					=	0;
												 double act_price 					=	0;
												 int unres 							=	0;
												 int qly 							=	0;
												 int con_unres 						=	0;
												 int con_qly 						=	0;
											     int 	totqty 						=	0;
												 double totprice 					=	0;
												 reversionList                      =	dao.getReversionListForOther(viVO1.getPoid(),(int)viVO1.getLineId());	
												 Iterator it2                       =	reversionList.iterator();
												 while(it2.hasNext()){
													 ReservationItemTbl rest        = (ReservationItemTbl)it2.next(); 
													 if(rest.getMasterItemCategoryTbl()!=null){
														 itemcatno						= rest.getMasterItemCategoryTbl().getItemCategoryId(); 
													 }
												 }
												 itemcatno 							=	1001;
												 matserviceid 						=	viVO1.getMaterialId();
														list3					    =	dao.getMaterialStore(matserviceid, request.getParameter("locationidnew" + i), request.getParameter("recotherstoreid" + i));
														Iterator it3                =	list3.iterator();
														while(it3.hasNext()){
															MasterMaterialStoreTbl mms   = (MasterMaterialStoreTbl) it3.next();
															if(mms.getTotalStock()!=null){
																totqty 				   =	mms.getTotalStock() ;
															}
															if(mms.getStoreStockInUnrestricted()!=null){
																unres 				   =	mms.getStoreStockInUnrestricted();
															}	
															if(mms.getStoreStockInQuality()!=null){
																qly 				   =	mms.getStoreStockInQuality();
															}	
															if(mms.getStoreStockInConsignmentUnrestricted()!=null){
																con_unres 			   =	mms.getStoreStockInConsignmentUnrestricted();
															}	
															if(mms.getStoreStockInConsignmentQuality()!=null){
																con_qly 			   =	mms.getStoreStockInConsignmentQuality();
															}	
														}
												    list5                           =	dao.getMasterMaterialServiceHeader(matserviceid);
													Iterator i5                     =	list5.iterator();
													while(i5.hasNext()){
														MsMatServiceHeaderSpTbl mmsht=(MsMatServiceHeaderSpTbl)i5.next();
														if(mmsht.getPriceControl()!=null && mmsht.getPriceControl().equalsIgnoreCase("")){
															price_control 			=  mmsht.getPriceControl(); 
														}
														if(mmsht.getMovingPrice()!=null && !mmsht.getMovingPrice().equals("")){
															mov_price               =  mmsht.getMovingPrice();
														}
														if(mmsht.getStandaredPrice()!=null && !mmsht.getStandaredPrice().equals("")){
															std_price               = mmsht.getStandaredPrice();
														}
													}
													if (price_control.equals("Moving Average Price")|| price_control == "price_control") {
															act_price 				=	(int) mov_price;
														} else {
															act_price 				=	std_price;
														}
													itemcatno 						=	1001;
													int qtyreceived 				=	Integer.parseInt(request.getParameter("qtyDelivered" + i).toString());
													int stid 						=	Integer.parseInt(request.getParameter("stockid" + i).toString());
													if (itemcatno == 1001) {
														if (stid == 1001) {
															if (con_unres != 0)
																con_unres -= qtyreceived;
														} else {
															if (con_qly != 0)
																con_qly -= qtyreceived;
														}
													} else {
														if (stid == 1001) {
															if (unres != 0)
																unres -= qtyreceived;
														} else {
															if (qly != 0)
																qly -= qtyreceived;
														}
													}
													if (totqty != 0)
														totqty = totqty - qtyreceived;
														totprice = (act_price * totqty);
														/*** --------------- getting  valuation class ------------------      */
														Integer Val_class				=	dao.getValuationClassID(matserviceid+"");
														if(Val_class!=0){
															double Camt 				=	0;
															double Damt 				=	0;
															Camt 						=	(act_price * qtyreceived);
															Damt 						=	Camt;
														MasterMmfiIntegrationTbl bean1 =	dao.getMasterMmfiObject(viVO1.getLocationid(), bean.getMovementTypeId(), Val_class);
														/*** -------------- setting values to mmfiTransaction posting table -------------- */
														mtpt.setDocumentId(id);
														if(viVO1.getLocationid()!=null && !viVO1.getLocationid().equalsIgnoreCase("")){
															mlt1.setLocationId(Integer.parseInt(viVO1.getLocationid()));
															mtpt.setMasterLocationTbl(mlt1);
														}
														mvc.setValuationClassId(Val_class);
														mtp.setMasterValuationClassTbl(mvc);
														if(bean1.getMasterAccountKeyTbl()!=null){
															mat.setAccountKeyId(bean1.getMasterAccountKeyTbl().getAccountKeyId());
														}
														mtpt.setMasterAccountKeyTbl(mat);
														if(bean1.getMasterTransactionTypesTbl()!=null){
															mtt.setTransactionTypeId(bean1.getMasterTransactionTypesTbl().getTransactionTypeId());
														}
														mtpt.setMasterTransactionTypesTbl(mtt);
														mmt1.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
														mtpt.setMasterMovementTypeTbl(mmt1);
														if(bean1.getMasterGlAccountTblByDebitGlAccountId()!=null){
															mtp.setMasterGlAccountTblByDebitGlAccountId(bean1.getMasterGlAccountTblByDebitGlAccountId());
														}
														mtpt.setDebitPostingKey("Debit");
														mtpt.setDebitAmount(Damt);
														if(bean1.getMasterGlAccountTblByCreditGlAccountId()!=null){
															mtp.setMasterGlAccountTblByCreditGlAccountId(bean1.getMasterGlAccountTblByCreditGlAccountId());
														}	
														mtpt.setCreditPostingKey("Credit");
														mtpt.setCreditAmount(Camt);
														util.save(mtpt);
														/*** ------------  mmfi transger posting saved done -------*/
														//if (!exit) {
															dao.getUpdateMasterMaterialStoreFromGoodsIssue(totqty,unres,qly,con_unres,con_qly,totprice,matserviceid,Integer.parseInt(request.getParameter("locationidnew" + i)), Integer.parseInt(request.getParameter("recotherstoreid" + i)));
														
													}	// end of valuation 
												}
											}// End of for loop
								   }// End of table length 
								 request.setAttribute("mess","Successfully Created,:Material Documentid:"+id);
								} 
			  				}// End of the savegoods flag
		  }else{
			  request.setAttribute("status","resubmit");
			  return mapping.findForward("reSubmit");
		  }
	  }catch (Exception e) {
		  util.printStackTraceMessage(e);
			log.error(e);
	  }
	  return mapping.findForward("success");
  }	
  /*** -------- fetching Goods Transfer posting -------------------*/
  public ActionForward fetchGoodsTransferPosting(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		ArrayList reversionList                   	    =   new ArrayList();   
		ArrayList inventoryList                         =   new ArrayList();
		ArrayList  list2                                =   new ArrayList();
		ArrayList movementTypeList          		    =	new ArrayList();
	    try{
			HttpSession sessobj 						=	request.getSession(); 	
			GoodsInventoryReceivedInputVO bean 			=	(GoodsInventoryReceivedInputVO) form;	
			if (request.getParameter("transaction").equals("Transfer Posting")) {
				reversionList							=	dao.fetchGoodswrtReservation(bean.getPoid());
				/***  --------- getting Reversion item  list size */
			    Iterator it                      		=	reversionList.iterator();
			    while(it.hasNext()){
				   ReservationItemTbl rit       		=	(ReservationItemTbl)it.next();
				   int sum 								=	0;
				   if(rit.getReservationHeaderTbl()!=null){
				    	if(rit.getReservationHeaderTbl().getMasterMovementTypeTbl()!=null){
				    		request.setAttribute("resmovementtypeid",rit.getReservationHeaderTbl().getMasterMovementTypeTbl().getMovementTypeId());
				    	}	
				    }
				   sum                         			=	dao.getTotalDeliveryFromGoodsIssue(bean.getPoid(), rit.getLineItemId());
				   /*** ------------- getting Inventory List -------------------*/
				   inventoryList               			=	dao.getInventoryList(rit.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),rit.getMasterStoreTblByItem().getStoreId());
				   Iterator inventoryIterator  			=	inventoryList.iterator();
				   while(inventoryIterator.hasNext()){
					   	InventoryBatchTbl inventoryBean =	(InventoryBatchTbl) inventoryIterator.next();
					   	GoodsInventoryReceivedInputVO bean1 =	new GoodsInventoryReceivedInputVO();
					   	if(rit.getReservationHeaderTbl()!=null){
						   if(rit.getReservationHeaderTbl().getReservationId()!=null){
							   bean1.setPoid(rit.getReservationHeaderTbl().getReservationId());
						   }
					     }
					   bean1.setLineId(rit.getLineItemId());
					   if(rit.getMsMatServiceHeaderSpTbl()!=null){
						   if(rit.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){	
							   bean1.setMaterialId(rit.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"");
						   }	   
					   }
					   if(rit.getMsMatServiceHeaderSpTbl()!=null){
						   if(rit.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){	
							   bean1.setMaterialDesc(rit.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						   }	   
					   }
					   if(rit.getMasterUomTbl()!=null){
						   if(rit.getMasterUomTbl().getUomDesc()!=null){
							   bean1.setUomdesc(rit.getMasterUomTbl().getUomDesc());
						   }
					   }
					   if(rit.getMasterLocationTbl()!=null){
						   if(rit.getMasterLocationTbl().getLocationDesc()!=null){
							   bean1.setLocation(rit.getMasterLocationTbl().getLocationDesc());
						   }
					   }
					   if(rit.getMasterStoreTblByItem()!=null){
						   if(rit.getMasterStoreTblByItem().getStoreDesc()!=null){
							   bean1.setStore(rit.getMasterStoreTblByItem().getStoreDesc());
						   }
					   }
					   if(rit.getQantity()!=null){
						   bean1.setQuantityOrdered(Double.parseDouble(rit.getQantity().toString()));
					   }
					   if(rit.getMasterLocationTbl()!=null){
						   if(rit.getMasterLocationTbl().getLocationId()!=null){
							   bean1.setLocationid(rit.getMasterLocationTbl().getLocationId()+"");
						   }
					   }
					   if(rit.getMasterUomTbl()!=null){
						   if(rit.getMasterUomTbl().getUomId()!=null){
							   bean1.setUom(rit.getMasterUomTbl().getUomId()+"");
						   }
					   }
					   if(rit.getMasterStoreTblByItem()!=null){
						   if(rit.getMasterStoreTblByItem().getStoreId()!=null){
							   bean1.setStoreid(rit.getMasterStoreTblByItem().getStoreId()+"");
						   }
					   }
					   if(inventoryBean.getBatchNo()!=null){
						   bean1.setBatchNo(inventoryBean.getBatchNo());
					   }
					   if(inventoryBean.getQuantity()!=null){
						   bean1.setBatchQty(inventoryBean.getQuantity()-inventoryBean.getIssueQuantity());
					   }
					   bean1.setMaterialdocid(inventoryBean.getMaterialDocumentId());
					   if(rit.getMasterCostCenterTbl()!=null){
						   if(rit.getMasterCostCenterTbl().getCostCenterId()!=null){
							   bean1.setCostcenterid(rit.getMasterCostCenterTbl().getCostCenterId()+"");
						   }
					   }
					   if(rit.getMasterCostCenterTbl()!=null){
						   if(rit.getMasterCostCenterTbl().getCostCenterShortDesc()!=null){
							   bean1.setCostcenterdesc(rit.getMasterCostCenterTbl().getCostCenterShortDesc());
						   }
					   }
					   if(rit.getMasterLocationTbl()!=null ){
						   if(rit.getMasterLocationTbl().getLocationId()!=null){
							   bean1.setRec_location_id(rit.getReservationHeaderTbl().getMasterLocationTblByReceivingLocationId().getLocationId()+"");
						   }
					   }
					   if(rit.getMasterLocationTbl()!=null ){
						   if(rit.getMasterLocationTbl().getLocationDesc()!=null){
							   bean1.setRec_location(rit.getReservationHeaderTbl().getMasterLocationTblByReceivingLocationId().getLocationDesc());
						   	}
					   }
					   if(rit.getMasterStoreTblByItem()!=null){
						   if(rit.getMasterStoreTblByItem().getStoreId()!=null){
							   bean1.setRec_store_id(rit.getReservationHeaderTbl().getMasterStoreTbl().getStoreId()+"");
						   }
					   }
					   if(rit.getMasterStoreTblByItem()!=null){
						   if(rit.getMasterStoreTblByItem().getStoreDesc()!=null){
							   bean1.setRec_store(rit.getReservationHeaderTbl().getMasterStoreTbl().getStoreDesc());
						   }
					   }
					   list2.add(bean1);
			   }	
			    sessobj.setAttribute("transpost", list2);
				sessobj.setAttribute("invoiceno",new String("" + bean.getPoid()));
				sessobj.setAttribute("transactionitem", "Transfer Posting");
				sessobj.setAttribute("transactionspecification","Transfer Posting");
				sessobj.setAttribute("refdoctype", "Reservation");
				movementTypeList       				=	dao.getmovementTypeList(bean.getTransaction());
				if(movementTypeList.size()!=0){
					sessobj.setAttribute("MovementTypeList", movementTypeList);
				}
			    }
			  }		   
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
  /*** --------- saving Transfer posting ----------------- */
  public ActionForward saveTransferPost(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
	  try{
		  TokenProcessor tp		=	TokenProcessor.getInstance();
		  if(tp.isTokenValid(request,true)) {
			  GoodsInventoryReceivedInputVO bean 					=	(GoodsInventoryReceivedInputVO) form;
			  MasterMovementTypeTbl       mmt                     	=   new MasterMovementTypeTbl();
			  /*** -------- saving goods Transfer Posting   start ---------------*/
			  TransferPostingHeaderTbl  postingHead 					=	new TransferPostingHeaderTbl();
			  TransferPostingItemTbl    postingItem                  =	new TransferPostingItemTbl();
			  HttpSession userSession								=	request.getSession(false);
			  UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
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
			  Date date												=	new Date();  
			  int year 												=	Calendar.getInstance().get(Calendar.YEAR);
			  if(bean.getPoid()!=null && !bean.getPoid().equalsIgnoreCase("")){
				  postingHead.setDocumentId(bean.getPoid());
			  }
			  postingHead.setTransactionId("TRANSFER");
			  if(request.getParameter("documentdate")!=null && !request.getParameter("documentdate").equalsIgnoreCase("")){
				  postingHead. setDocumentDate(util. convertStringToDateFormat(request.getParameter("documentdate")));
			  }
			  if(request.getParameter("postingdate")!=null && !request.getParameter("postingdate").equalsIgnoreCase("")){
				  postingHead.setPostingDate(util. convertStringToDateFormat(request.getParameter("postingdate")));
			  }
			  if(bean.getMovementTypeId()!=null && !bean.getMovementTypeId().equalsIgnoreCase("")){
				  mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
				  postingHead.setMasterMovementTypeTbl(mmt);
			  } 
			  postingHead.setGenetatedDate(date);
			  postingHead.setGeneratedBy(genBy);
			  Calendar cal1 										  =	Calendar.getInstance();
			  cal1.getTime();
			  postingHead.setGeneratedTime(cal1.getTime());
			  String id 											  =	util.getCurrentRunningNumber(1077,year,user.getMasterServiceEntityTbl().getServiceEntityId());
			  boolean saveFlag                                      =	false;
			  if(id!=null && !id.equalsIgnoreCase("")){
				  postingHead.setMaterialDocumentId(id);
				  util.updateCurrentRunningNumber(1077,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
				  saveFlag                                          =	util.save(postingHead);
				  /*** -------- saving done with transfer posting header  -----------------*/
			  }
			  if(saveFlag){
				  postingItem.setTransferPostingHeaderTbl(postingHead);
				  ArrayList al11 									=	new ArrayList();
				  if (userSession.getAttribute("transpost") != null) {
					  al11 										=	(ArrayList) userSession.getAttribute("transpost");
				  }
				  int i 											=	1;
				  Iterator it 									=	al11.iterator();
				  while (it.hasNext()) {
					  GoodsInventoryReceivedInputVO viVO1 		=	(GoodsInventoryReceivedInputVO) it.next();
					  if (request.getParameter("transferline" + i) != null)
						  if (request.getParameter("transferline" + i).equals("on")) {
							  int qtyreceived1 					=	Integer.parseInt(request.getParameter("transquantity" + i).toString());
							  int bat_qty 						=	0;
							  int iss_qty							=	0;
							  Date dop							=	null;
							  Date expdate						=	null;
							  ArrayList<InventoryBatchTbl>  inventoryList            = 	dao.getInverntoryList(viVO1.getMaterialdocid(),viVO1.getMaterialId(), viVO1.getBatchNo(), viVO1.getStoreid());
							  Iterator it1                        =   inventoryList.iterator();
							  while(it1.hasNext()){
								  InventoryBatchTbl inventorybean = (InventoryBatchTbl)it1.next();
								  bat_qty                         = inventorybean.getQuantity();
								  iss_qty                         = inventorybean.getIssueQuantity();
								  expdate                         = inventorybean.getExpDate();
								  dop                             = inventorybean.getProductionDate();
							  }	
							  if (bat_qty >= 0) {
								  iss_qty						=	iss_qty+qtyreceived1;
								  bat_qty 					=	bat_qty - iss_qty;
								  if (bat_qty < 0){
								  }
							  }else {
							  }
							  /***--------- update InventoryBatch ------------------	 */
							  dao.updaeInventoryBatch(iss_qty,viVO1.getMaterialId(),viVO1.getBatchNo(),viVO1.getStoreid());
							  /*** ------------- saving inventory table ---------------- */
							  InventoryBatchTbl inventoryBatch    = new InventoryBatchTbl();
							  MsMatServiceHeaderSpTbl mmsh = new MsMatServiceHeaderSpTbl();
							  MasterStoreTbl mst                  = new MasterStoreTbl();
							  MasterStoreTbl mst1                  = new MasterStoreTbl();
							  MasterLocationTbl mcl               = new MasterLocationTbl();
							  inventoryBatch.setMaterialDocumentId(id);
							  if(viVO1.getMaterialId()!=null){
								  mmsh.setMaterialServiceSpId(viVO1.getMaterialId());
								  mmsh.setMaterialDesc(viVO1.getMaterialDesc());
								  inventoryBatch.setMsMatServiceHeaderSpTbl(mmsh);
							  }
							  if(viVO1.getBatchNo()!=null && !viVO1.getBatchNo().equalsIgnoreCase("")){
								  inventoryBatch.setBatchNo(viVO1.getBatchNo());
							  }
							  inventoryBatch.setGeneratedDate(date); //  setGenetatedDate(date);
							  inventoryBatch.setGeneratedBy(genBy);
							  inventoryBatch.setGeneratedTime(cal1.getTime());
							  if(viVO1.getRec_location_id()!=null && !viVO1.getRec_location_id().equalsIgnoreCase("")){
								  mcl.setLocationId(Integer.parseInt(viVO1.getRec_location_id()));
								  inventoryBatch.setMasterLocationTbl(mcl);
							  }
							  if(viVO1.getRec_store_id()!=null && !viVO1.getRec_store_id().equalsIgnoreCase("")){
								  mst.setStoreId(Integer.parseInt(viVO1.getRec_store_id()));
								  inventoryBatch.setMasterStoreTbl(mst);
							  }
							  inventoryBatch.setQuantity(qtyreceived1);
							  inventoryBatch.setIssueQuantity(0);
							  inventoryBatch.setExpDate(expdate);
							  inventoryBatch.setProductionDate(dop);
							  util.save(inventoryBatch);
							  /*** --------inventory saving done ;;;;;;;;; ----------- */
							  /** --------- updating total stock in Master material total Stock -----------*/
							  int  totqty                                                 =	0;
							  ArrayList<MasterMaterialStoreTbl>	list2					=	dao.getMaterialStore(viVO1.getMaterialId(), viVO1.getLocationid(), viVO1.getStoreid());
							  Iterator it2                								=	list2.iterator();
							  while(it2.hasNext()){
								  MasterMaterialStoreTbl mms   							=	(MasterMaterialStoreTbl) it2.next();
								  if(mms.getTotalStock()!=null){
									  totqty 				   								=	mms.getTotalStock() ;
								  }
							  }
							  int  qtyreceived                                            =	0;
							  if(request.getParameter("transquantity" + i)!=null){
								  qtyreceived                                             =	Integer.parseInt(request.getParameter("transquantity" + i).toString()); 
							  }
							  totqty	 													=	totqty - qtyreceived;
							  dao.updateMaterialMaster(totqty,viVO1.getMaterialId(), viVO1.getLocationid(), viVO1.getStoreid());
							  int totqty1                                                 =	0;
							  ArrayList<MasterMaterialStoreTbl>	list3					=	dao.getMaterialStore(viVO1.getMaterialId(), viVO1.getRec_location_id(), viVO1.getRec_store_id());
							  Iterator it3                								=	list3.iterator();
							  while(it3.hasNext()){
								  MasterMaterialStoreTbl mms   							=	(MasterMaterialStoreTbl) it3.next();
								  if(mms.getTotalStock()!=null){
									  totqty1 				   							=	mms.getTotalStock() ;
								  }
							  }
							  totqty1														= totqty1+qtyreceived;
							  dao.updateMaterialMaster(totqty1,viVO1.getMaterialId(), viVO1.getRec_location_id(), viVO1.getRec_store_id());
							  /*** --------- transfer posting Item setting values start --------------- */
							  postingItem.setLineItemNo((int)viVO1.getLineId());
							  postingItem.setMsMatServiceHeaderSpTbl(mmsh);
							  postingItem.setRefDocumentId(viVO1.getMaterialdocid());
							  //postingItem.set
							  postingItem.setQuantity(Integer.parseInt(request.getParameter("transquantity" + i)));
							  mst.setStoreId(Integer.parseInt(viVO1.getStoreid()));
							  // setting from store
							  postingItem.setMasterStoreTblByFromStoreId(mst);
							  mst1.setStoreId(Integer.parseInt(viVO1.getRec_store_id()));
							  // setting to store
							  postingItem.setMasterStoreTblByToStoreId(mst1);
							  // setting from location
							  mcl.setLocationId(Integer.parseInt(viVO1.getLocationid()));
							  postingItem.setMasterLocationTblByFromLocationId(mcl);
							  postingItem.setBatchNo(viVO1.getBatchNo());
							  // setting tolocation
							  mcl.setLocationId(Integer.parseInt(viVO1.getRec_location_id()));
							  postingItem.setMasterLocationTblByToLocationId(mcl);
							  postingItem.setStatus("open");
							  postingItem.setMaterialServiceDesc(viVO1.getMaterialDesc());
							  postingItem.setDestinationBatchNo(Integer.parseInt(request.getParameter("destbatchNo" + i)));
							  if(viVO1.getUom()!=null && !viVO1.getUom().equals("")){
								  MasterUomTbl	uom	=	new MasterUomTbl();
								  uom.setUomId(Integer.parseInt(viVO1.getUom()));
								  postingItem.setMasterUomTbl(uom);
							  }
							  util.save(postingItem);
							  /*** -------- saving done with transfer posting item save ----------------done */
						  }
				  }
				  i++;	
			  }
			  request.setAttribute("mess","Successfully Created,:Material Documentid:"+id);
			  userSession.setAttribute("transpost",null);
		  }else{
			  request.setAttribute("status","resubmit");
			  return mapping.findForward("reSubmit");
		  }
	  }catch (Exception e) {
		  util.printStackTraceMessage(e);
			log.error(e);
	  }
	  return mapping.findForward("success");
  }
  
  /**** ---------------- fetchGoodsTransferPostingOthers -------------------- */
  
  public ActionForward fetchGoodsTransferPostingOthers(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
	  try{
		  HttpSession sessobj 					=	request.getSession();
		  GoodsInventoryReceivedInputVO bean 	=	(GoodsInventoryReceivedInputVO) form;
		  ArrayList stokeTypeList             	=	new ArrayList(); 
	  	  ArrayList movementTypeList          	=	new ArrayList();
	  	  ArrayList valuationList          		=	new ArrayList();
	 	  ArrayList transferStoreList         	=   new ArrayList();
	 	  ArrayList locationList              	=   new ArrayList();
	 	  ArrayList vendorList               	=   new ArrayList();
	 	  ArrayList costCenterList           	=	new ArrayList();
		  if (request.getParameter("transaction").equals("Transfer Posting")) {
				stokeTypeList					=	dao.getStokeTypeList();
				if(stokeTypeList.size()!=0){
					sessobj.setAttribute("StockTypeList", stokeTypeList);
				}
				movementTypeList       			=	dao.getmovementTypeList(bean.getTransaction());
				if(movementTypeList.size()!=0){
					sessobj.setAttribute("MovementTypeList", movementTypeList);
				}
				valuationList               	=   dao.getMasterValuationList();
				if(valuationList.size()!=0){
					sessobj.setAttribute("valuationClass", valuationList);
				}
				ArrayList profitCenterList     	=	new ArrayList();
				profitCenterList           		=   dao.getProfitCenterList();
				if(profitCenterList.size()!=0){
					sessobj.setAttribute("ProfitCenterList", profitCenterList);
				}
				transferStoreList          		=   dao.getStoreList();
				if(transferStoreList.size()!=0){
					sessobj.setAttribute("transferStoreList", transferStoreList);
				}
				/*** -----------  getting Location List ---------------        */
				locationList					=    dao.getLocationList();
				if(locationList!=null){
					sessobj.setAttribute("InventoryLocationList", locationList);
				}
				/*** -----------  getting materialDes List ---------------        */
				vendorList						=	dao.getVendorList();	
				if(vendorList.size()!=0){
					sessobj.setAttribute("InventoryVendorList", vendorList);
				}
				costCenterList					=   dao.getCostCenterList();
				if(costCenterList.size()!=0){
					sessobj.setAttribute("CostCenterList", costCenterList);
				}
				sessobj.setAttribute("invoiceno",new String("" + bean.getPoid()));
				sessobj.setAttribute("transactionitem", "Transfer Posting");
				sessobj.setAttribute("transactionspecification","Transfer PostingOthers");
				sessobj.setAttribute("refdoctype", "Others");
		  }
	  }catch (Exception e) {
		  util.printStackTraceMessage(e);
			log.error(e);
	  }
		return mapping.findForward("success");
     }
  
 /***  ------------ search method for inventory batch Search .jsp --------------- */
  
  public ActionForward searchInventoryBatch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		GoodsInventoryReceivedInputVO vo 		  =	new GoodsInventoryReceivedInputVO();
		vo.setLocationid(request.getParameter("locationid"));
		vo.setStoreid(request.getParameter("storeid"));
		vo.setMaterialId(request.getParameter("matidval"));
		ArrayList<InventoryBatchTbl> list        = new ArrayList<InventoryBatchTbl>();								;
		if(vo.getMaterialId()!=null && !vo.getMaterialId().equalsIgnoreCase("") && request.getParameter("fromLocation")!=null && !request.getParameter("fromLocation").equalsIgnoreCase("") && request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equalsIgnoreCase("")  ){
			list                                  =  dao.getInventoryList2(vo.getMaterialId(),Integer.parseInt(request.getParameter("fromLocation")),Integer.parseInt(request.getParameter("fromStore")));
		}
		JQueryDataTableParamModel param 		  = DataTablesParamUtility.getParam(request);
		String sEcho 							  =	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 							  =	new JsonArray(); //data that will be shown in the table
		iTotalRecords 							  =	list.size();
		List<InventoryBatchTbl> inventory   	  = new LinkedList<InventoryBatchTbl>();
		for(InventoryBatchTbl ed : list){
			if((ed.getMsMatServiceHeaderSpTbl() !=null && ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null &&  ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getMsMatServiceHeaderSpTbl() !=null && ed.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && ed.getMsMatServiceHeaderSpTbl().getMaterialDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getMasterLocationTbl()!=null &&  ed.getMasterLocationTbl().getLocationDesc()!=null && ed.getMasterLocationTbl().getLocationDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getMasterStoreTbl()!=null &&  ed.getMasterStoreTbl().getStoreDesc()!=null &&  ed.getMasterStoreTbl().getStoreDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getBatchNo() !=null && ed.getBatchNo().toString().toLowerCase().contains(param.sSearch.toLowerCase()))
					||(ed.getQuantity()!=0 &&  ed.getQuantity() .toString() .toLowerCase().contains(param.sSearch.toLowerCase()))
			        || (ed.getMaterialDocumentId()!=null && ed.getMaterialDocumentId().toLowerCase().contains(param.sSearch.toLowerCase()))){
				inventory.add(ed); // add episode that matches given search criterion
			}
		}
		iTotalDisplayRecords 					 =	inventory.size(); // number of episodes that match search criterion should be returned
		final int sortColumnIndex				 =	param.iSortColumnIndex;
		final int sortDirection 				 =	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(inventory, new Comparator<InventoryBatchTbl>() {
			//@Override
			public int compare(InventoryBatchTbl ed1, InventoryBatchTbl ed2) {	
				switch(sortColumnIndex) {
					case 0:
						return ed1.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().compareTo(ed2.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()) * sortDirection;
					case 1:
						if(ed1.getMsMatServiceHeaderSpTbl().getMaterialDesc() !=null && ed2.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
							if(ed1.getMsMatServiceHeaderSpTbl().getMaterialDesc() !=null && ed2.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
								return ed1.getMsMatServiceHeaderSpTbl().getMaterialDesc().compareTo(ed2.getMsMatServiceHeaderSpTbl().getMaterialDesc()) * sortDirection;
							}
						}else{
							return 0;
						}
					case 2:
						if(ed1.getMasterLocationTbl() !=null && ed2.getMasterLocationTbl() !=null){
							if(ed1.getMasterLocationTbl().getLocationDesc()!=null && ed2.getMasterLocationTbl().getLocationDesc() !=null){
								return ed1.getMasterLocationTbl().getLocationDesc().compareTo(ed2.getMasterLocationTbl().getLocationDesc()) * sortDirection;
							}
						}else{
							return 0;
						}
				    case 3:
						if(ed1.getMasterStoreTbl() !=null && ed2.getMasterStoreTbl() !=null){
							if(ed1.getMasterStoreTbl().getStoreId()!=null && ed2.getMasterStoreTbl().getStoreId()!=null){
								return ed1.getMasterStoreTbl().getStoreId().compareTo(ed2.getMasterStoreTbl().getStoreId()) * sortDirection;
							}
						}else{
							return 0;
						}	
				    case 4:
						if(ed1.getBatchNo()!=null && !ed2.getBatchNo().equalsIgnoreCase("")){
							return ed1.getBatchNo().compareTo(ed2.getBatchNo()) * sortDirection;
						}else{
							return 0;
						}
				    case 5:
						if(ed1.getQuantity()!=null  ){
							return ed1.getQuantity().compareTo(ed2.getQuantity()) * sortDirection;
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
			
			for(InventoryBatchTbl ed : inventory) {
				JsonArray row 	= 	new JsonArray();
				if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//material Id
				if(ed.getMsMatServiceHeaderSpTbl()!=null && ed.getMsMatServiceHeaderSpTbl().getMaterialDesc() !=null){
					row.add(new JsonPrimitive(ed.getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Materila Desc  
				if(ed.getMasterLocationTbl()!=null && !ed.getMasterLocationTbl().getLocationDesc().equals("")){
					row.add(new JsonPrimitive(ed.getMasterLocationTbl().getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMasterStoreTbl()!=null && !ed.getMasterStoreTbl().getStoreDesc().equalsIgnoreCase("")  ){
					row.add(new JsonPrimitive(ed.getMasterStoreTbl().getStoreDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getBatchNo()!=null && !ed.getBatchNo().equalsIgnoreCase("") ){
					row.add(new JsonPrimitive(ed.getBatchNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getQuantity()!=null ){
					row.add(new JsonPrimitive(ed.getQuantity()-ed.getIssueQuantity()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.getMaterialDocumentId()!=null){
					row.add(new JsonPrimitive(ed.getMaterialDocumentId()));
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
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
  }	// end of search
 public ActionForward saveTransferPostOther(ActionMapping mapping,ActionForm form,HttpServletRequest request ,HttpServletResponse response)throws Exception {
	try{
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			GoodsInventoryReceivedInputVO bean		 	            =	(GoodsInventoryReceivedInputVO) form;
			TransferPostingHeaderTbl  postingHead 		            =	new TransferPostingHeaderTbl();
			TransferPostingItemTbl    postingItem                  	=	new TransferPostingItemTbl();
			HttpSession userSession									=	request.getSession(false);
			MasterMovementTypeTbl       mmt                     	=   new MasterMovementTypeTbl();
			 UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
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
			 Date date												=	new Date();  
			 int year 												=	Calendar.getInstance().get(Calendar.YEAR);
			 if(request.getParameter("deliveryno")!=null && !request.getParameter("deliveryno").equalsIgnoreCase("") ){
				 	postingHead.setDocumentId(request.getParameter("deliveryno"));
			 }	
			 postingHead.setTransactionId("TRANSFER");
			 if(request.getParameter("documentdate")!=null && !request.getParameter("documentdate").equalsIgnoreCase("")){
				 postingHead. setDocumentDate(util. convertStringToDateFormat(request.getParameter("documentdate")));
				}
			 if(request.getParameter("postingdate")!=null && !request.getParameter("postingdate").equalsIgnoreCase("")){
				 postingHead.setPostingDate(util. convertStringToDateFormat(request.getParameter("postingdate")));
			 }
			 if(bean.getMovementTypeId()!=null && !bean.getMovementTypeId().equalsIgnoreCase("")){
					mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
					postingHead.setMasterMovementTypeTbl(mmt);
			 } 
			 postingHead.setGenetatedDate(date);
			 postingHead.setGeneratedBy(genBy);
			 Calendar cal1 										  =	Calendar.getInstance();
			 cal1.getTime();
			 postingHead.setGeneratedTime(cal1.getTime());
			//added by rajababu for synchronized
			 String id =null;
			 synchronized(this){
				     id 									    =	dao.getCurrentRunningAndUpdateNumberGrnOthers(1065,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				}
			 //String id 									    =	util.getCurrentRunningNumber(1077,year,user.getMasterServiceEntityTbl().getServiceEntityId());
			 boolean saveFlag                                     =	false;
			 if(id!=null && !id.equalsIgnoreCase("")){
				postingHead.setMaterialDocumentId(id);
				saveFlag                                          =	util.save(postingHead);
					/*** -------- saving done with transfer posting header  -----------------*/
			}
			if(saveFlag){
				/***  -------- transfer posting item table saving started ----------*/
				postingItem.setTransferPostingHeaderTbl(postingHead);
				int tablelength 								=	0;
				if (request.getParameter("transferotherlen") != null) {
					tablelength =Integer.parseInt(request.getParameter("transferotherlen").toString());
				}
				if (tablelength != 0) {
					for (int i = 1; i <= tablelength; i++) {
						if (request.getParameter("grnoother" + i) != null)
							if (request.getParameter("grnoother" + i).equals("on")){
								int qtyreceived1 =Integer.parseInt(request.getParameter("qtyDelivered" + i).toString());
								int bat_qty 						=	0;
								int iss_qty							=	0;
								Date dop							=   new Date();
								/*** --- getting inventory batch list  ----- */
								String materialId                   ="";
								if(request.getParameter("materialid" + i)!=null && !request.getParameter("materialid" + i).equalsIgnoreCase("")){
									materialId                      =  request.getParameter("materialid" + i);
								}
								String batchNo                      =	"";
								if(request.getParameter("batchno" + i)!=null && !request.getParameter("batchno" + i).equalsIgnoreCase("")){
									batchNo                         =	request.getParameter("batchno" + i);
								}
								String storeId                      = "";
								if(request.getParameter("recotherstoreid" + i)!=null && !request.getParameter("recotherstoreid" + i).equalsIgnoreCase("")){
									storeId                         =  request.getParameter("recotherstoreid" + i);
								}
								String materialDocumentID                   = "";
								if(request.getParameter("materialDocumentID"+i)!=null && !request.getParameter("materialDocumentID"+i).equalsIgnoreCase("") ){
									materialDocumentID                      = request.getParameter("materialDocumentID"+i);
								}
								
								ArrayList<InventoryBatchTbl> inventorylist             =	dao.getInverntoryListByMaterial(materialId, batchNo, storeId,materialDocumentID);
								Iterator<InventoryBatchTbl>  it      = inventorylist.iterator();
								while(it.hasNext()){
									InventoryBatchTbl inv            =	(InventoryBatchTbl)it.next();
									if(inv.getQuantity()!=null){
									 bat_qty                          = inv.getQuantity();
									}
									iss_qty                          = inv.getIssueQuantity();
									dop                              = inv.getProductionDate();
								}
								if (bat_qty >= 0) {
									iss_qty							 =	iss_qty+qtyreceived1;
									bat_qty 						 =	bat_qty - iss_qty;
								} 
								/*** -------------- update inventory Batch ----------------- */
								dao.updaeInventoryBatchByMaterial(iss_qty, materialId, batchNo, storeId, materialDocumentID);
								/*** ------------- saving inventory table ---------------- */
								InventoryBatchTbl inventoryBatch    =	new InventoryBatchTbl();
								MsMatServiceHeaderSpTbl mmsh =	new MsMatServiceHeaderSpTbl();
								MasterStoreTbl mst                  =	new MasterStoreTbl();
								MasterStoreTbl mst1                  =	new MasterStoreTbl();
								MasterLocationTbl mcl               =	new MasterLocationTbl();
								MasterUomTbl  mut                   =	new MasterUomTbl();
								
								if(request.getParameter("materialid" + i)!=null && !request.getParameter("materialid" + i).equalsIgnoreCase("")){
									mmsh.setMaterialServiceSpId(request.getParameter("materialid" + i));
									mmsh.setMaterialDesc(request.getParameter("materialname" + i));
									inventoryBatch.setMsMatServiceHeaderSpTbl(mmsh);
								}
								inventoryBatch.setMaterialDocumentId(id);
								
								if(request.getParameter("batchno" + i)!=null && !request.getParameter("batchno" + i).equalsIgnoreCase("")){
									inventoryBatch.setBatchNo(request.getParameter("batchno" + i));
								}
								inventoryBatch.setProductionDate(dop);
								inventoryBatch.setGeneratedDate(date); //  setGenetatedDate(date);
								inventoryBatch.setGeneratedBy(genBy);
								inventoryBatch.setGeneratedTime(cal1.getTime());
								int transferquantity = 0;
								if(request.getParameter("tolocation" + i)!=null && !request.getParameter("tolocation" + i).equalsIgnoreCase("")){
									mcl.setLocationId(Integer.parseInt(request.getParameter("tolocation" + i)));
									inventoryBatch.setMasterLocationTbl(mcl);
								}
								if(request.getParameter("tostore" + i)!=null && !request.getParameter("tostore" + i).equalsIgnoreCase("")){
									mst.setStoreId(Integer.parseInt(request.getParameter("tostore" + i)));
									inventoryBatch.setMasterStoreTbl(mst);
								}
								
								if (request.getParameter("qtyDelivered" + i)!= null && transferquantity!=0 ){
									transferquantity = Integer.parseInt( request.getParameter("qtyDelivered" + i));
								}	
								inventoryBatch.setExpDate(util. convertStringToDateFormat("29/03/2014"));
								inventoryBatch.setQuantity(Integer.parseInt( request.getParameter("qtyDelivered" + i)));
								inventoryBatch.setIssueQuantity(0);
								util.save(inventoryBatch);
								/*** ------- saving inventory batch  done ---------------- */
								/*** --------- transfer posting Item setting values start --------------- */
								postingItem.setTransferPostingHeaderTbl(postingHead);
								postingItem.setLineItemNo(i);
								postingItem.setMaterialServiceDesc(request.getParameter("materialname" + i));
								postingItem.setMsMatServiceHeaderSpTbl(mmsh);
								postingItem.setQuantity(Integer.parseInt(request.getParameter("qtyDelivered" + i)));
								mst1.setStoreId(Integer.parseInt(request.getParameter("recotherstoreid" + i)));
								postingItem.setMasterStoreTblByFromStoreId(mst1);
								mst.setStoreId(Integer.parseInt(request.getParameter("tostore" + i)));
								postingItem.setMasterStoreTblByToStoreId(mst);
								mcl.setLocationId(Integer.parseInt(request.getParameter("locationidnew" + i)));
								postingItem.setMasterLocationTblByFromLocationId(mcl);
								postingItem.setBatchNo(request.getParameter("batchno" + i));
								mcl.setLocationId(Integer.parseInt(request.getParameter("tolocation" + i)));
								postingItem.setMasterLocationTblByToLocationId(mcl);
								postingItem.setDestinationBatchNo(0);
								postingItem.setIssuedQuantity(0);
								postingItem.setStatus("open");
								postingItem.setRefDocumentId(materialDocumentID);
								if(request.getParameter("uomid" + i)!=null && !request.getParameter("uomid" + i).equalsIgnoreCase("") ){
									mut.setUomId(Integer.parseInt(request.getParameter("uomid" + i)));
									postingItem.setMasterUomTbl(mut);
								}
								if(request.getParameter("costcenter" + i)!=null && !request.getParameter("costcenter" + i).equalsIgnoreCase("")){
									MasterCostCenterTbl msc = new MasterCostCenterTbl();
									msc.setCostCenterId(Integer.parseInt(request.getParameter("costcenter" + i)));
									postingItem.setMasterCostCenterTbl(msc);
								}	
								//added by rajababu for pickup standard price
								MsMatServiceHeaderSpTbl msmatService = dao.updateStandardPrice(request.getParameter("materialid" + i).toString());
							 	  if(msmatService!=null){
							 	      Double standardpPrice = msmatService.getStandaredPrice();
							 	      if(request.getParameter("qtyDelivered"+i)!=null && !request.getParameter("qtyDelivered"+i).equalsIgnoreCase("")){
							 	         Double Amount         = standardpPrice * (Long.parseLong(request.getParameter("qtyDelivered"+i)));
							 	        postingItem.setAmount(Amount);
							 	     }else{
							 	    	postingItem.setAmount(standardpPrice);
							 		   
							 	   }	
							 	 }
								util.save(postingItem);
								/*** -------- saving done with transfer posting item save ----------------done */
								/** --------- updating total stock in Master material total Stock -----------*/
								int  totqty                                                 =	0;
							   ArrayList<MasterMaterialStoreTbl>	list2					=	dao.getMaterialStore(materialId, request.getParameter("locationidnew" + i), request.getParameter("recotherstoreid" + i));
								Iterator it2                								=	list2.iterator();
								while(it2.hasNext()){
									MasterMaterialStoreTbl mms   							=	(MasterMaterialStoreTbl) it2.next();
									if(mms.getTotalStock()!=null){
										totqty 				   								=	mms.getTotalStock() ;
									}
								}
								int  qtyreceived                                            =	0;
								if(request.getParameter("qtyDelivered" + i)!=null){
									qtyreceived                                             =	Integer.parseInt(request.getParameter("qtyDelivered" + i).toString()); 
								}
								totqty	 													=	totqty - qtyreceived;
								dao.updateMaterialMaster(totqty,materialId,   request.getParameter("locationidnew" + i),request.getParameter("recotherstoreid" + i));
								int totqty1                                                 =	0;
								ArrayList<MasterMaterialStoreTbl>	list3					=	dao.getMaterialStore(materialId, request.getParameter("locationidnew" + i), request.getParameter("tostore" + i));
								Iterator it3                								=	list3.iterator();
								 while(it3.hasNext()){
									MasterMaterialStoreTbl mms   							=	(MasterMaterialStoreTbl) it3.next();
									if(mms.getTotalStock()!=null){
										totqty1 				   							=	mms.getTotalStock() ;
									}
								}
								totqty1														= totqty1+qtyreceived;
								 dao.updateMaterialMaster(totqty1, materialId, request.getParameter("tolocation" + i), request.getParameter("tostore" + i));
							}
						}
					}
				}
				request.setAttribute("mess","Successfully Created,:Material Documentid: "+id);
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	}catch (Exception e) {
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("success");
 }// end of saving 
 
 	/*** ------------------ Material Document Document Search -------------------------- */
 
 public ActionForward materialSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList<MaterialDocumentId> list	=	new ArrayList<MaterialDocumentId>();
		String Condition		=	request.getParameter("tableName");
		if(Condition!=null && Condition.equalsIgnoreCase("Goods Receive")){
		ArrayList		list1                =	dao.getGoodsListByApproveFlag();
			Iterator it         =   list1.iterator();
			while(it.hasNext()){
				GoodsReceiveHeaderTbl bean = (GoodsReceiveHeaderTbl)it.next();
				MaterialDocumentId target  = new MaterialDocumentId();
				target.setDocumentId(bean.getDocumentId());
				target.setMaterialDocumentId(bean.getMaterialDocumentId());
				target.setGeneratedDate(bean.getGeneratedDate());
				target.setChallanNo(bean.getChallanNo());
				list.add(target);
			}	 
		}
		else if(Condition!=null && Condition.equalsIgnoreCase("Goods Issue")){
			ArrayList	list2     =	util.search("GoodsIssueHeaderTbl");
			Iterator it         =   list2.iterator();
			while(it.hasNext()){
				GoodsIssueHeaderTbl bean = (GoodsIssueHeaderTbl)it.next();
				MaterialDocumentId target  = new MaterialDocumentId();
				target.setDocumentId(bean.getDocumentId());
				target.setMaterialDocumentId(bean.getMaterialDocumentId());
				target.setGeneratedDate(bean.getGeneratedDate());
				list.add(target);
			}
		}else if (Condition!=null && Condition.equalsIgnoreCase("Transfer Posting"))   {
			ArrayList	list3                =	util.search("TransferPostingHeaderTbl");
			Iterator it         =   list3.iterator();
			while(it.hasNext()){
				TransferPostingHeaderTbl bean = (TransferPostingHeaderTbl)it.next();
				MaterialDocumentId target  = new MaterialDocumentId();
				target.setDocumentId(bean.getDocumentId());
				target.setMaterialDocumentId(bean.getMaterialDocumentId());
				target.setGeneratedDate(bean.getGenetatedDate());
				list.add(target);
			}             
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 						= 	param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 						= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 						= 	list.size();
		List<MaterialDocumentId> patient 	= 	new LinkedList<MaterialDocumentId>();
		for(MaterialDocumentId l : list){
			if(	l.getMaterialDocumentId() !=null && l.getMaterialDocumentId().toLowerCase().contains(param.sSearch.toLowerCase())
					||
					(l.getDocumentId() !=null && l.getDocumentId().toLowerCase().contains(param.sSearch.toLowerCase()))
					||
					(l.getGeneratedDate()!=null && util.convertDateFormat(l.getGeneratedDate()).toLowerCase().contains(param.sSearch.toLowerCase()))) {
				patient.add(l); // add patient that matches given search criterion
			}
		}
		iTotalDisplayRecords 				= 	patient.size(); // number of patient that match search criterion should be returned
		final int sortColumnIndex 			= 	param.iSortColumnIndex;
		final int sortDirection 			= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(patient, new Comparator<MaterialDocumentId>() {
			//@Override
			public int compare(MaterialDocumentId loc1, MaterialDocumentId loc2) {	
				switch(sortColumnIndex) {
				case 0:
					return loc1.getMaterialDocumentId().compareTo(loc2.getMaterialDocumentId()) * sortDirection;
				case 1:
						if(loc1.getDocumentId()==null){
							loc1.setDocumentId("");
						}
						if(loc2.getDocumentId()  == null){
							loc2.setDocumentId("");
						}
					return loc1.getDocumentId().compareTo(loc2.getDocumentId()) * sortDirection;
				case 5:
					if(loc1.getGeneratedDate()!=null && loc2.getGeneratedDate()!=null){
						return loc1.getGeneratedDate().compareTo(loc2.getGeneratedDate()) * sortDirection;
					}else{
						return 0;
					}
				}
				return 0;
			}
		});
		if(patient.size() < param.iDisplayStart + param.iDisplayLength) {
			patient 						= 	patient.subList(param.iDisplayStart, patient.size());
		} else {
			patient 						= 	patient.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MaterialDocumentId l : patient) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getMaterialDocumentId()));
				if(l.getDocumentId() !=null && !l.getDocumentId().equals("")){
					row.add(new JsonPrimitive(l.getDocumentId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					String date=util.convertDateFormat(l.getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getChallanNo()!=null){
					row.add(new JsonPrimitive(l.getChallanNo()));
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
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
 	/***  ------------ return delivery ------------------  */
 public ActionForward returnDelivery(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
	try{
		HttpSession sessobj 				=	request.getSession();
		ArrayList valuationList             =	new ArrayList();
		ArrayList movementTypeList          =	new ArrayList();
		ArrayList profitCenterList     		=	new ArrayList();
		ArrayList stokeTypeList             =	new ArrayList(); 
		ArrayList costCenterList           	=	new ArrayList();
		ArrayList list 						=	new ArrayList();
		String movementType				=	"";
		String tablename 					=	"";
		GoodsInventoryReceivedInputVO bean 	=	(GoodsInventoryReceivedInputVO) form;	
		valuationList              			=	dao.getMasterValuationList();
		if(valuationList.size()!=0){
			sessobj.setAttribute("valuationClass", valuationList);
		}
		String movement 					=	"";
		movement 							=	bean.getTransaction();
		if ((movement.equals("Return Delivery"))|| (movement == "Return Delivery")) {
			movement 						=	"Goods return";
		}
		movementTypeList       				=	dao.getmovementTypeList(bean.getTransaction());
		if(movementTypeList.size()!=0){
			sessobj.setAttribute("MovementTypeList", movementTypeList);
		}
		profitCenterList           			=   dao.getProfitCenterList();
		if(profitCenterList.size()!=0){
			sessobj.setAttribute("ProfitCenterList", profitCenterList);
		}
		stokeTypeList						=	dao.getStokeTypeList();
		if(stokeTypeList.size()!=0){
			sessobj.setAttribute("StockTypeList", stokeTypeList);
		}
		costCenterList						=	dao.getCostCenterList();
		if(costCenterList.size()!=0){
			sessobj.setAttribute("CostCenterList", costCenterList);
		}
	  /**
		 *  code for know table Name
		 */
		tablename 							= bean.getPoid();
		String tab                          = tablename.substring(0, 4);
		if(tab!=null && tab.equalsIgnoreCase("GDSR")){
			list                            = dao.getGoodsReceiveList1(tablename);
			if(list.size()>0){
				sessobj.setAttribute("gdsreceiveddisplay", list);
				sessobj.setAttribute("gdsissueddisplay", null);
				sessobj.setAttribute("transpostdisplay", null);
			}else{
				request.setAttribute("mess","No Records Found");
				sessobj.setAttribute("gdsreceiveddisplay", null);
				sessobj.setAttribute("gdsissueddisplay", null);
				sessobj.setAttribute("transpostdisplay", null);
			}	
		}
		if(tab!=null && tab.equalsIgnoreCase("GDSI")){
			list                            = dao.getGoodIssue(tablename);
			//sessobj.setAttribute("movementTypeDesc", movementType);
			sessobj.setAttribute("gdsissueddisplay", list);
			sessobj.setAttribute("gdsreceiveddisplay", null);
			sessobj.setAttribute("transpostdisplay", null);
		}
		if(tab!=null && tab.equalsIgnoreCase("TRPS")){
			list                            = dao.getGoodTransfer1(tablename);
			if(list.size()>0){
				sessobj.setAttribute("transpostdisplay", list);
				sessobj.setAttribute("gdsissueddisplay", null);
				sessobj.setAttribute("gdsreceiveddisplay", null);
			}else{
				request.setAttribute("mess","No Records Found");
				sessobj.setAttribute("transpostdisplay", null);
				sessobj.setAttribute("gdsissueddisplay", null);
				sessobj.setAttribute("gdsreceiveddisplay", null);
			}
		}
		if(list!=null && list.size()>0){
			Iterator it=list.iterator();
			while(it.hasNext()){
				GoodsInventoryReceivedInputVO vo	=	(GoodsInventoryReceivedInputVO)it.next();
				movementType				=	vo.getMovementTypeDesc();
			}
		}
		sessobj.setAttribute("movementTypeDesc", movementType);
		sessobj.setAttribute("transactionitem", "Return Delivery");
		sessobj.setAttribute("invoiceno", new String("" + bean.getPoid()));
	}catch (Exception e) {
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("success");
 }
 
 public ActionForward saveReturnDelivery(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
	 try{
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)){ 
			HttpSession sessobj 					=	request.getSession();
			String tablename 						=	"";
			GoodsInventoryReceivedInputVO bean 		=	(GoodsInventoryReceivedInputVO) form;
		 	ArrayList valuationList            		=   null;
		 	ArrayList list 							=	null;
		  	ArrayList movementList              	=   null;
		  	ArrayList profitCenterList          	=   null;
		  	ArrayList stokeTypeList             	=   null; 
		  	ArrayList costCenterList            	=   null;
		  	ArrayList<InventoryBatchTbl> inventory	=   null;
		  	GrGiTpReturnTbl goodsReturn             =   null;
		  	valuationList               			=   dao.getMasterValuationList();
			movementList                			=   dao.getmovementTypeList(bean.getTransaction());
			profitCenterList            			=   dao.getProfitCenterList();
			stokeTypeList               			=   dao.getStokeTypeList();
			costCenterList							=   dao.getCostCenterList();
			String movementType						=	"";
			if(valuationList!=null && valuationList.size()>0){
				sessobj.setAttribute("valuationClass", valuationList);
			}valuationList.clear();
			if(profitCenterList!=null && profitCenterList.size()>0){
				sessobj.setAttribute("ProfitCenterList", profitCenterList);
			}
			profitCenterList.clear();
			if(stokeTypeList!=null && stokeTypeList.size()>0){
				sessobj.setAttribute("StockTypeList", stokeTypeList);
			}
			stokeTypeList.clear();
			if(movementList!=null && movementList.size()>0){
				sessobj.setAttribute("MovementTypeList", movementList);
			}
			movementList.clear();
			if(costCenterList!=null && costCenterList.size()>0){
				sessobj.setAttribute("CostCenterList", costCenterList);
			}
			costCenterList.clear();
			tablename 		=	bean.getPoid();
			String tab      =	tablename.substring(0, 4);
			if(tab!=null && tab.equalsIgnoreCase("GDSR")){
				list        =	dao.getGoodsReceiveList(tablename);
				sessobj.setAttribute("gdsreceiveddisplay", list);
				sessobj.setAttribute("gdsissueddisplay", null);
				sessobj.setAttribute("transpostdisplay", null);
			}
			if(tab!=null && tab.equalsIgnoreCase("GDSI")){
				list        =	dao.getGoodIssue(tablename);
				sessobj.setAttribute("gdsissueddisplay", list);
				sessobj.setAttribute("gdsreceiveddisplay", null);
				sessobj.setAttribute("transpostdisplay", null);
			}
			if(tab!=null && tab.equalsIgnoreCase("TRPS")){
				list        =	dao.getGoodTransfer(tablename);
				sessobj.setAttribute("transpostdisplay", list);
				sessobj.setAttribute("gdsissueddisplay", null);
				sessobj.setAttribute("gdsreceiveddisplay", null);
			}
			if(list!=null && list.size()>0){
				Iterator it=list.iterator();
				while(it.hasNext()){
					GoodsInventoryReceivedInputVO vo=(GoodsInventoryReceivedInputVO)it.next();
					movementType	=	vo.getMovementTypeDesc();
				}
			}
			sessobj.setAttribute("movementTypeDesc", movementType);
			if (tablename!=null && !tablename.equals("")){
				ArrayList al11 	=	null;
				if (sessobj.getAttribute("gdsreceiveddisplay") != null){
					al11 		=	new ArrayList();
					al11		=	(ArrayList) sessobj.getAttribute("gdsreceiveddisplay");
				}
				if(al11 != null && al11.size()>0){
					int i 						=	1;
					Iterator it 				=	al11.iterator();
					while (it.hasNext()) {
						int bat_qty 				=	0;
						int qty 					=	0;
						Double  rec_qty 			=	0.00;
						Double retQty				=	0.00;
						GoodsInventoryReceivedInputVO viVO1 	=	(GoodsInventoryReceivedInputVO) it.next();
							if(request.getParameter("returnreceived" + i) != null && request.getParameter("returnreceived" + i).equals("on")){
								goodsReturn     =   new GrGiTpReturnTbl();
								if(request.getParameter("returnrec_qty" + i)!=null && !request.getParameter("returnrec_qty" + i).toString().equals("")){
									qty 		=	Integer.parseInt(request.getParameter("returnrec_qty" + i).toString());
								}
						 		if(request.getParameter("pack"+i)!=null && !request.getParameter("pack"+i).equalsIgnoreCase("")){ 
						 			retQty	=	(double) (qty*Integer.parseInt(request.getParameter("pack"+i).toString()));
						 		}
								inventory       =   (ArrayList<InventoryBatchTbl>)dao.getInverntoryList(viVO1.getMaterialId(), viVO1.getBatchNo()) ;
								if(inventory!=null && inventory.size()>0){
									Iterator it1 	= 	inventory.iterator();
									while(it1.hasNext()){
										InventoryBatchTbl in	=	(InventoryBatchTbl)it1.next();
										bat_qty 				=	in.getQuantity();
									}
								}
								if (bat_qty >= retQty){
									bat_qty 	=	bat_qty - (qty*Integer.parseInt(request.getParameter("pack"+i).toString()));
								} 
								/***  -------- update inventory batch ------------ */
								dao.updaeInventoryBatch(bat_qty, viVO1.getMaterialId(), viVO1.getBatchNo());
								rec_qty 		= viVO1.getQtyDelivered();
								rec_qty 		= rec_qty - qty;
								/*** ----------------  update Goods Receive ----------  */
								int itemcatno 		=	0 ;
								String matserviceid =	"";
								String price_control=	"";
								double mov_price 	=	0 ;
								double  std_price 	=	0 ;
								double act_price 	=	0;
								int qly 			=	0;
								int	con_unres 		=	0;
								int	con_qly 		=	0;
								int	totqty 			=	0;
								double totprice 	=	0;
								String po_id 		=	"";
								double poRate		=	0.00;
								double alreadyreturn=	0.00;
								MasterVendorTbl vendor	=	null;
								MasterStoreTbl store	=	null;
								/**** ------- get document id from goods header table ----------- */
								ArrayList goodsHeaderList = dao.getGoodsHeader(request.getParameter("poid"),viVO1.getMaterialId());
								Iterator ite       =  goodsHeaderList.iterator();
								while(ite.hasNext()){
									GoodsReceiveItemTbl gh	=	(GoodsReceiveItemTbl)ite.next();
									po_id            		=	gh.getGoodsReceiveHeaderTbl().getDocumentId();
									poRate					=	gh.getPurcRate();
									store	=	gh.getMasterStoreTbl();
									vendor	=	gh.getMasterVendorTbl();
									if(gh.getReturnQty()!=null){
										alreadyreturn	=	gh.getReturnQty();
									}
								}
								if(store!=null){
									goodsReturn.setMasterStoreTbl(store);
								}
								if(vendor!=null){
									goodsReturn.setMasterVendorTbl(vendor);
								}
								/*** ---------- get the list from purchase Order item table ----------- */
								ArrayList purchaseOrderList = dao.getPurchaseOrderItem(po_id, viVO1.getLineId());
								Iterator pu1         		= purchaseOrderList.iterator();
								while(pu1.hasNext()){
									PurchaseOrderItemTbl pu  = (PurchaseOrderItemTbl)pu1.next();
									if(pu.getMasterItemCategoryTbl()!=null){
										itemcatno		=	pu.getMasterItemCategoryTbl().getItemCategoryId();
									}
									matserviceid		=	pu.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
								}
								ArrayList list2			=	dao.getMaterialStore1(viVO1.getMaterialId(), viVO1.getLocationid(),viVO1.getStoreid());
								Iterator it2            =	list2.iterator();
								while(it2.hasNext()){
									MasterMaterialStoreTbl mms   = (MasterMaterialStoreTbl) it2.next();
									if(mms.getTotalStock()!=null){
										totqty 				   =	mms.getTotalStock() ;
									}
									if(mms.getStoreStockInUnrestricted()!=null){
									}	
									if(mms.getStoreStockInQuality()!=null){
										qly 				   =	mms.getStoreStockInQuality();
									}	
									if(mms.getStoreStockInConsignmentUnrestricted()!=null){
										con_unres 			   =	mms.getStoreStockInConsignmentUnrestricted();
									}	
									if(mms.getStoreStockInConsignmentQuality()!=null){
										con_qly 			   =	mms.getStoreStockInConsignmentQuality();
									}	
								}list2.clear(); 
								ArrayList list4                = dao.getMasterMaterialServiceHeader(matserviceid);
								Iterator i4                    = list4.iterator();
								while(i4.hasNext()){
									MsMatServiceHeaderSpTbl mmsht=(MsMatServiceHeaderSpTbl)i4.next();
									if(mmsht.getPriceControl()!=null && mmsht.getPriceControl().equalsIgnoreCase("")){
										price_control 			=  mmsht.getPriceControl(); 
									}
									if(mmsht.getMovingPrice()!=null && !mmsht.getMovingPrice().equals("")){
										mov_price               =  mmsht.getMovingPrice();
									}
									goodsReturn.setMsMatServiceHeaderSpTbl(mmsht);
								}list4.clear();
								if (price_control.equals("Moving Average Price")|| price_control == "price_control") {
									act_price 					=	(int) mov_price;
								} else {
									act_price 				    =	std_price;
								}   
								long stid 						=	Integer.parseInt(viVO1.getStocktype());
								if (itemcatno == 1001) {
										if (stid == 1001) {
											con_unres -= qty;
										} else {
											con_qly -= qty;
										}
								} else {
									if (stid == 1001) {
									} else {
										qly -= qty;
									}
								}
								totqty							 =	totqty - qty;
								totprice 						 =  (act_price * totqty);
								
								/*** update mastermaterial store table -------------   */
								dao.getUpdateMasterMaterialStore(totqty,totqty,qly,con_unres,con_qly,totprice,matserviceid,viVO1.getStoreid());
								dao.getUpdateMasterMaterialGeneral(totqty,qly,con_unres,con_qly,totprice,matserviceid,viVO1.getLocationid());
								Double retQauntity	=	Double.parseDouble(request.getParameter("returnrec_qty" + i).toString())+alreadyreturn;
								dao.getUpdateGoodsItem(matserviceid,tablename, retQauntity);
								
								/**** ------------ insert into gooods return table  */
								HttpSession session									=	request.getSession(false);
								MasterMovementTypeTbl mmt2                          =   new MasterMovementTypeTbl();
								Date date											=	new Date();  
								int year 											=	Calendar.getInstance().get(Calendar.YEAR);
								UserProfilesTbl user								=	(UserProfilesTbl)session.getAttribute("LoginDetails");
								String id 											=	util.getCurrentRunningNumber(1073,year,user.getMasterServiceEntityTbl().getServiceEntityId());
								if(id!=null && !id.equalsIgnoreCase("")){
									goodsReturn.setGrGiTpReturnId(id);
								}
								goodsReturn.setPoId(po_id);
								goodsReturn.setGrnId(bean.getPoid());
								goodsReturn.setGeneratedDate(date);
								goodsReturn.setAmount(poRate*qty);
								String genBy				=	user.getUserName()+"-";
								if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
									genBy					=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
								}
								if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
									genBy					=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
								}
								if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
									genBy					=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
								}
								if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
									genBy					=	genBy+" "+user.getEmpDetailsTbl().getLastName();
								}
								goodsReturn.setGeneratedBy(genBy);
								if(bean.getMovementTypeId()!=null && !bean.getMovementTypeId().equalsIgnoreCase("")){
									mmt2.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
								}	
								goodsReturn.setMasterMovementTypeTbl(mmt2);
								Calendar cal1 										=	Calendar.getInstance();
								cal1.getTime();
								goodsReturn.setGeneratedTime(cal1.getTime());
								if(request.getParameter("reason4return")!=null && !request.getParameter("reason4return").equals("")){
									goodsReturn.setReasonForReturn(request.getParameter("reason4return").toString());
								}
								MasterCostCenterTbl msc =	null;
								if(request.getParameter("costcenter" + i)!=null && !request.getParameter("costcenter" + i).equalsIgnoreCase("")){
									msc = new MasterCostCenterTbl();
									msc.setCostCenterId(Integer.parseInt(request.getParameter("costcenter" + i)));
									goodsReturn.setMasterCostCenterTbl(msc);
								}	
							 	goodsReturn.setReturnQty(retQty);
								boolean saveflag		=	util.save(goodsReturn); 
								if(saveflag){
									util.updateCurrentRunningNumber(1073,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}
								request.setAttribute("mess", "Return Delivery succesfully "+id);
							}i++;
						}al11.clear();
					}// close list size condition
				
					sessobj.setAttribute("transactionitem", "Return Delivery");
					sessobj.setAttribute("gdsreceiveddisplay", null);
					sessobj.setAttribute("gdsissueddisplay", null);
					sessobj.setAttribute("transpostdisplay", null);
					sessobj.setAttribute("movementTypeDesc", null);
					sessobj.setAttribute("invoiceno", null);
				}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
	 }catch (Exception e) {
		 util.printStackTraceMessage(e);
			log.error(e);
	}
		return mapping.findForward("success");
 }
 public ActionForward cancelDocument(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	 ArrayList list = new ArrayList();
	 try {
		 String movementType="";
		 HttpSession sessobj = request.getSession();
		 String tablename = "";
		 GoodsInventoryReceivedInputVO bean = (GoodsInventoryReceivedInputVO) form;
		 tablename 							= bean.getPoid();
			String tab                          = tablename.substring(0, 4);
			if(tab!=null && tab.equalsIgnoreCase("GDSR")){
				list                            = dao.getGoodsReceiveList1(tablename);
				/***   Goods Receive Records are display only when no issue are done */
				if(list.size()>0){
					boolean	 qtydelivery			= dao.getSumInventoryList(tablename);
						if(qtydelivery){
							sessobj.setAttribute("gdsreceiveddisplay", list);
							sessobj.setAttribute("gdsissueddisplay", null);
							sessobj.setAttribute("transpostdisplay", null);
						}else{
							request.setAttribute("mess","you can not  Cancel Goods because it is already issued");
						}
					}
				else{
					request.setAttribute("mess","No Records Found");
					sessobj.setAttribute("gdsreceiveddisplay", null);
					sessobj.setAttribute("gdsissueddisplay", null);
					sessobj.setAttribute("transpostdisplay", null);
				}
			}	
			if(tab!=null && tab.equalsIgnoreCase("GDSI")){
				list                            = dao.getGoodIssue(tablename);
				sessobj.setAttribute("gdsissueddisplay", list);
				sessobj.setAttribute("gdsreceiveddisplay", null);
				sessobj.setAttribute("transpostdisplay", null);
			}
			if(tab!=null && tab.equalsIgnoreCase("TRPS")){
				list                            = dao.getGoodTransfer1(tablename);
				if(list.size()>0){
					sessobj.setAttribute("transpostdisplay", list);
					sessobj.setAttribute("gdsreceiveddisplay", null);
					sessobj.setAttribute("gdsissueddisplay", null);
				}else{
					request.setAttribute("mess","No Records Found");
					sessobj.setAttribute("transpostdisplay", null);
					sessobj.setAttribute("gdsreceiveddisplay", null);
					sessobj.setAttribute("gdsissueddisplay", null);
				}
			}
			if(list!=null && list.size()>0){
				Iterator it=list.iterator();
				while(it.hasNext()){
					GoodsInventoryReceivedInputVO vo=(GoodsInventoryReceivedInputVO)it.next();
					movementType	=	vo.getMovementTypeDesc();
				}
				
			}
			sessobj.setAttribute("invoiceno", bean.getPoid());
			sessobj.setAttribute("movementTypeDesc", movementType);
			sessobj.setAttribute("transactionitem", "Cancellation");
	 } catch (Exception e) {
		 util.printStackTraceMessage(e);
			log.error(e);
	 }
	 return mapping.findForward("success");
 }
 public ActionForward displayDocument(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	 ArrayList list = new ArrayList();
	 try {
		 HttpSession sessobj = request.getSession();
		 String tablename = "";
		 String movementType="";
		 GoodsInventoryReceivedInputVO bean = (GoodsInventoryReceivedInputVO) form;
		 tablename 							= bean.getPoid();
			String tab                          = tablename.substring(0, 4);
			if(tab!=null && tab.equalsIgnoreCase("GDSR")){
				list                            = dao.getGoodsReceiveList(tablename);
				if(list.size()>0){
				sessobj.setAttribute("gdsreceiveddisplay", list);
				sessobj.setAttribute("gdsissueddisplay", null);
				sessobj.setAttribute("transpostdisplay", null);
				}
				else{
					request.setAttribute("mess","No Records Found");
					sessobj.setAttribute("gdsreceiveddisplay", null);
					sessobj.setAttribute("gdsissueddisplay", null);
					sessobj.setAttribute("transpostdisplay", null);
				}
			}
			if(tab!=null && tab.equalsIgnoreCase("GDSI")){
				list                            = dao.getGoodIssue(tablename);
				sessobj.setAttribute("gdsissueddisplay", list);
				sessobj.setAttribute("gdsreceiveddisplay", null);
				sessobj.setAttribute("transpostdisplay", null);
			}
			if(tab!=null && tab.equalsIgnoreCase("TRPS")){
				list                      = dao.getGoodTransfer(tablename);
				sessobj.setAttribute("transpostdisplay", list);
				sessobj.setAttribute("gdsreceiveddisplay", null);
				sessobj.setAttribute("gdsissueddisplay", null);
				
			}
			if(list!=null && list.size()>0){
				Iterator it=list.iterator();
				while(it.hasNext()){
					GoodsInventoryReceivedInputVO vo=(GoodsInventoryReceivedInputVO)it.next();
					movementType	=	vo.getMovementTypeDesc();
				}
			}
			sessobj.setAttribute("invoiceno", bean.getPoid());
			sessobj.setAttribute("movementTypeDesc", movementType);
			sessobj.setAttribute("transactionitem", "Display");
	 } catch (Exception e) {
		 util.printStackTraceMessage(e);
			log.error(e);
	 }
	 return mapping.findForward("success");
 }
 public ActionForward saveCancellation(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
	 long matdocid = 0;
	 try {
		 TokenProcessor tp		=	TokenProcessor.getInstance();
		 if(tp.isTokenValid(request,true)) {
			 HttpSession sessobj = request.getSession();
			 String tablename = "";
			 GoodsInventoryReceivedInputVO bean =	(GoodsInventoryReceivedInputVO) form;
			 tablename 							=	bean.getPoid();
			 String tab                         =	tablename.substring(0, 4);
			 int year = Calendar.getInstance().get(Calendar.YEAR);
			 UserProfilesTbl user=(UserProfilesTbl)sessobj.getAttribute("LoginDetails");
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
			 if(tab!=null){
				 String id = util.getCurrentRunningNumber(1078,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				 if(id!=null && id!=null){
					if(tab!=null && tab.equalsIgnoreCase("GDSR")){
						sessobj.setAttribute("gdsissueddisplay", null);
						sessobj.setAttribute("transpostdisplay", null);
						ArrayList grList 		=	new ArrayList();
						int i = 1;
						if (sessobj.getAttribute("gdsreceiveddisplay") != null) {
							grList = (ArrayList) sessobj.getAttribute("gdsreceiveddisplay");	
							if (grList.size() > 0 && grList != null) {
								Iterator grIt=grList.iterator();
								while(grIt.hasNext()){
									GoodsInventoryReceivedInputVO grVo = (GoodsInventoryReceivedInputVO) grIt.next();
									if (request.getParameter("returnreceived" + i) != null && request.getParameter("returnreceived" + i).equals("on")){
										long qty  		=	0;
										long bat_qty	=	0;
										long rec_qty	=	0;
										int itemcatno	=	0;
										String matserviceid ="";
										int unres = 0,qly = 0,	con_unres = 0,con_qly = 0;
										long totqty = 0;
										String price_control = "";
										double mov_price = 0,std_price = 0,	act_price = 0;
										double totprice = 0;
										qty				=	Long.parseLong(grVo.getQtyDelivered().toString()); //  getQtyDelivered();
										InventoryBatchTbl inv	=	dao.getInventoryBatchDetails(grVo.getMaterialId(),grVo.getBatchNo(),bean.getPoid());
										if(inv!=null){
											bat_qty=Long.parseLong(inv.getQuantity().toString());
											if (bat_qty >= qty) {
												bat_qty = bat_qty - qty;
											} else {
												request.setAttribute("mess","Incorrect Qty for Material:-"+grVo.getMaterialDesc());
												return mapping.findForward("success");
											}
										 }				
										dao.updateInventoryBatch(bat_qty,grVo.getMaterialId(),grVo.getBatchNo(),grVo.getStoreid(),grVo.getPoid());
										rec_qty = Long.parseLong(grVo.getQtyReceived().toString());
										rec_qty = rec_qty - qty;
										dao.updateGoodsReceiveItem(rec_qty,grVo.getPoid(),grVo.getLineId(),grVo.getBatchNo());
										String po_id=dao.getPoIdFromMaterialDocId(grVo.getPoid());
										PurchaseOrderItemTbl poItem=dao.getPurchaseOrderItemObject(po_id, grVo.getLineId());
										if(poItem!=null){
											if(poItem.getMasterItemCategoryTbl()!=null){
												itemcatno=poItem.getMasterItemCategoryTbl().getItemCategoryId();
											}
										}
										matserviceid=grVo.getMaterialId();
										//Added by rajababu for inventory
										MasterMaterialGeneralTbl gen=null;
									    gen=(MasterMaterialGeneralTbl)util.getObjectWithTwoConditions("MasterMaterialGeneralTbl", "msMatServiceHeaderSpTbl.materialServiceSpId",matserviceid,"","" );
										if(gen!=null){
											if(gen.getTotalStock()!=null){
												totqty = gen.getTotalStock();
											}
											if(gen.getStoreStockInUnrestricted()!=null){
												unres = gen.getStoreStockInUnrestricted();
											}
											if(gen.getStoreStockInQuality()!=null){
												qly =gen.getStoreStockInQuality();
											}
											if(gen.getStoreStockInConsignmentUnrestricted()!=null){
												con_unres = gen.getStoreStockInConsignmentUnrestricted();
											}
											if(gen.getStoreStockInConsignmentQuality()!=null){
												con_qly = gen.getStoreStockInConsignmentQuality();
											}
										}
										 MsMatServiceHeaderSpTbl matSer =null;
										 matSer=(MsMatServiceHeaderSpTbl)util.getObjectWithTwoConditions("MsMatServiceHeaderSpTbl", "materialServiceSpId", matserviceid,"","");
										if(matSer!=null){
											price_control = matSer.getPriceControl();
											if(matSer.getMovingPrice()!=null){
												mov_price = matSer.getMovingPrice();
											}
											if(matSer.getStandaredPrice()!=null){
												std_price = matSer.getStandaredPrice();
											}
										}
										if (price_control.equals("Moving Average Price")|| price_control == "price_control") {
											act_price = mov_price;
										} else {
											act_price = std_price;
										}
										long qtyreceived =	Long.parseLong(grVo. getQtyDelivered().toString());      // getQtyDelivered();
										long stid 			=	Integer.parseInt(grVo.getStocktype());
										if (itemcatno == 1001) {
											if (stid == 1001) {
												con_unres -= qtyreceived;
											} else {
												con_qly -= qtyreceived;
											}
										} else {
											if (stid == 1001) {
												unres -= qtyreceived;
											} else {
												qly -= qtyreceived;
											}
										}
										totqty = totqty - qtyreceived;
										totprice = (act_price * totqty);
										if(gen!=null){
											gen.setStoreStockInUnrestricted(unres);
											gen.setStoreStockInQuality(qly);
											gen.setStoreStockInConsignmentUnrestricted(con_unres);
											gen.setStoreStockInConsignmentQuality(con_qly);
											gen.setTotalStock(Integer.parseInt(totqty+""));
											gen.setTotalPrice(totprice);
											util.update(gen);
										}
										dao.updateGoodsReceiveItemStatus(bean.getPoid(), grVo.getLineId());
										/*** ---------- total stoke should  update in master material store table */
										MasterMaterialStoreTbl mmst     = dao.getMasterMaterialStore(matserviceid,inv.getMasterLocationTbl().getLocationId(),inv.getMasterStoreTbl().getStoreId()); //   updateMaterialMaster(totqty, materialId, locationId, storeId)
										if(mmst!=null){
										int totalStoke                  = mmst.getTotalStock();
										totalStoke						=	totalStoke - (int)qty;
										/*** --------- updated total Stoke in Master Material Store */
										dao.updateMaterialMaster(totalStoke, matserviceid+"", inv.getMasterLocationTbl().getLocationId()+"", inv.getMasterStoreTbl().getStoreId()+"");
										}	
									}
									i++;
								}
							}
						}	
					 }else if(tab.equalsIgnoreCase("GDSI")){
					   	sessobj.setAttribute("gdsreceiveddisplay", null);
						sessobj.setAttribute("transpostdisplay", null);	
						ArrayList giList			=	new ArrayList();
						int i = 1;
						if (sessobj.getAttribute("gdsissueddisplay") != null) {
							giList = (ArrayList) sessobj.getAttribute("gdsissueddisplay");	
							if (giList.size() > 0 && giList != null) {
								Iterator grIt=giList.iterator();
								while(grIt.hasNext()){
									GoodsInventoryReceivedInputVO grVo = (GoodsInventoryReceivedInputVO) grIt.next();
									if (request.getParameter("lineissueCan" + i) != null && request.getParameter("lineissueCan" + i).equals("on")){
										long bat_qty=0;
										int itemcatno = 0;
										String matserviceid ="";
										int unres = 0,qly = 0,	con_unres = 0,con_qly = 0;
										long totqty = 0;
										String price_control = "";
										double mov_price = 0,std_price = 0,	act_price = 0;
										double totprice = 0;
										int qtyreceived1 =Integer.parseInt(grVo.getQtyDelivered() + "");
										bat_qty=dao.getInventoryBatchRemainingQuantity(grVo.getMaterialId(),grVo.getBatchNo(),grVo.getLocationid(),grVo.getStoreid());
										if (bat_qty >= 0) {
											bat_qty = bat_qty + qtyreceived1;
											if(bat_qty<0){
												request.setAttribute("mess","Incorrect Qty for Material:-"+grVo.getMaterialDesc());
												return mapping.findForward("success");
											}
										} else {
											request.setAttribute("mess","Incorrect Qty for Material:-"+grVo.getMaterialDesc());
											return mapping.findForward("success");
										}
										ArrayList invList=dao.getInventoryStockList(grVo.getMaterialId(),grVo.getBatchNo(),grVo.getLocationid(),grVo.getStoreid());
										if(invList.size()>0){
											Iterator invIt=invList.iterator();
											while(invIt.hasNext()){
												InventoryBatchTbl in=(InventoryBatchTbl)invIt.next();
												if(in.getIssueQuantity()>qtyreceived1){
													in.setIssueQuantity(in.getIssueQuantity()-qtyreceived1);
													util.update(in);
													break;
												}else{
													qtyreceived1=qtyreceived1-in.getIssueQuantity();
													in.setIssueQuantity(0);
													util.update(in);
												}
											}
										}else{
											request.setAttribute("mess","Incorrect Qty for Material:-"+grVo.getMaterialDesc());
											return mapping.findForward("success");
										}
										dao.updateGoodsIssueItemStatus(bean.getPoid(), grVo.getLineId());
										MsMatServiceHeaderSpTbl matSer=null;
									    matSer=(MsMatServiceHeaderSpTbl)util.getObjectWithTwoConditions("MsMatServiceHeaderSpTbl", "materialServiceSpId", matserviceid,"","");
										if(matSer!=null){
											price_control = matSer.getPriceControl();
											if(matSer.getMovingPrice()!=null){
												mov_price = matSer.getMovingPrice();
											}
											if(matSer.getStandaredPrice()!=null){
												std_price = matSer.getStandaredPrice();
											}
										}
										if (price_control.equals("Moving Average Price")|| price_control == "price_control") {
											act_price = mov_price;
										} else {
											act_price = std_price;
										}
										MasterMaterialStoreTbl matStore=dao.getMasterMaterialStore(grVo.getMaterialId(),Integer.parseInt(grVo.getLocationid()),Integer.parseInt(grVo.getStoreid()));
										if(matStore!=null){
											if(matStore.getTotalStock()!=null){
												totqty = matStore.getTotalStock();
											}
											if(matStore.getStoreStockInUnrestricted()!=null){
												unres = matStore.getStoreStockInUnrestricted();
											}
											if(matStore.getStoreStockInQuality()!=null){
												qly =matStore.getStoreStockInQuality();
											}
											if(matStore.getStoreStockInConsignmentUnrestricted()!=null){
												con_unres = matStore.getStoreStockInConsignmentUnrestricted();
											}
											if(matStore.getStoreStockInConsignmentQuality()!=null){
												con_qly = matStore.getStoreStockInConsignmentQuality();
											}
											long stid 		=	0;
											if(grVo.getStocktype()!=null && !grVo.getStocktype().equals("")){
												stid=Integer.parseInt(grVo.getStocktype());
											}
											long qtyreceived =Long.parseLong(grVo.getQtyDelivered().toString());
											if (itemcatno == 1001) {
												if (stid == 1001) {
													if (con_unres != 0)
														con_unres += qtyreceived;
												} else {
													if (con_qly != 0)
														con_qly += qtyreceived;
												}
											} else {
												if (stid == 1001) {
													if (unres != 0)
														unres += qtyreceived;
												} else {
													if (qly != 0)
														qly += qtyreceived;
												}
											}
											if (totqty != 0)
												totqty = totqty + qtyreceived;
											totprice = (act_price * totqty);
											matStore.setStoreStockInUnrestricted(unres);
											matStore.setStoreStockInQuality(qly);
											matStore.setStoreStockInConsignmentUnrestricted(con_unres);
											matStore.setStoreStockInConsignmentQuality(con_qly);
											matStore.setTotalStock(Integer.parseInt(totqty+""));
											matStore.setTotalPrice(totprice);
											util.update(matStore);
										}
										PurchaseOrderItemTbl poItem=dao.getPurchaseOrderItemObject(grVo.getPoid(), grVo.getLineId());
										if(poItem!=null){
											if(poItem.getMasterItemCategoryTbl()!=null){
												itemcatno=poItem.getMasterItemCategoryTbl().getItemCategoryId();
											}
											matserviceid	=	poItem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
										}
										MasterMaterialGeneralTbl gen=null;
									    gen=(MasterMaterialGeneralTbl)util.getObjectWithTwoConditions("MasterMaterialGeneralTbl", "msMatServiceHeaderSpTbl.materialServiceSpId",matserviceid,"","" );
										if(gen!=null){
											if(gen.getTotalStock()!=null){
												totqty = gen.getTotalStock();
											}
											if(gen.getStoreStockInUnrestricted()!=null){
												unres = gen.getStoreStockInUnrestricted();
											}
											if(gen.getStoreStockInQuality()!=null){
												qly =gen.getStoreStockInQuality();
											}
											if(gen.getStoreStockInConsignmentUnrestricted()!=null){
												con_unres = gen.getStoreStockInConsignmentUnrestricted();
											}
											if(gen.getStoreStockInConsignmentQuality()!=null){
												con_qly = gen.getStoreStockInConsignmentQuality();
											}
											long qtyreceived =Long.parseLong(grVo.getQtyDelivered().toString());
											long stid 		=	0;
											if(grVo.getStocktype()!=null && !grVo.getStocktype().equals("")){
												stid=Integer.parseInt(grVo.getStocktype());
											}
											if (itemcatno == 1001) {
												if (stid == 1001) {
													if (con_unres != 0)
														con_unres += qtyreceived;
												} else {
													if (con_qly != 0)
														con_qly += qtyreceived;
												}
											} else {
												if (stid == 1001) {
													if (unres != 0)
														unres += qtyreceived;
												} else {
													if (qly != 0)
														qly += qtyreceived;
												}
											}
											if (totqty != 0)
												totqty = totqty + qtyreceived;
											totprice = (act_price * totqty);
											//Update MasterMaterialGeneralTbl
											gen.setStoreStockInUnrestricted(unres);
											gen.setStoreStockInQuality(qly);
											gen.setStoreStockInConsignmentUnrestricted(con_unres);
											gen.setStoreStockInConsignmentQuality(con_qly);
											gen.setTotalStock(Integer.parseInt(totqty+""));
											gen.setTotalPrice(totprice);
											util.update(gen);
										}
										
									}
									i++;
								}
							}
						}
					 }else if(tab.equalsIgnoreCase("TRPS")){
					 	sessobj.setAttribute("gdsreceiveddisplay", null);
						sessobj.setAttribute("gdsissueddisplay", null);	
					 	ArrayList tpList			=	new ArrayList();
						int i = 1;
						if (sessobj.getAttribute("transpostdisplay") != null) {
							tpList = (ArrayList) sessobj.getAttribute("transpostdisplay");	
							if (tpList.size() > 0 && tpList != null) {
								Iterator grIt=tpList.iterator();
								while(grIt.hasNext()){
									GoodsInventoryReceivedInputVO grVo = (GoodsInventoryReceivedInputVO) grIt.next();
									if (request.getParameter("transferline" + i) != null && request.getParameter("transferline" + i).equals("on")){
										long bat_qty=0;
										int itemcatno = 0;
										String matserviceid ="";
										int unres = 0,qly = 0,	con_unres = 0,con_qly = 0;
										long totqty = 0;
										String price_control = "";
										double mov_price = 0,std_price = 0,	act_price = 0;
										double totprice = 0;
										int qtyreceived1 =Integer.parseInt(grVo.getQtyDelivered() + "");
										InventoryBatchTbl inv=dao.getInventoryBatchDetails(grVo.getMaterialId(),grVo.getBatchNo(),bean.getPoid());
										bat_qty=inv.getQuantity();
										if (bat_qty >0) {
											bat_qty = bat_qty - qtyreceived1;
											if(bat_qty<0){	
												request.setAttribute("mess","Insufficient Qty for Material:-"+grVo.getMaterialDesc());
												return mapping.findForward("success");
											}
										} else {
											request.setAttribute("mess","Insufficient Qty for Material:-"+grVo.getMaterialDesc());
											return mapping.findForward("success");
										}
										/*** updating inventory batch for reducing in Transfer posting 		 */
										dao.updateInventoryBatchForTransferPostingQty(bat_qty, bean.getPoid(), grVo.getBatchNo(), inv.getMasterStoreTbl().getStoreId().toString());
										/*** -------- updating inventory batch for issue quantiy ------- */
										
										InventoryBatchTbl frominv=dao.getInventoryBatchDetails(grVo.getMaterialId(), grVo.getBatchNo(), grVo.getRefDocumentId());
										int fromQty=frominv.getIssueQuantity()-qtyreceived1;
										frominv.setIssueQuantity(fromQty);
										util.update(frominv);
										MasterMaterialStoreTbl fromStore=dao.getMasterMaterialStore(grVo.getMaterialId(), frominv.getMasterLocationTbl().getLocationId(), frominv.getMasterStoreTbl().getStoreId());
										int fromTotStock=fromStore.getTotalStock()+qtyreceived1;
										fromStore.setTotalStock(fromTotStock);
										util.update(fromStore);
										
										dao.updateTransferPostingItemStatus(bean.getPoid(), grVo.getLineId());
										
										matserviceid=grVo.getMaterialId();
										MasterMaterialGeneralTbl gen=(MasterMaterialGeneralTbl)dao.getMasterMaterialGeneral(grVo.getMaterialId()); //   util.search(tableName);        util.getObject("MasterMaterialGeneralTbl", "masterMaterialServiceHeaderTbl.materialServiceId","", matserviceid,0 );
										if(gen!=null){
											if(gen.getTotalStock()!=null){
												totqty = gen.getTotalStock();
											}
											if(gen.getStoreStockInUnrestricted()!=null){
												unres = gen.getStoreStockInUnrestricted();
											}
											if(gen.getStoreStockInQuality()!=null){
												qly =gen.getStoreStockInQuality();
											}
											if(gen.getStoreStockInConsignmentUnrestricted()!=null){
												con_unres = gen.getStoreStockInConsignmentUnrestricted();
											}
											if(gen.getStoreStockInConsignmentQuality()!=null){
												con_qly = gen.getStoreStockInConsignmentQuality();
											}
										}
										MsMatServiceHeaderSpTbl matSer=(MsMatServiceHeaderSpTbl)dao.getMasterMaterialServiceHeaderTbl((matserviceid+"")); //    util.getObject("MasterMaterialServiceHeaderTbl", "materialServiceId", "", matserviceid, 0);
										if(matSer!=null){
											price_control = matSer.getPriceControl();
											if(matSer.getMovingPrice()!=null){
												mov_price = matSer.getMovingPrice();
											}
											if(matSer.getStandaredPrice()!=null){
												std_price = matSer.getStandaredPrice();
											}
										}
										if (price_control.equals("Moving Average Price")|| price_control == "price_control") {
											act_price = mov_price;
										} else {
											act_price = std_price;
										}
										long qtyreceived =Long.parseLong(grVo.getQtyDelivered().toString());
										long stid 		=	Integer.parseInt(grVo.getStoreid()  );
										if (itemcatno == 1001) {
											if (stid == 1001) {
												if (con_unres != 0)
													con_unres += qtyreceived;
											} else {
												if (con_qly != 0)
													con_qly += qtyreceived;
											}
										} else {
											if (stid == 1001) {
												if (unres != 0)
													unres += qtyreceived;
											} else {
												if (qly != 0)
													qly += qtyreceived;
											}
										}
										if (totqty != 0)
											totqty = totqty + qtyreceived;
										totprice = (act_price * totqty);
										//Update MasterMaterialGeneralTbl
										if(gen!=null){
											gen.setStoreStockInUnrestricted(unres);
											gen.setStoreStockInQuality(qly);
											gen.setStoreStockInConsignmentUnrestricted(con_unres);
											gen.setStoreStockInConsignmentQuality(con_qly);
											gen.setTotalStock(Integer.parseInt(totqty+""));
											gen.setTotalPrice(totprice);
											util.update(gen);
											/** update Material store table table **/
										}
										MasterMaterialStoreTbl mmst     = dao.getMasterMaterialStore(matserviceid,inv.getMasterLocationTbl().getLocationId(),inv.getMasterStoreTbl().getStoreId()); //   updateMaterialMaster(totqty, materialId, locationId, storeId)
										int totalStoke                  = mmst.getTotalStock();
										totalStoke						=	totalStoke - (int)qtyreceived1;
										/*** --------- updated total Stoke in Master Material Store */
										dao.updateMaterialMaster(totalStoke, matserviceid+"", inv.getMasterLocationTbl().getLocationId()+"", inv.getMasterStoreTbl().getStoreId()+"");
									}
									i++;
								}
							}
						}
					 }else{
						 request.setAttribute("mess", "Please Enter Valid Material Document Number");
					 }
					GrGiTpCancellationTbl grGiTp=new GrGiTpCancellationTbl();
					grGiTp.setGrGiTpCancellationId(id);
					grGiTp.setDocumentId(bean.getPoid());
					grGiTp.setGeneratedDate(new Date());
					grGiTp.setGeneratedTime(new Date());
					grGiTp.setGeneratedBy(genBy);
					if(request.getParameter("reason4return")!=null && !request.getParameter("reason4return").equals("")){
						grGiTp.setReasonForCancellation(request.getParameter("reason4return"));
					}else{
						grGiTp.setReasonForCancellation("");
					}
					boolean flag=util.save(grGiTp);
					if(flag){
						util.updateCurrentRunningNumber(1078,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						request.setAttribute("mess", "Cancellatoin id "+matdocid+" for Material Document No"+bean.getPoid());
					}else{
						request.setAttribute("mess", "Failed To create transaction");
					}
				}else{
					request.setAttribute("mess", "Failed To create transaction Id");
				}
			 }else{
				 request.setAttribute("mess", "Please Enter Valid Material Document Number");
			 }
			 sessobj.setAttribute("transactionitem", "Return Delivery");

		 }else{
			 request.setAttribute("status","resubmit");
			 return mapping.findForward("reSubmit");
		 }	 
	 } catch (Exception e) {
		 util.printStackTraceMessage(e);
			log.error(e);
		 request.setAttribute("mess", "Failed To create transaction");
	 }
	 request.setAttribute("mess","sucessfully Cancellation done ");
	 return mapping.findForward("success");
 }
 
 public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception {
	  	try{
	  		HttpSession session	=	request.getSession(false);
			// Removing cancel bed attributes from session
			session.removeAttribute("CancelList");	
			session.removeAttribute("CancelFormBean");
			// Removing CSSD attributes from session
			session.removeAttribute("mlcreport");			
			session.removeAttribute("SearchCssdVO");
			session.removeAttribute("issueList");				
			session.removeAttribute("CssdIssueVO");	
			// Removing Inventory attributes from session
			session.removeAttribute("transactionitem");
			session.removeAttribute("transactionspecification");
			session.removeAttribute("refdoctype");
			session.removeAttribute("invoiceno");
			session.removeAttribute("gdsreceived");
			session.removeAttribute("valuationClass");
			session.removeAttribute("MovementTypeList");
			session.removeAttribute("ProfitCenterList");
			session.removeAttribute("StockTypeList");
			session.removeAttribute("CostCenterList");
			session.removeAttribute("glaccountList");
	  	}catch (Exception e) {
	  		util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
 	}
 public ActionForward grnReprintSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1	 =	request.getParameter("fromDate");
		String toDate1		 =	request.getParameter("toDate");
		Date fromDate		 =	null;
		Date toDate			 =	null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate	=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate		= 	util.convertStringToDateFormat(toDate1);
		}
		Collection<Object[]> list	 =	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.grnReprintSearch(fromDate,toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		//list		= dao.searchSFS(storeIdforloginuser);
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			if(list!=null && list.size()>0){
				for(Object[] c : list){
				JsonArray row = new JsonArray();
				//GRN No.
				if(c.length>0 && c[0]!=null && !c[0].toString().equals("")){
					row.add(new JsonPrimitive(c[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//PO ID
				if(c.length>1 && c[1]!=null && !c[1].toString().equals("")){
					row.add(new JsonPrimitive(c[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//vendor
				if(c.length>2 && c[2]!=null && !c[2].toString().equals("")){
					row.add(new JsonPrimitive(c[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Store
				if(c.length>3 && c[3]!=null && !c[3].toString().equals("")){
					row.add(new JsonPrimitive(c[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//invoice
				if(c.length>4 && c[4]!=null && !c[4].toString().equals("")){
					row.add(new JsonPrimitive(c[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//net amount
				if(c.length>5 && c[5]!=null && !c[5].toString().equals("")){
					row.add(new JsonPrimitive(c[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//generated date
				if(c.length>6 && c[6]!=null && !c[6].toString().equals("")){
					row.add(new JsonPrimitive(sdf.format((Date)c[6])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//generated by
				if(c.length>7 && c[7]!=null && !c[7].toString().equals("")){
					row.add(new JsonPrimitive(c[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//approval flag
				if(c.length>8 && c[8]!=null && !c[8].toString().equals("")){
					row.add(new JsonPrimitive(c[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Print
				row.add(new JsonPrimitive(""));
				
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
 	public ActionForward printGrnOthers(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				request.setAttribute("fromDate",request.getParameter("fromDate"));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				request.setAttribute("toDate",request.getParameter("toDate"));
			}
			String grnId 								= 	request.getParameter("grnId");
			String grnOthersAmt							= 	request.getParameter("grnOthersAmt");
			String rectId	=	"";
			String randomNo	=	"";
			if(grnOthersAmt!="" && !grnOthersAmt.equals("")) {
				rectId = dao.printForDirectGoodsReceive(grnId,request); 
				String [] args = rectId.split("-");
				randomNo = args[0];
				rectId = args[1]; 
			}else {
				rectId = dao.printForGoodsReceiveWithOthers(grnId,request); 
			}
			
			request.setAttribute("printGrnOthersId",rectId);
			request.setAttribute("randomNo",randomNo);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed to print GRN");
		}
		return mapping.findForward("grnReprint");
	}
 	public ActionForward printGrnOthersApprove(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				request.setAttribute("fromDate",request.getParameter("fromDate"));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				request.setAttribute("toDate",request.getParameter("toDate"));
			}
			String grnId 								= 	request.getParameter("grnId");
			String rectId	=	dao.printForDirectGRNApprove(grnId,request,0); 
			request.setAttribute("printGrnOthersApproveId",rectId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed to print GRN");
		}
		return mapping.findForward("grnReprint");
	}
 	public ActionForward printForGoodsReceiveWithPR(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String EmpCode   =  "";
		HttpSession session								=	request.getSession(false);  
		try{
			String grnId 								= 	request.getParameter("grnId");
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				request.setAttribute("fromDate",request.getParameter("fromDate"));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				request.setAttribute("toDate",request.getParameter("toDate"));
			}
			UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(user!=null){
				  EmpCode=user.getEmpDetailsTbl().getEmpCode();
				}
			String rectId	=	dao.printForGoodsReceiveWithPR(grnId,request,EmpCode); 
			request.setAttribute("printGrnPRId",rectId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed to print GRN");
		}
		return mapping.findForward("grnReprint");
	}
 	public ActionForward checkIsInvoiceNoExist(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Long count = 0l;
		try{
			if(request.getParameter("id")!=null  && !request.getParameter("id").equals("")&& request.getParameter("vendorId")!=null  && !request.getParameter("vendorId").equals("")){
				count = dao.checkIsInvoiceNoExist(request.getParameter("id").replaceAll("\\s", ""),request.getParameter("vendorId"));
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(count);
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
 	//newly added 
	public ActionForward getBalanceQuantity(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
		
		Integer qry = 0;
		try {
			String batchNo		=	request.getParameter("batchNo");
			String expDate		=	request.getParameter("expDate");
			String matId		=	request.getParameter("materialId");
			Date exDate 		=   sdf2.parse(expDate);
			try {
				session.beginTransaction();
				qry = (Integer) session.createQuery("select i.quantity from InventoryBatchTbl i where i.batchNo='"+batchNo+"' and i.expDate='"+sdf1.format(exDate)+"' and i.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' ").uniqueResult();
				
				session.getTransaction().commit();
			}catch (Exception e) {	
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }finally {
				   if(session.isOpen()){
					   session.close();
				   }
				}

			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			ccRow			=	new JsonObject();
			ccRow.addProperty("quantity",qry);
			ccArray.add(ccRow);
			response.setContentType("text/html");
			response.getWriter().print("{\"balanceQty\":"+ccArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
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
		  		
 	
 	 public ActionForward returnItems(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception {
	  		String rectId		=  "";
	  		String discDate     =  "";
	  		int minNo			=  0;
			int maxNo			=  0;
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 			= new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf2 			= new SimpleDateFormat("dd/MM/yyyy");
			
	  		try {
	  			TokenProcessor tp		=	TokenProcessor.getInstance();
	  			if(tp.isTokenValid(request,true)) {
	  				
	  				HttpSession session						=	request.getSession(false);
	  				int year 								=	Calendar.getInstance().get(Calendar.YEAR);
					UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy				 			=	user.getUserName()+"-";
	  				ItemWiseReturnHeaderTbl returnHeader 	=   new ItemWiseReturnHeaderTbl();
	  				MasterVendorTbl         mvt       	    =   null;
	  				MsMatServiceHeaderSpTbl mmsh            =   null;
	  				MasterStoreTbl          mst		        =   null;
	  				MasterGstTaxTbl			cgst			=	null;
	  				MasterGstTaxTbl			sgst			=	null;
	  				MasterGstTaxTbl			igst			=	null;
	  				long serverTime 						=	System.currentTimeMillis(); // Get current server time.
	  				java.util.Date resultdate 				=	new java.util.Date(serverTime);
	  				if(user.getEmpDetailsTbl()!=null ){
	  					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
	  				}
	  				discDate = sdf.format(resultdate);
	  				Date date = sdf.parse(discDate);
	  				returnHeader.setGeneratedDate(date);
	  				returnHeader.setGeneratedTime(date);
	  				returnHeader.setGeneratedBy(genBy);
	  				String id 								=	util.getCurrentRunningNumber(2544,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if(id!=null && !id.equalsIgnoreCase("")){
						returnHeader.setReturnHeaderId(id);
					}
	  			    returnHeader.setDocumentDate(date);
	  				returnHeader.setPostingDate(date);
	  				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
	  					returnHeader.setPaymentMode(request.getParameter("paymentMode"));
	  				}
	  				if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equalsIgnoreCase("")){
	  					mvt = new MasterVendorTbl();
	  					mvt.setVendorId(request.getParameter("recvendorid"));
	  				}
	  				returnHeader.setMasterVendorTbl(mvt);
					if(request.getParameter("reasonForReturn")!=null &&! request.getParameter("reasonForReturn").equals("")){
						returnHeader.setReasonForReturn(request.getParameter("reasonForReturn"));
	  				}
					if(request.getParameter("totalAmt")!=null &&! request.getParameter("totalAmt").equals("")){
						returnHeader.setTotalAmt(Double.parseDouble(request.getParameter("totalAmt")));
	  				}
					if(request.getParameter("totalVatAmt")!=null &&! request.getParameter("totalVatAmt").equals("")){
						returnHeader.setTotalVatAmt(Double.parseDouble(request.getParameter("totalVatAmt")));
	  				}
					if(request.getParameter("totalReturnAmount")!=null &&! request.getParameter("totalReturnAmount").equals("")){
						returnHeader.setTotalReturnAmount(Double.parseDouble(request.getParameter("totalReturnAmount")));
	  				}
					//gst tot amt
					if(request.getParameter("gstTotAmt")!=null &&! request.getParameter("gstTotAmt").equals("")){
						returnHeader.setGstTotAmt(Double.parseDouble(request.getParameter("gstTotAmt")));
	  				}
					returnHeader.setGstFlag("1");
					boolean saveflag	=	util.save(returnHeader);
	  				//header complete
					
	  				//line item
	  				if(request.getParameter("minLineNo")!=null &&! request.getParameter("minLineNo").equals("")){
	  					minNo = Integer.parseInt(request.getParameter("minLineNo"));
	  				}
	  				if(request.getParameter("maxLineNo")!=null &&! request.getParameter("maxLineNo").equals("")){
	  					maxNo = Integer.parseInt(request.getParameter("maxLineNo"));
	  				}
	  				if(saveflag){
	  					ItemWiseReturnTbl       retn		 =   null;
	  					for(int i=minNo;i<=maxNo;i++){
	  						 String matId			=  "";
	  						 Integer storeId		=  0;
	  				  		 String invoiceNo		=  "";
	  				  		 String batchNo    		=  "";
	  				  		 Double acclQty			= 0.0;
	  				  		 Double retnQty			= 0.0;
	  				  		 Double purcRate		= 0.0;
	  				  	     Double mrp				= 0.0;
	  				  	     Double vatTax			= 0.0;
	  				  	     Double vatAmount		= 0.0;
	  				  	     Double returnedAmt		= 0.0;
	  				  	 //gst varibles 
	  				  	     Double cgstAmt			=0.0;
	  				  	     Double sgstAmt			=0.0;
	  				  	     Double igstAmt			=0.0;
	  				  	 
	  				  	     Date expDate 			= null;
	  						if (request.getParameter("line" + i)!= null && request.getParameter("line" + i).toString().equals("on")){
								    retn		 =   new ItemWiseReturnTbl();								   
								    retn.setItemWiseReturnHeaderTbl(returnHeader);
								 	retn.setLineNo((int)i);
							
								    if(request.getParameter("matDocumentId"+ i)!=null &&! request.getParameter("matDocumentId"+ i).equals("")){
					  				}
								   if(request.getParameter("matId"+ i)!=null && !request.getParameter("matId"+ i).equals("")){
							 			matId = request.getParameter("matId"+ i);
							 			mmsh   =   new MsMatServiceHeaderSpTbl();
							 			mmsh.setMaterialServiceSpId(matId);
							 			retn.setMsMatServiceHeaderSpTbl(mmsh);
								 	}else{
								 		retn.setMsMatServiceHeaderSpTbl(mmsh);
								 	}
								    if(request.getParameter("storeId")!=null && !request.getParameter("storeId").equals("")){
							 			storeId = Integer.parseInt(request.getParameter("storeId"));
							 			mst      =   new MasterStoreTbl();
							 			mst.setStoreId(storeId);
							 			retn.setMasterStoreTbl(mst);
							 		}
								    if(request.getParameter("acctualQty"+ i)!=null &&! request.getParameter("acctualQty"+ i).equals("")){
								    	acclQty = Double.parseDouble(request.getParameter("acctualQty"+ i));
								    	retn.setAcctualQty(acclQty);
					  				}
								    if(request.getParameter("returnedQty"+ i)!=null &&! request.getParameter("returnedQty"+ i).equals("")){
								    	retnQty = Double.parseDouble(request.getParameter("returnedQty"+ i));
								    	retn.setReturnedQty(retnQty);
					  				}
								    if(request.getParameter("purchaseRate"+ i)!=null &&! request.getParameter("purchaseRate"+ i).equals("")){
								    	purcRate = Double.parseDouble(request.getParameter("purchaseRate"+ i));
								    	retn.setPurchaseRate(purcRate);
					  				}
								    if(request.getParameter("returnedAmount"+ i)!=null &&! request.getParameter("returnedAmount"+ i).equals("")){
								    	returnedAmt = Double.parseDouble(request.getParameter("returnedAmount"+ i));
								    	retn.setReturnedAmt(returnedAmt);
					  				}
								    if(request.getParameter("vatTax"+ i)!=null &&! request.getParameter("vatTax"+ i).equals("")){
								    	vatTax = Double.parseDouble(request.getParameter("vatTax"+ i));
								    	retn.setVatPerc(vatTax);
					  				}
								    if(request.getParameter("vatAmount"+ i)!=null &&! request.getParameter("vatAmount"+ i).equals("")){
								    	vatAmount = Double.parseDouble(request.getParameter("vatAmount"+ i));
								    	retn.setVatAmount(vatAmount);
					  				}
								    if(request.getParameter("mrp"+ i)!=null &&! request.getParameter("mrp"+ i).equals("")){
								    	mrp = Double.parseDouble(request.getParameter("mrp"+ i));
								    	retn.setMrp(mrp);
					  				}
								    if(request.getParameter("invoiceNo"+ i)!=null &&! request.getParameter("invoiceNo"+ i).equals("")){
								    	invoiceNo = request.getParameter("invoiceNo"+ i);
								    	retn.setInvoiceNo(invoiceNo);
					  				}
								    if(request.getParameter("batchNo"+ i)!=null &&! request.getParameter("batchNo"+ i).equals("")){
								    	batchNo = request.getParameter("batchNo"+ i);
								    	retn.setBatchNo(batchNo);
					  				}
								    String expiryDate = "";
								    if(request.getParameter("expiryDate"+ i)!=null &&! request.getParameter("expiryDate"+ i).equals("")){
								    	expiryDate = request.getParameter("expiryDate"+ i);
								    	expDate = sdf1.parse(new SimpleDateFormat("yyyy-MM-dd").format(sdf2.parse(request.getParameter("expiryDate"+ i))));
								    	retn.setExpiryDate(expDate);
					  				}
								  //cgstId
								    if(request.getParameter("cgstId"+ i)!=null &&! request.getParameter("cgstId"+ i).equals("")){
								    	cgst	= new MasterGstTaxTbl();
								    	cgst.setGstTaxId(Integer.parseInt(request.getParameter("cgstId"+i)));
								    	retn.setCgstTaxId(cgst);
								    }
								  //sgstId
								    if(request.getParameter("sgstId"+ i)!=null &&! request.getParameter("sgstId"+ i).equals("")){
								    	sgst	= new MasterGstTaxTbl();
								    	sgst.setGstTaxId(Integer.parseInt(request.getParameter("sgstId"+i)));
								    	retn.setSgstTaxId(sgst);
					  				}
								  //igstId
								    if(request.getParameter("igstId"+ i)!=null &&! request.getParameter("igstId"+ i).equals("")){
								    	igst	= new MasterGstTaxTbl();
								    	igst.setGstTaxId(Integer.parseInt(request.getParameter("igstId"+i)));
								    	retn.setIgstTaxId(igst);
								    	
					  				}
								  //cgstAmt
								    if(request.getParameter("cgstAmt"+ i)!=null &&! request.getParameter("cgstAmt"+ i).equals("")){
								    	cgstAmt = Double.parseDouble(request.getParameter("cgstAmt"+ i));
								    	retn.setCgstItemAmt(cgstAmt);
					  				}
								  //sgstAmt
								    if(request.getParameter("sgstAmt"+ i)!=null &&! request.getParameter("sgstAmt"+ i).equals("")){
								    	sgstAmt = Double.parseDouble(request.getParameter("sgstAmt"+ i));
								    	retn.setSgstItemAmt(sgstAmt);
					  				}
								  //igstAmt
								    if(request.getParameter("igstAmt"+ i)!=null &&! request.getParameter("igstAmt"+ i).equals("")){
								    	igstAmt = Double.parseDouble(request.getParameter("igstAmt"+ i));
								    	retn.setIgstItemAmt(igstAmt);
					  				}
								   
								    Double balance_Qty = (acclQty)-(retnQty);
								    Integer bal_Qty = balance_Qty.intValue();
									//***  -------- update inventory batch ------------ *//*
									dao.updateInventoryBatchWithExpiryDate(bal_Qty,storeId,matId,batchNo,expiryDate);
							} // if
	  						util.save(retn); 
	  					
					} // for loop 
	  				util.updateCurrentRunningNumber(2544,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
					request.setAttribute("mess","returned Successfully with id:"+id );
					rectId	=	dao.printForGoodsItemWiseReturns(id,request);
					request.setAttribute("grnReturnId", rectId);
	  			}//save flag
	  		 }// token if
	  		}catch (Exception e) {
	  	  			util.printStackTraceMessage(e);
	  	  			log.error(e);
	  	  	}
	  	  	  return mapping.findForward("success");	
	 }
 	 
 	//added by varshini
 	public ActionForward searchMaterialSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
 		HttpSession session		  	 =	request.getSession(false);
 		UserProfilesTbl user	     =	(UserProfilesTbl)session.getAttribute("LoginDetails");
 		Integer storeIdforloginuser  =  user.getMasterStoreTbl().getStoreId();
 		Collection<Object[]> list	 =	new ArrayList<Object[]>();
 		SimpleDateFormat sdf2  		 = new SimpleDateFormat("dd/MM/yyyy");
 		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
 		String sEcho 			= 	param.sEcho;
 		long pageNo				=	0;
 		if(param.iDisplayStart==0){
 			pageNo				=	1;
 		}else{
 			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
 		}
 		
 		EntityWithPageCount ep	=	dao.searchSFS(storeIdforloginuser, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
 		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
 		int iTotalRecords; // total number of records (unfiltered)
 		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
 		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
 		iTotalRecords 			= 	ep.getPageCount();//list.size();
 		iTotalDisplayRecords 	= 	ep.getPageCount();
 		try {
 			JsonObject jsonResponse = 	new JsonObject();
 			jsonResponse.addProperty("sEcho", sEcho);
 			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
 			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
 			if(list!=null && list.size()>0){
 				for(Object[] l : list) {
 					JsonArray row 	= 	new JsonArray();
 					
 					if(l[1]!=null){ //mat service id
 						row.add(new JsonPrimitive(l[1].toString()));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					if(l[2]!=null){//mat desc
 						row.add(new JsonPrimitive(l[2].toString()));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					if(l[3]!=null){//quantity
 						row.add(new JsonPrimitive(l[3].toString()));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					if(l[4]!=null){//batch no
 						row.add(new JsonPrimitive(l[4].toString()));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					if(l[5]!=null){//exp date
 						row.add(new JsonPrimitive(sdf2.format((Date)l[5])));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					if(l[6]!=null){//store desc
 						row.add(new JsonPrimitive(l[6].toString()));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					if(l[7]!=null && !l[7].equals("")){//purchase rate
 						row.add(new JsonPrimitive(l[7].toString()));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					if(l[8]!=null){//mrp
 						row.add(new JsonPrimitive(l[8].toString()));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					if(l[9]!=null){//tax%
 						row.add(new JsonPrimitive(l[9].toString()));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					if(l[10]!=null){//tax amt
 						row.add(new JsonPrimitive(l[10].toString()));
 					}else{
 						row.add(new JsonPrimitive(""));
 					}
 					data.add(row);
 				}
 				list.clear();
 			}
 			request.setAttribute("storeId", storeIdforloginuser);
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
 		}
 	}
 	//vendorReturnReprintSearch
 	//printForVendorReturns
 	 public ActionForward vendorReturnReprintSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
 		
 		String fromDate1	 =	request.getParameter("fromDate");
 		String toDate1		 =	request.getParameter("toDate");
 		Date fromDate		 =	null;
 		Date toDate			 =	null;
 		if(fromDate1!=null && !fromDate1.equals("")){
 			fromDate	=	util.convertStringToDateFormat(fromDate1);
 		}
 		if(toDate1!=null && !toDate1.equals("")){
 			toDate		= 	util.convertStringToDateFormat(toDate1);
 		}
 		HttpSession session		  	 =	request.getSession(false);
 		UserProfilesTbl user	     =	(UserProfilesTbl)session.getAttribute("LoginDetails");
 		Integer storeIdforloginuser  =  user.getMasterStoreTbl().getStoreId();
 		Collection<ItemWiseReturnHeaderTbl> list	=	new ArrayList<ItemWiseReturnHeaderTbl>();
 		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
 		String sEcho 			= 	param.sEcho;
 		long pageNo				=	0;
 		if(param.iDisplayStart==0){
 			pageNo				=	1;
 		}else{
 			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
 		}
 		
 		EntityWithPageCount ep	=	dao.vendorReturnReprintSearch(fromDate,toDate,storeIdforloginuser, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
 		list					=	ep.getObjects();
 		
 		int iTotalRecords; // total number of records (unfiltered)
 		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
 		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
 		iTotalRecords 			= 	ep.getPageCount();//list.size();
 		iTotalDisplayRecords 	= 	ep.getPageCount();
 		try {
 			JsonObject jsonResponse = 	new JsonObject();
 			jsonResponse.addProperty("sEcho", sEcho);
 			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
 			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
 			if(list!=null && list.size()>0){
 				for(ItemWiseReturnHeaderTbl item : list){
	 				JsonArray row = new JsonArray();
	 			
	 				if(item!=null && item.getReturnHeaderId()!=null ){
	 					row.add(new JsonPrimitive(item.getReturnHeaderId()));
	 				}else{
	 					row.add(new JsonPrimitive(""));
	 				}
	 				
	 				//vendor
	 				if(item!=null && item.getMasterVendorTbl()!=null && item.getMasterVendorTbl().getVendorDesc()!=null){
	 					row.add(new JsonPrimitive(item.getMasterVendorTbl().getVendorDesc()));
	 				}else{
	 					row.add(new JsonPrimitive(""));
	 				}
	 				
	 				//returned amt
	 				if(item.getTotalReturnAmount()!=null){
	 					row.add(new JsonPrimitive(item.getTotalReturnAmount()));
	 				}else{
	 					row.add(new JsonPrimitive(""));
	 				}
	 				
	 				//generated by
	 				if(item!=null && item.getGeneratedBy()!=null){
	 					row.add(new JsonPrimitive(item.getGeneratedBy()));
	 				}else{
	 					row.add(new JsonPrimitive(""));
	 				}
	 				//Print
	 				row.add(new JsonPrimitive(""));
 				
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
 			log.error(e);
 			response.setContentType("text/html");
 			response.getWriter().print(e.getMessage());
 			return mapping.findForward("failure");
 		}
 	}
 	 
 	public ActionForward printForVendorReturns(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				request.setAttribute("fromDate",request.getParameter("fromDate"));
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				request.setAttribute("toDate",request.getParameter("toDate"));
			}
			String returnHeaderId 								= 	request.getParameter("returnHeaderId");
			String rectId	=	dao.printForGoodsItemWiseReturns(returnHeaderId,request); 
			request.setAttribute("printVendorReturnsId",rectId);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Failed to print Vendor Return");
		}
		return mapping.findForward("vendorReturnsReprint");
	}
 	
 	/* -------Start of GRN Update by Varshini -------  */ 	
 	
 	public ActionForward searchGRN(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<GoodsReceiveHeaderTbl> list		=	new ArrayList<GoodsReceiveHeaderTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchGoods(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(GoodsReceiveHeaderTbl l : list) {
				JsonArray row 						= 	new JsonArray();
				row.add(new JsonPrimitive(l.getMaterialDocumentId()));
				if(l.getGeneratedDate()!=null){
					String date						=	util.convertDateFormat(l.getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getChallanNo()!=null){
					row.add(new JsonPrimitive(l.getChallanNo()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getDocumentId()!=null) {
					row.add(new JsonPrimitive(l.getDocumentId()));
					//System.out.println("*****************************"+l.getDocumentId());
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
 	public ActionForward fetchGRN(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			ArrayList grnItemList 					= 	new ArrayList();
			String grnID 							= 	request.getParameter("grnid");
			GoodsReceiveHeaderTbl grnbean 			= 	new GoodsReceiveHeaderTbl();
			grnbean									=	dao.searchGoodsReceiveHeader(grnID);
			grnItemList								=	dao.searchGoodsReceiveItemList(grnID);
			if(grnItemList.size()>0){
				request.setAttribute("grnbean",grnbean);
				request.setAttribute("GRNList", grnItemList);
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
 	  public ActionForward updateGoodsReceive(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception {
 	  		String rectId			 =	"";
 	  		String EmpCode           =  "";
 	  		boolean flagForInventory = false;
 	  		try {
 	  			TokenProcessor tp		=	TokenProcessor.getInstance();
 	  			if(tp.isTokenValid(request,true)) {
 	  				HttpSession session		  	 =	request.getSession(false);
 	  				UserProfilesTbl user	     =	(UserProfilesTbl)session.getAttribute("LoginDetails");
 	  				String genBy				 =	user.getUserName()+"-";
 	  				String poId					 =  "";
 	  				if(user.getEmpDetailsTbl()!=null ){
 	  					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
 	  				}
 	  				if(user!=null){
 	 				  EmpCode=user.getEmpDetailsTbl().getEmpCode();
 	 				}
 	  				Date date											=	new Date(System.currentTimeMillis());  
 	  				/** -------------- saving Goods Header Table----------------- */
 	  				MasterMovementTypeTbl  mmt                          =   null;
 	  				MasterStockTypeTbl mst                              =   null; 
 	  				MsMatServiceHeaderSpTbl mmsh                	 	=   null;
 	  				MasterMaterialGroupSpTbl msmg                  		=   null;
 	  				MasterLocationTbl   mlt                             =   null;
 	  				MasterUomTbl      mut                               =   null;
 	  				MasterVendorTbl   mvt                               =   null;
 	  				MasterValuationClassTbl mct                         =   null;
 	  				SimpleDateFormat sdf								=	new SimpleDateFormat("dd/MM/yyyy");
 					SimpleDateFormat tsdf								=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
 	  				GoodsReceiveHeaderTbl    goodsHeader                =	new GoodsReceiveHeaderTbl();
 	  				GoodsReceiveHeaderTbl gd                            = null;
 	  				//goodsheader logic
 	  				String id =	request.getParameter("grnid");
 	  				goodsHeader.setUpdatedBy(genBy);
 	  				goodsHeader.setUpdatedTime(date);
 	  				if(request.getParameter("grnid")!=null && !request.getParameter("grnid").equals("")){
 	  					goodsHeader.setMaterialDocumentId(request.getParameter("grnid"));
 	  				}
 	  				if(request.getParameter("genDate")!=null && !request.getParameter("genDate").equals("")){
 	  					goodsHeader.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
 					}
 					if(request.getParameter("genTime")!=null && !request.getParameter("genTime").equals("")){
 						goodsHeader.setGeneratedTime(tsdf.parse(request.getParameter("genTime")));
 					}
 					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
 						goodsHeader.setGeneratedBy(request.getParameter("genBy"));
 					}
 					if(request.getParameter("documentdate")!=null && !request.getParameter("documentdate").equals("")){
 						goodsHeader.setDocumentDate(sdf.parse(request.getParameter("documentdate")));
 					}
 					if(request.getParameter("postingdate")!=null && !request.getParameter("postingdate").equals("")){
 						goodsHeader.setPostingDate(sdf.parse(request.getParameter("postingdate")));
 					}
 					if(request.getParameter("invoiceDate")!=null && !request.getParameter("invoiceDate").equalsIgnoreCase("")){//added by sai priya
 	  					goodsHeader.setInvoiceDate(util. convertStringToDateFormat(request.getParameter("invoiceDate")));
 	  				}
 	  				goodsHeader.setTransactionId("PO");
 	  				if(request.getParameter("movementTypeId")!=null && !request.getParameter("movementTypeId").equals("")){
 	  					mmt          =   new MasterMovementTypeTbl();
 	  					mmt.setMovementTypeId(Integer.parseInt(request.getParameter("movementTypeId")));
 	  					goodsHeader.setMasterMovementTypeTbl(mmt);
 	  				}else{
 	  					goodsHeader.setMasterMovementTypeTbl(mmt);
 	  				}
 	  				if(request.getParameter("deliveryno")!=null && !request.getParameter("deliveryno").equalsIgnoreCase("")){
 	  					goodsHeader.setChallanNo(request.getParameter("deliveryno"));
 	  				}
 	  				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
 	  					goodsHeader.setPaymentMode(request.getParameter("paymentMode"));
 	  				}
 	  				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
 	  					goodsHeader.setRemarks(request.getParameter("remarks").toString());
 	  				}
 	  				if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equalsIgnoreCase("")){
 	  					mvt = new MasterVendorTbl();
 	  					mvt.setVendorId(request.getParameter("recvendorid"));
 	  				}
 	  				goodsHeader.setMasterVendorTbl(mvt);
 	  				if(request.getParameter("grandTot")!=null && !request.getParameter("grandTot").equalsIgnoreCase("")){
 	  					goodsHeader.setGrossAmount(Double.parseDouble(request.getParameter("grandTot").toString()));
 	  				}
 	  				if(request.getParameter("disTot")!=null && !request.getParameter("disTot").equalsIgnoreCase("")){
 	  					goodsHeader.setTotdisAmt(Double.parseDouble(request.getParameter("disTot").toString()));
 	  				}
 	  				if(request.getParameter("handlingCharges")!=null && !request.getParameter("handlingCharges").equalsIgnoreCase("")){
 	  					goodsHeader.setHandlingCharges(Double.parseDouble(request.getParameter("handlingCharges").toString()));
 	  				}
 	  				if(request.getParameter("sgstTot")!=null && !request.getParameter("sgstTot").equalsIgnoreCase("")){
 	  					goodsHeader.setTotalSgstAmt(Double.parseDouble(request.getParameter("sgstTot").toString()));
 	  				}else{
 	  					goodsHeader.setTotalSgstAmt(0.00);
 	  				}
 	  				if(request.getParameter("cgstTot")!=null && !request.getParameter("cgstTot").equalsIgnoreCase("")){
 	  					goodsHeader.setTotalCgstAmt(Double.parseDouble(request.getParameter("cgstTot").toString()));
 	  				}else{
 	  					goodsHeader.setTotalCgstAmt(0.00);
 	  				}
 	  				if(request.getParameter("igstTot")!=null && !request.getParameter("igstTot").equalsIgnoreCase("")){
 	  					goodsHeader.setTotalIgstAmt(Double.parseDouble(request.getParameter("igstTot").toString()));
 	  				}else{
 	  					goodsHeader.setTotalIgstAmt(0.00);
 	  				}
 	  				/*if(request.getParameter("vatTot")!=null && !request.getParameter("vatTot").equalsIgnoreCase("")){
 	  					goodsHeader.setTotVatAmt(Double.parseDouble(request.getParameter("vatTot").toString()));
 	  				}
 	  				if(request.getParameter("serviceTot")!=null && !request.getParameter("serviceTot").equalsIgnoreCase("")){
 	  					goodsHeader.setTotServiceAmt(Double.parseDouble(request.getParameter("serviceTot").toString()));
 	  				}*/
 	  				if(request.getParameter("others")!=null && !request.getParameter("others").equalsIgnoreCase("")){
 	  					goodsHeader.setFreight(Double.parseDouble(request.getParameter("others").toString()));
 	  				}
 	  				if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equalsIgnoreCase("")){
 	  					goodsHeader.setNetAmt(Double.parseDouble(request.getParameter("totAmt").toString()));
 	  				}
 	  				if(request.getParameter("grnTotalPrice")!=null && !request.getParameter("grnTotalPrice").equalsIgnoreCase("")){
 	  					goodsHeader.setGrnGrossAmount(Double.parseDouble(request.getParameter("grnTotalPrice").toString()));
 	  				}
 	  				goodsHeader.setInvoiceStatus((byte) 0);
 	  				goodsHeader.setIpAddress(Utility.getClientIpAddress(request));
 	  			
				 	if(request.getParameter("poId")!=null && !request.getParameter("poId").equals("")){
				 			poId = request.getParameter("poId");
				 	}
				 	goodsHeader.setDocumentId(poId);
				 	if(id != null){
					 	gd = (GoodsReceiveHeaderTbl) util.getObject("GoodsReceiveHeaderTbl", "materialDocumentId", id, 0, 0l);
					 	}
					 	if(gd !=null && gd.getApprovalFlag() != null){
					 	goodsHeader.setApprovalFlag(gd.getApprovalFlag());
					 	}
					 	
					 	if(gd !=null && gd.getDisApprovalFlag() != null){
					 		goodsHeader.setDisApprovalFlag(gd.getDisApprovalFlag());
					 	}
 	  				boolean saveflag	=	util.update(goodsHeader); 
 	  				/*** ------------- goods Header update finished------------------- */
 	  				//goods line items code
 	  				int minNo = 0;
 	  				int maxNo = 0;
 	  				if(request.getParameter("minLineNo")!=null &&! request.getParameter("minLineNo").equals("")){
 	  					minNo = Integer.parseInt(request.getParameter("minLineNo"));
 	  				}
 	  				if(request.getParameter("maxLineNo")!=null &&! request.getParameter("maxLineNo").equals("")){
 	  					maxNo = Integer.parseInt(request.getParameter("maxLineNo"));
 	  				}
 	  				if(saveflag){
 	  					
 	  							 GoodsReceiveItemTbl    goodsItem  =   null;
 	  							 MasterStoreTbl    mstt            =   null;
 	  						
 	  							 for(int i=minNo;i<=maxNo;i++){
 	  								 if (request.getParameter("lineNo" + i)	!= null && request.getParameter("lineNo" + i).equals("on")){
 	  									 	double totalQty	=	0.00;
 	  									 	double freeQty	=	0.00;
 	  									 	int pack		=	0;
 	  									 	Integer stid	=	0;
 	  									 	MasterGstTaxTbl sgtt= null;
    									 	MasterGstTaxTbl cgtt= null;
    									 	MasterGstTaxTbl igtt= null;
 	  									 	String locationId=""; String storeId=""; String matId="";
 	  									 	goodsItem		=	new GoodsReceiveItemTbl();
 	  									 	goodsItem.setGoodsReceiveHeaderTbl(goodsHeader);
 	  									 	goodsItem.setLineItemNo((int)i);
 	  									 	if(request.getParameter("qtyUoE" + i)!=null && !request.getParameter("qtyUoE" + i).equalsIgnoreCase("") ){
 	  									 		goodsItem.setQtyUEntrySkuDeliver(Double.parseDouble(request.getParameter("qtyUoE" + i)));
 	  									 	}
 	  									 	Double totQtyDel	=	0.0;
 	  									 	if(request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered" + i).equalsIgnoreCase("") ){
 	  									 		totQtyDel=Double.parseDouble(request.getParameter("qtyDelivered" + i));
 	  									 		goodsItem.setPoQuantity(totQtyDel);
 	  									 	}else{
 	  									 		goodsItem.setPoQuantity(totQtyDel);
 	  									 	}
 	  									 	if(request.getParameter("pack" + i)!=null && !request.getParameter("pack" +i).equalsIgnoreCase("") ){
 	  									 		pack	=	Integer.parseInt(request.getParameter("pack" + i));
 	  											goodsItem.setPack(pack);									
 	  										}
 	  									 	if(request.getParameter("rate" + i)!=null && !request.getParameter("rate" + i).equalsIgnoreCase("") ){
 	  											goodsItem.setSaleRate(Double.parseDouble(request.getParameter("rate" + i)));
 	  										}else{
 	  											goodsItem.setSaleRate(0.00);
 	  										}
 	  										if(request.getParameter("poAmount" + i)!=null && !request.getParameter("poAmount" + i).equalsIgnoreCase("") ){
 	  											goodsItem.setPoAmount(Double.parseDouble(request.getParameter("poAmount" + i)));
 	  										}
 	  										if(request.getParameter("purcRate" + i)!=null && !request.getParameter("purcRate" + i).equalsIgnoreCase("") ){
 	  											goodsItem.setPurcRate(Double.parseDouble(request.getParameter("purcRate" + i)));
 	  										}
 	  										if(request.getParameter("totQtyWithFreeQty" + i)!=null && !request.getParameter("totQtyWithFreeQty" + i).equalsIgnoreCase("") ){
 	  											goodsItem.setTotQtyReceived(Double.parseDouble(request.getParameter("totQtyWithFreeQty" + i)));
 	  										}
 	  								 		
 	  										if(request.getParameter("qtyreceived" + i)!=null && !request.getParameter("qtyreceived" + i).equalsIgnoreCase("") ){
 	  								 			double	qty			=	Double.parseDouble(request.getParameter("qtyreceived" + i));
 	  								 			//with out free quantity is acctualQty
 	  								 			goodsItem.setAcctualQty(qty);
 	  								 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
 	  								 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
 	  								 			}
 	  								 			//Free qty
 	  								 			goodsItem.setFreeQuantity(freeQty);
 	  								 			totalQty	=	qty+freeQty;
 	  								 			//Total qty with free qunatity 
 	  								 			if(pack>0){
 	  								 				goodsItem.setQtyReceived(totalQty*pack);
 	  								 			}else{
 	  								 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
 	  								 			}
 	  								 		}else{
 	  								 			double	qty			=	0.00;
 	  								 			goodsItem.setAcctualQty(qty);
 	  								 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
 	  								 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
 	  								 			}
 	  								 			goodsItem.setFreeQuantity(freeQty);
 	  								 			totalQty	=	qty+freeQty;
 	  								 			//Total qty with free qunatity 
 	  								 			if(pack>0){
 	  								 				goodsItem.setQtyReceived(totalQty*pack);
 	  								 			}else{
 	  								 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
 	  								 			}
 	  								 		}
 	  								 		if(request.getParameter("stockid" + i)!=null && !request.getParameter("stockid" + i).equalsIgnoreCase("") ){
 	  								 			stid	=	Integer.parseInt(request.getParameter("stockid" + i));
 	  								 			mst 	=   new MasterStockTypeTbl();
 	  								 			mst.setStockTypeId(stid);
 	  								 			goodsItem.setMasterStockTypeTbl(mst);
 	  								 		}else{
 	  								 			goodsItem.setMasterStockTypeTbl(mst);
 	  								 		}
 	  								 		if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("") ){
 	  								 			goodsItem.setBatchNo(request.getParameter("batchNo" + i));
 	  								 		}
 	  								 		if(request.getParameter("mrp" + i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("") ){
 	  								 			goodsItem.setMrp(Double.parseDouble(request.getParameter("mrp" + i)));
 	  								 		}
 	  								 		goodsItem.setAmount(goodsItem.getMrp());
 	  								 		if(request.getParameter("expirydate" + i)!=null && !request.getParameter("expirydate" + i).equalsIgnoreCase("")){
 	  											goodsItem.setExpiryDate(util. convertStringToDateFormat(request.getParameter("expirydate" + i)));
 	  										}
 	  								 		if(request.getParameter("dicountPercentage" + i)!=null && !request.getParameter("dicountPercentage" + i).equalsIgnoreCase("") ){
 	  								 			goodsItem.setDiscountPercentage(Double.parseDouble(request.getParameter("dicountPercentage" + i)));
 	  								 		}
 	  								 		if(request.getParameter("discount" + i)!=null && !request.getParameter("discount" + i).equalsIgnoreCase("") ){
 	  								 			goodsItem.setDiscountAmt(Double.parseDouble(request.getParameter("discount" + i)));
 	  								 		}
 	  								 		
	 	  								 	if(request.getParameter("sgstid"+i)!=null && !request.getParameter("sgstid"+i).equals("")){
												 sgtt = new MasterGstTaxTbl();
												sgtt.setGstTaxId(Integer.parseInt(request.getParameter("sgstid"+i)));
												goodsItem.setSgstpercentage(sgtt);
											}
									 		if(request.getParameter("Sgstamount" + i)!=null && !request.getParameter("Sgstamount" + i).equalsIgnoreCase("") ){
									 			goodsItem.setSgstamount(Double.parseDouble(request.getParameter("Sgstamount" + i)));
									 		}else{
									 			goodsItem.setSgstamount(0.00);
									 		}
									 		
									 		if(request.getParameter("cgstid"+i)!=null && !request.getParameter("cgstid"+i).equals("")){
									 			cgtt  = new MasterGstTaxTbl();
									 			cgtt.setGstTaxId(Integer.parseInt(request.getParameter("cgstid"+i)));
												goodsItem.setCgstpercentage(cgtt);
											}
									 		
									 		if(request.getParameter("Cgstamount" + i)!=null && !request.getParameter("Cgstamount" + i).equalsIgnoreCase("") ){
									 			goodsItem.setCgstamount(Double.parseDouble(request.getParameter("Cgstamount" + i)));
									 		}else{
									 			goodsItem.setCgstamount(0.00);
									 		}
									 		
									 		if(request.getParameter("igstid"+i)!=null && !request.getParameter("igstid"+i).equals("")){
									 			igtt  = new MasterGstTaxTbl();
									 			igtt.setGstTaxId(Integer.parseInt(request.getParameter("igstid"+i)));
												goodsItem.setIgstpercentage(igtt);
											}
									 		if(request.getParameter("Igstamount" + i)!=null && !request.getParameter("Igstamount" + i).equalsIgnoreCase("") ){
									 			goodsItem.setIgstamount(Double.parseDouble(request.getParameter("Igstamount" + i)));
									 		}else{
									 			goodsItem.setIgstamount(0.00);
									 		}
		  								 		
 	  								 		if(request.getParameter("matId"+ i)!=null && !request.getParameter("matId"+ i).equals("")){
 	  								 			matId = request.getParameter("matId"+ i);
 	  								 			mmsh   =   new MsMatServiceHeaderSpTbl();
 	  								 			mmsh.setMaterialServiceSpId(matId);
 	  								 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
 	  								 		}else{
 	  								 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
 	  								 		}
 	  								 		if(request.getParameter("materialdesc"+ i)!=null && !request.getParameter("materialdesc"+ i).equals("")){
 	  								 			goodsItem.setMaterialServiceDesc(request.getParameter("materialdesc"+ i));
 	  								 		}
 	  								 		if(request.getParameter("materialGroup"+ i)!=null && !request.getParameter("materialGroup"+ i).equals("")){
 	  								 			msmg    =   new MasterMaterialGroupSpTbl();
 	  								 			msmg.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroup"+ i)));
 	  								 			goodsItem.setMasterMaterialGroupSpTbl(msmg); 
 	  								 		}
 	  								 		if(request.getParameter("locationid"+ i)!=null && !request.getParameter("locationid"+ i).equals("")){
 	  								 			locationId = request.getParameter("locationid"+ i);
 	  								 			mlt    =   new MasterLocationTbl();
 	  								 			mlt.setLocationId(Integer.parseInt(locationId));
 	  								 			goodsItem.setMasterLocationTbl(mlt);
 	  								 		}
 	  								 	if(request.getParameter("qtyDelivered"+ i)!=null && !request.getParameter("qtyDelivered"+ i).equals("")){
	  								 			goodsItem.setPoQuantity(Double.parseDouble(request.getParameter("qtyDelivered"+ i)));
	  								 	}
 	  								 		
 	  								 		if(request.getParameter("uom"+ i)!=null && !request.getParameter("uom"+ i).equals("")){
 	  								 			mut   =   new MasterUomTbl();
 	  								 			mut.setUomId(Integer.parseInt(request.getParameter("uom"+ i)));
 	  								 			goodsItem.setMasterUomTbl(mut);
 	  								 		}
 	  								 		if(request.getParameter("storeId"+ i)!=null && !request.getParameter("storeId"+ i).equals("")){
 	  								 			storeId = request.getParameter("storeId"+ i);
 	  								 			mstt      =   new MasterStoreTbl();
 	  								 			mstt.setStoreId(Integer.parseInt(storeId));
 	  								 			goodsItem.setMasterStoreTbl(mstt);
 	  								 		}
 	  								 		if(request.getParameter("vendorId"+ i)!=null && !request.getParameter("vendorId"+ i).equals("")){
 	  								 			mvt   =   new MasterVendorTbl();
 	  								 			mvt.setVendorId(request.getParameter("vendorId"+ i));
 	  								 			goodsItem.setMasterVendorTbl(mvt);
 	  								 		}
 	  								 		if(request.getParameter("valuationClassId"+ i)!=null && !request.getParameter("valuationClassId"+ i).equals("")){
 	  								 			mct   =   new MasterValuationClassTbl();
 	  								 			mct.setValuationClassId(Integer.parseInt(request.getParameter("valuationClassId"+ i)));
 	  								 			goodsItem.setMasterValuationClassTbl(mct);
 	  								 		}
 	  								 		
 	  								 		goodsItem.setQtyDeliverd(0.00);
 	  								 		goodsItem.setStatus("open");
 	  								 		goodsItem.setReturnFlag((byte)0);
 	  								 		goodsItem.setReturnQty(0.00);
 	  								 		goodsItem.setDateOfProduction(util.convertStringToDateFormat(request.getParameter("dateofpro" + i)));
 	  								 		util.update(goodsItem);
 	  								 	
 	  											String finalexpDate =	"";
 	  											if(request.getParameter("expirydate"+i)!=null && !request.getParameter("expirydate"+ i).equals("")){
 	  												String expdate = request.getParameter("expirydate"+ i);
 	  												SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
 	  												SimpleDateFormat sdf2   = new SimpleDateFormat("dd/MM/yyyy");
 	  												Date   expDate          = sdf2.parse(expdate);
 	  											    finalexpDate            = sdf1.format(expDate);									         										          
 	  											}
 	  											
 	  											Double originalMrp = Double.parseDouble(request.getParameter("hmrp" + i));
 	  											String originalBatchNo = request.getParameter("hbatchNo" + i);
 	  											String originalexpDate =	"";
 	  											if(request.getParameter("hexpirydate"+i)!=null && !request.getParameter("hexpirydate"+ i).equals("")){
 	  												String expdate = request.getParameter("hexpirydate"+ i);
 	  												SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
 	  												SimpleDateFormat sdf2   = new SimpleDateFormat("dd/MM/yyyy");
 	  												Date   expDate          = sdf2.parse(expdate);
 	  												originalexpDate            = sdf1.format(expDate);									         										          
 	  											}
 	  											flagForInventory   = dao.inventoryUpdate(goodsItem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),goodsItem.getBatchNo(),finalexpDate,goodsItem.getMrp(),originalMrp,originalBatchNo,originalexpDate);
 	  											
 	  										//}      
 	  								   } //line no loop
 	  							 } // end of for loop
 	  							 //}// End of while loop
 	  						 //}// End of goods Item List
 	  						if(flagForInventory){
 	  							request.setAttribute("mess","Successfully Updated With Material Documentid:" + id);
 	  						}
 	  						 rectId	=	dao.printForGoodsReceiveWithPR(id,request,EmpCode);
 	  						 request.setAttribute("grnreceiptId", rectId);
 	  						 
 	  					}//saveflag
 	  			}else{ //token if
 	  				request.setAttribute("status","resubmit");
 	  				return mapping.findForward("reSubmit");
 	  			}		
 	  		} catch (Exception e) {
 	  			util.printStackTraceMessage(e);
 	  			log.error(e);
 	  		}
 	  	  return mapping.findForward("success");	
 	 }
 	//end of grn update 
 	 
 	//Start of GRN Approval by Ramu Sunkari
 	public ActionForward searchGoodsApprovalWL1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	 	ArrayList list	=	null;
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
		
	 	try{
	 		list	=	dao.searchGoodsApprovalWL(fromDate,toDate);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	 	request.setAttribute("detailsList", list);
	 	request.setAttribute("fromDate", fromDate);
		request.setAttribute("toDate", toDate);
		return mapping.findForward("success");
 	}	
 	
 	public ActionForward searchGoodsApprovalWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		Integer storeId = null;
		HttpSession userSession			=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		if(user!=null && !user.equals("") && user.getMasterStoreTbl()!=null){
			storeId = user.getMasterStoreTbl().getStoreId();
		}else{
			storeId = 0;
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		Collection<GoodsReceiveHeaderTbl> list	=	new ArrayList<GoodsReceiveHeaderTbl>();

		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		String vendorFilter = "";
		String genByfilter = "";
		String grnFilter="";
		String poFilter="";
		for(int i=0;i<param.iColumns;i++){
			
			if(request.getParameter("sSearch_"+i) != null && !"".equalsIgnoreCase(request.getParameter("sSearch_"+i))){
				String filterSearch = request.getParameter("sSearch_"+i);
				filterSearch = filterSearch.replace("^(", "");
				filterSearch =  filterSearch.replace(")$", "");
				filterSearch = filterSearch.replace("|", "@");
				
				if(i==0){
					grnFilter=filterSearch;
				}
				if(i==1){
					poFilter=filterSearch;
				}
				
				if(i==2){
					vendorFilter = "@"+filterSearch;
				}
				if(i==7 || i==6 || i== 5 || i==4){
					genByfilter =  vendorFilter+"@"+filterSearch;
				}
				
				if(grnFilter=="" && poFilter == "" && vendorFilter!="" &&genByfilter !=""){
					param.iSortColumnIndex=9;
					param.sSearch = genByfilter;
				}
				if(!"".equalsIgnoreCase(param.sSearch)){
					 if( param.sSearch.contains("PUR") && !(i==2 || i==7)){
						 param.sSearch = "@"+filterSearch; 
						 break;
					 }					  
					 
				}else{
					param.sSearch = "@"+filterSearch;
				}
				
			}
			
		}
		

		EntityWithPageCount ep	=	dao.searchGoodsApprovalWL(fromDate, toDate, pageNo,storeId,
				param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			JsonArray row 		=	null;
			if(list!=null && list.size()>0){
				for(GoodsReceiveHeaderTbl l : list) {
					row 		= 	new JsonArray();
					if(l.getMaterialDocumentId()!=null && !l.getMaterialDocumentId().equals("")){
						row.add(new JsonPrimitive(l.getMaterialDocumentId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getDocumentId()!=null && !l.getDocumentId().equals("")){
						row.add(new JsonPrimitive(l.getDocumentId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getVendorDesc()!=null && !l.getVendorDesc().equals("")){
						row.add(new JsonPrimitive(l.getVendorDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getStoreDesc()!=null && !l.getStoreDesc().equals("")){
						row.add(new JsonPrimitive(l.getStoreDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getChallanNo()!=null && !l.getChallanNo().equals("")){
						row.add(new JsonPrimitive(l.getChallanNo()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getNetAmt()!=null){
						row.add(new JsonPrimitive(l.getNetAmt()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getGeneratedTime()!=null){
						row.add(new JsonPrimitive(sdf.format(l.getGeneratedTime())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getGeneratedBy()!=null && !l.getGeneratedBy().equals("")){
						row.add(new JsonPrimitive(l.getGeneratedBy()));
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
 	//displayGRN
 	 	public ActionForward displayGRN(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
 	  		ArrayList list                      = null;
 	  		ArrayList stokeTypeList             = null; 
 	  		ArrayList movementTypeList          = null;
 	  		ArrayList inventoryVendorList       = null;
 			try {
 				HttpSession sessobj 				=	request.getSession(false);
 				GoodsInventoryReceivedInputVO bean 	=	(GoodsInventoryReceivedInputVO) form;
 				if(request.getParameter("grnId")!=null && !request.getParameter("grnId").equals("")) {
 					String grnId	=	request.getParameter("grnId");
 					String poId		=	request.getParameter("poId");
 					String movementTypeId = "";
 					list 							=	dao.displayGRN(grnId);
 					if(list!=null &&  list.size()>0){
 						sessobj.setAttribute("grnApproval", list);
 					
 						for(int i=0;i<list.size();i++){
 							GoodsInventoryReceivedInputVO p	=	(GoodsInventoryReceivedInputVO)	list.get(i);
 							movementTypeId = p.getMovementTypeId();
 							request.setAttribute("vendId", p.getVendorid());
 							request.setAttribute("challanNo",p.getInvoiceNo());
 							request.setAttribute("remarks",p.getRemarks());
 							request.setAttribute("paymentMode",p.getModeOfPayment());
 							request.setAttribute("resmovementtypeid",p.getMovementTypeId());
 							request.setAttribute("invoiceDate",p.getInvoiceDate());
 							break;
 						}
 					}else{
 						 request.setAttribute("mess","No Records Found");
 					}
 					request.setAttribute("transactionitemApproval", "Goods Receive");
 					/*if(poId != null && poId.length()==0 && Integer.parseInt(poId)==0) {
 						sessobj.setAttribute("transactionspecification","Goods Receive others");
 					}else {
 						sessobj.setAttribute("transactionspecification","Goods Receive");
 					}*/
 					sessobj.setAttribute("transactionspecification","Goods Receive");
 					sessobj.setAttribute("refdoctype", "Purchase Order");
 					request.setAttribute("resmovementtypeid",movementTypeId);
 					sessobj.setAttribute("invoiceno",poId);
 					request.setAttribute("grnNo",grnId);
 					request.setAttribute("gdrv", "Goods Approval");
 				}
 				stokeTypeList		=		dao.getStokeTypeList();
 				if(stokeTypeList!=null && stokeTypeList.size()>0){
 					sessobj.setAttribute("StockTypeList", stokeTypeList);
 				}
 				movementTypeList      =	dao.getmovementTypeList(bean.getTransaction());
 				if(movementTypeList!=null && movementTypeList.size()>0){
 					sessobj.setAttribute("MovementTypeList", movementTypeList);
 				}
 				inventoryVendorList	=	dao.getVendorList();
 				if(inventoryVendorList!=null && inventoryVendorList.size()>0){
 					sessobj.setAttribute("InventoryVendorList", inventoryVendorList);
 				}
 		} catch (Exception e) {
 			util.printStackTraceMessage(e);
 			log.error(e);
 		}
 		
 			return mapping.findForward("success");
 		}
 	 	
public ActionForward saveGoodsReceiveApprove(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception {
	 	  	
	 		String rectId		=	"";
	 		String EmpCode      =   "";
	 		try {
	 			TokenProcessor tp		=	TokenProcessor.getInstance();
	 			if(tp.isTokenValid(request,true)) {
	 				GoodsInventoryReceivedInputVO bean  	=	(GoodsInventoryReceivedInputVO) form;
	 				HttpSession session		=	request.getSession(false);
	 				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
	 				String genBy				=	user.getUserName()+"-";
	 				if(user.getEmpDetailsTbl()!=null ){
	 					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
	 				}
	 				if(user!=null){
	 				 EmpCode=user.getEmpDetailsTbl().getEmpCode();
	 			    }
	 				Date date											=	new Date(System.currentTimeMillis());  
	 				/** -------------- saving Goods Header Table----------------- */
	 				MasterMovementTypeTbl  mmt                          =   null;
	 				MasterStockTypeTbl mst                              =   null; 
	 				MsMatServiceHeaderSpTbl mmsh                	 	=   null;
	 				MasterMaterialGroupSpTbl msmg                  		=   null;
	 				MasterLocationTbl   mlt                             =   null;
	 				MasterUomTbl      mut                               =   null;
	 				MasterVendorTbl   mvt                               =   null;
	 				MasterValuationClassTbl mct                         =   null;
	 				String	grnId	=	"";
	 				GoodsReceiveHeaderTbl    goodsHeader                =	new GoodsReceiveHeaderTbl();
	 				
	 				if(bean.getMaterialdocid()!=null &  !bean.getMaterialdocid().toString().equals("")){
	 					grnId	=	bean.getMaterialdocid();
	 					goodsHeader.setMaterialDocumentId(grnId);
	 				}
	 				if(bean.getPoid()!=null && !bean.getPoid().equalsIgnoreCase("")){
	 					goodsHeader.setDocumentId(bean.getPoid());
	 				}else{
	 					goodsHeader.setDocumentId("0");
	 				}
	 				goodsHeader.setTransactionId("PO");
	 				goodsHeader.setDocumentDate(date);
	 				goodsHeader.setPostingDate(date);
	 				GoodsReceiveHeaderTbl grht=	(GoodsReceiveHeaderTbl)util.getObject("GoodsReceiveHeaderTbl","materialDocumentId", grnId, 0, 0);
	 				if(grht!=null){
	 					goodsHeader.setGeneratedBy(grht.getGeneratedBy());
	 					goodsHeader.setGeneratedDate(grht.getGeneratedDate());
	 					goodsHeader.setGeneratedTime(grht.getGeneratedTime());
	 				}
	 				goodsHeader.setApprovedDate(date);
	 				goodsHeader.setApprovedTime(date);
	 				goodsHeader.setApprovedBy(genBy);
	 				goodsHeader.setApprovalFlag((byte)1);
	 				goodsHeader.setDisApprovalFlag((byte)0);
	 				if(bean.getMovementTypeId()!=null){
	 					mmt          =   new MasterMovementTypeTbl();
	 					mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
	 					goodsHeader.setMasterMovementTypeTbl(mmt);
	 				}else{
	 					goodsHeader.setMasterMovementTypeTbl(mmt);
	 				}
	 				if(request.getParameter("refDocType")!=null && !request.getParameter("refDocType").equalsIgnoreCase("")){
	 					goodsHeader.setRefDocType(request.getParameter("refDocType"));
	 				}
	 				if(request.getParameter("deliveryno")!=null && !request.getParameter("deliveryno").equalsIgnoreCase("")){
	 					goodsHeader.setChallanNo(request.getParameter("deliveryno"));
	 				}
	 				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
	 					goodsHeader.setPaymentMode(request.getParameter("paymentMode"));
	 				}
	 				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
	 					goodsHeader.setRemarks(request.getParameter("remarks").toString());
	 				}
	 				if(request.getParameter("grandTot")!=null && !request.getParameter("grandTot").equalsIgnoreCase("")){
	 					goodsHeader.setGrossAmount(Double.parseDouble(request.getParameter("grandTot").toString()));
	 				}
	 				if(request.getParameter("disTot")!=null && !request.getParameter("disTot").equalsIgnoreCase("")){
	 					goodsHeader.setTotdisAmt(Double.parseDouble(request.getParameter("disTot").toString()));
	 				}
	 				if(request.getParameter("handlingCharges")!=null && !request.getParameter("handlingCharges").equalsIgnoreCase("")){
	 					goodsHeader.setHandlingCharges(Double.parseDouble(request.getParameter("handlingCharges").toString()));
	 				}
	 				if(request.getParameter("sgstTot")!=null && !request.getParameter("sgstTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotalSgstAmt(Double.parseDouble(request.getParameter("sgstTot").toString()));
	  				}else{
	  					goodsHeader.setTotalSgstAmt(0.00);
	  				}
	  				if(request.getParameter("cgstTot")!=null && !request.getParameter("cgstTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotalCgstAmt(Double.parseDouble(request.getParameter("cgstTot").toString()));
	  				}else{
	  					goodsHeader.setTotalCgstAmt(0.00);
	  				}
	  				if(request.getParameter("igstTot")!=null && !request.getParameter("igstTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotalIgstAmt(Double.parseDouble(request.getParameter("igstTot").toString()));
	  				}else{
	  					goodsHeader.setTotalIgstAmt(0.00);
	  				}
	 				if(request.getParameter("others")!=null && !request.getParameter("others").equalsIgnoreCase("")){
	 					goodsHeader.setFreight(Double.parseDouble(request.getParameter("others").toString()));
	 				}
	 				if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equalsIgnoreCase("")){
	 					goodsHeader.setNetAmt(Double.parseDouble(request.getParameter("totAmt").toString()));
	 				}
	 				if(request.getParameter("grnTotalPrice")!=null && !request.getParameter("grnTotalPrice").equalsIgnoreCase("")){
	 					goodsHeader.setGrnGrossAmount(Double.parseDouble(request.getParameter("grnTotalPrice").toString()));
	 				}
	 				if(request.getParameter("invoiceDate")!=null && !request.getParameter("invoiceDate").equalsIgnoreCase("")){
	  					goodsHeader.setInvoiceDate(util. convertStringToDateFormat(request.getParameter("invoiceDate")));
	  				}
	 				MasterVendorTbl	vendorObj	=	null;
	 				if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equals("")){
	 					vendorObj	=	(MasterVendorTbl)util.getObject("MasterVendorTbl", "vendorId", request.getParameter("recvendorid").toString(), 0,0);
	 					goodsHeader.setMasterVendorTbl(vendorObj);
	 				}
	 				goodsHeader.setInvoiceStatus((byte) 0);
	 				goodsHeader.setIpAddress(Utility.getClientIpAddress(request));
	 				boolean updateFlag	=	util.update(goodsHeader);
	 				if(updateFlag){
	 					ArrayList<GoodsInventoryReceivedInputVO> goodsItemList		=	null;
	 					if (session.getAttribute("grnApproval") != null) {
	 						goodsItemList 								=	(ArrayList<GoodsInventoryReceivedInputVO>) session.getAttribute("grnApproval");
	 					}
	 					if(goodsItemList!=null && goodsItemList.size()>0){
	 						GoodsReceiveItemTbl    goodsItem           =   null;
	 						Iterator<GoodsInventoryReceivedInputVO> it =	goodsItemList.iterator();
	 						while(it.hasNext()){
	 							MasterStoreTbl    mstt           =   null;
	 							GoodsInventoryReceivedInputVO viVO1 	=	(GoodsInventoryReceivedInputVO) it.next();
	 							if (request.getParameter("lineNo" + viVO1.getLineId())	!= null && request.getParameter("lineNo" + viVO1.getLineId()).equals("on")){
	 								double totalQty	=	0.00;
	 								double freeQty	=	0.00;
	 								int pack		=	0;
	 								Integer stid	=	0;
	 								Integer	totQtyWithFreeQty	=	0;
	 								MasterGstTaxTbl sgtt= null;
									MasterGstTaxTbl cgtt= null;
									MasterGstTaxTbl igtt= null;
	 								goodsItem		=	new GoodsReceiveItemTbl();
	 								goodsItem.setGoodsReceiveHeaderTbl(goodsHeader);
	 								goodsItem.setLineItemNo((int)viVO1.getLineId());
	 								if(request.getParameter("qtyUoE" + viVO1.getLineId())!=null && !request.getParameter("qtyUoE" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 									goodsItem.setQtyUEntrySkuDeliver(Double.parseDouble(request.getParameter("qtyUoE" + viVO1.getLineId())));
	 								}
	 								Double totQtyDel	=	0.0;
	 								if(request.getParameter("qtyDelivered" + viVO1.getLineId())!=null && !request.getParameter("qtyDelivered" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 							 		totQtyDel=Double.parseDouble(request.getParameter("qtyDelivered" + viVO1.getLineId()));
	 							 		goodsItem.setPoQuantity(totQtyDel);
	 							 	}else{
	 							 		goodsItem.setPoQuantity(totQtyDel);
	 							 	}
	 							 	if(request.getParameter("pack" + viVO1.getLineId())!=null && !request.getParameter("pack" +viVO1.getLineId()).equalsIgnoreCase("") ){
	 							 		pack	=	Integer.parseInt(request.getParameter("pack" + viVO1.getLineId()));
	 									goodsItem.setPack(pack);									
	 								}
	 							 	if(request.getParameter("rate" + viVO1.getLineId())!=null && !request.getParameter("rate" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 									goodsItem.setSaleRate(Double.parseDouble(request.getParameter("rate" + viVO1.getLineId())));
	 								}else{
	 									goodsItem.setSaleRate(0.00);
	 								}
	 								if(request.getParameter("poAmount" + viVO1.getLineId())!=null && !request.getParameter("poAmount" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 									goodsItem.setPoAmount(Double.parseDouble(request.getParameter("poAmount" + viVO1.getLineId())));
	 								}
	 								if(request.getParameter("purcRate" + viVO1.getLineId())!=null && !request.getParameter("purcRate" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 									goodsItem.setPurcRate(Double.parseDouble(request.getParameter("purcRate" + viVO1.getLineId())));
	 								}
	 								if(request.getParameter("totQtyWithFreeQty" + viVO1.getLineId())!=null && !request.getParameter("totQtyWithFreeQty" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 									totQtyWithFreeQty	=	Integer.parseInt(request.getParameter("totQtyWithFreeQty" + viVO1.getLineId()).toString());
	 									goodsItem.setTotQtyReceived(Double.parseDouble(request.getParameter("totQtyWithFreeQty" + viVO1.getLineId())));
	 								}
	 								if(request.getParameter("qtyreceived" + viVO1.getLineId())!=null && !request.getParameter("qtyreceived" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			double	qty			=	Double.parseDouble(request.getParameter("qtyreceived" + viVO1.getLineId()));
	 						 			//with out free quantity is acctualQty
	 						 			goodsItem.setAcctualQty(qty);
	 						 			if(request.getParameter("freeQuantity" + viVO1.getLineId())!=null && !request.getParameter("freeQuantity" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + viVO1.getLineId()));
	 						 			}
	 						 			//Free qty
	 						 			goodsItem.setFreeQuantity(freeQty);
	 						 			totalQty	=	qty+freeQty;
	 						 			//Total qty with free qunatity 
	 						 			if(pack>0){
	 						 				goodsItem.setQtyReceived(totalQty*pack);
	 						 			}else{
	 						 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
	 						 			}
	 						 		}else{
	 						 			double	qty			=	0.00;
	 						 			goodsItem.setAcctualQty(qty);
	 						 			if(request.getParameter("freeQuantity" + viVO1.getLineId())!=null && !request.getParameter("freeQuantity" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + viVO1.getLineId()));
	 						 			}
	 						 			goodsItem.setFreeQuantity(freeQty);
	 						 			totalQty	=	qty+freeQty;
	 						 			//Total qty with free qunatity 
	 						 			if(pack>0){
	 						 				goodsItem.setQtyReceived(totalQty*pack);
	 						 			}else{
	 						 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
	 						 			}
	 						 		}
	 						 		if(request.getParameter("stockid" + viVO1.getLineId())!=null && !request.getParameter("stockid" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			stid	=	Integer.parseInt(request.getParameter("stockid" + viVO1.getLineId()));
	 						 			mst 	=   new MasterStockTypeTbl();
	 						 			mst.setStockTypeId(stid);
	 						 			goodsItem.setMasterStockTypeTbl(mst);
	 						 		}else{
	 						 			goodsItem.setMasterStockTypeTbl(mst);
	 						 		}
	 						 		if(request.getParameter("batchNo" + viVO1.getLineId())!=null && !request.getParameter("batchNo" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			goodsItem.setBatchNo(request.getParameter("batchNo" + viVO1.getLineId()));
	 						 		}
	 						 		if(request.getParameter("mrp" + viVO1.getLineId())!=null && !request.getParameter("mrp" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			goodsItem.setMrp(Double.parseDouble(request.getParameter("mrp" + viVO1.getLineId())));
	 						 		}
	 						 		goodsItem.setAmount(goodsItem.getMrp());
	 						 		if(request.getParameter("expirydate" + viVO1.getLineId())!=null && !request.getParameter("expirydate" + viVO1.getLineId()).equalsIgnoreCase("")){
	 									goodsItem.setExpiryDate(util. convertStringToDateFormat(request.getParameter("expirydate" + viVO1.getLineId())));
	 								}
	 						 		if(request.getParameter("dicountPercentage" + viVO1.getLineId())!=null && !request.getParameter("dicountPercentage" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			goodsItem.setDiscountPercentage(Double.parseDouble(request.getParameter("dicountPercentage" + viVO1.getLineId())));
	 						 		}
	 						 		if(request.getParameter("discount" + viVO1.getLineId())!=null && !request.getParameter("discount" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			goodsItem.setDiscountAmt(Double.parseDouble(request.getParameter("discount" + viVO1.getLineId())));
	 						 		}
	 						 		if(request.getParameter("vatPercentage" + viVO1.getLineId())!=null && !request.getParameter("vatPercentage" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			goodsItem.setVatPercentage(Double.parseDouble(request.getParameter("vatPercentage" + viVO1.getLineId())));
	 						 		}
	 						 		if(request.getParameter("vatPrice" + viVO1.getLineId())!=null && !request.getParameter("vatPrice" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			goodsItem.setVatPrice(Double.parseDouble(request.getParameter("vatPrice" + viVO1.getLineId())));
	 						 		}
	 						 		
	 						 		if(request.getParameter("serviceTaxPercentage" + viVO1.getLineId())!=null && !request.getParameter("serviceTaxPercentage" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			goodsItem.setServiceTaxPercentage(Double.parseDouble(request.getParameter("serviceTaxPercentage" + viVO1.getLineId())));
	 						 		}
	 						 		if(request.getParameter("serviceTaxAmt" + viVO1.getLineId())!=null && !request.getParameter("serviceTaxAmt" + viVO1.getLineId()).equalsIgnoreCase("") ){
	 						 			goodsItem.setServiceTaxAmt(Double.parseDouble(request.getParameter("serviceTaxAmt" + viVO1.getLineId())));
	 						 		}
	 						 								
	 						 		if(request.getParameter("sgstid"+viVO1.getLineId())!=null && !request.getParameter("sgstid"+viVO1.getLineId()).equals("")){
										 sgtt = new MasterGstTaxTbl();
										sgtt.setGstTaxId(Integer.parseInt(request.getParameter("sgstid"+viVO1.getLineId())));
										goodsItem.setSgstpercentage(sgtt);
									}
						 		
							 		if(request.getParameter("Sgstamount" + viVO1.getLineId())!=null && !request.getParameter("Sgstamount" + viVO1.getLineId()).equalsIgnoreCase("") ){
							 			goodsItem.setSgstamount(Double.parseDouble(request.getParameter("Sgstamount" + viVO1.getLineId())));
							 		}else{
							 			goodsItem.setSgstamount(0.00);
							 		}
							 		
							 		if(request.getParameter("Cgstamount" + viVO1.getLineId())!=null && !request.getParameter("Cgstamount" + viVO1.getLineId()).equalsIgnoreCase("") ){
							 			goodsItem.setCgstamount(Double.parseDouble(request.getParameter("Cgstamount" + viVO1.getLineId())));
							 		}else{
							 			goodsItem.setCgstamount(0.00);
							 		}
							 		if(request.getParameter("cgstid"+viVO1.getLineId())!=null && !request.getParameter("cgstid"+viVO1.getLineId()).equals("")){
								 			cgtt  = new MasterGstTaxTbl();
								 			cgtt.setGstTaxId(Integer.parseInt(request.getParameter("cgstid"+viVO1.getLineId())));
											goodsItem.setCgstpercentage(cgtt);
										}
							 		
							 		if(request.getParameter("igstid"+viVO1.getLineId())!=null && !request.getParameter("igstid"+viVO1.getLineId()).equals("")){
								 			igtt  = new MasterGstTaxTbl();
								 			igtt.setGstTaxId(Integer.parseInt(request.getParameter("igstid"+viVO1.getLineId())));
											goodsItem.setIgstpercentage(igtt);
										}
							 		if(request.getParameter("Igstamount" + viVO1.getLineId())!=null && !request.getParameter("Igstamount" + viVO1.getLineId()).equalsIgnoreCase("") ){
							 			goodsItem.setIgstamount(Double.parseDouble(request.getParameter("Igstamount" + viVO1.getLineId())));
							 		}else{
							 			goodsItem.setIgstamount(0.00);
							 		}
	 						 		if(viVO1.getMaterialId()!=null && !viVO1.getMaterialId().equalsIgnoreCase("") ){
	 						 			mmsh   =   new MsMatServiceHeaderSpTbl();
	 						 			mmsh.setMaterialServiceSpId(viVO1.getMaterialId());
	 						 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
	 						 		}else{
	 						 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
	 						 		}
	 						 		goodsItem.setMaterialServiceDesc(viVO1.getMaterialDesc());
	 						 		if(viVO1.getMaterialGroup()!=null && !viVO1.getMaterialGroup().equalsIgnoreCase("") ){
	 						 			msmg    =   new MasterMaterialGroupSpTbl();
	 						 			msmg.setMaterialGroupSpId(Long.parseLong(viVO1.getMaterialGroup()));
	 						 			goodsItem.setMasterMaterialGroupSpTbl(msmg); 
	 						 		}
	 						 		if(viVO1.getLocationid()!=null && !viVO1.getLocationid().equalsIgnoreCase("") ){
	 						 			mlt    =   new MasterLocationTbl();
	 						 			mlt.setLocationId(Integer.parseInt(viVO1.getLocationid()));
	 						 			goodsItem.setMasterLocationTbl(mlt);
	 						 		}
	 						 		goodsItem.setPoQuantity((Double)(viVO1.getQuantityOrdered()));
	 						 		if(viVO1.getUom()!=null && !viVO1.getUom().equalsIgnoreCase("") ){
	 						 			mut   =   new MasterUomTbl();
	 						 			mut.setUomId(Integer.parseInt(viVO1.getUom()));
	 						 			goodsItem.setMasterUomTbl(mut);
	 						 		}
	 						 		if(viVO1.getStoreid()!=null && !viVO1.getStoreid().equalsIgnoreCase("") ){
	 						 			mstt      =   new MasterStoreTbl();
	 						 			mstt.setStoreId(Integer.parseInt(viVO1.getStoreid()));
	 						 			goodsItem.setMasterStoreTbl(mstt);
	 						 		}
	 						 		if(viVO1.getVendorid()!=null && !viVO1.getVendorid().equalsIgnoreCase("") ){
	 						 			mvt   =   new MasterVendorTbl();
	 						 			mvt.setVendorId(viVO1.getVendorid());
	 						 			goodsItem.setMasterVendorTbl(mvt);
	 						 		}
	 						 		if(viVO1.getValuationClassId()!=null){
	 						 			mct   =   new MasterValuationClassTbl();
	 						 			mct.setValuationClassId(viVO1.getValuationClassId());
	 						 			goodsItem.setMasterValuationClassTbl(mct);
	 						 		}
	 						 		goodsItem.setQtyDeliverd(0.00);
	 						 		goodsItem.setStatus("open");
	 						 		goodsItem.setReturnFlag((byte)0);
	 						 		goodsItem.setReturnQty(0.00);
	 						 		goodsItem.setDateOfProduction(util.convertStringToDateFormat(request.getParameter("dateofpro" + viVO1.getLineId())));
	 						 		util.update(goodsItem);

	 						 		//here receiving qty may be less than po qty
	 						 		if(goodsItem.getAcctualQty()!=null && (goodsItem.getAcctualQty()<= totQtyDel)){
	 						 			dao.updatePurchaseOrderFlag(viVO1.getLineId(),bean.getPoid());
	 						 		}
	 						 		/*** goods Items saving completed ******/
	 								ArrayList<PurchaseOrderItemTbl> list1	=   null;
	 								ArrayList<MasterMaterialStoreTbl> list2 =   null;
	 								ArrayList<MsMatServiceHeaderSpTbl> list3=   null;
	 								list1		=	dao.getPurchaseOrderItem(viVO1.getPoid(), viVO1.getLineId()); 
	 								if(list1!=null && list1.size()>=0){
	 									int itemcatno 					=	0;		
	 							 		String matserviceid             =   "";
	 									String price_control 			=	"";
	 									double mov_price 				=	0;
	 									int  std_price 					= 	0 ;
	 									int  act_price 					=	0;
	 									int unres 						=	0;
	 									int qly 						=	0;
	 									int con_unres 					= 	0;
	 									int con_qly 					= 	0;
	 									int totqty 						=	0;
	 									double totprice 				=	0;
	 									double matprice					=	0;
	 									Iterator<PurchaseOrderItemTbl> it1     =	list1.iterator();
	 									while(it1.hasNext()){
	 										PurchaseOrderItemTbl pu    = (PurchaseOrderItemTbl) it1.next();
	 										if(pu.getMasterItemCategoryTbl()!=null){
	 											itemcatno     =	pu.getMasterItemCategoryTbl().getItemCategoryId();
	 										}
	 										matserviceid      = pu.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
	 										if(pu.getPrice()!=null){
	 											matprice          =	pu.getPrice();
	 										}
	 									}
	 									list2				 = dao.getMaterialStore(matserviceid, viVO1.getLocationid(), viVO1.getStoreid());
	 									if(list2!=null && list2.size()>0){
	 										Iterator<MasterMaterialStoreTbl> it2   = list2.iterator();
	 										while(it2.hasNext()){
	 											MasterMaterialStoreTbl mms   = (MasterMaterialStoreTbl) it2.next();
	 											if(mms.getTotalStock()!=null){
	 												totqty 				   =  mms.getTotalStock() ;
	 											}	
	 											if(mms.getStoreStockInUnrestricted()!=null){
	 												unres 				   =  mms.getStoreStockInUnrestricted();
	 											}
	 											if(mms.getStoreStockInQuality()!=null){
	 												qly 				   =  mms.getStoreStockInQuality();
	 											}	
	 											if(mms.getStoreStockInConsignmentUnrestricted()!=null){
	 												con_unres 			   =  mms.getStoreStockInConsignmentUnrestricted();
	 											}	
	 											if(mms.getStoreStockInConsignmentQuality()!=null){
	 												con_qly 			   =  mms.getStoreStockInConsignmentQuality();
	 											}	
	 										}
	 										list2.clear();
	 									}	
	 									list3    = dao.getMasterMaterialServiceHeader(matserviceid);
	 									if(list3!=null && list3.size()>0){
	 										Iterator<MsMatServiceHeaderSpTbl> i4      =	list3.iterator();
	 										while(i4.hasNext()){
	 											MsMatServiceHeaderSpTbl mmsht=(MsMatServiceHeaderSpTbl)i4.next();
	 											if(mmsht.getPriceControl()!=null && mmsht.getPriceControl().equalsIgnoreCase("")){
	 												price_control 			=  mmsht.getPriceControl(); 
	 											}
	 											if(mmsht.getMovingPrice()!=null && !mmsht.getMovingPrice().equals("")){
	 												mov_price               =  mmsht.getMovingPrice();
	 											}
	 										}
	 										list3.clear();
	 									}
	 									if (price_control.equalsIgnoreCase("Moving Average Price")|| price_control.equalsIgnoreCase("price_control")) {
	 										act_price 				=	(int) mov_price;
	 									} else {
	 										act_price 				=	std_price;
	 									}
	 									if (itemcatno == 1001) {
	 										if (stid == 1001) {
	 												con_unres += totalQty;
	 										} else {
	 												con_qly += totalQty;
	 										}
	 									} else {
	 										if (stid == 1001) {
	 											unres += totalQty;
	 										} else {
	 											qly += totalQty;
	 										}
	 									}
	 									totqty 							=	totqty + (int)totalQty;
	 									totprice 						=	(act_price * (unres + qly));
	 									double valuenew					=	0;
	 									double pricenew					=	0;
	 					 				valuenew						=	totprice+(matprice*totalQty)	;
	 									pricenew						=	 valuenew;
	 									if(totalQty>0){
	 										pricenew					=	(valuenew/totalQty);
	 									}
	 									totprice						=	(pricenew * (unres + qly));
	 									dao.getUpdateMasterMaterialStore(totqty,unres,qly,con_unres,con_qly,totprice,matserviceid,viVO1.getStoreid());
	 									dao.getUpdateMasterMaterialGeneral(unres,qly,con_unres,con_qly,totprice,matserviceid,viVO1.getLocationid());
	 									String	batchNo	=	"";	
	 									if(request.getParameter("batchNo" + viVO1.getLineId())!=null && !request.getParameter("batchNo" + viVO1.getLineId()).equals("")){
	 										batchNo			=	request.getParameter("batchNo" + viVO1.getLineId());	
	 									}
	 									String finalexpDate =	"";
	 									if(request.getParameter("expirydate"+viVO1.getLineId())!=null && !request.getParameter("expirydate"+ viVO1.getLineId()).equals("")){
	 										String expdate = request.getParameter("expirydate"+ viVO1.getLineId());
	 										SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
	 										SimpleDateFormat sdf2   = new SimpleDateFormat("dd/MM/yyyy");
	 										Date   expDate          = sdf2.parse(expdate);
	 									    finalexpDate            = sdf1.format(expDate);									         										          
	 									}
	 									InventoryBatchTbl inventory 		=	null;
	 									InventoryBatchTbl inventorybatch	=	null;
	 									inventorybatch = dao.isRecordInventoryBatch(goodsItem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),batchNo,goodsItem.getMasterLocationTbl().getLocationId().toString(),goodsItem.getMasterStoreTbl().getStoreId().toString(),finalexpDate);
	 								    if(inventorybatch!=null){
	 								    	if(inventorybatch.getMaterialDocumentId()!=null && inventorybatch.getMaterialDocumentId()!=""){
	 								    		inventorybatch.setQuantity(totQtyWithFreeQty+inventorybatch.getQuantity());
	 									 		util.update(inventorybatch);
	 										  }
	 								    }else{
	 								    	inventory          =   new InventoryBatchTbl();
	 										inventory.setMaterialDocumentId(grnId);
	 										inventory.setMsMatServiceHeaderSpTbl(mmsh);
	 										if(mstt!=null){
	 											inventory.setMasterStoreTbl(mstt);
	 										}else{
	 											if(viVO1.getStoreid()!=null && !viVO1.getStoreid().equalsIgnoreCase("") ){
	 									 			mstt      =   new MasterStoreTbl();
	 									 			mstt.setStoreId(Integer.parseInt(viVO1.getStoreid()));
	 									 			inventory.setMasterStoreTbl(mstt);
	 									 		}else{
	 									 			inventory.setMasterStoreTbl(mstt);
	 									 		}
	 										}
	 										inventory.setMasterUomTbl(mut);
	 										inventory.setMasterLocationTbl(mlt);
	 										inventory.setBatchNo(batchNo);
	 										inventory.setExpDate(goodsItem.getExpiryDate());
	 										inventory.setQuantity(totQtyWithFreeQty);
	 										inventory.setMrp(goodsItem.getMrp());
	 										if(goodsItem.getVatPrice()!=null && goodsItem.getVatPrice()>0){
	 											inventory.setVatPrice(goodsItem.getVatPrice());
	 										}else{
	 											inventory.setVatPrice(0.00);
	 										}
	 										inventory.setProductionDate(goodsItem.getDateOfProduction());
	 										inventory.setIssueQuantity(0);
	 										inventory.setGeneratedDate(date);
	 										Calendar cal = Calendar.getInstance();
	 										inventory.setGeneratedTime(cal.getTime());
	 										inventory.setGeneratedBy(genBy);
	 										inventory.setIsSale((byte)0);
	 										util.save(inventory);
	 										
	 									}
	 								}      
	 							}
	 						}// End of while loop
	 					}// End of goods Item List
	 					 request.setAttribute("mess","Successfully Approved with Material Documentid: " + grnId);
	 	 				 rectId	=	dao.printForGoodsReceiveWithPR(grnId,request,EmpCode);
	 	 				 
	 	 				 request.setAttribute("grnreceiptId", rectId);
	 	 				 session.setAttribute("grnApproval", null);
	 	 				 session.setAttribute("transactionitem", null);
	 	 				 session.setAttribute("transactionspecification",null);
	 	 				 session.setAttribute("refdoctype", null);
	 	 				 session.setAttribute("StockTypeList",null);
	 	 				 session.setAttribute("invoiceno",null);
	 	 				 session.setAttribute("MovementTypeList", null);
	 				}
	 				
	 			}else{
	 				request.setAttribute("status","resubmit");
	 				return mapping.findForward("reSubmit");
	 			}		
	 		} catch (Exception e) {
	 			util.printStackTraceMessage(e);
	 			log.error(e);
	 		}
	 	  return mapping.findForward("grnApproval");	
	   	}//End of Grn Approva	
  	
  	//Start of Grn Disapproval
  	public ActionForward saveGoodsReceiveDisApprove(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception {
 		try {
 			TokenProcessor tp		=	TokenProcessor.getInstance();
 			if(tp.isTokenValid(request,true)) {
 				GoodsInventoryReceivedInputVO bean  	=	(GoodsInventoryReceivedInputVO) form;
 				HttpSession session		=	request.getSession(false);
 				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
 				String genBy				=	user.getUserName()+"-";
 				if(user.getEmpDetailsTbl()!=null ){
 					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
 				}
 				Date date											=	new Date(System.currentTimeMillis());  
 				String	grnId	=	"";
 				if(bean.getMaterialdocid()!=null &  !bean.getMaterialdocid().toString().equals("")){
 					grnId	=	bean.getMaterialdocid();
 				}
 				GoodsReceiveHeaderTbl grht=	(GoodsReceiveHeaderTbl)util.getObject("GoodsReceiveHeaderTbl","materialDocumentId", grnId, 0, 0);
 				if(grht!=null){
 					grht.setApprovedBy(genBy);
 					grht.setApprovedDate(date);
 					grht.setApprovedTime(date);
 					grht.setDisApprovedDate(date);
 					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
 						grht.setRemarks(request.getParameter("remarks").toString());
 					}
 					grht.setApprovalFlag((byte)0);
 					grht.setDisApprovalFlag((byte)1);
 					util.update(grht);
 				}
 				 request.setAttribute("mess","Successfully DisApproved with Material Documentid: " + grnId);
 				 session.setAttribute("grnApproval", null);
 				 session.setAttribute("transactionitem", null);
 				 session.setAttribute("transactionspecification",null);
 				 session.setAttribute("refdoctype", null);
 				 session.setAttribute("StockTypeList",null);
 				 session.setAttribute("invoiceno",null);
 				 session.setAttribute("MovementTypeList", null);
 			}else{
 				request.setAttribute("status","resubmit");
 				return mapping.findForward("reSubmit");
 			}		
 		} catch (Exception e) {
 			util.printStackTraceMessage(e);
 			log.error(e);
 		}
 	  return mapping.findForward("grnApproval");	
   	}
  	//End of grn dsiapproval
	public ActionForward downloadSampleExcelTemplate(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
	        XSSFSheet sheet = workbook.createSheet("GoodsReceive");
	        Row headerRow = sheet.createRow(0);
	        
	        CellStyle headerStyle = workbook.createCellStyle();
	        headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
	        headerStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	        headerStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	        headerStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
	        headerStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	        headerStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
	        headerStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
	        
	        Font headerFont = workbook.createFont();
	        headerFont.setFontHeightInPoints((short) 12);
	        headerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	        headerStyle.setFont(headerFont);
	        
	        int i=0;
	        for (String header : NeuraConstants.grnOtherColumnnHeaders) {
	        	Cell headerCell = headerRow.createCell(i);
	            headerCell.setCellValue(header);
	            headerCell.setCellStyle(headerStyle);
	        	i++;
			}
	        
	        //Setting Auto Column Width
	        for (int j = 0; j < NeuraConstants.grnOtherColumnnHeaders.size(); j++) {
	            sheet.autoSizeColumn(j);
	            sheet.setColumnWidth(j,sheet.getColumnWidth(j)*17/10);
	        }
	        
			response.setHeader("Content-Disposition", "attachment; filename=GRN_others_excel_template.xls");
	        ServletOutputStream out = response.getOutputStream();
	        workbook.write(out);
	        out.flush();
	        out.close();
		} catch (Exception e) {
			log.error(e);
			util.printStackTraceMessage(e);
		}
		if(!response.isCommitted()){
	    	return mapping.findForward("success");
	    } else {
	    	return null;
	    }
    }
  
	public ActionForward saveGROthersExcelData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
  		HttpSession session = null;
  		String statusMessage = "Excel Uploaded Successfully";
  		String dataStatus  = "";
  		try{
  			GoodsInventoryReceivedInputVO bean 		=	 (GoodsInventoryReceivedInputVO) form;
  			TokenProcessor tp		=	TokenProcessor.getInstance();
  			if(tp.isTokenValid(request,true)) {
  				session					=	request.getSession(false);
  				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
  				Integer loginUserStoreId = 0;
  				if(user.getMasterStoreTbl()!=null && user.getMasterStoreTbl().getStoreId()!=null) {
  					loginUserStoreId = user.getMasterStoreTbl().getStoreId();
  				}
  				String genBy				=	user.getUserName()+"-";
  				if(user.getEmpDetailsTbl()!=null ){
  					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
  				}
  				MasterLocationTbl loc = new MasterLocationTbl();
  				Integer locId=0;
  				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
  					locId  = user.getMasterLocationTbl().getLocationId();
  				}
  				MasterMovementTypeTbl mmt = null;
  				MasterVendorTbl vendorObj = null;
  				Date resultdate 	=	new Date(System.currentTimeMillis());
  				SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
  				FileOutputStream outputStream= null;
  				FileInputStream fis = null;
  				boolean flag = false;
  				Boolean isAllRowsValid = true;
  				Map<String, Integer> requiredHeaders = new HashMap<>();
  				synchronized (this) {
  					try{
  						Map<String, String> dataRowMap = new HashMap<String, String>();
  						if(bean!=null && bean.getFile()!=null && !bean.getFile().equals("")){
  							FormFile myFile = bean.getFile();
  							String fileName = myFile.getFileName();
  							String filePath = request.getSession().getServletContext().getRealPath("/") + "Upload";
  							File folder = new File(filePath);
  							if (!folder.exists()) {
  								folder.mkdir();
							}
  							File newFile = new File(filePath, fileName);
  							outputStream = new FileOutputStream(newFile);
  							outputStream.write(myFile.getFileData());
  							if(myFile != null && !myFile.getFileName().equals("")) {
  								File file = new File(filePath+"/"+fileName);
  							    fis = new FileInputStream(file);
  							    XSSFWorkbook wb = new XSSFWorkbook(fis);   
  							    XSSFSheet sheet = wb.getSheetAt(0);
  							    //List<String> columns = new ArrayList<String>();
	  							for (Cell cell : sheet.getRow(0)) {
	  								//columns.add(cell.getStringCellValue().toUpperCase());
	  						        requiredHeaders.put(cell.getStringCellValue().toUpperCase().trim(), cell.getColumnIndex());
	  						    }
	  							for (String column : NeuraConstants.grnOtherColumnnHeaders) {
									if(!requiredHeaders.containsKey(column)){
										statusMessage = "Please upload a Valid excel with following columns "+NeuraConstants.grnOtherColumnnHeaders.toString()+"";
										break;
									}else{
										flag = true;
									}
								}
	  							if(flag){
	  								String materilaId = null;
	  								Double qtyReceived = null;
	  								Double freeQty = 0.0;
	  								Double pack = 0.0;
	  								Double purchaseRate = 0.0;
	  								Double purchasePrice = 0.0;
	  								Double mrp = 0.0;
	  								Double saleRate = 0.0;
	  								String batchNo = null;
	  								String expDate = null;
	  								String dateOfProduction = null;
	  								Double discountPer = 0.0;
	  								Double discountAmt = 0.0;
	  								Double cgstPer = 0.0;
	  								Double sgstPer = 0.0;
	  								Double igstPer = 0.0;
	  								Integer taxId = 0;
	  								Double cgstAmt = 0.0;
	  								Double sgstAmt = 0.0;
	  								Double igstAmt = 0.0;
	  								Double totalDiscount = 0.0;
	  								Double totalCgstAmt = 0.0;
	  								Double totalSgstAmt = 0.0;
	  								Double totalIgstAmt = 0.0;
	  								Double grossAmt = 0.0;
	  								DataFormatter formatter = new DataFormatter();
	  								GoodsReceiveHeaderTbl goodsHeader = new GoodsReceiveHeaderTbl();
	  								List<GoodsReceiveItemTbl> goodsItems = new ArrayList<GoodsReceiveItemTbl>();
	  								if(request.getParameter("deliveryno")!=null && !request.getParameter("deliveryno").equalsIgnoreCase("")){
	  									goodsHeader.setChallanNo(request.getParameter("deliveryno"));
	  								}
	  								goodsHeader.setDocumentId("0");
	  								Date date = new Date(System.currentTimeMillis());
	  								int year = Calendar.getInstance().get(Calendar.YEAR);
	  								goodsHeader.setDocumentDate(date);
	  								goodsHeader.setPostingDate(date);
	  								goodsHeader.setGeneratedDate(date);
	  								goodsHeader.setGeneratedTime(date);
	  								goodsHeader.setGeneratedBy(genBy);
	  								goodsHeader.setInvoiceStatus((byte)0);
	  								if(locId!=null && locId!=0){
	  									loc.setLocationId(locId);
	  								}
	  								goodsHeader.setIpAddress(Utility.getClientIpAddress(request));
	  								if(bean.getMovementTypeId()!=null){
	  									mmt = new MasterMovementTypeTbl();
	  									mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
	  								}
	  								goodsHeader.setMasterMovementTypeTbl(mmt);
	  								
	  								goodsHeader.setTransactionId("ExcelUpload");
	  				  				goodsHeader.setApprovalFlag((byte)0);
	  								goodsHeader.setDisApprovalFlag((byte)0);

	  								if(request.getParameter("refDocType")!=null && !request.getParameter("refDocType").equalsIgnoreCase("")){
	  									goodsHeader.setRefDocType(request.getParameter("refDocType"));
	  								}
	  				  				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
	  				  					goodsHeader.setPaymentMode(request.getParameter("paymentMode"));
	  				  				}
	  				  				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
	  				  					goodsHeader.setRemarks(request.getParameter("remarks").toString());
	  				  				}
	  				  				
	  								if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equals("")){
	  									vendorObj = new MasterVendorTbl();
	  									vendorObj.setVendorId(request.getParameter("recvendorid"));
	  								}
	  								goodsHeader.setMasterVendorTbl(vendorObj);
	  								
	  								MasterLocationTbl location = null;
	  								if(request.getParameter("locationIdForExcel")!=null && !request.getParameter("locationIdForExcel").equals("")){
	  									location = new MasterLocationTbl();
	  									location.setLocationId(Integer.parseInt(request.getParameter("locationIdForExcel")));
	  								}
	  								
	  								MasterStoreTbl store = null;
	  								if(request.getParameter("storeIdForExcel")!=null && !request.getParameter("storeIdForExcel").equals("")){
	  									store = new MasterStoreTbl();
	  									store.setStoreId(Integer.parseInt(request.getParameter("storeIdForExcel")));
	  								}
	  				  				goodsHeader.setInvoiceStatus((byte) 0);
	  				  				
	  								GoodsReceiveItemTbl goodsItem = null;
	  								MsMatServiceHeaderSpTbl material = null;
	  								
	  								MasterUomTbl uom = null;
	  								MasterStockTypeTbl stockType = new MasterStockTypeTbl();
	  								MasterGstTaxTbl cgst = null;
	  								MasterGstTaxTbl sgst = null;
	  								MasterGstTaxTbl igst = null;
	  								stockType.setStockTypeId(1001);
	  								 Pattern regex = Pattern.compile("[$&+,:;=\\\\?@#|/'<>.^*()%!-]");

	  								for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
	   							    	XSSFRow row = sheet.getRow(rowIndex);
	   							    	goodsItem = new GoodsReceiveItemTbl();
	   							    	pack = 1.0;
	   							    	discountPer=0.0;
	   							    	discountAmt=0.0;
	   							    	cgstPer = 0.0;
	   							    	sgstPer = 0.0;
	   							    	igstPer = 0.0;
	   							    	cgstAmt = 0.0;
	   							    	sgstAmt = 0.0;
		  								igstAmt = 0.0;
	   							    	
	   							    	if (row != null && !row.equals("")) {
	   							    		goodsItem.setQtyDeliverd(0.00);
	   								 		goodsItem.setStatus("open");
	   								 		goodsItem.setReturnFlag((byte)0);
	   								 		goodsItem.setReturnQty(0.00);
	   								 		goodsItem.setMasterVendorTbl(vendorObj);
	   								 		goodsItem.setMasterStockTypeTbl(stockType);
	   								 		goodsItem.setLineItemNo(rowIndex);
	   								 		goodsItem.setIsDeleted((byte)0);
	   								 		goodsItem.setIsApproved((byte)0);
	   								 		goodsItem.setIsDisApproved((byte)0);
	   								 		//MaterialId
	   								 		if(row.getCell(requiredHeaders.get(NeuraConstants.MATERIAL_ID))!=null){
		   								 		materilaId = row.getCell(requiredHeaders.get(NeuraConstants.MATERIAL_ID)).getStringCellValue();
		   							    		if(materilaId!=null){
		   							    			material = (MsMatServiceHeaderSpTbl) util.getObjectWithTwoConditions("MsMatServiceHeaderSpTbl", "materialServiceSpId", materilaId, "deleteFlag", "0");
		   							    			if(material!=null){
		   							    				goodsItem.setMsMatServiceHeaderSpTbl(material);
		   							    				goodsItem.setMaterialServiceDesc(material.getMaterialDesc()!=null ? material.getMaterialDesc() : null);
		   							    				goodsItem.setMasterMaterialGroupSpTbl(material.getMasterMaterialGroupSpTbl()!=null ? material.getMasterMaterialGroupSpTbl() : null);
		   							    				if(material.getMasterBaseUnitTbl()!=null){
		   							    					uom = new MasterUomTbl();
		   							    					uom.setUomId(material.getMasterBaseUnitTbl().getBaseUnitId());
		   							    				}
		   							    				goodsItem.setMasterUomTbl(uom);
		   							    				
		   							    			}else{
		   							    				statusMessage = NeuraConstants.MATERIAL_ID+" is Invalid in row number : "+rowIndex;
		   							    				isAllRowsValid = false;
			   							    			break;
		   							    			}
		   							    		}
	   								 		}else{
	   							    			statusMessage = NeuraConstants.MATERIAL_ID+" is missing in row number : "+rowIndex;
	   							    			isAllRowsValid = false;
	   							    			break;
	   							    		}
	   							    		//Location
	   								 		goodsItem.setMasterLocationTbl(location);
	   								 		goodsItem.setMasterStoreTbl(store);
	   								 		
	   							    		//Qty received
	   								 		if(row.getCell(requiredHeaders.get(NeuraConstants.QTY_RECEIVED))!=null){
	   								 		
	   								 			try {
	   								 			  XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.QTY_RECEIVED));
	   								 			  qtyReceived = cell.getNumericCellValue();
	   								 			  goodsItem.setAcctualQty(qtyReceived);
	   								 			   
	   								 			}catch(IllegalStateException ex) {
		   								 			statusMessage = NeuraConstants.QTY_RECEIVED+" is Invalid in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
		   								 		}
	   								 			/*if(qtyReceived!=null){
		   							    			goodsItem.setAcctualQty(qtyReceived);
		   							    		}*/
	   								 		}else{
	   							    			statusMessage = NeuraConstants.QTY_RECEIVED+" is missing in row number : "+rowIndex;
	   							    			isAllRowsValid = false;
	   							    			break;
	   							    		}
	   							    		//Free Qty
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.FREE_QTY))!=null){
	   							    			try {
		   								 			   XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.FREE_QTY));
		   								 			   freeQty = cell.getNumericCellValue();
			   								 			if(freeQty!=null)
				   							    			goodsItem.setFreeQuantity(freeQty);
				   							    		else
				   							    			goodsItem.setFreeQuantity(0.0);
		   								 			    
		   								 			}catch(IllegalStateException ex) {
			   								 			statusMessage = NeuraConstants.FREE_QTY+" is Invalid in row number : "+rowIndex;
		   							    				isAllRowsValid = false;
			   							    			break;
			   								 		}
	   							    		}else{
	   							    			goodsItem.setFreeQuantity(0.0);
	   							    		}
	   							    		//Pack
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.PACK))!=null){
	   							    			//pack = row.getCell(requiredHeaders.get(NeuraConstants.PACK)).getNumericCellValue();
	   							    			try {
		   								 			  XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.PACK));
		   								 			  pack = cell.getNumericCellValue();
		   								 			  goodsItem.setPack(pack.intValue());
		   								 			   
		   								 			}catch(IllegalStateException ex) {
			   								 			statusMessage = NeuraConstants.PACK+" is Invalid in row number : "+rowIndex;
		   							    				isAllRowsValid = false;
			   							    			break;
			   								 		}
	   							    		}
	   							    		//goodsItem.setPack(pack.intValue());
	   							    		//(QtyReceived + FreeQty)
	   							    		Double totQtyReceived = ( goodsItem.getAcctualQty() + goodsItem.getFreeQuantity() );
	   							    		//TotQtyReceived * Pack
	   							    		if(goodsItem.getPack()!=null && goodsItem.getPack()>0){
	   							    			goodsItem.setQtyReceived(totQtyReceived*goodsItem.getPack());
	   							    		}else{
	   							    			goodsItem.setQtyReceived(totQtyReceived);
	   							    		}
	   							    		goodsItem.setTotQtyReceived(goodsItem.getQtyReceived()!=null ? goodsItem.getQtyReceived() : totQtyReceived);
	   							    		//Purchase Rate
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.PURCHASE_RATE))!=null){
	   							    			/*purchaseRate = row.getCell(requiredHeaders.get(NeuraConstants.PURCHASE_RATE)).getNumericCellValue();
		   							    		if(purchaseRate!=null){
		   							    			goodsItem.setPurcRate(purchaseRate);
		   							    		}*/
	   							    			try {
		   								 			  XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.PURCHASE_RATE));
		   								 			  purchaseRate = cell.getNumericCellValue();
		   								 			  goodsItem.setPurcRate(purchaseRate);
		   								 			   
	   								 			}catch(IllegalStateException ex) {
		   								 			statusMessage = NeuraConstants.PURCHASE_RATE+" is Invalid in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
		   								 		}
	   							    		}else{
	   							    			statusMessage = NeuraConstants.PURCHASE_RATE+" is missing in row number : "+rowIndex;
	   							    			isAllRowsValid = false;
	   							    			break;
	   							    		}
	   							    		//Purchase Price
	   							    		purchasePrice = goodsItem.getAcctualQty() * goodsItem.getPurcRate();
	   							    		goodsItem.setPoAmount(purchasePrice);
	   							    		grossAmt = grossAmt+purchasePrice;
	   							    		//Sale Rate
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.SALE_RATE))!=null){
	   							    			/*saleRate = row.getCell(requiredHeaders.get(NeuraConstants.SALE_RATE)).getNumericCellValue();
		   							    		if(saleRate!=null){
		   							    			goodsItem.setSaleRate(saleRate);
		   							    		}*/
	   							    			try {
		   								 			  XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.SALE_RATE));
		   								 			  saleRate = cell.getNumericCellValue();
		   								 			  goodsItem.setSaleRate(saleRate);
		   								 			   
	   								 			}catch(IllegalStateException ex) {
		   								 			statusMessage = NeuraConstants.SALE_RATE+" is Invalid in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
		   								 		}
	   							    		}else{
	   							    			statusMessage = NeuraConstants.SALE_RATE+" is missing in row number : "+rowIndex;
	   							    			isAllRowsValid = false;
	   							    			break;
	   							    		}
	   							    		//MRP
	   							    		Double salePrice = (goodsItem.getAcctualQty() + goodsItem.getFreeQuantity()) * goodsItem.getSaleRate();
	   							    		mrp = salePrice/goodsItem.getQtyReceived();
	   							    		goodsItem.setMrp(mrp);
	   							    		goodsItem.setAmount(mrp);
	   							    		//Expiry Date
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.EXPIRY_DATE))!=null){
	   							    			XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.EXPIRY_DATE));
	   							    			if(HSSFDateUtil.isCellDateFormatted(cell)){
	   							    				expDate = dateFormat.format(cell.getDateCellValue());
	   							    				String currDt = dateFormat.format(resultdate);
	   							    				Date currDate = dateFormat.parse(currDt);
	   							    				Date exDt = dateFormat.parse(expDate);
	   							    			    Calendar cal1 = Calendar.getInstance();
	   							    	            Calendar cal2 = Calendar.getInstance();
	   							    	            cal1.setTime(exDt);
	   							    	            cal2.setTime(currDate);
	   							    	       
		   							    			   if(cal1.before(cal2)){
		   							    				statusMessage = NeuraConstants.EXPIRY_DATE+" should not be past date in row no. : "+rowIndex;
			   							    			isAllRowsValid = false;
			   							    			break;
		   							    			   }else{
		   							    				if(expDate!=null){
				   							    			goodsItem.setExpiryDate(util.convertStringToDateFormat(expDate));
				   							    		}
		   							    			   }
		   						                }
		   							    		
	   							    		}else{
	   							    			statusMessage = NeuraConstants.EXPIRY_DATE+" is missing in row number : "+rowIndex;
	   							    			isAllRowsValid = false;
	   							    			break;
	   							    		}
	   							    		
	   							    		//BatchNo
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.BATCH_NO))!=null){
	   							    			batchNo = formatter.formatCellValue(row.getCell(requiredHeaders.get(NeuraConstants.BATCH_NO)));
	   							    			if (regex.matcher(batchNo).find()) {
	   							    				statusMessage = NeuraConstants.BATCH_NO+" is Invalid in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
	   							    			}
	   							    			else if(batchNo!=null){
		   							    			goodsItem.setBatchNo(batchNo);
		   							    		}
	   							    		}else{
	   							    			statusMessage = NeuraConstants.BATCH_NO+" is missing in row number : "+rowIndex;
	   							    			isAllRowsValid = false;
	   							    			break;
	   							    		}
	   							    		//DateOfProduction
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.DATE_OF_PRODUCTION))!=null){
	   							    			XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.DATE_OF_PRODUCTION));
	   							    			if(HSSFDateUtil.isCellDateFormatted(cell)){
	   							    				dateOfProduction = dateFormat.format(cell.getDateCellValue());
	   							    				String currDt = dateFormat.format(resultdate);
	   							    				Date currDate = dateFormat.parse(currDt);
	   							    				Date dtProd = dateFormat.parse(dateOfProduction);
	   							    			    Calendar cal1 = Calendar.getInstance();
	   							    	            Calendar cal2 = Calendar.getInstance();
	   							    	            cal1.setTime(dtProd);
	   							    	            cal2.setTime(currDate);
	   							    	         if(cal1.after(cal2)){
	   							    				statusMessage = NeuraConstants.DATE_OF_PRODUCTION+" should not be future date in row no. : "+rowIndex;
		   							    			isAllRowsValid = false;
		   							    			break;
	   							    			   }else{
	   							    				if(dateOfProduction!=null){
			   							    			goodsItem.setDateOfProduction(util. convertStringToDateFormat(dateOfProduction));
			   							    		}
	   							    			   }
	   							    			     
		   						                }
		   							    		
	   							    		}else{
	   							    			statusMessage = NeuraConstants.DATE_OF_PRODUCTION+" is missing in row number : "+rowIndex;
	   							    			isAllRowsValid = false;
	   							    			break;
	   							    		}
	   							    		//DiscountPercentage
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.DISCOUNT_PERCENTAGE))!=null){
	   							    			//discountPer = row.getCell(requiredHeaders.get(NeuraConstants.DISCOUNT_PERCENTAGE)).getNumericCellValue();
	   							    			try {
		   								 			  XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.DISCOUNT_PERCENTAGE));
		   								 			  discountPer = cell.getNumericCellValue();
		   								 		}catch(IllegalStateException ex) {
		   								 			statusMessage = NeuraConstants.DISCOUNT_PERCENTAGE+" is Invalid in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
		   								 		}
	   							    		}
	   							    		//Discount Amount
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.DISCOUNT_AMOUNT))!=null){
	   							    			//discountAmt = row.getCell(requiredHeaders.get(NeuraConstants.DISCOUNT_AMOUNT)).getNumericCellValue();
	   							    			try {
		   								 			  XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.DISCOUNT_AMOUNT));
		   								 			 discountAmt = cell.getNumericCellValue();
		   								 		}catch(IllegalStateException ex) {
		   								 			statusMessage = NeuraConstants.DISCOUNT_AMOUNT+" is Invalid in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
		   								 		}
	   							    		}
	   							    		if(discountPer!=null && discountPer>0){
	   							    			goodsItem.setDiscountPercentage(discountPer);
	   							    			discountAmt = this.calculateAmtByPercentage(goodsItem.getPoAmount(), discountPer);
	   							    			if(discountAmt !=null){
	   							    				goodsItem.setDiscountAmt(discountAmt);
	   							    			}else{
	   							    				statusMessage = NeuraConstants.DISCOUNT_PERCENTAGE+" should not be greater than 100 in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
	   							    			}
	   							    		}else if(discountAmt!=null && discountAmt>0){
	   							    			goodsItem.setDiscountAmt(discountAmt);
	   							    			discountPer = this.calculatePercentageByAmt(goodsItem.getPoAmount(), discountAmt);
	   							    			if(discountPer!=null){
	   							    				goodsItem.setDiscountPercentage(this.calculatePercentageByAmt(goodsItem.getPoAmount(), discountAmt));
	   							    			}else{
	   							    				statusMessage = NeuraConstants.DISCOUNT_AMOUNT+" should not be greater than Total Amount in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
	   							    			}
	   							    		}else{
	   							    			goodsItem.setDiscountPercentage(0.0);
	   							    			goodsItem.setDiscountAmt(0.0);
	   							    		}
	   							    		totalDiscount = totalDiscount+goodsItem.getDiscountAmt();
	   							    		//CGST
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.CGST))!=null) {
	   							    			//cgstPer = row.getCell(requiredHeaders.get(NeuraConstants.CGST)).getNumericCellValue();
	   							    			try {
		   								 			  XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.CGST));
		   								 			cgstPer = cell.getNumericCellValue();
		   								 		}catch(IllegalStateException ex) {
		   								 			statusMessage = NeuraConstants.CGST+" is Invalid in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
		   								 		}
	   							    	    }
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.SGST))!=null) {
	   							    			//sgstPer = row.getCell(requiredHeaders.get(NeuraConstants.SGST)).getNumericCellValue();
	   							    			try {
		   								 			XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.SGST));
		   								 			sgstPer = cell.getNumericCellValue();
		   								 		}catch(IllegalStateException ex) {
		   								 			statusMessage = NeuraConstants.SGST+" is Invalid in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
		   								 		}
	   							    		}
	   							    		if(row.getCell(requiredHeaders.get(NeuraConstants.IGST))!=null) {
	   							    			//igstPer = row.getCell(requiredHeaders.get(NeuraConstants.IGST)).getNumericCellValue();
	   							    			try {
		   								 			XSSFCell cell = row.getCell(requiredHeaders.get(NeuraConstants.IGST));
		   								 			igstPer = cell.getNumericCellValue();
		   								 		}catch(IllegalStateException ex) {
		   								 			statusMessage = NeuraConstants.IGST+" is Invalid in row number : "+rowIndex;
	   							    				isAllRowsValid = false;
		   							    			break;
		   								 		}
	   							    		}
	   							    		if(cgstPer!=null && cgstPer>0  && sgstPer!=null && sgstPer>0 && Double.compare(cgstPer, sgstPer) != 0){
	   							    			statusMessage = NeuraConstants.CGST+" and "+NeuraConstants.SGST+" are not same in row number : "+rowIndex;
	   							    			isAllRowsValid = false;
	   							    			break;
	   							    		}else if(cgstPer!=null && cgstPer>0 && sgstPer!=null && sgstPer>0 && igstPer!=null && igstPer>0){
	   							    			statusMessage = "Should not have all 3 "+NeuraConstants.CGST+" , "+NeuraConstants.SGST+" and "+NeuraConstants.IGST+" for one drug. Please check in row number : "+rowIndex;
	   							    			isAllRowsValid = false;
	   							    			break;
	   							    		}else if(cgstPer!=null && cgstPer>0 && (sgstPer == null || sgstPer==0.0) ){
	   							    			statusMessage = "Please provide "+ NeuraConstants.SGST+" also in row number : "+rowIndex;
		   							    		isAllRowsValid = false;
		   							    		break;
	   							    		}else if(sgstPer!=null && sgstPer>0 && (cgstPer == null || cgstPer==0.0) ){
	   							    			statusMessage = "Please provide "+ NeuraConstants.CGST+" also in row number : "+rowIndex;
		   							    		isAllRowsValid = false;
		   							    		break;
	   							    		}else{
	   							    			if(cgstPer!=null && cgstPer>0){
	   							    				taxId = 0;
	   							    				//calculate percenatge and Id
		   							    			taxId = getGstIdByPercentage(cgstPer,"CGST");
		   							    			if(taxId==null){
		   							    				statusMessage = NeuraConstants.CGST+" is not valid. Please check in row number : "+rowIndex;
		   							    				isAllRowsValid = false;
			   							    			break;
		   							    			}else{
		   							    				cgstAmt = this.calculateAmtByPercentage((goodsItem.getPoAmount()-goodsItem.getDiscountAmt()),cgstPer);
		   							    				if(cgstAmt!=null){
		   							    					cgst  = new MasterGstTaxTbl();
		   							    					cgst.setGstTaxId(taxId);
		   							    					goodsItem.setCgstpercentage(cgst);
				   							    			goodsItem.setCgstamount(cgstAmt);
		   							    				}
		   							    			}
		   							    		}else{
		   							    			goodsItem.setCgstpercentage(null);
		   							    			goodsItem.setCgstamount(0.0);
		   							    		}
		   							    		//SGST
		   							    		if(sgstPer!=null && sgstPer>0){
		   							    			taxId = 0;
		   							    			//calculate percenatge and Id
		   							    			taxId = getGstIdByPercentage(sgstPer,"SGST");
		   							    			if(taxId==null){
		   							    				statusMessage = NeuraConstants.SGST+" is not valid. Please check in row number : "+rowIndex;
		   							    				isAllRowsValid = false;
			   							    			break;
		   							    			}else{
		   							    				sgstAmt = this.calculateAmtByPercentage((goodsItem.getPoAmount()-goodsItem.getDiscountAmt()),sgstPer);
		   							    				if(sgstAmt!=null){
		   							    					sgst  = new MasterGstTaxTbl();
		   							    					sgst.setGstTaxId(taxId);
		   							    					goodsItem.setSgstpercentage(sgst);
				   							    			goodsItem.setSgstamount(sgstAmt);
		   							    				}
		   							    			}
		   							    		}else{
		   							    			goodsItem.setSgstpercentage(null);
		   							    			goodsItem.setSgstamount(0.0);
		   							    		}
		   							    		//IGST
		   							    		
		   							    		if(igstPer!=null && igstPer>0){
		   							    			taxId = 0;
		   							    			//calculate percenatge and Id
		   							    			taxId = getGstIdByPercentage(igstPer,"IGST");
		   							    			if(taxId==null){
		   							    				statusMessage = NeuraConstants.IGST+" is not valid. Please check in row number : "+rowIndex;
		   							    				isAllRowsValid = false;
			   							    			break;
		   							    			}else{
		   							    				igstAmt = this.calculateAmtByPercentage((goodsItem.getPoAmount()-goodsItem.getDiscountAmt()),igstPer);
		   							    				if(igstAmt!=null){
		   							    					igst  = new MasterGstTaxTbl();
		   							    					igst.setGstTaxId(taxId);
		   							    					goodsItem.setIgstpercentage(igst);
				   							    			goodsItem.setIgstamount(igstAmt);
		   							    				}
		   							    			}
		   							    		}else{
		   							    			goodsItem.setIgstpercentage(null);
		   							    			goodsItem.setIgstamount(0.0);
		   							    		}
		   							    		totalCgstAmt = totalCgstAmt+goodsItem.getCgstamount();
		   							    		totalSgstAmt = totalSgstAmt+goodsItem.getSgstamount();
		   							    		totalIgstAmt = totalIgstAmt+goodsItem.getIgstamount();
	   							    		}
	   							    		goodsItems.add(goodsItem);
	 								  	  
	   							         }//row null check
	   							 	String rowMapKey = "";
							  	    rowMapKey = materilaId+"-"+batchNo+"-"+expDate;
							  		
							  		if(rowMapKey != "" && dataRowMap.containsKey(rowMapKey)){
							  			//request.setAttribute("Alert", "Duplicate Data Found for MaterialId, BatchNo, ExpiryDate combination "+rowMapKey);
							  			statusMessage = "Duplicate Data Found for MaterialId, BatchNo, ExpiryDate combination "+rowMapKey;
							  			isAllRowsValid = false;
   							    		break;
							  			
							  		}else{
							  			if(rowMapKey != ""){
							  				dataRowMap.put(rowMapKey, rowMapKey);
							  			}
							  			
							  		}
	   						  	    }
	  								if(isAllRowsValid){
	  									if(goodsItems!=null && goodsItems.size()>0){
	  										goodsHeader.setTotdisAmt(totalDiscount);
			  								goodsHeader.setTotalCgstAmt(totalCgstAmt);
			  								goodsHeader.setTotalSgstAmt(totalSgstAmt);
			  								goodsHeader.setTotalIgstAmt(totalIgstAmt);
			  								goodsHeader.setGrossAmount(grossAmt);
			  								goodsHeader.setHandlingCharges(0.0);
			  								goodsHeader.setFreight(0.0);
			  								Double amtAfterDisc = grossAmt-totalDiscount;
			  								goodsHeader.setNetAmt(amtAfterDisc+totalCgstAmt+totalSgstAmt+totalIgstAmt);
			  								
			  								//Generating materialDocumentId
			  								String id =	"";
			  				  				synchronized(this){
			  				  					if(loginUserStoreId==1002){
			  				  					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationCode()!=null 
			  											&& user.getMasterLocationTbl().getLocationCode().equalsIgnoreCase("TROM")){
			  				  						id = util.getCurrentRunningNumberAndUpdateWithYearForERP1(2530,year,user.getMasterServiceEntityTbl().getServiceEntityId(),""); //To generate New Number Ranges After April (Financial Year)
			  				  					}else{
			  				  						id = util.getCurrentRunningNumberAndUpdateWithYearForERP1(2530,year,user.getMasterServiceEntityTbl().getServiceEntityId(),""); //To generate New Number Ranges After April (Financial Year)
			  				  					}
			  				  					}else{
			  				  					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationCode()!=null 
			  											&& user.getMasterLocationTbl().getLocationCode().equalsIgnoreCase("TROM")){
			  				  						id = util.getCurrentRunningNumberAndUpdateWithYearForERP1(1065,year,user.getMasterServiceEntityTbl().getServiceEntityId(),""); //To generate New Number Ranges After April (Financial Year)
			  				  					}else{
			  				  						id = util.getCurrentRunningNumberAndUpdateWithYearForERP1(1065,year,user.getMasterServiceEntityTbl().getServiceEntityId(),""); //To generate New Number Ranges After April (Financial Year)
			  				  					}
			  				  					}
			  				  					if(id!=null && !id.equalsIgnoreCase("")){
			  				  						goodsHeader.setMaterialDocumentId(id);
			  				  					dataStatus="  Id:-"+id.toString();
			  				  					}
			  				  				}
			  				  				dao.saveGoodsReveiveOthers(goodsHeader, goodsItems);
	  									}else{
	  										statusMessage = "No Data found to Save";
	  									}
	  								}
	   						    	myFile.destroy();
	   						    	if(file.delete())
	   						    		folder.delete();
	  							}
	  							
  						  	  }//file.getData  check
  						   }//file null check
  				    	}catch(Exception e){
  				    		statusMessage = "Failed to Upload Excel";
  				    		util.printStackTraceMessage(e);
  				    		log.error(e);
  				    	}
  						finally{
	  						if (outputStream != null) {
	  							outputStream.close();
	  						}
							if(fis != null) {
								fis.close();
							}
  						}
  					}
				}else{
					request.setAttribute("status","resubmit");
					return mapping.findForward("reSubmit");
				}
  			}catch(Exception e){
  				statusMessage = "Failed to Upload Excel";
  				util.printStackTraceMessage(e);
  				log.error(e);
  			}
  				if(statusMessage!="Excel Uploaded Successfully" && !statusMessage.equalsIgnoreCase("Excel Uploaded Successfully")){
  			request.setAttribute("mess",statusMessage);
  				}else{
  		  			request.setAttribute("mess",statusMessage+" "+dataStatus);
  				}
			session.setAttribute("gdsreceived", null);
			session.setAttribute("transactionitem", null);
			session.setAttribute("transactionspecification",null);
			session.setAttribute("refdoctype", null);
			session.setAttribute("StockTypeList",null);
			session.setAttribute("invoiceno",null);
			session.setAttribute("MovementTypeList", null);
  			return mapping.findForward("success");
  		}
  	private Integer getGstIdByPercentage(Double per, String taxFlag) {
		Integer taxId = null;
		try {
			String taxId1 = util.getSingleColumnFromTblWithTwoConditions("gstTaxId", "MasterGstTaxTbl", "taxRate", per.toString(), "taxFlag", taxFlag);
			taxId = Integer.parseInt(taxId1);
		} catch (Exception e) {
			log.error(e);
		}
		return taxId;
	}

	private Double calculatePercentageByAmt(Double poAmount, Double discountAmt) {
		Double discountPer = null;
		if(discountAmt<=poAmount){
			discountPer = (discountAmt / poAmount) * 100;
		}
		return discountPer;
	}

	private Double calculateAmtByPercentage(Double poAmount, Double discountPer) {
		Double discountAmt = null;
		if(discountPer<=100){
			discountAmt = (poAmount * discountPer)/100;
		}
		return discountAmt;
	}
	
	//added by varshini
	public ActionForward saveGoodsReceiveOthersForStockUpdate(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
	  	  log.info("------------- saveGoodsReceiveOthersForStockUpdate-------------------");
	  	  String matdocid 	=	"";
	  	  String	rectId  =   "";
	  	  try{
	  		  TokenProcessor tp		=	TokenProcessor.getInstance();
	  		  if(tp.isTokenValid(request,true)) {
	  			  	GoodsInventoryReceivedInputVO bean 		=	 (GoodsInventoryReceivedInputVO) form;
	  			  	HttpSession session						=	 request.getSession(false);
	  				UserProfilesTbl user					=	 (UserProfilesTbl)session.getAttribute("LoginDetails");
	  				Integer storeIdforloginuser 			= 	 0;
	  				if(user!=null && user.getMasterStoreTbl()!=null && user.getMasterStoreTbl().getStoreId()!=null){
	  					storeIdforloginuser = user.getMasterStoreTbl().getStoreId();
	  				}
	  				bean.setPoid("0");
	  				/*** ---------------------------  Before saving Goods Receive  Header Table we have do check Condition   ------------------  */
	  				int tablelength1 						=	 0;
	  				if (request.getParameter("goodreceiveotherslen") != null && !request.getParameter("goodreceiveotherslen").equals("")) {
	  					tablelength1 =	Integer.parseInt(request.getParameter("goodreceiveotherslen").toString());
	  				}
	  				
	  				GoodsReceiveHeaderTbl goodsHeader =	new GoodsReceiveHeaderTbl();
					GoodsReceiveItemTbl    goodsItem                    =   null;
					MasterMovementTypeTbl  mmt                        	=	null;
					MasterStockTypeTbl mst                            	=	null;
					MsMatServiceHeaderSpTbl mmsh                		=   null;
					MasterMaterialGroupSpTbl msmg                  		=   null;
					MasterLocationTbl   mlt                             =   null;
					MasterUomTbl      mut                               =   null;
					MasterStoreTbl    mstt                              =   null;
					MasterVendorTbl	vendorObj							=	null;
					MasterVendorTbl mvt									=	null;
					if(request.getParameter("deliveryno")!=null && !request.getParameter("deliveryno").equalsIgnoreCase("")){
						goodsHeader.setChallanNo(request.getParameter("deliveryno"));
					}
					if(bean.getPoid()!=null && !bean.getPoid().equalsIgnoreCase("")){
						goodsHeader.setDocumentId(bean.getPoid());
					}else{
						goodsHeader.setDocumentId("0");
					}
					Integer locId=0;
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId  = user.getMasterLocationTbl().getLocationId();
						MasterLocationTbl m = new MasterLocationTbl();
						m.setLocationId(locId);
						//goodsHeader.setMasterLocationTbl(m);
					}
					Date date = new Date(System.currentTimeMillis());
					int year = Calendar.getInstance().get(Calendar.YEAR);
					goodsHeader.setDocumentDate(date);
					goodsHeader.setPostingDate(date);
					goodsHeader.setGeneratedDate(date);
					goodsHeader.setGeneratedTime(date);
					HttpSession userSession =	request.getSession(false);
					String genBy =	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
						genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					goodsHeader.setGeneratedBy(genBy);
					goodsHeader.setInvoiceStatus((byte)0);
					goodsHeader.setIpAddress(Utility.getClientIpAddress(request));
					if(bean.getMovementTypeId()!=null){
						mmt = new MasterMovementTypeTbl();
						mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
					}
					goodsHeader.setMasterMovementTypeTbl(mmt);
					
					goodsHeader.setTransactionId("WithOutPO");
	  				goodsHeader.setApprovalFlag((byte)0);
					goodsHeader.setDisApprovalFlag((byte)0);

					if(request.getParameter("refDocType")!=null && !request.getParameter("refDocType").equalsIgnoreCase("")){
						goodsHeader.setRefDocType(request.getParameter("refDocType"));
					}
	  				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
	  					goodsHeader.setPaymentMode(request.getParameter("paymentMode"));
	  				}
	  				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
	  					goodsHeader.setRemarks(request.getParameter("remarks").toString().replaceAll("\\r\\n|\\r|\\n", " "));
	  				}
	  				
					if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equals("")){
						vendorObj = new MasterVendorTbl();
						vendorObj.setVendorId(request.getParameter("recvendorid"));
						//vendorObj	=	(MasterVendorTbl)util.getObject("MasterVendorTbl", "vendorId", request.getParameter("recvendorid").toString(), 0,0);
					}
					goodsHeader.setMasterVendorTbl(vendorObj);
	  				if(request.getParameter("grandTot")!=null && !request.getParameter("grandTot").equalsIgnoreCase("")){
	  					goodsHeader.setGrossAmount(Double.parseDouble(request.getParameter("grandTot").toString()));
	  				}
	  				if(request.getParameter("disTot")!=null && !request.getParameter("disTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotdisAmt(Double.parseDouble(request.getParameter("disTot").toString()));
	  				}
	  				if(request.getParameter("handlingCharges")!=null && !request.getParameter("handlingCharges").equalsIgnoreCase("")){
	  					goodsHeader.setHandlingCharges(Double.parseDouble(request.getParameter("handlingCharges").toString()));
	  				}
	  				if(request.getParameter("sgstTot")!=null && !request.getParameter("sgstTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotalSgstAmt(Double.parseDouble(request.getParameter("sgstTot").toString()));
	  				}else{
	  					goodsHeader.setTotalSgstAmt(0.00);
	  				}
	  				if(request.getParameter("cgstTot")!=null && !request.getParameter("cgstTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotalCgstAmt(Double.parseDouble(request.getParameter("cgstTot").toString()));
	  				}else{
	  					goodsHeader.setTotalCgstAmt(0.00);
	  				}
	  				if(request.getParameter("igstTot")!=null && !request.getParameter("igstTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotalIgstAmt(Double.parseDouble(request.getParameter("igstTot").toString()));
	  				}else{
	  					goodsHeader.setTotalIgstAmt(0.00);
	  				}
	  				if(request.getParameter("others")!=null && !request.getParameter("others").equalsIgnoreCase("")){
	  					goodsHeader.setFreight(Double.parseDouble(request.getParameter("others").toString()));
	  				}
	  				if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equalsIgnoreCase("")){
	  					goodsHeader.setNetAmt(Double.parseDouble(request.getParameter("totAmt").toString()));
	  				}
	  				if(request.getParameter("grnTotalPrice")!=null && !request.getParameter("grnTotalPrice").equalsIgnoreCase("")){
	  					goodsHeader.setGrnGrossAmount(Double.parseDouble(request.getParameter("grnTotalPrice").toString()));
	  				}
	  				goodsHeader.setInvoiceStatus((byte) 0);
	  				String id =	"";
	  				synchronized(this){
	  					if(storeIdforloginuser==1002){
							id = util.getCurrentRunningNumberAndUpdateWithYearForERP(2530,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						}else{
							id = util.getCurrentRunningNumberAndUpdateWithYearForERP(1065,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						}
	  					if(id!=null && !id.equalsIgnoreCase("")){
	  						goodsHeader.setMaterialDocumentId(id);
	  					}
	  				}
	  				//boolean saveflag = util.save(goodsHeader);
	  				/*** -------------------------- saving Goods Header completed --------------  */
					//if(saveflag){
						/*** -----------------   start saving Goods Items -------------  */	
					 int tablelength =	0;
					 if (request.getParameter("goodreceiveotherslen") != null) {
						tablelength = Integer.parseInt(request.getParameter("goodreceiveotherslen").toString());
					 }
					 List<GoodsReceiveItemTbl> goodsItems = null;
					 MasterValuationClassTbl mct = null;
					 if (tablelength > 0) {
						 goodsItems = new ArrayList<GoodsReceiveItemTbl>();
						for (int i = 1; i <= tablelength; i++) {
						 //GoodsInventoryReceivedInputVO viVO1 	=	(GoodsInventoryReceivedInputVO) it.next();
						 if (request.getParameter("grnoother" + i)	!= null && request.getParameter("grnoother" + i).equals("on")){
							 	double totalQty	=	0.00;
							 	double freeQty	=	0.00;
							 	int pack		=	0;
							 	Integer stid	=	0;
							 	Integer	totQtyWithFreeQty	=	0;
							 	MasterGstTaxTbl sgtt= null;
							 	MasterGstTaxTbl cgtt= null;
							 	MasterGstTaxTbl igtt= null;
							 	String poId=""; String locationId=""; String storeId=""; String matId=""; 
							 	goodsItem		=	new GoodsReceiveItemTbl();
							 	goodsItem.setGoodsReceiveHeaderTbl(goodsHeader);
							 	goodsItem.setLineItemNo((int)i);
							 	goodsItem.setIsDeleted((byte)0);
							 	goodsItem.setIsApproved((byte)0);
							 	goodsItem.setIsDisApproved((byte)0);
							 	if(request.getParameter("qtyUoE" + i)!=null && !request.getParameter("qtyUoE" + i).equalsIgnoreCase("") ){
							 		goodsItem.setQtyUEntrySkuDeliver(Double.parseDouble(request.getParameter("qtyUoE" + i)));
							 	}
							 	/*Double totQtyDel	=	0.0;
							 	if(request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered" + i).equalsIgnoreCase("") ){
							 		totQtyDel=Double.parseDouble(request.getParameter("qtyDelivered" + i));
							 		goodsItem.setPoQuantity(totQtyDel);
							 	}else{
							 		goodsItem.setPoQuantity(totQtyDel);
							 	}*/
							 	if(request.getParameter("pack" + i)!=null && !request.getParameter("pack" +i).equalsIgnoreCase("") ){
							 		pack	=	Integer.parseInt(request.getParameter("pack" + i));
									goodsItem.setPack(pack);									
								}
							 	if(request.getParameter("saleRate" + i)!=null && !request.getParameter("saleRate" + i).equalsIgnoreCase("") ){
									goodsItem.setSaleRate(Double.parseDouble(request.getParameter("saleRate" + i)));
								}else{
									goodsItem.setSaleRate(0.00);
								}
								if(request.getParameter("qtyPrice" + i)!=null && !request.getParameter("qtyPrice" + i).equalsIgnoreCase("") ){
									goodsItem.setPoAmount(Double.parseDouble(request.getParameter("qtyPrice" + i)));
								}
								if(request.getParameter("purchaseRate" + i)!=null && !request.getParameter("purchaseRate" + i).equalsIgnoreCase("") ){
									goodsItem.setPurcRate(Double.parseDouble(request.getParameter("purchaseRate" + i)));
								}
								if(request.getParameter("totQtyWithFreeQty" + i)!=null && !request.getParameter("totQtyWithFreeQty" + i).equalsIgnoreCase("") ){
									totQtyWithFreeQty	=	Integer.parseInt(request.getParameter("totQtyWithFreeQty" + i));
									goodsItem.setTotQtyReceived(Double.parseDouble(request.getParameter("totQtyWithFreeQty" + i)));
								}
						 		
								if(request.getParameter("qtyreceived" + i)!=null && !request.getParameter("qtyreceived" + i).equalsIgnoreCase("") ){
						 			double	qty			=	Double.parseDouble(request.getParameter("qtyreceived" + i));
						 			//with out free quantity is acctualQty
						 			goodsItem.setAcctualQty(qty);
						 			goodsItem.setPoQuantity(qty);
						 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
						 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
						 			}
						 			//Free qty
						 			goodsItem.setFreeQuantity(freeQty);
						 			totalQty	=	qty+freeQty;
						 			//Total qty with free qunatity 
						 			if(pack>0){
						 				goodsItem.setQtyReceived(totalQty*pack);
						 			}else{
						 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
						 			}
						 		}else{
						 			double	qty			=	0.00;
						 			goodsItem.setAcctualQty(qty);
						 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
						 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
						 			}
						 			goodsItem.setFreeQuantity(freeQty);
						 			totalQty	=	qty+freeQty;
						 			//Total qty with free qunatity 
						 			if(pack>0){
						 				goodsItem.setQtyReceived(totalQty*pack);
						 			}else{
						 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
						 			}
						 		}
								mst 	=   new MasterStockTypeTbl();
						 		if(request.getParameter("stockid" + i)!=null && !request.getParameter("stockid" + i).equalsIgnoreCase("") ){
						 			stid	=	Integer.parseInt(request.getParameter("stockid" + i));
						 			mst.setStockTypeId(stid);
						 		}else{
						 			mst.setStockTypeId(1001);
						 			goodsItem.setMasterStockTypeTbl(mst);
						 		}
						 		goodsItem.setMasterStockTypeTbl(mst);
						 		if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("") ){
						 			goodsItem.setBatchNo(request.getParameter("batchNo" + i));
						 		}
						 		if(request.getParameter("mrp" + i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("") ){
						 			goodsItem.setMrp(Double.parseDouble(request.getParameter("mrp" + i)));
						 		}
						 		goodsItem.setAmount(goodsItem.getMrp());
						 		if(request.getParameter("expirydate" + i)!=null && !request.getParameter("expirydate" + i).equalsIgnoreCase("")){
									goodsItem.setExpiryDate(util. convertStringToDateFormat(request.getParameter("expirydate" + i)));
								}
						 		if(request.getParameter("dicountPercentage" + i)!=null && !request.getParameter("dicountPercentage" + i).equalsIgnoreCase("") ){
						 			goodsItem.setDiscountPercentage(Double.parseDouble(request.getParameter("dicountPercentage" + i)));
						 		}
						 		if(request.getParameter("discount" + i)!=null && !request.getParameter("discount" + i).equalsIgnoreCase("") ){
						 			goodsItem.setDiscountAmt(Double.parseDouble(request.getParameter("discount" + i)));
						 		}
						 		/*if(request.getParameter("vatPercentage" + i)!=null && !request.getParameter("vatPercentage" + i).equalsIgnoreCase("") ){
						 			goodsItem.setVatPercentage(Double.parseDouble(request.getParameter("vatPercentage" + i)));
						 		}
						 		if(request.getParameter("vatPrice" + i)!=null && !request.getParameter("vatPrice" + i).equalsIgnoreCase("") ){
						 			goodsItem.setVatPrice(Double.parseDouble(request.getParameter("vatPrice" + i)));
						 		}
						 		
						 		if(request.getParameter("serviceTaxPercentage" + i)!=null && !request.getParameter("serviceTaxPercentage" + i).equalsIgnoreCase("") ){
						 			goodsItem.setServiceTaxPercentage(Double.parseDouble(request.getParameter("serviceTaxPercentage" + i)));
						 		}
						 		if(request.getParameter("serviceTaxAmt" + i)!=null && !request.getParameter("serviceTaxAmt" + i).equalsIgnoreCase("") ){
						 			goodsItem.setServiceTaxAmt(Double.parseDouble(request.getParameter("serviceTaxAmt" + i)));
						 		}*/
						 		if(request.getParameter("sgstId"+i)!=null && !request.getParameter("sgstId"+i).equals("")){
									 sgtt = new MasterGstTaxTbl();
									sgtt.setGstTaxId(Integer.parseInt(request.getParameter("sgstId"+i)));
									goodsItem.setSgstpercentage(sgtt);
								}
						 		if(request.getParameter("sgstAmt" + i)!=null && !request.getParameter("sgstAmt" + i).equalsIgnoreCase("") ){
						 			goodsItem.setSgstamount(Double.parseDouble(request.getParameter("sgstAmt" + i)));
						 		}else{
						 			goodsItem.setSgstamount(0.00);
						 		}
						 		if(request.getParameter("cgstId"+i)!=null && !request.getParameter("cgstId"+i).equals("")){
						 			cgtt  = new MasterGstTaxTbl();
						 			cgtt.setGstTaxId(Integer.parseInt(request.getParameter("cgstId"+i)));
						 			goodsItem.setCgstpercentage(cgtt);
						 		}
						 		
						 		if(request.getParameter("cgstAmt" + i)!=null && !request.getParameter("cgstAmt" + i).equalsIgnoreCase("") ){
						 			goodsItem.setCgstamount(Double.parseDouble(request.getParameter("cgstAmt" + i)));
						 		}else{
						 			goodsItem.setCgstamount(0.00);
						 		}
						 		/*if(request.getParameter("Igstpercentage" + i)!=null && !request.getParameter("Igstpercentage" + i).equalsIgnoreCase("") ){
						 			goodsItem.setIgstpercentage(Integer.parseInt(request.getParameter("Igstpercentage" + i)));
						 		}*/
						 		if(request.getParameter("igstId"+i)!=null && !request.getParameter("igstId"+i).equals("")){
						 			igtt  = new MasterGstTaxTbl();
						 			igtt.setGstTaxId(Integer.parseInt(request.getParameter("igstId"+i)));
									goodsItem.setIgstpercentage(igtt);
								}
						 		if(request.getParameter("igstAmt" + i)!=null && !request.getParameter("igstAmt" + i).equalsIgnoreCase("") ){
						 			goodsItem.setIgstamount(Double.parseDouble(request.getParameter("igstAmt" + i)));
						 		}else{
						 			goodsItem.setIgstamount(0.00);
						 		}
						 		double avarageAmountPerQty         =   0;
						 		if(request.getParameter("materialid"+ i)!=null && !request.getParameter("materialid"+ i).equals("")){
						 			matId = request.getParameter("materialid"+ i);
						 			mmsh   =   new MsMatServiceHeaderSpTbl();
						 			mmsh.setMaterialServiceSpId(matId);
						 		}
						 		goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
						 		if(request.getParameter("materialname"+ i)!=null && !request.getParameter("materialname"+ i).equals("")){
						 			goodsItem.setMaterialServiceDesc(request.getParameter("materialname"+ i));
						 		}
						 		if(request.getParameter("matgrpid"+ i)!=null && !request.getParameter("matgrpid"+ i).equals("")){
						 			msmg    =   new MasterMaterialGroupSpTbl();
						 			msmg.setMaterialGroupSpId(Long.parseLong(request.getParameter("matgrpid"+ i)));
						 		}
						 		goodsItem.setMasterMaterialGroupSpTbl(msmg); 
						 		if(request.getParameter("locationidnew"+ i)!=null && !request.getParameter("locationidnew"+ i).equals("")){
						 			locationId = request.getParameter("locationidnew"+ i);
						 			mlt    =   new MasterLocationTbl();
						 			mlt.setLocationId(Integer.parseInt(locationId));
						 			goodsItem.setMasterLocationTbl(mlt);
						 		}
						 		/*if(request.getParameter("quantityOrdered"+ i)!=null && !request.getParameter("quantityOrdered"+ i).equals("")){
						 			goodsItem.setPoQuantity(Double.parseDouble(request.getParameter("quantityOrdered"+ i)));
						 		}*/
						 		if(request.getParameter("uomid"+ i)!=null && !request.getParameter("uomid"+ i).equals("") && !request.getParameter("uomid"+ i).equalsIgnoreCase("undefined")){
						 			mut   =   new MasterUomTbl();
						 			mut.setUomId(Integer.parseInt(request.getParameter("uomid"+ i)));
						 			goodsItem.setMasterUomTbl(mut);
						 		}
						 		if(request.getParameter("recotherstoreid"+ i)!=null && !request.getParameter("recotherstoreid"+ i).equals("")){
						 			storeId = request.getParameter("recotherstoreid"+ i);
						 			mstt      =   new MasterStoreTbl();
						 			mstt.setStoreId(Integer.parseInt(storeId));
						 			goodsItem.setMasterStoreTbl(mstt);
						 		}
						 		if(request.getParameter("vendorId"+ i)!=null && !request.getParameter("vendorId"+ i).equals("")){
						 			mvt = new MasterVendorTbl();
						 			mvt.setVendorId(request.getParameter("vendorId"+ i));
						 			goodsItem.setMasterVendorTbl(mvt);
						 		}else{
						 			goodsItem.setMasterVendorTbl(vendorObj);
						 		}
						 		
						 		String valuationClassId="";
						 		if(request.getParameter("valuationClassId"+ i)!=null && !request.getParameter("valuationClassId"+ i).equals("")){
						 			mct   =   new MasterValuationClassTbl();
					 				valuationClassId = request.getParameter("valuationClassId"+ i);
					 				if(valuationClassId!=null && !valuationClassId.equalsIgnoreCase("null") && !valuationClassId.equals("null")){
					 					mct.setValuationClassId(Integer.parseInt(request.getParameter("valuationClassId"+ i)));
					 				}
						 		}else{
						 			mct   =   new MasterValuationClassTbl();
						 			mct.setValuationClassId(1001);
						 		}
						 		goodsItem.setMasterValuationClassTbl(mct);
						 		if(request.getParameter("poId"+ i)!=null && !request.getParameter("poId"+ i).equals("")){
						 			poId = request.getParameter("poId"+ i);
						 		}
						 		goodsItem.setQtyDeliverd(0.00);
						 		goodsItem.setStatus("open");
						 		goodsItem.setReturnFlag((byte)0);
						 		goodsItem.setReturnQty(0.00);
						 		if(request.getParameter("dateofpro" + i)!=null && !request.getParameter("dateofpro" + i).equals("")){
						 			goodsItem.setDateOfProduction(util.convertStringToDateFormat(request.getParameter("dateofpro" + i)));
						 		}
						 		//boolean flag = util.save(goodsItem);
						 		goodsItems.add(goodsItem);
						 		/*MsMatServiceHeaderSpTbl msmatService = dao.updateStandardPrice(matId);
						 		if(msmatService!=null){
						 			msmatService.setStandaredPrice(avarageAmountPerQty);
						 			util.update(msmatService);
						 		}
						 		
						 		//here receiving qty may be less than po qty
						 		if(goodsItem.getAcctualQty()!=null && (goodsItem.getAcctualQty()<= totQtyDel)){
						 			dao.updatePurchaseOrderFlag(i,bean.getPoid());
						 		}*/	
						 		/*** goods Items saving completed ******/
								/*ArrayList<PurchaseOrderItemTbl> list1	=   null;
								ArrayList<MasterMaterialStoreTbl> list2 =   null;
								ArrayList<MsMatServiceHeaderSpTbl> list3=   null;
								list1		=	dao.getPurchaseOrderItem(poId, i); 
								if(list1!=null && list1.size()>=0){
									int itemcatno 					=	0;		
							 		String matserviceid             =   "";
									String price_control 			=	"";
									double mov_price 				=	0;
									int  std_price 					= 	0 ;
									int  act_price 					=	0;
									int unres 						=	0;
									int qly 						=	0;
									int con_unres 					= 	0;
									int con_qly 					= 	0;
									int totqty 						=	0;
									double totprice 				=	0;
									double matprice					=	0;
									Iterator<PurchaseOrderItemTbl> it1     =	list1.iterator();
									while(it1.hasNext()){
										PurchaseOrderItemTbl pu    = (PurchaseOrderItemTbl) it1.next();
										if(pu.getMasterItemCategoryTbl()!=null){
											itemcatno     =	pu.getMasterItemCategoryTbl().getItemCategoryId();
										}
										matserviceid      = pu.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
										if(pu.getPrice()!=null){
											matprice          =	pu.getPrice();
										}
									}
									list2				 = dao.getMaterialStore(matserviceid, locationId, storeId);
									if(list2!=null && list2.size()>0){
										Iterator<MasterMaterialStoreTbl> it2   = list2.iterator();
										while(it2.hasNext()){
											MasterMaterialStoreTbl mms   = (MasterMaterialStoreTbl) it2.next();
											if(mms.getTotalStock()!=null){
												totqty 				   =  mms.getTotalStock() ;
											}	
											if(mms.getStoreStockInUnrestricted()!=null){
												unres 				   =  mms.getStoreStockInUnrestricted();
											}
											if(mms.getStoreStockInQuality()!=null){
												qly 				   =  mms.getStoreStockInQuality();
											}	
											if(mms.getStoreStockInConsignmentUnrestricted()!=null){
												con_unres 			   =  mms.getStoreStockInConsignmentUnrestricted();
											}	
											if(mms.getStoreStockInConsignmentQuality()!=null){
												con_qly 			   =  mms.getStoreStockInConsignmentQuality();
											}	
										}
										list2.clear();
									}	
									list3    = dao.getMasterMaterialServiceHeader(matserviceid);
									if(list3!=null && list3.size()>0){
										Iterator<MsMatServiceHeaderSpTbl> i4      =	list3.iterator();
										while(i4.hasNext()){
											MsMatServiceHeaderSpTbl mmsht=(MsMatServiceHeaderSpTbl)i4.next();
											if(mmsht.getPriceControl()!=null && mmsht.getPriceControl().equalsIgnoreCase("")){
												price_control 			=  mmsht.getPriceControl(); 
											}
											if(mmsht.getMovingPrice()!=null && !mmsht.getMovingPrice().equals("")){
												mov_price               =  mmsht.getMovingPrice();
											}
										}
										list3.clear();
									}
									if (price_control.equalsIgnoreCase("Moving Average Price")|| price_control.equalsIgnoreCase("price_control")) {
										act_price 				=	(int) mov_price;
									} else {
										act_price 				=	std_price;
									}
									
									if (itemcatno == 1001) {
										if (stid == 1001) {
												con_unres += totalQty;
										} else {
												con_qly += totalQty;
										}
									} else {
										if (stid == 1001) {
											unres += totalQty;
										} else {
											qly += totalQty;
										}
									}
									totqty 							=	totqty + (int)totalQty;
									totprice 						=	(act_price * (unres + qly));
									double valuenew					=	0;
									double pricenew					=	0;
					 				valuenew						=	totprice+(matprice*totalQty)	;
									
									pricenew						=	 valuenew;
									if(totalQty>0){
										pricenew					=	(valuenew/totalQty);
									}
									totprice						=	(pricenew * (unres + qly));
									dao.getUpdateMasterMaterialStore(totqty,unres,qly,con_unres,con_qly,totprice,matserviceid,storeId);
									log.info(" ----------------Master Material Store table saving DONE  ----------");
									dao.getUpdateMasterMaterialGeneral(unres,qly,con_unres,con_qly,totprice,matserviceid,locationId);
									log.info(" ----------------Master Material General table  in Saving DONE ----------");
									String	batchNo	=	"";	
									if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equals("")){
										batchNo			=	request.getParameter("batchNo" + i);	
									}
									
									String finalexpDate =	"";
									if(request.getParameter("expirydate"+i)!=null && !request.getParameter("expirydate"+ i).equals("")){
										String expdate = request.getParameter("expirydate"+ i);
										SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
										SimpleDateFormat sdf2   = new SimpleDateFormat("dd/MM/yyyy");
										Date   expDate          = sdf2.parse(expdate);
									    finalexpDate            = sdf1.format(expDate);									         										          
									}
								
								}*/      
						   } //line no loop
						}//for loop
						dao.saveGoodsReveiveOthers(goodsHeader, goodsItems);
						request.setAttribute("mess","Successfully Created,:Material Documentid:" + id);
						//String updateMethod="";
						rectId	=	dao.printForDirectGoodsReceive(id,request);
						request.setAttribute("grnothersreceiptId", rectId);
						session.setAttribute("gdsreceived", null);
						session.setAttribute("transactionitem", null);
						session.setAttribute("transactionspecification",null);
						session.setAttribute("refdoctype", null);
						session.setAttribute("StockTypeList",null);
						session.setAttribute("invoiceno",null);
						session.setAttribute("MovementTypeList", null);
					 }
		  		  }else{
		  			  request.setAttribute("status","resubmit");
		  			  return mapping.findForward("reSubmit");
		  		  }
		    }catch (Exception e) {
		    	util.printStackTraceMessage(e);
		  		log.error(e);
			}
		    return mapping.findForward("success");
		 }
	//varshini
	public ActionForward displayGRNForOthers(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	  		ArrayList list                      = null;
	  		ArrayList stokeTypeList             = null; 
	  		ArrayList movementTypeList          = null;
	  		ArrayList inventoryVendorList       = null;
			try {
				HttpSession sessobj 				=	request.getSession(false);
				GoodsInventoryReceivedInputVO bean 	=	(GoodsInventoryReceivedInputVO) form;
				if(request.getParameter("grnId")!=null && !request.getParameter("grnId").equals("")) {
					String grnId	=	request.getParameter("grnId");
					String poId		=	request.getParameter("poId");
					String movementTypeId = "";
					String approval = "grnapproval";
					list 							=	dao.displayOthersGRN(grnId);
					Long actualGRNCount = dao.getTotalItemsCount(grnId);
					if(list!=null &&  list.size()>0){
						sessobj.setAttribute("grnApproval", list);
						sessobj.setAttribute("actualGRNCount", actualGRNCount);
						for(int i=0;i<list.size();i++){
							GoodsInventoryReceivedInputVO p	=	(GoodsInventoryReceivedInputVO)	list.get(i);
							movementTypeId = p.getMovementTypeId();
							request.setAttribute("vendId", p.getVendorid());
							request.setAttribute("challanNo",p.getInvoiceNo());
							request.setAttribute("remarks",p.getRemarks());
							request.setAttribute("paymentMode",p.getModeOfPayment());
							request.setAttribute("resmovementtypeid",p.getMovementTypeId());
							request.setAttribute("transactionId",p.getTransactionId());
							request.setAttribute("directgrnapproval",approval);
							break;
						}
					}else{
						 request.setAttribute("mess","No Records Found");
					}
					request.setAttribute("transactionitemApproval", "Goods Receive");
					/*if(poId != null && poId.length()==0 && Integer.parseInt(poId)==0) {
						sessobj.setAttribute("transactionspecification","Goods Receive others");
					}else {
						sessobj.setAttribute("transactionspecification","Goods Receive");
					}*/
					sessobj.setAttribute("transactionspecification","Goods Receive");
					sessobj.setAttribute("refdoctype", "Others");
					request.setAttribute("resmovementtypeid",movementTypeId);
					sessobj.setAttribute("invoiceno",poId);
					request.setAttribute("grnNo",grnId);
					request.setAttribute("gdrv", "Goods Approval");
				}
				stokeTypeList		=		dao.getStokeTypeList();
				if(stokeTypeList!=null && stokeTypeList.size()>0){
					sessobj.setAttribute("StockTypeList", stokeTypeList);
				}
				movementTypeList      =	dao.getmovementTypeList(bean.getTransaction());
				if(movementTypeList!=null && movementTypeList.size()>0){
					sessobj.setAttribute("MovementTypeList", movementTypeList);
				}
				inventoryVendorList	=	dao.getVendorList();
				if(inventoryVendorList!=null && inventoryVendorList.size()>0){
					sessobj.setAttribute("InventoryVendorList", inventoryVendorList);
				}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
			return mapping.findForward("successExcel");
		}
	//Direct GRN updation
	 public ActionForward updateGoodsReceiveForOthers(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception {
	  	  	log.info("---------  updateGoodsReceiveForOthers------------------");
	  		String rectId			 =	"";
	  		String EmpCode           =  "";
	  		//boolean flagForInventory = false;
	  		Boolean updateFlag = null;
	  		try {
	  			TokenProcessor tp		=	TokenProcessor.getInstance();
	  			if(tp.isTokenValid(request,true)) {
	  				//GoodsInventoryReceivedInputVO bean  	=	(GoodsInventoryReceivedInputVO) form;
	  				HttpSession session		  	 =	request.getSession(false);
	  				UserProfilesTbl user	     =	(UserProfilesTbl)session.getAttribute("LoginDetails");
	  				String genBy				 =	user.getUserName()+"-";
	  				String poId					 =  "";
	  				Integer storeIdforloginuser  =  0;
	  				if(user.getMasterStoreTbl()!=null && user.getMasterStoreTbl().getStoreId()!=null) {
	  					storeIdforloginuser = user.getMasterStoreTbl().getStoreId();
	  				}
	  				if(user.getEmpDetailsTbl()!=null ){
	  					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
	  				}
	  				if(user!=null){
	 	 				  EmpCode=user.getEmpDetailsTbl().getEmpCode();
	 	 				}
	  				Date date											=	new Date(System.currentTimeMillis());  
	  				int year 											=	Calendar.getInstance().get(Calendar.YEAR);
	  				/** -------------- saving Goods Header Table----------------- */
	  				MasterMovementTypeTbl  mmt                          =   null;
	  				MasterStockTypeTbl mst                              =   null; 
	  				MsMatServiceHeaderSpTbl mmsh                	 	=   null;
	  				MasterMaterialGroupSpTbl msmg                  		=   null;
	  				MasterLocationTbl   mlt                             =   null;
	  				MasterUomTbl      mut                               =   null;
	  				MasterVendorTbl   mvt                               =   null;
	  				MasterValuationClassTbl mct                         =   null;
	  				SimpleDateFormat sdf								=	new SimpleDateFormat("dd/MM/yyyy");
					SimpleDateFormat tsdf								=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	  				GoodsReceiveHeaderTbl    goodsHeader                =	new GoodsReceiveHeaderTbl();
	  				GoodsReceiveHeaderTbl gd                            = null;
	  				//goodsheader logic
	  				String id =	request.getParameter("grnid");
	  				goodsHeader.setUpdatedBy(genBy);
	  				goodsHeader.setUpdatedTime(date);
	  				Integer locId=0;
					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId  = user.getMasterLocationTbl().getLocationId();
						MasterLocationTbl m = new MasterLocationTbl();
						m.setLocationId(locId);
						//goodsHeader.setMasterLocationTbl(m);
					}
	  				if(request.getParameter("grnid")!=null && !request.getParameter("grnid").equals("")){
	  					goodsHeader.setMaterialDocumentId(request.getParameter("grnid"));
	  				}
	  				if(request.getParameter("genDate")!=null && !request.getParameter("genDate").equals("")){
	  					goodsHeader.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime")!=null && !request.getParameter("genTime").equals("")){
						goodsHeader.setGeneratedTime(tsdf.parse(request.getParameter("genTime")));
					}
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						goodsHeader.setGeneratedBy(request.getParameter("genBy"));
					}
					if(request.getParameter("documentdate")!=null && !request.getParameter("documentdate").equals("")){
						goodsHeader.setDocumentDate(sdf.parse(request.getParameter("documentdate")));
					}
					if(request.getParameter("postingdate")!=null && !request.getParameter("postingdate").equals("")){
						goodsHeader.setPostingDate(sdf.parse(request.getParameter("postingdate")));
					}
	  				//goodsHeader.setTransactionId("PO");
	  				if(request.getParameter("movementTypeId")!=null && !request.getParameter("movementTypeId").equals("")){
	  					mmt          =   new MasterMovementTypeTbl();
	  					mmt.setMovementTypeId(Integer.parseInt(request.getParameter("movementTypeId")));
	  					goodsHeader.setMasterMovementTypeTbl(mmt);
	  				}else{
	  					goodsHeader.setMasterMovementTypeTbl(mmt);
	  				}
	  				if(request.getParameter("deliveryno")!=null && !request.getParameter("deliveryno").equalsIgnoreCase("")){
	  					goodsHeader.setChallanNo(request.getParameter("deliveryno"));
	  				}
	  				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
	  					goodsHeader.setPaymentMode(request.getParameter("paymentMode"));
	  				}
	  				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
	  					goodsHeader.setRemarks(request.getParameter("remarks").toString().replaceAll("\\r\\n|\\r|\\n", " "));
	  				}
	  				if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equalsIgnoreCase("")){
	  					mvt = new MasterVendorTbl();
	  					mvt.setVendorId(request.getParameter("recvendorid"));
	  				}
	  				goodsHeader.setMasterVendorTbl(mvt);
	  				if(request.getParameter("grandTot")!=null && !request.getParameter("grandTot").equalsIgnoreCase("")){
	  					goodsHeader.setGrossAmount(Double.parseDouble(request.getParameter("grandTot").toString()));
	  				}
	  				if(request.getParameter("disTot")!=null && !request.getParameter("disTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotdisAmt(Double.parseDouble(request.getParameter("disTot").toString()));
	  				}
	  				if(request.getParameter("handlingCharges")!=null && !request.getParameter("handlingCharges").equalsIgnoreCase("")){
	  					goodsHeader.setHandlingCharges(Double.parseDouble(request.getParameter("handlingCharges").toString()));
	  				}
	  				if(request.getParameter("sgstTot")!=null && !request.getParameter("sgstTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotalSgstAmt(Double.parseDouble(request.getParameter("sgstTot").toString()));
	  				}else{
	  					goodsHeader.setTotalSgstAmt(0.00);
	  				}
	  				if(request.getParameter("cgstTot")!=null && !request.getParameter("cgstTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotalCgstAmt(Double.parseDouble(request.getParameter("cgstTot").toString()));
	  				}else{
	  					goodsHeader.setTotalCgstAmt(0.00);
	  				}
	  				if(request.getParameter("igstTot")!=null && !request.getParameter("igstTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotalIgstAmt(Double.parseDouble(request.getParameter("igstTot").toString()));
	  				}else{
	  					goodsHeader.setTotalIgstAmt(0.00);
	  				}
	  				/*if(request.getParameter("vatTot")!=null && !request.getParameter("vatTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotVatAmt(Double.parseDouble(request.getParameter("vatTot").toString()));
	  				}
	  				if(request.getParameter("serviceTot")!=null && !request.getParameter("serviceTot").equalsIgnoreCase("")){
	  					goodsHeader.setTotServiceAmt(Double.parseDouble(request.getParameter("serviceTot").toString()));
	  				}*/
	  				if(request.getParameter("others")!=null && !request.getParameter("others").equalsIgnoreCase("")){
	  					goodsHeader.setFreight(Double.parseDouble(request.getParameter("others").toString()));
	  				}
	  				if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equalsIgnoreCase("")){
	  					goodsHeader.setNetAmt(Double.parseDouble(request.getParameter("totAmt").toString()));
	  				}
	  				if(request.getParameter("grnTotalPrice")!=null && !request.getParameter("grnTotalPrice").equalsIgnoreCase("")){
	  					goodsHeader.setGrnGrossAmount(Double.parseDouble(request.getParameter("grnTotalPrice").toString()));
	  				}
	  				goodsHeader.setInvoiceStatus((byte) 0);
	  				goodsHeader.setIpAddress(Utility.getClientIpAddress(request));
	  				
	  				if(id != null){
				 		gd = (GoodsReceiveHeaderTbl) util.getObject("GoodsReceiveHeaderTbl", "materialDocumentId", id, 0, 0l);
				 		if(gd !=null && gd.getApprovalFlag() != null){
					 		goodsHeader.setApprovalFlag(gd.getApprovalFlag());
					 	}
					 	
					 	if(gd !=null && gd.getDisApprovalFlag() != null){
					 		goodsHeader.setDisApprovalFlag(gd.getDisApprovalFlag());
					 	}
					 	if(gd!=null&& gd.getTransactionId()!=null)
					 		goodsHeader.setTransactionId(gd.getTransactionId());
				 	}
	  			
				 	if(request.getParameter("poId")!=null && !request.getParameter("poId").equals("")){
				 		poId = request.getParameter("poId");
				 	}else{
				 		if(gd!=null && gd.getDocumentId()!=null){
				 			poId = gd.getDocumentId();
				 		}
				 	}
				 	goodsHeader.setDocumentId(poId);
				 	
	  				boolean saveflag	=	util.update(goodsHeader); 
	  				/*** ------------- goods Header update finished------------------- */
	  				//goods line items code
	  				int minNo = 1;
	  				int maxNo = 0;
	  				/*if(request.getParameter("minLineNo")!=null &&! request.getParameter("minLineNo").equals("")){
	  					minNo = Integer.parseInt(request.getParameter("minLineNo"));
	  				}
	  				if(request.getParameter("maxLineNo")!=null &&! request.getParameter("maxLineNo").equals("")){
	  					maxNo = Integer.parseInt(request.getParameter("maxLineNo"));
	  				}*/
	  				if(request.getParameter("goodreceivelength")!=null &&! request.getParameter("goodreceivelength").equals("")){
	  					maxNo = Integer.parseInt(request.getParameter("goodreceivelength"));
	  				}
	  				
	  				if(saveflag){
	  					
						 @SuppressWarnings("unused")
						 GoodsReceiveItemTbl    goodsItem  =   null;
						 MasterStoreTbl    mstt            =   null;
						 Integer lineItemNo=0;
						 for(int i=minNo;i<=maxNo;i++){
							 if(request.getParameter("lineItemNo"+i)!=null && !request.getParameter("lineItemNo"+i).equals("")){
								   lineItemNo = Integer.parseInt(request.getParameter("lineItemNo"+i));
							 }
							 if (request.getParameter("lineNo" + i)	!= null && request.getParameter("lineNo" + i).equals("on")){
								 	double totalQty	=	0.00;
								 	double freeQty	=	0.00;
								 	int pack		=	0;
								 	Integer stid	=	0;
								 	Integer	totQtyWithFreeQty	=	0;
								 	MasterGstTaxTbl sgtt= null;
								 	MasterGstTaxTbl cgtt= null;
								 	MasterGstTaxTbl igtt= null;
								 	String locationId=""; String storeId=""; String matId="";
								 	goodsItem		=	new GoodsReceiveItemTbl();
								 	goodsItem.setGoodsReceiveHeaderTbl(goodsHeader);
								 	
								    goodsItem.setLineItemNo(lineItemNo);
								 	goodsItem.setIsDeleted((byte)0);
								 	goodsItem.setIsApproved((byte)0);
								 	goodsItem.setIsDisApproved((byte)0);
								 	if(request.getParameter("qtyUoE" + i)!=null && !request.getParameter("qtyUoE" + i).equalsIgnoreCase("") ){
								 		goodsItem.setQtyUEntrySkuDeliver(Double.parseDouble(request.getParameter("qtyUoE" + i)));
								 	}
								 	Double totQtyDel	=	0.0;
								 	if(request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered" + i).equalsIgnoreCase("") ){
								 		totQtyDel=Double.parseDouble(request.getParameter("qtyDelivered" + i));
								 		goodsItem.setPoQuantity(totQtyDel);
								 	}else{
								 		goodsItem.setPoQuantity(totQtyDel);
								 	}
								 	if(request.getParameter("pack" + i)!=null && !request.getParameter("pack" +i).equalsIgnoreCase("") ){
								 		pack	=	Integer.parseInt(request.getParameter("pack" + i));
										goodsItem.setPack(pack);									
									}
								 	if(request.getParameter("rate" + i)!=null && !request.getParameter("rate" + i).equalsIgnoreCase("") ){
										goodsItem.setSaleRate(Double.parseDouble(request.getParameter("rate" + i)));
									}else{
										goodsItem.setSaleRate(0.00);
									}
									if(request.getParameter("poAmount" + i)!=null && !request.getParameter("poAmount" + i).equalsIgnoreCase("") ){
										goodsItem.setPoAmount(Double.parseDouble(request.getParameter("poAmount" + i)));
									}
									if(request.getParameter("purcRate" + i)!=null && !request.getParameter("purcRate" + i).equalsIgnoreCase("") ){
										goodsItem.setPurcRate(Double.parseDouble(request.getParameter("purcRate" + i)));
									}
									if(request.getParameter("totQtyWithFreeQty" + i)!=null && !request.getParameter("totQtyWithFreeQty" + i).equalsIgnoreCase("") ){
										//totQtyWithFreeQty	=	Integer.parseInt(request.getParameter("totQtyWithFreeQty" + i));
										goodsItem.setTotQtyReceived(Double.parseDouble(request.getParameter("totQtyWithFreeQty" + i)));
									}
							 		
									if(request.getParameter("qtyreceived" + i)!=null && !request.getParameter("qtyreceived" + i).equalsIgnoreCase("") ){
							 			double	qty			=	Double.parseDouble(request.getParameter("qtyreceived" + i));
							 			//with out free quantity is acctualQty
							 			goodsItem.setAcctualQty(qty);
							 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
							 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
							 			}
							 			//Free qty
							 			goodsItem.setFreeQuantity(freeQty);
							 			totalQty	=	qty+freeQty;
							 			//Total qty with free qunatity 
							 			if(pack>0){
							 				goodsItem.setQtyReceived(totalQty*pack);
							 			}else{
							 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
							 			}
							 		}else{
							 			double	qty			=	0.00;
							 			goodsItem.setAcctualQty(qty);
							 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
							 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
							 			}
							 			goodsItem.setFreeQuantity(freeQty);
							 			totalQty	=	qty+freeQty;
							 			//Total qty with free qunatity 
							 			if(pack>0){
							 				goodsItem.setQtyReceived(totalQty*pack);
							 			}else{
							 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
							 			}
							 		}
							 		if(request.getParameter("stockid" + i)!=null && !request.getParameter("stockid" + i).equalsIgnoreCase("") ){
							 			stid	=	Integer.parseInt(request.getParameter("stockid" + i));
							 			mst 	=   new MasterStockTypeTbl();
							 			mst.setStockTypeId(stid);
							 			goodsItem.setMasterStockTypeTbl(mst);
							 		}else{
							 			goodsItem.setMasterStockTypeTbl(mst);
							 		}
							 		if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("") ){
							 			goodsItem.setBatchNo(request.getParameter("batchNo" + i));
							 		}
							 		if(request.getParameter("mrp" + i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("") ){
							 			goodsItem.setMrp(Double.parseDouble(request.getParameter("mrp" + i)));
							 		}
							 		goodsItem.setAmount(goodsItem.getMrp());
							 		if(request.getParameter("expirydate" + i)!=null && !request.getParameter("expirydate" + i).equalsIgnoreCase("")){
										goodsItem.setExpiryDate(util. convertStringToDateFormat(request.getParameter("expirydate" + i)));
									}
							 		if(request.getParameter("dicountPercentage" + i)!=null && !request.getParameter("dicountPercentage" + i).equalsIgnoreCase("") ){
							 			goodsItem.setDiscountPercentage(Double.parseDouble(request.getParameter("dicountPercentage" + i)));
							 		}
							 		if(request.getParameter("discount" + i)!=null && !request.getParameter("discount" + i).equalsIgnoreCase("") ){
							 			goodsItem.setDiscountAmt(Double.parseDouble(request.getParameter("discount" + i)));
							 		}
								 	if(request.getParameter("sgstid"+i)!=null && !request.getParameter("sgstid"+i).equals("")){
										 sgtt = new MasterGstTaxTbl();
										sgtt.setGstTaxId(Integer.parseInt(request.getParameter("sgstid"+i)));
										goodsItem.setSgstpercentage(sgtt);
									}
							 		if(request.getParameter("Sgstamount" + i)!=null && !request.getParameter("Sgstamount" + i).equalsIgnoreCase("") ){
							 			goodsItem.setSgstamount(Double.parseDouble(request.getParameter("Sgstamount" + i)));
							 		}else{
							 			goodsItem.setSgstamount(0.00);
							 		}
							 		/*if(request.getParameter("Cgstpercentage" + i)!=null && !request.getParameter("Cgstpercentage" + i).equalsIgnoreCase("") ){
							 			goodsItem.setCgstpercentage(Integer.parseInt(request.getParameter("Cgstpercentage" + i)));
							 		}*/
							 		if(request.getParameter("cgstid"+i)!=null && !request.getParameter("cgstid"+i).equals("")){
							 			cgtt  = new MasterGstTaxTbl();
							 			cgtt.setGstTaxId(Integer.parseInt(request.getParameter("cgstid"+i)));
										goodsItem.setCgstpercentage(cgtt);
									}
							 		
							 		if(request.getParameter("Cgstamount" + i)!=null && !request.getParameter("Cgstamount" + i).equalsIgnoreCase("") ){
							 			goodsItem.setCgstamount(Double.parseDouble(request.getParameter("Cgstamount" + i)));
							 		}else{
							 			goodsItem.setCgstamount(0.00);
							 		}
							 		/*if(request.getParameter("Igstpercentage" + i)!=null && !request.getParameter("Igstpercentage" + i).equalsIgnoreCase("") ){
							 			goodsItem.setIgstpercentage(Integer.parseInt(request.getParameter("Igstpercentage" + i)));
							 		}*/
							 		if(request.getParameter("igstid"+i)!=null && !request.getParameter("igstid"+i).equals("")){
							 			igtt  = new MasterGstTaxTbl();
							 			igtt.setGstTaxId(Integer.parseInt(request.getParameter("igstid"+i)));
										goodsItem.setIgstpercentage(igtt);
									}
							 		if(request.getParameter("Igstamount" + i)!=null && !request.getParameter("Igstamount" + i).equalsIgnoreCase("") ){
							 			goodsItem.setIgstamount(Double.parseDouble(request.getParameter("Igstamount" + i)));
							 		}else{
							 			goodsItem.setIgstamount(0.00);
							 		}
							 		/*if(request.getParameter("vatPercentage" + i)!=null && !request.getParameter("vatPercentage" + i).equalsIgnoreCase("") ){
							 			goodsItem.setVatPercentage(Double.parseDouble(request.getParameter("vatPercentage" + i)));
							 		}
							 		if(request.getParameter("vatPrice" + i)!=null && !request.getParameter("vatPrice" + i).equalsIgnoreCase("") ){
							 			goodsItem.setVatPrice(Double.parseDouble(request.getParameter("vatPrice" + i)));
							 		}
							 		
							 		if(request.getParameter("serviceTaxPercentage" + i)!=null && !request.getParameter("serviceTaxPercentage" + i).equalsIgnoreCase("") ){
							 			goodsItem.setServiceTaxPercentage(Double.parseDouble(request.getParameter("serviceTaxPercentage" + i)));
							 		}
							 		if(request.getParameter("serviceTaxAmt" + i)!=null && !request.getParameter("serviceTaxAmt" + i).equalsIgnoreCase("") ){
							 			goodsItem.setServiceTaxAmt(Double.parseDouble(request.getParameter("serviceTaxAmt" + i)));
							 		}*/
							 		//double avarageAmountPerQty         =   0;
							 		if(request.getParameter("matId"+ i)!=null && !request.getParameter("matId"+ i).equals("")){
							 			matId = request.getParameter("matId"+ i);
							 			mmsh   =   new MsMatServiceHeaderSpTbl();
							 			mmsh.setMaterialServiceSpId(matId);
							 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
							 		}else{
							 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
							 		}
							 		if(request.getParameter("materialdesc"+ i)!=null && !request.getParameter("materialdesc"+ i).equals("")){
							 			goodsItem.setMaterialServiceDesc(request.getParameter("materialdesc"+ i));
							 		}
							 		if(request.getParameter("materialGroup"+ i)!=null && !request.getParameter("materialGroup"+ i).equals("")){
							 			msmg    =   new MasterMaterialGroupSpTbl();
							 			msmg.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroup"+ i)));
							 			goodsItem.setMasterMaterialGroupSpTbl(msmg); 
							 		}
							 		if(request.getParameter("locationid"+ i)!=null && !request.getParameter("locationid"+ i).equals("")){
							 			locationId = request.getParameter("locationid"+ i);
							 			mlt    =   new MasterLocationTbl();
							 			mlt.setLocationId(Integer.parseInt(locationId));
							 			goodsItem.setMasterLocationTbl(mlt);
							 		}
							 		/*if(request.getParameter("quantityOrdered"+ i)!=null && !request.getParameter("quantityOrdered"+ i).equals("")){
							 			goodsItem.setPoQuantity(Double.parseDouble(request.getParameter("quantityOrdered"+ i)));
							 		}*/
							 		if(request.getParameter("uom"+ i)!=null && !request.getParameter("uom"+ i).equals("")){
							 			mut   =   new MasterUomTbl();
							 			mut.setUomId(Integer.parseInt(request.getParameter("uom"+ i)));
							 			goodsItem.setMasterUomTbl(mut);
							 		}
							 		if(request.getParameter("storeId"+ i)!=null && !request.getParameter("storeId"+ i).equals("")){
							 			storeId = request.getParameter("storeId"+ i);
							 			mstt      =   new MasterStoreTbl();
							 			mstt.setStoreId(Integer.parseInt(storeId));
							 			goodsItem.setMasterStoreTbl(mstt);
							 		}
							 		if(request.getParameter("vendorId"+ i)!=null && !request.getParameter("vendorId"+ i).equals("")){
							 			mvt   =   new MasterVendorTbl();
							 			mvt.setVendorId(request.getParameter("vendorId"+ i));
							 			goodsItem.setMasterVendorTbl(mvt);
							 		}
							 		if(request.getParameter("valuationClassId"+ i)!=null && !request.getParameter("valuationClassId"+ i).equals("")){
							 			mct   =   new MasterValuationClassTbl();
							 			mct.setValuationClassId(Integer.parseInt(request.getParameter("valuationClassId"+ i)));
							 		}else{
							 			mct   =   new MasterValuationClassTbl();
							 			mct.setValuationClassId(1001);
							 		}
							 		goodsItem.setMasterValuationClassTbl(mct);
							 		goodsItem.setQtyDeliverd(0.00);
							 		goodsItem.setStatus("open");
							 		goodsItem.setReturnFlag((byte)0);
							 		goodsItem.setReturnQty(0.00);
							 		goodsItem.setDateOfProduction(util.convertStringToDateFormat(request.getParameter("dateofpro" + i)));
							 		updateFlag = util.update(goodsItem);
							 	
							 		/*	MsMatServiceHeaderSpTbl msmatService = dao.updateStandardPrice(matId);
								 		if(msmatService!=null){
								 			msmatService.setStandaredPrice(avarageAmountPerQty);
								 			util.update(msmatService);
								 		}	
							 		
							 		//here receiving qty may be less than po qty
							 		if(goodsItem.getAcctualQty()!=null && (goodsItem.getAcctualQty()<= totQtyDel)){
							 			dao.updatePurchaseOrderFlag(i,poId);
							 		}
							 		// goods Items saving completed 
							 		ArrayList<PurchaseOrderItemTbl> list1	=   null;
									ArrayList<MasterMaterialStoreTbl> list2 =   null;
									ArrayList<MsMatServiceHeaderSpTbl> list3=   null;
									list1		=	dao.getPurchaseOrderItem(poId, i); 
								if(list1!=null && list1.size()>=0){
										int itemcatno 					=	0;		
								 		String matserviceid             =   "";
										String price_control 			=	"";
										double mov_price 				=	0;
										int  std_price 					= 	0 ;
										int  act_price 					=	0;
										int unres 						=	0;
										int qly 						=	0;
										int con_unres 					= 	0;
										int con_qly 					= 	0;
										int totqty 						=	0;
										double totprice 				=	0;
										double matprice					=	0;
										Iterator<PurchaseOrderItemTbl> it1     =	list1.iterator();
										while(it1.hasNext()){
											PurchaseOrderItemTbl pu    = (PurchaseOrderItemTbl) it1.next();
											if(pu.getMasterItemCategoryTbl()!=null){
												itemcatno     =	pu.getMasterItemCategoryTbl().getItemCategoryId();
											}
											matserviceid      = pu.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
											if(pu.getPrice()!=null){
												matprice          =	pu.getPrice();
											}
										}
										list2				 = dao.getMaterialStore(matserviceid, locationId, storeId);
										if(list2!=null && list2.size()>0){
											Iterator<MasterMaterialStoreTbl> it2   = list2.iterator();
											while(it2.hasNext()){
												MasterMaterialStoreTbl mms   = (MasterMaterialStoreTbl) it2.next();
												if(mms.getTotalStock()!=null){
													totqty 				   =  mms.getTotalStock() ;
												}	
												if(mms.getStoreStockInUnrestricted()!=null){
													unres 				   =  mms.getStoreStockInUnrestricted();
												}
												if(mms.getStoreStockInQuality()!=null){
													qly 				   =  mms.getStoreStockInQuality();
												}	
												if(mms.getStoreStockInConsignmentUnrestricted()!=null){
													con_unres 			   =  mms.getStoreStockInConsignmentUnrestricted();
												}	
												if(mms.getStoreStockInConsignmentQuality()!=null){
													con_qly 			   =  mms.getStoreStockInConsignmentQuality();
												}	
											}
											list2.clear();
										}	
										list3    = dao.getMasterMaterialServiceHeader(matserviceid);
										if(list3!=null && list3.size()>0){
											Iterator<MsMatServiceHeaderSpTbl> i4      =	list3.iterator();
											while(i4.hasNext()){
												MsMatServiceHeaderSpTbl mmsht=(MsMatServiceHeaderSpTbl)i4.next();
												if(mmsht.getPriceControl()!=null && mmsht.getPriceControl().equalsIgnoreCase("")){
													price_control 			=  mmsht.getPriceControl(); 
												}
												if(mmsht.getMovingPrice()!=null && !mmsht.getMovingPrice().equals("")){
													mov_price               =  mmsht.getMovingPrice();
												}
											}
											list3.clear();
										}
										if (price_control.equalsIgnoreCase("Moving Average Price")|| price_control.equalsIgnoreCase("price_control")) {
											act_price 				=	(int) mov_price;
										} else {
											act_price 				=	std_price;
										}
										
										if (itemcatno == 1001) {
											if (stid == 1001) {
													con_unres += totalQty;
											} else {
													con_qly += totalQty;
											}
										} else {
											if (stid == 1001) {
												unres += totalQty;
											} else {
												qly += totalQty;
											}
										}
										totqty 							=	totqty + (int)totalQty;
										totprice 						=	(act_price * (unres + qly));
										double valuenew					=	0;
										double pricenew					=	0;
						 				valuenew						=	totprice+(matprice*totalQty)	;
									
										pricenew						=	 valuenew;
										if(totalQty>0){
											pricenew					=	(valuenew/totalQty);
										}
										totprice						=	(pricenew * (unres + qly));
										dao.getUpdateMasterMaterialStore(totqty,unres,qly,con_unres,con_qly,totprice,matserviceid,storeId);
										log.info(" ----------------Master Material Store table saving DONE  ----------");
										dao.getUpdateMasterMaterialGeneral(unres,qly,con_unres,con_qly,totprice,matserviceid,locationId);
										log.info(" ----------------Master Material General table  in Saving DONE ----------");
										String	batchNo	=	"";	
										if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equals("")){
											batchNo			=	request.getParameter("batchNo" + i);	
										}
										
										String finalexpDate =	"";
										if(request.getParameter("expirydate"+i)!=null && !request.getParameter("expirydate"+ i).equals("")){
											String expdate = request.getParameter("expirydate"+ i);
											SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
											SimpleDateFormat sdf2   = new SimpleDateFormat("dd/MM/yyyy");
											Date   expDate          = sdf2.parse(expdate);
										    finalexpDate            = sdf1.format(expDate);									         										          
										}
										
										InventoryBatchTbl inventory 		=	null;
										InventoryBatchTbl inventorybatch	=	null;
									
										Double originalMrp = Double.parseDouble(request.getParameter("hmrp" + i));
										String originalBatchNo = request.getParameter("hbatchNo" + i);
										String originalexpDate =	"";
										if(request.getParameter("hexpirydate"+i)!=null && !request.getParameter("hexpirydate"+ i).equals("")){
											String expdate = request.getParameter("hexpirydate"+ i);
											SimpleDateFormat  sdf1  = new SimpleDateFormat("dd-MMM-yy"); 
											SimpleDateFormat sdf2   = new SimpleDateFormat("dd/MM/yyyy");
											Date   expDate          = sdf2.parse(expdate);
											originalexpDate            = sdf1.format(expDate);									         										          
										}
										//flagForInventory   = dao.inventoryUpdate(id,goodsItem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),goodsItem.getMasterStoreTbl().getStoreId().toString(),goodsItem.getBatchNo(),finalexpDate,goodsItem.getMrp());
										flagForInventory   = dao.inventoryUpdate(goodsItem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),goodsItem.getBatchNo(),finalexpDate,goodsItem.getMrp(),originalMrp,originalBatchNo,originalexpDate);*/
										
									//}      
							   }else{
								   //update the delete flag to delete
								   
								   	goodsItem =	dao.getGRItemByDocumentIdAndLineItem(goodsHeader,lineItemNo);
								   	if(goodsItem!=null){
								   		goodsItem.setIsDeleted((byte)1);
								   		updateFlag = util.update(goodsItem);
								   	}
							   }
						 } // end of for loop
						 //}// End of while loop
					 //}// End of goods Item List
					if(updateFlag){
						request.setAttribute("mess","Successfully Updated With Material Documentid:" + id);
					}
					// String updateMethod ="updateMethod";
					 rectId	=	dao.printForDirectGoodsReceive(id,request);
					 request.setAttribute("grnothersreceiptId", rectId);
				}//saveflag
	  			}else{ //token if
	  				request.setAttribute("status","resubmit");
	  				return mapping.findForward("reSubmit");
	  			}		
	  		} catch (Exception e) {
	  			util.printStackTraceMessage(e);
	  			log.error(e);
	  		}
	  	  return mapping.findForward("success");	
	 }
	 
	 	public ActionForward searchDirectGRN(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			Collection<GoodsReceiveHeaderTbl> list		=	new ArrayList<GoodsReceiveHeaderTbl>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchDirectGoods(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				for(GoodsReceiveHeaderTbl l : list) {
					JsonArray row 						= 	new JsonArray();
					row.add(new JsonPrimitive(l.getMaterialDocumentId()));
					if(l.getGeneratedDate()!=null){
						String date						=	util.convertDateFormat(l.getGeneratedDate());
						row.add(new JsonPrimitive(date));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getChallanNo()!=null){
						row.add(new JsonPrimitive(l.getChallanNo()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l.getDocumentId()!=null) {
						row.add(new JsonPrimitive(l.getDocumentId()));
						//System.out.println("*****************************"+l.getDocumentId());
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
	 	public ActionForward fetchDirectGRN(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			try{
				ArrayList grnItemList 					= 	new ArrayList();
				String grnID 							= 	request.getParameter("grnid");
				GoodsReceiveHeaderTbl grnbean 			= 	new GoodsReceiveHeaderTbl();
				grnbean									=	dao.searchGoodsReceiveHeader(grnID);
				grnItemList								=	dao.searchDirectGoodsReceiveItemList(grnID);
				if(grnItemList.size()>0){
					request.setAttribute("grnbean",grnbean);
					request.setAttribute("GRNList", grnItemList);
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
	 	public ActionForward saveGoodsReceiveApproveOthers(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception {
 	 	  	log.info("---------  saveGoodsReceiveApproveOthers------------------");
 	 	  	
 	 		log.info("In save method");
 	 		String rectId		=	"";
 	 		String rectIdothers = "";
 	 		String EmpCode      =   "";
 	 		try {
 	 			TokenProcessor tp		=	TokenProcessor.getInstance();
 	 			if(tp.isTokenValid(request,true)) {
 	 				GoodsInventoryReceivedInputVO bean  	=	(GoodsInventoryReceivedInputVO) form;
 	 				HttpSession session		=	request.getSession(false);
 	 				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
 	 				String genBy				=	user.getUserName()+"-";
 	 				if(user.getEmpDetailsTbl()!=null ){
 	 					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
 	 				}
 	 				Date date											=	new Date(System.currentTimeMillis());  
 	 				int year 											=	Calendar.getInstance().get(Calendar.YEAR);
 	 				/** -------------- saving Goods Header Table----------------- */
 	 				MasterMovementTypeTbl  mmt                          =   null;
 	 				MasterStockTypeTbl mst                              =   null; 
 	 				MsMatServiceHeaderSpTbl mmsh                	 	=   null;
 	 				MasterMaterialGroupSpTbl msmg                  		=   null;
 	 				MasterLocationTbl   mlt                             =   null;
 	 				MasterUomTbl      mut                               =   null;
 	 				MasterVendorTbl   mvt                               =   null;
 	 				MasterValuationClassTbl mct                         =   null;
 	 				String	grnId	=	"";
 	 				String poId = "0";
 	 				GoodsReceiveHeaderTbl    goodsHeader                =	new GoodsReceiveHeaderTbl();
 	 				Integer locId=0;
 					if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
 						locId  = user.getMasterLocationTbl().getLocationId();
 						MasterLocationTbl m = new MasterLocationTbl();
 						m.setLocationId(locId);
 						//goodsHeader.setMasterLocationTbl(m);
 					}
 	 				/*if(request.getParameter("materialDocumentId")!=null && !request.getParameter("materialDocumentId").equalsIgnoreCase("")){
 	 					grnId	=	request.getParameter("materialDocumentId").toString();
 	 					goodsHeader.setMaterialDocumentId(grnId);
 	 				}*/
 					
 	 				if(bean.getMaterialdocid()!=null &  !bean.getMaterialdocid().toString().equals("")){
 	 					grnId	=	bean.getMaterialdocid();
 	 					goodsHeader.setMaterialDocumentId(grnId);
 	 				}
 	 				if(bean.getPoid()!=null && !bean.getPoid().equalsIgnoreCase("")){
 	 					goodsHeader.setDocumentId(bean.getPoid());
 	 					poId = bean.getPoid();
 	 				}else{
 	 					goodsHeader.setDocumentId("0");
 	 				}
 	 				//goodsHeader.setTransactionId("PO");
 	 				goodsHeader.setDocumentDate(date);
 	 				goodsHeader.setPostingDate(date);
 	 				GoodsReceiveHeaderTbl grht=	(GoodsReceiveHeaderTbl)util.getObject("GoodsReceiveHeaderTbl","materialDocumentId", grnId, 0, 0);
 	 				if(grht!=null){
 	 					goodsHeader.setGeneratedBy(grht.getGeneratedBy());
 	 					goodsHeader.setGeneratedDate(grht.getGeneratedDate());
 	 					goodsHeader.setGeneratedTime(grht.getGeneratedTime());
 	 					goodsHeader.setTransactionId(grht.getTransactionId()!=null ? grht.getTransactionId() : null);
 	 				}
 	 				goodsHeader.setApprovedDate(date);
 	 				goodsHeader.setApprovedTime(date);
 	 				goodsHeader.setApprovedBy(genBy);
 	 				goodsHeader.setApprovalFlag((byte)0);//SETTING THIS TO ZERO AS WE HAVING PATIAL APPROVAL FUNCTIONALITY, LATER WILL UPDATE ONCE ALL ARE EITHER APPROVED/DISAPPROVED
 	 				goodsHeader.setDisApprovalFlag((byte)0);
 	 				if(bean.getMovementTypeId()!=null){
 	 					mmt          =   new MasterMovementTypeTbl();
 	 					mmt.setMovementTypeId(Integer.parseInt(bean.getMovementTypeId()));
 	 					goodsHeader.setMasterMovementTypeTbl(mmt);
 	 				}else{
 	 					goodsHeader.setMasterMovementTypeTbl(mmt);
 	 				}
 	 				if(request.getParameter("refDocType")!=null && !request.getParameter("refDocType").equalsIgnoreCase("")){
 	 					goodsHeader.setRefDocType(request.getParameter("refDocType"));
 	 				}
 	 				if(request.getParameter("deliveryno")!=null && !request.getParameter("deliveryno").equalsIgnoreCase("")){
 	 					goodsHeader.setChallanNo(request.getParameter("deliveryno"));
 	 				}
 	 				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equalsIgnoreCase("")){
 	 					goodsHeader.setPaymentMode(request.getParameter("paymentMode"));
 	 				}
 	 				if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
 	 					goodsHeader.setRemarks(request.getParameter("remarks").toString());
 	 				}
 	 				boolean partiallApprovedFlag = dao.checkIsAnyItemApproved(grnId);
 	 				Double grossAmt = 0d;
 					Double disAmt = 0d;
 					Double cgstAmt = 0d;
 					Double sgstAmt = 0d;
 					Double igstAmt = 0d;
 					Double netAmt = 0d;
 					Double grnGrossAmt = 0d;
 	 				if(partiallApprovedFlag){
 	 					if(grht.getGrossAmount()!=null)
 	 						grossAmt = grht.getGrossAmount();
 	 					if(grht.getTotdisAmt()!=null)
 	 						disAmt = grht.getTotdisAmt();
 	 					if(grht.getTotalCgstAmt()!=null)
 	 						cgstAmt = grht.getTotalCgstAmt();
 	 					if(grht.getTotalSgstAmt()!=null)
 	 						sgstAmt = grht.getTotalSgstAmt();
 	 					if(grht.getTotalIgstAmt()!=null)
 	 						igstAmt = grht.getTotalIgstAmt();
 	 					/*if(grht.getNetAmt()!=null)
 	 						netAmt = grht.getNetAmt();*/
 	 					if(grht.getGrnGrossAmount()!=null)
 	 						grnGrossAmt = grht.getGrnGrossAmount();
 	 				}
 					if(request.getParameter("grandTot")!=null && !request.getParameter("grandTot").equalsIgnoreCase("")){
 	 					goodsHeader.setGrossAmount(grossAmt + Double.parseDouble(request.getParameter("grandTot").toString()));
 	 				}else{
 	 					goodsHeader.setGrossAmount(grossAmt);
 	 				}
 	 				if(request.getParameter("disTot")!=null && !request.getParameter("disTot").equalsIgnoreCase("")){
 	 					goodsHeader.setTotdisAmt(disAmt + Double.parseDouble(request.getParameter("disTot").toString()));
 	 				}else{
 	 					goodsHeader.setTotdisAmt(disAmt);
 	 				}
 	 				if(request.getParameter("sgstTot")!=null && !request.getParameter("sgstTot").equalsIgnoreCase("")){
 	  					goodsHeader.setTotalSgstAmt(sgstAmt + Double.parseDouble(request.getParameter("sgstTot").toString()));
 	  				}else{
 	  					goodsHeader.setTotalSgstAmt(sgstAmt);
 	  				}
 	  				if(request.getParameter("cgstTot")!=null && !request.getParameter("cgstTot").equalsIgnoreCase("")){
 	  					goodsHeader.setTotalCgstAmt(cgstAmt + Double.parseDouble(request.getParameter("cgstTot").toString()));
 	  				}else{
 	  					goodsHeader.setTotalCgstAmt(cgstAmt);
 	  				}
 	  				if(request.getParameter("igstTot")!=null && !request.getParameter("igstTot").equalsIgnoreCase("")){
 	  					goodsHeader.setTotalIgstAmt(igstAmt + Double.parseDouble(request.getParameter("igstTot").toString()));
 	  				}else{
 	  					goodsHeader.setTotalIgstAmt(igstAmt);
 	  				}
 	  				
 	 				if(request.getParameter("grnTotalPrice")!=null && !request.getParameter("grnTotalPrice").equalsIgnoreCase("")){
 	 					goodsHeader.setGrnGrossAmount(grnGrossAmt + Double.parseDouble(request.getParameter("grnTotalPrice").toString()));
 	 				}else{
 	 					goodsHeader.setGrnGrossAmount(grnGrossAmt);
 	 				}
 	 				if(request.getParameter("handlingCharges")!=null && !request.getParameter("handlingCharges").equalsIgnoreCase("")){
 	 					goodsHeader.setHandlingCharges(Double.parseDouble(request.getParameter("handlingCharges").toString()));
 	 				}
 	 				
 	 				if(request.getParameter("others")!=null && !request.getParameter("others").equalsIgnoreCase("")){
 	 					goodsHeader.setFreight(Double.parseDouble(request.getParameter("others").toString()));
 	 				}
 	 				/*if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equalsIgnoreCase("")){
 	 					goodsHeader.setNetAmt(netAmt + Double.parseDouble(request.getParameter("totAmt").toString()));
 	 				}else{
 	 					goodsHeader.setNetAmt(netAmt);
 	 				}*/
 	 				
 	 				Double afterDisc = goodsHeader.getGrossAmount()-goodsHeader.getTotdisAmt();
 	 				Double gstAmt = goodsHeader.getTotalCgstAmt()+goodsHeader.getTotalSgstAmt()+goodsHeader.getTotalIgstAmt();
 	 				
 	 				
 	 				netAmt = afterDisc + gstAmt + ( goodsHeader.getHandlingCharges()!=null ? goodsHeader.getHandlingCharges():0 )+ (goodsHeader.getFreight()!=null ? goodsHeader.getFreight() : 0);
 	 				goodsHeader.setNetAmt(netAmt);
 		 				
 	 				MasterVendorTbl	vendorObj	=	null;
 	 				if(request.getParameter("recvendorid")!=null && !request.getParameter("recvendorid").equals("")){
 	 					//vendorObj	=	(MasterVendorTbl)util.getObject("MasterVendorTbl", "vendorId", request.getParameter("recvendorid").toString(), 0,0);
 	 					vendorObj = new MasterVendorTbl();
 	 					vendorObj.setVendorId(request.getParameter("recvendorid"));
 	 					goodsHeader.setMasterVendorTbl(vendorObj);
 	 				}
 	 				goodsHeader.setInvoiceStatus((byte) 0);
 	 				goodsHeader.setIpAddress(Utility.getClientIpAddress(request));
 	 				boolean updateFlag	=	util.update(goodsHeader);
 	 				if(updateFlag){
 	 					Random random = new Random();
 	 					int random4Digits = random.nextInt(9000)+1000;

 	 					ArrayList<GoodsInventoryReceivedInputVO> goodsItemList		=	null;
 	 					if (session.getAttribute("grnApproval") != null) {
 	 						goodsItemList 								=	(ArrayList<GoodsInventoryReceivedInputVO>) session.getAttribute("grnApproval");
 	 					}
 	 					if(goodsItemList!=null && goodsItemList.size()>0){
 	 						@SuppressWarnings("unused")
 	 						GoodsReceiveItemTbl    goodsItem           =   null;
 	 						Iterator<GoodsInventoryReceivedInputVO> it =	goodsItemList.iterator();
 	 						int i=1;
 	 						while(it.hasNext()){
 	 							MasterStoreTbl    mstt           =   null;
 	 							
 	 							Integer lineItemNo = 0;
 	 							if(request.getParameter("lineItemNo"+i)!=null && !request.getParameter("lineItemNo"+i).equals("")){
 	 								lineItemNo = Integer.parseInt(request.getParameter("lineItemNo"+i));
 	 							}
 	 							GoodsInventoryReceivedInputVO viVO1 	=	(GoodsInventoryReceivedInputVO) it.next();
 	 							if (request.getParameter("lineNo" + i)	!= null && request.getParameter("lineNo" + i).equals("on")){
 	 								double totalQty	=	0.00;
 	 								double freeQty	=	0.00;
 	 								int pack		=	0;
 	 								Integer stid	=	0;
 	 								Integer	totQtyWithFreeQty	=	0;
 	 								MasterGstTaxTbl sgtt= null;
 									MasterGstTaxTbl cgtt= null;
 									MasterGstTaxTbl igtt= null;
 	 								goodsItem		=	new GoodsReceiveItemTbl();
 	 								goodsItem.setGoodsReceiveHeaderTbl(goodsHeader);
 	 								goodsItem.setLineItemNo(lineItemNo);
 	 								
 	 								goodsItem.setIsDeleted((byte)0);
 	 								goodsItem.setIsDisApproved((byte)0);
 	 								goodsItem.setIsApproved((byte)1);
 	 								goodsItem.setApprovedBy(genBy);
 	 								goodsItem.setApprovedDateTime(date);
 	 								goodsItem.setRandomApprovedNo(random4Digits);
 	 								if(request.getParameter("qtyUoE" + i)!=null && !request.getParameter("qtyUoE" + i).equalsIgnoreCase("") ){
 	 									goodsItem.setQtyUEntrySkuDeliver(Double.parseDouble(request.getParameter("qtyUoE" + i)));
 	 								}

 									if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
 										locId  = user.getMasterLocationTbl().getLocationId();
 										MasterLocationTbl m = new MasterLocationTbl();
 										m.setLocationId(locId);
 										goodsItem.setMasterLocationTbl(m);
 									}           
 	 								Double totQtyDel	=	0.0;
 	 								if(request.getParameter("qtyDelivered" + i)!=null && !request.getParameter("qtyDelivered" + i).equalsIgnoreCase("") ){
 	 							 		totQtyDel=Double.parseDouble(request.getParameter("qtyDelivered" + i));
 	 							 		goodsItem.setPoQuantity(totQtyDel);
 	 							 	}else{
 	 							 		goodsItem.setPoQuantity(totQtyDel);
 	 							 	}
 	 							 	if(request.getParameter("pack" + i)!=null && !request.getParameter("pack" +i).equalsIgnoreCase("") ){
 	 							 		pack	=	Integer.parseInt(request.getParameter("pack" + i));
 	 									goodsItem.setPack(pack);									
 	 								}
 	 							 	if(request.getParameter("rate" + i)!=null && !request.getParameter("rate" + i).equalsIgnoreCase("") ){
 	 									goodsItem.setSaleRate(Double.parseDouble(request.getParameter("rate" + i)));
 	 								}else{
 	 									goodsItem.setSaleRate(0.00);
 	 								}
 	 								if(request.getParameter("poAmount" + i)!=null && !request.getParameter("poAmount" + i).equalsIgnoreCase("") ){
 	 									goodsItem.setPoAmount(Double.parseDouble(request.getParameter("poAmount" + i)));
 	 								}
 	 								if(request.getParameter("purcRate" + i)!=null && !request.getParameter("purcRate" + i).equalsIgnoreCase("") ){
 	 									goodsItem.setPurcRate(Double.parseDouble(request.getParameter("purcRate" + i)));
 	 								}
 	 								if(request.getParameter("totQtyWithFreeQty" + i)!=null && !request.getParameter("totQtyWithFreeQty" + i).equalsIgnoreCase("") ){
 	 									totQtyWithFreeQty	=	Integer.parseInt(request.getParameter("totQtyWithFreeQty" + i).toString());
 	 									goodsItem.setTotQtyReceived(Double.parseDouble(request.getParameter("totQtyWithFreeQty" +i)));
 	 								}
 	 								if(request.getParameter("qtyreceived" + i)!=null && !request.getParameter("qtyreceived" +i).equalsIgnoreCase("") ){
 	 						 			double	qty			=	Double.parseDouble(request.getParameter("qtyreceived" + i));
 	 						 			//with out free quantity is acctualQty
 	 						 			goodsItem.setAcctualQty(qty);
 	 						 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
 	 						 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
 	 						 			}
 	 						 			//Free qty
 	 						 			goodsItem.setFreeQuantity(freeQty);
 	 						 			totalQty	=	qty+freeQty;
 	 						 			//Total qty with free qunatity 
 	 						 			if(pack>0){
 	 						 				goodsItem.setQtyReceived(totalQty*pack);
 	 						 			}else{
 	 						 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
 	 						 			}
 	 						 		}else{
 	 						 			double	qty			=	0.00;
 	 						 			goodsItem.setAcctualQty(qty);
 	 						 			if(request.getParameter("freeQuantity" + i)!=null && !request.getParameter("freeQuantity" + i).equalsIgnoreCase("") ){
 	 						 				freeQty	=	Double.parseDouble(request.getParameter("freeQuantity" + i));
 	 						 			}
 	 						 			goodsItem.setFreeQuantity(freeQty);
 	 						 			totalQty	=	qty+freeQty;
 	 						 			//Total qty with free qunatity 
 	 						 			if(pack>0){
 	 						 				goodsItem.setQtyReceived(totalQty*pack);
 	 						 			}else{
 	 						 				goodsItem.setQtyReceived(Double.parseDouble(goodsItem.getTotQtyReceived().toString()));
 	 						 			}
 	 						 		}
 	 						 		if(request.getParameter("stockid" + i)!=null && !request.getParameter("stockid" + i).equalsIgnoreCase("") ){
 	 						 			stid	=	Integer.parseInt(request.getParameter("stockid" + i));
 	 						 			mst 	=   new MasterStockTypeTbl();
 	 						 			mst.setStockTypeId(stid);
 	 						 			goodsItem.setMasterStockTypeTbl(mst);
 	 						 		}else{
 	 						 			goodsItem.setMasterStockTypeTbl(mst);
 	 						 		}
 	 						 		if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" + i).equalsIgnoreCase("") ){
 	 						 			goodsItem.setBatchNo(request.getParameter("batchNo" + i));
 	 						 		}
 	 						 		if(request.getParameter("mrp" +i)!=null && !request.getParameter("mrp" + i).equalsIgnoreCase("") ){
 	 						 			goodsItem.setMrp(Double.parseDouble(request.getParameter("mrp" + i)));
 	 						 		}
 	 						 		goodsItem.setAmount(goodsItem.getMrp());
 	 						 		if(request.getParameter("expirydate" + i)!=null && !request.getParameter("expirydate" + i).equalsIgnoreCase("")){
 	 									goodsItem.setExpiryDate(util. convertStringToDateFormat(request.getParameter("expirydate" + i)));
 	 								}
 	 						 		if(request.getParameter("dicountPercentage" + i)!=null && !request.getParameter("dicountPercentage" + i).equalsIgnoreCase("") ){
 	 						 			goodsItem.setDiscountPercentage(Double.parseDouble(request.getParameter("dicountPercentage" + i)));
 	 						 		}
 	 						 		if(request.getParameter("discount" + i)!=null && !request.getParameter("discount" + i).equalsIgnoreCase("") ){
 	 						 			goodsItem.setDiscountAmt(Double.parseDouble(request.getParameter("discount" + i)));
 	 						 		}
 	 						 		if(request.getParameter("vatPercentage" + i)!=null && !request.getParameter("vatPercentage" + i).equalsIgnoreCase("") ){
 	 						 			goodsItem.setVatPercentage(Double.parseDouble(request.getParameter("vatPercentage" + i)));
 	 						 		}
 	 						 		if(request.getParameter("vatPrice" + i)!=null && !request.getParameter("vatPrice" + i).equalsIgnoreCase("") ){
 	 						 			goodsItem.setVatPrice(Double.parseDouble(request.getParameter("vatPrice" + i)));
 	 						 		}
 	 						 		
 	 						 		if(request.getParameter("serviceTaxPercentage" + i)!=null && !request.getParameter("serviceTaxPercentage" + i).equalsIgnoreCase("") ){
 	 						 			goodsItem.setServiceTaxPercentage(Double.parseDouble(request.getParameter("serviceTaxPercentage" + i)));
 	 						 		}
 	 						 		if(request.getParameter("serviceTaxAmt" + i)!=null && !request.getParameter("serviceTaxAmt" + i).equalsIgnoreCase("") ){
 	 						 			goodsItem.setServiceTaxAmt(Double.parseDouble(request.getParameter("serviceTaxAmt" + i)));
 	 						 		}
 	 						 		if(request.getParameter("sgstid"+i)!=null && !request.getParameter("sgstid"+i).equals("")){
 											 sgtt = new MasterGstTaxTbl();
 											sgtt.setGstTaxId(Integer.parseInt(request.getParameter("sgstid"+i)));
 											goodsItem.setSgstpercentage(sgtt);
 										}
 	 						 		/*if(request.getParameter("Sgstpercentage" + viVO1.getLineId())!=null && !request.getParameter("Sgstpercentage" + viVO1.getLineId()).equalsIgnoreCase("") ){
 								 			goodsItem.setSgstpercentage(Integer.parseInt(request.getParameter("Sgstpercentage" + viVO1.getLineId())));
 								 		}*/
 								 		if(request.getParameter("Sgstamount" + i)!=null && !request.getParameter("Sgstamount" + i).equalsIgnoreCase("") ){
 								 			goodsItem.setSgstamount(Double.parseDouble(request.getParameter("Sgstamount" + i)));
 								 		}else{
 								 			goodsItem.setSgstamount(0.00);
 								 		}
 								 		/*if(request.getParameter("Cgstpercentage" + viVO1.getLineId())!=null && !request.getParameter("Cgstpercentage" + viVO1.getLineId()).equalsIgnoreCase("") ){
 								 			goodsItem.setCgstpercentage(Integer.parseInt(request.getParameter("Cgstpercentage" + viVO1.getLineId())));
 								 		}*/
 								 		if(request.getParameter("Cgstamount" + i)!=null && !request.getParameter("Cgstamount" + i).equalsIgnoreCase("") ){
 								 			goodsItem.setCgstamount(Double.parseDouble(request.getParameter("Cgstamount" + i)));
 								 		}else{
 								 			goodsItem.setCgstamount(0.00);
 								 		}
 								 		if(request.getParameter("cgstid"+i)!=null && !request.getParameter("cgstid"+i).equals("")){
 									 			cgtt  = new MasterGstTaxTbl();
 									 			cgtt.setGstTaxId(Integer.parseInt(request.getParameter("cgstid"+i)));
 												goodsItem.setCgstpercentage(cgtt);
 											}
 								 		/*if(request.getParameter("Igstpercentage" + viVO1.getLineId())!=null && !request.getParameter("Igstpercentage" + viVO1.getLineId()).equalsIgnoreCase("") ){
 								 			goodsItem.setIgstpercentage(Integer.parseInt(request.getParameter("Igstpercentage" + viVO1.getLineId())));
 								 		}*/
 								 		if(request.getParameter("igstid"+i)!=null && !request.getParameter("igstid"+i).equals("")){
 									 			igtt  = new MasterGstTaxTbl();
 									 			igtt.setGstTaxId(Integer.parseInt(request.getParameter("igstid"+i)));
 												goodsItem.setIgstpercentage(igtt);
 											}
 								 		if(request.getParameter("Igstamount" + i)!=null && !request.getParameter("Igstamount" + i).equalsIgnoreCase("") ){
 								 			goodsItem.setIgstamount(Double.parseDouble(request.getParameter("Igstamount" + i)));
 								 		}else{
 								 			goodsItem.setIgstamount(0.00);
 								 		}
 	 						 		double avarageAmountPerQty         =   0;
 	 						 		if(viVO1.getMaterialId()!=null && !viVO1.getMaterialId().equalsIgnoreCase("") ){
 	 						 			mmsh   =   new MsMatServiceHeaderSpTbl();
 	 						 			mmsh.setMaterialServiceSpId(viVO1.getMaterialId());
 	 						 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
 	 						 		}else{
 	 						 			goodsItem.setMsMatServiceHeaderSpTbl(mmsh);
 	 						 		}
 	 						 		goodsItem.setMaterialServiceDesc(viVO1.getMaterialDesc());
 	 						 		if(viVO1.getMaterialGroup()!=null && !viVO1.getMaterialGroup().equalsIgnoreCase("") ){
 	 						 			msmg    =   new MasterMaterialGroupSpTbl();
 	 						 			msmg.setMaterialGroupSpId(Long.parseLong(viVO1.getMaterialGroup()));
 	 						 			goodsItem.setMasterMaterialGroupSpTbl(msmg); 
 	 						 		}
 	 						 		if(viVO1.getLocationid()!=null && !viVO1.getLocationid().equalsIgnoreCase("") ){
 	 						 			mlt    =   new MasterLocationTbl();
 	 						 			mlt.setLocationId(Integer.parseInt(viVO1.getLocationid()));
 	 						 			goodsItem.setMasterLocationTbl(mlt);
 	 						 		}
 	 						 		goodsItem.setPoQuantity((Double)(viVO1.getQuantityOrdered()));
 	 						 		if(viVO1.getUom()!=null && !viVO1.getUom().equalsIgnoreCase("") ){
 	 						 			mut   =   new MasterUomTbl();
 	 						 			mut.setUomId(Integer.parseInt(viVO1.getUom()));
 	 						 			goodsItem.setMasterUomTbl(mut);
 	 						 		}
 	 						 		if(viVO1.getStoreid()!=null && !viVO1.getStoreid().equalsIgnoreCase("") ){
 	 						 			mstt      =   new MasterStoreTbl();
 	 						 			mstt.setStoreId(Integer.parseInt(viVO1.getStoreid()));
 	 						 			goodsItem.setMasterStoreTbl(mstt);
 	 						 		}
 	 						 		if(viVO1.getVendorid()!=null && !viVO1.getVendorid().equalsIgnoreCase("") ){
 	 						 			mvt   =   new MasterVendorTbl();
 	 						 			mvt.setVendorId(viVO1.getVendorid());
 	 						 			goodsItem.setMasterVendorTbl(mvt);
 	 						 		}
 	 						 		if(viVO1.getValuationClassId()!=null){
 	 						 			mct   =   new MasterValuationClassTbl();
 	 						 			mct.setValuationClassId(viVO1.getValuationClassId());
 	 						 			goodsItem.setMasterValuationClassTbl(mct);
 	 						 		}
 	 						 		goodsItem.setQtyDeliverd(0.00);
 	 						 		goodsItem.setStatus("open");
 	 						 		goodsItem.setReturnFlag((byte)0);
 	 						 		goodsItem.setReturnQty(0.00);
 	 						 		goodsItem.setDateOfProduction(util.convertStringToDateFormat(request.getParameter("dateofpro" + i)));
 	 						 		boolean updateLineItem	=	util.update(goodsItem);
 	 						 		
 	 						 		if(viVO1.getMaterialId()!=null && !viVO1.getMaterialId().equals("")){
 	 						 			MsMatServiceHeaderSpTbl msmatService = dao.updateStandardPrice(viVO1.getMaterialId());
 	 							 		if(msmatService!=null){
 	 							 			msmatService.setStandaredPrice(avarageAmountPerQty);
 	 							 			util.update(msmatService);
 	 							 		}	
 	 						 		}
 	 						 		//here receiving qty may be less than po qty
 	 						 		if(goodsItem.getAcctualQty()!=null && (goodsItem.getAcctualQty()<= totQtyDel)){
 	 						 			dao.updatePurchaseOrderFlag(viVO1.getLineId(),bean.getPoid());
 	 						 		}
 	 						 		/*** goods Items saving completed ******/
 	 								ArrayList<PurchaseOrderItemTbl> list1	=   null;
 	 								ArrayList<MasterMaterialStoreTbl> list2 =   null;
 	 								ArrayList<MsMatServiceHeaderSpTbl> list3=   null;
 	 								list1		=	dao.getPurchaseOrderItem(viVO1.getPoid(), viVO1.getLineId()); 
 	 								if(list1!=null && list1.size()>=0){
 	 									int itemcatno 					=	0;		
 	 							 		String matserviceid             =   "";
 	 									String price_control 			=	"";
 	 									double mov_price 				=	0;
 	 									int  std_price 					= 	0 ;
 	 									int  act_price 					=	0;
 	 									int unres 						=	0;
 	 									int qly 						=	0;
 	 									int con_unres 					= 	0;
 	 									int con_qly 					= 	0;
 	 									int totqty 						=	0;
 	 									double totprice 				=	0;
 	 									double matprice					=	0;
 	 									Iterator<PurchaseOrderItemTbl> it1     =	list1.iterator();
 	 									while(it1.hasNext()){
 	 										PurchaseOrderItemTbl pu    = (PurchaseOrderItemTbl) it1.next();
 	 										if(pu.getMasterItemCategoryTbl()!=null){
 	 											itemcatno     =	pu.getMasterItemCategoryTbl().getItemCategoryId();
 	 										}
 	 										matserviceid      = pu.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
 	 										if(pu.getPrice()!=null){
 	 											matprice          =	pu.getPrice();
 	 										}
 	 									}
 	 									list2				 = dao.getMaterialStore(matserviceid, viVO1.getLocationid(), viVO1.getStoreid());
 	 									if(list2!=null && list2.size()>0){
 	 										Iterator<MasterMaterialStoreTbl> it2   = list2.iterator();
 	 										while(it2.hasNext()){
 	 											MasterMaterialStoreTbl mms   = (MasterMaterialStoreTbl) it2.next();
 	 											if(mms.getTotalStock()!=null){
 	 												totqty 				   =  mms.getTotalStock() ;
 	 											}	
 	 											if(mms.getStoreStockInUnrestricted()!=null){
 	 												unres 				   =  mms.getStoreStockInUnrestricted();
 	 											}
 	 											if(mms.getStoreStockInQuality()!=null){
 	 												qly 				   =  mms.getStoreStockInQuality();
 	 											}	
 	 											if(mms.getStoreStockInConsignmentUnrestricted()!=null){
 	 												con_unres 			   =  mms.getStoreStockInConsignmentUnrestricted();
 	 											}	
 	 											if(mms.getStoreStockInConsignmentQuality()!=null){
 	 												con_qly 			   =  mms.getStoreStockInConsignmentQuality();
 	 											}	
 	 										}
 	 										list2.clear();
 	 									}	
 	 									list3    = dao.getMasterMaterialServiceHeader(matserviceid);
 	 									if(list3!=null && list3.size()>0){
 	 										Iterator<MsMatServiceHeaderSpTbl> i4      =	list3.iterator();
 	 										while(i4.hasNext()){
 	 											MsMatServiceHeaderSpTbl mmsht=(MsMatServiceHeaderSpTbl)i4.next();
 	 											if(mmsht.getPriceControl()!=null && mmsht.getPriceControl().equalsIgnoreCase("")){
 	 												price_control 			=  mmsht.getPriceControl(); 
 	 											}
 	 											if(mmsht.getMovingPrice()!=null && !mmsht.getMovingPrice().equals("")){
 	 												mov_price               =  mmsht.getMovingPrice();
 	 											}
 	 										}
 	 										list3.clear();
 	 									}
 	 									if (price_control.equalsIgnoreCase("Moving Average Price")|| price_control.equalsIgnoreCase("price_control")) {
 	 										act_price 				=	(int) mov_price;
 	 									} else {
 	 										act_price 				=	std_price;
 	 									}
 	 									if (itemcatno == 1001) {
 	 										if (stid == 1001) {
 	 												con_unres += totalQty;
 	 										} else {
 	 												con_qly += totalQty;
 	 										}
 	 									} else {
 	 										if (stid == 1001) {
 	 											unres += totalQty;
 	 										} else {
 	 											qly += totalQty;
 	 										}
 	 									}
 	 									totqty 							=	totqty + (int)totalQty;
 	 									totprice 						=	(act_price * (unres + qly));
 	 									double valuenew					=	0;
 	 									double pricenew					=	0;
 	 					 				valuenew						=	totprice+(matprice*totalQty)	;
 	 									pricenew						=	 valuenew;
 	 									if(totalQty>0){
 	 										pricenew					=	(valuenew/totalQty);
 	 									}
 	 									totprice						=	(pricenew * (unres + qly));
 	 									dao.getUpdateMasterMaterialStore(totqty,unres,qly,con_unres,con_qly,totprice,matserviceid,viVO1.getStoreid());
 	 									log.info(" ----------------Master Material Store table saving DONE  ----------");
 	 									dao.getUpdateMasterMaterialGeneral(unres,qly,con_unres,con_qly,totprice,matserviceid,viVO1.getLocationid());
 	 									log.info(" ----------------Master Material General table  in Saving DONE ----------");
 	 									String	batchNo	=	"";	
 	 									if(request.getParameter("batchNo" + i)!=null && !request.getParameter("batchNo" +i).equals("")){
 	 										batchNo			=	request.getParameter("batchNo" + i);	
 	 									}
 	 									String finalexpDate =	"";
 	 									if(request.getParameter("expirydate"+i)!=null && !request.getParameter("expirydate"+ i).equals("")){
 	 										String expdate = request.getParameter("expirydate"+i);
 	 										//SimpleDateFormat  sdf1  = new SimpleDateFormat("dd-MMM-yy"); 
 	 										SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd"); 
 	 										SimpleDateFormat sdf2   = new SimpleDateFormat("dd/MM/yyyy");
 	 										Date   expDate          = sdf2.parse(expdate);
 	 									    finalexpDate            = sdf1.format(expDate);									         										          
 	 									}
 	 									InventoryBatchTbl inventory 		=	null;
 	 									InventoryBatchTbl inventorybatch	=	null;
 	 									inventorybatch = dao.isRecordInventoryBatch(goodsItem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),batchNo,goodsItem.getMasterLocationTbl().getLocationId().toString(),goodsItem.getMasterStoreTbl().getStoreId().toString(),finalexpDate);
 	 								    if(inventorybatch!=null){
 	 								    	if(inventorybatch.getMaterialDocumentId()!=null && inventorybatch.getMaterialDocumentId()!=""){
 	 								    		inventorybatch.setQuantity(totQtyWithFreeQty+inventorybatch.getQuantity());
 	 									 		util.update(inventorybatch);
 	 										  }
 	 								    }else{
 	 								    	inventory          =   new InventoryBatchTbl();
 	 										inventory.setMaterialDocumentId(grnId);
 	 										inventory.setMsMatServiceHeaderSpTbl(mmsh);
 	 										if(mstt!=null){
 	 											inventory.setMasterStoreTbl(mstt);
 	 										}else{
 	 											if(viVO1.getStoreid()!=null && !viVO1.getStoreid().equalsIgnoreCase("") ){
 	 									 			mstt      =   new MasterStoreTbl();
 	 									 			mstt.setStoreId(Integer.parseInt(viVO1.getStoreid()));
 	 									 			inventory.setMasterStoreTbl(mstt);
 	 									 		}else{
 	 									 			inventory.setMasterStoreTbl(mstt);
 	 									 		}
 	 										}
 	 										inventory.setMasterUomTbl(mut);
 	 										inventory.setMasterLocationTbl(mlt);
 	 										inventory.setBatchNo(batchNo);
 	 										inventory.setExpDate(goodsItem.getExpiryDate());
 	 										//inventory.setQuantity(Integer.parseInt(goodsItem.getQtyReceived().toString()));
 	 										inventory.setQuantity(totQtyWithFreeQty);
 	 										inventory.setMrp(goodsItem.getMrp());
 	 										if(goodsItem.getVatPrice()!=null && goodsItem.getVatPrice()>0){
 	 											inventory.setVatPrice(goodsItem.getVatPrice());
 	 										}else{
 	 											inventory.setVatPrice(0.00);
 	 										}
 	 										inventory.setProductionDate(goodsItem.getDateOfProduction());
 	 										inventory.setIssueQuantity(0);
 	 										inventory.setGeneratedDate(date);
 	 										Calendar cal = Calendar.getInstance();
 	 										inventory.setGeneratedTime(cal.getTime());
 	 										inventory.setGeneratedBy(genBy);
 	 										inventory.setIsSale((byte)0);
 	 										log.info("-------documentId----"+grnId+"--------batchNo------"+batchNo+"------prod data-------"+inventory.getProductionDate()+"------mat Id--"+viVO1.getMaterialId());
 	 								 		
 	 										util.save(inventory);
 	 										
 	 									}
 	 								}      
 	 							}
 	 							i=i+1;
 	 						}// End of while loop
 	 					}// End of goods Item List
 	 					List<GoodsReceiveItemTbl> items = dao.searchGoodsReceiveItemList(grnId, locId);
 	 					if(items!=null && items.size()>0){
 	 						int size = items.size();
 	 						int approvedCount = 0;
 	 						int disApprovedCount = 0;
 	 						for (GoodsReceiveItemTbl item : items) {
 								if(item.getIsApproved()!=null && item.getIsApproved()==1)
 									approvedCount++;
 								if(item.getIsDisApproved()!=null && item.getIsDisApproved()==1)
 									disApprovedCount++;
 							}
 	 						if(size == (approvedCount+disApprovedCount))
 	 							dao.updateGRHdrApprovedFlag(grnId,date);
 	 					}
 	 					 request.setAttribute("mess","Successfully Approved with Material Documentid: " + grnId);
 	 								
 	 					if(poId != null && poId.length()==1 && Integer.parseInt(poId)==0){
	 						rectIdothers	=	dao.printForDirectGRNApprove(grnId,request,random4Digits);
	 						request.setAttribute("grnothersreceiptId", rectIdothers);
	 					 }else{
	 						// rectId	=	dao.printForGoodsReceiveWithPR(grnId,request);
	 						rectId	=	dao.printForGoodsReceiveWithPR(grnId,request,EmpCode);
	 						 request.setAttribute("grnreceiptId", rectId);
	 					 }
 	 	 				 
 	 	 				 session.setAttribute("grnApproval", null);
 	 	 				 session.setAttribute("transactionitem", null);
 	 	 				 session.setAttribute("transactionspecification",null);
 	 	 				 session.setAttribute("refdoctype", null);
 	 	 				 session.setAttribute("StockTypeList",null);
 	 	 				 session.setAttribute("invoiceno",null);
 	 	 				 session.setAttribute("MovementTypeList", null);
 	 				}
 	 				
 	 			//}
 	 			}else{
 	 				request.setAttribute("status","resubmit");
 	 				return mapping.findForward("reSubmit");
 	 			}		
 	 		} catch (Exception e) {
 	 			util.printStackTraceMessage(e);
 	 			log.error(e);
 	 		}
 	 	  return mapping.findForward("grnApproval");	
 	   	}//End of Grn Approva others
		public ActionForward saveGoodsReceiveDisApproveothers(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws Exception {
	 	  	log.info("---------  saveGoodsReceiveDisApproveothers------------------");
	 		try {
	 			TokenProcessor tp		=	TokenProcessor.getInstance();
	 			if(tp.isTokenValid(request,true)) {
	 				GoodsInventoryReceivedInputVO bean  	=	(GoodsInventoryReceivedInputVO) form;
	 				HttpSession session		=	request.getSession(false);
	 				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
	 				Integer locId=0;
	 				String genBy				=	user.getUserName()+"-";
	 				if(user.getEmpDetailsTbl()!=null ){
	 					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
	 				}
	 				Date date											=	new Date(System.currentTimeMillis());  
	 				int year 											=	Calendar.getInstance().get(Calendar.YEAR);
	 				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId  = user.getMasterLocationTbl().getLocationId();
					}
	 				String	grnId	=	"";
	 				if(bean.getMaterialdocid()!=null &  !bean.getMaterialdocid().toString().equals("")){
	 					grnId	=	bean.getMaterialdocid();
	 				}
	 				boolean partiallApprovedFlag = dao.checkIsAnyItemApproved(grnId);
	 				if(!partiallApprovedFlag){
	 					GoodsReceiveHeaderTbl goodsHeader=	(GoodsReceiveHeaderTbl)util.getObject("GoodsReceiveHeaderTbl","materialDocumentId", grnId, 0, 0);
	 	 				/*if(grht!=null){
	 	 					grht.setApprovedBy(genBy);
	 	 					grht.setApprovedDate(date);
	 	 					grht.setApprovedTime(date);
	 	 					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
	 	 						grht.setRemarks(request.getParameter("remarks").toString());
	 	 					}
	 	 					grht.setApprovalFlag((byte)0);
	 	 					grht.setDisApprovalFlag((byte)1);
	 	 					boolean updateFlag	=	util.update(grht);
	 	 				}*/
	 	 				if(goodsHeader!=null){
	 	 					Double grossAmt = 0d;
	 	 					Double disAmt = 0d;
	 	 					Double cgstAmt = 0d;
	 	 					Double sgstAmt = 0d;
	 	 					Double igstAmt = 0d;
	 	 					Double grnGrossAmt = 0d;
	 	 					if(goodsHeader.getGrossAmount()!=null)
	 	 						grossAmt = goodsHeader.getGrossAmount();
	 	 					if(goodsHeader.getTotdisAmt()!=null)
	 	 						disAmt = goodsHeader.getTotdisAmt();
	 	 					if(goodsHeader.getTotalCgstAmt()!=null)
	 	 						cgstAmt = goodsHeader.getTotalCgstAmt();
	 	 					if(goodsHeader.getTotalSgstAmt()!=null)
	 	 						sgstAmt = goodsHeader.getTotalSgstAmt();
	 	 					if(goodsHeader.getTotalIgstAmt()!=null)
	 	 						igstAmt = goodsHeader.getTotalIgstAmt();
	 	 					if(goodsHeader.getGrnGrossAmount()!=null)
	 	 						grnGrossAmt = goodsHeader.getGrnGrossAmount();
	 	 					
	 	 					if(request.getParameter("grandTot")!=null && !request.getParameter("grandTot").equalsIgnoreCase("")){
	 	 	 					goodsHeader.setGrossAmount(grossAmt - Double.parseDouble(request.getParameter("grandTot").toString()));
	 	 	 				}
	 	 	 				if(request.getParameter("disTot")!=null && !request.getParameter("disTot").equalsIgnoreCase("")){
	 	 	 					goodsHeader.setTotdisAmt(disAmt - Double.parseDouble(request.getParameter("disTot").toString()));
	 	 	 				}
	 	 	 				if(request.getParameter("cgstTot")!=null && !request.getParameter("cgstTot").equalsIgnoreCase("")){
	 	 	  					goodsHeader.setTotalCgstAmt(cgstAmt - Double.parseDouble(request.getParameter("cgstTot").toString()));
	 	 	  				}
	 	 	 				if(request.getParameter("sgstTot")!=null && !request.getParameter("sgstTot").equalsIgnoreCase("")){
	 	 	  					goodsHeader.setTotalSgstAmt(sgstAmt - Double.parseDouble(request.getParameter("sgstTot").toString()));
	 	 	  				}
	 	 	  				if(request.getParameter("igstTot")!=null && !request.getParameter("igstTot").equalsIgnoreCase("")){
	 	 	  					goodsHeader.setTotalIgstAmt(igstAmt - Double.parseDouble(request.getParameter("igstTot").toString()));
	 	 	  				}
	 	 	  				
	 	 	 				if(request.getParameter("handlingCharge")!=null && !request.getParameter("handlingCharges").equalsIgnoreCase("")){
	 	 	 					goodsHeader.setHandlingCharges(Double.parseDouble(request.getParameter("handlingCharges").toString()));
	 	 	 				}
	 	 	 				
	 	 	 				if(request.getParameter("others")!=null && !request.getParameter("others").equalsIgnoreCase("")){
	 	 	 					goodsHeader.setFreight(Double.parseDouble(request.getParameter("others").toString()));
	 	 	 				}
	 	 	 				Double afterDisc = goodsHeader.getGrossAmount()-goodsHeader.getTotdisAmt();
	 	 	 				Double gstAmt = goodsHeader.getTotalCgstAmt()+goodsHeader.getTotalSgstAmt()+goodsHeader.getTotalIgstAmt();
	 	 	 				Double netAmt = afterDisc+gstAmt+(goodsHeader.getHandlingCharges()+goodsHeader.getFreight());
	 	 	 				goodsHeader.setNetAmt(netAmt);
	 	 	 				
	 	 	 				util.update(goodsHeader);
	 	 				}
	 				}
					ArrayList<GoodsInventoryReceivedInputVO> goodsItemList		=	null;
					if (session.getAttribute("grnApproval") != null) {
						goodsItemList 								=	(ArrayList<GoodsInventoryReceivedInputVO>) session.getAttribute("grnApproval");
						
					}
					int minNo = 1;
		  			int maxNo = 0;
		  			if(request.getParameter("goodreceiveotherslen")!=null &&! request.getParameter("goodreceiveotherslen").equals("")){
		  					maxNo = Integer.parseInt(request.getParameter("goodreceiveotherslen"));
		  			}
					if(goodsItemList!=null && goodsItemList.size()>0){
						@SuppressWarnings("unused")
						GoodsReceiveItemTbl    goodsItem           =   null;
						Iterator<GoodsInventoryReceivedInputVO> it =	goodsItemList.iterator();
						int i=1;
						while(it.hasNext()){
		 					Integer lineItemNo =0 ;
		 					if(request.getParameter("lineItemNo"+i)!=null && !request.getParameter("lineItemNo"+i).equals("")){
							  lineItemNo = Integer.parseInt(request.getParameter("lineItemNo"+i));
							}
							MasterStoreTbl    mstt           =   null;
							GoodsInventoryReceivedInputVO viVO1 	=	(GoodsInventoryReceivedInputVO) it.next();
							if (request.getParameter("lineNo" + i)	!= null && request.getParameter("lineNo" + i).equals("on")){
								dao.updateDisApprovedFlag(grnId,genBy, viVO1,lineItemNo);
							}
						  i=i+1;
					    }
						List<GoodsReceiveItemTbl> items = dao.searchGoodsReceiveItemList(grnId, locId);
	 					if(items!=null && items.size()>0){
	 						int size = items.size();
	 						int approvedCount = 0;
	 						int disApprovedCount = 0;
	 						for (GoodsReceiveItemTbl item : items) {
								if(item.getIsApproved()!=null && item.getIsApproved()==1)
									approvedCount++;
								if(item.getIsDisApproved()!=null && item.getIsDisApproved()==1)
									disApprovedCount++;
							}
	 						if(size == approvedCount)
	 							dao.updateGRHdrApprovedFlag(grnId,date);
	 						else if(size == disApprovedCount)
	 							dao.updateGRHdrDisApprovedFlag(grnId,date);
	 						else if(size == (approvedCount+disApprovedCount))
	 							dao.updateGRHdrApprovedFlag(grnId,date);
	 					}
					}
					 request.setAttribute("mess","Successfully DisApproved with Material Documentid: " + grnId);
					 session.setAttribute("grnApproval", null);
					 session.setAttribute("transactionitem", null);
					 session.setAttribute("transactionspecification",null);
					 session.setAttribute("refdoctype", null);
					 session.setAttribute("StockTypeList",null);
					 session.setAttribute("invoiceno",null);
					 session.setAttribute("MovementTypeList", null);
	 			//}
	 			}else{
	 				request.setAttribute("status","resubmit");
	 				return mapping.findForward("reSubmit");
	 			}		
	 		} catch (Exception e) {
	 			util.printStackTraceMessage(e);
	 			log.error(e);
	 		}
	 	  return mapping.findForward("grnApproval");	
	   	}
		
}	// End of Class



