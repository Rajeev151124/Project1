package com.cgsl.neura.finance;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;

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

import com.cgsl.neura.bean.CorporatePaymentTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.UserProfilesTbl;
//import com.cgsl.neura.utility.JCOUtility;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class CorporateDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(CorporateDBAction.class);
	Utility util 			 = 	Utility.getInstance();
	CorporateDao	dao		 =	new CorporateDao();
	PaymentDAO		payDao	 =	new PaymentDAO();	
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException {
		
		String corporateGrp			=	"";
		String payerId 				= 	"";
		String patId				=	"";
		ArrayList		list		=	new ArrayList();
		try{
			if(request.getParameter("corporateGroup")!=null && !request.getParameter("corporateGroup").equals("")){
				corporateGrp			=	request.getParameter("corporateGroup");
			}
			if(request.getParameter("payerPlanId")!=null && !request.getParameter("payerPlanId").equals("")){
				payerId			=	request.getParameter("payerPlanId");
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patId	=	request.getParameter("patientId");
			}
			list				=	dao.getCorporatePatientListNew(payerId,patId);
			//getCorporatePatientListNew
			if(list.size()>0){
				request.setAttribute("payerId", payerId);
				request.setAttribute("corporateGrp", corporateGrp);
				request.setAttribute("patIId", patId);
				request.setAttribute("list", list);
			}else{
				request.setAttribute("status", "No Patient exist corrsponding payerId");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward partialSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException {
		
		String corporateGrp			=	"";
		String payerId 				= 	"";
		String patId				=	"";
		ArrayList		list		=	new ArrayList();
		try{
			if(request.getParameter("corporateGroup")!=null && !request.getParameter("corporateGroup").equals("")){
				corporateGrp			=	request.getParameter("corporateGroup");
			}
			if(request.getParameter("payerPlanId")!=null && !request.getParameter("payerPlanId").equals("")){
				payerId			=	request.getParameter("payerPlanId");
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patId	=	request.getParameter("patientId");
			}
			list				=	dao.getPartialCorporatePatientListNew(payerId,patId);
			if(list.size()>0){
				request.setAttribute("payerId", payerId);
				request.setAttribute("corporateGrp", corporateGrp);
				request.setAttribute("patIId", patId);
				request.setAttribute("list", list);
			}else{
				request.setAttribute("status", "No Patient exist corrsponding payerId");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	//by uday Dt: 07-12-2015
	//new method for saveCorporatePayment In BIACH
	public ActionForward saveCorporatePayment(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException {
		
		
		boolean flag	=	false;
		try{
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)){
				CorporatePaymentTbl bean	=  	(CorporatePaymentTbl) form;
				Integer length			=	0;
				String	payerId			=	"";
				String id				=	"";
				String paymentMode		= 	"";
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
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
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultDate 			=	new java.util.Date(serverTime);
				int year 				= Calendar.getInstance().get(Calendar.YEAR);
				if(request.getParameter("payerPlanId")!=null && !request.getParameter("payerPlanId").equals("")){
					payerId				=	request.getParameter("payerPlanId");
				}
				if(request.getParameter("length")!=null && !request.getParameter("length").equals("")){
					length				=	Integer.parseInt(request.getParameter("length"));
				}
					
				if(request.getParameter("amtRecviDate")!=null && !request.getParameter("amtRecviDate").equals("")) {
					bean.setAmtRecvDate(util.convertStringToDateFormat(request.getParameter("amtRecviDate")));
				}
				
				if(request.getParameter("paymentMode")!=null && !request.getParameter("paymentMode").equals("")) {
					paymentMode			=	request.getParameter("paymentMode");
				}
				
				for(int i=1;i<=length;i++){
					if(request.getParameter("pay"+i)!=null){
						flag	=	false;
						MasterBankTbl bank  				=   null;
						Double deductions					=   0.00;
						Double disallowance					=   0.00;
						Double discount     				=   0.00;
						Double tds          				=   0.00;
						Double payingAmount					=	0.00;
						Double creditAmt					=	0.00;
						Double dueAmount 					= 	0.00;
						String receiptId					=	"";
						String remarks      				=   "";
						String patientId					=	request.getParameter("patientId"+i);
						String episodeId					=	request.getParameter("episodeId"+i);
						String userBy						=	"";	
						
						if(request.getParameter("payingAmount"+i)!=null && !request.getParameter("payingAmount"+i).equals("")) {
							payingAmount	=	Double.parseDouble(request.getParameter("payingAmount"+i));
							
						}							
						if(request.getParameter("remark"+i)!=null && !request.getParameter("remark"+i).equals("")){
							remarks			=	request.getParameter("remark"+i);
						}
						
						if(request.getParameter("creditAmt"+i)!=null && !request.getParameter("creditAmt"+i).equals("")){
							creditAmt		=	Double.parseDouble(request.getParameter("creditAmt"+i));
						}
						if(request.getParameter("paidAmt"+i)!=null && !request.getParameter("paidAmt"+i).equals("")){
						}
						if(request.getParameter("disallowance"+i)!=null && !request.getParameter("disallowance"+i).equals("")){
							disallowance					=	 Double.parseDouble(request.getParameter("disallowance"+i));
						}
						if(request.getParameter("discount"+i)!=null && !request.getParameter("discount"+i).equals("")){
							discount						=	 Double.parseDouble(request.getParameter("discount"+i));
						}
						if(request.getParameter("tds"+i)!=null && !request.getParameter("tds"+i).equals("")){
							tds								=	 Double.parseDouble(request.getParameter("tds"+i));
						}
						if(request.getParameter("deductions"+i)!=null && !request.getParameter("deductions"+i).equals("")) {
							deductions						=	 Double.parseDouble(request.getParameter("deductions"+i));
						}
						if(request.getParameter("bank")!=null && !request.getParameter("bank").equals("")){
							bank = new MasterBankTbl();
							bank.setBankId(Integer.parseInt(request.getParameter("bank")));
						}
						bean.setMasterBankTbl(bank);
						
						if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
							userBy				=	user.getEmpDetailsTbl().getFirstName();
						}
						if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
							userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
						}
						
						if(request.getParameter("receiptId"+i)!= null && !request.getParameter("receiptId"+i).equals("")){
							receiptId = request.getParameter("receiptId"+i);
						}
						
						PatientDetailsTbl	pat		=	new PatientDetailsTbl();
						pat.setPatientId(patientId);
						EpisodeDetailsTbl	epi		=	new	EpisodeDetailsTbl();
						epi.setEpisodeId(episodeId);
						MsCustomerSpTbl		custSp	=	new MsCustomerSpTbl();
						custSp.setCustomerSpCode(payerId);
						
						if(payingAmount>0.00){
							dueAmount = creditAmt - (payingAmount + disallowance+discount+deductions+tds);
							id 							=	util.getCurrentRunningNumberAndUpdateWithYear(2244,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							if(id!=null && !id.equals("")){
								bean.setCorporatePaymentId(id);										
								bean.setPatientDetailsTbl(pat);
								bean.setEpisodeDetailsTbl(epi);
								bean.setMsCustomerSpTbl(custSp);
								bean.setAmount(creditAmt);
								bean.setBillNo(receiptId);
								bean.setGenerateDate(resultDate);
								bean.setGeneratedBy(genBy);
								bean.setDisallowance(disallowance);
								bean.setDiscount(discount);
								bean.setDeductions(deductions);
								bean.setTds(tds);
								bean.setPaymentMode(paymentMode);
								bean.setRemarks(remarks);										
								bean.setNetAmount(payingAmount);
								bean.setDueAmount(dueAmount);
								if(creditAmt.equals(payingAmount + disallowance+discount+deductions+tds)){
									bean.setFlag((byte)0);
								}else{
									bean.setFlag((byte)1);
								}
								flag	=	util.save(bean);
							    //Added by rajababu for update partial corporate payment
								if(request.getParameter("corporatePayId"+i)!=null && !request.getParameter("corporatePayId"+i).equals("") && request.getParameter("pay"+i)!=null ){
									 CorporatePaymentTbl corporate=(CorporatePaymentTbl)util.getObject("CorporatePaymentTbl", "corporatePaymentId", request.getParameter("corporatePayId"+i), 0, 0);
									 if(corporate!=null){
										 corporate.setFlag((byte)0);
										 util.update(corporate); 
									 }
								}
								//end by rajababu for update partial corporate payment
							}
						}
												
					}//for checkBox
				}//for loop
				if(flag){
					request.setAttribute("status", "Corporate Payment Done Successfully");
				}else{
					request.setAttribute("status", "Corporate Payment Failed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException {
		boolean flag	=	false;
		try{
			TokenProcessor tp			=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				CorporatePaymentTbl bean	=  	(CorporatePaymentTbl) form;
				Integer length			=	0;
				String	payerId			=	"";
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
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
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultDate 			=	new java.util.Date(serverTime);
				int year 				= Calendar.getInstance().get(Calendar.YEAR);
				if(request.getParameter("payerPlanId")!=null && !request.getParameter("payerPlanId").equals("")){
					payerId				=	request.getParameter("payerPlanId");
				}
				if(request.getParameter("length")!=null && !request.getParameter("length").equals("")){
					length				=	Integer.parseInt(request.getParameter("length"));
				}
					
				if(request.getParameter("amtRecviDate")!=null && !request.getParameter("amtRecviDate").equals("")) {
					bean.setAmtRecvDate(util.convertStringToDateFormat(request.getParameter("amtRecviDate")));
				}
				for(int i=1;i<=length;i++){
					if(request.getParameter("pay"+i)!=null){
						flag	=	false;
						ArrayList	dzList				=	new ArrayList();
						MasterBankTbl bank  =   null;
						Double deductions	=   0.00;
						Double disallowance	=   0.00;
						Double discount     =   0.00;
						Double tds          =   0.00;
						Double payingAmount	=	0.00;
						Double creditAmt	=	0.00;
						String receiptId	=	"";
						String remarks      =   "";
						String patientId			=	request.getParameter("patientId"+i);
						String episodeId			=	request.getParameter("episodeId"+i);
						String invoice				=	request.getParameter("invoice"+i);						
							if(request.getParameter("payingAmount"+i)!=null && !request.getParameter("payingAmount"+i).equals("")) {
								payingAmount	=	Double.parseDouble(request.getParameter("payingAmount"+i));
								
							}							
							if(request.getParameter("remark"+i)!=null && !request.getParameter("remark"+i).equals("")){
								remarks			=	request.getParameter("remark"+i);
							}
							if(request.getParameter("creditAmt"+i)!=null && !request.getParameter("creditAmt"+i).equals("")){
								creditAmt		=	Double.parseDouble(request.getParameter("creditAmt"+i));
							}
							if(request.getParameter("paidAmt"+i)!=null && !request.getParameter("paidAmt"+i).equals("")){
							}
							Integer patCategoryId				=	payDao.getPatientCategory(patientId);
							Double totalRefundAmount			=	0.00;
							if(request.getParameter("disallowance"+i)!=null && !request.getParameter("disallowance"+i).equals("")){
								totalRefundAmount				=	totalRefundAmount + Double.parseDouble(request.getParameter("disallowance"+i));
							}
							if(request.getParameter("discount"+i)!=null && !request.getParameter("discount"+i).equals("")){
								totalRefundAmount				=	totalRefundAmount + Double.parseDouble(request.getParameter("discount"+i));
							}
							if(request.getParameter("tds"+i)!=null && !request.getParameter("tds"+i).equals("")){
								totalRefundAmount				=	totalRefundAmount + Double.parseDouble(request.getParameter("tds"+i));
							}
							if(request.getParameter("deductions"+i)!=null && !request.getParameter("deductions"+i).equals("")) {
								totalRefundAmount				=	totalRefundAmount + Double.parseDouble(request.getParameter("deductions"+i));
							}
							if(request.getParameter("bank")!=null && !request.getParameter("bank").equals("")){
								bank = new MasterBankTbl();
								bank.setBankId(Integer.parseInt(request.getParameter("bank")));
							}
							bean.setMasterBankTbl(bank);
							String userBy="";
							if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
								userBy				=	user.getEmpDetailsTbl().getFirstName();
							}
							if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
								userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
							}
							
							if(request.getParameter("receiptId"+i)!= null && !request.getParameter("receiptId"+i).equals("")){
								receiptId = request.getParameter("receiptId"+i);
							}
								
								
							if(payingAmount !=null) {
								PaymentInvoiceVO	paymentVO1	=	new PaymentInvoiceVO();
								paymentVO1.setCorporateId(payerId);//for corporate patients
								paymentVO1.setPatientId(patientId);
								paymentVO1.setEpisodeId(episodeId);
								paymentVO1.setUserName(userBy);
								paymentVO1.setPaymentType(receiptId.substring(0,4));//either OPCR or PHCR
								paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO1.setGenerateDate(resultDate);								
								if(creditAmt != null && !creditAmt.equals("")) {
									paymentVO1.setUnAuthAmount(creditAmt);//amount zero for disallowance 
								}
								paymentVO1.setPatientCategoryCode(patCategoryId);
								String 	paymentMode			=	request.getParameter("paymentMode");
								if(paymentMode.equalsIgnoreCase("cheque")) {  
									paymentVO1.setGlAccount(Integer.parseInt(util.getNetBankOrChequeGlAccount()));//net Banking or check
								}else if(paymentMode.equalsIgnoreCase("onlineTrn")) {
									paymentVO1.setGlAccount(Integer.parseInt(util.getNeftGlAccount()));
								}
								paymentVO1.setPayingAmount(payingAmount);								
								paymentVO1.setCostCenter(util.getCostCenter());
								paymentVO1.setRefferenceNo(bean.getReferenceNo());
								dzList.add(paymentVO1);								
							}							
							if(request.getParameter("disallowance"+i)!=null && !request.getParameter("disallowance"+i).equals("")) {
								disallowance			=	Double.parseDouble(request.getParameter("disallowance"+i));
								PaymentInvoiceVO	pay1	=	new PaymentInvoiceVO();
								pay1.setCorporateId(payerId);//for corporate patients
								
								pay1.setPatientId(patientId);
								pay1.setEpisodeId(episodeId);
								pay1.setUserName(userBy);
								pay1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								pay1.setGenerateDate(resultDate);
								pay1.setPaymentType(receiptId.substring(0,4));
																
								pay1.setDisAmount(totalRefundAmount);//disallowance send as discount
								pay1.setPatientCategoryCode(patCategoryId);								
								pay1.setProfitCenterByItem(util.getProfitCenter());
								pay1.setDeptDesc("Disallowance");
								pay1.setItemAmount(creditAmt);//line item is zero for disallowance
								pay1.setPayingAmount(disallowance);
								pay1.setGlAccount(Integer.parseInt(util.getDisAllowanceGlAccount()));//luxury tax glAccount
								dzList.add(pay1);
							}
							if(request.getParameter("discount"+i)!=null && !request.getParameter("discount"+i).equals("")) {
								discount = Double.parseDouble(request.getParameter("discount"+i));
								PaymentInvoiceVO	pay2	=	new PaymentInvoiceVO();
								pay2.setCorporateId(payerId);//for corporate patients
								pay2.setPatientId(patientId);
								pay2.setEpisodeId(episodeId);
								pay2.setUserName(userBy);
								pay2.setPaymentType(receiptId.substring(0,4));
								pay2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								pay2.setGenerateDate(resultDate);
																
								pay2.setDisAmount(totalRefundAmount);
								pay2.setPatientCategoryCode(patCategoryId);								
								pay2.setProfitCenterByItem(util.getProfitCenter());
								pay2.setDeptDesc("discount");
								
								pay2.setPayingAmount(discount);
								pay2.setGlAccount(Integer.parseInt(util.getCorporateDisGlAccount()));//luxury tax glAccount
								
								dzList.add(pay2);
							}
							if(request.getParameter("tds"+i)!=null && !request.getParameter("tds"+i).equals("")) {
								tds = Double.parseDouble(request.getParameter("tds"+i));
								PaymentInvoiceVO	pay3	=	new PaymentInvoiceVO();
								pay3.setCorporateId(payerId);//for corporate patients
								pay3.setPatientId(patientId);
								pay3.setEpisodeId(episodeId);
								pay3.setUserName(userBy);
								pay3.setPaymentType(receiptId.substring(0,4));
								pay3.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								pay3.setGenerateDate(resultDate);
																
								pay3.setDisAmount(totalRefundAmount);//tds send as discount
								pay3.setPatientCategoryCode(patCategoryId);								
								pay3.setProfitCenterByItem(util.getProfitCenter());								
								pay3.setDeptDesc("tds");
								
								pay3.setPayingAmount(tds);
								pay3.setGlAccount(Integer.parseInt(util.getTdsGlAccount()));//luxury tax glAccount
								
								dzList.add(pay3);
							}  
							if(request.getParameter("deductions"+i)!=null && !request.getParameter("deductions"+i).equals("")){
								deductions			=	Double.parseDouble(request.getParameter("deductions"+i));
								PaymentInvoiceVO	pay4	=	new PaymentInvoiceVO();
								pay4.setCorporateId(payerId);//for corporate patients
								
								pay4.setPatientId(patientId);
								pay4.setEpisodeId(episodeId);
								pay4.setUserName(userBy);
								pay4.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								pay4.setGenerateDate(resultDate);
								pay4.setPaymentType(receiptId.substring(0,4));
																
								pay4.setDisAmount(totalRefundAmount);//disallowance send as discount
								pay4.setPatientCategoryCode(patCategoryId);							
								pay4.setProfitCenterByItem(util.getProfitCenter());
								pay4.setDeptDesc("deductions");
								
								pay4.setPayingAmount(deductions);
								pay4.setGlAccount(Integer.parseInt(util.getDudGlAccount()));//luxury tax glAccount
								
								dzList.add(pay4);
							}							
							String billNo	=	"";
							String ClearanceNo	=	"";
												
							if(dzList.size()>0){
								
								PatientDetailsTbl	pat		=	new PatientDetailsTbl();
								EpisodeDetailsTbl	epi		=	new	EpisodeDetailsTbl();
								MsCustomerSpTbl		custSp	=	new MsCustomerSpTbl();
								pat.setPatientId(patientId);
								epi.setEpisodeId(episodeId);
								custSp.setCustomerSpCode(payerId);
								
									String id	=	"";
									id 							=	util.getCurrentRunningNumberAndUpdateWithYear(2244,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
									if(id!=null && !id.equals("")){
									
										bean.setCorporatePaymentId(id);										
										bean.setPatientDetailsTbl(pat);
										bean.setEpisodeDetailsTbl(epi);
										bean.setMsCustomerSpTbl(custSp);
										bean.setAmount(creditAmt);
										//commented by uday: 30-07-2015
										bean.setBillNo(receiptId);
										bean.setGenerateDate(resultDate);
										bean.setGeneratedBy(genBy);
										bean.setDisallowance(disallowance);
										bean.setDiscount(discount);
										bean.setDeductions(deductions);
										bean.setTds(tds);
										bean.setRemarks(remarks);										
										bean.setNetAmount(payingAmount);
										//added
										flag	=	util.save(bean);
										
										if(flag) {

											if(!(episodeId.startsWith("IP") || episodeId.startsWith("DC"))){
												dao.updateClearanceNo(invoice,year+"_"+billNo ,year+"_"+ClearanceNo);
												dao.updateEpisodeRender(invoice,year+"_"+billNo ,year+"_"+ClearanceNo);
											}else{
												dao.updateEpisodeRenderForIpd(invoice,year+"_"+billNo ,year+"_"+ClearanceNo);
											}
											dao.updateClearanceInCorporate(invoice,year+"_"+ClearanceNo);
										}
									}//if id generation
								}//if fullPayment
							
							//}//if dzlist //commented by uday: 30-07-2015
						}
						
					}//if checkbox
			//	}//for length
				if(flag){
					request.setAttribute("status", "Payment Done Successfully");
				}else{
					request.setAttribute("status", "Payment Failed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward partialPayment(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		
		try{
			ArrayList	list	=	null;
			String invoiceNo="";
			if(request.getParameter("invoiceNo")!=null && !request.getParameter("invoiceNo").equals("")){
				invoiceNo = request.getParameter("invoiceNo");
			}
			
			list	=	dao.getPartialPaymentDetails(invoiceNo);
			request.setAttribute("invoiceList", list);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("partialPayment");
	}
}
