package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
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
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentApportionmentWorkListVO;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentServiceDetailsTbl;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.clinical.LabRadiologyXmlCreator;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/**
 * Dec 14, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"rawtypes"})
public class PayerAdjustmentDBAction extends DispatchAction {
	 Utility util 									= 	Utility.getInstance();
	 PayerAdjustmentDAO dao 						= 	new PayerAdjustmentDAO();
	 LabRadiologyXmlCreator xmlDao					=	new LabRadiologyXmlCreator();
	 org.apache.log4j.Logger log					=	Logger.getLogger(PayerAdjustmentDBAction.class);
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list of payment apportionments of patient
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	null;
			ArrayList servicesList 		= 	null;
			ArrayList payerlist 		=	null;
			ArrayList payerAmt 			= 	new ArrayList();
			String patId				=	"";
			String episodeId			= 	"";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patId					=	request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId				=	request.getParameter("episodeId");
			}
			PatientDetailsTbl pat					=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patId, 0, 0);
			if(pat!=null){
				EpisodeDetailsTbl epd 				= 	dao.selectEpisode(patId,episodeId);
				String episodeType					=	"";
				if(epd!=null){
					episodeType						=	epd.getEpisodeType();
					
					if(episodeType.equalsIgnoreCase("ipd")	|| episodeType.equalsIgnoreCase("emg")	|| episodeType.equalsIgnoreCase("dac")|| episodeType.equalsIgnoreCase("rtd")) {
						
						if(!episodeType.equalsIgnoreCase("rtd")){
							
							ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(epd.getEpisodeId());
							if(ipPackHdrList!=null){
								ipPackSerList=util.getTotalIpdPackageService(ipPackHdrList);
							}
							servicesList 					= 	dao.getApportionList(epd,ipPackSerList);
						}else{
							//for rtd package list
							RtdPackageHdrPatientTbl rtPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", epd.getEpisodeId(), "cancelPackageFlag","0");
							ArrayList<EpisodeServiceRenderedTbl> rtPackSerList			=	null;
							if(rtPack!=null){
								rtPackSerList=util.getTotalRtdPackageService(rtPack);
							}
							servicesList 					= 	dao.getApportionList(epd,rtPackSerList);
						}
					}else if(episodeType.equalsIgnoreCase("opd") || episodeType.equalsIgnoreCase("proc") || episodeType.equalsIgnoreCase("hlck") || episodeType.equalsIgnoreCase("diag")) {
						
						servicesList 					= 	dao.getApportionListForOPD(epd);
					}
					EpisodePayerPlanTbl epdPlan=util.getActivePayerPlanForPatient(request.getParameter("patientId"), epd.getEpisodeId());
					if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
						payerlist 						= 	dao.selectFromDb2(epd);
						if (payerlist!=null && payerlist.size() > 0) {
							//this loop for services list	
							Iterator it 							= 	servicesList.iterator();
							while (it.hasNext()) {
								PatientPaymentApportionmentTbl pvo 	= 	(PatientPaymentApportionmentTbl) it.next();
								request.setAttribute("payerBean", pvo);
								request.setAttribute("Banner", "payerBean");
								ArrayList bannerList 				= 	util.getBannerDetails(patId,episodeId);
								javax.servlet.http.HttpSession sess =	 request.getSession(true);
								sess.setAttribute("BannerList", bannerList);
							}
							request.setAttribute("servicesList", servicesList);
							//this loop for payer's list    
							Iterator it1 							= 	payerlist.iterator();
							while (it1.hasNext()) {
								PatientPaymentApportionmentTbl pvo1 = 	(PatientPaymentApportionmentTbl) it1.next();
								request.setAttribute("PayerNames", pvo1);
							}
							request.setAttribute("payerlist", payerlist);
							Iterator it2 							= 	payerAmt.iterator();
							while (it2.hasNext()) {
								PatientPaymentApportionmentTbl pvo2 = 	(PatientPaymentApportionmentTbl) it2.next();
								request.setAttribute("payerAmt", pvo2);
							}
							request.setAttribute("payerAmt", payerAmt);
						}else{
							request.setAttribute("Message", "Patient is "+episodeType+" cash patient");
						}
					}else{
						request.setAttribute("Message", "Patient is  ipd self");
					}
				}else{
					request.setAttribute("Message", "Episode is Closed");
				}
			}else{
				request.setAttribute("Message", "Invalid Patient Id");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param reponse
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updatePApportionment(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse reponse)throws Exception{
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList<Integer> payServiceList 		= 	new ArrayList<Integer>();
				ArrayList<Double> payerPayingList 		= 	new ArrayList<Double>();
				ArrayList<Double> servicePriceList 		= 	new ArrayList<Double>();
				ArrayList<Double> patContiList 			=   new ArrayList<Double>();
				PatientDetailsTbl pat					=	null;
				EpisodeDetailsTbl epd					=	null;
				List episodeList2 						= 	null;
				ArrayList episodeList1 						= 	null;
				PatientPaymentApportionmentTbl payerVO 	= 	null;
				String patientId						=	"";
				String episodeId						=	"";
				String creditReceiptId 					= 	"";
				String episodeType						=	"";
				String	creditId						=	"";
				boolean 		flag					= 	false;
				boolean 		payStatus				= 	false;
				Double pay1Contribution 				= 	0.00;
				Double pay2Contribution 				= 	0.00;
				Double pay3Contribution 				= 	0.00;
				Double totalPayerContribution 			= 	0.00;
				Double patientContribution 				= 	0.00;
				Double discountAmount 					= 	0.00;
				Double totalDiscountAmount              =   0.00;
				int rowCount 							= 	0;
				
				if(request.getParameter("TotalRows")!=null){
					rowCount 							= 	Integer.parseInt(request.getParameter("TotalRows"));
				}
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId = request.getParameter("patientId");
					pat					=	new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					epd					=	new EpisodeDetailsTbl();
					epd.setEpisodeId(episodeId);
				}
				Double payer1CapAmount = 0d;
 				Double payer1CapAmountHidden = 0d;
 				if(request.getParameter("payer1CapAmount1")!=null && !request.getParameter("payer1CapAmount1").equals("")){
 					payer1CapAmount = Double.parseDouble(request.getParameter("payer1CapAmount1"));
 				}
				if(request.getParameter("payer1CapAmountHidden1")!=null && !request.getParameter("payer1CapAmountHidden1").equals("")){
					payer1CapAmountHidden = Double.parseDouble(request.getParameter("payer1CapAmountHidden1"));
				}
				if(payer1CapAmount!=payer1CapAmountHidden){
 					dao.updateCreditLimitAmount(payer1CapAmount,episodeId);
  				}
				//code for episodeType
				EpisodeDetailsTbl epObj			= 	dao.selectEpisode(patientId,episodeId);
				if(epObj!=null){
					episodeType						=	epObj.getEpisodeType();
				}
				if(episodeType.equalsIgnoreCase("opd") || episodeType.equalsIgnoreCase("proc") ||episodeType.equalsIgnoreCase("hlck") ||episodeType.equalsIgnoreCase("diag")){
					for(int i = 1; i<=rowCount-1; i++){
						MsCustomerSpTbl pay1	=	null;
						payerVO 				= 	new PatientPaymentApportionmentTbl();
						Double payingAmount 	= 	0.00; 
						payerVO.setPatientDetailsTbl(pat);
						payerVO.setEpisodeDetailsTbl(epd);
						if(request.getParameter("payer1Amount"+i)!=null && !request.getParameter("payer1Amount"+i).equals("")){
							payerVO.setTpa1Contribution(Double.parseDouble(request.getParameter("payer1Amount"+i)));
							pay1	=	new MsCustomerSpTbl();
							pay1.setCustomerSpCode(request.getParameter("payerId11"));
							payerVO.setMsCustomerSpTblByTpa1PayerPlanId(pay1);
							Double payAmount = Double.parseDouble(request.getParameter("payer1Amount"+i));
							if(!payAmount.equals(0.00)){
								payServiceList.add(Integer.parseInt(request.getParameter("serviceRendID"+i)));
								//for payer amount and payer list
								payingAmount = payingAmount + Double.parseDouble(request.getParameter("payer1Amount"+i));
								servicePriceList.add(Double.parseDouble(request.getParameter("servicePrice"+i)));
							}
							pay1Contribution = pay1Contribution + Double.parseDouble(request.getParameter("payer1Amount"+i));
						}else{
							payerVO.setTpa1Contribution(0.00);
						}
						MsCustomerSpTbl pay2	=	null;
						if(request.getParameter("payer2Amount"+i)!=null && !request.getParameter("payer2Amount"+i).equals("")){
							payerVO.setTpa2Contribution(Double.parseDouble(request.getParameter("payer2Amount"+i)));
							pay2	=	new MsCustomerSpTbl();
							pay2.setCustomerSpCode(request.getParameter("payerId12"));
							payerVO.setMsCustomerSpTblByTpa2PayerPlanId(pay2);
							Double payAmount = Double.parseDouble(request.getParameter("payer2Amount"+i));
							if(!payAmount.equals(0.00)){
								payServiceList.add(Integer.parseInt(request.getParameter("serviceRendID"+i)));
								//for payer amount and payer list
								payingAmount = payingAmount + Double.parseDouble(request.getParameter("payer1Amount"+i));
								servicePriceList.add(Double.parseDouble(request.getParameter("servicePrice"+i)));
							}
							pay2Contribution = pay2Contribution + Double.parseDouble(request.getParameter("payer2Amount"+i));
						}else{
							payerVO.setTpa2Contribution(0.00);
						}
						MsCustomerSpTbl pay3	=	null;
						if(request.getParameter("payer3Amount"+i)!=null && !request.getParameter("payer3Amount"+i).equals("")){
							payerVO.setTpa3Contribution(Double.parseDouble(request.getParameter("payer3Amount"+i)));
							pay3	=	new MsCustomerSpTbl();
							pay3.setCustomerSpCode(request.getParameter("payerId13"));
							payerVO.setMsCustomerSpTblByTpa3PayerPlanId(pay3);
							Double payAmount = Double.parseDouble(request.getParameter("payer3Amount"+i));
							if(!payAmount.equals(0.00)){
								payServiceList.add(Integer.parseInt(request.getParameter("serviceRendID"+i)));
								//for payer amount and payer list
								payingAmount = payingAmount + Double.parseDouble(request.getParameter("payer1Amount"+i));
								servicePriceList.add(Double.parseDouble(request.getParameter("servicePrice"+i)));
							}
							pay3Contribution = pay3Contribution + Double.parseDouble(request.getParameter("payer3Amount"+i));
						}else{
							payerVO.setTpa3Contribution(0.00);
						}
						EpisodeServiceRenderedTbl epdSer	=	null;
						if(request.getParameter("serviceRendID"+i)!=null){
							epdSer	=	new EpisodeServiceRenderedTbl();
							epdSer.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRendID"+i)));
							payerVO.setEpisodeServiceRenderedTbl(epdSer);
						}
						if(request.getParameter("patient"+i)!=null){
							payerVO.setPatientContribution(Double.parseDouble(request.getParameter("patient"+i)));
							patientContribution = patientContribution + Double.parseDouble(request.getParameter("patient"+i));
							//added code for sharable amount
							Double patAmount = Double.parseDouble(request.getParameter("patient"+i));
							if(patAmount.equals(0.00)){
								patContiList.add(Double.parseDouble(request.getParameter("servicePrice"+i)));
							}
						}
						//added for discount Amount
						DiscountHeaderTbl distbl  =  null;
						distbl = new DiscountHeaderTbl();
						if(request.getParameter("minPrice"+i)!= null && !request.getParameter("minPrice"+i).equals("")){
							discountAmount = Double.parseDouble(request.getParameter("minPrice"+i));
							distbl.setTotalDiscountAmount(totalDiscountAmount);
							totalDiscountAmount = totalDiscountAmount + discountAmount;
						}
						
						if(totalDiscountAmount > 0){
							totalDiscountAmount  = (double)Math.round(totalDiscountAmount * 100)/100;
						}
						
						payerVO.setGeneratedDate(new Date());
						payerVO.setGeneratedTime(new Date());
						payerVO.setGeneratedBy(genBy);
						payerVO.setTotalDiscountAmount(totalDiscountAmount);
						payerVO.setIsApportionment((byte)1);
						if(!payingAmount.equals(0.00)){
							payerPayingList.add(payingAmount);
						}
						payStatus = util.save(payerVO);
					}
					
					totalPayerContribution = pay1Contribution + pay2Contribution + pay3Contribution;
					PatientPaymentHeaderTbl pHeader 	= null;
					PaymentDetailsTbl paymentDetailsTbl = null;
					if(!totalPayerContribution.equals(0.00)){
						pHeader = new PatientPaymentHeaderTbl();
						pHeader.setPatientDetailsTbl(pat);
						pHeader.setEpisodeDetailsTbl(epd);
						pHeader.setTotalBillAmount(totalPayerContribution);
						pHeader.setAmountReceived(totalPayerContribution);
						pHeader.setGeneratedBy(genBy);
						pHeader.setTotalPatientAmount(patientContribution);
						pHeader.setTotalPayerAmount(totalPayerContribution);
						pHeader.setGeneratedDate(new Date());
						pHeader.setGenerateTime(new Date());
						pHeader.setBillstatus("closed");
						
						creditReceiptId = dao.getPayerReceiptId(episodeType, user,pHeader);//with OPCR
						
						//insert OPCR in paymentDetailsTbl
						paymentDetailsTbl = new PaymentDetailsTbl();
						paymentDetailsTbl.setReceiptId(creditReceiptId);
						paymentDetailsTbl.setPatientDetailsTbl(pat);
						paymentDetailsTbl.setEpisodeDetailsTbl(epd);
						paymentDetailsTbl.setTotalAmount(totalPayerContribution);
						paymentDetailsTbl.setPaymentType("OPCR");
						paymentDetailsTbl.setFullPayment((byte)1);
						paymentDetailsTbl.setGeneratedBy(genBy);
						paymentDetailsTbl.setGeneratedDate(new Date());
						paymentDetailsTbl.setGeneratedTime(new Date());
						paymentDetailsTbl.setPatientPaymentHeaderTbl(pHeader);
						util.save(paymentDetailsTbl);
						//end of the PaymentDetailsTbl
						
						//code to add paymentServiceDetailTbl
						if(payServiceList.size()>0){
							episodeList1 			 = 	dao.getEpiosdeServiceRenderedList(patientId, episodeId, payServiceList);
						}
						Iterator serIt1				 = 	episodeList1.iterator();
						int a=0;
						while(serIt1.hasNext()){
							EpisodeServiceRenderedTbl epSer = (EpisodeServiceRenderedTbl)serIt1.next();
							epSer.setPatientDetailsTbl(pat);
							epSer.setEpisodeDetailsTbl(epd);
							epSer.setServiceRenderedId(epSer.getServiceRenderedId());
							if(servicePriceList.get(a).equals(payerPayingList.get(a))){
								epSer.setPaymentFlag((byte)1);
								epSer.setPartialFlag((byte)0);
							}else{
								epSer.setPaymentFlag((byte)1);
								epSer.setPartialFlag((byte)1);
							}
							if(patientContribution.equals(0.00)){ //for total_patient_contribution==0
								epSer.setPatientPaymentHeaderTbl(pHeader);
							}
							
							//add code for Lab and radiology creator
							if(epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
									xmlDao.createRadiologyXMLFile(epSer);
							}
							if(epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==29){
									xmlDao.getLabFilteredParamList(epSer);
							}
							a++; 
							util.update(epSer);
						}
						if(payServiceList.size()>0){
							episodeList2 			 = 	dao.getPatientApportionmentList(patientId, episodeId, payServiceList);
						}
						Iterator serIt2				 = 	episodeList2.iterator();
						int i=0;
						PaymentServiceDetailsTbl 	psdt = null;
						while(serIt2.hasNext() && i < episodeList2.size()){
							PatientPaymentApportionmentTbl payApp =	(PatientPaymentApportionmentTbl)serIt2.next();
							i++;
							psdt	=	new PaymentServiceDetailsTbl();
							psdt.setLineItemNo(i);
							psdt.setPatientPaymentHeaderTbl(pHeader);
							psdt.setPatientDetailsTbl(pat);
							psdt.setEpisodeDetailsTbl(epd);
							psdt.setEpisodeServiceRenderedTbl(payApp.getEpisodeServiceRenderedTbl());
							psdt.setPayAmount(payApp.getTpa1Contribution() + payApp.getTpa2Contribution()+ payApp.getTpa3Contribution());
							psdt.setGeneratedBy(genBy);
							psdt.setGeneratedDate(new Date());
							psdt.setGeneratedTime(new Date());
							util.save(psdt);
						}
					}
					if(!creditReceiptId.equals("")){
						creditId	  = dao.printOpCreditReceipt(creditReceiptId, pat, epd, episodeList1, patientContribution, totalPayerContribution,totalDiscountAmount, request);
					}
					if(payStatus){
						request.setAttribute("creditReceiptId", creditId);
						request.setAttribute("Message","Successfully saved"); 
					}else{
						request.setAttribute("Message","Failed to save"); 
					}
					
				}else if(episodeType.equalsIgnoreCase("dac") || episodeType.equalsIgnoreCase("emg") ||episodeType.equalsIgnoreCase("ipd")||episodeType.equalsIgnoreCase("rtd")){
					payerVO 						= 	new PatientPaymentApportionmentTbl();
					payerVO.setPatientDetailsTbl(pat);
					payerVO.setEpisodeDetailsTbl(epd);
					flag = dao.deleteApportionment(payerVO);
					if(flag){
						for(int i = 1; i<=rowCount-1; i++){
							MsCustomerSpTbl pay1	=	null;
							if(request.getParameter("payer1Amount"+i)!=null && !request.getParameter("payer1Amount"+i).equals("")){
								payerVO.setTpa1Contribution(Double.parseDouble(request.getParameter("payer1Amount"+i)));
								pay1	=	new MsCustomerSpTbl();
								pay1.setCustomerSpCode(request.getParameter("payerId11"));
								payerVO.setMsCustomerSpTblByTpa1PayerPlanId(pay1);
								
							}else{
								payerVO.setTpa1Contribution(0.00);
							}
							MsCustomerSpTbl pay2	=	null;
							if(request.getParameter("payer2Amount"+i)!=null && !request.getParameter("payer2Amount"+i).equals("")){
								payerVO.setTpa2Contribution(Double.parseDouble(request.getParameter("payer2Amount"+i)));
								pay2	=	new MsCustomerSpTbl();
								pay2.setCustomerSpCode(request.getParameter("payerId12"));
								payerVO.setMsCustomerSpTblByTpa2PayerPlanId(pay2);
							}else{
								payerVO.setTpa2Contribution(0.00);
							}
							MsCustomerSpTbl pay3	=	null;
							if(request.getParameter("payer3Amount"+i)!=null && !request.getParameter("payer3Amount"+i).equals("")){
								payerVO.setTpa3Contribution(Double.parseDouble(request.getParameter("payer3Amount"+i)));
								pay3	=	new MsCustomerSpTbl();
								pay3.setCustomerSpCode(request.getParameter("payerId13"));
								payerVO.setMsCustomerSpTblByTpa3PayerPlanId(pay3);
							}else{
								payerVO.setTpa3Contribution(0.00);
							}
							EpisodeServiceRenderedTbl epdSer	=	null;
							if(request.getParameter("serviceRendID"+i)!=null){
								epdSer	=	new EpisodeServiceRenderedTbl();
								epdSer.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRendID"+i)));
								payerVO.setEpisodeServiceRenderedTbl(epdSer);
							}
							if(request.getParameter("patient"+i)!=null){
								payerVO.setPatientContribution(Double.parseDouble(request.getParameter("patient"+i)));
							}
							//added for discount Amount
							if(request.getParameter("minPrice"+i)!= null && !request.getParameter("minPrice"+i).equals("")){
								discountAmount = Double.parseDouble(request.getParameter("minPrice"+i));
								payerVO.setDiscountPrice(discountAmount);
							}
							if(request.getParameter("nonPayable"+i)!=null && !request.getParameter("nonPayable"+i).equals("")){
								payerVO.setIsNonPayer((byte)1);
							}else{
								payerVO.setIsNonPayer((byte)0);
							}
							if(request.getParameter("MRP"+i)!=null && !request.getParameter("MRP"+i).equals("")){
								payerVO.setIsMrp((byte)1);
							}else{
								payerVO.setIsMrp((byte)0);
							}
							payerVO.setIsApportionment((byte)1);
							payerVO.setGeneratedDate(new Date(System.currentTimeMillis()));
							payerVO.setGeneratedTime(new Date(System.currentTimeMillis()));
							payerVO.setGeneratedBy(genBy);
							util.save(payerVO);
						}
						request.setAttribute("Message","Successfully saved"); 
					}
			}else{
					request.setAttribute("Message","Failed to save");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	// Payment Apportionment WorkList
	
	/**
	 * Search Payment Apportionment WorkList Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchPaymentApportionmentWorkList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try {
			SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfDb		=	new SimpleDateFormat(util.getDateFormat());
			PaymentApportionmentWorkListVO bean	=  	(PaymentApportionmentWorkListVO)form;
			if(request.getParameter("fromDate") != null && request.getParameter("fromDate") != "") {
				bean.setFromDate(request.getParameter("fromDate"));
			} if(request.getParameter("toDate") != null && request.getParameter("toDate") != "") {
				bean.setToDate(request.getParameter("toDate"));
			}
			String frmDate						=	sdfDb.format(sdf.parse(request.getParameter("fromDate")));
			String toDate						=	sdfDb.format(sdf.parse(request.getParameter("toDate")));
			ArrayList paWorkList				=	new ArrayList();
			paWorkList							=	dao.searchPaymentApportionmentWorkList(bean,frmDate,toDate);
			if(paWorkList.size() > 0) {
				request.setAttribute("paWorkList", paWorkList);
			} else {
				request.setAttribute("status", "No Records Found");
			}
			
			request.setAttribute("formBean", bean);
		} catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("success");
	}

	/**
	 * Display Payment Apportionment Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayPaymentApportionment(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try {
			PaymentApportionmentWorkListVO bean	=  	(PaymentApportionmentWorkListVO)form;
			if(request.getParameter("patientId") != null && request.getParameter("patientId") != "") {
				request.setAttribute("patientId", request.getParameter("patientId"));
				bean.setPatientId(request.getParameter("patientId"));
			}
			if(request.getParameter("episodeId") != null && request.getParameter("episodeId") != "") {
				request.setAttribute("episodeId", request.getParameter("episodeId"));
				bean.setEpisodeId(request.getParameter("episodeId"));
			}
			
		} catch(Exception e) {
			log.error(e);
		}
		return mapping.findForward("display");
	}
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		return mapping.findForward("success");
	}
	public ActionForward  calnonmedical(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
                    Session session                          =        HibernateUtil.getSessionFactory().openSession();
                    try{
                            session.beginTransaction();
                            JsonArray ccArray		 		= 	new JsonArray();
                			JsonObject ccRow				=	null;			
                            String episodeId = request.getParameter("episodeId");
                            String custSpCode = request.getParameter("custSpCode");
                            
                            Query query = session.createSQLQuery("call pat_pay_appor('"+episodeId+"','"+custSpCode+"')");
                           Query query1 = session.createSQLQuery("select count(*) from table (pat_pay_appor('"+episodeId+"','"+custSpCode+"')) as tab"
                            + "( v_payment_apportionment_id,v_episode_id,v_service_rendered_id,vv_material_service_sp_id,v_is_nonpayer,v_is_mrp)");
                                   int rowsAffected = query.executeUpdate();
                                   BigDecimal noOfRows = (BigDecimal) query1.uniqueResult();
                                   
                                   session.getTransaction().commit();
                                   if(rowsAffected == 0 &&  noOfRows != null && noOfRows.intValue() == 0){
                                	   ccRow			=	new JsonObject();
                                	   ccRow.addProperty("status", "no rows affected");
                                		ccArray.add(ccRow);
                                   }
                                   response.setContentType("text/html");
                                   response.getWriter().print("{\"Messages\":"+ccArray.toString()+"}");
	                       		    PrintWriter out 				= 	response.getWriter();
	                       		    out.flush();
                            }catch(Exception e){
                    			util.printStackTraceMessage(e);
                    			log.error(e);
                    			session.getTransaction().rollback();
                            }
                    finally{
                    	if(session.isOpen()){
            				session.close();
            			}
                    	
                    }
                    return mapping.findForward("null");
	}

	
}