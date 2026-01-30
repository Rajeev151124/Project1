package com.cgsl.neura.finance;	
import java.awt.Color;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.AuthorizeHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterPatientcategoryTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.MultiModeVO;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.SplDepHeaderTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.clinical.LabRadiologyXmlCreator;
import com.cgsl.neura.utility.Utility;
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
 * @author RAMAKRISHNA REDDY
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","deprecation","static-access"})
public class RtPaymentDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(RtPaymentDBAction.class);
	Utility util									=	Utility.getInstance();
	RtPaymentDAO dao									=	new RtPaymentDAO();
	LabRadiologyXmlCreator xmlDao					=	new LabRadiologyXmlCreator();
	SimpleDateFormat sdf 	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfP 	=	new SimpleDateFormat("dd/MM/yyyy");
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
			
			ArrayList list								=	new ArrayList();
			ArrayList list1								=	new ArrayList();
			PaymentDetailsTbl pbean						=	(PaymentDetailsTbl)form;			
			PatientDetailsTbl pat						=	null;
			EpisodeDetailsTbl epi						=	null;
			String episodeId	= "";
			String patientId	= "";
			Double totalServicesDiscAmount;
			Double totalPayAmountByEpisodeServices;
			Double totalOrderedAmount=0.00;
			Double totalBillAmount;
			Boolean appStatus;
			ArrayList<Integer> 		renderIdList		=	 new ArrayList<Integer>();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
				pat						=	  new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
				patientId	=		request.getParameter("patientId");
				pbean.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
				episodeId	=		(request.getParameter("episodeId"));
				epi						=	 new EpisodeDetailsTbl();
				epi.setEpisodeId(request.getParameter("episodeId"));
				pbean.setEpisodeDetailsTbl(epi);
				
			}
			//for patient type: either cash or credit
			String patinetType = dao.getPatientType(patientId,episodeId);
			request.setAttribute("patientType", patinetType);
			
			//is patient apportionment done
			appStatus = dao.isApportionmentDone(patientId, episodeId);
			String status= appStatus.toString(); 
			request.setAttribute("appStatus", status);
			
			RtdPackageHdrPatientTbl rtPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", pbean.getEpisodeDetailsTbl().getEpisodeId(), "cancelPackageFlag","0");
			
			ArrayList rtPackSerList			=		new ArrayList();
			if(rtPack!=null){
				rtPackSerList				=		util.getTotalRtdPackageService(rtPack);	
				list						=		dao.getDetailsOfPaymentForSelf(rtPackSerList,pbean);
			}else{
				list								   = 	dao.selectFromDb(pbean);
			}
			totalOrderedAmount = dao.getTotalOrderedAmount(patientId,episodeId);
			if(totalOrderedAmount!=null){
				request.setAttribute("totalOrderedAmount",totalOrderedAmount);
			}
			else{
				totalOrderedAmount=0.0;
			}
			if(list.size()	!=	0){
				Iterator iterator							=	list.iterator();
				PaymentDetailsTbl outpatientbean1  = null;
				while(iterator.hasNext()){
					outpatientbean1 		= 	(PaymentDetailsTbl)iterator.next();
					renderIdList.add(outpatientbean1.getRenderId());
				}
				outpatientbean1.setRenderedList(renderIdList);
				request.setAttribute("FormBean", outpatientbean1);
				if(outpatientbean1 != null && outpatientbean1.getEpisodeDetailsTbl() != null && !"rtd,ipd,dac".contains(outpatientbean1.getEpisodeType())) {
					list1								   =	dao.materialGroupAmount(pbean);//
					if(list1.size()	!=	0){
						request.setAttribute("totalAmount",list1);
					}
					totalServicesDiscAmount = dao.getTotalDiscountAmountByEpisodeServices(patientId,episodeId);
					if(totalServicesDiscAmount!=null){
						request.setAttribute("totalDiscAmount",totalServicesDiscAmount);
					}
					else{
						totalServicesDiscAmount=0.0;
					}
					
					totalPayAmountByEpisodeServices = dao.getTotalPayAmountByEpisodeServices(patientId,episodeId);
					if(totalPayAmountByEpisodeServices!=null){
						request.setAttribute("totalPayAmountByEpisodeServices",totalPayAmountByEpisodeServices);
					}
					else{
						totalPayAmountByEpisodeServices=0.0;
					}
					if(totalPayAmountByEpisodeServices>totalServicesDiscAmount){
						
						totalBillAmount= totalPayAmountByEpisodeServices-totalServicesDiscAmount;
						request.setAttribute("totalBillAmount",totalBillAmount);
					}
					
				}
				request.setAttribute("list",list);
			}else{
				request.setAttribute("status","There is No Record With This Search Criteria");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("sucess");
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
		
		request.setAttribute("list",null);
		return mapping.findForward("sucess");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return PaymentDetailsTbl object
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward authorizeSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList	list		=	new ArrayList();
				ArrayList	list1		=	new ArrayList();
				PaymentDetailsTbl bean	=	(PaymentDetailsTbl)form;
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi	=	new EpisodeDetailsTbl();
				String patientId		=	"";
				String episodeId		=	"";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId		=	request.getParameter("patientId");
					pat.setPatientId(patientId);
					bean.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId		=	request.getParameter("episodeId");
					epi.setEpisodeId(episodeId);
					bean.setEpisodeDetailsTbl(epi);
				}
				list				= 	dao.selectAuthorizeListFromDb(bean);
				
				if(list.size()>0){
					list1		=	dao.invoiceGroupAmount(patientId,episodeId);
					request.setAttribute("invoiceList", list1);
					request.setAttribute("list",list);
				}else{
					request.setAttribute("status","There is No Record With This Search Criteria");
				}
				Iterator iterator							=	list.iterator();
				while(iterator.hasNext()){
					PaymentDetailsTbl outpatientbean1 		= 	(PaymentDetailsTbl)iterator.next();
					request.setAttribute("FormBean", outpatientbean1);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("sucess");
	}
	// ramakrishna
		public ActionForward AuthorizeSearchNew(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			try{
				TokenProcessor tp		=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
					AuthorizeHeaderTbl bean	=	new AuthorizeHeaderTbl();
					PatientDetailsTbl pat	=	new PatientDetailsTbl();
					EpisodeDetailsTbl epi	=	new EpisodeDetailsTbl();
					String patientId		=	"";
					String episodeId		=	"";
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patientId		=	request.getParameter("patientId");
						pat.setPatientId(patientId);
						bean.setPatientDetailsTbl(pat);
					}
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						episodeId		=	request.getParameter("episodeId");
						epi.setEpisodeId(episodeId);
						bean.setEpisodeDetailsTbl(epi);
					}
					bean			= 	dao.selectAuthorizeListForopNew(patientId,episodeId);
					if(bean!=null){
						request.setAttribute("FormBean", bean);
					}else{
						request.setAttribute("status","There is No Record With This Search Criteria");
					}
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("sucess");
		}
	
	
	public ActionForward rtAuthorizeSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PaymentDetailsTbl bean	=	new PaymentDetailsTbl();
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
					bean			= 	dao.selectAuthorizeListForRt(request.getParameter("episodeId"));
					if(bean!=null){
						request.setAttribute("FormBean", bean);
					}else{
						request.setAttribute("status","There is No Record With This Search Criteria");
					}
				}else{
					request.setAttribute("status","Please select patient id");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("sucess");
	}
	
	
	public ActionForward rtAuthorizedAmountPay(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		StringBuffer patRecIdList = null;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList		  list			=	new ArrayList();	
				PaymentDetailsTbl bean			=	(PaymentDetailsTbl)form;
				PatientDetailsTbl pat			=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi			=	new EpisodeDetailsTbl();
				MasterPatientcategoryTbl patCategory	=	new MasterPatientcategoryTbl();
				String patientId			=	"";
				String episodeId			=	"";
				Double payingAmt			=	0.0;
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
					patientId			=	request.getParameter("patientId");
					pat.setPatientId(patientId);
					bean.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
					episodeId			=	request.getParameter("episodeId");
					epi.setEpisodeId(episodeId);
					bean.setEpisodeDetailsTbl(epi);
				}
				String patientname			=	request.getParameter("patientName");	
				bean.setPatientName(patientname);
				list					= 	dao.selectAuthorizeListFromDb(bean);
				
				if(request.getParameter("payingAmount")!=null && !request.getParameter("payingAmount").equals("")) {
					payingAmt			=	Double.parseDouble(request.getParameter("payingAmount"));
				}
				String RtBillNo				=	dao.getRtBillNo(patientId,episodeId);
				PatientPaymentHeaderTbl phbean = new PatientPaymentHeaderTbl();
				phbean.setBillNo(RtBillNo);
				bean.setPatientPaymentHeaderTbl(phbean);
				Integer patCategoryId		=	dao.getPatientCategory(patientId);
				patCategory.setPatientCategoryId(patCategoryId);
				long serverTime				=	System.currentTimeMillis();
				Date resultDate				=	new	Date(serverTime);
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				String userBy			=	"";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				ArrayList	payModeList		=	new		ArrayList();
				Integer payModeTblLength	=	0;
				if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
					payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
				}

				String invoiceNumber	=	"";
				String episodeType="";
				Double payamount		=	0.00;
				Iterator it					=	list.iterator();
				while(it.hasNext()) {
					PaymentDetailsTbl	pay	=	(PaymentDetailsTbl)it.next();
					invoiceNumber=pay.getInvoiceSpNo();
					episodeType  =pay.getEpisodeType();
				}
				
				for(int i=2; i<=payModeTblLength;i++){
					MultiModeVO			vo	=	new MultiModeVO();
					if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
						if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001")){//cash
							vo.setPaymentId(Integer.parseInt(request.getParameter("paymentMode"+i)));
							vo.setAmount(Double.parseDouble(request.getParameter("amt"+i)));
							int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
							vo.setGlAccount(patPayGlAccCode);
							
						}else{
							vo.setPaymentId(Integer.parseInt(request.getParameter("paymentMode"+i)));
							vo.setAmount(Double.parseDouble(request.getParameter("amt"+i)));
							int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
							vo.setGlAccount(patPayGlAccCode);
							vo.setCardHolderName(request.getParameter("holderName"+i));
							vo.setCardNo(request.getParameter("cardNumber"+i));
							vo.setBankId(request.getParameter("bank"+i));
							vo.setCardType(request.getParameter("cardType"+i));
							vo.setBatchNo(request.getParameter("batchNo"+i));
							vo.setApprovalNo(request.getParameter("approvalNo"+i));
							MasterBankTbl bank1	= new MasterBankTbl();
							bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
						}
					}
					payModeList.add(vo);
				}
				
				String temp="";
				ArrayList	serviceList	=	new ArrayList();		
				payamount			=	Double.parseDouble(request.getParameter("payingAmount"));
				bean.setTotalAmount(payamount);
				bean.setFullPayment((byte)1);
				bean.setEpisodeType(episodeType);
				bean.setPaymentType("RTRC");//
				Iterator it1					=	list.iterator();
				while(it1.hasNext()){
					PaymentDetailsTbl	pay	=	(PaymentDetailsTbl)it1.next();
					if(invoiceNumber.equalsIgnoreCase(pay.getInvoiceSpNo())){
						
						serviceList.add(pay);
					}
				}
				ArrayList	multiModeList	=	new		ArrayList();
				ArrayList	dzList			=	new		ArrayList();
				Double 		amt				=	payamount;
				
				for(int i=0;i<payModeList.size() && amt>0;i++){
					MultiModeVO		multiBean				=	new MultiModeVO();
					multiBean								=	(MultiModeVO)payModeList.get(i);
					MultiModePaymentDetailsTbl	multiModePay	=	new MultiModePaymentDetailsTbl();
					MasterPaymentModeTbl		payMode			=	new MasterPaymentModeTbl();
					PaymentInvoiceVO			paymentVO1		=	new PaymentInvoiceVO();
					paymentVO1.setPatientId(patientId);
					paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
					paymentVO1.setGenerateDate(resultDate);
					paymentVO1.setPayingAmount(payamount);
					paymentVO1.setDisAmount(0.0);//discount is zero in dz
					paymentVO1.setDisByService(0.0);
					paymentVO1.setPatientCategoryCode(patCategoryId);
					paymentVO1.setEpisodeId(episodeId);
					paymentVO1.setUserName(userBy);
					
					Double temp1	=	0.00;
					Double amount	=	0.00;
					if(multiBean.getAmount() > 0){
						
						if(amt	>=	multiBean.getAmount()){
							amt		=	amt		-	multiBean.getAmount();
							temp1	=	0.00;
							amount	=	multiBean.getAmount();	
							paymentVO1.setAmountByPayMode(multiBean.getAmount());
							
							multiBean.setAmount(temp1);
						}else{
							temp1			=	multiBean.getAmount()	-	amt;
							paymentVO1.setAmountByPayMode(amt);
							amount	=	amt;
							
							multiBean.setAmount(temp1);
							amt	=	0.00;
						}
						
						if(multiBean.getPaymentId() != 1001){
							
							multiModePay.setCardHolderName(multiBean.getCardHolderName());
							multiModePay.setCardNo(multiBean.getCardNo());
							multiModePay.setCardType(multiBean.getCardType());
							multiModePay.setBatchNo(multiBean.getBatchNo());
							multiModePay.setApprovalNo(multiBean.getApprovalNo());
							MasterBankTbl bank1	= new MasterBankTbl();
							bank1.setBankId(Integer.parseInt(multiBean.getBankId()));
							multiModePay.setMasterBankTbl(bank1);
						}
						multiModePay.setAmount(amount);
						multiModePay.setGeneratedBy(genBy);
						multiModePay.setGeneratedDate(resultDate);
						payMode.setPaymentModeId(multiBean.getPaymentId());
						multiModePay.setMasterPaymentModeTbl(payMode);
						paymentVO1.setGlAccount(multiBean.getGlAccount());
						multiModeList.add(multiModePay);
						dzList.add(paymentVO1);
					}
					
				}
				
				String id	="";
				id							=	dao.RtinsertIntoDb(bean,user);
				if(id!=null && !id.equals("")){
					ArrayList serviceRenList 			= 	dao.selectEpisodeRenderForInvoice(patientId,episodeId,invoiceNumber);
					Iterator serList 					= 	serviceRenList.iterator();
					int i =1;
					String authRefNo=""; 
					while(serList.hasNext()){
						EpisodeServiceRenderedTbl esrt =	(EpisodeServiceRenderedTbl)serList.next();
						PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
						payHead.setBillNo(id);
					
						i++;
						esrt.setPaymentFlag((byte)1);
						esrt.setAuthorizeFlag((byte)0);
						esrt.setPaymentDzRefNo(id+"DZ");
						esrt.setInvoiceSpNo(invoiceNumber);
						authRefNo=esrt.getPaymentDrRefNo();
						util.update(esrt);
					}
					PaymentDetailsTbl ppBean = new PaymentDetailsTbl();
					ppBean	=	bean;
					ppBean.setReceiptNo(id);
					ppBean.setPaymentRefNo(authRefNo);
					ppBean.setPaymentDzRefNo(id+"DZ");
					request.setAttribute("form",ppBean);
					if(multiModeList.size()>0){
						MultiModePaymentDetailsTbl	modeBean	=	new MultiModePaymentDetailsTbl();
						Iterator multiModeIt	=	multiModeList.iterator();
						while(multiModeIt.hasNext()){
							modeBean	=	(MultiModePaymentDetailsTbl)multiModeIt.next();
							modeBean.setPaymentDetailsTbl(bean);
							util.save(modeBean);
						}
					}
					dao.updateDisountTbl(bean);
					
					temp	=	dao.printOutPatientReceiptAuthorize(ppBean,serviceList,null,0.0,request,invoiceNumber);
					dao.updateAmountAndInvoice(patientId, episodeId,payingAmt);
					if(dzList.size()>0){
						for(int j=0;j<dzList.size();j++){
							PaymentInvoiceVO	vo=(PaymentInvoiceVO)dzList.get(j);
							vo.setUniqueId(id+"DZ");
							dzList.remove(j);
							dzList.add(j, vo);
						}	
					}
				}else{
					request.setAttribute("status","Payment Failed");
					
					return mapping.findForward("sucess");
				}
				
				request.setAttribute("status","Payment Done Successfully");
				if(temp !=null && !temp.equals("") ){
					patRecIdList 	= new StringBuffer();
					patRecIdList	=	patRecIdList.append(temp);
				}	
				
				if(patRecIdList !=null && !patRecIdList.equals("")){
					request.setAttribute("patRecIdList", patRecIdList.toString());
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("sucess");
	}
	
		public void printRtPatientAdvanceReceipt(PaymentDetailsTbl bean	, HttpServletRequest request){
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String	patientId	=	"";
			String	episodeId	=	"";
			String	receiptId	=	"";
			String	patientName	=	"";
			String	date		=	"";
			String	time		=	"";
			Double 	payingAmt	=	0.0;
			String	title		=	"";
			int deptId2					= 0;
			byte[] barcode1;
	        String barCodeConvert =null;
			HttpSession session 	=	request.getSession(false);
			session.setAttribute("printInPatientRecptId", bean.getReceiptId());
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null && !bean.getPatientDetailsTbl().getPatientId().equals("")){
				patientId				=		bean.getPatientDetailsTbl().getPatientId();
			}if(bean.getEpisodeDetailsTbl()!=null && bean.getEpisodeDetailsTbl().getEpisodeId()!=null && !bean.getEpisodeDetailsTbl().getEpisodeId().equals("")){
				episodeId				=		bean.getEpisodeDetailsTbl().getEpisodeId();
			}if(bean.getReceiptId()!=null && !bean.getReceiptId().equals("")){
				receiptId				=		bean.getReceiptId();
			}if(bean.getPatientName()!=null && !bean.getPatientName().equals("")){
				patientName				=		bean.getPatientName();
			}
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getMasterTitleTbl()!=null && bean.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
				
				title					=		bean.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
				payingAmt					=	bean.getPayingAmount();
			long serverTime				=		System.currentTimeMillis();
			java.util.Date	resultDate	=		new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat	sdf1	=	new	SimpleDateFormat("HH:mm:ss");
			date						=	sdf.format(resultDate);
			time						=	sdf1.format(resultDate);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/Payment"+bean.getReceiptId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
			// logo and address by varshini 
			//barcode code
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
				 if(deptId2!=0){
	      				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
	      				}
			}
			//Added for barcode by srikar
			 //barcode start here 
                   float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
                        barCodeConvert = new String(barcode1); 
                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
                   Image barCodeImage =Image.getInstance(imgCodeDecode);
                   barCodeImage.scaleToFit(150, 100);
                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
                   tableBar1.setFixedHeight(25);
   				tableBar1.setPaddingTop(2);
   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar1.disableBorderSide(Rectangle.BOX);
   				tableBar.addCell(tableBar1);
                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
                }
               //barcode end here
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
	    	Image qrimgH;
	    	int dept=1525;
		 	if(deptId2 == dept ) {    
		 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
            }else{
            	qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		    }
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
			
			
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    document.add(new Paragraph("\n"));
			Paragraph pForm	;
			if(bean.getPaymentType().equalsIgnoreCase("RTAR")){
			 pForm			=	new Paragraph("AMOUNT DEPOSIT-RECEIPT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			else{
			pForm			=	new Paragraph("AMOUNT COLLECTION-RECEIPT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
	        document.add(new Paragraph("\n"));
	        document.add(new Paragraph("______________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			Paragraph a1 =	new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a2 =	new  Paragraph(title+" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a3 =	new Paragraph("Receipt No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a4 =	new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			Paragraph b1 =	new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b2 =	new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b3 =	new Paragraph("Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b4 =	new  Paragraph(""+date+" & "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			
			String	mode		=	"";
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
			for(MultiModePaymentDetailsTbl multiMode:paymentModeAmt){
				String	mode1		=	"";
				if(multiMode.getMasterPaymentModeTbl()!=null){
					mode1	=	multiMode.getMasterPaymentModeTbl().getPaymentModeDesc();
					if(mode.equals("")){
						mode		=	mode1;
					}else{
						mode		=	mode +","+ mode1;
					}
				}
			}	
			Paragraph c1 =	new Paragraph("Episode ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c2 =	new  Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			
			Paragraph c3 =	new Paragraph("Payment Mode :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c4 =	new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			document.add(table);
			document.add(new Paragraph("______________________________________________________________________"));
			document.add(new Paragraph("\n"));
			PdfPTable table1 = new PdfPTable(widths);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			Paragraph d1 =	new Paragraph("Amount :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d2 =	new Paragraph(""+df.format(payingAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d3 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d4 =	new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			d2.setAlignment(Paragraph.ALIGN_LEFT);
			table1.addCell(d1);
			table1.addCell(d2);
			table1.addCell(d3);
			table1.addCell(d4);
			document.add(table1);
			
			Long  roundAmt		=			Math.round(payingAmt);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String	convert		=			convertNumToWord(roundAmt1);
			convert				=	"(Rupees "+convert+" only)";
			Paragraph pForm1	=	new Paragraph(""+convert ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			pForm1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(pForm1);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			convert				=		"Received with thanks from "+title+" "+patientName+" a sum of rupees Rs. "+payingAmt+"/-  "+convert;
			Paragraph pForm2	=	new Paragraph(""+convert ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			pForm2.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm2);
			document.add(new Paragraph("\n"));
			

			
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				table3.addCell(s01);
				table3.addCell(s02);
				table3.addCell(s03);
				table3.addCell(s04);
				table3.addCell(s07);
				table3.addCell(s08);
			}
			
			for(MultiModePaymentDetailsTbl multiMode:paymentModeAmt){
				String	mode1		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				String cardNo		=	"";
				String batchNo		=	"";
				String appNo		=	"";
				if(multiMode.getMasterPaymentModeTbl()!=null){
					mode1	=	multiMode.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(multiMode.getAmount()>0){
					amt	=	multiMode.getAmount();
				}
				if(multiMode.getCardHolderName()!=null && !multiMode.getCardHolderName().equals("")){
					holderName	=	multiMode.getCardHolderName();
				}
				if(multiMode.getCardNo()!=null && !multiMode.getCardNo().equals("")){
					cardNo		=	multiMode.getCardNo();
				}
				
				if(multiMode.getBatchNo()!=null && !multiMode.getBatchNo().equals("")){
					batchNo		=	multiMode.getBatchNo();
				}
				if(multiMode.getApprovalNo()!=null && !multiMode.getApprovalNo().equals("")){
					appNo		=	multiMode.getApprovalNo();
				}
				Paragraph s11 =new  Paragraph(""+mode1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table3.addCell(s11);
				table3.addCell(s12);
				table3.addCell(s13);
				table3.addCell(s14);
				table3.addCell(s17);
				table3.addCell(s18);
			}
			document.add(table3);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			float[] widths1={0.50f,0.70f,0.50f};
			PdfPTable table2 = new PdfPTable(widths1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());

			Paragraph e1 =	new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e2 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e3 =	new  Paragraph(""+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			e3.setAlignment(Paragraph.ALIGN_RIGHT);
			table2.addCell(e1);
			table2.addCell(e2);
			table2.addCell(e3);
			document.add(table2);
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
	}
	
	public String numberToword(int n, String ch) {
        String s="";
    	String one[] = {" ", " one", " two", " three", " four", " five", " six", " seven", " eight", " Nine", " ten", " eleven", " twelve", " thirteen", " fourteen", "fifteen", " sixteen", " seventeen", " eighteen", " nineteen"
        };
        String ten[] = {" ", " ", " twenty", " thirty", " forty", " fifty", " sixty", " seventy", " eighty", " ninety"};
        if (n > 19) {
        	s=s+ten[n / 10] +""+ one[n % 10];
        } else {
        	s=s+one[n];
        }
        if (n > 0) {
        	s=s+ch;
        }
        return s; 
    }
    
    public  String convertNumToWord(Integer n) {
    	String s ="";
    	s=numberToword((n / 1000000000)," Hundred");
    	s=s+numberToword((n / 10000000) % 100, " crore");
    	s=s+numberToword(((n / 100000) % 100), " lakh");
    	s=s+numberToword(((n / 1000) % 100), " thousand");
    	s=s+numberToword(((n / 100) % 10), " hundred");
    	s=s+numberToword((n % 100), " ");
    	return s;
    }
    
	
    
    /**
     * @author RAMAKRISHNA JULY-2015// NEW BUSINESS LOGIC DEVELOPED FOR INDO-AMERICA
   
     */
    
    
	public ActionForward RtPatient(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		//Note code commented for saving finance realated transaction
		
		String sucess									=	"";
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				
				PaymentDetailsTbl pbean						=	(PaymentDetailsTbl)form;	
				PatientDetailsTbl pat						=	new PatientDetailsTbl();
				EpisodeDetailsTbl epd						=	new EpisodeDetailsTbl();
				double payingAmount							=	Double.parseDouble(request.getParameter("payingAmount"));	
				pbean.setPayingAmount(payingAmount);
				String patientname							=	request.getParameter("patientName");	
				pbean.setPatientName(patientname);
				request.setAttribute("form",pbean);	
				
				double depositAmount = 0.00;
				if(request.getParameter("depositAmt")!=null && !request.getParameter("depositAmt").equals("")){
					depositAmount = Double.parseDouble(request.getParameter("depositAmt"));
				}
				String dpstName = "";
				if(request.getParameter("fromDepositAmount")!=null && !request.getParameter("fromDepositAmount").equals("")){
					dpstName = request.getParameter("fromDepositAmount");
				}
				
					
				String patientId							=	request.getParameter("patientId");
				String episodeId							=	request.getParameter("episodeId");		
				String paymentType							=	request.getParameter("paymentType");		
				double minAmt								=	Double.parseDouble(request.getParameter("minAmt"));
				request.setAttribute("form",pbean);	
				double dueAmount							=	Double.parseDouble(request.getParameter("dueAmount"));		
				int fullPayment;
				if(payingAmount==dueAmount){
					fullPayment								=	1;
				}else{
					fullPayment								=	0;
				}		
				String episodeType							=	"";
				if(!request.getParameter("episodeType").equals("") && request.getParameter("episodeType")!=null){
					episodeType	 =	request.getParameter("episodeType");
				}
				pbean.setEpisodeType(episodeType);
				pat.setPatientId(patientId);
				pbean.setPatientDetailsTbl(pat);
				epd.setEpisodeId(episodeId);
				pbean.setEpisodeDetailsTbl(epd);
				pbean.setPaymentType(paymentType);	
				//Govind added
				if(request.getParameter("refactor")!=null && !request.getParameter("refactor").equals("")){
					pbean.setRefactor(Double.parseDouble(request.getParameter("refactor")));
				}
				MasterCurrencyTbl currency = null;
				if(request.getParameter("currencyID")!=null && !request.getParameter("currencyID").equals("")){
					currency =	new MasterCurrencyTbl();
					currency.setCurrencyId(Integer.parseInt(request.getParameter("currencyID")));
					pbean.setMasterCurrencyTbl(currency);
				}else{
					pbean.setMasterCurrencyTbl(null);
				}
				//end
				
				pbean.setTotalAmount(payingAmount);			
				pbean.setFullPayment((byte)fullPayment);		
				pbean.setTotalMinAmount(minAmt);			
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
				String userBy="";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				//sap start
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				//modify
				ArrayList	dzList			=	new		ArrayList();
				ArrayList	payModeList		=	new		ArrayList();
				Integer payModeTblLength		=	0;
				if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
					payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
				}
				
				String	approvalNo	=	"";
				Long    tidNo		=	0l;
				Integer patCategoryId	=	dao.getPatientCategory(patientId);
				if(payModeTblLength >= 2){
					
					for(int i=2; i<=payModeTblLength;i++){
						PaymentInvoiceVO	paymentVO2	=	new PaymentInvoiceVO();
						MultiModePaymentDetailsTbl multiModePay		=	new MultiModePaymentDetailsTbl();
						MasterPaymentModeTbl		payMode			=	new  MasterPaymentModeTbl();
						Double	amt			=	0.0;
						paymentVO2.setPatientCategoryCode(patCategoryId);
						paymentVO2.setPatientId(patientId);
						paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
						paymentVO2.setGenerateDate(resultdate);
						paymentVO2.setPayingAmount(payingAmount);
						paymentVO2.setDisAmount(0.0);//discount is zero in dz
						paymentVO2.setDisByService(0.0);
						paymentVO2.setEpisodeId(episodeId);
						paymentVO2.setUserName(userBy);
						paymentVO2.setIpNumber(util.getClientIpAddress(request));
						if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
							if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001") || request.getParameter("paymentMode"+i).equalsIgnoreCase("1007") ){//cash
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								paymentVO2.setGlAccount(patPayGlAccCode);
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
									
									Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
									
									multiModePay.setChequeDate(converteddate);
								}else{
									multiModePay.setChequeDate(null);
								}
								multiModePay.setRemarks(request.getParameter("remarks"+i));
							}else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								paymentVO2.setGlAccount(patPayGlAccCode);
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
								
								if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
									approvalNo		=	request.getParameter("approvalNo"+i);
								}
								if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
									tidNo			=	Long.parseLong(request.getParameter("tid"+i));
									multiModePay.setTidNo(tidNo);
								}
								else{
									multiModePay.setTidNo(null);
								}
								if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
									
									Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
									
									multiModePay.setChequeDate(converteddate);
								}else{
									multiModePay.setChequeDate(null);
								}
								if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
									multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
								}
								else{
									multiModePay.setChequeNeftRno(null);
								}
								if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
									multiModePay.setCardHolderName(request.getParameter("holderName"+i));
								}
								else{
									multiModePay.setCardHolderName(null);
								}
								if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
									multiModePay.setCardNo(request.getParameter("cardNumber"+i));	
								}
								else{
									multiModePay.setCardNo(null);
									
								}
								if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
									multiModePay.setCardType(request.getParameter("cardType"+i));
								}
								else{
									multiModePay.setCardType(null);
								}
								if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
									multiModePay.setBatchNo(request.getParameter("batchNo"+i));
								}
								else{
									multiModePay.setBatchNo(null);
								}
								if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
									approvalNo		=	request.getParameter("approvalNo"+i);
									multiModePay.setApprovalNo(approvalNo);
								}
								else{
									multiModePay.setApprovalNo(null);
								}
								if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
									multiModePay.setRemarks(request.getParameter("remarks"+i));	
								}
								else{
									multiModePay.setRemarks(null);
								}
								MasterBankTbl bank1	= new MasterBankTbl();
								if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
									bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
									multiModePay.setMasterBankTbl(bank1);
								}
								else{
									multiModePay.setMasterBankTbl(null);
								}
							}else{
								int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
								paymentVO2.setGlAccount(patPayGlAccCode);
								amt				=	Double.parseDouble(request.getParameter("amt"+i));
								paymentVO2.setAmountByPayMode(amt);
				
								if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
									approvalNo		=	request.getParameter("approvalNo"+i);
								}
								if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
									tidNo			=	Long.parseLong(request.getParameter("tid"+i));
									multiModePay.setTidNo(tidNo);
								}
								else{
									multiModePay.setTidNo(null);
								}
								if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
									
									Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
									
									multiModePay.setChequeDate(converteddate);
								}else{
									multiModePay.setChequeDate(null);
								}
								if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
									multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
								}
								else{
									multiModePay.setChequeNeftRno(null);
								}
								if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
									multiModePay.setCardHolderName(request.getParameter("holderName"+i));
								}
								else{
									multiModePay.setCardHolderName(null);
								}
								if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
									multiModePay.setCardNo(request.getParameter("cardNumber"+i));	
								}
								else{
									multiModePay.setCardNo(null);
									
								}
								if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
									multiModePay.setCardType(request.getParameter("cardType"+i));
								}
								else{
									multiModePay.setCardType(null);
								}
								if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
									multiModePay.setBatchNo(request.getParameter("batchNo"+i));
								}
								else{
									multiModePay.setBatchNo(null);
								}
								if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
									approvalNo		=	request.getParameter("approvalNo"+i);
									multiModePay.setApprovalNo(approvalNo);
								}
								else{
									multiModePay.setApprovalNo(null);
								}
								if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
									multiModePay.setRemarks(request.getParameter("remarks"+i));	
								}
								else{
									multiModePay.setRemarks(null);
								}
								MasterBankTbl bank1	= null;
								if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
									bank1	= new MasterBankTbl();
									bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
									multiModePay.setMasterBankTbl(bank1);
								}
								else{
									multiModePay.setMasterBankTbl(null);
								}		
							}
							multiModePay.setAmount(amt);
							multiModePay.setGeneratedBy(genBy);
							multiModePay.setGeneratedDate(resultdate);
							payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
							multiModePay.setMasterPaymentModeTbl(payMode);
						}
						dzList.add(paymentVO2);
						payModeList.add(multiModePay);
					}
				}
