package com.cgsl.neura.canteenManagement;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;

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

import com.cgsl.neura.bean.CanteenMgmtHeaderTbl;
import com.cgsl.neura.bean.CanteenMgmtItemTbl;
import com.cgsl.neura.bean.HsnGstMappingTbl;
import com.cgsl.neura.bean.MasterCanteenCustomerTbl;
import com.cgsl.neura.bean.MasterCategoryTbl;
import com.cgsl.neura.bean.MasterItemCreationTbl;
import com.cgsl.neura.bean.MasterPurchaseUnitTbl;
import com.cgsl.neura.bean.SearchBedInputVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class CanteenManagementDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(CanteenManagementDBAction.class);
	CanteenManagementDAO dao		    		= 	new CanteenManagementDAO();
	Utility util 						= 	Utility.getInstance();
	SimpleDateFormat sdf1	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	public ActionForward getCategoryList1(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<MasterCategoryTbl> list			=	new ArrayList<MasterCategoryTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.getCategoryList(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterCategoryTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				
				if(l.getCategoryId()!=null){
					row.add(new JsonPrimitive(l.getCategoryId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getCategoryDesc()!=null && !l.getCategoryDesc().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getCategoryDesc())));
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
	
	public ActionForward getFavItemsFromCategory(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			//System.out.println("-------:bedGraphical:-------"+LoginUserInfo.getUserInfo(request));	
			SearchBedInputVO bean 		= 	(SearchBedInputVO)form;
			HttpSession session			=	request.getSession(false);
			String str			=	"";
			if(request.getParameter("productCategoryId") != null && !request.getParameter("productCategoryId").equals("") ) {
			ArrayList list	= 	dao.getFavItemsForCanteen(request.getParameter("productCategoryId").toString());
			
			JsonArray cArray=new JsonArray();
			Iterator it = list.iterator();
			while(it.hasNext()){
				JsonObject nurseObject	=	new JsonObject();
				MasterItemCreationTbl nurse=(MasterItemCreationTbl)it.next();
				nurseObject.addProperty("itemId", nurse.getItemId());
				nurseObject.addProperty("nuractivityDesc",nurse.getItemDesc());
				cArray.add(nurseObject);
			}
			if(list.size()==0){
				request.setAttribute("status","No records Found");
			}
				}
				return mapping.findForward(null);
		}catch(Exception e){
			log.error(e);
			return mapping.findForward(null);
		}
	}
	
	public ActionForward getFavItemsFromCategory1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("---: In getFavItems method :---");
	 	response.setContentType("text/xml");
		response.setHeader("Cache-Control", "no-cache"); 
		try {
			String str			=	"";
			if(request.getParameter("productCategoryId") != null && !request.getParameter("productCategoryId").equals("") ) {
				Hashtable ht	= 	util.getFavItemsForCanteen(request.getParameter("productCategoryId").toString());
				ArrayList listOfIds =	(ArrayList)ht.get("Ids");
				Integer id		=	0; 
				String desc		=	"";
				for(int i=0;i<listOfIds.size();i++) {
					id 			= 	Integer.parseInt(listOfIds.get(i).toString());
					desc 		= 	ht.get(id).toString();
					if(!str.equals("")) {
						str		=	str+","+id;
					} else {
						str		=	id.toString();
					}	
					str 		= 	str +","+desc;  	   
				}
			}
			log.info("getFavItems are :-- "+str);
			response.getWriter().write("<tag>"+str+"</tag>");
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward(null);
	}
	
	//To create/generate CanteenBill
	public ActionForward createBill(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("------: createBill :------");
		HttpSession session								=	request.getSession(false);
		ArrayList list									=	new ArrayList();
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				//CanteenMgmtHeaderTbl bean						=	(CanteenMgmtHeaderTbl)form;
				CanteenMgmtHeaderTbl bean						=	new CanteenMgmtHeaderTbl();
				SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
				MasterCanteenCustomerTbl mcc						=	null;
				MasterPurchaseUnitTbl pur					=	new MasterPurchaseUnitTbl();
				
				UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				Integer storeIdforloginuser  =  user.getMasterStoreTbl().getStoreId();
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
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date();
				String payMode = request.getParameter("payMode");
				if(payMode!=null && !payMode.equals("")){
					bean.setPayMode(payMode);
					if(payMode.equalsIgnoreCase("cash") || payMode.equalsIgnoreCase("card")){
						bean.setPayStatus("Paid");
					}else if(payMode.equalsIgnoreCase("credit")){
						bean.setPayStatus("Dues");
					}
				}
				if(request.getParameter("cardDetails")!=null && !request.getParameter("cardDetails").equals("")){
					bean.setCardNo(Integer.parseInt(request.getParameter("cardDetails")));
				}
				if(request.getParameter("credit")!=null && !request.getParameter("credit").equals("") && payMode.equalsIgnoreCase("credit")){
					mcc = new MasterCanteenCustomerTbl();
					mcc.setCustomerId(Integer.parseInt(request.getParameter("credit")));
					bean.setMasterCanteencustomerTbl(mcc);
				}
				if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")){
					bean.setTotalAmt(Double.parseDouble(request.getParameter("totAmt")));
				}
				if(request.getParameter("cgstAmt")!=null && !request.getParameter("cgstAmt").equals("")){
					bean.setTotalCgstAmt(Double.parseDouble(request.getParameter("cgstAmt")));
				}
				if(request.getParameter("sgstAmt")!=null && !request.getParameter("sgstAmt").equals("")){
					bean.setTotalSgstAmt(Double.parseDouble(request.getParameter("sgstAmt")));
				}
				if(request.getParameter("grandTotAmt")!=null && !request.getParameter("grandTotAmt").equals("")){
					bean.setGrandTotalAmt(Double.parseDouble(request.getParameter("grandTotAmt")));
				}
				if((request.getParameter("discountPer")!=null && !request.getParameter("discountPer").equals("")) && Double.parseDouble(request.getParameter("discountPer"))>0){
					bean.setDisPerc(Double.parseDouble(request.getParameter("discountPer")));
					bean.setIsDiscount((byte)1);
					bean.setDiscountBy(genBy);
					bean.setDiscountDateTime(resultdate);
					
					if(request.getParameter("disAmt")!=null && !request.getParameter("disAmt").equals("")){
						bean.setDisAmt(Double.parseDouble(request.getParameter("disAmt")));
					}
				}
				
				bean.setTokenStatus("open");
				bean.setIsCancel((byte)0);
				bean.setIsHold((byte)0);
				bean.setIsReturn((byte)0);
				bean.setPaymentFlag((byte)1);
				bean.setCustPayFlag((byte)0);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDateTime(resultdate);
				
				String id									=	"";
				int year 									= 	Calendar.getInstance().get(Calendar.YEAR);
				boolean saveFlag							=	false;
				int totRows	=	0;
				if (request.getParameter("lilength") !=null && !request.getParameter("lilength").equals("")) {
					totRows 								= 	Integer.parseInt(request.getParameter("lilength"));
				}
			
				if(totRows>0){
					Integer currentTokenNo=0;
					currentTokenNo = dao.getCurrentTokenNumber();
					log.info("canteen currentTokenNo=== "+currentTokenNo);
					//if(bean.getTokenNo()!=null && bean.getTokenNo()!=0 && bean.getTokenNo().toString()!=""){
					if(currentTokenNo!=null && currentTokenNo>0){
						//currentTokenNo = bean.getTokenNo();
						//System.out.println("********currentTokenNo*********** "+currentTokenNo);
						    bean.setTokenNo(currentTokenNo+1);
					}else{
						bean.setTokenNo(1);
					}
					
					synchronized(this){
					    if(request.getParameter("canteenMgmt") == null || request.getParameter("canteenMgmt").isEmpty()){
					        // id = util.getCurrentRunningNumberAndUpdateWithYearForERP1(2598, year, user.getMasterServiceEntityTbl().getServiceEntityId(), ""); // To generate New Number Ranges After April (Financial Year)
					        id = util.getCurrentRunningNumberAndUpdateWithYear(2769, year, user.getMasterServiceEntityTbl().getServiceEntityId(), ""); // To generate New Number Ranges After April (Financial Year)
					        bean.setCanteenMgmtHdrId(id);
					        saveFlag = util.save(bean); // for new payment
					    } else {
					        bean.setCanteenMgmtHdrId(request.getParameter("canteenMgmt"));
					        saveFlag = util.update(bean); // for hold
					    }
					}
				//	if(id!=null && !id.equals("")){
					boolean saveItemFlag						=	false;
					
						if(saveFlag){
							for(int i=1;i<=totRows;i++){
								//	CanteenMgmtItemTbl itemBean					=	new CanteenMgmtItemTbl();
									MasterItemCreationTbl mic					=	null;
									CanteenMgmtItemTbl itemBean   	  			=	new CanteenMgmtItemTbl();
									boolean updateFlag						=	false;
									
									if(request.getParameter("canteenMgmt")!=null && request.getParameter("canteenMgmt")!="" && request.getParameter("itemId"+i)!=null && !request.getParameter("itemId"+i).equals("")){
										//mhg	=	new MasterHsnGroupTbl();
										//mhg.setHsnGrpId(Integer.parseInt(request.getParameter("hsnGrpId")));
										itemBean = (CanteenMgmtItemTbl)util.getObjectWithTwoConditions("CanteenMgmtItemTbl", "canteenMgmtHeaderTbl.canteenMgmtHdrId", request.getParameter("canteenMgmt"), "masterItemCreationTbl.itemId", request.getParameter("itemId"+i));
										
										updateFlag = true;
										if(id!=null && !id.equals("")){
											updateFlag = false;
											itemBean = new  CanteenMgmtItemTbl();
										}
										
									}
									if(bean!=null && !bean.equals("")){
										itemBean.setCanteenMgmtHeaderTbl(bean);
									}
									itemBean.setItemLineNumber(i);
									if(request.getParameter("itemId"+i)!=null && !request.getParameter("itemId"+i).equals("")){
										mic	=	new MasterItemCreationTbl();
										mic.setItemId(Integer.parseInt(request.getParameter("itemId"+i)));
										itemBean.setMasterItemCreationTbl(mic);
									}
									if(request.getParameter("itemDesc"+i)!=null && !request.getParameter("itemDesc"+i).equals("")){
										itemBean.setItemDesc(request.getParameter("itemDesc"+i));
									}
									if(request.getParameter("billAmtId"+i)!=null && !request.getParameter("billAmtId"+i).equals("")){
										itemBean.setPrice(Double.parseDouble(request.getParameter("billAmtId"+i)));
									}
									if(request.getParameter("quantityItem"+i)!=null && !request.getParameter("quantityItem"+i).equals("")){
										itemBean.setQty(Integer.parseInt(request.getParameter("quantityItem"+i)));
									}else{
										itemBean.setQty(0);
									}
									if(request.getParameter("discount"+i)!=null && !request.getParameter("discount"+i).equals("") && !request.getParameter("discount"+i).equals("undefined") && !request.getParameter("discount"+i).equals("NaN")){
										itemBean.setItemWiseDiscountAmt(Double.parseDouble(request.getParameter("discount"+i)));
									}
									itemBean.setAvailableForSaleFlag((byte)1);
									itemBean.setRefundFlag((byte)0);
									//String Gstvalues[] 				=	request.getParameterValues("cgst"+i);
									String Gstvalues 				=	request.getParameter("cgst"+i);
									String[] Gstvalues1 = Gstvalues.split(",");
									if(Gstvalues1[0]!=null && Gstvalues1[0]!="" && !Gstvalues1[0].equals("undefined") && !Gstvalues1[0].equals("NaN")){
										itemBean.setCgstPercentage(Double.parseDouble(Gstvalues1[0]));
										itemBean.setSgstPercentage(Double.parseDouble(Gstvalues1[0]));
									}else {
										itemBean.setCgstPercentage(0.00);
										itemBean.setSgstPercentage(0.00);
									}
									if(Gstvalues1[1]!=null && Gstvalues1[1]!="" && !Gstvalues1[1].equals("undefined") && !Gstvalues1[1].equals("NaN")){
										itemBean.setCgstAmt(Double.parseDouble(Gstvalues1[1]));
										itemBean.setSgstAmt(Double.parseDouble(Gstvalues1[1]));
									}else {
										itemBean.setCgstAmt(0.00);
										itemBean.setSgstAmt(0.00);
									}
									
									/*if(Gstvalues!=null && !Gstvalues.equals("")){
										   if(Gstvalues.length > 0) {
										   	  for(int i1=0;i<Gstvalues.length;i1++) {
										   		itemBean.setCgstPercentage(Double.parseDouble(Gstvalues[i1]));
										   		itemBean.setCgstAmt(Double.parseDouble(Gstvalues[i1]));
												 util.save(bean);
											  } 
											  request.setAttribute("status","Chief Complaints Assigned to Speciality Sucessfully");	
											  request.setAttribute("formBean",bean);
										    }  
										}*/
									if(updateFlag && itemBean!=null){
										saveItemFlag							=	util.update(itemBean);	// update for exsiting items
									}else{
										saveItemFlag								=	util.save(itemBean);// for new items
									}
									
							}
						}
					//}
					if(saveFlag && saveItemFlag){
						request.setAttribute("status","Canteen Order Generated successfully with id:-"+bean.getCanteenMgmtHdrId());
						request.setAttribute("canteenMgmtHdrId",bean.getCanteenMgmtHdrId());
						request.setAttribute("printStatus","save");
						request.setAttribute("paymentMode",bean.getPayMode());
					}else{
						request.setAttribute("status","Failed to create Canteen Order");
					}
				}else{
					request.setAttribute("status","Please enter atleast one item");
				}
				
			}
		}catch(Exception e)	{
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("displayCanteenBill");
		//return mapping.findForward(null);
	}
	
	//To hold canteen bill
	public ActionForward holdBill(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("------: holdBill :------");
		HttpSession session								=	request.getSession(false);
		ArrayList list									=	new ArrayList();
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				CanteenMgmtHeaderTbl bean						=	(CanteenMgmtHeaderTbl)form;
				SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
				MasterCanteenCustomerTbl mcc						=	new MasterCanteenCustomerTbl();
				
				UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				Integer storeIdforloginuser  =  user.getMasterStoreTbl().getStoreId();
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
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date();
				
				if(request.getParameter("payMode")!=null && !request.getParameter("payMode").equals("")){
					bean.setPayMode(request.getParameter("payMode"));
				}
				if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")){
					bean.setTotalAmt(Double.parseDouble(request.getParameter("totAmt")));
				}
				if(request.getParameter("grandTotAmt")!=null && !request.getParameter("grandTotAmt").equals("")){
					bean.setGrandTotalAmt(Double.parseDouble(request.getParameter("grandTotAmt")));
				}
				if(request.getParameter("cgstAmt")!=null && !request.getParameter("cgstAmt").equals("")){
					bean.setTotalCgstAmt(Double.parseDouble(request.getParameter("cgstAmt")));
				}
				if(request.getParameter("sgstAmt")!=null && !request.getParameter("sgstAmt").equals("")){
					bean.setTotalSgstAmt(Double.parseDouble(request.getParameter("sgstAmt")));
				}
				if(request.getParameter("credit")!=null && !request.getParameter("credit").equals("")){
					mcc = new MasterCanteenCustomerTbl();
					mcc.setCustomerId(Integer.parseInt(request.getParameter("credit")));
					bean.setMasterCanteencustomerTbl(mcc);
				}
				/*if(request.getParameter("discountPer")!=null && !request.getParameter("discountPer").equals("")){
					//bean.setDisAmt(Double.parseDouble(request.getParameter("discountPer")));
					bean.setDisPerc(Double.parseDouble(request.getParameter("discountPer")));
					bean.setIsDiscount((byte)1);
					bean.setDiscountBy(genBy);
					bean.setDiscountDateTime(resultdate);
				}*/
				
				bean.setIsHold((byte)1);
				//bean.setIsCancel((byte)0);
				//bean.setIsDiscount((byte)0);
				//bean.setIsReturn((byte)0);
				bean.setPaymentFlag((byte)0);
				bean.setCustPayFlag((byte)0);
				
				bean.setHoldBy(genBy);
				bean.setHoldDateTime(resultdate);
				
				String id									=	"";
				int year 									= 	Calendar.getInstance().get(Calendar.YEAR);
				boolean saveFlag							=	false;
				boolean saveItemFlag						=	false;
				int totRows	=	0;
				if (request.getParameter("lilength") !=null && !request.getParameter("lilength").equals("")) {
					totRows 								= 	Integer.parseInt(request.getParameter("lilength"));
				}
			
				if(totRows>0){
					synchronized(this){
	  						//id	=	util.getCurrentRunningNumberAndUpdateWithYearForERP1(2598,year,user.getMasterServiceEntityTbl().getServiceEntityId(),""); //To generate New Number Ranges After April (Financial Year)
					id	=	util.getCurrentRunningNumberAndUpdateWithYear(2769,year,user.getMasterServiceEntityTbl().getServiceEntityId(),""); //To generate New Number Ranges For Canteen Mgmt
	  				
	  				}
					if(id!=null && !id.equals("")){
						bean.setCanteenMgmtHdrId(id);
						saveFlag							=	util.save(bean);
						if(saveFlag){
							for(int i=1;i<=totRows;i++){
								//if(request.getParameter("line"+i)!=null && request.getParameter("line"+i).toString().equals("on")){
									CanteenMgmtItemTbl itemBean					=	new CanteenMgmtItemTbl();
									
									MasterItemCreationTbl mic					=	null;
									itemBean.setCanteenMgmtHeaderTbl(bean);
									itemBean.setItemLineNumber(i);
									//itemBean.setCanteenMgmtHeaderTbl(id);
									
									if(request.getParameter("itemId"+i)!=null && !request.getParameter("itemId"+i).equals("")){
										mic	=	new MasterItemCreationTbl();
										mic.setItemId(Integer.parseInt(request.getParameter("itemId"+i)));
										itemBean.setMasterItemCreationTbl(mic);
									}
									if(request.getParameter("itemDesc"+i)!=null && !request.getParameter("itemDesc"+i).equals("")){
										itemBean.setItemDesc(request.getParameter("itemDesc"+i));
									}
									if(request.getParameter("billAmtId"+i)!=null && !request.getParameter("billAmtId"+i).equals("")){
										itemBean.setPrice(Double.parseDouble(request.getParameter("billAmtId"+i)));
									}
									if(request.getParameter("quantityItem"+i)!=null && !request.getParameter("quantityItem"+i).equals("")){
										itemBean.setQty(Integer.parseInt(request.getParameter("quantityItem"+i)));
									}else{
										itemBean.setQty(0);
									}
									itemBean.setAvailableForSaleFlag((byte)0);//for hold items
									String Gstvalues 				=	request.getParameter("cgst"+i); //saving cgst amt based on % because both cgst and sgst % same
									String[] Gstvalues1 = Gstvalues.split(",");
									if(Gstvalues1[0]!=null && Gstvalues1[0]!="" && !Gstvalues1[0].equals("undefined") && !Gstvalues1[0].equals("NaN")){
										itemBean.setCgstPercentage(Double.parseDouble(Gstvalues1[0]));
										itemBean.setSgstPercentage(Double.parseDouble(Gstvalues1[0]));
									}
									if(Gstvalues1[1]!=null && Gstvalues1[1]!="" && !Gstvalues1[1].equals("undefined") && !Gstvalues1[1].equals("NaN")){
										itemBean.setCgstAmt(Double.parseDouble(Gstvalues1[1]));
										itemBean.setSgstAmt(Double.parseDouble(Gstvalues1[1]));
									}
										
									saveItemFlag								=	util.save(itemBean);
							//	}
							}
						}
					}
					if(saveFlag && saveItemFlag){
						request.setAttribute("status","Canteen Order Holded with id:-"+id);
						request.setAttribute("canteenOrderId",id);
					}else{
						request.setAttribute("status","Failed to create Canteen Order");
							}
						}else{
							request.setAttribute("status","Please enter atleast one item");
						}
				
					}
				//}
			//}
		}catch(Exception e)	{
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("displayCanteenBill");
	}
	
		//To display create bill screen
		public ActionForward dispCantBill(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			log.info("-----: dispCantBill Method :-----");
		
			try{}catch(Exception e){
				log.error(e);
				e.printStackTrace();
			}
			return mapping.findForward("displayCanteenBill");
		}
		
		//To display canteen Dashboard screen
			public ActionForward dashBoardRedirect(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
					log.info("-----: dashBoardRedirect Method :-----");
				
					try{}catch(Exception e){
						log.error(e);
					}
					return mapping.findForward("dashBoardRedirect");
				}
			//To display canteen Dashboard screen
			public ActionForward recallHoldRecordsDisplay(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
					log.info("-----: dashBoardRedirect Method :-----");
				
					try{}catch(Exception e){
						log.error(e);
					}
					return mapping.findForward("recallHoldRecords");
				}
			
			//To display hold records
			/*public ActionForward displayHoldRecords(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
				try{
					//ArrayList<CanteenMgmtHeaderTbl> list	=	new ArrayList<CanteenMgmtHeaderTbl>();
					CanteenMgmtHeaderTbl list	=	new CanteenMgmtHeaderTbl();
					CanteenMgmtItemTbl itemList	=	new CanteenMgmtItemTbl();
					if(request.getParameter("canteenMgmtHdrId") != null && !request.getParameter("canteenMgmtHdrId").equals("") ) {
						//list	=	(ArrayList<CanteenMgmtHeaderTbl>)dao.displayHoldHdrRecords(request.getParameter("canteenMgmtHdrId"));
						list	=	dao.displayHoldHdrRecords(request.getParameter("canteenMgmtHdrId"));
						itemList	=	dao.displayHoldItemRecords(request.getParameter("canteenMgmtHdrId"));
					}
					request.setAttribute("formBeanHdrList", list);
					request.setAttribute("formBeanItemList", itemList);
					request.setAttribute("buttonText","update");
				}catch(Exception e){
					log.error(e);
				}
				return mapping.findForward("disCanteenBill");
			}*/
			
			public ActionForward displayHoldRecords(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				log.info("-----: display Method :-----"+LoginUserInfo.getUserInfo(request));
				try{
					ArrayList<CanteenMgmtHeaderTbl> hdrList	= 	null;
					ArrayList<CanteenMgmtItemTbl> itemList	= 	null;
					if(request.getParameter("canteenMgmtHdrId") != null && !request.getParameter("canteenMgmtHdrId").equals("") ) {
						//list	=	(ArrayList<CanteenMgmtHeaderTbl>)dao.displayHoldHdrRecords(request.getParameter("canteenMgmtHdrId"));
						hdrList	=	dao.displayHoldHdrRecords(request.getParameter("canteenMgmtHdrId"));
						itemList	=	dao.displayHoldItemRecords(request.getParameter("canteenMgmtHdrId"));
					}
					request.setAttribute("formBeanHdrList", hdrList);
					request.setAttribute("formBeanItemList", itemList);
					request.setAttribute("buttonText","update");
				}catch(Exception e){
					log.error(e);
				}
				return mapping.findForward("disCanteenBill");
			}
			
			public ActionForward searchHoldRecordsSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
				log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
				//Collection<CanteenMgmtHeaderTbl> list			=	new ArrayList<CanteenMgmtHeaderTbl>();
				//Collection<Object[]> list			=	new ArrayList<Object[]>();
				Collection<CanteenMgmtHeaderTbl> list			=	new ArrayList<CanteenMgmtHeaderTbl>();
				JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
				
				String sEcho 									= 	param.sEcho;
				
				long pageNo										=	0;
				if(param.iDisplayStart==0){
					pageNo										=	1;
				}else{
					pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				EntityWithPageCount ep	=	dao.searchHoldRecordsSFS(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
				list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
				int iTotalRecords; // total number of records (unfiltered)
				int iTotalDisplayRecords; //value will be set when code filters patient by keyword
				JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
				iTotalRecords 			= 	ep.getPageCount();//list.size();
				iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse 							= 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					for(CanteenMgmtHeaderTbl l : list) {
						JsonArray row 				= 	new JsonArray();
						row.add(new JsonPrimitive(l.getCanteenMgmtHdrId()));
						if(l.getPayMode()!=null){
							row.add(new JsonPrimitive(l.getPayMode()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getGrandTotalAmt()!=null){
							row.add(new JsonPrimitive(l.getGrandTotalAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getIsHold()!=null && l.getIsHold()==1){
							row.add(new JsonPrimitive("Hold"));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getMasterCanteencustomerTbl()!=null){
							row.add(new JsonPrimitive(l.getMasterCanteencustomerTbl().getCustmorName()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						if(l.getHoldBy()!=null){
							row.add(new JsonPrimitive(l.getHoldBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						if(l.getTotalCgstAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalCgstAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalSgstAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalSgstAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						row.add(new JsonPrimitive("hold"));//hidden
						if(l.getMasterCanteencustomerTbl()!=null ){
							row.add(new JsonPrimitive(l.getMasterCanteencustomerTbl().getCustomerId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						data.add(row);
					}
					jsonResponse.add("aaData", data);
					response.getWriter().print(jsonResponse.toString());
					response.setContentType("text/html");
				    PrintWriter out 									= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()) {
				    	//return mapping.findForward(null);
				    	return mapping.findForward(null);
				    } else {
				    	return null;
				    }	
				} catch (JsonIOException e) {
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					//return mapping.findForward(null);
					return mapping.findForward(null);
				}
			}
			public ActionForward searchCustomerRecordsSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
				log.info("-----: searchCustomerRecordsSFS Method :-----"+LoginUserInfo.getUserInfo(request));
				//Collection<CanteenMgmtHeaderTbl> list			=	new ArrayList<CanteenMgmtHeaderTbl>();
				//Collection<Object[]> list			=	new ArrayList<Object[]>();
				Collection<CanteenMgmtHeaderTbl> list			=	new ArrayList<CanteenMgmtHeaderTbl>();
				JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
				
				String sEcho 									= 	param.sEcho;
				
				long pageNo										=	0;
				if(param.iDisplayStart==0){
					pageNo										=	1;
				}else{
					pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				EntityWithPageCount ep	=	dao.searchCustomerRecordsSFS(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
				list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
				int iTotalRecords; // total number of records (unfiltered)
				int iTotalDisplayRecords; //value will be set when code filters patient by keyword
				JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
				iTotalRecords 			= 	ep.getPageCount();//list.size();
				iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse 							= 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					for(CanteenMgmtHeaderTbl l : list) {
						JsonArray row 				= 	new JsonArray();
						row.add(new JsonPrimitive(l.getCanteenMgmtHdrId()));
						if(l.getPayMode()!=null){
							row.add(new JsonPrimitive(l.getPayMode()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getGrandTotalAmt()!=null){
							row.add(new JsonPrimitive(l.getGrandTotalAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getIsHold()!=null && l.getIsHold()==1){
							row.add(new JsonPrimitive("Hold"));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getMasterCanteencustomerTbl()!=null){
							row.add(new JsonPrimitive(l.getMasterCanteencustomerTbl().getCustmorName()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						if(l.getHoldBy()!=null){
							row.add(new JsonPrimitive(l.getHoldBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						if(l.getTotalCgstAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalCgstAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalSgstAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalSgstAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						row.add(new JsonPrimitive("customerRecall"));//hidden
						
						if(l.getMasterCanteencustomerTbl()!=null ){
							row.add(new JsonPrimitive(l.getMasterCanteencustomerTbl().getCustomerId())); // customer id cateenInfo[10]
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getDisAmt()!=null && l.getDisAmt().toString()!=""){
							row.add(new JsonPrimitive(l.getDisAmt()));	//discount amout cateenInfo[11]
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getDisPerc()!=null && l.getDisPerc().toString()!=""){
							row.add(new JsonPrimitive(l.getDisPerc()));	//discount % cateenInfo[12]
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getCardNo()!=null && l.getCardNo().toString()!=""){
							row.add(new JsonPrimitive(l.getCardNo()));	//card No cateenInfo[13]
						}else{
							row.add(new JsonPrimitive(""));
						}
						data.add(row);
					}
					jsonResponse.add("aaData", data);
					response.getWriter().print(jsonResponse.toString());
					response.setContentType("text/html");
				    PrintWriter out 									= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()) {
				    	//return mapping.findForward(null);
				    	return mapping.findForward(null);
				    } else {
				    	return null;
				    }	
				} catch (JsonIOException e) {
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					//return mapping.findForward(null);
					return mapping.findForward(null);
				}
			}
			@SuppressWarnings("unchecked")
			public ActionForward searchCancelBillSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
				log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
				//Collection<CanteenMgmtHeaderTbl> list			=	new ArrayList<CanteenMgmtHeaderTbl>();
				//Collection<Object[]> list			=	new ArrayList<Object[]>();
				Collection<CanteenMgmtHeaderTbl> list			=	new ArrayList<CanteenMgmtHeaderTbl>();
				JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
				
				String sEcho 									= 	param.sEcho;
				String fromDate1			=	request.getParameter("fromDate");
				String toDate1				=	request.getParameter("toDate");
				Date fromDate				=	null;
				Date toDate					=	null;
				
				long pageNo										=	0;
				if(param.iDisplayStart==0){
					pageNo										=	1;
				}else{
					pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				
				if(fromDate1!=null && !fromDate1.equals("")){
					fromDate=util.convertStringToDateFormat(fromDate1);
				}
				if(toDate1!=null && !toDate1.equals("")){
					toDate=util.convertStringToDateFormat(toDate1);
				}
				//System.out.println("--------toDate----------"+fromDate);
				//EntityWithPageCount ep	=	dao.searchHoldRecords(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
				EntityWithPageCount ep	=	dao.searchCancelBillSFS(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
				list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
				int iTotalRecords; // total number of records (unfiltered)
				int iTotalDisplayRecords; //value will be set when code filters patient by keyword
				JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
				iTotalRecords 			= 	ep.getPageCount();//list.size();
				iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse 							= 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					for(CanteenMgmtHeaderTbl l : list) {
						JsonArray row 				= 	new JsonArray();
						row.add(new JsonPrimitive(l.getCanteenMgmtHdrId()));
						if(l.getPayMode()!=null){
							row.add(new JsonPrimitive(l.getPayMode()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getGrandTotalAmt()!=null){
							row.add(new JsonPrimitive(l.getGrandTotalAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getPaymentFlag()!=null && l.getPaymentFlag()==1){
							row.add(new JsonPrimitive("Payment"));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getMasterCanteencustomerTbl()!=null){
							row.add(new JsonPrimitive(l.getMasterCanteencustomerTbl().getCustmorName()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getHoldBy()!=null){
							row.add(new JsonPrimitive(l.getHoldBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalCgstAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalCgstAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalSgstAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalSgstAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						row.add(new JsonPrimitive("cancelBill"));//hidden
						
						if(l.getMasterCanteencustomerTbl()!=null ){
							row.add(new JsonPrimitive(l.getMasterCanteencustomerTbl().getCustomerId())); // customer id cateenInfo[10]
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getDisAmt()!=null && l.getDisAmt().toString()!=""){
							row.add(new JsonPrimitive(l.getDisAmt()));	//discount amout cateenInfo[11]
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getDisPerc()!=null && l.getDisPerc().toString()!=""){
							row.add(new JsonPrimitive(l.getDisPerc()));	//discount % cateenInfo[12]
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getCardNo()!=null && l.getCardNo().toString()!=""){
							row.add(new JsonPrimitive(l.getCardNo()));	//card No cateenInfo[13]
						}else{
							row.add(new JsonPrimitive(""));
						}
						data.add(row);
					}
					jsonResponse.add("aaData", data);
					response.getWriter().print(jsonResponse.toString());
					response.setContentType("text/html");
				    PrintWriter out 									= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()) {
				    	//return mapping.findForward(null);
				    	return mapping.findForward(null);
				    } else {
				    	return null;
				    }	
				} catch (JsonIOException e) {
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					//return mapping.findForward(null);
					return mapping.findForward(null);
				}
			}
			
			public ActionForward searchReturnBillSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
				log.info("-----: search Method :-----"+LoginUserInfo.getUserInfo(request));
				Collection<CanteenMgmtHeaderTbl> list			=	new ArrayList<CanteenMgmtHeaderTbl>();
				JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
				String sEcho 									= 	param.sEcho;
				
				long pageNo										=	0;
				if(param.iDisplayStart==0){
					pageNo										=	1;
				}else{
					pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				EntityWithPageCount ep	=	dao.searchReturnBillSFS(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
				list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
				int iTotalRecords; // total number of records (unfiltered)
				int iTotalDisplayRecords; //value will be set when code filters patient by keyword
				JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
				iTotalRecords 			= 	ep.getPageCount();//list.size();
				iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse 							= 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					//log.info("----------iTotalDisplayRecords-----"+iTotalDisplayRecords);
					for(CanteenMgmtHeaderTbl l : list) {
						JsonArray row 				= 	new JsonArray();
						row.add(new JsonPrimitive(l.getCanteenMgmtHdrId()));
						if(l.getPayMode()!=null){
							row.add(new JsonPrimitive(l.getPayMode()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getGrandTotalAmt()!=null){
							row.add(new JsonPrimitive(l.getGrandTotalAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getPaymentFlag()!=null && l.getPaymentFlag()==1){
							row.add(new JsonPrimitive("Payment"));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getMasterCanteencustomerTbl()!=null){
							row.add(new JsonPrimitive(l.getMasterCanteencustomerTbl().getCustmorName()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getHoldBy()!=null){
							row.add(new JsonPrimitive(l.getHoldBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalCgstAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalCgstAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalSgstAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalSgstAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getTotalAmt()!=null){
							row.add(new JsonPrimitive(l.getTotalAmt()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						row.add(new JsonPrimitive("return"));//for return hidden
						
						if(l.getMasterCanteencustomerTbl()!=null ){
							row.add(new JsonPrimitive(l.getMasterCanteencustomerTbl().getCustomerId())); // customer id cateenInfo[10]
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getDisAmt()!=null && l.getDisAmt().toString()!=""){
							row.add(new JsonPrimitive(l.getDisAmt()));	//discount amout cateenInfo[11]
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getDisPerc()!=null && l.getDisPerc().toString()!=""){
							row.add(new JsonPrimitive(l.getDisPerc()));	//discount % cateenInfo[12]
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(l.getCardNo()!=null && l.getCardNo().toString()!=""){
							row.add(new JsonPrimitive(l.getCardNo()));	//card No cateenInfo[13]
						}else{
							row.add(new JsonPrimitive(""));
						}
						data.add(row);
					}
					jsonResponse.add("aaData", data);
					response.getWriter().print(jsonResponse.toString());
					response.setContentType("text/html");
				    PrintWriter out 									= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()) {
				    	return mapping.findForward(null);
				    } else {
				    	return null;
				    }	
				} catch (JsonIOException e) {
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					return mapping.findForward(null);
				}
			}
		
			public ActionForward cancelBill(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
				log.info("------: cancelBill :------");
				HttpSession session								=	request.getSession(false);
				try{
					TokenProcessor tp		=	TokenProcessor.getInstance();
					if(tp.isTokenValid(request,true)) {
						CanteenMgmtHeaderTbl bean						=	(CanteenMgmtHeaderTbl)form;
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
						long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 	    =	new java.util.Date();
						
						if(request.getParameter("canteenMgmt")!=null && !request.getParameter("canteenMgmt").equals("")){
							bean = (CanteenMgmtHeaderTbl)util.getObject("CanteenMgmtHeaderTbl", "canteenMgmtHdrId", request.getParameter("canteenMgmt"), 0, 0l);
						}
						if(bean!=null && bean.getCanteenMgmtHdrId()!=null && !bean.getCanteenMgmtHdrId().equals("")){
							if(request.getParameter("payMode")!=null && !request.getParameter("payMode").equals("")){
								bean.setPayMode(request.getParameter("payMode"));
						}
						if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("totAmt")));
						}
						if(request.getParameter("cgstAmt")!=null && !request.getParameter("cgstAmt").equals("")){
							bean.setTotalCgstAmt(Double.parseDouble(request.getParameter("cgstAmt")));
						}
						if(request.getParameter("sgstAmt")!=null && !request.getParameter("sgstAmt").equals("")){
							bean.setTotalSgstAmt(Double.parseDouble(request.getParameter("sgstAmt")));
						}
						if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("totAmt")));
						}
						if(request.getParameter("grandTotAmt")!=null && !request.getParameter("grandTotAmt").equals("")){
							bean.setGrandTotalAmt(Double.parseDouble(request.getParameter("grandTotAmt")));
							bean.setRefundAmt(Double.parseDouble(request.getParameter("grandTotAmt"))); //for refund after cancel bill
						}
						bean.setIsHold((byte)0);
						bean.setIsCancel((byte)1);
						//bean.setIsDiscount((byte)0);
						bean.setIsReturn((byte)1);
						//bean.setPaymentFlag((byte)0);
						
						bean.setCancelledBy(genBy);
						bean.setCancelledDateTime(resultdate);
						
						String id									=	"";
						boolean cancelFlag							=	false;
						cancelFlag = util.update(bean);
						boolean updateItemFlag						=	false;
						int totRows	=	0;
						if (request.getParameter("lilength") !=null && !request.getParameter("lilength").equals("")) {
							totRows 								= 	Integer.parseInt(request.getParameter("lilength"));
						}
						if(totRows>0){
							if(bean!=null && !bean.equals("")){
								//bean.setCanteenMgmtHdrId(id);
								//saveFlag							=	util.save(bean);
							//	if(saveFlag){
									for(int i=1;i<=totRows;i++){
										//if(request.getParameter("line"+i)!=null && request.getParameter("line"+i).toString().equals("on")){
											CanteenMgmtItemTbl itemBean					=	new CanteenMgmtItemTbl();
											
											MasterItemCreationTbl mic					=	null;
											itemBean.setCanteenMgmtHeaderTbl(bean);
											itemBean.setItemLineNumber(i);
											if(request.getParameter("itemId"+i)!=null && !request.getParameter("itemId"+i).equals("")){
												String itemId = request.getParameter("itemId"+i);
												itemBean = (CanteenMgmtItemTbl)util.getObjectWithTwoConditions("CanteenMgmtItemTbl", "canteenMgmtHeaderTbl.canteenMgmtHdrId", bean.getCanteenMgmtHdrId(), "masterItemCreationTbl.itemId", itemId);
												
												mic	=	new MasterItemCreationTbl();
												mic.setItemId(Integer.parseInt(request.getParameter("itemId"+i)));
												itemBean.setMasterItemCreationTbl(mic);
											}
											if(request.getParameter("itemDesc"+i)!=null && !request.getParameter("itemDesc"+i).equals("")){
												itemBean.setItemDesc(request.getParameter("itemDesc"+i));
											}
											if(request.getParameter("billAmtId"+i)!=null && !request.getParameter("billAmtId"+i).equals("")){
												itemBean.setPrice(Double.parseDouble(request.getParameter("billAmtId"+i)));
											}
											
											if(request.getParameter("quantityItem"+i)!=null && !request.getParameter("quantityItem"+i).equals("")){
												itemBean.setReturnQty(Integer.parseInt(request.getParameter("quantityItem"+i)));
											}else{
												itemBean.setReturnQty(0);
											}
											String Gstvalues 				=	request.getParameter("cgst"+i);
											String[] Gstvalues1 = Gstvalues.split(",");
											if(Gstvalues1[0]!=null && Gstvalues1[0]!=""){
												itemBean.setCgstPercentage(Double.parseDouble(Gstvalues1[0]));
												itemBean.setSgstPercentage(Double.parseDouble(Gstvalues1[0]));
											}
											if(Gstvalues1[1]!=null && Gstvalues1[1]!=""){
												itemBean.setCgstAmt(Double.parseDouble(Gstvalues1[1]));
												itemBean.setSgstAmt(Double.parseDouble(Gstvalues1[1]));
											}
											itemBean.setRefundFlag((byte)1);
											if(bean.getCanteenMgmtHdrId()!=null && !bean.getCanteenMgmtHdrId().equals("")){
												updateItemFlag								=	util.update(itemBean);
											}/*else{
												boolean saveItemFlag						=	false;
												itemBean.setItemLineNumber(i);
												saveItemFlag								=	util.save(itemBean);
												
											}*/
									//	}
									
								}
							}
							}else{
								request.setAttribute("status","Please select atleast one item to return");
							}
						
						if(cancelFlag && updateItemFlag){
							request.setAttribute("status","Canteen Order cancelled with id:-"+bean.getCanteenMgmtHdrId());
						}else{
							request.setAttribute("status","Failed to cancelled Canteen Bill");
								}
							}else{
								request.setAttribute("status","Please select Existing bills to cancel");
							}
						}
					//}
				}catch(Exception e)	{
					util.printStackTraceMessage(e);
					log.error(e);
					request.setAttribute("status","Transaction Failed");
				}
				return mapping.findForward("displayCanteenBill");
			}

			//return bill
			public ActionForward returnBill(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
				log.info("------: returnBill :------");
				HttpSession session								=	request.getSession(false);
				ArrayList list									=	new ArrayList();
				try{
					TokenProcessor tp		=	TokenProcessor.getInstance();
					if(tp.isTokenValid(request,true)) {
						//PurchaseOrderTbl bean						=	(PurchaseOrderTbl)form;
						CanteenMgmtHeaderTbl bean						=	(CanteenMgmtHeaderTbl)form;
						SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
						MasterCanteenCustomerTbl mcc						=	new MasterCanteenCustomerTbl();
						
						UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						Integer storeIdforloginuser  =  user.getMasterStoreTbl().getStoreId();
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
						long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 	    =	new java.util.Date();
						
						if(request.getParameter("canteenMgmt")!=null && !request.getParameter("canteenMgmt").equals("")){
							bean = (CanteenMgmtHeaderTbl)util.getObject("CanteenMgmtHeaderTbl", "canteenMgmtHdrId", request.getParameter("canteenMgmt"), 0, 0l);
						}
						if(request.getParameter("payMode")!=null && !request.getParameter("payMode").equals("")){
							bean.setPayMode(request.getParameter("payMode"));
						}
						if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("totAmt")));
						}
						if(request.getParameter("cgstAmt")!=null && !request.getParameter("cgstAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("cgstAmt")));
						}
						if(request.getParameter("sgstAmt")!=null && !request.getParameter("sgstAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("sgstAmt")));
						}
						
						if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("totAmt")));
						}
						if(request.getParameter("refundAmt")!=null && !request.getParameter("refundAmt").equals("")){
							bean.setRefundAmt(Double.parseDouble(request.getParameter("refundAmt")));
						}
						//bean.setIsHold((byte)0);
						//bean.setIsCancel((byte)1);
						//bean.setIsDiscount((byte)0);
						bean.setIsReturn((byte)1);
						//bean.setPaymentFlag((byte)0);
						
						bean.setReturnedBy(genBy);
						bean.setReturnedDateTime(resultdate);
						
						int year 									= 	Calendar.getInstance().get(Calendar.YEAR);
						boolean saveFlag							=	false;
						boolean updateItemFlag						=	false;
						int totRows	=	0;
						if (request.getParameter("lilength") !=null && !request.getParameter("lilength").equals("")) {
							totRows 								= 	Integer.parseInt(request.getParameter("lilength"));
						}
						int checkCount=0;
						for(int i=1;i<=totRows;i++){
						if(request.getParameter("retChk"+i)!=null && request.getParameter("retChk"+i).toString().equals("yes")){
							checkCount++;
							}
						}
						boolean updateFlag							=	false;
						if(checkCount<=0){
							request.setAttribute("status","Please select atleast one item to return");
							
						}else{
							updateFlag = util.update(bean);
							
						if(totRows>0){
							if(bean!=null && !bean.equals("")){
								//bean.setCanteenMgmtHdrId(id);
								//saveFlag							=	util.save(bean);
							//	if(saveFlag){
									for(int i=1;i<=totRows;i++){
										//if(request.getParameter("line"+i)!=null && request.getParameter("line"+i).toString().equals("on")){
											CanteenMgmtItemTbl itemBean					=	new CanteenMgmtItemTbl();
											
											MasterItemCreationTbl mic					=	null;
											itemBean.setCanteenMgmtHeaderTbl(bean);
											itemBean.setItemLineNumber(i);
											//itemBean.setCanteenMgmtHeaderTbl(id);
										if(request.getParameter("retChk"+i)!=null && request.getParameter("retChk"+i).toString().equals("yes")){		
											if(request.getParameter("itemId"+i)!=null && !request.getParameter("itemId"+i).equals("")){
												
												String itemId = request.getParameter("itemId"+i);
												itemBean = (CanteenMgmtItemTbl)util.getObjectWithTwoConditions("CanteenMgmtItemTbl", "canteenMgmtHeaderTbl.canteenMgmtHdrId", bean.getCanteenMgmtHdrId(), "masterItemCreationTbl.itemId", itemId);
												
												mic	=	new MasterItemCreationTbl();
												mic.setItemId(Integer.parseInt(request.getParameter("itemId"+i)));
												itemBean.setMasterItemCreationTbl(mic);
											}
											if(request.getParameter("itemDesc"+i)!=null && !request.getParameter("itemDesc"+i).equals("")){
												itemBean.setItemDesc(request.getParameter("itemDesc"+i));
											}
											if(request.getParameter("billAmtId"+i)!=null && !request.getParameter("billAmtId"+i).equals("")){
												itemBean.setPrice(Double.parseDouble(request.getParameter("billAmtId"+i)));
											}
											/*if(request.getParameter("quantityItem"+i)!=null && !request.getParameter("quantityItem"+i).equals("")){
												itemBean.setQty(Integer.parseInt(request.getParameter("quantityItem"+i)));
											}else{
												itemBean.setQty(0);
											}*/
											double returnItemDiscountAmt=0.00;
											if((request.getParameter("quantityItem"+i)!=null && !request.getParameter("quantityItem"+i).equals("")) && 
													(itemBean.getQty()!=null && !itemBean.getQty().equals(""))){
												
												if((itemBean.getQty()!=Integer.parseInt(request.getParameter("quantityItem"+i)) && request.getParameter("discount"+i)!=null && !request.getParameter("discount"+i).equals("")) 
														&& itemBean.getItemWiseDiscountAmt()!=null && !itemBean.getItemWiseDiscountAmt().equals("")){
													//returnItemDiscountAmt = itemBean.getItemWiseDiscountAmt()-Double.parseDouble(request.getParameter("discount"+i));
													returnItemDiscountAmt = Double.parseDouble(request.getParameter("discount"+i));
													itemBean.setItemWiseRetDiscountAmt(returnItemDiscountAmt);	//for saving  itemwise refund amount
												}else{
													itemBean.setItemWiseRetDiscountAmt(0.00);
												}
												
											}
											if(request.getParameter("quantityItem"+i)!=null && !request.getParameter("quantityItem"+i).equals("")){
												itemBean.setReturnQty(Integer.parseInt(request.getParameter("quantityItem"+i)));
											}else{
												itemBean.setReturnQty(0);
											}
											String Gstvalues 				=	request.getParameter("cgst"+i);
											String[] Gstvalues1 = Gstvalues.split(",");
											if(Gstvalues1[0]!=null && Gstvalues1[0]!=""){
												itemBean.setCgstPercentage(Double.parseDouble(Gstvalues1[0]));
												itemBean.setSgstPercentage(Double.parseDouble(Gstvalues1[0]));
											}
											if(Gstvalues1[1]!=null && Gstvalues1[1]!=""){
												itemBean.setCgstAmt(Double.parseDouble(Gstvalues1[1]));
												itemBean.setSgstAmt(Double.parseDouble(Gstvalues1[1]));
											}
											itemBean.setRefundFlag((byte)1);
											if(bean.getCanteenMgmtHdrId()!=null && !bean.getCanteenMgmtHdrId().equals("")){
												updateItemFlag								=	util.update(itemBean);
											}/*else{
												boolean saveItemFlag						=	false;
												itemBean.setItemLineNumber(i);
												saveItemFlag								=	util.save(itemBean);
												
											}*/
									//	}
									}else{
										request.setAttribute("status","Please select atleast one item to return");
										//break;
									}
								}
							}
							}else{
								request.setAttribute("status","Please select atleast one item to return");
							}
						
						if(updateFlag && updateItemFlag){
							request.setAttribute("status","Canteen return Generated successfully with id:-"+bean.getCanteenMgmtHdrId());
							request.setAttribute("printStatus","return");
						}else{
							request.setAttribute("status","Failed to return Canteen Order");
								}
					}
							}
				}catch(Exception e)	{
					util.printStackTraceMessage(e);
					log.error(e);
					request.setAttribute("status","Transaction Failed");
				}
			
				return mapping.findForward("displayCanteenBill");
			}
			
			//customerBillPayment method
			public ActionForward customerBillPayment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
				log.info("------: customerBillPayment :------");
				HttpSession session								=	request.getSession(false);
				ArrayList list									=	new ArrayList();
				try{
					TokenProcessor tp		=	TokenProcessor.getInstance();
					if(tp.isTokenValid(request,true)) {
						//PurchaseOrderTbl bean						=	(PurchaseOrderTbl)form;
						CanteenMgmtHeaderTbl bean						=	(CanteenMgmtHeaderTbl)form;
						SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
						MasterCanteenCustomerTbl mcc						=	new MasterCanteenCustomerTbl();
						
						UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
						Integer storeIdforloginuser  =  user.getMasterStoreTbl().getStoreId();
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
						long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 	    =	new java.util.Date();
						
						if(request.getParameter("canteenMgmt")!=null && !request.getParameter("canteenMgmt").equals("")){
							bean = (CanteenMgmtHeaderTbl)util.getObject("CanteenMgmtHeaderTbl", "canteenMgmtHdrId", request.getParameter("canteenMgmt"), 0, 0l);
						}
						if(request.getParameter("payMode")!=null && !request.getParameter("payMode").equals("")){
							bean.setPayMode(request.getParameter("payMode"));
						}
						if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("totAmt")));
						}
						if(request.getParameter("cgstAmt")!=null && !request.getParameter("cgstAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("cgstAmt")));
						}
						if(request.getParameter("sgstAmt")!=null && !request.getParameter("sgstAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("sgstAmt")));
						}
						
						if(request.getParameter("totAmt")!=null && !request.getParameter("totAmt").equals("")){
							bean.setTotalAmt(Double.parseDouble(request.getParameter("totAmt")));
						}
						if(request.getParameter("refundAmt")!=null && !request.getParameter("refundAmt").equals("")){
							bean.setRefundAmt(Double.parseDouble(request.getParameter("refundAmt")));
						}
						bean.setCustPayFlag((byte)1);
						bean.setPayStatus("Paid");
						//String tableDate=sdf.format(bean.getGeneratedDateTime()); 
						//String todayDate= sdf.format(resultdate); 
					    //ate date1=new SimpleDateFormat("dd/MM/yyyy").parse(sDate1);
						
						
						//String tableDate=sdf.format(bean.getGeneratedDateTime());
						/*if(!tableDate.equals(todayDate)){
							bean.setPayStatus("Dues paid");
						}else{
							bean.setPayStatus("Dues");
						}*/
						//bean.setIsCancel((byte)1);
						//bean.setIsDiscount((byte)0);
						//bean.setIsReturn((byte)1);
						//bean.setPaymentFlag((byte)0);
						if((request.getParameter("discountPer")!=null && !request.getParameter("discountPer").equals("")) && Double.parseDouble(request.getParameter("discountPer"))>0){
							bean.setDisPerc(Double.parseDouble(request.getParameter("discountPer")));
							bean.setIsDiscount((byte)1);
							bean.setDiscountBy(genBy);
							bean.setDiscountDateTime(resultdate);
							
							if(request.getParameter("disAmt")!=null && !request.getParameter("disAmt").equals("")){
								bean.setDisAmt(Double.parseDouble(request.getParameter("disAmt")));
							}
						}
						bean.setCustPayGeneratedBy(genBy);
						bean.setCustPayGeneratedDateTime(resultdate);
						
						boolean updateFlag							=	false;
						updateFlag = util.update(bean);
						
					//	String id									=	"";
						int year 									= 	Calendar.getInstance().get(Calendar.YEAR);
						boolean saveFlag							=	false;
						boolean updateItemFlag						=	false;
						int totRows	=	0;
						if (request.getParameter("lilength") !=null && !request.getParameter("lilength").equals("")) {
							totRows 								= 	Integer.parseInt(request.getParameter("lilength"));
						}
						if(totRows>0){
							if(bean!=null && !bean.equals("")){
								//bean.setCanteenMgmtHdrId(id);
								//saveFlag							=	util.save(bean);
							//	if(saveFlag){
									for(int i=1;i<=totRows;i++){
										//if(request.getParameter("line"+i)!=null && request.getParameter("line"+i).toString().equals("on")){
											CanteenMgmtItemTbl itemBean					=	new CanteenMgmtItemTbl();
											
											MasterItemCreationTbl mic					=	null;
											itemBean.setCanteenMgmtHeaderTbl(bean);
											itemBean.setItemLineNumber(i);
											if(request.getParameter("itemId"+i)!=null && !request.getParameter("itemId"+i).equals("")){
												
												String itemId = request.getParameter("itemId"+i);
												itemBean = (CanteenMgmtItemTbl)util.getObjectWithTwoConditions("CanteenMgmtItemTbl", "canteenMgmtHeaderTbl.canteenMgmtHdrId", bean.getCanteenMgmtHdrId(), "masterItemCreationTbl.itemId", itemId);
												
												mic	=	new MasterItemCreationTbl();
												mic.setItemId(Integer.parseInt(request.getParameter("itemId"+i)));
												itemBean.setMasterItemCreationTbl(mic);
											}
											if(request.getParameter("itemDesc"+i)!=null && !request.getParameter("itemDesc"+i).equals("")){
												itemBean.setItemDesc(request.getParameter("itemDesc"+i));
											}
											if(request.getParameter("billAmtId"+i)!=null && !request.getParameter("billAmtId"+i).equals("")){
												itemBean.setPrice(Double.parseDouble(request.getParameter("billAmtId"+i)));
											}
											if(request.getParameter("quantityItem"+i)!=null && !request.getParameter("quantityItem"+i).equals("")){
												itemBean.setQty(Integer.parseInt(request.getParameter("quantityItem"+i)));
											}else{
												itemBean.setQty(0);
											}
											//itemBean.setRefundFlag((byte)1);
											if(bean.getCanteenMgmtHdrId()!=null && !bean.getCanteenMgmtHdrId().equals("")){
												updateItemFlag								=	util.update(itemBean);
											}/*else{
												boolean saveItemFlag						=	false;
												itemBean.setItemLineNumber(i);
												saveItemFlag								=	util.save(itemBean);
												
											}*/
									//	}
									//}
								}
							}
							}else{
								request.setAttribute("status","Please select atleast one item to return");
							}
						if(updateFlag && updateItemFlag){
							request.setAttribute("status","Customer Payment done successfully with id:-"+bean.getCanteenMgmtHdrId());
							//request.setAttribute("canteenMgmtHdrId",bean.getCanteenMgmtHdrId());
							request.setAttribute("printStatus","customerPayment");
						}else{
							request.setAttribute("status","Failed to pay customer bill");
								}
							}
				}catch(Exception e)	{
					util.printStackTraceMessage(e);
					log.error(e);
					request.setAttribute("status","Transaction Failed");
				}
			
				return mapping.findForward("displayCanteenBill");
			}
			
}
