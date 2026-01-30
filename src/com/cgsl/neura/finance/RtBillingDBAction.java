package com.cgsl.neura.finance;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientMainMenuVO;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;


/**
 * Oct 13, 2015
 * @author Ramakrishna.P
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class RtBillingDBAction extends DispatchAction{
	Utility util 									= 	Utility.getInstance();
	RtBillingDAO dao 	= 	new RtBillingDAO();
	org.apache.log4j.Logger	log						=	Logger.getLogger(RtBillingDBAction.class);
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward billsearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			ArrayList payerplanIdlist				=	new ArrayList();
			ArrayList payerlist						=	new ArrayList();
			ArrayList payer							=	new ArrayList();
			PatientMainMenuVO pbean					=	new PatientMainMenuVO();
			String patientId		=	"";
			String episodeId		=	"";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pbean.setPatientId(request.getParameter("patientId"));
				patientId							=		request.getParameter("patientId");
				
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				pbean.setEpisodeId(request.getParameter("episodeId"));
				episodeId							=		request.getParameter("episodeId");
			}
			if(pbean.getEpisodeId()!=null && !pbean.getEpisodeId().equals("")){
				//added method for episodeType
				String s						=	util.getSingleColumnFromTblWithTwoConditions("episodeType", "EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId",patientId);
				if(s!=null){
					EpisodePayerPlanTbl epdPlan	=	util.getActivePayerPlanForPatient(patientId, episodeId);
					if(s.equalsIgnoreCase("rtd")){	
						RtdPackageHdrPatientTbl rtPack	=	(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelPackageFlag","0");
						ArrayList<EpisodeServiceRenderedTbl> rtPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
						if(rtPack!=null){
							rtPackSerList			=	util.getTotalRtdPackageService(rtPack);	
						}
						payerlist					=	dao.fetchPayers(pbean,rtPackSerList);	
						
						if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
							payer					=	dao.Payers(pbean);
						}
						payerplanIdlist				=	dao.getPayerPlanIds(pbean);
						
					}else{					
						request.setAttribute("Message","Patient is not Rt Case");	
					}
					if(payerlist.size()!=0 || payer.size()!=0){
						request.setAttribute("payerlistbean",payerlist);
						request.setAttribute("payerbean",payer);
						request.setAttribute("payerplanIdlist",payerplanIdlist);
						request.setAttribute("Banner","patientpayment");
						Iterator iterator=payerlist.iterator();
						while(iterator.hasNext()){
							PatientMainMenuVO patientbill 	= 	(PatientMainMenuVO)iterator.next();
							patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
							request.setAttribute("FormBean", patientbill);					
						}
					}else{
						request.setAttribute("Message","There is No Record With This Search Criteria");
					}
				}else{
					request.setAttribute("Message","Please select episode");
				}
			}else{
				request.setAttribute("Message","Please select episode");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("Message","Transaction Failed");
		}	
		return mapping.findForward("success");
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
	public ActionForward generatebill(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String success								=	"success";
		try{
			HttpSession session						=	request.getSession(false);
			ArrayList payerlist						=	new ArrayList();
			ArrayList payer							=	new ArrayList();
			ArrayList services						=	new ArrayList();	
			ArrayList financialdischarge			=	new ArrayList();
			ArrayList<PatientMainMenuVO> payerbilllist	=	new ArrayList();
			PatientMainMenuVO pbean					=	(PatientMainMenuVO)form;
			String patientId						=	pbean.getPatientId();
			String episodeId						=	pbean.getEpisodeId();
			RtdPackageHdrPatientTbl rtPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelPackageFlag","0");
			ArrayList<EpisodeServiceRenderedTbl> rtPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
			if(rtPack!=null){
				rtPackSerList=util.getTotalRtdPackageService(rtPack);	
			}
			payerlist 								= 	dao.fetchPayers(pbean,rtPackSerList);	
			
			EpisodePayerPlanTbl epdPlan=util.getActivePayerPlanForPatient(patientId, episodeId);
			request.setAttribute("currentPayerDesc", epdPlan.getMsCustomerSpTbl().getName1());
			if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				payer								=	dao.Payers(pbean);
			}
			
			
			payerbilllist=dao.selectbillForSelf(pbean);
			request.setAttribute("payerbilllist",payerbilllist);
			Iterator iterator3						=	payerbilllist.iterator();
			while(iterator3.hasNext()){
				PatientMainMenuVO payerbill 		=	(PatientMainMenuVO)iterator3.next();
				request.setAttribute("payerbill1",payerbill);	
			}
			
			String pgroup							=	request.getParameter("payerGroupName"); 
				
			Iterator payerItr = payer.iterator();
			double totalPayerAmount = 0.00;
			while(payerItr.hasNext()){
				PatientMainMenuVO payerMenu = (PatientMainMenuVO) payerItr.next();
				totalPayerAmount = totalPayerAmount + payerMenu.getPayer1() + payerMenu.getPayer2() + payerMenu.getPayer3();
			}
			//setting the payer amount
			pbean.setTotalPayerAmount(totalPayerAmount);
			session.setAttribute("pgroup",pgroup);
			pbean.setPayerGroupName(pgroup);
		    services								=	dao.getServicesList(pbean,rtPackSerList);		
		    
			request.setAttribute("serviceslist",services);	
			session.setAttribute("serviceslist",services);											
			financialdischarge 						= 	dao.financialdischarge(pbean);
			request.setAttribute("payerlistbean",payerlist);
			request.setAttribute("payerbean",payer);
			request.setAttribute("financialdischarge",financialdischarge);					
			Iterator iterator						=	payerlist.iterator();
			PatientMainMenuVO patientbill 			=	null;
			while(iterator.hasNext()){
				patientbill 						= 	(PatientMainMenuVO)iterator.next();
				request.setAttribute("FormBean", patientbill);					
			}	
			if(payer!=null && payer.size()>0){
				Iterator iterator1					=	payer.iterator();
				PatientMainMenuVO outpatientbean	=	null;
				while(iterator1.hasNext()){
					outpatientbean 					= 	(PatientMainMenuVO)iterator1.next();
				}
				request.setAttribute("payerName",outpatientbean);				
			}
			double totalBillAmount					=	Double.parseDouble(request.getParameter("totalBillAmount"));
			double totalPAmount						= 	totalBillAmount-totalPayerAmount;
			pbean.setTotalBillAmount(totalBillAmount);
			pbean.setTotalPatientAmount(totalPAmount);
			pbean.setPayerGroupName(pgroup);  
			if(pbean.getPayerGroupName().equalsIgnoreCase("Self")){	
				pbean.setPaymentType("RTCS");
			}else{
				pbean.setPaymentType("RTCR");
			}
			UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					int paymentfull					=	dao.checkfullpayment(pbean);
					boolean flag					=	dao.getAuthorizeList(pbean);
					patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
					if(paymentfull==0 && flag){
						boolean dischargeFlag=false;
						dischargeFlag				=	dao.checkFinancialDischarge(pbean);
						if(dischargeFlag){
							
							String id="";
							 id						=	dao.insertbill(pbean,user,payerbilllist);
							 Iterator iterator2						=	financialdischarge.iterator();
							 while(iterator2.hasNext()){
								 PatientMainMenuVO financialdischarge1 =	(PatientMainMenuVO)iterator2.next();
								 request.setAttribute("fStatus",financialdischarge1);													
							 }
							 if(!id.equals("")){
									 dao.updateBillNo(patientId, episodeId, id);
								}
							 
							 
								if(rtPack!=null){
								ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", rtPack.getEpisodeDetailsTbl().getEpisodeId());
								if (serSubList!=null && serSubList.size()>0){
									
									pbean.setPayerplanid("0110000006");
									ArrayList printList=dao.generateRTDPackCorporateSummaryBill(rtPack,pbean,serSubList);
									dao.generateCoPayerSummaryPrintForPackage(pbean,"", printList,request);//patient Contribution summary print for package
								}
								ArrayList printList=dao.generateRTDPackCashBill(rtPack,rtPackSerList);
								dao.generatePackageSummaryPrintForSelf(patientbill,id, printList,request);
							}else{
								if(payerbilllist.size()>0){//active payer is corporate but did not Apportionment
									ArrayList<PatientMainMenuVO> payerServices = dao.groupWiseServicesSplitForCorporate(payerbilllist);
									dao.generatePrintForPatContribution(patientbill,"", payerServices,request);
								}
								dao.generatePrint(patientbill,id, services,request);
							}
							success								=	"RtfinalBill";
						}else{
							if(rtPack!=null){
								ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", rtPack.getEpisodeDetailsTbl().getEpisodeId());
								if (serSubList!=null && serSubList.size()>0){
									pbean.setPayerplanid("0110000006");
									
									ArrayList printList=dao.generateRTDPackCorporateSummaryBill(rtPack,pbean,serSubList);
									dao.generateCoPayerSummaryPrintForPackage(pbean,"", printList,request);//patient Contribution summary print for package
								}
								ArrayList printList=dao.generateRTDPackCashBill(rtPack,rtPackSerList);
								dao.generatePackageSummaryPrintForSelf(patientbill,"", printList,request);
							}else{
								if(payerbilllist.size()>0){//active payer is corporate but did not Apportionment
									ArrayList<PatientMainMenuVO> payerServices = dao.groupWiseServicesSplitForCorporate(payerbilllist);
									dao.generatePrintForPatContribution(patientbill,"", payerServices,request);
								}
								dao.generatePrint(patientbill,"", services,request);
							}
							request.setAttribute("Message","Please do the financial discharge for this patient to generate final bill");
							success="RtfinalBill";
						}
					}else{
						if(rtPack!=null){
							ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", rtPack.getEpisodeDetailsTbl().getEpisodeId());
							if (serSubList!=null && serSubList.size()>0){
								pbean.setPayerplanid("0110000006");
								
								ArrayList printList=dao.generateRTDPackCorporateSummaryBill(rtPack,pbean,serSubList);
								dao.generateCoPayerSummaryPrintForPackage(pbean,"", printList,request);//patient Contribution summary print for package
							}
							ArrayList printList=dao.generateRTDPackCashBill(rtPack,rtPackSerList);
							dao.generatePackageSummaryPrintForSelf(patientbill,"", printList,request);
						}else{
							if(payerbilllist.size()>0){//active payer is corporate but did not Apportionment
								
								ArrayList<PatientMainMenuVO> payerServices = dao.groupWiseServicesSplitForCorporate(payerbilllist);
								dao.generatePrintForPatContribution(patientbill,"", payerServices,request);
							}
							dao.generatePrint(patientbill,"", services,request);
						}
						
					}
					success								=	"RtfinalBill";
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}				
		return mapping.findForward(success);
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patientId
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward paymentRedirect(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String payRedirect								=	"payRedirect";
		try{
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				String patientId					=	request.getParameter("patientId");
				request.setAttribute("patientId",patientId);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					String episodeId					=	request.getParameter("episodeId");
					request.setAttribute("episodeId",episodeId);
				}
				payRedirect								= 	"payRedirect";
			}else{
				request.setAttribute("Message","Please enter patientId for Payment");
				payRedirect								=	"payRedirect";
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}	
		return mapping.findForward(payRedirect);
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
	public ActionForward displayReceipt(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			ArrayList payerlist						=	new ArrayList(); 
			ArrayList payer							=	new ArrayList(); 
			ArrayList payerlist1					=	new ArrayList();
			PatientMainMenuVO pbean					=	(PatientMainMenuVO)form;
			ArrayList<PatientMainMenuVO> payerbilllist	=	new ArrayList();
			request.setAttribute("beanList",pbean);
			ArrayList financialdischarge 			= 	dao.financialdischarge(pbean);	
			RtdPackageHdrPatientTbl rtPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", pbean.getEpisodeId(), "cancelPackageFlag","0");
			ArrayList<EpisodeServiceRenderedTbl> rtPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
			if(rtPack!=null) {
				rtPackSerList=util.getTotalRtdPackageService(rtPack);	
			}
			payerlist1 								= 	dao.fetchPayers(pbean,rtPackSerList);	
			EpisodePayerPlanTbl epdPlan=util.getActivePayerPlanForPatient(pbean.getPatientId(), pbean.getEpisodeId());
			if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				payer								=	dao.Payers(pbean);
			}
			//sandeep start
			payerbilllist							=	dao.selectbillForSelf(pbean);
			//sandeep end
			String pgroup							=	request.getParameter("payerGroupName"); 
			if(request.getParameterValues("accomodationCharges")!=null){		
				
				String s[]							=	request.getParameterValues("accomodationCharges");
				int m								=	s.length;
				request.setAttribute("checklength",new Integer(m));
				
				pbean.setPayerGroupName(pgroup);
				for(int i=0;i<s.length;i++){					
					String a=s[i];
					
					String temp[]					=	a.split(",");							
					payerlist						=	dao.serviceDetails(temp[0],temp[1],temp[2],pbean,rtPackSerList);
					request.setAttribute("PayerList"+i,payerlist);	//having services by group				
					request.setAttribute("list",payerlist);
				}
			}
			request.setAttribute("payerlistbean",payerlist1);
			request.setAttribute("payerbean",payer);
			request.setAttribute("financialdischarge",financialdischarge);					
			Iterator iterator						=	payerlist1.iterator();
			PatientMainMenuVO patientbill 			=	null;
			while(iterator.hasNext()){
				patientbill 		= 	(PatientMainMenuVO)iterator.next();
				patientbill.setPayerGroupName(pgroup);
				request.setAttribute("FormBean", patientbill);	//Having PatientDetails
			}
			if(payer!=null && payer.size()>0){
				Iterator iterator1=payer.iterator();
				while(iterator1.hasNext()){
					PatientMainMenuVO outpatientbean 	= 	(PatientMainMenuVO)iterator1.next();
					request.setAttribute("payerName",outpatientbean); //Identifying whether payer is self or not
				}
			}
			Iterator iterator2=financialdischarge.iterator();
			while(iterator2.hasNext()){
				PatientMainMenuVO financialdischarge1= (PatientMainMenuVO)iterator2.next();
				request.setAttribute("fStatus", financialdischarge1); //getting whether final bill or not 													
			}
			if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null){
				patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
			}
			
			if(rtPack!=null){
				if (epdPlan!=null && payerbilllist.size()>0 && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
					pbean.setPayerplanid("0110000006");
					
					if(epdPlan.getCreditLimit()!=null){
						patientbill.setPayerApprovalAmount(epdPlan.getCreditLimit());
					}
					patientbill.setReceiptNo(pbean.getReceiptNo());
					dao.generatePackageDetailedPrintForCoPayer(patientbill,request);
					dao.generatePackageDetailedPrintForPayerSubmission(patientbill,rtPackSerList,request);//corporate submission bill 
				}else{
					patientbill.setReceiptNo(pbean.getReceiptNo());
					dao.generatePrintForPackageCash(patientbill,rtPackSerList, request);
				}
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode().equalsIgnoreCase("CGHS")){
					dao.generatePackagePharmacyPrintForPayerSubmission(patientbill,rtPackSerList,request);
				}
				
			}else if (epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				if(epdPlan.getCreditLimit()!=null){
					patientbill.setPayerApprovalAmount(epdPlan.getCreditLimit());
				}
				patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
				dao.generateDetailedPrintForCoPayer(patientbill,request);
				dao.generateDetailedPrintForPayerSubmission(patientbill,request);//corporate submission bill 
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode().equalsIgnoreCase("CGHS")){
					dao.generatePharmacyPrintForPayerSubmission(patientbill,request);
				}
			}else{
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null){
					patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
				}
				dao.generatePrintForCash(patientbill,request);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("RtfinalReciept");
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
	public ActionForward resetbill(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {		
		
		try {
			request.setAttribute("list", null);
			request.setAttribute("payerlistbean",null);
			request.setAttribute("payerbean",null);
			request.setAttribute("serviceslist",null);
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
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
	public ActionForward displayCustomerBill(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException,ServletException {
		
		try{
			ArrayList payerplanIdlist				=	new ArrayList();
			ArrayList payerlist						=	new ArrayList();
			ArrayList payer							=	new ArrayList();
			ArrayList financialdischarge			=	new ArrayList();	
			PatientMainMenuVO pbean					=	(PatientMainMenuVO)form;
			financialdischarge	 					=	dao.financialdischarge(pbean);					
			ArrayList<PatientMainMenuVO> payerbilllist	=	new ArrayList();	
			RtdPackageHdrPatientTbl rtPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", pbean.getEpisodeId(), "cancelPackageFlag","0");
			ArrayList<EpisodeServiceRenderedTbl> rtPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
			if(rtPack!=null){
				rtPackSerList						=	util.getTotalRtdPackageService(rtPack);	
			}
			payerlist								=	dao.fetchPayers(pbean,rtPackSerList);	
			EpisodePayerPlanTbl epdPlan				=	util.getActivePayerPlanForPatient(pbean.getPatientId(), pbean.getEpisodeId());
			if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				payer								=	dao.Payers(pbean);
			}
			payerplanIdlist							=	dao.getPayerPlanIds(pbean);		
			request.setAttribute("payerlistbean",payerlist);
			request.setAttribute("payerbean",payer);
			request.setAttribute("payerplanIdlist",payerplanIdlist);
			Iterator iterator						=	payerlist.iterator();
			PatientMainMenuVO patientbill 			= null;
			while(iterator.hasNext()){
				patientbill 		= 	(PatientMainMenuVO)iterator.next();
				request.setAttribute("FormBean", patientbill);					
			}
			if(payer!=null && payer.size()>0){
				Iterator iterator1					=	payer.iterator();
				while(iterator1.hasNext()){
					PatientMainMenuVO outpatientbean= 	(PatientMainMenuVO)iterator1.next();
					pbean.setPayerGroupName(outpatientbean.getPayerGroupName());
					patientbill.setPayerGroupName(outpatientbean.getPayerGroupName());
					request.setAttribute("Form", outpatientbean); 							
				}	
			}
			String s1="";
			int size								=	Integer.parseInt(request.getParameter("tablelength"));
			if(request.getParameter("customer")!=null && request.getParameter("payerName")!=null && !request.getParameter("customer").equals("") && !request.getParameter("payerName").equals("")){					
				s1=request.getParameter("customer");
			}
			String custmer							=	"";
			for(int j=1;j<size;j++){
				pbean.setPayerplanid(request.getParameter("payerplanid"+j));
				custmer								=	dao.getcustemer(pbean);
				if(request.getParameter("customer")!=null && !request.getParameter("customer").equals("") && s1.equalsIgnoreCase(custmer)){	
					payerbilllist=dao.selectbill(pbean);
				}
			}
			
			request.setAttribute("payerbilllist",payerbilllist);
			Iterator iterator3						=	payerbilllist.iterator();
			while(iterator3.hasNext()){
				PatientMainMenuVO payerbill 		=	(PatientMainMenuVO)iterator3.next();
				request.setAttribute("payerbill1",payerbill);	
			}	
			Iterator iterator2						=	financialdischarge.iterator();
			while(iterator2.hasNext()){
				PatientMainMenuVO financialdischarge1 =	(PatientMainMenuVO)iterator2.next();
				request.setAttribute("fStatus",financialdischarge1);	
			}
			
			if(payerbilllist!=null && payerbilllist.size()>0){
				pbean.setPayerplanid(request.getParameter("customer"));
				if(rtPack!=null){
					ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", rtPack.getEpisodeDetailsTbl().getEpisodeId());
					ArrayList printList				=	dao.generateRTDPackCorporateSummaryBill(rtPack,pbean,serSubList);
					dao.generatePayerSummaryPrintForPackage(pbean,"", printList,request);
					dao.generatePackageDetailedPrintForPayer(patientbill,request);
				}else{
					ArrayList<PatientMainMenuVO> payerServices = dao.groupWiseServicesSplitForCorporate(payerbilllist);
					dao.generatePrintForPayerContribution(patientbill,"", payerServices,request);
					dao.generateDetailedPrintForPayer(patientbill,request);
				}
			}
			return mapping.findForward("RtpayerBill");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("success");
		}
	}
	public ActionForward billNoSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		try{
			PatientMainMenuVO pbean = (PatientMainMenuVO) form;
			ArrayList payerplanIdlist				=	new ArrayList();
			ArrayList payer							=	new ArrayList();
			PatientPaymentHeaderTbl pay=(PatientPaymentHeaderTbl)util.getObject("PatientPaymentHeaderTbl","billNo", pbean.getReceiptNo(),0,0);
			PatientMainMenuVO vo					=	null;
			if(pay!=null){
				if(!pay.getEpisodeDetailsTbl().getEpisodeType().equals("opd")){
					SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy");
					SimpleDateFormat dsdf			=	new SimpleDateFormat("yyyy-mm-dd");
					SimpleDateFormat hsdf			=	new SimpleDateFormat("HH:mm a");
					vo=new PatientMainMenuVO();
					vo.setReceiptNo(pay.getBillNo());
					vo.setPatientId(pay.getPatientDetailsTbl().getPatientId());
					vo.setEpisodeId(pay.getEpisodeDetailsTbl().getEpisodeId()); 
					String name="";
					if(pay.getPatientDetailsTbl().getFirstName()!=null){
						name=pay.getPatientDetailsTbl().getFirstName();
					}
					if(pay.getPatientDetailsTbl().getLastName()!=null){
						name=name+" "+pay.getPatientDetailsTbl().getLastName();
					}
					vo.setAdmitDate(sdf.format(pay.getEpisodeDetailsTbl().getGeneratedDate()));
					
					vo.setAdmitTime(hsdf.format(pay.getEpisodeDetailsTbl().getGeneratedTime()));
					
					vo.setPatientName(name);
					if(pay.getPatientDetailsTbl().getDob()!=null){
						vo.setAge(util.convertDatetoAge(dsdf.format(pay.getPatientDetailsTbl().getDob())));
					}
					if(pay.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						vo.setGender(pay.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
					}
					if(pay.getPatientDetailsTbl().getCorrHsno()!=null){
						vo.setHouseno(pay.getPatientDetailsTbl().getCorrHsno());
					}
					if(pay.getPatientDetailsTbl().getCorrStreet()!=null){
						vo.setStreet(pay.getPatientDetailsTbl().getCorrStreet());
					}
					if(pay.getPatientDetailsTbl().getCorrCity()!=null){
						vo.setCity(pay.getPatientDetailsTbl().getCorrCity());
					}
					vo.setConsultingDr(pay.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+pay.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName());
					if(pay.getEpisodeDetailsTbl().getRefDoctor()!=null){
						vo.setRefDoctor(pay.getEpisodeDetailsTbl().getRefDoctor());
					}
					if(pay.getEpisodeDetailsTbl().getRefHospital()!=null){
						vo.setRefHospital(pay.getEpisodeDetailsTbl().getRefHospital());
					}
					
					Double disAmt				=	dao.getDiscountAmtByPatidEpid(pay);
					if(disAmt!=null){
						vo.setDiscAmount(disAmt);
					}
					Double serviceMin			=	dao.getServicesMinAmount(pay);
					if(serviceMin!=null){
						vo.setMinAmt(serviceMin);
					}
					
					vo.setAmtReceived(pay.getAmountReceived());
					vo.setTotalBillAmount(pay.getTotalBillAmount());
					pbean.setPatientId(pay.getPatientDetailsTbl().getPatientId());
					pbean.setEpisodeId(pay.getEpisodeDetailsTbl().getEpisodeId());
					EpisodePayerPlanTbl epdPlan	=	util.getActivePayerPlanForPatient(pbean.getPatientId(), pbean.getEpisodeId());
					if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
						payer					=	dao.Payers(pbean);
					}
					payerplanIdlist				=	dao.getPayerPlanIds(pbean);
					request.setAttribute("payerbean",payer);
					request.setAttribute("payerplanIdlist",payerplanIdlist);
					request.setAttribute("FormBean", vo);
					if(payer!=null && payer.size()>0){
						Iterator iterator1=payer.iterator();
						while(iterator1.hasNext()){
							PatientMainMenuVO outpatientbean=	(PatientMainMenuVO)iterator1.next();
							request.setAttribute("payerName",outpatientbean); 
						}
					}
				}else{
					request.setAttribute("Message","Please enter RTD Bill Number");
				}
			}else{
				request.setAttribute("Message","No records Found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("Message","Transaction Failed");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward billNoWiseGenerateBill(ActionMapping mapping, ActionForm form,HttpServletRequest request,HttpServletResponse reponse)throws Exception{
		
		try {
			PatientMainMenuVO pbean     = (PatientMainMenuVO)form;
			HttpSession session			=	request.getSession(false);
			ArrayList financialdischarge=	new ArrayList();	
			ArrayList payerbilllist		=	new ArrayList();
			ArrayList payer				=	new ArrayList();
			ArrayList services			=	new ArrayList();
			PatientPaymentHeaderTbl pay	=	(PatientPaymentHeaderTbl)util.getObject("PatientPaymentHeaderTbl","billNo", pbean.getReceiptNo(),0,0);
			PatientMainMenuVO vo		=	null;
			if(pay!=null){
				SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
				SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm a");
				SimpleDateFormat sdfAD	=	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat hsdf   =   new SimpleDateFormat("HH:mm a");
				vo=new PatientMainMenuVO();
				RtdPackageHdrPatientTbl rtPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId",pay.getEpisodeDetailsTbl().getEpisodeId(), "cancelPackageFlag","0");
				ArrayList<EpisodeServiceRenderedTbl> rtPackSerList	=	new ArrayList<EpisodeServiceRenderedTbl>();
				if(rtPack!=null){
					rtPackSerList	=	util.getTotalRtdPackageService(rtPack);	
				}
				Object[] fid		=	dao.getFinancialDischargeDetails(pay);
				vo.setReceiptNo(pay.getBillNo());
				vo.setReceiptDate(sdf2.format(pay.getGeneratedDate()));
				vo.setPatientId(pay.getPatientDetailsTbl().getPatientId());
				vo.setEpisodeId(pay.getEpisodeDetailsTbl().getEpisodeId()); 
				String patientName="";
				if(pay.getPatientDetailsTbl().getMasterTitleTbl()!=null){
					patientName =	pay.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(pay.getPatientDetailsTbl().getFirstName()!=null){
					patientName	=	patientName+" "+pay.getPatientDetailsTbl().getFirstName();
				}
				if(pay.getPatientDetailsTbl().getMiddleName()!=null){
					patientName	=	patientName+" "+pay.getPatientDetailsTbl().getMiddleName();
				}
				if(pay.getPatientDetailsTbl().getLastName()!=null){
					patientName	=	patientName+" "+pay.getPatientDetailsTbl().getLastName();
				}
				vo.setPatientName(patientName);
				if(pay.getPatientDetailsTbl().getMasterGenderTbl()!=null){
					vo.setGender(pay.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
				}
				String deptArr1	= "1282,1278,1010,1011,1012";
				String age1		=	"";
				String depId	=	"";
				String age		=	"";
				if(pay.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					depId=pay.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDeptId().toString();
				}
				if(pay.getPatientDetailsTbl().getDob()!=null){
					if(deptArr1.contains(depId)){
						age			=	util.convertDatetoAge(sdf.format(pay.getPatientDetailsTbl().getDob()));
					}else{
						String str1 = util.convertDatetoAge(sdf.format(pay.getPatientDetailsTbl().getDob()));
						String[] splited = str1.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							age1	=	splited[0]+" "+splited[1];
						}else {
							age1	=	"0 Yrs";
						}	
						age			=	age1;
					}
				}
				vo.setAge(age);
				if(pay.getEpisodeDetailsTbl().getGeneratedDate()!=null){
					vo.setAdmitDate(sdfAD.format(pay.getEpisodeDetailsTbl().getGeneratedDate()));
				}
				if(pay.getEpisodeDetailsTbl().getGeneratedTime()!=null){
					vo.setAdmitTime(hsdf.format(pay.getEpisodeDetailsTbl().getGeneratedTime()));
				}
				vo.setEpisodeType(pay.getEpisodeDetailsTbl().getEpisodeType());
				if(pay.getPatientDetailsTbl().getCorrHsno()!=null){
					vo.setHouseno(pay.getPatientDetailsTbl().getCorrHsno());
				}
				if(pay.getPatientDetailsTbl().getCorrStreet()!=null){
					vo.setStreet(pay.getPatientDetailsTbl().getCorrStreet());
				}
				if(pay.getPatientDetailsTbl().getCorrCity()!=null){
					vo.setCity(pay.getPatientDetailsTbl().getCorrCity());
				}
				String consultingDr	=	"";	
				if(pay.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
					consultingDr	=	util.getDoctorFullName(pay.getEpisodeDetailsTbl().getEmpDetailsTbl());
				}
				vo.setConsultingDr(consultingDr);
				if(pay.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					vo.setDepartmentName(pay.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc());
				}
				if(pay.getEpisodeDetailsTbl().getRefDoctor()!=null){
					vo.setRefDoctor(pay.getEpisodeDetailsTbl().getRefDoctor());
				}
				if(pay.getEpisodeDetailsTbl().getRefHospital()!=null){
					vo.setRefHospital(pay.getEpisodeDetailsTbl().getRefHospital());
				}
				String  maritalStatus    			=   "";
				String 	phone		     		    =	"";
				String  fatherName      	 	    =   "";
				String  spouseName     				=	"";
				String  referrelSource    			=   "";
				String  referrelSourceName			=   "";
				if(pay.getPatientDetailsTbl().getMaritalStatus()!=null){
					maritalStatus   =		pay.getPatientDetailsTbl().getMaritalStatus();
				}
				if(pay.getPatientDetailsTbl().getMobile()!=null ){
					phone			=		pay.getPatientDetailsTbl().getMobile();
				}
				if(pay.getPatientDetailsTbl().getFatherName()!=null ){
					fatherName		=		pay.getPatientDetailsTbl().getFatherName();
				}
				if(pay.getPatientDetailsTbl().getSpouseName()!=null ){
					spouseName		=		pay.getPatientDetailsTbl().getSpouseName();
				}
				if(pay.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && pay.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
					referrelSource		=		pay.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
				}
				if(pay.getEpisodeDetailsTbl().getEmpDetailsTblReferralSourceDoctor() != null) {
					referrelSourceName		=		util.getDoctorFullName(pay.getEpisodeDetailsTbl().getEmpDetailsTblReferralSourceDoctor());
				}
				vo.setMaritalStatus(maritalStatus);
				vo.setSpouseName(spouseName);
				vo.setFatherName(fatherName);
				vo.setReferrelSourceName(referrelSourceName);
				vo.setReferrelSource(referrelSource);
				vo.setPhone(phone);
				String pgroup							=	request.getParameter("payerGroupName"); 
				pbean.setPayerGroupName(pgroup);
				vo.setPayerGroupName(pgroup);
				
				EpisodePayerPlanTbl epdPlan=util.getActivePayerPlanForPatient(vo.getPatientId(), vo.getEpisodeId());
				request.setAttribute("currentPayerDesc", epdPlan.getMsCustomerSpTbl().getName1());
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
					payer								=	dao.Payers(pbean);
				}
				
				request.setAttribute("payerbean",payer);
				if(payer!=null && payer.size()>0){
					Iterator iterator1=payer.iterator();
					PatientMainMenuVO outpatientbean=null;
					while(iterator1.hasNext()){
						outpatientbean 	= 	(PatientMainMenuVO)iterator1.next();
					}
					request.setAttribute("payerName",outpatientbean);				
				}
				payerbilllist	=	dao.selectbillForSelf(pbean);
				
				//Govind
				if(fid!=null){ 
					if(fid[0]!=null){
						vo.setDischargeDate(sdf2.format((Date)fid[0]));
					}
					if(fid[1]!=null){
						vo.setDischargeTime(hsdf.format((Date)fid[1]));
					}
					if(fid[2]!=null){
						vo.setDischargeBy(fid[2].toString());
					}
				}
				//
				Object[] bedObj							=	dao.getBedDetails(pay);
				if(bedObj!=null){
					if(bedObj[0]!=null){
						vo.setBedName(bedObj[0].toString());
					}
					if(bedObj[1]!=null){
						vo.setRoomName(bedObj[1].toString());
					}
				}
				Double disAmt							=	dao.getDiscountAmtByPatidEpid(pay);
				if(disAmt!=null){
					vo.setDiscAmount(disAmt);
				}
				
				Double refAmt=dao.getRefundAmount(pay);
				if(refAmt!=null){
					vo.setLessRefund(refAmt);
				}
				vo.setAmtReceived(pay.getAmountReceived());
				vo.setTotalBillAmount(pay.getTotalBillAmount());
				services	=	dao.getServicesList(pbean,rtPackSerList);	
				request.setAttribute("serviceslist", services);
				session.setAttribute("serviceslist", services);
				request.setAttribute("FormBean", vo);
				financialdischarge = dao.financialdischarge(pbean);
				Iterator iterator2		=	financialdischarge.iterator();
				while(iterator2.hasNext()){
					PatientMainMenuVO financialdischarge1 =	(PatientMainMenuVO)iterator2.next();
					request.setAttribute("fStatus",financialdischarge1);													
				}
				vo.setPayerGroupName(pgroup);
				
				if(rtPack!=null){
					ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", rtPack.getEpisodeDetailsTbl().getEpisodeId());
					if (serSubList!=null && serSubList.size()>0){
						pbean.setPayerplanid("0110000006");
						pbean.setAmtReceived(pay.getAmountReceived());
						pbean.setTotalBillAmount(pay.getTotalBillAmount());
						pbean.setLessRefund(vo.getLessRefund());
						vo.setPayerplanid("0110000006");
						vo.setAmtReceived(pay.getAmountReceived());
						vo.setTotalBillAmount(pay.getTotalBillAmount());
						vo.setLessRefund(vo.getLessRefund());
						
						ArrayList printList=dao.generateRTDPackCorporateSummaryBill(rtPack,pbean,serSubList);
						dao.generateCoPayerSummaryPrintForPackage(vo,vo.getReceiptNo(), printList,request);//patient Contribution summary print for package
					}
					ArrayList printList=dao.generateRTDPackCashBill(rtPack,rtPackSerList);
					dao.generatePackageSummaryPrintForSelf(vo,vo.getReceiptNo(), printList,request);
				}else{
					if(payerbilllist.size()>0){//active payer is corporate but did not Apportionment
						ArrayList<PatientMainMenuVO> payerServices = dao.groupWiseServicesSplitForCorporate(payerbilllist);
						dao.generatePrintForPatContribution(vo,vo.getReceiptNo(), payerServices,request);
					}
					dao.generatePrint(vo,vo.getReceiptNo(), services,request);
				}
			}else{
				request.setAttribute("Message","No records Found");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("RtfinalBill");
	}
	/** Raunak
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward ServiceBreakup(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		
		String success								=	"success";
		try{
			String patientId ="";
			String episodeId= "";
			String billNo="";
			
			ArrayList serviceList = new ArrayList();
			if(request.getParameter("patientId")!= null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
			}
			
			if(request.getParameter("episodeId")!= null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
			}
			
			if(request.getParameter("receiptNo")!= null && !request.getParameter("receiptNo").equals("")){
			}
			 billNo = dao.getBillNo(patientId, episodeId);
			serviceList = dao.getFractionServiceList(patientId,episodeId);
			
			dao.generatePrintForRTService(patientId,episodeId,billNo, serviceList,request);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}				
		return mapping.findForward(success);
	}
	// Added for CashBrkup by raunak
	public ActionForward CashBreakup(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		
		String success								=	"success";
		try{
			String patientId ="";
			String episodeId= "";
			String billNo="";
			Double totAmount=0.00;
			Double totDiscountAmount=0.00;
			Double NetAmount=0.0;
		
			ArrayList cashList = new ArrayList();
			if(request.getParameter("patientId")!= null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
			}
			
			if(request.getParameter("episodeId")!= null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
			}
			billNo = dao.getBillNo(patientId, episodeId);
			totAmount = dao.getTotAmount(patientId, episodeId);
			totDiscountAmount =  dao.getTotDiscAmount(patientId, episodeId);
			NetAmount=dao.getNetAmount(patientId, episodeId);
			if(request.getParameter("receiptNo")!= null && !request.getParameter("receiptNo").equals("")){
			}
			cashList = dao.getCashListForAmt(patientId,episodeId);
			dao.generatePrintForRTCash(patientId,episodeId,billNo, cashList,totAmount,totDiscountAmount,NetAmount,request);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}				
		return mapping.findForward(success);
	}
	}