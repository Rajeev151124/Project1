package com.cgsl.neura.finance;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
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
import org.hibernate.Session;

import com.cgsl.neura.bean.AuthorizeHeaderTbl;
import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.MultiModeRefundDetailsTbl;
import com.cgsl.neura.bean.OnlinePaymentDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.PaymentServiceDetailsTbl;
import com.cgsl.neura.bean.RefundHeaderTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.ClinicalRecordAjaxAction;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","unused","static-access"})
public class RefundDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(RefundDBAction.class);
	Utility util 			 = 	Utility.getInstance();
	RefundDao dao 			 = 	new RefundDao();
	PaymentDAO paymentDao	 =	new PaymentDAO();
	ClinicalRecordAjaxAction craa = new ClinicalRecordAjaxAction();
	public ActionForward esearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException {
		
		try {
			String billId     					=   "";
			String patientId 					=	"";
			String episodeId					=	"";
			double authAmount 					= 	0.00;
			double authDiscountAmount 			= 	0.00;
			double remainAmount 				= 	0.00;
			double canceledPrice 				= 	0.00;
			double refundAmount  				= 	0.00;
			double updatedAuthamount  			= 	0.00;
			PatientDetailsTbl 			patObj 	= 	null;
			EpisodeDetailsTbl 			epiObj	= 	null;
			AuthorizeHeaderTbl 			authTbl = 	null;
			PatientPaymentHeaderTbl    bean   	= 	null;
			ArrayList 				cancelList 	= 	null;
			ArrayList 				serList		= 	new ArrayList();
			ArrayList 				authList 	= 	new ArrayList();
			
			if(request.getParameter("patId")!= null && !request.getParameter("patId").equals("")){
				patientId	=	request.getParameter("patId");
				patObj = new PatientDetailsTbl();
				patObj.setPatientId(patientId);
			}
			
			if(request.getParameter("epiId")!= null && !request.getParameter("epiId").equals("")){
				episodeId	=	request.getParameter("epiId");
				epiObj = new EpisodeDetailsTbl();
				epiObj.setEpisodeId(episodeId);
			}
			
			String displayStatus				=	""; 
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf				=	new SimpleDateFormat(util.getDateFormat());
			
			//request getting the billNo. but here named as receiptNo
			if (request.getParameter("receiptNo") != null) {
				billId 		 =   request.getParameter("receiptNo");
								
				String billNo=billId.substring(0,4);
				if(billNo.equalsIgnoreCase("OPIV")){
								
						//start of the new refund code
						cancelList = dao.getCanceledServicesForOPdRefund(patientId, episodeId,billId);
						if(cancelList!= null && cancelList.size()>0){
							Iterator itr1	=	cancelList.iterator(); 
							while(itr1.hasNext()){
								PaymentServiceDetailsTbl psdt = (PaymentServiceDetailsTbl)itr1.next();
								serList.add(psdt.getEpisodeServiceRenderedTbl().getServiceRenderedId());
								canceledPrice = canceledPrice + psdt.getPayAmount();
							}
						bean	=   dao.getBillingInfo(billId);
						
						if(bean!= null){
							authList = (ArrayList)dao.getAuthorizedAmount(patientId, episodeId,billId);
							if(authList.size()>0){
								Iterator itr2= authList.iterator();
								while(itr2.hasNext()){
									authTbl = (AuthorizeHeaderTbl)itr2.next();
									authAmount = authTbl.getAuthorizeAmount();
								}
							}
						//code to update refund Flag in EpisodeServiceRenderedTbl
							
						//code for totalDiscountAmount
						double totalDiscountAmnt	=	dao.getTotalDiscountAmount(patientId, episodeId, billId, serList);
						remainAmount = Math.round(canceledPrice - totalDiscountAmnt);
						
						//for authorised discount amount
						if(totalDiscountAmnt == 0.00){
							authDiscountAmount = dao.getAuthorizedDiscountAmount(patientId, episodeId, billId);
						}
						
						if(authAmount>0){
							//if partial bill amount was paid
							if(remainAmount > authAmount){
								refundAmount = remainAmount - authAmount;
								updatedAuthamount = 0.00;
								//update auth amount when refund is more and auth is less...
								
							}else if(remainAmount==authAmount){
								updatedAuthamount = authAmount-remainAmount;
								//no need of refund
								//updating the refund flag
								request.setAttribute("Message", "No Refund on this Bill Number. OutStanding Amount is Reduced:-"+billId+"Please click on Save Button");
							}else if(remainAmount < authAmount){
								updatedAuthamount = authAmount-remainAmount;
								//no need of refund
								
								//updating the refund flag
								request.setAttribute("Message", "No Refund on this Bill Number. OutStanding Amount is Reduced:-"+billId+"Please click on Save Button");
							}
							
							//code for closing bill when authorized amount=0
							
						}else{
							//if total bill amount was paid
							
							refundAmount = Math.round(remainAmount*100)/100;
							request.setAttribute("refundAmount",refundAmount);
						}
						//end of the new refund code
						request.setAttribute("FormBean", bean);
						request.setAttribute("outStanding",authAmount);
						request.setAttribute("discountAmount", totalDiscountAmnt);
						request.setAttribute("authorisedDiscountAmount", authDiscountAmount);
						request.setAttribute("canceldServiceInfo", cancelList);
						request.setAttribute("refundAmount",refundAmount);
						request.setAttribute("newOutStanding", updatedAuthamount);
						request.setAttribute("receiptNo", billId);//Added By Ashok
						
						
							} else {
								request.setAttribute("Message", "Result Not Found");
							}
						}else{
							request.setAttribute("Message", "No Services Cancelled on this Bill Number :-"+billId);
						}
					}
			else{
					request.setAttribute("Message", "Invalid Bill Number");
				}
			}else{
				request.setAttribute("Message", "Please Enter Bill Number");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	//Modified Code by Anil Kumar.T for finance transaction
	//Modified by Sandeep from 15th April  onwards
	public ActionForward RefundSave(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		try {	
			TokenProcessor tp				=		TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				RefundHeaderTbl vo 			= 		new RefundHeaderTbl();
				PatientDetailsTbl   pat   	= 		null;
				EpisodeDetailsTbl  epi 		=		null;
				OnlinePaymentDetailsTbl opdt=		new OnlinePaymentDetailsTbl();
				String billNo				=		"";
				String billId 				=		"";
				String patientId			=		"";
				String episodeId			= 		"";
				ArrayList serList 			=		null;
				double amtPaid		=	0.00;
				double totDiscount	=	0.00;
				double outStanding 	= 	0.00;
				double totalAmount	=   0.00;
				String refundType	=	"";
				String id 			= 	"";
				double refundAmount = 	0.00;
				boolean authStatus;
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat	=	new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
					vo.setPatientDetailsTbl(pat);
					patientId=request.getParameter("patientId");
					opdt.setPatientDetailsTable(pat);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			  		epi = new EpisodeDetailsTbl();
					epi.setEpisodeId(request.getParameter("episodeId"));
					episodeId = request.getParameter("episodeId");
					vo.setEpisodeDetailsTbl(epi);	  
					opdt.setEpisodeDetailsTable(epi);
				}
				
				if(request.getParameter("billNo")!=null && !request.getParameter("billNo").equals("")){
			  		PatientPaymentHeaderTbl pay = new PatientPaymentHeaderTbl();
			  		pay.setBillNo(request.getParameter("billNo"));
			  		billId = request.getParameter("billNo");
			  	 	vo.setPatientPaymentHeaderTbl(pay);
			  	 	billNo=pay.getBillNo().substring(0,4);
				}
				
			  	 vo.setIsMultipleRefund((byte)0);
			  	 if(request.getParameter("refund")!=null && !request.getParameter("refund").equals("")){
			  		refundAmount = Double.parseDouble(request.getParameter("refund"));
					 vo.setTotalRefundAmount(Double.parseDouble(request.getParameter("refund")));
					// refundAmount=vo.getTotalRefundAmount();
				 }
				 if(request.getParameter("recievedBy")!=null && !request.getParameter("recievedBy").equals("")){
					 vo.setReceivedBy(request.getParameter("recievedBy"));
				 }
				 if(request.getParameter("phoneNo")!=null && !request.getParameter("phoneNo").equals("")){
					 vo.setContactNo(request.getParameter("phoneNo"));
				 }
				 if(request.getParameter("authorisedBy")!=null && !request.getParameter("authorisedBy").equals("")){
					 vo.setAuthorisedBy(request.getParameter("authorisedBy"));
				 }
				 if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
					 vo.setRemarks(request.getParameter("remarks"));
				 }
				 if(request.getParameter("discount")!=null && !request.getParameter("discount").equals("")){
					 totDiscount = Double.parseDouble(request.getParameter("discount"));
					 vo.setDiscountAmount(totDiscount);
				 }
				 if(request.getParameter("amtPaid")!=null && !request.getParameter("amtPaid").equals("")){
					  amtPaid = Double.parseDouble(request.getParameter("amtPaid"));
					  vo.setPaidAmount(amtPaid);
				 }
				 if(request.getParameter("totAmount")!=null && !request.getParameter("totAmount").equals("")){
					 totalAmount = Double.parseDouble(request.getParameter("totAmount"));
					  vo.setTotalAmount(totalAmount);
				 }
				 String opdGlAccount			=	"";
				 String discountGlAccount		=	"";
				 EpisodePayerPlanTbl payer=util.getActivePayerPlanForPatient(vo.getPatientDetailsTbl().getPatientId(), vo.getEpisodeDetailsTbl().getEpisodeId());
				if(payer!=null && payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
					 opdGlAccount			=	util.getOpCashGlAccount();
					 discountGlAccount		=	util.getOpDiscountGlAccount();
				 }else{
					 opdGlAccount			=	util.getOpCreditGlAccount();
					 discountGlAccount		=	util.getOpDiscountGlAccount();
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				String userBy			=	"";
				if(user.getEmpDetailsTbl()!=null){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getFirstName();
					
				}
				vo.setConsultantDr(userBy);
				// Not used commented 
		 		Integer patCategoryId 	= 	paymentDao.getPatientCategory(patientId);
				vo.setGeneratedBy(genBy);
				Date date				=	new Date();					
				Calendar cal 			= 	Calendar.getInstance();
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				vo.setGeneratedDate(date);
				vo.setGeneratedTime(cal.getTime());
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				if(refundAmount>0){
					id = util.getCurrentRunningNumber(1032,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				}else if(refundAmount==0.00 && id.equals("")){
					
					if(request.getParameter("newOutStanding")!= null && !request.getParameter("newOutStanding").equals("")){
						outStanding = Double.parseDouble(request.getParameter("newOutStanding"));
					}
					ArrayList authList = (ArrayList)dao.getAuthorizedAmount(patientId, episodeId,billId);
					if(authList.size()>0){
						Iterator itr2= authList.iterator();
						while(itr2.hasNext()){
						AuthorizeHeaderTbl	authTbl = (AuthorizeHeaderTbl)itr2.next();
							authTbl.setAuthorizeAmount(outStanding);
							authStatus = util.update(authTbl);
						}
					}
					
					ArrayList cancelList = dao.getCanceledServicesForOPdRefund(patientId, episodeId,billId);
					serList = new ArrayList();
					if(cancelList!= null && cancelList.size()>0){
						Iterator itr1	=	cancelList.iterator(); 
						while(itr1.hasNext()){
							PaymentServiceDetailsTbl psdt = (PaymentServiceDetailsTbl)itr1.next();
							serList.add(psdt.getEpisodeServiceRenderedTbl().getServiceRenderedId());
						}
					}
					//code for updating the refundFlag=1	
					boolean flagStatus = dao.updateRefundFlag(patientId, episodeId, serList);
				}
				if(id!=null && !id.equals("")){
					vo.setRefundId(id);
					opdt.setRefundHeaderTable(vo);
					vo.setCreditMemoRefNo(id);
					vo.setBillRefNo(id);
					vo.setCompleteFlag((byte)0);
					boolean flag 	=	util.save(vo);
					
					//code for updating refund flag in EpisodeServiceRenderedTbl
					if(flag){
						//code for updating the outStanding amount
						if(request.getParameter("newOutStanding")!= null && !request.getParameter("newOutStanding").equals("")){
							outStanding = Double.parseDouble(request.getParameter("newOutStanding"));
						}
						//here outstanding amount is set to 0 when refund>authAmount
						ArrayList authList = (ArrayList)dao.getAuthorizedAmount(patientId, episodeId,billId);
						if(authList.size()>0){
							Iterator itr2= authList.iterator();
							while(itr2.hasNext()){
							AuthorizeHeaderTbl	authTbl = (AuthorizeHeaderTbl)itr2.next();
								authTbl.setAuthorizeAmount(outStanding);
								authStatus = util.update(authTbl);
							}
						}
						//add status message here ... amount is rounded to auth amount
						
						//code for updating the refund Flag
						ArrayList cancelList = dao.getCanceledServicesForOPdRefund(patientId, episodeId,billId);
						
					    serList = new ArrayList();
						if(cancelList!= null && cancelList.size()>0){
							Iterator itr1	=	cancelList.iterator(); 
							while(itr1.hasNext()){
								PaymentServiceDetailsTbl psdt = (PaymentServiceDetailsTbl)itr1.next();
								serList.add(psdt.getEpisodeServiceRenderedTbl().getServiceRenderedId());
							}
						}
						//code for updating the refundFlag=1
						String billNumber=dao.printRefundDetails(vo,cancelList,request);
						request.setAttribute("refundPrint", billNumber);
					}
					
					if(flag){
						util.updateCurrentRunningNumber(1032,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						dao.updateRefundInPaymentDetails(vo);
						if(request.getParameter("refund")!=null && !request.getParameter("refund").equals("") && Double.parseDouble(request.getParameter("refund")) > 0){
							//when Refund amount is available... 
							boolean completeFlag=false;
							ArrayList cancelServList = dao.getCanceldServiceInfo(request.getParameter("billNo")); 
							
							if(cancelServList!=null && cancelServList.size()>0){
								Iterator it = cancelServList.iterator();
								double dis = 0.00;
								double servPrice = 0.00;
								String invoiceNo = "";
								String clearenceNo = "";
								String payNo		=	"";
								ArrayList	dgList	=	new ArrayList();
								while(it.hasNext()){
									Object[] obj	=	(Object[])it.next();
									if(obj.length > 6){
										servPrice = servPrice+Double.parseDouble(obj[0].toString());
										dis = dis+Double.parseDouble(obj[2].toString());
										
									}else{
										servPrice = servPrice+Double.parseDouble(obj[0].toString());
									}
								}
								
									
									if(servPrice	!=	(totDiscount+amtPaid)){
										//cancelld services are less than ordered services[Ex.when cancel the n serv Outof (m+n) services] 
										
										Iterator it1 = cancelServList.iterator();
										while(it1.hasNext()){
											PaymentInvoiceVO bean = new PaymentInvoiceVO();
											String materialId = "";
											bean.setPatientId(patientId);
											bean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
											bean.setGenerateDate(resultdate);
											bean.setUnAuthAmount(servPrice-dis);
											bean.setDisAmount(dis);
											Object[] obj	=	(Object[])it1.next();
											if(obj.length > 6){
												bean.setItemAmount(Double.parseDouble(obj[0].toString()));
												bean.setDisByService(Double.parseDouble(obj[2].toString()));
												materialId	=	obj[3].toString();
												
											}else{
												bean.setItemAmount(Double.parseDouble(obj[0].toString()));
												bean.setDisByService(0.00);
												materialId	=	obj[2].toString();
											}
											String pcenter				=	paymentDao.getProfitCenter(materialId);
											String deptDesc				=	paymentDao.getDepartmentDesc(materialId);
											bean.setProfitCenterByItem(pcenter);
											bean.setDeptDesc(deptDesc);
											bean.setPatientCategoryCode(patCategoryId);
											bean.setPayingAmount(servPrice-dis);
											bean.setAmountByPayMode(servPrice-dis);
											bean.setUserName(userBy);
											bean.setMaterialId(materialId);
											bean.setEpisodeId(vo.getEpisodeDetailsTbl().getEpisodeId());
											dgList.add(bean);
										}
										
										//dz for refund
										ArrayList<PaymentInvoiceVO>	dzList		=	new ArrayList<PaymentInvoiceVO>();
										
										String approvalNo	=	"";
										Integer payModeTblLength	=	0;
										if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
											payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
										}
										String	holderName	=	"";
										String	cardNumber	=	"";
										String	bankName	=	"";
										String	cardType	=	"";
										String	batchNo		=	"";
										Long    tidNo		=	0l;
										
										
										if(payModeTblLength >= 2){
											for(int i=2; i<=payModeTblLength;i++){
												PaymentInvoiceVO	paymentVO1	=	new PaymentInvoiceVO();
												MultiModeRefundDetailsTbl multiModeRefund		=	new MultiModeRefundDetailsTbl();
												MasterPaymentModeTbl		payMode			=	new  MasterPaymentModeTbl();
												Double	amt			=	0.0;
												paymentVO1.setPatientId(patientId);
												paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
												paymentVO1.setGenerateDate(resultdate);
												paymentVO1.setPayingAmount(servPrice-dis);
												paymentVO1.setDisAmount(0.0);//discount is zero in dz
												paymentVO1.setDisByService(0.0);
												paymentVO1.setPatientCategoryCode(patCategoryId);
												//Added on 21/08/2014
												paymentVO1.setEpisodeId(vo.getEpisodeDetailsTbl().getEpisodeId());
												paymentVO1.setUserName(userBy);
												paymentVO1.setIpNumber(util.getClientIpAddress(request));
												
												if(request.getParameter("paymentMode2")!=null &&  !request.getParameter("paymentMode2").equals("")){
													if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001") || request.getParameter("paymentMode"+i).equalsIgnoreCase("1007") ){//cash
														amt				=	Double.parseDouble(request.getParameter("amt"+i));
														paymentVO1.setAmountByPayMode(amt);
														if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
															
															Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
															
															multiModeRefund.setChequeDate(converteddate);
														}else{
															multiModeRefund.setChequeDate(null);
														}
														multiModeRefund.setRemarks(request.getParameter("remarks"+i));
													}else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
														amt				=	Double.parseDouble(request.getParameter("amt"+i));
														paymentVO1.setAmountByPayMode(amt);
														
														if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
															holderName		=	request.getParameter("holderName"+i);	
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															cardNumber		=	request.getParameter("cardNumber"+i);
														}
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bankName		=	request.getParameter("bank"+i);
														}
														if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
															cardType		=	request.getParameter("cardType"+i);
														}
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															batchNo			=	request.getParameter("batchNo"+i);
														}
														if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
															approvalNo		=	request.getParameter("approvalNo"+i);
														}
														if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
															tidNo			=	Long.parseLong(request.getParameter("tid"+i));
															multiModeRefund.setTidNo(tidNo);
														}
														else{
															multiModeRefund.setTidNo(null);
														}
														if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
															
															Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
															
															multiModeRefund.setChequeDate(converteddate);
														}else{
															multiModeRefund.setChequeDate(null);
														}
														if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
															multiModeRefund.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
														}
														else{
															multiModeRefund.setChequeNeftRno(null);
														}
														if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
															multiModeRefund.setCardHolderName(request.getParameter("holderName"+i));
														}
														else{
															multiModeRefund.setCardHolderName(null);
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															multiModeRefund.setCardNo(request.getParameter("cardNumber"+i));	
														}
														else{
															multiModeRefund.setCardNo(null);
															
														}
														if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
															multiModeRefund.setCardType(request.getParameter("cardType"+i));
														}
														else{
															multiModeRefund.setCardType(null);
														}
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															multiModeRefund.setBatchNo(request.getParameter("batchNo"+i));
														}
														else{
															multiModeRefund.setBatchNo(null);
														}
														if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
															approvalNo		=	request.getParameter("approvalNo"+i);
															multiModeRefund.setApprovalNo(approvalNo);
														}
														else{
															multiModeRefund.setApprovalNo(null);
														}
														if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
															multiModeRefund.setRemarks(request.getParameter("remarks"+i));	
														}
														else{
															multiModeRefund.setRemarks(null);
														}
														MasterBankTbl bank1	= new MasterBankTbl();
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
															multiModeRefund.setMasterBankTbl(bank1);
														}
														else{
															multiModeRefund.setMasterBankTbl(null);
														}
													}
													else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1006")){//online
														MasterBankTbl bankId=null;
														String  branchName=null;
														String  ifscCode=null;
														amt				=	Double.parseDouble(request.getParameter("amt"+i));
														paymentVO1.setAmountByPayMode(amt);
														opdt.setAmount(amt);
														
														if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
															holderName		=	request.getParameter("holderName"+i);
															opdt.setAccHolderName(holderName);
														
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															cardNumber		=	request.getParameter("cardNumber"+i);
															opdt.setAccNo(cardNumber);
														}
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bankName		=	request.getParameter("bank"+i);
															bankId=new MasterBankTbl();
															bankId.setBankId(Integer.parseInt(bankName));
															opdt.setMasterBankTbl(bankId);
														}
														if(request.getParameter("branchName")!=null && !request.getParameter("branchName").equals("")){
															branchName		=	request.getParameter("branchName");
															opdt.setBranchName(branchName);
															multiModeRefund.setBranchName(branchName);
														}
										
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															batchNo			=	request.getParameter("batchNo"+i);
															opdt.setCustomerId(batchNo);
														}
														if(request.getParameter("ifscCode")!=null && !request.getParameter("ifscCode").equals("")){
															ifscCode		=	request.getParameter("ifscCode");
															opdt.setIfscCode(ifscCode);
															multiModeRefund.setIfscCode(ifscCode);
														}
														opdt.setGeneratedDate(date);
														opdt.setGeneratedBy(genBy);
														opdt.setStatus("Pending");
														opdt.setFlag((byte)0);
														if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
															tidNo			=	Long.parseLong(request.getParameter("tid"+i));
															multiModeRefund.setTidNo(tidNo);
														}
														else{
															multiModeRefund.setTidNo(null);
														}
														if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
															
															Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
															
															multiModeRefund.setChequeDate(converteddate);
														}else{
															multiModeRefund.setChequeDate(null);
														}
														if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
															multiModeRefund.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
														}
														else{
															multiModeRefund.setChequeNeftRno(null);
														}
														if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
															multiModeRefund.setCardHolderName(request.getParameter("holderName"+i));
														}
														else{
															multiModeRefund.setCardHolderName(null);
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															multiModeRefund.setCardNo(request.getParameter("cardNumber"+i));	
														}
														else{
															multiModeRefund.setCardNo(null);
															
														}
														if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
															multiModeRefund.setCardType(request.getParameter("cardType"+i));
														}
														else{
															multiModeRefund.setCardType(null);
														}
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															multiModeRefund.setBatchNo(request.getParameter("batchNo"+i));
														}
														else{
															multiModeRefund.setBatchNo(null);
														}
														if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
															approvalNo		=	request.getParameter("approvalNo"+i);
															multiModeRefund.setApprovalNo(approvalNo);
														}
														else{
															multiModeRefund.setApprovalNo(null);
														}
														if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
															multiModeRefund.setRemarks(request.getParameter("remarks"+i));
															opdt.setRamarks(request.getParameter("remarks"+i));
														}
														else{
															multiModeRefund.setRemarks(null);
															opdt.setRamarks(null);
														}
														MasterBankTbl bank1	= new MasterBankTbl();
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
															multiModeRefund.setMasterBankTbl(bank1);
														}
														else{
															multiModeRefund.setMasterBankTbl(null);
														}
													}
													else{
														
														amt				=	Double.parseDouble(request.getParameter("amt"+i));
														paymentVO1.setAmountByPayMode(amt);
										
														if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
															holderName		=	request.getParameter("holderName"+i);	
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															cardNumber		=	request.getParameter("cardNumber"+i);
														}
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bankName		=	request.getParameter("bank"+i);
														}
														if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
															cardType		=	request.getParameter("cardType"+i);
														}
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															batchNo			=	request.getParameter("batchNo"+i);
														}
														if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
															approvalNo		=	request.getParameter("approvalNo"+i);
														}
														if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
															tidNo			=	Long.parseLong(request.getParameter("tid"+i));
															multiModeRefund.setTidNo(tidNo);
														}
														else{
															multiModeRefund.setTidNo(null);
														}
														if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
															
															Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
															
															multiModeRefund.setChequeDate(converteddate);
														}else{
															multiModeRefund.setChequeDate(null);
														}
														if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
															multiModeRefund.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
														}
														else{
															multiModeRefund.setChequeNeftRno(null);
														}
														if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
															multiModeRefund.setCardHolderName(request.getParameter("holderName"+i));
														}
														else{
															multiModeRefund.setCardHolderName(null);
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															multiModeRefund.setCardNo(request.getParameter("cardNumber"+i));	
														}
														else{
															multiModeRefund.setCardNo(null);
															
														}
														if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
															multiModeRefund.setCardType(request.getParameter("cardType"+i));
														}
														else{
															multiModeRefund.setCardType(null);
														}
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															multiModeRefund.setBatchNo(request.getParameter("batchNo"+i));
														}
														else{
															multiModeRefund.setBatchNo(null);
														}
														if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
															approvalNo		=	request.getParameter("approvalNo"+i);
															multiModeRefund.setApprovalNo(approvalNo);
														}
														else{
															multiModeRefund.setApprovalNo(null);
														}
														if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
															multiModeRefund.setRemarks(request.getParameter("remarks"+i));	
														}
														else{
															multiModeRefund.setRemarks(null);
														}
														MasterBankTbl bank1	= null;
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bank1	= new MasterBankTbl();
															bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
															multiModeRefund.setMasterBankTbl(bank1);
														}
														else{
															multiModeRefund.setMasterBankTbl(null);
														}		
													}
													multiModeRefund.setAmount(amt);
													multiModeRefund.setGeneratedBy(genBy);
													multiModeRefund.setGeneratedDate(resultdate);
													payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode2")));
													multiModeRefund.setMasterPaymentModeTbl(payMode);
												}
												dzList.add(paymentVO1);
												multiModeRefund.setRefundHeaderTbl(vo);
												boolean multiRefCurDateFlag = util.save(multiModeRefund);
												boolean onlineFlag = util.save(opdt);
												
											}
										}
										
										//SAP hitting
										
										boolean billFlag=false;
								
										 if(completeFlag && billFlag){
											 vo.setCompleteFlag((byte)1);
										 }
									}else{
										
										//when cancel all the ordered services scenerio..
										
										ArrayList<PaymentInvoiceVO>	dzList		=	new ArrayList<PaymentInvoiceVO>();
										String	holderName	=	"";
										String	cardNumber	=	"";
										String	bankName	=	"";
										String	cardType	=	"";
										String	batchNo		=	"";
										String approvalNo	=	"";
										Long    tidNo		=	0l;
										Integer payModeTblLength		=	0;
										if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
											payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
										}
										
										if(payModeTblLength >= 2){
											for(int i=2; i<=payModeTblLength;i++){
												
												PaymentInvoiceVO	paymentVO1	=	new PaymentInvoiceVO();
												MultiModeRefundDetailsTbl multiModeRefund		=	new MultiModeRefundDetailsTbl();
												MasterPaymentModeTbl		payMode			=	new  MasterPaymentModeTbl();
												Double	amt			=	0.0;
												paymentVO1.setPatientId(patientId);
												paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
												paymentVO1.setGenerateDate(resultdate);
												paymentVO1.setPayingAmount(servPrice-dis);
												paymentVO1.setDisAmount(0.0);//discount is zero in dz
												paymentVO1.setDisByService(0.0);
												paymentVO1.setPatientCategoryCode(patCategoryId);
												//Added on 21/08/2014
												paymentVO1.setEpisodeId(vo.getEpisodeDetailsTbl().getEpisodeId());
												paymentVO1.setUserName(userBy);
												paymentVO1.setIpNumber(util.getClientIpAddress(request));
												
												if(request.getParameter("paymentMode2")!=null &&  !request.getParameter("paymentMode2").equals("")){
													if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001") || request.getParameter("paymentMode"+i).equalsIgnoreCase("1007") ){//cash
														amt				=	Double.parseDouble(request.getParameter("amt"+i));
														paymentVO1.setAmountByPayMode(amt);
														if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
															
															Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
															
															multiModeRefund.setChequeDate(converteddate);
														}else{
															multiModeRefund.setChequeDate(null);
														}
														multiModeRefund.setRemarks(request.getParameter("remarks"+i));
													}
													else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
														
														amt				=	Double.parseDouble(request.getParameter("amt"+i));
														paymentVO1.setAmountByPayMode(amt);
														
														if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
															holderName		=	request.getParameter("holderName"+i);	
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															cardNumber		=	request.getParameter("cardNumber"+i);
														}
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bankName		=	request.getParameter("bank"+i);
														}
														if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
															cardType		=	request.getParameter("cardType"+i);
														}
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															batchNo			=	request.getParameter("batchNo"+i);
														}
														if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
															approvalNo		=	request.getParameter("approvalNo"+i);
														}
														if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
															tidNo			=	Long.parseLong(request.getParameter("tid"+i));
															multiModeRefund.setTidNo(tidNo);
														}
														else{
															multiModeRefund.setTidNo(null);
														}
														if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
															
															Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
															
															multiModeRefund.setChequeDate(converteddate);
														}else{
															multiModeRefund.setChequeDate(null);
														}
														if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
															multiModeRefund.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
														}
														else{
															multiModeRefund.setChequeNeftRno(null);
														}
														if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
															multiModeRefund.setCardHolderName(request.getParameter("holderName"+i));
														}
														else{
															multiModeRefund.setCardHolderName(null);
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															multiModeRefund.setCardNo(request.getParameter("cardNumber"+i));	
														}
														else{
															multiModeRefund.setCardNo(null);
															
														}
														if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
															multiModeRefund.setCardType(request.getParameter("cardType"+i));
														}
														else{
															multiModeRefund.setCardType(null);
														}
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															multiModeRefund.setBatchNo(request.getParameter("batchNo"+i));
														}
														else{
															multiModeRefund.setBatchNo(null);
														}
														if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
															approvalNo		=	request.getParameter("approvalNo"+i);
															multiModeRefund.setApprovalNo(approvalNo);
														}
														else{
															multiModeRefund.setApprovalNo(null);
														}
														if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
															multiModeRefund.setRemarks(request.getParameter("remarks"+i));	
														}
														else{
															multiModeRefund.setRemarks(null);
														}
														MasterBankTbl bank1	= new MasterBankTbl();
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
															multiModeRefund.setMasterBankTbl(bank1);
														}
														else{
															multiModeRefund.setMasterBankTbl(null);
														}
													}else{
														
														amt				=	Double.parseDouble(request.getParameter("amt"+i));
														paymentVO1.setAmountByPayMode(amt);
										
														if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
															holderName		=	request.getParameter("holderName"+i);	
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															cardNumber		=	request.getParameter("cardNumber"+i);
														}
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bankName		=	request.getParameter("bank"+i);
														}
														if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
															cardType		=	request.getParameter("cardType"+i);
														}
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															batchNo			=	request.getParameter("batchNo"+i);
														}
														if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
															approvalNo		=	request.getParameter("approvalNo"+i);
														}
														if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
															tidNo			=	Long.parseLong(request.getParameter("tid"+i));
															multiModeRefund.setTidNo(tidNo);
														}
														else{
															multiModeRefund.setTidNo(null);
														}
														if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
															
															Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
															
															multiModeRefund.setChequeDate(converteddate);
														}else{
															multiModeRefund.setChequeDate(null);
														}
														if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
															multiModeRefund.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
														}
														else{
															multiModeRefund.setChequeNeftRno(null);
														}
														if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
															multiModeRefund.setCardHolderName(request.getParameter("holderName"+i));
														}
														else{
															multiModeRefund.setCardHolderName(null);
														}
														if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
															multiModeRefund.setCardNo(request.getParameter("cardNumber"+i));	
														}
														else{
															multiModeRefund.setCardNo(null);
															
														}
														if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
															multiModeRefund.setCardType(request.getParameter("cardType"+i));
														}
														else{
															multiModeRefund.setCardType(null);
														}
														if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
															multiModeRefund.setBatchNo(request.getParameter("batchNo"+i));
														}
														else{
															multiModeRefund.setBatchNo(null);
														}
														if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
															approvalNo		=	request.getParameter("approvalNo"+i);
															multiModeRefund.setApprovalNo(approvalNo);
														}
														else{
															multiModeRefund.setApprovalNo(null);
														}
														if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
															multiModeRefund.setRemarks(request.getParameter("remarks"+i));	
														}
														else{
															multiModeRefund.setRemarks(null);
														}
														MasterBankTbl bank1	= null;
														if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
															bank1	= new MasterBankTbl();
															bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
															multiModeRefund.setMasterBankTbl(bank1);
														}
														else{
															multiModeRefund.setMasterBankTbl(null);
														}		
													}
													multiModeRefund.setAmount(amt);
													multiModeRefund.setGeneratedBy(genBy);
													multiModeRefund.setGeneratedDate(resultdate);
													payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode2")));
													multiModeRefund.setMasterPaymentModeTbl(payMode);
												}
												dzList.add(paymentVO1);
												multiModeRefund.setRefundHeaderTbl(vo);
												boolean multiRefCurDateFlag = util.save(multiModeRefund);
												
											}
										}
										
										String companyCode		=	user.getMasterServiceEntityTbl().getServiceEntityCode();
										boolean sapFlag = false;
										boolean	sapFlag1	=false;
										String credit	= "";
										String billNumber	=	"";
										
									}
								
								boolean lastUpdateFlag = util.update(vo);
								
							 }
						}else{
							
						}
						request.setAttribute("Message", "Refund Save Successfully with id:-"+id);
				}
					boolean flagStatus = dao.updateRefundFlag(patientId, episodeId, serList,id);	
			 }else{
				 if((id.equals("") && outStanding>0) || (id.equals("") && outStanding==0)){
					 request.setAttribute("Message", "No Refund on this Bill Number. OutStanding Amount is Reduced:-"+billId);
				 }else{
					request.setAttribute("Message", "No Refund on this Bill Number :-"+billId);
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
	
	
	//uncomment after testing
	public ActionForward getCanceldServiceInfo(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException {
		
		try{
			String receiptId     		=   "";
			if (request.getParameter("receiptNo") != null && !request.getParameter("receiptNo").equals("")) {
				receiptId 		 =   request.getParameter("receiptNo");
			}
			
			ArrayList list = dao.getCanceldServiceInfo(receiptId);
			request.setAttribute("canceldServiceInfo", list);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("cancldServInfo");
	}
	//Online payment WL
	public ActionForward searchOnlinePaymentWorkList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String fromDate1="";
		String toDate1="";
		Date fromDate	=	 null;
		Date toDate		=	null;
		
		if(request.getParameter("fromDate")!=null){
			fromDate1	=	request.getParameter("fromDate");
		}
		if(request.getParameter("toDate")!=null){
			toDate1	=	request.getParameter("toDate");
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
    		fromDate			=	util.convertStringToDateFormat(fromDate1);
    	}
    	if(toDate1 != null && !toDate1.equals("")) {
    		toDate				=	util.convertStringToDateFormat(toDate1);
    	}
		Collection<OnlinePaymentDetailsTbl> list	=	new ArrayList<OnlinePaymentDetailsTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOnlinePaymentWorkList(fromDate,toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(OnlinePaymentDetailsTbl ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getOnlinePaymentId()));
				row.add(new JsonPrimitive(ed.getPatientId()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				row.add(new JsonPrimitive(ed.getAccHolderName()));
				row.add(new JsonPrimitive(ed.getAccNo()));
				row.add(new JsonPrimitive(ed.getBankName()));
				row.add(new JsonPrimitive(ed.getCustomerId()));
				row.add(new JsonPrimitive(ed.getBranchName()));
				row.add(new JsonPrimitive(ed.getIfscCode()));
				row.add(new JsonPrimitive(ed.getAmount()));
				row.add(new JsonPrimitive(sdf.format(ed.getGeneratedDate())));
				if(ed.getTransferredDate()!=null){
					row.add(new JsonPrimitive(sdf.format(ed.getTransferredDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				row.add(new JsonPrimitive(ed.getStatus()));
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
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
		public ActionForward updatePaymentTransferStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String id = request.getParameter("id");
			
			String value = request.getParameter("value");
			HttpSession session=request.getSession(false);
			
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			
			OnlinePaymentDetailsTbl opdt				=(OnlinePaymentDetailsTbl)util.getObject("OnlinePaymentDetailsTbl", "onlinePaymentId", id, 0, 0);
			opdt.setStatus(value);
			opdt.setTransferredDate(new Date(System.currentTimeMillis()));
			opdt.setFlag((byte)1);
			
			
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
			//dao.updatePaymentTransferStatus(id,value,genBy);
			opdt.setTransferredBy(genBy);
			util.update(opdt);
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(value);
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
		
		public ActionForward refundBillReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			try{
					String refundId 	=	request.getParameter("refundId");
				    String patientId	=	request.getParameter("patientId");
				    String episodeId	=	request.getParameter("episodeId");
				    String billNo		=	request.getParameter("billNo");
				    Double discAmt 		=	0.00;
				    RefundHeaderTbl vo  =	new RefundHeaderTbl();
				    DiscountHeaderTbl disc = new DiscountHeaderTbl();
				    Session session 	= 	null;
				    vo = (RefundHeaderTbl)util.getObjectWithTwoConditions("RefundHeaderTbl", "refundId", refundId, "", "");
				    if(vo!=null && !vo.equals("")){
				    	if(vo.getPatientPaymentHeaderTbl() != null){
				    		if(vo.getPatientPaymentHeaderTbl().getTotalBillAmount() != null)
				    			vo.setTotalAmount(vo.getPatientPaymentHeaderTbl().getTotalBillAmount());
				    		if(vo.getPatientPaymentHeaderTbl().getAmountReceived() != null)
				    		vo.setPaidAmount(vo.getPatientPaymentHeaderTbl().getAmountReceived());
				    	}
				    }
				     try{
						session  						=	HibernateUtil.getSessionFactory().openSession();			
						session.beginTransaction();
						discAmt = (Double)session.createQuery("select sum(d.discountAmount) from DiscountServiceDetailsTbl d where d.episodeServiceRenderedTbl.serviceRenderedId in (select e.serviceRenderedId from EpisodeServiceRenderedTbl e where e.refundHeaderTbl.refundId='"+refundId+"')").uniqueResult();
						session.getTransaction().commit();
					}catch(Exception e){
						util.printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}finally{
						if(session.isOpen()){
							session.close();
						}
					}
				    disc.setTotalDiscountAmount(discAmt);
				    vo.setDiscountAmount(disc.getTotalDiscountAmount());
				    ArrayList cancelList = dao.getCanceledServicesForOPdRefundReprint(patientId, episodeId,billNo,refundId);
					String billNumber = dao.printRefundDetails(vo,cancelList,request);
				    if(billNumber!=null && !billNumber.equals("")){
						request.setAttribute("refundPrint", billNumber);
					}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
		
//CGSL Requisition Reprint. Added by Gopi.Ch		
public ActionForward requisitionReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			try{
				    String patientId	=	request.getParameter("patientId");
				    String episodeId	=	request.getParameter("episodeId");
			    	String orderId		="";
				    if(request.getParameter("IdWise")!=null && !request.getParameter("IdWise").equals("") && request.getParameter("IdWise").equalsIgnoreCase("orderId")) {
				    	orderId		=	request.getParameter("orderId");
				    } 
				    int randamNo		=	0;
				    
				   /* if( orderId!=null && !orderId.equals("")){*/
				    	
					    	randamNo=craa.printForIPDPrescriptionFormat(patientId, episodeId, orderId, request);
					    	if(randamNo>0) {
					    		request.setAttribute("refundPrint", randamNo);
					    		request.setAttribute("patId", patientId);
					    	}
					/*}*/
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
		
}
