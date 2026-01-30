package com.cgsl.neura.finance;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.PatientMainMenuVO;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.ExcellCreator;
//import com.cgsl.neura.utility.JCOUtility;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonIOException;


/**
 * Dec 24, 2012
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class InPatientBillingDBAction extends DispatchAction{
	Utility util 									= 	Utility.getInstance();
	InPatientBillingDAO dao							=	new InPatientBillingDAO();
	org.apache.log4j.Logger	log						=	Logger.getLogger(InPatientBillingDBAction.class);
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
			ArrayList payerlist						=	new ArrayList();
			ArrayList payer							=	new ArrayList();
			PatientMainMenuVO pbean					=	new PatientMainMenuVO();
			String patientId		=	"";
			String episodeId		=	"";
			String notesaccount       ="";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pbean.setPatientId(request.getParameter("patientId"));
				patientId							=		request.getParameter("patientId");
				
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				pbean.setEpisodeId(request.getParameter("episodeId"));
				episodeId							=		request.getParameter("episodeId");
			}
			if(pbean.getEpisodeId()!=null && !pbean.getEpisodeId().equals("")){
				String s						=	util.getSingleColumnFromTblWithTwoConditions("episodeType", "EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
				EpisodeDetailsTbl notes = (EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0l);
				
				if(notes!=null){
					 notesaccount = notes.getReasonForVisitOthers();
					
					
				}
				request.setAttribute("reasonnotes",notesaccount);
				if(s!=null){
					EpisodePayerPlanTbl epdPlan	=	util.getActivePayerPlanForPatient(patientId, episodeId);
					if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null){
						request.setAttribute("payerId",epdPlan.getMsCustomerSpTbl().getCustomerSpCode());
					}
					if((s.equalsIgnoreCase("ipd")) || (s.equalsIgnoreCase("dac"))){	
						
						ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList =  dao.getIpdPackageHdrList(episodeId);
						ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
						if(ipPackHdrList!=null && ipPackHdrList.size()>0){
							ipPackSerList			=	util.getTotalIpdPackageService(ipPackHdrList);	
						}
						payerlist					=	dao.fetchPayers(pbean,ipPackSerList);	
						
						if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
							payer					=	dao.Payers(pbean);//sudhakar
						}
						
					}else{					
						request.setAttribute("Message","Patient is not ipd&dac case");	
					}
					if(payerlist.size()!=0 || payer.size()!=0){
						request.setAttribute("payerlistbean",payerlist);
						request.setAttribute("payerbean",payer);
					
						request.setAttribute("Banner","patientpayment");
						Iterator iterator=payerlist.iterator();
						while(iterator.hasNext()){
							PatientMainMenuVO patientbill 	= 	(PatientMainMenuVO)iterator.next();
							if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && epdPlan.getMsCustomerSpTbl().getName1()!=null && !epdPlan.getMsCustomerSpTbl().getName1().equals("")){
								patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
							}else{
								patientbill.setPayerGroupName("");
							}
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
			double totalPayerAmount 				= 	0.00;
			double totalPatientAmount				=	0.00;
			PatientMainMenuVO pbean					=	(PatientMainMenuVO)form;
			String patientId						=	pbean.getPatientId();
			String episodeId						=	pbean.getEpisodeId();
			
			ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(episodeId);
			ArrayList<EpisodeServiceRenderedTbl> ipPackSerList = new ArrayList<EpisodeServiceRenderedTbl>();
			if(ipPackHdrList!=null && ipPackHdrList.size()>0){
				ipPackSerList = util.getTotalIpdPackageService(ipPackHdrList);	
			}
			payerlist = dao.fetchPayers(pbean,ipPackSerList);	
			
			EpisodePayerPlanTbl epdPlan=util.getActivePayerPlanForPatient(patientId, episodeId);
			if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && epdPlan.getMsCustomerSpTbl().getName1() != null) 
			request.setAttribute("currentPayerDesc", epdPlan.getMsCustomerSpTbl().getName1());
			if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				payer =	dao.Payers(pbean);
				if(payer!=null){
					
					Iterator payerItr = payer.iterator();
					while(payerItr.hasNext()){
						PatientMainMenuVO payerMenu = (PatientMainMenuVO) payerItr.next();
						totalPayerAmount = totalPayerAmount + payerMenu.getPayer1() + payerMenu.getPayer2() + payerMenu.getPayer3();
					}
				}
			}
			//setting the payer amount
			pbean.setTotalPayerAmount(totalPayerAmount);
			
			//sandeep
			payerbilllist=dao.selectbillForSelf(pbean);
			request.setAttribute("payerbilllist",payerbilllist);
			Iterator iterator3						=	payerbilllist.iterator();
			while(iterator3.hasNext()){
				PatientMainMenuVO payerbill 		=	(PatientMainMenuVO)iterator3.next();
				request.setAttribute("payerbill1",payerbill);	
			}
			//sandeep
			String pgroup							=	request.getParameter("payerGroupName"); 
				
			session.setAttribute("pgroup",pgroup);
			pbean.setPayerGroupName(pgroup);
		    services								=	dao.getServicesList(pbean,ipPackSerList);		
		    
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
			totalPatientAmount						= 	totalBillAmount-totalPayerAmount;
			pbean.setTotalBillAmount(totalBillAmount); 	
			pbean.setTotalPatientAmount(totalPatientAmount);
			pbean.setPayerGroupName(pgroup);  
			if(pbean.getPayerGroupName().equalsIgnoreCase("Self") || pbean.getPayerGroupName().equalsIgnoreCase("CASH")){	
				pbean.setPaymentType("IPCS");
			}else{
				pbean.setPaymentType("IPCR");
			}
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			int paymentfull					=	dao.checkfullpayment(pbean);
			boolean flag					=	dao.getAuthorizeList(pbean);
			patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
			if(paymentfull==0 && flag){
				//sap
				boolean dischargeFlag		=	false;
				dischargeFlag				=	dao.checkFinancialDischarge(pbean);
				if(dischargeFlag){
					String id				=	"";
					id						=	dao.insertbill(pbean,user,payerbilllist);
					Iterator iterator2		=	financialdischarge.iterator();
					while(iterator2.hasNext()){
						 PatientMainMenuVO financialdischarge1 =	(PatientMainMenuVO)iterator2.next();
						 request.setAttribute("fStatus",financialdischarge1);													
					}
					//added code for updating bill number in PaymentDetailsTbl
					if(id != null && !id.equals("")){
						dao.updateBillNo(patientId, episodeId, id);
					}
					if(ipPackHdrList!=null && ipPackHdrList.size()>0){
						ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", episodeId);
						if (serSubList!=null && serSubList.size()>0){
							pbean.setPayerplanid("0110000006");
							ArrayList printList=dao.generateIPDPackCorporateSummaryBill(ipPackHdrList,pbean,serSubList);
							dao.generateCoPayerSummaryPrintForPackage(pbean,"", printList,request);//patient Contribution summary print for package
						}
						ArrayList printList=dao.generateIPDPackCashBill(ipPackHdrList,ipPackSerList);
						dao.generatePackageSummaryPrintForSelf(patientbill,id, printList,request);
					}else{
						if(payerbilllist.size()>0){//active payer is corporate but did not Apportionment
							ArrayList<PatientMainMenuVO> payerServices = dao.groupWiseServicesSplitForCorporate(payerbilllist);
							dao.generatePrintForPatContribution(patientbill,"", payerServices,request);
						}
						dao.generatePrint(patientbill,id, services,request);
					}
					success = "finalBill";
				}else{
					if(ipPackHdrList!=null && ipPackHdrList.size()>0){
						ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", episodeId);
						if (serSubList!=null && serSubList.size()>0){
							pbean.setPayerplanid("0110000006");
							ArrayList printList=dao.generateIPDPackCorporateSummaryBill(ipPackHdrList,pbean,serSubList);
							dao.generateCoPayerSummaryPrintForPackage(pbean,"", printList,request);//patient Contribution summary print for package
						}
						ArrayList printList=dao.generateIPDPackCashBill(ipPackHdrList,ipPackSerList);
						dao.generatePackageSummaryPrintForSelf(patientbill,"", printList,request);
					}else{
						if(payerbilllist.size()>0){//active payer is corporate but did not Apportionment
							ArrayList<PatientMainMenuVO> payerServices = dao.groupWiseServicesSplitForCorporate(payerbilllist);
							dao.generatePrintForPatContribution(patientbill,"", payerServices,request);
						}
						dao.generatePrint(patientbill,"", services,request);
					}
					request.setAttribute("Message","Please do the financial discharge for this patient to generate final bill");
					success="finalBill";
				}
			}else{
				if(ipPackHdrList!=null && ipPackHdrList.size()>0){
					ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", episodeId);
					if (serSubList!=null && serSubList.size()>0){
						pbean.setPayerplanid("0110000006");
						ArrayList printList=dao.generateIPDPackCorporateSummaryBill(ipPackHdrList,pbean,serSubList);
						dao.generateCoPayerSummaryPrintForPackage(pbean,"", printList,request);//patient Contribution summary print for package
					}
					ArrayList printList=dao.generateIPDPackCashBill(ipPackHdrList,ipPackSerList);
					dao.generatePackageSummaryPrintForSelf(patientbill,"", printList,request);
				}else{
					if(payerbilllist.size()>0){//active payer is corporate but did not Apportionment
						ArrayList<PatientMainMenuVO> payerServices = dao.groupWiseServicesSplitForCorporate(payerbilllist);
						dao.generatePrintForPatContribution(patientbill,"", payerServices,request);
					}
					dao.generatePrint(patientbill,"", services,request);
				}
				
			}
			success								=	"finalBill";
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
		
		String success								=	"success";
		try{
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				String patientId					=	request.getParameter("patientId");
				request.setAttribute("patientId",patientId);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					String episodeId					=	request.getParameter("episodeId");
					request.setAttribute("episodeId",episodeId);
				}
				success								= 	"payRedirect";
			}else{
				request.setAttribute("Message","Please enter patientId for Payment");
				success								=	"success";
			}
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
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	//method for Detail Bill
	public ActionForward displayReceipt(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			ArrayList payerlist						=	new ArrayList(); 
			ArrayList payer							=	new ArrayList(); 
			ArrayList payerlist1					=	new ArrayList();
			PatientMainMenuVO pbean					=	(PatientMainMenuVO)form;
			ArrayList<PatientMainMenuVO> payerbilllist	=	new ArrayList();
			request.setAttribute("beanList",pbean);
			String logoStatus = "";
			String buttonName = "";
			if(request.getParameter("logoStatus")!=null && !request.getParameter("logoStatus").equals("") && request.getParameter("logoStatus").equalsIgnoreCase("withoutLogo")){
				logoStatus = request.getParameter("logoStatus");
			}
			if(request.getParameter("buttonName")!=null && !request.getParameter("buttonName").equals("")){
				buttonName = request.getParameter("buttonName");
				request.setAttribute("buttonName",buttonName);
		  	}
			ArrayList financialdischarge 			= 	dao.financialdischarge(pbean);	
		
			ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(pbean.getEpisodeId());
			ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
			if(ipPackHdrList!=null && ipPackHdrList.size()>0) {
				ipPackSerList=util.getTotalIpdPackageService(ipPackHdrList);	
			}
			payerlist1 								= 	dao.fetchPayers(pbean,ipPackSerList);	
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
					payerlist						=	dao.serviceDetails(temp[0],temp[1],temp[2],pbean,ipPackSerList);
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
			
			if(ipPackHdrList!=null && ipPackHdrList.size()>0){
				if (epdPlan!=null && payerbilllist.size()>0 && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
					pbean.setPayerplanid("0110000006");
					
					if(epdPlan.getCreditLimit()!=null){
						patientbill.setPayerApprovalAmount(epdPlan.getCreditLimit());
					}
					patientbill.setReceiptNo(pbean.getReceiptNo());
					dao.generatePackageDetailedPrintForCoPayer(patientbill,request);
					dao.generatePackageDetailedPrintForPayerSubmission(patientbill,ipPackSerList,ipPackHdrList,request);//corporate submission bill
				}else{
					patientbill.setReceiptNo(pbean.getReceiptNo());
					dao.generatePrintForPackageCash(patientbill,ipPackSerList,ipPackHdrList, request);
				}
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode().equalsIgnoreCase("CGHS")){
					dao.generatePackagePharmacyPrintForPayerSubmission(patientbill,ipPackSerList,request);
				}
				
			}else if (epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				if(epdPlan.getCreditLimit()!=null){
					patientbill.setPayerApprovalAmount(epdPlan.getCreditLimit());
				}
				patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
				dao.generateDetailedPrintForCoPayer(patientbill,request,logoStatus);
				dao.generateDetailedPrintForPayerSubmission(patientbill,request,logoStatus);//corporate submission bill 
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode().equalsIgnoreCase("CGHS")){
					dao.generatePharmacyPrintForPayerSubmission(patientbill,request,logoStatus);
				}
			}else{
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null){
					patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
				}
				String detailedPdfPrint =dao.generatePrintForCash(patientbill,request,logoStatus,pbean.getPatientId(), pbean.getEpisodeId());
				request.setAttribute("detailedPdfPrint",detailedPdfPrint);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("finalReciept");
	}
	
	//pharmacy method
	
	//method for Detail Bill
		public ActionForward pharmacyBill(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			Session session=null;
			try{
				ArrayList payerlist1					=	new ArrayList();
				PatientMainMenuVO pbean					=	(PatientMainMenuVO)form;
				request.setAttribute("beanList",pbean);
				String logoStatus = "";
				String buttonName = "";
				String episodeId ="";
				StringBuffer qry = new StringBuffer();
				 session  	=	HibernateUtil.getSessionFactory().openSession();
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
				}
				if(request.getParameter("logoStatus")!=null && !request.getParameter("logoStatus").equals("") && request.getParameter("logoStatus").equalsIgnoreCase("withoutLogo")){
					logoStatus = request.getParameter("logoStatus");
				}
				if(request.getParameter("buttonName")!=null && !request.getParameter("buttonName").equals("")){
					buttonName = request.getParameter("buttonName");
					request.setAttribute("buttonName",buttonName);
			  	}
				
				ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(pbean.getEpisodeId());
				ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
				if(ipPackHdrList!=null && ipPackHdrList.size()>0) {
					ipPackSerList=util.getTotalIpdPackageService(ipPackHdrList);	
				}
				payerlist1 								= 	dao.fetchPayers(pbean,ipPackSerList);	
				
				String pgroup							=	request.getParameter("payerGroupName"); 
				
				Iterator iterator						=	payerlist1.iterator();
				PatientMainMenuVO patientbill 			=	null;
				while(iterator.hasNext()){
					patientbill 		= 	(PatientMainMenuVO)iterator.next();
					patientbill.setPayerGroupName(pgroup);
					request.setAttribute("FormBean", patientbill);	//Having PatientDetails
				}
				 qry = new StringBuffer("select episode_id from financial_discharge_tbl where episode_id = '"+episodeId+"'");
				String  al =  (String) session.createSQLQuery(qry.toString()).uniqueResult();
				if(al!=null && !al.equals("")){
					 qry = new StringBuffer("select episode_id from episode_payer_plan_tbl eppt,ms_customer_sp_tbl mcst,ms_cust_acct_grp_sp_tbl mcagt where mcst.customer_sp_code = eppt.customer_sp_code and mcagt.cust_acct_grp_sp_code = mcst.cust_acct_grp_sp_code and mcst.cust_acct_grp_sp_code in('Z010','Z004') and eppt.episode_id = '"+episodeId+"' and eppt.active_payer = 1");
					 String al1 = (String) session.createSQLQuery(qry.toString()).uniqueResult();
					 if(al1!=null && !al1.equals("")){
						 qry = new StringBuffer("select episode_id from ipd_package_hdr_patient_tbl where episode_id='"+episodeId+"' ");
						 String al112 = (String) session.createSQLQuery(qry.toString()).uniqueResult();
						 if(al112==null || al112.equals("")){
							 ArrayList  list	=null;
							 Query query = session.createSQLQuery("select * from table(fun_pharmacy_req_ret_rpt('"+episodeId+"')) as tab(v_mat_id,v_mat_desc,v_issue_date,v_request_qty,v_ser_price,v_tot_amount);");
								list=	(ArrayList)query.list();
							 if(list!=null && !list.equals("") && list.size()>2){
								 dao.generatePrintForPharmacy(patientbill,request,logoStatus); 
							 }else{
								 request.setAttribute("status","No pharmacy items ordered"); 
							 }
							
						 }else{
							 qry = new StringBuffer("select episode_id from ipd_package_hdr_patient_tbl where episode_id='"+episodeId+"' and cancel_package_flag='0' ");
							 List al1122 = (List) session.createSQLQuery(qry.toString()).list();
							 if(al1122.equals("") || al1122==null || al1122.size()==0){
								 ArrayList  list1	=null;
								 Query query = session.createSQLQuery("select * from table(fun_pharmacy_req_ret_rpt('"+episodeId+"')) as tab(v_mat_id,v_mat_desc,v_issue_date,v_request_qty,v_ser_price,v_tot_amount);");
									list1=	(ArrayList)query.list();
									if(list1!=null && !list1.equals("") && list1.size()>2){
										dao.generatePrintForPharmacy(patientbill,request,logoStatus);
									}else{
										 request.setAttribute("status","No pharmacy items orderded"); 
									}
							 }else{
								 request.setAttribute("status","Patient has an active package"); 
							 }
							 
						 }
						
					 }else{
						 request.setAttribute("status","Patient should be either CASH or Payer"); 
					 }
				}
				else{
					  request.setAttribute("statusFDNotDone","Financial Discharge not done");
				}
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}finally {
				   if(session.isOpen()){
					   session.close();
				   }
				}
			return mapping.findForward("success");
		}
	
	//added method for breakUpBill
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward creditBreakUpBill(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		
		String patientId	 	=	"";
		String episodeId	 	=	"";
		String billNo		 	=	"";
		Double depositAmount 	= 	0.00;
		ArrayList payerlist						=	new ArrayList(); 
		ArrayList payer							=	new ArrayList(); 
		ArrayList payerlist1					=	new ArrayList();
		
		ArrayList breakUpList2 	= new ArrayList();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{
			
			PatientMainMenuVO pbean					=	(PatientMainMenuVO)form;
			if(request.getParameter("patientId")!= null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
			}
			try 
			{				
				session.beginTransaction();	
				depositAmount								=	(Double)session.createQuery("select sp.availableAmount from SplDepHeaderTbl sp where sp.patientDetailsTbl.patientId ='"+patientId+"'").uniqueResult();
				session.getTransaction().commit();
			} catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){
					session.close();
				}
			}
			
			if(request.getParameter("episodeId")!= null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
			}
			if(request.getParameter("receiptNo")!= null && !request.getParameter("receiptNo").equals("")){
				billNo = request.getParameter("receiptNo");
			}
			request.setAttribute("beanList",pbean);
			ArrayList financialdischarge 			= 	dao.financialdischarge(pbean);	
			
			ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(pbean.getEpisodeId());
			ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
			if(ipPackHdrList!=null && ipPackHdrList.size()>0) {
				ipPackSerList=util.getTotalIpdPackageService(ipPackHdrList);	
			}
			payerlist1 								= 	dao.fetchPayers(pbean,ipPackSerList);	
			EpisodePayerPlanTbl epdPlan=util.getActivePayerPlanForPatient(pbean.getPatientId(), pbean.getEpisodeId());
			if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				payer								=	dao.Payers(pbean);
			}
			String pgroup							=	request.getParameter("payerGroupName"); 
			if(request.getParameterValues("accomodationCharges")!=null){		
				
				String s[]							=	request.getParameterValues("accomodationCharges");
				int m								=	s.length;
				request.setAttribute("checklength",new Integer(m));
				
				pbean.setPayerGroupName(pgroup);
				for(int i=0;i<s.length;i++){					
					String a=s[i];
					
					String temp[]					=	a.split(",");							
					payerlist						=	dao.serviceDetails(temp[0],temp[1],temp[2],pbean,ipPackSerList);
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
			
			breakUpList2 = dao.getBreakUpListDetail(patientId, episodeId);
			//for pdf print
			dao.generateDischargeCumBreakUpBill(pbean,patientId, episodeId, billNo,breakUpList2,depositAmount,request);
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
		return mapping.findForward("finalReciept");
	}
	
	//added method for cash BreakUp
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	
	public ActionForward cashBreakUp(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		
		
		String patientId	 	=	"";
		String episodeId	 	=	"";
		String billNo		 	=	"";
		Double depositAmount 	= 	0.00;
		ArrayList payerlist						=	new ArrayList(); 
		ArrayList payer							=	new ArrayList(); 
		ArrayList payerlist1					=	new ArrayList();
		
		ArrayList breakUpList 	= new ArrayList();
		try{
			
			PatientMainMenuVO pbean					=	(PatientMainMenuVO)form;
			if(request.getParameter("patientId")!= null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!= null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
			}
			if(request.getParameter("receiptNo")!= null && !request.getParameter("receiptNo").equals("")){
				billNo = request.getParameter("receiptNo");
			}
			
			request.setAttribute("beanList",pbean);
			
			ArrayList financialdischarge 			= 	dao.financialdischarge(pbean);	
			
			ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(pbean.getEpisodeId());
			ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
			if(ipPackHdrList!=null && ipPackHdrList.size()>0) {
				ipPackSerList=util.getTotalIpdPackageService(ipPackHdrList);	
			}
			payerlist1 								= 	dao.fetchPayers(pbean,ipPackSerList);	
			EpisodePayerPlanTbl epdPlan=util.getActivePayerPlanForPatient(pbean.getPatientId(), pbean.getEpisodeId());
			if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				payer								=	dao.Payers(pbean);
			}
			
			String pgroup							=	request.getParameter("payerGroupName"); 
			if(request.getParameterValues("accomodationCharges")!=null){		
				
				String s[]							=	request.getParameterValues("accomodationCharges");
				int m								=	s.length;
				request.setAttribute("checklength",new Integer(m));
				
				pbean.setPayerGroupName(pgroup);
				for(int i=0;i<s.length;i++){					
					String a=s[i];
					
					String temp[]					=	a.split(",");							
					payerlist						=	dao.serviceDetails(temp[0],temp[1],temp[2],pbean,ipPackSerList);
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
			
			breakUpList = dao.getBreakUpList(patientId, episodeId);
			dao.generateCashBreakUpBill(pbean,patientId, episodeId, billNo,breakUpList,depositAmount,request);
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			
		}
		return mapping.findForward("finalReciept");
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
			
			ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(pbean.getEpisodeId());
			ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
			if(ipPackHdrList!=null){
				ipPackSerList						=	util.getTotalIpdPackageService(ipPackHdrList);	
			}
			payerlist								=	dao.fetchPayers(pbean,ipPackSerList);	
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
				if(ipPackHdrList!=null){
					ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", pbean.getEpisodeId());
					ArrayList printList				=	dao.generateIPDPackCorporateSummaryBill(ipPackHdrList,pbean,serSubList);
					dao.generatePayerSummaryPrintForPackage(pbean,"", printList,request);
					dao.generatePackageDetailedPrintForPayer(patientbill,request);
				}else{
					ArrayList<PatientMainMenuVO> payerServices = dao.groupWiseServicesSplitForCorporate(payerbilllist);
					dao.generatePrintForPayerContribution(patientbill,"", payerServices,request);
					dao.generateDetailedPrintForPayer(patientbill,request);
				}
			}
			return mapping.findForward("payerBill");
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
					Object[] med	=	dao.getMedicalDischargeDetails(pay);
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
					if(med!=null){
						vo.setDischargeDate(sdf.format((Date)med[0]));
						vo.setDischargeTime(sdf.format((Date)med[1]));
						vo.setDischargeBy(med[2].toString());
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
					request.setAttribute("Message","Please enter IPD Bill Number");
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
				SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
				SimpleDateFormat sdfAD	=	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat hsdf   =   new SimpleDateFormat("HH:mm");
				vo=new PatientMainMenuVO();
				
				ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(pay.getEpisodeDetailsTbl().getEpisodeId());
				ArrayList<EpisodeServiceRenderedTbl> ipPackSerList	=	new ArrayList<EpisodeServiceRenderedTbl>();
				if(ipPackHdrList!=null && ipPackHdrList.size()>0){
					ipPackSerList	=	util.getTotalIpdPackageService(ipPackHdrList);	
				}
				Object[] med		=	dao.getMedicalDischargeDetails(pay);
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
				if(med!=null){
					if(med[1]!=null){
						vo.setMedicalDischargeDate(sdf2.format((Date)med[1]));
					}
				}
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
				services	=	dao.getServicesList(pbean,ipPackSerList);	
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
				
				if(ipPackHdrList!=null && ipPackHdrList.size()>0){
					ArrayList<PatientPaymentApportionmentTbl> serSubList=util.tableDetails("PatientPaymentApportionmentTbl", "episodeDetailsTbl.episodeId", pay.getEpisodeDetailsTbl().getEpisodeId());
					if (serSubList!=null && serSubList.size()>0){
						pbean.setPayerplanid("0110000006");
						pbean.setAmtReceived(pay.getAmountReceived());
						pbean.setTotalBillAmount(pay.getTotalBillAmount());
						pbean.setLessRefund(vo.getLessRefund());
						vo.setPayerplanid("0110000006");
						vo.setAmtReceived(pay.getAmountReceived());
						vo.setTotalBillAmount(pay.getTotalBillAmount());
						vo.setLessRefund(vo.getLessRefund());
						
						ArrayList printList=dao.generateIPDPackCorporateSummaryBill(ipPackHdrList,pbean,serSubList);
						dao.generateCoPayerSummaryPrintForPackage(vo,vo.getReceiptNo(), printList,request);//patient Contribution summary print for package
					}
					ArrayList printList=dao.generateIPDPackCashBill(ipPackHdrList,ipPackSerList);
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
		return mapping.findForward("finalBill");
	}
	
	//added for Detailed Receipt print in excell format by venky
	
	public ActionForward displayReceiptInExcell(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		PatientMainMenuVO patientbill 			=	null;
		String logoStatus = "";		
		ArrayList payer							= null;
		try{			
			ArrayList payerlist						=	new ArrayList(); 
		//	ArrayList payer							=	new ArrayList(); 
			payer									=	new ArrayList();
			ArrayList payerlist1					=	new ArrayList();
			PatientMainMenuVO pbean					=	(PatientMainMenuVO)form;
			ArrayList<PatientMainMenuVO> payerbilllist	=	new ArrayList();
			request.setAttribute("beanList",pbean);
			if(request.getParameter("logoStatus")!=null && !request.getParameter("logoStatus").equals("") && request.getParameter("logoStatus").equalsIgnoreCase("withoutLogo")){
				logoStatus = request.getParameter("logoStatus");
			}
			ArrayList financialdischarge 			= 	dao.financialdischarge(pbean);	
			
			ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(pbean.getEpisodeId());
			ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=	new ArrayList<EpisodeServiceRenderedTbl>();
			if(ipPackHdrList!=null && ipPackHdrList.size()>0) {
				ipPackSerList = util.getTotalIpdPackageService(ipPackHdrList);	
			}
			payerlist1 								= 	dao.fetchPayers(pbean,ipPackSerList);	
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
					payerlist						=	dao.serviceDetails(temp[0],temp[1],temp[2],pbean,ipPackSerList);
					request.setAttribute("PayerList"+i,payerlist);	//having services by group				
					request.setAttribute("list",payerlist);
				}
			}
			request.setAttribute("payerlistbean",payerlist1);
			request.setAttribute("payerbean",payer);
			request.setAttribute("financialdischarge",financialdischarge);					
			Iterator iterator						=	payerlist1.iterator();
			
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
			
			if(ipPackHdrList!=null && ipPackHdrList.size()>0){
				if (epdPlan!=null && payerbilllist.size()>0 && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
					pbean.setPayerplanid("0110000006");
					
					if(epdPlan.getCreditLimit()!=null){
						patientbill.setPayerApprovalAmount(epdPlan.getCreditLimit());
					}
					patientbill.setReceiptNo(pbean.getReceiptNo());
					dao.generatePackageDetailedPrintForCoPayer(patientbill,request);
					dao.generatePackageDetailedPrintForPayerSubmission(patientbill,ipPackSerList,ipPackHdrList,request);//corporate submission bill
				}else{
					patientbill.setReceiptNo(pbean.getReceiptNo());
					dao.generatePrintForPackageCash(patientbill,ipPackSerList,ipPackHdrList, request);
				}
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode().equalsIgnoreCase("CGHS")){
					dao.generatePackagePharmacyPrintForPayerSubmission(patientbill,ipPackSerList,request);
				}
				
			}else if (epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && !epdPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				if(epdPlan.getCreditLimit()!=null){
					patientbill.setPayerApprovalAmount(epdPlan.getCreditLimit());
				}
				patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
				dao.generateDetailedPrintForCoPayer(patientbill,request,"");
				dao.generateDetailedPrintForPayerSubmission(patientbill,request,logoStatus);//corporate submission bill 
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode()!=null && epdPlan.getMsCustomerSpTbl().getPayerCode().equalsIgnoreCase("CGHS")){
					dao.generatePharmacyPrintForPayerSubmission(patientbill,request,"");
				}
			}else{
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null){
					patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		ExcellCreator creteExcell=new ExcellCreator();
		Workbook wb= null;
		if(payer!=null && payer.size()>0){
			wb=creteExcell.generatePrintForPayerInExcell(patientbill, request);
		}else {
			wb=creteExcell.generatePrintForCashInExcell(patientbill, request);
		}
		//Workbook wb=creteExcell.generatePrintForCashInExcell(patientbill, request);
		response.setHeader("Content-Disposition", "attachment; filename=BillDetails.xls");
		ServletOutputStream out = response.getOutputStream();
		wb.write(out);
		return mapping.findForward("finalbill");
	}
	
	/**
	 * @author Sandeep
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward checkIsFullApportionmentDone(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		boolean flag = false;
		try{
			if(request.getParameter("patientId")!=null && request.getParameter("episodeId")!=null && !request.getParameter("patientId").equals("") && !request.getParameter("episodeId").equals("")){
				flag = dao.checkIsFullApportionmentDone(request.getParameter("patientId"),request.getParameter("episodeId"));
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(flag){
				response.getWriter().print("DONE");
			}else{
				response.getWriter().print("NOTDONE");
			}
			if(!response.isCommitted()) {
				return mapping.findForward("finalBill");
			} else {
				return null;
			}
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("finalBill");
		}
	}
	public ActionForward dispalyTotalBill(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String patientId =	"";
			String episodeId =	"";
			PatientMainMenuVO vo = new PatientMainMenuVO();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
				vo.setPatientId(patientId);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				vo.setEpisodeId(episodeId);
			}
			if(request.getParameter("billDetailsOnlyFlag")!=null && !request.getParameter("billDetailsOnlyFlag").equals("") && request.getParameter("billDetailsOnlyFlag").equals("1")){
				vo.setIsOnlyBillDetails((byte)1);
			}
			ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(episodeId);
			if(ipPackHdrList!=null && ipPackHdrList.size()>0) {
				EpisodePayerPlanTbl epdPlan = util.getActivePayerPlanForPatient(patientId,episodeId);
				ArrayList<EpisodeServiceRenderedTbl> ipPackSerList = util.getTotalIpdPackageService(ipPackHdrList);	
				ArrayList payerlist = dao.fetchPayers(vo,ipPackSerList);	
				PatientMainMenuVO patientbill =	null;
				Iterator iterator =	payerlist.iterator();
				while(iterator.hasNext()){
					patientbill 		= 	(PatientMainMenuVO)iterator.next();//Existing method, So i dont want to distrub and using that method only
				}
				if(epdPlan!=null && epdPlan.getMsCustomerSpTbl()!=null){
					patientbill.setPayerGroupName(epdPlan.getMsCustomerSpTbl().getName1());
				}
				if(epdPlan.getCreditLimit()!=null){
					patientbill.setPayerApprovalAmount(epdPlan.getCreditLimit());
				}
				dao.generatePackageDetailedPrintForPayerSubmission(patientbill,ipPackSerList,ipPackHdrList,request);
			}else{
				dao.generateSelfAndPayerBillInSinglePrint(vo,request,patientId,episodeId);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("Message","Failed to generate bill");
		}	
		return mapping.findForward("success");
	}
}