//modify		
				pbean.setPrintCount(0);
				String paymentNo="";
				String id	=	"";
				String depositId = "";
				if(dzList.size()>0){
					id			=	dao.RtinsertIntoDb(pbean,user);
				}
				if(id!=null && !id.equals("")){
					if(payModeList.size()>0){
						MultiModePaymentDetailsTbl	bean	=	new MultiModePaymentDetailsTbl();
						Iterator payModeIt	=	payModeList.iterator();
						while(payModeIt.hasNext()){
							bean	=	(MultiModePaymentDetailsTbl)payModeIt.next();
							bean.setPaymentDetailsTbl(pbean);
							util.save(bean);
						}
					}
					request.setAttribute("form",pbean);	
					pbean.setReceiptId(id);
					//added code for deposit amount
					if(depositAmount > 0.00){
						depositId = dao.getDepositId(patientId);
					}
					
					if(dpstName.equalsIgnoreCase("DPST") && (depositAmount > 0.00)){
						if(depositAmount>0){
							ArrayList depositList = new ArrayList();
							
							depositList = dao.selectDepositBean(depositId);
							if(depositList!=null && depositList.size()>0){
								Iterator depositItr = depositList.iterator();
								while(depositItr.hasNext()){
									SplDepHeaderTbl  spdhtbl = (SplDepHeaderTbl)depositItr.next();
									spdhtbl.setUsedAmount(spdhtbl.getUsedAmount()+payingAmount);
									spdhtbl.setAvailableAmount(spdhtbl.getAvailableAmount()-payingAmount);
									util.update(spdhtbl);
								}
							}
						}
					}
					if((pbean.getPaymentType().equals("RTRC"))) {
						printRtPatientAdvanceReceipt(pbean,request);
						sucess	=	"sucess";
						request.setAttribute("status","Payment Done");
					}else if((pbean.getPaymentType().equals("RTAR"))){
						printRtPatientAdvanceReceipt(pbean,request);
						sucess	=	"sucess"; 
						request.setAttribute("status","Payment Done");
					}else{
						sucess	=	"sucess";
						request.setAttribute("status","Payment Done");
					}
					request.setAttribute("rtPrintPdfID",pbean.getReceiptId());
				}else{
					request.setAttribute("status","Payment Failed");	
					request.setAttribute("FormBean",pbean);
					sucess="failure";
				}
				
				
				for(int i=0;i<dzList.size();i++){
					PaymentInvoiceVO	vo=(PaymentInvoiceVO)dzList.get(i);
					vo.setUniqueId(id+"DZ");
					dzList.remove(i);
					dzList.add(i, vo);
				}
				
				
				if(dzList.size()>0){
						int year = Calendar.getInstance().get(Calendar.YEAR);
						if(paymentNo!=null && !paymentNo.equals("") && !paymentNo.equals("$&") && !paymentNo.equals("$")){
							if((pbean.getPaymentType().equals("RTRC"))) {
								paymentNo			=	paymentNo.substring(0, 10);
							}
							pbean.setBillSpNo(year+"_"+paymentNo);
						}
						if(((pbean.getPaymentType().equals("RTRC")) && dpstName.equalsIgnoreCase("DPST")) || ((pbean.getPaymentType().equals("RTAR")) && dpstName.equalsIgnoreCase("DPST"))){
							pbean.setPaymentType("DPST");
						}
						pbean.setPaymentDzRefNo(id+"DZ");
						pbean.setIpAddress(util.getClientIpAddress(request));
						util.update(pbean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			sucess="failure";
		}
		return mapping.findForward(sucess);		
	}
	
	
	
	public ActionForward billReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		
		try{
			
			String patientId	=	"";
			String episodeId	=	"";
			String receiptId	=	"";
			String episodeType	=	"";
			String rectId		=	"";
			String invoiceNo	=	"";
			String billno="";
			Integer printCount	=	0;
			String authId="";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId		=	request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId		=	request.getParameter("episodeId");
			}
			if(request.getParameter("receiptId")!=null && !request.getParameter("receiptId").equals("")){
				receiptId		=	request.getParameter("receiptId");
			}
			if(request.getParameter("episodeType")!=null && !request.getParameter("episodeType").equals("")){
				episodeType		=	request.getParameter("episodeType");
			}
			if(request.getParameter("printCount")!=null && !request.getParameter("printCount").equals("")){
				printCount		=	Integer.parseInt(request.getParameter("printCount"));
			}
			if(request.getParameter("printCount")!=null && !request.getParameter("printCount").equals("")){
				invoiceNo		=	request.getParameter("invoiceNo");
			}
			if(request.getParameter("billno")!=null && !request.getParameter("billno").equals("")){
				billno		=	request.getParameter("billno");
			}
			if("rtd".contains(episodeType)){
				
				rectId	=	dao.rtdBillReprint(patientId,episodeId,receiptId,printCount+1,request);
				if(rectId!=null && !rectId.equals("")){
					dao.updatePrintCount(receiptId,printCount+1);
					request.setAttribute("receiptId", rectId);
				}
			}
			else{
				
				
				authId = dao.getAuthorizeIdByReceipt(receiptId);
				if(authId==null || authId.equals("")){
					rectId	=	dao.opdBillReprint(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo);
					
					if(rectId!=null && !rectId.equals("")){
						dao.updatePrintCount(receiptId,printCount+1);
						request.setAttribute("receiptId", rectId);
					}
				}
				else{
					rectId=dao.opdAuthBillReprint(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo);
					
					if(rectId!=null && !rectId.equals("")){
						dao.updatePrintCount(receiptId,printCount+1);
						request.setAttribute("receiptId", rectId);
					}
				}
				
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("sucess");
	}
	
	//added method for printAuthorize by : uday
public ActionForward printAuthorize(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {

	    HttpSession session							=	request.getSession(false);
		PaymentDetailsTbl pbean						=	(PaymentDetailsTbl)form;
		
		PatientDetailsTbl pat						=	new PatientDetailsTbl();
		EpisodeDetailsTbl epd						=	new EpisodeDetailsTbl();
		String patientId="";
		String episodeId="";
				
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
		String userBy="";
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			userBy				=	user.getEmpDetailsTbl().getFirstName();
		}
		if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
		}
		String authId	=	"";
		authId		=	dao.insertIntoDb1(user);
		
		//added code for getting the pay type
		int length=0;
		if(request.getParameter("length")!=null && !request.getParameter("length").equals("")){
			length	=	Integer.parseInt(request.getParameter("length"));
		}
		ArrayList	invoiceNoList		=	new ArrayList();	
		if(length>0){
			for(int i=1;i<=length;i++){
				if(request.getParameter("pay"+i) != null){
					String st[]	=	{"","","","","",""};
					st[0]=request.getParameter("episodeId"+i);
					episodeId=st[0].toString();
					st[1]=request.getParameter("invoice"+i);
					st[2]=request.getParameter("inAmount"+i);
					st[3]=request.getParameter("discount"+i);
					st[4]=request.getParameter("payAmt"+i);
					st[5]=request.getParameter("episodeType"+i);
					invoiceNoList.add(st);
				}
			}
		}
		
		if(request.getParameter("patientId")!=null && !(request.getParameter("patientId").equals("")))
		{
			patientId								=	request.getParameter("patientId");
		}
							
		ArrayList list								=	new ArrayList();
		pat.setPatientId(patientId);
		pbean.setPatientDetailsTbl(pat);
		epd.setEpisodeId(episodeId);
		pbean.setEpisodeDetailsTbl(epd);
		String patientname							=	request.getParameter("patientName");	
		pbean.setPatientName(patientname);
		//Main print List
		
		list										= 	dao.selectFromDbForPrint1(pbean);
				
		double payingAmount							=	Double.parseDouble(request.getParameter("payingAmount"));
		
		pbean.setTotalAmount(payingAmount);
		pbean.setPaymentType("OPCS");
		
		Double 	authDisAmt	=	0.00;	
		
		String  authorizeId= dao.printOutPatientOutStandingReceipt1(pbean,authId,list,authDisAmt,request);
		request.setAttribute("AuthorizePrint", "AuthorizePayment"+authorizeId);
			
	return mapping.findForward("sucess");
}
	

}