package com.cgsl.neura.finance;	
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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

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

import com.cgsl.neura.bean.AuthorizeDetailsTbl;
import com.cgsl.neura.bean.AuthorizeHeaderTbl;
import com.cgsl.neura.bean.DieticianWorklistTbl;
import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.DiscountServiceDetailsTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.InsuranceCoverAddressTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterCategoryTbl;
import com.cgsl.neura.bean.MasterClinicTypeTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterPatientcategoryTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.MasterRateTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MasterRouteTbl;
import com.cgsl.neura.bean.MasterTpaCorporateTbl;
import com.cgsl.neura.bean.MasterWardOccupancyTypeTbl;
import com.cgsl.neura.bean.MaterialGroupAmountVO;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.MultiModeVO;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientFollowupAdviseTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PatientPendingInvestigationsTbl;
import com.cgsl.neura.bean.PatientPhysicianAdviceTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.PaymentServiceDetailsTbl;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.SplDepHeaderTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.clinical.LabRadiologyXmlCreator;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.integration.LabIntegration;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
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
 * @author Anil.Kumar.T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","unused","deprecation","static-access"})
public class PaymentDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(PaymentDBAction.class);
	Utility util									=	Utility.getInstance();
   // JCOUtility jcoUtil								=	JCOUtility.getInstance();
	PaymentDAO dao									=	new PaymentDAO();
	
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
			ArrayList<PaymentDetailsTbl> list			=	new ArrayList<PaymentDetailsTbl>();
			ArrayList<MaterialGroupAmountVO> list1		=	new ArrayList<MaterialGroupAmountVO>();
			PaymentDetailsTbl pbean						=	(PaymentDetailsTbl)form;			
			PatientDetailsTbl pat						=	null;
			EpisodeDetailsTbl epi						=	null;
			String episodeId							=	"";
			String patientId							=	"";
			String patinetType							=	"";
			String episodeType							=	"";
			Double patientAmount						= 	0.00;
			Double totalServicesDiscAmount				=	0.00;
			Double totalPayAmountByEpisodeServices		=	0.00;
			Double totalBillAmount 						=	0.00;
			Boolean appStatus 							=	false;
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
			patinetType = dao.getPatientType(patientId,episodeId);
			//is patient apportionment done
			if(patinetType!=null && !patinetType.equals("") && !patinetType.equals("CASH")){
				appStatus = dao.isApportionmentDone(patientId, episodeId);
			}
			request.setAttribute("appStatus", appStatus.toString());
			
			ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(pbean.getEpisodeDetailsTbl().getEpisodeId());
			ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=		new ArrayList<EpisodeServiceRenderedTbl>();
			if(ipPackHdrList!=null && ipPackHdrList.size()>0){
				ipPackSerList				=		util.getTotalIpdPackageService(ipPackHdrList);	
				list						=		dao.getDetailsOfPaymentForSelf(ipPackSerList,pbean);
			}else{
				list						= 		dao.selectFromDbForWithoutPharmacyData(pbean);
			}
			//for Op patient contribution amount
			episodeType = dao.EpType(episodeId);
			if(patinetType.equals("CASH") && (episodeType.equalsIgnoreCase("opd") || episodeType.equalsIgnoreCase("diag") || episodeType.equalsIgnoreCase("tc")) ){
				if(dao.checkPrivilegeCardValidity(patientId))
				request.setAttribute("privilegeCardDiscount","Privilege Card Discount");
			}
			if(((episodeType.equalsIgnoreCase("opd")) ||(episodeType.equalsIgnoreCase("proc"))||(episodeType.equalsIgnoreCase("hlck"))||(episodeType.equalsIgnoreCase("diag"))||(episodeType.equalsIgnoreCase("tc"))) && patinetType.equals("CREDIT")){
				patientAmount	=	dao.getPatientContribution(patientId, episodeId);
			}
			if(patientAmount >0.00){
				request.setAttribute("patientAmount", patientAmount);
			}
			//end of patient contribution
			
			if(list.size()	!=	0) {
				Iterator<PaymentDetailsTbl> iterator							=	list.iterator();
				PaymentDetailsTbl outpatientbean1  = null;
				while(iterator.hasNext()){
					outpatientbean1 		= 	iterator.next();
					renderIdList.add(outpatientbean1.getRenderId());
				}
				outpatientbean1.setRenderedList(renderIdList);
				request.setAttribute("FormBean", outpatientbean1);
				if(outpatientbean1 != null && outpatientbean1.getEpisodeDetailsTbl() != null && !"ipd,dac".contains(outpatientbean1.getEpisodeType())) {
					list1								   =	dao.materialGroupAmount(pbean,outpatientbean1.getEpisodeType());//not for IP
					if(list1.size()	!=	0){
						request.setAttribute("totalAmount",list1);
					}
					//for discount amount
					totalServicesDiscAmount = dao.getTotalDiscountAmountByEpisodeServices(patientId,episodeId);
					if(totalServicesDiscAmount!=null){
						request.setAttribute("totalDiscAmount",totalServicesDiscAmount); //totalDiscAmount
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
						totalBillAmount		=	totalPayAmountByEpisodeServices-totalServicesDiscAmount;
						request.setAttribute("totalBillAmount",totalBillAmount);
					}
				}
				
				request.setAttribute("list",list);
			}else{
				request.setAttribute("status","There is No Record With This Search Criteria");
			}
			
			request.setAttribute("patientType", patinetType);	
		}catch(Exception e){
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
	 * @return PaymentDetailsTbl object
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward resetbill(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				AuthorizeHeaderTbl bean	=	new AuthorizeHeaderTbl();
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi	=	new EpisodeDetailsTbl();
				String patientId		=	"";
				String episodeId		=	"";
				String billNo			=	"";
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
				if(request.getParameter("billNo")!=null && !request.getParameter("billNo").equals("")){
					billNo		=	request.getParameter("billNo");
					PatientPaymentHeaderTbl pheader = new PatientPaymentHeaderTbl();
					pheader.setBillNo(billNo);
					bean.setPatientPaymentHeaderTbl(pheader);
				}
				bean			= 	dao.selectAuthorizeListForopNew(patientId,episodeId,billNo);
				if(bean!=null){
					if(bean.getReturnAmount()!=null && !bean.getReturnAmount().equals("") && Math.round(bean.getAuthorizeAmount())<=Math.round(bean.getReturnAmount())){
						request.setAttribute("FormBean", null);
						request.setAttribute("status","There is No Record With This Search Criteria");
					}else{
						request.setAttribute("FormBean", bean);
					}
				}else{
					request.setAttribute("status","There is No Record With This Search Criteria");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	
		
	}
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
		return mapping.findForward("success");
	}
	
	public ActionForward opauthorizeSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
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
				Double Amount = 0.0;
				Amount				= 	dao.selectopdAuthorizeListFromDb(bean);
				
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
		return mapping.findForward("success");
	}
	
	
	public ActionForward ipAuthorizeSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList<PaymentDetailsTbl> beans	=	new ArrayList<PaymentDetailsTbl>();
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
					beans			= 	dao.selectAuthorizeListForIp(request.getParameter("episodeId"));
					if(beans!=null){
						request.setAttribute("FormBean", beans);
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
		return mapping.findForward("success");
	}
	
	//for Rt auth search
	public ActionForward rtAuthorizeSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PaymentDetailsTbl bean	=	new PaymentDetailsTbl();
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
					bean			= 	dao.selectAuthorizeListForRT(request.getParameter("episodeId"));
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
		return mapping.findForward("success");
	}
	
	public ActionForward opdAuthorizeSearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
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
				
					bean			= 	dao.selectAuthorizeListForop(patientId,episodeId);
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
		return mapping.findForward("success");
	}
	// ramakrishna
	public ActionForward opdAuthorizeSearchNew(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				AuthorizeHeaderTbl bean	=	new AuthorizeHeaderTbl();
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi	=	new EpisodeDetailsTbl();
				String patientId		=	"";
				String episodeId		=	"";
				String billNo			=	"";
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
				if(request.getParameter("billNo")!=null && !request.getParameter("billNo").equals("")){
					billNo		=	request.getParameter("billNo");
					PatientPaymentHeaderTbl pheader = new PatientPaymentHeaderTbl();
					pheader.setBillNo(billNo);
					bean.setPatientPaymentHeaderTbl(pheader);
				}
				bean			= 	dao.selectAuthorizeListForopNew(patientId,episodeId,billNo);
				if(bean!=null){
					if(bean.getReturnAmount()!=null && !bean.getReturnAmount().equals("") && Math.round(bean.getAuthorizeAmount())<=Math.round(bean.getReturnAmount())){
						request.setAttribute("FormBean", null);
						request.setAttribute("status","There is No Record With This Search Criteria");
					}else{
						request.setAttribute("FormBean", bean);
					}
				}else{
					request.setAttribute("status","There is No Record With This Search Criteria");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward ipAuthorizedAmountPay(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		StringBuffer patRecIdList = null;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PaymentDetailsTbl bean			=	(PaymentDetailsTbl)form;
				PatientDetailsTbl pat			=	null;
				EpisodeDetailsTbl epi			=	null;
				MasterBankTbl bank				=	new MasterBankTbl();
				PatientPaymentHeaderTbl payHeader 	    = 	new PatientPaymentHeaderTbl();
				AuthorizeHeaderTbl authBean = null;
				String authorizeHeaderId		=	"";
				String patientId		=	"";
				String patientname		=	"";
				String episodeId		=	"";
				String episodeType		=	"";
				Double totalAuthAmt		=	0.0;
				Double payingAmt		=	0.0;
				Double postBillDiscAmt	=	0.0;
				Double paidAmt		=	0.0;
				boolean fullPaymentFlag = false;
				
				if(request.getParameter("authorizeHeaderId")!=null && !request.getParameter("authorizeHeaderId").equals("")) {
					authorizeHeaderId = request.getParameter("authorizeHeaderId");
					authBean = (AuthorizeHeaderTbl)util.getObjectWithTwoConditions("AuthorizeHeaderTbl", "authorizeHeaderId", authorizeHeaderId, "", "");
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
					patientId			=	request.getParameter("patientId");
					pat			=	new PatientDetailsTbl();
					pat.setPatientId(patientId);
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
					episodeId		=	request.getParameter("episodeId");
					epi			=	new EpisodeDetailsTbl();
					epi.setEpisodeId(episodeId);
				}
				bean.setEpisodeDetailsTbl(epi);
				if(request.getParameter("episodeType")!=null && !request.getParameter("episodeType").equals("")) {
					episodeType = request.getParameter("episodeType");
				}
				bean.setEpisodeType(episodeType);
				if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")) {
					patientname			=	request.getParameter("patientName");
				}
				bean.setPatientName(patientname);
				
				if(request.getParameter("authAmt")!=null && !request.getParameter("authAmt").equals("")) {
					totalAuthAmt			=	Double.parseDouble(request.getParameter("authAmt"));
				}
				if(request.getParameter("postBillDiscAmt")!=null && !request.getParameter("postBillDiscAmt").equals("")) {
					postBillDiscAmt			=	Double.parseDouble(request.getParameter("postBillDiscAmt"));
				}
				if(request.getParameter("paidAmt")!=null && !request.getParameter("paidAmt").equals("")) {
					paidAmt			=	Double.parseDouble(request.getParameter("paidAmt"));
				}
				if(request.getParameter("payingAmount")!=null && !request.getParameter("payingAmount").equals("")) {
					payingAmt			=	Double.parseDouble(request.getParameter("payingAmount"));
				}
				bean.setTotalAmount(payingAmt);
				
				Date resultDate			=	new	Date(System.currentTimeMillis());
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				ArrayList<MultiModeVO>	payModeList		=	new		ArrayList<MultiModeVO>();
				Integer payModeTblLength	=	0;
				if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
					payModeTblLength		=	Integer.parseInt(request.getParameter("paymentTblLength"));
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
							if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
								vo.setCardHolderName(request.getParameter("holderName"+i));
							}if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
								vo.setCardNo(request.getParameter("cardNumber"+i));
							}if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
								vo.setBankId(request.getParameter("bank"+i));
							}if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
								vo.setCardType(request.getParameter("cardType"+i));
							}
							if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
								vo.setBatchNo(request.getParameter("batchNo"+i));
							}
							if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
								vo.setApprovalNo(request.getParameter("approvalNo"+i));
							}
							if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
								vo.setApprovalNo(request.getParameter("approvalNo"+i));
							}
							if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
								vo.setRemarks(request.getParameter("remarks"+i));
							}
							
							if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
								MasterBankTbl bank1	= new MasterBankTbl();
							 bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
							}
						}
					}
					payModeList.add(vo);
				}
				String temp="";
				ArrayList<PaymentDetailsTbl>	serviceList	=	new ArrayList<PaymentDetailsTbl>();	
				
				if((totalAuthAmt-postBillDiscAmt)==(paidAmt+payingAmt)){
					bean.setFullPayment((byte)1);
					fullPaymentFlag = true;
				}else{
					bean.setFullPayment((byte)0);
				}
				
				bean.setEpisodeType(episodeType);
				bean.setPaymentType("IPRC");//static sudhakar 
				
				ArrayList<MultiModePaymentDetailsTbl>	multiModeList	=	new		ArrayList<MultiModePaymentDetailsTbl>();
				Double 		amt				=	payingAmt;
				for(int i=0;i<payModeList.size() && amt>0;i++){
					MultiModeVO		multiBean				=	new MultiModeVO();
					multiBean								=	payModeList.get(i);
					MultiModePaymentDetailsTbl	multiModePay	=	new MultiModePaymentDetailsTbl();
					MasterPaymentModeTbl		payMode			=	new MasterPaymentModeTbl();
					PaymentInvoiceVO			paymentVO1		=	new PaymentInvoiceVO();
					paymentVO1.setPatientId(patientId);
					paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
					paymentVO1.setGenerateDate(resultDate);
					paymentVO1.setDisAmount(0.0);//discount is zero in dz
					paymentVO1.setDisByService(0.0);
					paymentVO1.setEpisodeId(episodeId);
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
							if(multiBean.getCardHolderName()!=null && !multiBean.getCardHolderName().equals("")){
								multiModePay.setCardHolderName(multiBean.getCardHolderName());
							}if(multiBean.getCardNo()!=null && !multiBean.getCardNo().equals("")){
								multiModePay.setCardNo(multiBean.getCardNo());
							}if(multiBean.getCardType()!=null && !multiBean.getCardType().equals("")){
								multiModePay.setCardType(multiBean.getCardType());
							}if(multiBean.getBatchNo()!=null && !multiBean.getBatchNo().equals("")){
								multiModePay.setBatchNo(multiBean.getBatchNo());
							}
							if(multiBean.getApprovalNo()!=null && !multiBean.getApprovalNo().equals("")){
							    multiModePay.setApprovalNo(multiBean.getApprovalNo());
							}
							
							if(multiBean.getBankId()!=null && !multiBean.getBankId().equals("")){
								MasterBankTbl bank1	= new MasterBankTbl();
								bank1.setBankId(Integer.parseInt(multiBean.getBankId()));
								multiModePay.setMasterBankTbl(bank1);
							}
							
						}
						multiModePay.setAmount(amount);
						multiModePay.setGeneratedBy(genBy);
						multiModePay.setGeneratedDate(resultDate);
						payMode.setPaymentModeId(multiBean.getPaymentId());
						multiModePay.setMasterPaymentModeTbl(payMode);
						paymentVO1.setGlAccount(multiBean.getGlAccount());
						multiModeList.add(multiModePay);
					}
				}
				String id = dao.insertIntoDb(bean,user);
				ArrayList epList=new ArrayList();
				if(id!=null && !id.equals("")){
					if(fullPaymentFlag){
						dao.updateAuthFlagInEpisodeServRenderedTbl(episodeId,id);
					}
					if(authBean!=null){
						double paidAmt1 = 0;
						if(authBean.getPaidAmount()!=null){
							paidAmt1 = authBean.getPaidAmount();
						}
						authBean.setPaidAmount(paidAmt1+payingAmt);
						util.update(authBean);
					}
					bean.setReceiptNo(id);
					bean.setPaymentRefNo(authorizeHeaderId);
					bean.setPaymentDzRefNo(id+"DZ");
					request.setAttribute("form",bean);
					if(multiModeList.size()>0){
						MultiModePaymentDetailsTbl	modeBean	=	new MultiModePaymentDetailsTbl();
						Iterator<MultiModePaymentDetailsTbl> multiModeIt	=	multiModeList.iterator();
						while(multiModeIt.hasNext()){
							modeBean	=	multiModeIt.next();
							modeBean.setPaymentDetailsTbl(bean);
							util.save(modeBean);
						}
					}
					dao.updateDisountTbl(bean);
					dao.updateAmountAndInvoice(patientId, episodeId,payingAmt);
					temp	=	dao.printOutPatientReceiptForIPAuthorizationPay(bean,request);
					request.setAttribute("status","Payment Done Successfully");
					if(temp !=null && !temp.equals("") ){
						patRecIdList 	= new StringBuffer();
						patRecIdList	=	patRecIdList.append(temp);
					}	
					if(patRecIdList !=null && !patRecIdList.equals("")){
						request.setAttribute("patRecIdList", patRecIdList.toString());
					}
					
				}else{
					//success	=	"success";
					request.setAttribute("status","Payment Failed");
					return mapping.findForward("success");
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
	
	//added method for RT auth amount Pay
	public ActionForward rtAuthorizedAmountPay(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String status	=	"";
		String success	=	"";
		StringBuffer patRecIdList = null;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList		  list			=	new ArrayList();	
				PaymentDetailsTbl bean			=	(PaymentDetailsTbl)form;
				PatientDetailsTbl pat			=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi			=	new EpisodeDetailsTbl();
				EpisodeDetailsTbl episodeTbl 	= 	new EpisodeDetailsTbl();
				MasterBankTbl bank				=	new MasterBankTbl();
				PatientPaymentHeaderTbl payHeader 	    = 	new PatientPaymentHeaderTbl();
				MasterPatientcategoryTbl patCategory	=	new MasterPatientcategoryTbl();
				String patientId			=	"";
				String episode	 			= 	"";
				Double payingAmt			=	0.0;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
					patientId			=	request.getParameter("patientId");
					pat.setPatientId(patientId);
					bean.setPatientDetailsTbl(pat);
				}
				
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
					episode			=	request.getParameter("episodeId");
					episodeTbl.setEpisodeId(episode);
					bean.setEpisodeDetailsTbl(episodeTbl);
				}
				String patientname			=	request.getParameter("patientName");	
				bean.setPatientName(patientname);
				list					= 	dao.selectAuthorizeListFromDbForRT(bean);
				if(request.getParameter("payingAmount")!=null && !request.getParameter("payingAmount").equals("")) {
					payingAmt			=	Double.parseDouble(request.getParameter("payingAmount"));
				}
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
				ArrayList<MultiModeVO>	payModeList		=	new		ArrayList<MultiModeVO>();
				Integer payModeTblLength	=	0;
				if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
					payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
				}
				String episodeId		=	request.getParameter("episodeId");
				String episodeType="";
				String paymentNo		=	"";
				Double payamount		=	0.00;
				Iterator it					=	list.iterator();
				while(it.hasNext()) {
					PaymentDetailsTbl	pay	=	(PaymentDetailsTbl)it.next();
					episodeType  =pay.getEpisodeType();
				}
				
				for(int i=2; i<=payModeTblLength;i++){
					MultiModeVO			vo	=	new MultiModeVO();
					//Double	amt				=	0.0;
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
				if(episodeId!=null && !episodeId.equalsIgnoreCase("")){
					epi.setEpisodeId(episodeId);
					bean.setEpisodeDetailsTbl(epi);
				}
				payamount			=	Double.parseDouble(request.getParameter("payingAmount"));
				bean.setTotalAmount(payamount);
				bean.setFullPayment((byte)1);
				bean.setEpisodeType(episodeType);
				bean.setPaymentType("RTRC");//uday
				Iterator it1					=	list.iterator();
				while(it1.hasNext()){
					PaymentDetailsTbl	pay	=	(PaymentDetailsTbl)it1.next();
				}
				ArrayList<MultiModePaymentDetailsTbl>	multiModeList	=	new		ArrayList<MultiModePaymentDetailsTbl>();
				ArrayList<PaymentInvoiceVO>	dzList			=	new		ArrayList<PaymentInvoiceVO>();
			
				Double 		amt				=	payamount;
			
				
				for(int i=0;i<payModeList.size() && amt>0;i++){
					MultiModeVO		multiBean				=	new MultiModeVO();
					multiBean								=	payModeList.get(i);
			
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
						//multiModePay.setGeneratedBy(user.getUserName());
						multiModePay.setGeneratedBy(genBy);
						multiModePay.setGeneratedDate(resultDate);
						payMode.setPaymentModeId(multiBean.getPaymentId());
						multiModePay.setMasterPaymentModeTbl(payMode);
						paymentVO1.setGlAccount(multiBean.getGlAccount());
						multiModeList.add(multiModePay);
						dzList.add(paymentVO1);
					}
					Iterator<MultiModeVO>	modeIt			=	payModeList.iterator();
					while(modeIt.hasNext()){
						MultiModeVO		multiBean1				=	new MultiModeVO();
						multiBean1								=	modeIt.next();
						
					}
				}
				
				String id	="";
				id							=	dao.insertIntoDb(bean,user);
				ArrayList epList=new ArrayList();
				if(id!=null && !id.equals("")){
					ArrayList serviceRenList 			= 	dao.selectEpisodeRenderForRadiotherapy(patientId,episodeId);
					Iterator serList 					= 	serviceRenList.iterator();
					ArrayList payList					= 	new ArrayList();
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
						Iterator<MultiModePaymentDetailsTbl> multiModeIt	=	multiModeList.iterator();
						while(multiModeIt.hasNext()){
							modeBean	=	multiModeIt.next();
							modeBean.setPaymentDetailsTbl(bean);
							util.save(modeBean);
						}
					}
					dao.updateDisountTbl(bean);
					
					temp	=	dao.printOutPatientReceiptAuthorizeForRT(ppBean,list,null,0.0,request);
					String billClsNo	=	"";
					if(dzList.size()>0){
						for(int j=0;j<dzList.size();j++){
							PaymentInvoiceVO	vo=dzList.get(j);
							vo.setUniqueId(id+"DZ");
							dzList.remove(j);
							dzList.add(j, vo);
						}	
					}
				}else{
					success	=	"success";
					request.setAttribute("status","Payment Failed");
					
					return mapping.findForward("success");
				}
				
				request.setAttribute("status","Payment Done Successfully");
				success	=	"success";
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
		return mapping.findForward("success");
	}
	//end of the method
	
	
	public ActionForward authorizedAmountPay(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String status	=	"";
		String success	=	"";
		String temp="";
		StringBuffer patRecIdList = null;
		Double	paymentReceiptAmt			=	0.0;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				AuthorizeHeaderTbl autheader = null;
				ArrayList		  list			=	new ArrayList();	
				PaymentDetailsTbl bean			=	(PaymentDetailsTbl)form;
				PatientDetailsTbl pat			=	new PatientDetailsTbl();
				EpisodeDetailsTbl epi			=	new EpisodeDetailsTbl();
				MasterBankTbl bank				=	new MasterBankTbl();
				PatientPaymentHeaderTbl payHeader 	= 	new PatientPaymentHeaderTbl();
				MasterPatientcategoryTbl patCategory	=	new MasterPatientcategoryTbl();
				String patientId			=	"";
				//Double payingAmt			=	0.0;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId			=	request.getParameter("patientId");
					pat.setPatientId(patientId);
					bean.setPatientDetailsTbl(pat);
				}
				
				Double authAmount = 0.0;
				String episodeId							=	request.getParameter("episodeId");
				double payingAmount							=	Double.parseDouble(request.getParameter("payingAmount"));
				String patientname							=	request.getParameter("patientName");	
				pat.setPatientId(patientId);
				bean.setPatientDetailsTbl(pat);
				epi.setEpisodeId(episodeId);
				bean.setEpisodeDetailsTbl(epi);
				
				String eptype 								=	 	dao.EpType(episodeId);		
				bean.setEpisodeType(eptype);	
				bean.setTotalAmount(payingAmount);
				bean.setPatientName(patientname);
				bean.setPaymentType("OPCS");
				bean.setIpAddress(util.getClientIpAddress(request));
				Integer patCategoryId					=	dao.getPatientCategory(patientId);
				patCategory.setPatientCategoryId(patCategoryId);
				int length=0;
				if(request.getParameter("length")!=null && !request.getParameter("length").equals("")){
					length	=	Integer.parseInt(request.getParameter("length"));
				}
				if(request.getParameter("outamt")!=null && !request.getParameter("outamt").equals("")){
					 authAmount							= 	Double.parseDouble(request.getParameter("outamt"));
				}
				else{
					authAmount = 0.0;
				}
				Double totamount = Double.parseDouble(request.getParameter("authAmt"));
				
				Double disAmount;
				if(request.getParameter("discountAmount")!=null && !request.getParameter("discountAmount").equals("")){
					disAmount							= 	Double.parseDouble(request.getParameter("discountAmount"));
				}
				else{
					disAmount = 0.0;
				}
				
				ArrayList serviceRenList = new ArrayList();
				serviceRenList 				= 	dao.selectFromDbForEpisodeRenderForAutherization(patientId,episodeId);
				Iterator serList 			= 	serviceRenList.iterator();
				ArrayList	invoiceNoList		=	new ArrayList();	
			
				Date resultDate				=	new	Date(System.currentTimeMillis());
				Calendar cal 			= 	Calendar.getInstance();
				
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy			=	user.getUserName()+"-";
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
				ArrayList<PaymentInvoiceVO>	dzUnAuthList	=	new		ArrayList<PaymentInvoiceVO>();
				ArrayList<MultiModePaymentDetailsTbl>	payModeList		=	new		ArrayList<MultiModePaymentDetailsTbl>();
				Integer payModeTblLength		=	0;
				String billNo= "";
				if(request.getParameter("billNo")!=null && !request.getParameter("billNo").equals("")){
					billNo							= 	request.getParameter("billNo");
				}
				
				if(billNo!=null){
					PatientPaymentHeaderTbl paymentHeader 	= 	new PatientPaymentHeaderTbl();
					paymentHeader.setBillNo(billNo);
					bean.setPatientPaymentHeaderTbl(paymentHeader);
				}
				if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
						payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
				}
				String 	AuthenticatedId = dao.getAuthIdBasedOnBillNo(patientId,episodeId,billNo);
				
				String  approvalNo	=	"";
				Long    tidNo		=	0l;
				String id = "";
			    String EmpCode  =   "";
				if(user!=null){
				  EmpCode=user.getEmpDetailsTbl().getEmpCode();
				}
			
				boolean playflag = false;
				id		=	dao.insertIntoDb(bean,user);
				
				String discountHeaderId="";
				discountHeaderId = dao.getDiscountHeaderIdBasedOnBillNo(patientId,episodeId,billNo);
				
				if(id!=null && !id.equals("")){
					bean.setReceiptId(id);
					AuthorizeHeaderTbl aheader = new AuthorizeHeaderTbl();
					aheader.setAuthorizeHeaderId(AuthenticatedId);
					bean.setAuthorizeHeaderTbl(aheader);
					boolean updateflag=util.update(bean);
					if(payModeTblLength >= 2 ){
						for(int i=2; i<=payModeTblLength;i++){
							PaymentInvoiceVO	paymentVO2	=	new PaymentInvoiceVO();
							MultiModePaymentDetailsTbl multiModePay		=	new MultiModePaymentDetailsTbl();
							MasterPaymentModeTbl		payMode			=	new  MasterPaymentModeTbl();
							Double	amt			=	0.0;
							paymentVO2.setPatientId(patientId);
							paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							paymentVO2.setGenerateDate(resultDate);
							paymentVO2.setPayingAmount(payingAmount);
							paymentVO2.setDisAmount(0.0);//discount is zero in dz
							paymentVO2.setDisByService(0.0);
							paymentVO2.setPatientCategoryCode(patCategoryId);
							paymentVO2.setEpisodeId(episodeId);
							paymentVO2.setUserName(userBy);
							paymentVO2.setIpNumber(util.getClientIpAddress(request));
							if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
								if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001")){//cash
									int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
									paymentVO2.setGlAccount(patPayGlAccCode);
									amt				=	Double.parseDouble(request.getParameter("amt"+i));
									paymentVO2.setAmountByPayMode(amt);
									paymentReceiptAmt=paymentReceiptAmt+amt;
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
									paymentReceiptAmt=paymentReceiptAmt+amt;
									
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
									}else{
										multiModePay.setMasterBankTbl(null);
									}
								}else{
									int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
									paymentVO2.setGlAccount(patPayGlAccCode);
									amt				=	Double.parseDouble(request.getParameter("amt"+i));
									paymentVO2.setAmountByPayMode(amt);
									paymentReceiptAmt=paymentReceiptAmt+amt;
									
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
									}else{
										multiModePay.setCardHolderName(null);
									}
									if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
										multiModePay.setCardNo(request.getParameter("cardNumber"+i));	
									}else{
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
									if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
										multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
									}
									else{
										multiModePay.setChequeNeftRno(null);
									}
								}
								multiModePay.setAmount(amt);
								multiModePay.setGeneratedBy(genBy);
								multiModePay.setGeneratedDate(resultDate);
								payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
								multiModePay.setMasterPaymentModeTbl(payMode);
							}
							dzUnAuthList.add(paymentVO2);
							payModeList.add(multiModePay);
						}
					}
					MultiModePaymentDetailsTbl	mbean	=	new MultiModePaymentDetailsTbl();
					if(payModeList.size()>0){
						
						Iterator<MultiModePaymentDetailsTbl> payModeIt	=	payModeList.iterator();
						while(payModeIt.hasNext()){
							mbean	=	payModeIt.next();
							mbean.setPaymentDetailsTbl(bean);
							playflag = util.save(mbean);
						}
					}
					if(playflag){
						PatientPaymentHeaderTbl phead = new PatientPaymentHeaderTbl();
						phead = dao.selectPaymentHeader(billNo);
						phead.setBillNo(billNo);
						phead.setGeneratedBy(genBy);
						phead.setGeneratedDate(resultDate);
						phead.setGenerateTime(cal.getTime());
						if(totamount==(disAmount+payingAmount)){
							phead.setBillstatus("closed");
						}
						else{
							phead.setBillstatus("pending");
						}
						Double TotalPayAmount = dao.TotalPayamount(billNo,user);
						
						Double FinalPaidAmount =0.0;
						if(TotalPayAmount>0 ){
							FinalPaidAmount = payingAmount+TotalPayAmount;
							phead.setAmountReceived(FinalPaidAmount);
						}
						else{
							phead.setAmountReceived(payingAmount);
						}
						util.update(phead);
						if(discountHeaderId!=null){
							DiscountHeaderTbl discHeader= new DiscountHeaderTbl();
							discHeader=dao.selectDiscountBean(discountHeaderId);
							discHeader.setGeneratedBy(genBy);
							discHeader.setGeneratedDate(resultDate);
							discHeader.setGeneratedDate(cal.getTime());
							discHeader.setDiscountId(discountHeaderId);
							PaymentDetailsTbl pdtls = new PaymentDetailsTbl();
							pdtls.setReceiptId(id);
							discHeader.setPaymentDetailsTbl(pdtls);
							PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
							if(billNo!=null && !billNo.equals("")){ 
								payHead.setBillNo(billNo);
							}
							else{//need to implement failed status
								payHead.setBillNo("0");
							}
							discHeader.setPatientPaymentHeaderTbl(payHead);
							
							util.update(discHeader);
							}
							if(disAmount>0){
								DiscountHeaderTbl discheader = new DiscountHeaderTbl();
								String discid="";
								discid = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());	
								discheader.setDiscountId(discid);
								discheader.setTotalDiscountAmount(disAmount);
								discheader.setGeneratedBy(genBy);
								discheader.setGeneratedDate(resultDate);
								discheader.setGeneratedTime(cal.getTime());
								discheader.setPatientDetailsTbl(pat);
								discheader.setEpisodeDetailsTbl(epi);
								PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
								if(billNo!=null && !billNo.equals("")){ 
									payHead.setBillNo(billNo);
								}
								else{//need to implement failed status
									payHead.setBillNo("0");
								}
								discheader.setPatientPaymentHeaderTbl(payHead);
								if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
									discheader.setAuthorisedBy(request.getParameter("authenticatedBy"));
								}
								discheader.setBillFlag("outstandingdiscount");
								PaymentDetailsTbl phdls = new PaymentDetailsTbl();
								phdls.setReceiptId(id);
								discheader.setPaymentDetailsTbl(phdls);
								boolean flag  			= 	util.save(discheader);
								if(flag) {
									util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),discid);						
								}
							}
						}
					}
					if(playflag){
						autheader = new AuthorizeHeaderTbl();
						autheader =dao.selectAuthBean(AuthenticatedId);
						autheader.setAuthorizeHeaderId(AuthenticatedId);
						if(autheader!=null && !autheader.equals("")){
							if(AuthenticatedId!=null && !AuthenticatedId.equals("")){
								Double TotalPayAmount = dao.TotalAuthAmount(AuthenticatedId,user);
								Double FinalAuthAmount =0.0;
								if(TotalPayAmount>0){
									if(disAmount>0){
										FinalAuthAmount = TotalPayAmount-payingAmount-disAmount;
										autheader.setAuthorizeAmount(FinalAuthAmount);
									}
									else{
										FinalAuthAmount = TotalPayAmount-payingAmount;
										autheader.setAuthorizeAmount(FinalAuthAmount);
									}
								}else{
									autheader.setAuthorizeAmount(0.0);
								}
							}
						}
						PaymentDetailsTbl paymentTable = new PaymentDetailsTbl();
						paymentTable.setReceiptId(id);
						autheader.setPaymentDetailsTbl(paymentTable);
						PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
						if(billNo!=null && !billNo.equals("")){ 
							payHead.setBillNo(billNo);
						}else{//need to implement failed status
							payHead.setBillNo("0");
						}
						autheader.setPatientPaymentHeaderTbl(payHead);
						autheader.setAuthorizeDate(resultDate);
						autheader.setAuthorizeTime(resultDate);
						autheader.setAuthorizeBy(genBy);
						util.update(autheader);
						if(authAmount>0){
							AuthorizeDetailsTbl authDet = new AuthorizeDetailsTbl();
							PaymentDetailsTbl pdt = new PaymentDetailsTbl();
							pdt.setReceiptId(id);
							authDet.setPaymentDetailsTbl(pdt);
							authDet.setAuthorizeHeaderTbl(autheader);
							authDet.setSecondamount(authAmount);
							authDet.setAmount(totamount);
							util.save(authDet);
						}
						ArrayList list2 = new ArrayList();
						ArrayList list3 = new ArrayList();
						String authPaymentMode="";
						bean.setPartialAuthAmt(Double.parseDouble(request.getParameter("authAmt"))-paymentReceiptAmt);
						util.update(bean);
						
						if(request.getParameter("authPaymentMode")!=null && !request.getParameter("authPaymentMode").equals("")){
							authPaymentMode		=	request.getParameter("authPaymentMode");
							temp = dao.printForPharmacyStockIssue(bean.getPatientPaymentHeaderTbl().getBillNo(), genBy, request.getRealPath("/"),autheader.getAuthorizeHeaderId(),request,paymentReceiptAmt,bean.getReceiptId(),EmpCode);
						}else{
							temp = dao.printOutPatientReceiptAuthorize1(bean,list2,list3,totamount,payingAmount,disAmount,authAmount,request);
						}
						request.setAttribute("status","Payment Done Successfully");
						success	=	"success";
						if(temp !=null && !temp.equals("") ){
							if(patRecIdList!=null && !patRecIdList.equals("")){
								patRecIdList	=	patRecIdList.append("@"+temp);
							}else{
								patRecIdList 	= new StringBuffer();
								patRecIdList	=	patRecIdList.append(temp);
							}
						}	
						while(serList.hasNext()){
							EpisodeServiceRenderedTbl psdVO =	(EpisodeServiceRenderedTbl)serList.next();
							psdVO.setAuthorizeFlag((byte)1);
							util.update(psdVO);
						}
					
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
		return mapping.findForward("success");
	}
	
	public String printOutPatientReceipt(PaymentDetailsTbl pbean,ArrayList finalList,Double oustandAmt,HttpServletRequest request) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		String	patientId	=	"";
		String	episodeId	=	"";
		String	patientName	=	"";
		String	age			=	"";
		String	gender		=	"";
		String	consultingDr=	"";
		String	discVal		=	"";
		String	paymentMode	=	"";
		String	netAmtVal	=	"";
		Double	totamt		=	0.00;
		String 	phone		=	"";
		String 	receiptId	=	"";
		String 	email		=	"";
		String 	hsno		=	"";
		String	location	=	"";
		String	city		=	"";
		String	date		=	"";
		String	time		=	"";
		String department	=	"";
		String  referrelSource  =  	"";
		String  refSourceName	=  	"";
		try{
			HttpSession session 	=	request.getSession(false);
			session.setAttribute("printPatientId", pbean.getReceiptId());
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			pat							=	(PatientDetailsTbl)dao.getPatientDetails("PatientDetailsTbl", "patientId", pbean.getPatientDetailsTbl().getPatientId());
			if(pbean.getPatientDetailsTbl()!=null){
				patientId		=		pbean.getPatientDetailsTbl().getPatientId();
			}
			if(pbean.getEpisodeDetailsTbl()!=null){
				episodeId		=		pbean.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(pbean.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && pbean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= pbean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(pbean.getEpisodeDetailsTbl().getRefDoctor()!=null && !pbean.getEpisodeDetailsTbl().getRefDoctor().equals("")) {
				refSourceName		= pbean.getEpisodeDetailsTbl().getRefDoctor();
			}
			if(pbean.getReceiptId()!=null && !pbean.getReceiptId().equals("")){
				receiptId		=		pbean.getReceiptId();
			}
			if(pbean.getAge()!=null && !pbean.getAge().equals("")){
				age				=		pbean.getAge();
			}
			if(pbean.getPatientName()!=null && !pbean.getPatientName().equals("")){
				patientName		=		pbean.getPatientName();
			}
			if(pbean.getGender()!=null && !pbean.getGender().equals("")){
				gender			=		pbean.getGender();
			}
			if(pbean.getMasterPaymentModeTbl()!=null && pbean.getMasterPaymentModeTbl().getPaymentModeDesc()!=null && !pbean.getMasterPaymentModeTbl().getPaymentModeDesc().equals("")){
				paymentMode		=		pbean.getMasterPaymentModeTbl().getPaymentModeDesc();
			}
			if(pat.getMobile()!=null && !pat.getMobile().equals("")){
				phone			=		pat.getMobile();
			}
			if(pat.getEmail()!=null && !pat.getEmail().equals("")){
				email			=		pat.getEmail();
			}
			if(pbean.getConsultingDr()!=null && !pbean.getConsultingDr().equals("")){
				consultingDr	=		pbean.getConsultingDr();
			}
			if(pat.getCorrHsno()!=null && !pat.getCorrHsno().equals("")){
				hsno			=		pat.getCorrHsno();
			}
			if(pat.getCorrStreet()!=null && !pat.getCorrStreet().equals("")){
				location		=		pat.getCorrStreet();
			}
			if(pat.getCorrCity()!=null && !pat.getCorrCity().equals("")){
				city			=		pat.getCorrCity();
			}
			
			discVal 					= 	util.getDiscountAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
			if(discVal!=null && !discVal.equals("")){
				
			}else{
				discVal = "0.0";
			}
			netAmtVal 				= 	util.getPaidAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
			totamt					=	Double.parseDouble(netAmtVal) + oustandAmt;
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf		=   new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
			date				=		sdf.format(resultDate);
			time				=		sdf1.format(resultDate);
			if(finalList!=null){
				Iterator it=finalList.iterator();
				int i=0;
				while(it.hasNext() && i==0){
					i++;
					PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
					if(payBean.getDepartment()!=null && !payBean.getDepartment().equals("")){
						
						department	=	payBean.getDepartment();
					}
				}	
			}
			
			//pdf code
			
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/Payment"+pbean.getReceiptNo()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			Paragraph pForm			=	new Paragraph("OUT PATIENT- CASH BILL CUM RECEIPT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
	        document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			Paragraph a1 =	new Paragraph("UHID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a2 =	new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a3 =	new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a4 =	new  Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			Paragraph b1 =new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b2 =new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b3 =new  Paragraph("Age/Sex :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b4 =new  Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			Paragraph c1 =new  Paragraph("Patient Address :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c2 =new  Paragraph(""+hsno,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c3 =new  Paragraph("Payer :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c4 =new  Paragraph(""+paymentMode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			Paragraph c11 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c12 =new  Paragraph(""+location,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c13 =new  Paragraph("DATE &TIME:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c14 =new  Paragraph(""+date+"@"+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(c11);
			table.addCell(c12);
			table.addCell(c13);
			table.addCell(c14);
			if(city!=null && !city.equals("")){
				Paragraph c21 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph c22 =new  Paragraph(""+city,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph c23 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph c24 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				table.addCell(c21);
				table.addCell(c22);
				table.addCell(c23);
				table.addCell(c24);
			}
			Paragraph d1 = new Paragraph("Patient Phone :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d2 =new  Paragraph(""+phone,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d3 = new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph d4 = new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(d1);
			table.addCell(d2);
			table.addCell(d3);
			table.addCell(d4);
			Paragraph e1 =new  Paragraph("Mail Id :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e2 =new  Paragraph(""+email,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e3 = new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e4 = new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(e1);
			table.addCell(e2);
			table.addCell(e3);
			table.addCell(e4);
			Paragraph f1 =new  Paragraph("Consultant Dr :",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph f2 =new  Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph f3 =new  Paragraph("Department:",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph f4 =new  Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(f1);
			table.addCell(f2);
			table.addCell(f3);
			table.addCell(f4);
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p31);
				table.addCell(p32);
			}
			document.add(table);
			document.add(new Paragraph("______________________________________________________________________"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("______________________________________________________________________"));
			float[] widthsDR={0.15f,0.55f,0.15f};
			PdfPTable table1 = new PdfPTable(widthsDR);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			Paragraph k1 = new Paragraph("SL.NO",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			Paragraph k2 = new Paragraph("DESCRIPTION",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			Paragraph k3 = new Paragraph("AMOUNT ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			table1.addCell(k1);
			table1.addCell(k2);
			table1.addCell(k3);
			document.add(table1);
			document.add(new Paragraph("______________________________________________________________________"));
			PdfPTable table11 = new PdfPTable(widthsDR);
			table11.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table11.setWidthPercentage(100);
			ArrayList list	=	null;
			int sno=1;
			
				if(finalList!=null){
					Iterator it=finalList.iterator();
					String materialTemp		=	"";
					while(it.hasNext()){
						PaymentDetailsTbl payBean=(PaymentDetailsTbl)it.next();
						
						if(materialTemp!=payBean.getMaterialId()){
							materialTemp	=	payBean.getMaterialId();
							Paragraph l11 = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							Paragraph l12 = new Paragraph(""+payBean.getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
							Paragraph l13 = new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
							table11.addCell(l11);
							table11.addCell(l12);
							table11.addCell(l13);
						}
						double serviceprice=(payBean.getSerprice())/(payBean.getQuantity());
						double quantity=payBean.getQuantity();
						double netprice=serviceprice*quantity;
			
						Paragraph l1 = new Paragraph(""+sno,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph l2 = new Paragraph(""+payBean.getSerName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						Paragraph l3 = new Paragraph(""+df.format(netprice),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
						table11.addCell(l1);
						table11.addCell(l2);
						table11.addCell(l3);
						sno++;
					}
				}
			document.add(table11);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("______________________________________________________________________"));
			float[] widthsDR1={0.401f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widthsDR1);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			Paragraph m1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph m2 =new  Paragraph("TOTAL BILL AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			Paragraph m3 =new  Paragraph(""+df.format(totamt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			document.add(table2);
			document.add(new Paragraph("______________________________________________________________________"));
			PdfPTable table21 = new PdfPTable(widthsDR1);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			Paragraph n1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n2 =new  Paragraph("DISCOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			Paragraph n3 =new  Paragraph(""+df.format(Double.parseDouble(discVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			table21.addCell(n1);
			table21.addCell(n2);
			table21.addCell(n3);
			Paragraph o1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph o2 =new  Paragraph("NET PAYABLE",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			Paragraph o3 =new  Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			table21.addCell(o1);
			table21.addCell(o2);
			table21.addCell(o3);
			String	receiptAmt	=	"";
			Paragraph p1 =new  Paragraph("Received with Thanks From "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p2 =new  Paragraph("RECEIPT",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			Paragraph p3 =new  Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			table21.addCell(p1);
			table21.addCell(p2);
			table21.addCell(p3);
			//cheque
			
			Double d			=			Double.parseDouble(netAmtVal);
			Long  roundAmt		=			Math.round(d);
			String st			=			String.valueOf(roundAmt);
			int roundAmt1		=			Integer.parseInt(st);
			String	convert		=			convertNumToWord(roundAmt1);
			
			convert				=	"an amount of Rs."+netAmtVal+"/- (Rupees "+convert+" only)";
			//cheque
			Paragraph q1 =new  Paragraph(""+convert,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph q2 =new  Paragraph("BILL OUTSTANDING",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			Paragraph q3 =new  Paragraph(""+df.format(oustandAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			table21.addCell(q1);
			table21.addCell(q2);
			table21.addCell(q3);
			
			ArrayList paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	dao.getPaymentModeWiseAmount(receiptId);
			Iterator it		=	paymentModeAmt.iterator();
			while(it.hasNext()){
				String	mode		=	"";
				Double	amt			=	0.00;
				Object[] obj	=	(Object[])it.next();
				if(obj.length>0 && obj[0]!=null){
					mode		=	obj[0].toString();
				}
				if(obj.length>1 && obj[1]!=null){
					amt			=	(Double)obj[1];
				}
				Paragraph s1 =new  Paragraph(""+mode+":"+amt,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s3 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				table21.addCell(s1);
				table21.addCell(s2);
				table21.addCell(s3);
			}
			document.add(table21);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPTable table22 = new PdfPTable(widthsDR1);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			String EmpCode="";
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user1!=null){
				EmpCode=user1.getEmpDetailsTbl().getEmpCode();
			}
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());
			Paragraph r1 =new  Paragraph("E&OE",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return pbean.getReceiptId();
	}
	
	public void printInPatientAdvanceReceipt(PaymentDetailsTbl bean	, HttpServletRequest request){
		
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String	success		=	"";
			String	patientId	=	"";
			String	episodeId	=	"";
			String	receiptId	=	"";
			String	patientName	=	"";
			String	age			=	"";
			String	gender		=	"";
			String	date		=	"";
			String	time		=	"";
			Double 	payingAmt	=	0.0;
			String	paymentMode	=	"";
			String	title		=	"";
			String	cheDDNo		=	"";
			String  referrelSource  =  	"";
			String  refSourceName	=  	"";
			String 	 chequeNeftRno  = "";
			String patid = patientId;
			String eptid = episodeId;
			int deptId2	 = 0;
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
			}
			if(bean.getPatientName()!=null && !bean.getPatientName().equals("")){
				patientName				=		bean.getPatientName();
			}
			if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getMasterTitleTbl()!=null && bean.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
				
				title					=		bean.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}if(bean.getMasterPaymentModeTbl()!=null && bean.getMasterPaymentModeTbl().getPaymentModeDesc()!=null && !bean.getMasterPaymentModeTbl().getPaymentModeDesc().equals("")){
				paymentMode				=		bean.getMasterPaymentModeTbl().getPaymentModeDesc();
			}
			if(bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(bean.getEpisodeDetailsTbl().getRefDoctor()!=null && !bean.getEpisodeDetailsTbl().getRefDoctor().equals("")) {
				refSourceName		=bean.getEpisodeDetailsTbl().getRefDoctor();
			}
			payingAmt					=	bean.getPayingAmount();
			long serverTime				=		System.currentTimeMillis();
			java.util.Date	resultDate	=		new java.util.Date(serverTime);
			SimpleDateFormat 	sdf		=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new	SimpleDateFormat("HH:mm");
			date						=	sdf.format(resultDate);
			time						=	sdf1.format(resultDate);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/Payment"+bean.getReceiptId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
		
		// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
				        EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
					    if(episodeDetailsTbl!=null){
							deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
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
				    	Image qrimgH;
				    	int dept=1525;
					    if(deptId2 == dept ) {    
					 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			            }else{
			            	qrimgH = Image.getInstance(request.getRealPath("/")+ "/images/Print_logos/logoAndAddress.png");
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
			//document.add(new Paragraph("\n"));
			Paragraph pForm;
			if((bean.getPaymentType().equals("IPRC"))) {
				pForm			=	new Paragraph("PAID RECEIPT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				pForm			=	new Paragraph("AMOUNT DEPOSIT-RECEIPT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));     	
			}
			
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(tableBar);
			document.add(pForm);
	      //  document.add(new Paragraph("\n"));
	        document.add(new Paragraph("______________________________________________________________________"));
			document.add(new Paragraph("\n"));
			float[] widths={0.24f,0.38f,0.24f,0.35f};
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
			Paragraph b1 =	new Paragraph("UHID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b2 =	new  Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b3 =	new Paragraph("Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph b4 =	new  Paragraph(""+date+" & "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(b1);
			table.addCell(b2);
			table.addCell(b3);
			table.addCell(b4);
			
			String	mode		=	"";
			String refNum="";
			String bankNme="";
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList<MultiModePaymentDetailsTbl>();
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
			
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p31);
				table.addCell(p32);
			}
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
			
			Paragraph s03 = null;
			Paragraph s04 = null;
			Paragraph s07 = null;
			Paragraph s08 =	null;
			if(paymentModeAmt!=null && paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				if(mode.equalsIgnoreCase("CHEQUE")){
				     s03 =new  Paragraph("Bank Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s04 =new  Paragraph("Cheque No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s07 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s08 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				}else{
					 s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				}
				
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
				String bankName		=	"";
				String cardType		=	"";
				String batchNo		=	"";
				String appNo		=	"";
				String refNumb		=	"";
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
				if(multiMode.getMasterBankTbl()!=null){
					bankName	=	multiMode.getMasterBankTbl().getBankName();
				}
				if(multiMode.getCardType()!=null && !multiMode.getCardType().equals("")){
					cardType	=	multiMode.getCardType();
				}
				if(multiMode.getBatchNo()!=null && !multiMode.getBatchNo().equals("")){
					batchNo		=	multiMode.getBatchNo();
				}
				if(multiMode.getApprovalNo()!=null && !multiMode.getApprovalNo().equals("")){
					appNo		=	multiMode.getApprovalNo();
				}
				if(multiMode.getChequeNeftRno()!=null && !multiMode.getChequeNeftRno().equals("")){
					refNumb = multiMode.getChequeNeftRno();
				}
				Paragraph s11 =new  Paragraph(""+mode1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s13 = null;
				Paragraph s14 = null;
				Paragraph s17 = null;
				Paragraph s18 = null;
				if(mode.equalsIgnoreCase("CHEQUE")){
					 s13 =new  Paragraph(""+bankName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s14 =new  Paragraph(""+refNumb,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s17 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s18 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				}else{
					 s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				}
				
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
			String EmpCode=""; String EmpName="";
			HttpSession userSession	=	request.getSession(false);
    		UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
    		if(user1!=null){
    			EmpCode=user1.getEmpDetailsTbl().getEmpCode();
    			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null) {
    				EmpName = user1.getEmpDetailsTbl().getFirstName();
    			}
    			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null) {
    				EmpName = EmpName+" "+user1.getEmpDetailsTbl().getMiddleName();
    			}
    			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null) {
    				EmpName = EmpName+" "+user1.getEmpDetailsTbl().getLastName();
    			}
    		}
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());
			Paragraph e1 =	new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e2 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e3 =	new  Paragraph(""+EmpCode+"-"+EmpName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			e3.setAlignment(Paragraph.ALIGN_RIGHT);
			table2.addCell(e1);
			table2.addCell(e2);
			table2.addCell(e3);
			document.add(table2);
			
			Paragraph e4 =	new  Paragraph("NOTE : Any refund after the settlement of Finalbill will be refunded through Cheque/NEFT within 7 Bank working days.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(e4);
			 
			Paragraph a = new Paragraph("GST NO : 36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			document.add(a);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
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
    
    public ActionForward outPatient(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
       	
       	String success										=	"";
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session							=	request.getSession(false);
				PaymentDetailsTbl pbean						=	(PaymentDetailsTbl)form;
				PatientDetailsTbl pat						=	null;
				EpisodeDetailsTbl epd						=	null;
				ArrayList list								=	new ArrayList();
				ArrayList payList 							= 	new ArrayList();
				ArrayList paySerList 						= 	new ArrayList();
				ArrayList apporList 						= 	new ArrayList();
				ArrayList serList1 							= 	new ArrayList();
				ArrayList serviceRenList 					=  	new ArrayList();
				ArrayList<Integer>   renderIdList			=	new ArrayList<Integer>();
				boolean appStatus 							=	false;
				boolean flagdue								=	false;
				boolean flag								=	false;
				boolean partialStatus						=	false;
				boolean multimodeflag 						= 	false;
				Double authAmount							= 	0.00;
				double finalTotalAmount						= 	0.00;
				double payingAmount							=	0.00;
				double amount								=	0.00;
				double dueAmount							=	0.00;
				double depositAmount						=	0.00;
				double discsAmount							= 	0.00;
				Double amountdue							=	0.00;
				Double finaltotalbill                       =	0.00;
				double amountPaid							=	0.00;
				Double discount								=	0.00;
				double amountPaids 							=	0.00;
				String patientname							=	"";
				String paymentType							=	"";
				String depositType							=	"";
				String patientType							= 	"";
				String episodeType 							= 	"";
				String receiptno							=	"";
				String receiptStatus 						= 	"";
				String patientId							=	"";
				String episodeId							=	"";
				String userBy								=	"";
				String genBy								=	"";
				String authId								=	"";
				String id									=	"";
				String opid 								=	"";
				String discountHeaderId						=	"";
				String depositId							=	"";
				byte[] barcode1;
				String barcode                             	= null;
		        String barCodeConvert                       = null;
				int fullPayment								=	0;
				long serverTime 							=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 					=	new java.util.Date(serverTime);
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId				=	request.getParameter("patientId");
					pat						=	new PatientDetailsTbl();
					pat.setPatientId(patientId);
					pbean.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId				=	request.getParameter("episodeId");
					epd						=	new EpisodeDetailsTbl();
					epd.setEpisodeId(episodeId);
					pbean.setEpisodeDetailsTbl(epd);
				}
				if(request.getParameter("dueAmount")!=null && !request.getParameter("dueAmount").toString().equals("")){
					amountdue							= 	Double.parseDouble(request.getParameter("dueAmount"));
				}
				if(request.getParameter("amount")!=null && !request.getParameter("amount").toString().equals("")){
					finaltotalbill                      =   Double.parseDouble(request.getParameter("amount")); 
				}
				if(request.getParameter("totalBillAmount") != null && !request.getParameter("totalBillAmount").equals("")){
					finalTotalAmount					=	Double.parseDouble(request.getParameter("totalBillAmount"));	
				}
				if(request.getParameter("outamt")!= null && !request.getParameter("outamt").equals("")){
					 authAmount							= 	Double.parseDouble(request.getParameter("outamt"));
				}
				if(request.getParameter("patientType")!= null && !request.getParameter("patientType").equals("")){
					patientType 						= 	request.getParameter("patientType");
					pbean.setPatientType(patientType);
				}
				if(request.getParameter("episodeType")!= null && !request.getParameter("episodeType").equals("")){
					episodeType							=	request.getParameter("episodeType");
				}
				if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
					patientname							=	request.getParameter("patientName");
					pbean.setPatientName(patientname);
				}
				if(request.getParameter("payingAmount")!=null && !request.getParameter("payingAmount").equals("")){
					payingAmount						=	Double.parseDouble(request.getParameter("payingAmount"));
					pbean.setTotalAmount(payingAmount);
				}
				pbean.setIpAddress(util.getClientIpAddress(request));
				if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
					amount								=	Double.parseDouble(request.getParameter("amount")); //billamount
				}
				if(request.getParameter("dueAmount")!=null && !request.getParameter("dueAmount").equals("")){
					dueAmount							=	Double.parseDouble(request.getParameter("dueAmount"));	
				}
				//is patientApported or not
				if(patientType!=null && !patientType.equals("") && !patientType.equals("CASH")){
					appStatus 							=	dao.isApportionmentDone(patientId, episodeId);
				}
				if(request.getParameter("depositAmt")!=null && !request.getParameter("depositAmt").equals("")){
					depositAmount 						=	Double.parseDouble(request.getParameter("depositAmt"));
				}
				if(request.getParameter("lessDiscount")!=null && !request.getParameter("lessDiscount").equals("")){
					discsAmount 						=	Double.parseDouble(request.getParameter("lessDiscount"));
				}
				if(request.getParameter("paymentType")!=null && !request.getParameter("paymentType").equals("")){
					paymentType							=	request.getParameter("paymentType");
				}
				if(request.getParameter("fromDepositAmount")!= null && !request.getParameter("fromDepositAmount").equals("")){
					depositType 						=	request.getParameter("fromDepositAmount");
				}
				if(request.getParameter("amountPaid")!= null && !request.getParameter("amountPaid").equals("")){
					amountPaid 							=	Double.parseDouble(request.getParameter("amountPaid"));	
				}
				amountPaids 	= payingAmount+amountPaid;
				if(payingAmount==dueAmount){
					fullPayment	=	1;
				}
				if(finalTotalAmount == payingAmount){
					flagdue		=	true;
				}
				if(authAmount==0.0){
					flag 		=	true;
				}
				Calendar cal 			= 	Calendar.getInstance();
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					userBy				=	user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				//Saving Privilege card discount Added this logic for CHARNOCK Project
				if(request.getParameter("isPrivilegeDisc")!= null && request.getParameter("isPrivilegeDisc").equals("1")){
					DiscountHeaderTbl discBean = null;
					DiscountServiceDetailsTbl discServBean = null;
					MasterMaterialGroupSpTbl  maGroup = null;
					MsMatServiceHeaderSpTbl	service = null;
					EpisodeServiceRenderedTbl epiServbean = null;
					int discServicesTblLength = 0;
					double discAmt = 0;
					double discPercentage = 10;
					double servicePrice = 0;
					String servRendIds = "";
					String discId = null;
					boolean discFlag = false;
					if(request.getParameter("materialIdsTblLength")!= null && !request.getParameter("materialIdsTblLength").equals("")){
						discServicesTblLength = Integer.parseInt(request.getParameter("materialIdsTblLength"));
					}
					if(discServicesTblLength>0){
						discBean = new DiscountHeaderTbl();
						discBean.setPatientDetailsTbl(pat);
						discBean.setEpisodeDetailsTbl(epd);
						discBean.setTotalDiscountAmount(discsAmount);				
						discBean.setAuthorisedBy("Directors");
						discBean.setAuthorisedUser(genBy);
						discBean.setRemarks("Patient privilege card discount");
						discBean.setIsMultipleDiscount((byte)0);
						discBean.setDiscountOn("TBA");
						discBean.setBillFlag("prebill");
						discBean.setGeneratedBy(genBy);
						discBean.setGeneratedDate(resultdate);
						discBean.setGeneratedTime(resultdate);
						synchronized (this) {
							discId = util.getCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId());				
							discBean.setDiscountId(discId);
							discFlag = util.save(discBean);
							if(discFlag){
								util.updateCurrentRunningNumber(1029,year,user.getMasterServiceEntityTbl().getServiceEntityId(),discId);
							}
						}
					}
					for (int i = 1; i <= discServicesTblLength; i++) {
						if(discFlag){
							if(request.getParameter("billHeadsId"+i)!=null && request.getParameter("billHeadsId"+i).equals("8")){
								//Discount is applicable only on Investigations
								discServBean = new DiscountServiceDetailsTbl();
								discServBean.setDiscountHeaderTbl(discBean);
								if(request.getParameter("matGrpId"+i)!=null && !request.getParameter("matGrpId"+i).equals("")){
									maGroup	= new MasterMaterialGroupSpTbl();
									maGroup.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrpId"+i)));
									discServBean.setMasterMaterialGroupSpTbl(maGroup);
								}
								if(request.getParameter("materialServiceId"+i)!=null && !request.getParameter("materialServiceId"+i).equalsIgnoreCase("")){
									service	=	new	MsMatServiceHeaderSpTbl();
									service.setMaterialServiceSpId(request.getParameter("materialServiceId"+i));
									discServBean.setMsMatServiceHeaderSpTbl(service);
								}
								if(request.getParameter("servRendId"+i)!=null && !request.getParameter("servRendId"+i).equals("")){
									epiServbean = new EpisodeServiceRenderedTbl();
									epiServbean.setServiceRenderedId(Integer.parseInt(request.getParameter("servRendId"+i)));
									discServBean.setEpisodeServiceRenderedTbl(epiServbean);
									if(servRendIds.equals("")){
										servRendIds = request.getParameter("servRendId"+i);
									}else{
										servRendIds = servRendIds+","+request.getParameter("servRendId"+i);
									}
								}
								discServBean.setDiscountPercentage(discPercentage);//10% discount static for Privilege card holders 
								if(request.getParameter("servicePrice"+i)!=null && !request.getParameter("servicePrice"+i).equals("")){
									servicePrice = Double.parseDouble(request.getParameter("servicePrice"+i));
								}
								discAmt = (servicePrice*discPercentage)/100;//10% discount static for Privilege card holders
								discServBean.setDiscountAmount(discAmt);
								util.save(discServBean);
							}
						}//if
					}//for
					if(discFlag){
						dao.updateDiscFlagInEpiServRendTbl(servRendIds,discId);
					}
				}
				
				list									= 	dao.selectFromDbForPrint(pbean,patientId,id,patientType,appStatus);
				Iterator iterator 						= 	list.iterator();
				PaymentDetailsTbl outpatientbean 		=	null;
			
				while(iterator.hasNext()){	
					outpatientbean 						= 	(PaymentDetailsTbl)iterator.next();
					request.setAttribute("FormBean", outpatientbean);
					break;
				}
				serviceRenList 			 				= 	dao.selectFromDbForEpisodeRender(patientId,episodeId,patientType,appStatus);
				request.setAttribute("finallist",serviceRenList);
				request.setAttribute("payingAmount",payingAmount);
				request.setAttribute("dueAmount",dueAmount);
				request.setAttribute("discsAmount",discsAmount);
				request.setAttribute("authAmount",authAmount);
				request.setAttribute("patientType",patientType);
				//list if apportionment is done
				Iterator itList 				= serviceRenList.iterator();
				ArrayList<Integer> serIdList	= new ArrayList<Integer>();
				while(itList.hasNext()){
					EpisodeServiceRenderedTbl epTbl = (EpisodeServiceRenderedTbl)itList.next();
					serIdList.add(epTbl.getServiceRenderedId());
				}
				if(appStatus){
					partialStatus 	= dao.updatePartialFlag(patientId, episodeId, serIdList);
					apporList 		= dao.getPatientApportionmentList(patientId, episodeId, serIdList);
				}
				opid 					= 	dao.getInvoiceNo(user);
				depositId				=	dao.getDepositId(patientId);
				discountHeaderId 		=	dao.getDiscountHeaderId(patientId,episodeId);
				
				Iterator serList 		= 	serviceRenList.iterator();
				if(flag){
					id		=	dao.insertIntoDb(pbean,user);
					
					PatientPaymentHeaderTbl pheader =	null;
					if(opid!=null && !opid.equals("")){
						
						pheader = new PatientPaymentHeaderTbl();
						pheader.setBillNo(opid);
						pheader.setPatientDetailsTbl(pat);
						pheader.setEpisodeDetailsTbl(epd);
						pheader.setTotalBillAmount(amount);
						pheader.setAmountReceived(payingAmount);
						pheader.setGeneratedBy(genBy);
						pheader.setGeneratedDate(resultdate);
						pheader.setGenerateTime(cal.getTime());
						pheader.setBillstatus("closed");
						util.save(pheader);
						if(appStatus){
							PaymentServiceDetailsTbl psdt		=	null;
							PatientPaymentHeaderTbl payHead		=	null;
							int k =1;
							Iterator appRenderList 				= 	apporList.iterator();
							while(appRenderList.hasNext()){
								PatientPaymentApportionmentTbl psdVO	=	(PatientPaymentApportionmentTbl)appRenderList.next();
								psdt								 	=	new PaymentServiceDetailsTbl();
								psdt.setEpisodeServiceRenderedTbl(psdVO.getEpisodeServiceRenderedTbl());
								psdt.setEpisodeDetailsTbl(psdVO.getEpisodeDetailsTbl());
								psdt.setPatientDetailsTbl(psdVO.getPatientDetailsTbl());
								psdt.setLineItemNo(k);
								psdt.setPayAmount(psdVO.getPatientContribution());
								psdt.setGeneratedBy(genBy);
								psdt.setGeneratedDate(resultdate);
								psdt.setGeneratedTime(cal.getTime());
								payHead=new PatientPaymentHeaderTbl();
								payHead.setBillNo(opid);
								psdt.setPatientPaymentHeaderTbl(payHead);
								util.save(psdt);
								k++;
							}
						}else{
							PaymentServiceDetailsTbl psdt		=	null;
							PatientPaymentHeaderTbl payHead		=	null;
							int k =1;
							Iterator renderList 			= 	serviceRenList.iterator();
							while(renderList.hasNext()){
								Integer cqty			=	null;
								int confirmqty 			= 	0;
								double serviceamt 		= 	0.00;
								double payamt 			=	0.00;
								EpisodeServiceRenderedTbl psdVO =	(EpisodeServiceRenderedTbl)renderList.next();
								psdt							=	new PaymentServiceDetailsTbl();
								psdt.setEpisodeServiceRenderedTbl(psdVO);
								psdt.setEpisodeDetailsTbl(psdVO.getEpisodeDetailsTbl());
								psdt.setPatientDetailsTbl(psdVO.getPatientDetailsTbl());
								psdt.setLineItemNo(k);
								payHead=new PatientPaymentHeaderTbl();
								payHead.setBillNo(opid);
								psdt.setPatientPaymentHeaderTbl(payHead);
								cqty 					= 	psdVO.getQuantity();// getting Order quantity from the service rendered table.
								if(psdVO.getServicePrice()!=null && !psdVO.getServicePrice().equals("")){
									serviceamt 					= 	psdVO.getServicePrice();
								}
								if(cqty!=null && cqty!=0){
									confirmqty 				= 	cqty;
								}
								payamt 		= 	confirmqty * serviceamt;
								psdt.setPayAmount(payamt);
								psdt.setGeneratedBy(genBy);
								psdt.setGeneratedDate(resultdate);
								psdt.setGeneratedTime(cal.getTime());
								util.save(psdt);
								k++;
							}
						}
					}					
					if(id!=null && !id.equals("")){
						
						String opinvoice 	= 	"";
						String payerId		=	"";
						String payerName	=	"";
						if(request.getParameter("payerId")!=null && !request.getParameter("payerId").equals("")){
							payerId			=	request.getParameter("payerId");
							pbean.setPayerplanId(payerId);
						}
						if(request.getParameter("payerName")!=null && !request.getParameter("payerName").equals("")){
							payerName		=	request.getParameter("payerName");
						}
						PatientDetailsTbl patdt						=	new PatientDetailsTbl();
						EpisodeDetailsTbl eps						=	new EpisodeDetailsTbl();
						request.setAttribute("form",pbean);		
						pbean.setTotalAmount(payingAmount);
						pbean.setFullPayment((byte)fullPayment);	
						pbean.setReceiptId(id);
						PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
						if(opid!=null && !opid.equals("")){ 
							payHead.setBillNo(opid);
						}
						else{ // need to implement the failure status
							payHead.setBillNo("0");
						}
						//added code for Deposit type
						if(paymentType.equalsIgnoreCase("OPCS") && depositType.equalsIgnoreCase("DPST")){
							pbean.setPaymentType("DPST");
						}
						pbean.setPatientPaymentHeaderTbl(payHead);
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
						boolean pydts ;
						pydts = util.update(pbean);
						ArrayList<PaymentInvoiceVO>	dzUnAuthList				=	new		ArrayList<PaymentInvoiceVO>();
						ArrayList<MultiModePaymentDetailsTbl>	payModeList		=	new		ArrayList<MultiModePaymentDetailsTbl>();
						Integer payModeTblLength		=	0;
						if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
								payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
						}
						String	holderName	=	"";
						String	cardNumber	=	"";
						String	bankName	=	"";
						String	cardType	=	"";
						String	batchNo		=	"";
						String  approvalNo	=	"";
						Long    tidNo		=	0l;
						if(payModeTblLength >= 2  && !paymentType.equalsIgnoreCase("OPCR")){
							PaymentInvoiceVO			paymentVO2		=	null;
							MultiModePaymentDetailsTbl	multiModePay	=	null;
							MasterPaymentModeTbl		payMode			=	null;
							for(int i=2; i<=payModeTblLength;i++){
								paymentVO2			=	new PaymentInvoiceVO();
								multiModePay		=	new MultiModePaymentDetailsTbl();
								Double	amt			=	0.0;
								paymentVO2.setPatientId(patientId);
								paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO2.setGenerateDate(resultdate);
								paymentVO2.setPayingAmount(payingAmount);
								paymentVO2.setDisAmount(0.0);//discount is zero in dz
								paymentVO2.setDisByService(0.0);
								if(outpatientbean != null && outpatientbean.getPatientDetailsTbl()!= null && outpatientbean.getPatientDetailsTbl().getMasterPatientcategoryTbl() != null
										&& outpatientbean.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId() != null)
								paymentVO2.setPatientCategoryCode(outpatientbean.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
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
									payMode				=	new  MasterPaymentModeTbl();
									payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
									multiModePay.setMasterPaymentModeTbl(payMode);
								}
								dzUnAuthList.add(paymentVO2);
								payModeList.add(multiModePay);
							}
						}
						if(payModeList.size()>0){
							MultiModePaymentDetailsTbl	bean	=	new MultiModePaymentDetailsTbl();
							Iterator<MultiModePaymentDetailsTbl> payModeIt	=	payModeList.iterator();
							while(payModeIt.hasNext()){
								bean	=	payModeIt.next();
								bean.setPaymentDetailsTbl(pbean);
								multimodeflag=util.save(bean);
							}
						}
						while(serList.hasNext()){
							EpisodeServiceRenderedTbl psdVO =	(EpisodeServiceRenderedTbl)serList.next();
							psdVO.setPaymentFlag((byte)1);
							PatientPaymentHeaderTbl payHeadNew=new PatientPaymentHeaderTbl();
							payHeadNew.setBillNo(opid);
							psdVO.setPatientPaymentHeaderTbl(payHeadNew);
							psdVO.setPartialFlag((byte)0);//for partial Flag
							util.update(psdVO);
							
							 if(psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
									//dao.createRadiologyXMLFile(psdVO);
									//xmlDao.createRadiologyXMLFile(psdVO);//commemted by ramu
								}
								//Akshat(For ordering of Laboratory services)   // lab==29   integer comparison  // Modified by RK
								ArrayList finaTestList	=	null;
								boolean panelFlag=false,testGroupFlag=false,test=false;
								if(psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==29){
									xmlDao.getLabFilteredParamList(psdVO);
									/*if(finaTestList!=null && finaTestList.size()>0){
										
										//xmlDao.createLaboratoryXMLFile(psdVO,finaTestList);
									}*/
								}
						}
					}
					if(multimodeflag){
						
						DiscountHeaderTbl discHeader	=	null;
						if(discountHeaderId!=null){
							discHeader= new DiscountHeaderTbl();
							discHeader=dao.selectDiscountBean(discountHeaderId);
							//discHeader.setDiscountId(discountHeaderId);
							//discHeader.setGeneratedBy(genBy);
							//discHeader.setGeneratedDate(resultdate);
							//discHeader.setGeneratedDate(cal.getTime());
							PaymentDetailsTbl pdtls = new PaymentDetailsTbl();
							pdtls.setReceiptId(id);
							discHeader.setPaymentDetailsTbl(pdtls);
							PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
							if(opid!=null && !opid.equals("")){ 
								payHead.setBillNo(opid);
							}
							else{//need to implement failed status
								payHead.setBillNo("0");
							}
							discHeader.setPatientPaymentHeaderTbl(payHead);
							discHeader.setBillFlag("prebill");
							util.update(discHeader);
						}
					}
					if(paymentType.equalsIgnoreCase("OPCS") && depositType.equalsIgnoreCase("DPST")){
						ArrayList depositList =	null;
						if(depositAmount>0){
							depositList = new ArrayList();
							
							depositList = dao.selectDepositBean(depositId);
							if(depositList!=null && depositList.size()>0){
								Iterator depositItr = depositList.iterator();
								while(depositItr.hasNext()){
									SplDepHeaderTbl  spdhtbl = (SplDepHeaderTbl)depositItr.next();
									spdhtbl.setUsedAmount(spdhtbl.getUsedAmount()+payingAmount);
									spdhtbl.setAvailableAmount(spdhtbl.getAvailableAmount()-payingAmount);
									util.update(spdhtbl);
									/*if(spdhtbl.getDepositedAmount()>0){
										Double dpstamount = spdhtbl.getDepositedAmount();
										Double newamount = dpstamount-payingAmount;
										spdhtbl.setDepositedAmount(newamount);
										util.update(spdhtbl);
									}*/
								}
							}
						}
					}
					ArrayList	authFinalList = new ArrayList();
					Double authDisAmt  = 0.0;
					success								=	"savesuccess";
					request.setAttribute("status","Payment Done Successfully");
					//added for patial apportionment payment 
					//check the with receiptId
					receiptStatus = dao.checkWithReceipt(id);
					request.setAttribute("receiptStatus", receiptStatus);
					request.setAttribute("apporList", apporList);
					request.setAttribute("episodeType",episodeType);
					dao.printOutPatientReceipt(pbean,list,authFinalList,payingAmount,dueAmount,authAmount,authDisAmt,request);
					dao.printOutPatientReceiptWithoutLogo(pbean,list,authFinalList,payingAmount,dueAmount,authAmount,authDisAmt,request);
					
					ArrayList<MultiModePaymentDetailsTbl> multiPaymentMode = dao.getPaymentModeObject(pbean.getReceiptId());
					request.setAttribute("multiModePaymentList", multiPaymentMode);
					if(list!=null && list.size()>0){
						Iterator it1=list.iterator();
						while(it1.hasNext()){
							
							PaymentDetailsTbl payBean1=(PaymentDetailsTbl)it1.next();
							
							if(payBean1.getMaterialServiceId().equalsIgnoreCase("DROP000021") || payBean1.getSerName().equalsIgnoreCase("DOCTOR FEES")){
								
								dao.printDoctorPrescription(pbean,list,authFinalList,payingAmount,dueAmount,authAmount,authDisAmt,request);
							}
						}	
					}
					// Likitha API Integration code Starts Here by sai sagar
					log.info(serviceRenList);
					log.info(serList);
					Map<String, List<EpisodeServiceRenderedTbl>> groupedByOrderId = new HashMap<>();
					List<Integer> serviceRenderIds=new ArrayList<>();
					Iterator renderList = serviceRenList.iterator();
					while (renderList.hasNext()) {
						EpisodeServiceRenderedTbl psdVO = (EpisodeServiceRenderedTbl) renderList.next();
						MasterMaterialGroupSpTbl masterMaterialGroupSpTbl = psdVO.getMasterMaterialGroupSpTbl();
						if (masterMaterialGroupSpTbl != null && masterMaterialGroupSpTbl.getMaterialGroupSpId() == 29
								|| "LABORATORY".equalsIgnoreCase(masterMaterialGroupSpTbl.getMaterialGroupSpDesc())) {
							String orderId = psdVO.getOrderId();
							serviceRenderIds.add(psdVO.getServiceRenderedId());
							groupedByOrderId.computeIfAbsent(orderId, k -> new ArrayList<>()).add(psdVO);
						}
					}
					log.info("service rendered Id's"+serviceRenderIds);
					if (groupedByOrderId != null && !groupedByOrderId.isEmpty()) {
						LabIntegration labIntegration = new LabIntegration();
						List<Integer> postedServiceRenderedIds = labIntegration.sendServiceRegistartionData(user, pbean, list, groupedByOrderId);
						log.info("Successfully Data Posted to Likitha API"+postedServiceRenderedIds);
						/*boolean updateServiceAvailFlag = dao.updateServiceAvailFlag(patientId, episodeId,
								postedServiceRenderedIds);
						if (updateServiceAvailFlag) {
							log.info("====Service Avail Flags updated After Posted===");
						}*/
					} else {
						log.info("Failed to Post to Likitha API == Only Lab Services !");
					}
					// Likitha API Integration code ends Here by sai sagar
				}
				// full payment if
				else{
					String payerId		=	"";
					if(request.getParameter("payerId")!=null && !request.getParameter("payerId").equals("")){
						payerId			=	request.getParameter("payerId");
						pbean.setPayerplanId(payerId);
					}
					//start of full outsatnding
					

					if(dueAmount==authAmount){
						authId		=	dao.insertIntoDb1(user);
						if(opid!=null && !opid.equals("")){
							
							boolean authFlag = false;
							PatientPaymentHeaderTbl pheader = new PatientPaymentHeaderTbl();
							pheader.setBillNo(opid);
							pheader.setPatientDetailsTbl(pat);
							pheader.setEpisodeDetailsTbl(epd);
							pheader.setTotalBillAmount(amount);
							pheader.setAmountReceived(payingAmount);
							pheader.setGeneratedBy(genBy);
							pheader.setGeneratedDate(resultdate);
							pheader.setGenerateTime(cal.getTime());
							util.save(pheader);
							if(appStatus){
								PaymentServiceDetailsTbl psdt		=	null;
								int k =1;
								Iterator appRenderList 			= 	apporList.iterator();
								while(appRenderList.hasNext()){
									PatientPaymentApportionmentTbl psdVO =	(PatientPaymentApportionmentTbl)appRenderList.next();
									psdt							=	new PaymentServiceDetailsTbl();
									psdt.setEpisodeServiceRenderedTbl(psdVO.getEpisodeServiceRenderedTbl());
									psdt.setEpisodeDetailsTbl(psdVO.getEpisodeDetailsTbl());
									psdt.setPatientDetailsTbl(psdVO.getPatientDetailsTbl());
									psdt.setLineItemNo(k);
									PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
									payHead.setBillNo(opid);
									psdt.setPatientPaymentHeaderTbl(payHead);
									psdt.setPayAmount(psdVO.getPatientContribution());
									psdt.setGeneratedBy(genBy);
									psdt.setGeneratedDate(resultdate);
									psdt.setGeneratedTime(cal.getTime());
									util.save(psdt);
									k++;
								}
							}else{
								PaymentServiceDetailsTbl psdt		=	null;
								int k =1;
								Iterator renderList 			= 	serviceRenList.iterator();
								while(renderList.hasNext()){
									EpisodeServiceRenderedTbl psdVO =	(EpisodeServiceRenderedTbl)renderList.next();
									psdt							=	new PaymentServiceDetailsTbl();
									psdt.setEpisodeServiceRenderedTbl(psdVO);
									psdt.setEpisodeDetailsTbl(psdVO.getEpisodeDetailsTbl());
									psdt.setPatientDetailsTbl(psdVO.getPatientDetailsTbl());
									psdt.setLineItemNo(k);
									PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
									payHead.setBillNo(opid);
									psdt.setPatientPaymentHeaderTbl(payHead);
									Integer cqty 					= 	psdVO.getQuantity();// getting Order quantity from the service rendered table.
									double serviceamt 				= 	0;
									if(psdVO.getServicePrice()!=null && !psdVO.getServicePrice().equals("")){
										serviceamt 					= 	psdVO.getServicePrice();
									}
									double payamt 		=	0;
									int confirmqty 		= 	0;
									if(cqty!=null && cqty!=0){
										confirmqty 				= 	cqty;
									}
									payamt 		= 	confirmqty * serviceamt;
									psdt.setPayAmount(payamt);
									psdt.setGeneratedBy(genBy);
									psdt.setGeneratedDate(resultdate);
									psdt.setGeneratedTime(cal.getTime());
									util.save(psdt);
									k++;
								}
							}
							if(authId!=null && !authId.equals("")){
								
								AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
								AuthorizeDetailsTbl authSer		=	new AuthorizeDetailsTbl();
								authHeader.setAuthorizeHeaderId(authId);
								PatientPaymentHeaderTbl pphtbl= new PatientPaymentHeaderTbl();
								pphtbl.setBillNo(opid);
								authHeader.setPatientPaymentHeaderTbl(pphtbl);
								PatientDetailsTbl patId			=	new PatientDetailsTbl();
								EpisodeDetailsTbl epdId			=	new EpisodeDetailsTbl();
								patId.setPatientId(patientId);
								authHeader.setPatientDetailsTbl(patId);	
								epdId.setEpisodeId(episodeId);
								authHeader.setEpisodeDetailsTbl(epdId);
								if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
									authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								authHeader.setAuthorizeDate(resultdate);
								authHeader.setAuthorizeTime(cal.getTime());
								authHeader.setAuthorizeAmount(authAmount);
								authFlag	=	util.update(authHeader);
								AuthorizeDetailsTbl authDet = new AuthorizeDetailsTbl();
								authDet.setAuthorizeHeaderTbl(authHeader);
								authDet.setAmount(authAmount);
								util.save(authDet);
								
								if(discsAmount>0){
									if(authFlag){
										
										if(discountHeaderId!=null){
											DiscountHeaderTbl discHeader= new DiscountHeaderTbl();
											discHeader=dao.selectDiscountBean(discountHeaderId);
											discHeader.setDiscountId(discountHeaderId);
											AuthorizeHeaderTbl authHd	=	new AuthorizeHeaderTbl();
											authHd.setAuthorizeHeaderId(authId);
											discHeader.setAuthorizeHeaderTbl(authHd);
											discHeader.setGeneratedBy(genBy);
											discHeader.setGeneratedDate(resultdate);
											discHeader.setGeneratedDate(cal.getTime());
											PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
											if(opid!=null && !opid.equals("")){ 
												payHead.setBillNo(opid);
											}
											else{//need to implement failed status
												payHead.setBillNo("0");
											}
											discHeader.setPatientPaymentHeaderTbl(payHead);
											discHeader.setBillFlag("prebill");
											util.update(discHeader);
										}
									}
								}
							}
							// authid ending
							while(serList.hasNext()){
								
								EpisodeServiceRenderedTbl psdVO =	(EpisodeServiceRenderedTbl)serList.next();
								psdVO.setPaymentFlag((byte)1);
								psdVO.setPartialFlag((byte)0);//for partial Flag
								psdVO.setAuthorizeFlag((byte)1);
								PatientPaymentHeaderTbl payHeadNew=new PatientPaymentHeaderTbl();
								payHeadNew.setBillNo(opid);
								psdVO.setPatientPaymentHeaderTbl(payHeadNew);
								util.update(psdVO);
								if(psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
									//dao.createRadiologyXMLFile(psdVO);
									//xmlDao.createRadiologyXMLFile(psdVO);
								}
								//Akshat(For ordering of Laboratory services)   // lab==29   integer comparison  // Modified by RK
								ArrayList finaTestList	=	null;
								boolean panelFlag=false,testGroupFlag=false,test=false;
								if(psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==29){
									xmlDao.getLabFilteredParamList(psdVO);
									/*if(finaTestList!=null && finaTestList.size()>0){
										
										xmlDao.createLaboratoryXMLFile(psdVO,finaTestList);
									}*/
								}
							}
						}
						/*
						dao.printOutPatientReceipt(pbean,list,authFinalList,payingAmount,dueAmount,authAmount,authDisAmt,request);*/
						ArrayList	authFinalList = new ArrayList();
						Double authDisAmt  = 0.0;
						String authenId=authId;
						String name="";
						String  authorizeId= dao.printOutPatientOutStandingReceipt(pbean,authenId,list,payingAmount,dueAmount,authAmount,authDisAmt,request);
						
						
						//dao.printOutPatientOutStandingReceiptWithoutLogo(pbean,authenId,list,payingAmount,dueAmount,authAmount,authDisAmt,request);
						if(list!=null && list.size()>0){
							Iterator it1=list.iterator();
							while(it1.hasNext()){
								
								PaymentDetailsTbl payBean1=(PaymentDetailsTbl)it1.next();
								
								if(payBean1.getMaterialServiceId().equalsIgnoreCase("DROP000021") || payBean1.getSerName().equalsIgnoreCase("DOCTOR FEES")){
									
									 name= dao.printDoctorPrescriptionforOustanding(pbean,list,authFinalList,payingAmount,dueAmount,authAmount,authDisAmt,request);
								}
							}	
						}
						//LabIntegration labIntegration = new LabIntegration();
						//labIntegration.sendServiceRegistartionData(user,pbean,list);
						// Likitha API Integration code Starts Here by sai sagar
						log.info(serviceRenList);
						log.info(serList);
						Map<String, List<EpisodeServiceRenderedTbl>> groupedByOrderId = new HashMap<>();
						List<Integer> serviceRenderIds=new ArrayList<>();
						Iterator renderList = serviceRenList.iterator();
						while (renderList.hasNext()) {
							EpisodeServiceRenderedTbl psdVO = (EpisodeServiceRenderedTbl) renderList.next();
							MasterMaterialGroupSpTbl masterMaterialGroupSpTbl = psdVO.getMasterMaterialGroupSpTbl();
							if (masterMaterialGroupSpTbl != null && masterMaterialGroupSpTbl.getMaterialGroupSpId() == 29
									|| "LABORATORY".equalsIgnoreCase(masterMaterialGroupSpTbl.getMaterialGroupSpDesc())) {
								String orderId = psdVO.getOrderId();
								serviceRenderIds.add(psdVO.getServiceRenderedId());
								groupedByOrderId.computeIfAbsent(orderId, k -> new ArrayList<>()).add(psdVO);
							}
						}
						if (groupedByOrderId != null && !groupedByOrderId.isEmpty()) {
							LabIntegration labIntegration = new LabIntegration();
							List<Integer> postedServiceRenderedIds=labIntegration.sendServiceRegistartionData(user, pbean, list, groupedByOrderId);
							log.info("Successfully Data Posted to Likitha API"+postedServiceRenderedIds);
							/*boolean updateServiceAvailFlag = dao.updateServiceAvailFlag(patientId, episodeId,
									serviceRenderIds);
							if (updateServiceAvailFlag) {
								log.info("====Service Avail Flags updated After Posted===");
							}*/
						} else {
							log.info("Failed to Post to Likitha API == Only Lab Services !");
						}
						// Likitha API Integration code ends Here by sai sagar
						request.setAttribute("AuthorizePrint", "AuthorizePayment"+authorizeId);
						request.setAttribute("name", name);
						request.setAttribute("status","Authorized Successfully");
						request.setAttribute("FormBean", null);
						success							=	"success";
					}
					// end of full outstanding
					// start of partial outstanding and partial payment
					else{
						
						authId		=	dao.insertIntoDb1(user);
						
						if(opid!=null && !opid.equals("")){
							PatientPaymentHeaderTbl pheader = new PatientPaymentHeaderTbl();
							pheader.setBillNo(opid);
							pheader.setPatientDetailsTbl(pat);
							pheader.setEpisodeDetailsTbl(epd);
							pheader.setTotalBillAmount(amount);
							pheader.setAmountReceived(payingAmount);
							pheader.setGeneratedBy(genBy);
							pheader.setGeneratedDate(resultdate);
							pheader.setGenerateTime(cal.getTime());
							util.save(pheader);
							if(appStatus){
								PaymentServiceDetailsTbl psdt		=	null;
								int k =1;
								Iterator appRenderList 			= 	apporList.iterator();
								while(appRenderList.hasNext()){
									PatientPaymentApportionmentTbl psdVO =	(PatientPaymentApportionmentTbl)appRenderList.next();
									psdt							=	new PaymentServiceDetailsTbl();
									psdt.setEpisodeServiceRenderedTbl(psdVO.getEpisodeServiceRenderedTbl());
									psdt.setEpisodeDetailsTbl(psdVO.getEpisodeDetailsTbl());
									psdt.setPatientDetailsTbl(psdVO.getPatientDetailsTbl());
									psdt.setLineItemNo(k);
									PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
									payHead.setBillNo(opid);
									psdt.setPatientPaymentHeaderTbl(payHead);
									psdt.setPayAmount(psdVO.getPatientContribution());
									psdt.setGeneratedBy(genBy);
									psdt.setGeneratedDate(resultdate);
									psdt.setGeneratedTime(cal.getTime());
									util.save(psdt);
									k++;
								}
							}else{
								PaymentServiceDetailsTbl psdt		=	null;
								int k =1;
								Iterator renderList 			= 	serviceRenList.iterator();
								while(renderList.hasNext()){
									EpisodeServiceRenderedTbl psdVO =	(EpisodeServiceRenderedTbl)renderList.next();
									psdt							=	new PaymentServiceDetailsTbl();
									psdt.setEpisodeServiceRenderedTbl(psdVO);
									psdt.setEpisodeDetailsTbl(psdVO.getEpisodeDetailsTbl());
									psdt.setPatientDetailsTbl(psdVO.getPatientDetailsTbl());
									psdt.setLineItemNo(k);
									PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
									payHead.setBillNo(opid);
									psdt.setPatientPaymentHeaderTbl(payHead);
									Integer cqty 					= 	psdVO.getQuantity();// getting Order quantity from the service rendered table.
									double serviceamt 				= 	0;
									if(psdVO.getServicePrice()!=null && !psdVO.getServicePrice().equals("")){
										serviceamt 					= 	psdVO.getServicePrice();
									}
									double payamt 		=	0;
									int confirmqty 		= 	0;
									if(cqty!=null && cqty!=0){
										confirmqty 				= 	cqty;
									}
									payamt 		= 	confirmqty * serviceamt;
									psdt.setPayAmount(payamt);
									psdt.setGeneratedBy(genBy);
									psdt.setGeneratedDate(resultdate);
									psdt.setGeneratedTime(cal.getTime());
									util.save(psdt);
									k++;
								}
							}	
							id		=	dao.insertIntoDb(pbean,user);
							// start of partial amount saving loop
							if(id!=null && !id.equals("")){
								
								//String payerId								=	request.getParameter("payerId");
								String payerName							=	request.getParameter("payerName");
								PatientDetailsTbl patdt						=	new PatientDetailsTbl();
								EpisodeDetailsTbl eps						=	new EpisodeDetailsTbl();
								request.setAttribute("form",pbean);		
								pbean.setTotalAmount(payingAmount);
								pbean.setFullPayment((byte)fullPayment);	
								pbean.setReceiptId(id);
								PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
								if(opid!=null && !opid.equals("")){ 
									payHead.setBillNo(opid);
								}
								else{ // need to implement failure status
									payHead.setBillNo("0");
								}
								pbean.setPatientPaymentHeaderTbl(payHead);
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
								boolean pydts ;
								pydts = util.update(pbean);
								ArrayList<PaymentInvoiceVO>	dzUnAuthList	=	new		ArrayList<PaymentInvoiceVO>();
								ArrayList<MultiModePaymentDetailsTbl>	payModeList		=	new		ArrayList<MultiModePaymentDetailsTbl>();
								Integer payModeTblLength	=	0;
								if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
									payModeTblLength		=	Integer.parseInt(request.getParameter("paymentTblLength"));
								}
								String	holderName	=	"";
								String	cardNumber	=	"";
								String	bankName	=	"";
								String	cardType	=	"";
								String	batchNo		=	"";
								String  approvalNo	=	"";
								Long    tidNo		=	0l;
								if(payModeTblLength >= 2  && !paymentType.equalsIgnoreCase("OPCR")){
									for(int i=2; i<=payModeTblLength;i++){
										PaymentInvoiceVO	paymentVO2	=	new PaymentInvoiceVO();
										MultiModePaymentDetailsTbl multiModePay		=	new MultiModePaymentDetailsTbl();
										MasterPaymentModeTbl		payMode			=	new  MasterPaymentModeTbl();
										Double	amt			=	0.0;
										paymentVO2.setPatientId(patientId);
										paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
										paymentVO2.setGenerateDate(resultdate);
										paymentVO2.setPayingAmount(payingAmount);
										paymentVO2.setDisAmount(0.0);//discount is zero in dz
										paymentVO2.setDisByService(0.0);
										paymentVO2.setPatientCategoryCode(outpatientbean.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
										paymentVO2.setEpisodeId(episodeId);
										paymentVO2.setUserName(userBy);
										paymentVO2.setIpNumber(util.getClientIpAddress(request));
										if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
											if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001")){//cash
											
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
												
											}else{
												int patPayGlAccCode				=	dao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i))); 
												paymentVO2.setGlAccount(patPayGlAccCode);
												amt				=	Double.parseDouble(request.getParameter("amt"+i));
												paymentVO2.setAmountByPayMode(amt);
												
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
												}else{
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
										dzUnAuthList.add(paymentVO2);
										payModeList.add(multiModePay);
									}
								}
								if(payModeList.size()>0){
									MultiModePaymentDetailsTbl	bean	=	new MultiModePaymentDetailsTbl();
									Iterator<MultiModePaymentDetailsTbl> payModeIt	=	payModeList.iterator();
									while(payModeIt.hasNext()){
										bean	=	payModeIt.next();
										bean.setPaymentDetailsTbl(pbean);
										multimodeflag = util.save(bean);
									}
								}
								while(serList.hasNext()){
								
									EpisodeServiceRenderedTbl psdVO =	(EpisodeServiceRenderedTbl)serList.next();
									psdVO.setPaymentFlag((byte)1);
									psdVO.setPartialFlag((byte)0);//for partial Flag
									psdVO.setAuthorizeFlag((byte)1);
									PatientPaymentHeaderTbl payHeadNew=new PatientPaymentHeaderTbl();
									payHeadNew.setBillNo(opid);
									psdVO.setPatientPaymentHeaderTbl(payHeadNew);
									util.update(psdVO);
									if(psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
										//dao.createRadiologyXMLFile(psdVO);
										//xmlDao.createRadiologyXMLFile(psdVO);
									}
										//Akshat(For ordering of Laboratory services)   // lab==29   integer comparison  // Modified by RK
										ArrayList finaTestList	=	null;
										boolean panelFlag=false,testGroupFlag=false,test=false;
										if(psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==29){
											xmlDao.getLabFilteredParamList(psdVO);
											/*if(finaTestList!=null && finaTestList.size()>0){
												
												xmlDao.createLaboratoryXMLFile(psdVO,finaTestList);
											}*/
										}
								} // end of paymode loop
							}// end of partial amount mode saving loop
							if(authId!=null && !authId.equals("")){
								
								AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
								AuthorizeDetailsTbl authSer		=	new AuthorizeDetailsTbl();
								authHeader.setAuthorizeHeaderId(authId);
								PatientPaymentHeaderTbl pphtbl= new PatientPaymentHeaderTbl();
								pphtbl.setBillNo(opid);
								authHeader.setPatientPaymentHeaderTbl(pphtbl);
								PatientDetailsTbl patId			=	new PatientDetailsTbl();
								EpisodeDetailsTbl epdId			=	new EpisodeDetailsTbl();
								patId.setPatientId(patientId);
								authHeader.setPatientDetailsTbl(patId);	
								epdId.setEpisodeId(episodeId);
								authHeader.setEpisodeDetailsTbl(epdId);
								PaymentDetailsTbl rectId		=	null;
								if(id!=null && !id.equals("")){
									rectId		=	new PaymentDetailsTbl();
									rectId.setReceiptId(id);
									authHeader.setPaymentDetailsTbl(rectId);
								}
								if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
									authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								authHeader.setAuthorizeDate(resultdate);
								authHeader.setAuthorizeTime(cal.getTime());
								authHeader.setAuthorizeAmount(authAmount);
								boolean	authFlag	=	util.update(authHeader);
								AuthorizeDetailsTbl authDet = new AuthorizeDetailsTbl();
								PaymentDetailsTbl pdt = new PaymentDetailsTbl();
								pdt.setReceiptId(id);
								authDet.setPaymentDetailsTbl(pdt);
								authDet.setAuthorizeHeaderTbl(authHeader);
								authDet.setAmount(authAmount);
								util.save(authDet);
							}		
							if(multimodeflag){
								if(discsAmount>0){
									
									DiscountHeaderTbl discHeader	=	null;
									PaymentDetailsTbl pdtls 		=	null;
									PatientPaymentHeaderTbl payHead	=	null;
									if(discountHeaderId!=null){
										discHeader= new DiscountHeaderTbl();
										discHeader=dao.selectDiscountBean(discountHeaderId);
										//discHeader.setDiscountId(discountHeaderId);
										//discHeader.setGeneratedBy(genBy);
										//discHeader.setGeneratedDate(resultdate);
										//discHeader.setGeneratedDate(cal.getTime());
										pdtls = new PaymentDetailsTbl();
										pdtls.setReceiptId(id);
										discHeader.setPaymentDetailsTbl(pdtls);
										payHead=new PatientPaymentHeaderTbl();
										if(opid!=null && !opid.equals("")){ 
											payHead.setBillNo(opid);
										}
										else{//need to implement failed status
											payHead.setBillNo("0");
										}
										discHeader.setPatientPaymentHeaderTbl(payHead);
										discHeader.setBillFlag("prebill");
										util.update(discHeader);
									}
								}
							}
							if(paymentType.equalsIgnoreCase("OPCS") && depositType.equalsIgnoreCase("DPST")){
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
											/*if(spdhtbl.getDepositedAmount()>0){
												Double dpstamount = spdhtbl.getDepositedAmount();
												Double newamount = dpstamount-payingAmount;
												spdhtbl.setDepositedAmount(newamount);
												util.update(spdhtbl);
											}*/
										}
									}
								}
							}
							ArrayList	authFinalList 	= new ArrayList();
							Double authDisAmt  			= 0.0;
							success						=	"savesuccess";
							request.setAttribute("status","Payment Done Successfully");
							//added for receiptCheck
							request.setAttribute("receiptStatus", receiptStatus);
							request.setAttribute("apporList", apporList);
							request.setAttribute("episodeType",episodeType);
							dao.printOutPatientReceipt(pbean,list,authFinalList,payingAmount,dueAmount,authAmount,authDisAmt,request);
							dao.printOutPatientReceiptWithoutLogo(pbean,list,authFinalList,payingAmount,dueAmount,authAmount,authDisAmt,request);
							
							if(list!=null && list.size()>0){
								Iterator it1=list.iterator();
								while(it1.hasNext()){
									
									PaymentDetailsTbl payBean1=(PaymentDetailsTbl)it1.next();
									
									if(payBean1.getMaterialServiceId().equalsIgnoreCase("DROP000021") || payBean1.getSerName().equalsIgnoreCase("DOCTOR FEES")){
										
										dao.printDoctorPrescription(pbean,list,authFinalList,payingAmount,dueAmount,authAmount,authDisAmt,request);
									}
								}	
							}
							//LabIntegration labIntegration = new LabIntegration();
							//labIntegration.sendServiceRegistartionData(user,pbean,list);
							// Likitha API Integration code Starts Here by sai sagar
							log.info(serviceRenList);
							log.info(serList);
							Map<String, List<EpisodeServiceRenderedTbl>> groupedByOrderId = new HashMap<>();
							List<Integer> serviceRenderIds=new ArrayList<>();
							Iterator renderList = serviceRenList.iterator();
							while (renderList.hasNext()) {
								EpisodeServiceRenderedTbl psdVO = (EpisodeServiceRenderedTbl) renderList.next();
								MasterMaterialGroupSpTbl masterMaterialGroupSpTbl = psdVO.getMasterMaterialGroupSpTbl();
								if (masterMaterialGroupSpTbl != null && masterMaterialGroupSpTbl.getMaterialGroupSpId() == 29
										|| "LABORATORY".equalsIgnoreCase(masterMaterialGroupSpTbl.getMaterialGroupSpDesc())) {
									String orderId = psdVO.getOrderId();
									serviceRenderIds.add(psdVO.getServiceRenderedId());
									groupedByOrderId.computeIfAbsent(orderId, k -> new ArrayList<>()).add(psdVO);
								}
							}
							if (groupedByOrderId != null && !groupedByOrderId.isEmpty()) {
								LabIntegration labIntegration = new LabIntegration();
								List<Integer> postedServiceRenderedIds = labIntegration.sendServiceRegistartionData(user, pbean, list, groupedByOrderId);
								log.info("Successfully Data Posted to Likitha API"+postedServiceRenderedIds);
								/*boolean updateServiceAvailFlag = dao.updateServiceAvailFlag(patientId, episodeId,
										serviceRenderIds);
								if (updateServiceAvailFlag) {
									log.info("====Service Avail Flags updated After Posted===");
								}*/

							} else {
								log.info("Failed to Post to Likitha API == Only Lab Services !");
							}
							// Likitha API Integration code ends Here by sai sagar
						}// main else end of partial outstaning and partial payment 
					} // main else// end of full outstanding loop 
				}
				//LabIntegration labIntegration = new LabIntegration();
				//labIntegration.sendServiceRegistartionData(pbean, serList1);
				//token processer if end
				// start Requision form	
				/*if(!pbean.getEpisodeType().equalsIgnoreCase("hlck")){
					if(authId!=null && !authId.equals("")){
						String printFlag	=	 dao.requisitionPrints(pbean,authId,list,request);
					}else{
						String printFlag	=	 dao.requisitionPrints(pbean,pbean.getReceiptId(),list,request);
					}
				}*/
				//end of Requision form
				list.clear();
				payList.clear();
				paySerList.clear();
				serList1.clear();
				renderIdList.clear();
			} // end of try
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			success="failure";
		}
		return mapping.findForward(success);
    }
	public ActionForward inPatient(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		//Note code commented for saving finance realated transaction
		
		String sucess									=	"";
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				
				PaymentDetailsTbl pbean						=	(PaymentDetailsTbl)form;	
				MasterBankTbl bank							=	new MasterBankTbl();
				PatientDetailsTbl pat						=	new PatientDetailsTbl();
				EpisodeDetailsTbl epd						=	new EpisodeDetailsTbl();
				int bedId = 0;
				//ArrayList list								=	new ArrayList();	
				//list										= 	dao.selectFromDb(pbean);
				//request.setAttribute("list",list);
				double payingAmount							=	Double.parseDouble(request.getParameter("payingAmount"));	
				pbean.setPayingAmount(payingAmount);
				String patientname							=	request.getParameter("patientName");	
				pbean.setPatientName(patientname);
				request.setAttribute("form",pbean);	
				//Iterator iterator 							= 	list.iterator();
				//while (iterator.hasNext()){	
				//	PaymentDetailsTbl outpatientbean 		= 	(PaymentDetailsTbl)iterator.next();
				//	request.setAttribute("FormBean", outpatientbean);
				//}		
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
				String date	=	"";
				request.setAttribute("form",pbean);	
				double dueAmount							=	Double.parseDouble(request.getParameter("dueAmount"));		
				int fullPayment;
				if(payingAmount==dueAmount){
					fullPayment								=	1;
				}else{
					fullPayment								=	0;
				}		
				String discountID							=	request.getParameter("discountID");
				String episodeType							=	"";
				if(!request.getParameter("episodeType").equals("") && request.getParameter("episodeType")!=null){
					episodeType	 =	request.getParameter("episodeType");
				}
				
		bedId = Integer.parseInt(util.getSingleColumnFromTblWithTwoConditions("masterBedTbl.bedId", "BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId));
				
			/*if(pbean.getMasterBedTbl()!=null){
					bedId = pbean.getMasterBedTbl().getBedId();
				}else{
					bedId = 0;
				}*/
				
				pbean.setEpisodeType(episodeType);
				MasterBedTbl mb = new MasterBedTbl();
				mb.setBedId(bedId);
				pbean.setMasterBedTbl(mb);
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
				/*if(pbean.getDiscountID()!=null && !pbean.getDiscountID().equals("")){
					pbean.setDiscountID(discountID);
					DiscountHeaderTbl disc					=	new DiscountHeaderTbl();
					disc.setDiscountId(pbean.getDiscountID());
					pbean.setDiscountHeaderTbl(disc);
				}*/
				pbean.setTotalAmount(payingAmount);			
				pbean.setFullPayment((byte)fullPayment);		
				pbean.setTotalMinAmount(minAmt);
				pbean.setIpAddress(util.getClientIpAddress(request));
				//HttpSession session							=	request.getSession(false);
				//UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				/*if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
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
				}*/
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
				ArrayList<PaymentInvoiceVO>	dzList			=	new		ArrayList<PaymentInvoiceVO>();
				ArrayList<MultiModePaymentDetailsTbl>	payModeList		=	new		ArrayList<MultiModePaymentDetailsTbl>();
				Integer payModeTblLength		=	0;
				if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
					payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
				}
				
				String	holderName	=	"";
				String	cardNumber	=	"";
				String	bankName	=	"";
				String	cardType	=	"";
				String	batchNo		=	"";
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
						//paymentVO2.setMaterialId(materialServiceId);
						paymentVO2.setEpisodeId(episodeId);
						paymentVO2.setUserName(userBy);
						paymentVO2.setIpNumber(util.getClientIpAddress(request));
						//paymentVO2.setPatientCategoryCode(patCategoryId);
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
							//multiModePay.setGeneratedBy(user.getUserName());
							multiModePay.setGeneratedBy(genBy);
							multiModePay.setGeneratedDate(resultdate);
							payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
							multiModePay.setMasterPaymentModeTbl(payMode);
						}
						dzList.add(paymentVO2);
						payModeList.add(multiModePay);
					}
				}
				pbean.setPrintCount(0);
				String paymentNo="";
				String id	=	"";
				String depositId = "";
				if(dzList.size()>0){
					id			=	dao.insertIntoDb(pbean,user);
				}
				if(id!=null && !id.equals("")){
					if(payModeList.size()>0){
						MultiModePaymentDetailsTbl	bean	=	new MultiModePaymentDetailsTbl();
						Iterator<MultiModePaymentDetailsTbl> payModeIt	=	payModeList.iterator();
						while(payModeIt.hasNext()){
							bean	=	payModeIt.next();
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
									/*if(spdhtbl.getDepositedAmount()>0){
										Double dpstamount = spdhtbl.getDepositedAmount();
										Double newamount = dpstamount-payingAmount;
										spdhtbl.setDepositedAmount(newamount);
										util.update(spdhtbl);
									}*/
								}
							}
						}
					}
					if((pbean.getPaymentType().equals("IPRC"))) {
						printInPatientAdvanceReceipt(pbean,request);
						printInPatientWithoutLogoAdvanceReceipt(pbean,request);
						sucess								=	"inPatientSave";
					}else if((pbean.getPaymentType().equals("IPAR"))){
						printInPatientAdvanceReceipt(pbean,request);
						printInPatientWithoutLogoAdvanceReceipt(pbean,request);
						sucess="inAdvsave";	        	
					}else{
						sucess="savesuccess";  
					}
				}else{
					request.setAttribute("status","Payment Failed");	
					request.setAttribute("FormBean",pbean);
					sucess="failure";
				}
				
				
				for(int i=0;i<dzList.size();i++){
					PaymentInvoiceVO	vo=dzList.get(i);
					vo.setUniqueId(id+"DZ");
					dzList.remove(i);
					dzList.add(i, vo);
				}
				
				
				if(dzList.size()>0){
					
						int year = Calendar.getInstance().get(Calendar.YEAR);
						if(paymentNo!=null && !paymentNo.equals("") && !paymentNo.equals("$&") && !paymentNo.equals("$")){
							if((pbean.getPaymentType().equals("IPRC"))) {
								paymentNo			=	paymentNo.substring(0, 10);
							}
							pbean.setBillSpNo(year+"_"+paymentNo);
						}
						if(((pbean.getPaymentType().equals("IPRC")) && dpstName.equalsIgnoreCase("DPST")) || ((pbean.getPaymentType().equals("IPAR")) && dpstName.equalsIgnoreCase("DPST"))){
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
			String billno		=	"";
			Integer printCount	=	0;
			String authId		=	"";
			String logoStatus 	=   "";
			String totalBillAmt =   "";
			String barcode       =   "";
			//added bya sagar for total print
			if(request.getParameter("totalbillAmt")!=null && !request.getParameter("totalbillAmt").equals("")){
				totalBillAmt = request.getParameter("totalbillAmt");
			}
			if(request.getParameter("logoStatus")!=null && !request.getParameter("logoStatus").equals("") && request.getParameter("logoStatus").equalsIgnoreCase("withoutLogo")){
				logoStatus = request.getParameter("logoStatus");
			}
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
			if("ipd,dac".contains(episodeType)){
				if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")) {
				rectId	=	dao.ipdBillReprintwithoutlogo(patientId,episodeId,receiptId,printCount+1,request,logoStatus);
				}else {
					rectId	=	dao.ipdBillReprint(patientId,episodeId,receiptId,printCount+1,request,logoStatus);	
				}
				if(rectId!=null && !rectId.equals("")){
					dao.updatePrintCount(receiptId,printCount+1);
					request.setAttribute("receiptId", rectId);
				}
			}
			else if("rtd".contains(episodeType)){
				rectId	=	dao.rtdBillReprint(patientId,episodeId,receiptId,printCount+1,request,logoStatus);
				if(rectId!=null && !rectId.equals("")){
					dao.updatePrintCount(receiptId,printCount+1);
					request.setAttribute("receiptId", rectId);
				}
			}
			else{
				authId = dao.getAuthorizeIdByReceipt(receiptId);
				if(authId==null || authId.equals("")){
					//for OPD credit
					if(receiptId.substring(0,4).equalsIgnoreCase("OPCR")){
						dao.updatePrintCount(receiptId,printCount+1);
						rectId = dao.getOPCreditRePrint(patientId,episodeId,receiptId,request,printCount+1,logoStatus);
						if(rectId!=null && !rectId.equals("")){
							dao.updatePrintCount(receiptId,printCount+1);
							request.setAttribute("receiptId", rectId);
						}
					}else{//for OPCS
						//check the patient on receipt basis by passing patientId, episodeId  and receiptId
					    String receiptStatus = dao.checkWithReceipt(receiptId);
						if(receiptStatus.equalsIgnoreCase("exists")){//for credit patient
							dao.updatePrintCount(receiptId,printCount+1); 
							rectId = dao.opdBillReprintPatientPaid(patientId, episodeId,receiptId,printCount+1,request,logoStatus);
						}else{// for cash patient
							dao.updatePrintCount(receiptId,printCount+1);
							if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")) {
							rectId	=	dao.opdBillReprintwithoutlogo(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo,logoStatus);
							}else {
								rectId	=	dao.opdBillReprint(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo,logoStatus);	
							}
						}
						if(rectId!=null && !rectId.equals("")){
							dao.updatePrintCount(receiptId,printCount+1);
							request.setAttribute("receiptId", rectId);
						}
					}
				}
				else{
					if(totalBillAmt!=null && !totalBillAmt.equals("")){
						request.setAttribute("totalamt", "This Receipt is Unable to  Print TotalAmount Choose Different One");
					}
					else{
						rectId=dao.opdAuthBillReprint(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo,logoStatus);
						if(rectId!=null && !rectId.equals("")){
							dao.updatePrintCount(receiptId,printCount+1);
							request.setAttribute("receiptId", rectId);
						}
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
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
		ArrayList<String[]>	invoiceNoList		=	new ArrayList<String[]>();	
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
		ArrayList<Integer>   renderIdList		    =	new ArrayList<Integer>();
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
		
		ArrayList serviceRenList	=	new ArrayList();
		
		serviceRenList 				= 	dao.selectFromDbForEpisodeRender1(patientId,episodeId);
		
		Double 	authDisAmt	=	0.00;	
		
		String  authorizeId= dao.printOutPatientOutStandingReceipt1(pbean,authId,list,authDisAmt,request);
		request.setAttribute("AuthorizePrint", "AuthorizePayment"+authorizeId);
			
	return mapping.findForward("success");
}
	
	public ActionForward printInsuranceCoverletter(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			String patientId	=	"";
			String episodeId	=	"";
			String receiptId	=	"";
			String episodeType	=	"";
			String rectId		=	"";
			String invoiceNo	=	"";
			String billno		=	"";
			String claimNo      =  "";
			Integer printCount	=	0;
			String authId		=	"";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId		=	request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId		=	request.getParameter("episodeId");
			}
			if(request.getParameter("episodeType")!=null && !request.getParameter("episodeType").equals("")){
				episodeType		=	request.getParameter("episodeType");
			}
			if(request.getParameter("claimNo")!=null && !request.getParameter("claimNo").equals("")){
				claimNo	=	request.getParameter("claimNo");
			}
			
			if("ipd,dac".contains(episodeType)){
				rectId	=	dao.ipdInsuranceCoverletter(patientId,episodeId,claimNo,request);
				if(rectId!=null && !rectId.equals("")){
					dao.updatePrintCount(receiptId,printCount+1);
					request.setAttribute("episodeId", episodeId);
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	
	public ActionForward saveInsuranceAddress(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		//Note code commented for saving finance realated transaction
		
		String success									=	"";
		String customerGroup1    =   "";
		String payerPlan1    =   "";
		String address    =   "";
		InsuranceCoverAddressTbl bean   =  (InsuranceCoverAddressTbl)form;
		MsCustomerSpTbl  bean1 = null;
		boolean saveFlag = false;
		try{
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
				
				bean.setGeneratedBy(genBy);
				
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDate(null);
				
				if(request.getParameter("customerGroup1")!=null && !request.getParameter("customerGroup1").equals(""))
				{
					customerGroup1 =   request.getParameter("customerGroup1");
				}
				
				
				if(request.getParameter("payerPlan1")!=null && !request.getParameter("payerPlan1").equals(""))
				{
					payerPlan1 =   request.getParameter("payerPlan1");
					
					bean1 = new MsCustomerSpTbl();
					bean1.setCustomerSpCode(request.getParameter("payerPlan1"));
					
				}
				bean.setMsCustomerSpTbl(bean1);
				
				if(request.getParameter("address")!=null && !request.getParameter("address").equals(""))
				{
					address =   request.getParameter("address");
					
				}
				bean.setInsuranceCoverAddress(address);
				
				boolean checkFlag = true;
					checkFlag = dao.checkRecordAvailability1(bean);
							
				if(checkFlag){
					saveFlag=util.save(bean);	
					if(saveFlag){
						request.setAttribute("status","Successfully created the Insurance Cover Address: "+bean.getMsCustomerSpTbl().getCustomerSpCode());
						
					} else {
						request.setAttribute("status","Fail to Create Insurance Cover Address: "+bean.getMsCustomerSpTbl().getCustomerSpCode());
					}
				}else{
					request.setAttribute("status","Insurance Cover Address already exists with this Code");
				}
				request.setAttribute("InsuranceCoverId",bean.getInsuranceCoverId());
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");		
	}
	
	public ActionForward searchInsuranceCoverAddress(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<InsuranceCoverAddressTbl> storeList									=	new ArrayList<InsuranceCoverAddressTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchInsuranceCoverAddress(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		storeList				=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		
		try {
			JsonObject jsonResponse = new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(InsuranceCoverAddressTbl l : storeList){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(l.getInsuranceCoverId()));
				if(l.getMsCustomerSpTbl().getCustomerSpCode()!=null){
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getCustomerSpCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getInsuranceCoverAddress()!=null){
					row.add(new JsonPrimitive(l.getInsuranceCoverAddress().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(l.getUpdatedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted())
		    	return mapping.findForward("success");
		    else
		    	return null;
		} catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			InsuranceCoverAddressTbl bean									=	(InsuranceCoverAddressTbl)form;
			PaymentDAO dao										=	new PaymentDAO();	
			String InsuranceCoverId										=	request.getParameter("InsuranceCoverId");
			bean.setInsuranceCoverId(Long.parseLong(InsuranceCoverId));
			bean=dao.getInsuranceAddressDetails(bean);
			request.setAttribute("buttonText",new String("update"));
			request.setAttribute("formBean",bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			InsuranceCoverAddressTbl bean			   =  	(InsuranceCoverAddressTbl) form;
			MsCustomerSpTbl  bean1 = null;
			String payerPlan1    =   "";
			String address    =   "";
			String InsuranceCoverId										=	request.getParameter("InsuranceCoverId");
			
			
			bean.setInsuranceCoverId(Long.parseLong(InsuranceCoverId.toString()));
			boolean flag	=  	dao.getSaveValidation(bean);
				if(flag) {			
					HttpSession userSession					=	request.getSession(false);
					UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDate(resultdate);
					if(request.getParameter("payerPlan1")!=null && !request.getParameter("payerPlan1").equals(""))
					{
						payerPlan1 =   request.getParameter("payerPlan1");
						bean1 = new MsCustomerSpTbl();
						bean1.setCustomerSpCode(request.getParameter("payerPlan1"));
					}
					bean.setMsCustomerSpTbl(bean1);
					if(request.getParameter("address")!=null && !request.getParameter("address").equals(""))
					{
						address =   request.getParameter("address");
					}
					bean.setInsuranceCoverAddress(address);
					
					boolean saveFlag			=	util.update(bean);
					
					if(saveFlag) {
						request.setAttribute("status","InsuranceCoverAddress Updated Successfully With InsuranceCoverId: "+bean.getInsuranceCoverId());
					}else{
						request.setAttribute("status","InsuranceCoverAddress Failed TO Update");
					}
				} else {
					request.setAttribute("status","InsuranceCoverAddress Already Exist");
				}
				return mapping.findForward("failure");
			}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward rePrintDoctorPrescription(ActionMapping mapping,ActionForm form,
			HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		
		try{
			String patientId	=	"";
			String episodeId	=	"";
			String receiptId	=	"";
			String episodeType	=	"";
			String rectId		=	"";
			String invoiceNo	=	"";
			String billno		=	"";
			Integer printCount	=	0;
			String authId		=	"";
			PaymentDetailsTbl pbean = null ;
			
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
			
			pbean = (PaymentDetailsTbl)util.getObjectWithTwoConditions("PaymentDetailsTbl", "patientDetailsTbl.patientId", patientId, "receiptId",receiptId );
			
			
			if(pbean!=null){
				ArrayList<PaymentDetailsTbl> list =  new ArrayList<PaymentDetailsTbl>();
				list.add(pbean);
				
				dao.printDoctorPrescription(pbean,list,null,0.0,0.0,0.0,0.0,request);
			}
			
		 // else
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("success");
	}
	//newly added for omega
	public void printInPatientWithoutLogoAdvanceReceipt(PaymentDetailsTbl bean	, HttpServletRequest request){
		
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		try{
			String	success		=	"";
			String	patientId	=	"";
			String	episodeId	=	"";
			String	receiptId	=	"";
			String	patientName	=	"";
			String	age			=	"";
			String	gender		=	"";
			String	date		=	"";
			String	time		=	"";
			Double 	payingAmt	=	0.0;
			String	paymentMode	=	"";
			String	title		=	"";
			String	cheDDNo		=	"";
			String  referrelSource  =  	"";
			String  refSourceName	=  	"";
			byte[] barcode1;
            String barCodeConvert =null;
           
			HttpSession session 	=	request.getSession(false);
			session.setAttribute("printInPatientRecptId", bean.getReceiptId());
			PatientDetailsTbl	pat		=	new PatientDetailsTbl();
			pat							=	(PatientDetailsTbl)dao.getPatientDetails("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId());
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
			}if(bean.getMasterPaymentModeTbl()!=null && bean.getMasterPaymentModeTbl().getPaymentModeDesc()!=null && !bean.getMasterPaymentModeTbl().getPaymentModeDesc().equals("")){
				paymentMode				=		bean.getMasterPaymentModeTbl().getPaymentModeDesc();
			}
			if(bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl() != null && bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc() != null) {
				referrelSource		= bean.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceDesc();
			}
			if(bean.getEpisodeDetailsTbl().getRefDoctor()!=null && !bean.getEpisodeDetailsTbl().getRefDoctor().equals("")) {
				refSourceName		=bean.getEpisodeDetailsTbl().getRefDoctor();
			}
			payingAmt					=	bean.getPayingAmount();
			long serverTime				=		System.currentTimeMillis();
			java.util.Date	resultDate	=		new java.util.Date(serverTime);
			SimpleDateFormat 	sdf		=	new SimpleDateFormat("dd/MM/yyyy");
			//SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat	sdf1	=	new	SimpleDateFormat("HH:mm");
			date						=	sdf.format(resultDate);
			time						=	sdf1.format(resultDate);
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			
			str 					=	 str+"/Prints/PaymentWithoutlogo"+bean.getReceiptId()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//barcode code
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
			if(episodeDetailsTbl!=null){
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
                   
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
		    

			document.add(new Paragraph("\n"));
			Paragraph pForm;
			if((bean.getPaymentType().equals("IPRC"))) {
				pForm			=	new Paragraph("PAID RECEIPT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
			}else{
				pForm			=	new Paragraph("AMOUNT DEPOSIT-RECEIPT" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));     	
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
			String	bankname		=	"";
			String	cheqref		=	"";
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList<MultiModePaymentDetailsTbl>();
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
			
			if(referrelSource!=null&&!referrelSource.equals("")){
				PdfPCell  p29 =	new PdfPCell(new  Paragraph("Referral Source :",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p30 =	new PdfPCell(new  Paragraph(""+referrelSource,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p29);
				table.addCell(p30);
				PdfPCell  p31 =	new PdfPCell(new Paragraph("Ref Source Name:",FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				PdfPCell  p32 =	new PdfPCell(new Paragraph(""+refSourceName,FontFactory.getFont(FontFactory.TIMES_ROMAN,Font.NORMAL,12,Color.BLACK)));
				table.addCell(p31);
				table.addCell(p32);
			}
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
			

			//payment mode wise amount display
			
			float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table3 = new PdfPTable(widthsDR3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			Paragraph s03 = null;
			Paragraph s04 = null;
			Paragraph s07 = null;
			Paragraph s08 =	null;
			if(paymentModeAmt!=null && paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				if(mode.equalsIgnoreCase("CHEQUE")){
				     s03 =new  Paragraph("Bank Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s04 =new  Paragraph("Cheque No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s07 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s08 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				}else{
					 s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					 s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				}
				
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
				String bankName		=	"";
				String cardType		=	"";
				String batchNo		=	"";
				String appNo		=	"";
				String refNum		=	"";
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
				if(multiMode.getMasterBankTbl()!=null){
					bankName	=	multiMode.getMasterBankTbl().getBankName();
				}
				if(multiMode.getCardType()!=null && !multiMode.getCardType().equals("")){
					cardType	=	multiMode.getCardType();
				}
				if(multiMode.getBatchNo()!=null && !multiMode.getBatchNo().equals("")){
					batchNo		=	multiMode.getBatchNo();
				}
				if(multiMode.getApprovalNo()!=null && !multiMode.getApprovalNo().equals("")){
					appNo		=	multiMode.getApprovalNo();
				}
				if(multiMode.getChequeNeftRno()!=null && !multiMode.getChequeNeftRno().equals("")){
					refNum = multiMode.getChequeNeftRno();
				}
				Paragraph s11 =new  Paragraph(""+mode1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				Paragraph s13 = null;
				Paragraph s14 = null;
				Paragraph s17 = null;
				Paragraph s18 = null;
				if(mode.equalsIgnoreCase("CHEQUE")){
					 s13 =new  Paragraph(""+bankName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s14 =new  Paragraph(""+refNum,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s17 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s18 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				}else{
					 s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s17 =new  Paragraph(""+batchNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					 s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
				}
				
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
			String EmpCode="";String EmpName="";
			 HttpSession userSession	=	request.getSession(false);
	    		UserProfilesTbl user1	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
	    		if(user1!=null){
	    			EmpCode=user1.getEmpDetailsTbl().getEmpCode();
	    			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getFirstName()!=null) {
	    				EmpName = user1.getEmpDetailsTbl().getFirstName();
	    			}
	    			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getMiddleName()!=null) {
	    				EmpName = EmpName+" "+user1.getEmpDetailsTbl().getMiddleName();
	    			}
	    			if(user1.getEmpDetailsTbl()!=null && user1.getEmpDetailsTbl().getLastName()!=null) {
	    				EmpName = EmpName+" "+user1.getEmpDetailsTbl().getLastName();
	    			}
	    		}
			String username			=	util.getDoctorFullName(user.getEmpDetailsTbl());
			Paragraph e1 =	new Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e2 =	new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph e3 =	new  Paragraph(""+EmpCode+"-"+EmpName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			e3.setAlignment(Paragraph.ALIGN_RIGHT);
			table2.addCell(e1);
			table2.addCell(e2);
			table2.addCell(e3);
			document.add(table2);
			Paragraph e4 =	new  Paragraph("NOTE : Any refund after the settlement of Finalbill will be refunded through Cheque/NEFT within 7 Bank working days.",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			document.add(e4);
			
			Paragraph a = new Paragraph("GST NO : 36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			document.add(a);
			
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
	}
//added by sagar
	 public ActionForward changePayment(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		 try{
			 	long serverTime				=	System.currentTimeMillis();
			 	MultiModePaymentDetailsTbl	mmpt			=	new MultiModePaymentDetailsTbl() ;
				MasterBankTbl mbt							=	null;
				MasterPaymentModeTbl mpmt					=   null;
				PaymentDetailsTbl    pdt					=   null;
				String bankid								=	"";
				Integer paymentModeId 						=   0;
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
				if(request.getParameter("mmpId")!=null && !request.getParameter("mmpId").equals("") && !request.getParameter("mmpId").equals("null")){
					mmpt.setMultiModePaymentId(Integer.parseInt(request.getParameter("mmpId")));
					mmpt=(MultiModePaymentDetailsTbl)util.getObject1("MultiModePaymentDetailsTbl", "multiModePaymentId", Integer.parseInt(request.getParameter("mmpId")), 0, 0l);
				}
				
				
				if(mmpt!=null){
					if(mmpt.getGeneratedBy() != null && !request.getParameter("mmpId").equals(""))
					mmpt.setGeneratedBy(mmpt.getGeneratedBy());
					mmpt.setGeneratedDate(mmpt.getGeneratedDate());
				}
				if(request.getParameter("paymentMode2")!=null &&  !request.getParameter("paymentMode2").equals("") && !request.getParameter("paymentMode2").equals("null")){
					mpmt= new MasterPaymentModeTbl();
					paymentModeId					=	Integer.parseInt(request.getParameter("paymentMode2"));
					mpmt.setPaymentModeId(paymentModeId);
					mmpt.setMasterPaymentModeTbl(mpmt); 
				}
				else{
					mmpt.setMasterPaymentModeTbl(null); 
				}if(request.getParameter("billno")!=null &&  !request.getParameter("billno").equals("")){
					pdt =new PaymentDetailsTbl();
					pdt.setReceiptId(request.getParameter("billno"));
					mmpt.setPaymentDetailsTbl(pdt);
				}
				else{
					mmpt.setPaymentDetailsTbl(null);
				}
				if(request.getParameter("amt2")!=null && !request.getParameter("amt2").equals("") && !request.getParameter("amt2").equals("null")){	
					mmpt.setAmount(Double.parseDouble(request.getParameter("amt2")));
				}else{
					mmpt.setAmount(null);
					}
				if(request.getParameter("chequeDate2")!=null && !request.getParameter("chequeDate2").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate2"));
					
					mmpt.setChequeDate(converteddate);
				}else{
						mmpt.setChequeDate(null);
					}
					if(request.getParameter("remarks2")!=null && !request.getParameter("remarks2").equals("")){
					mmpt.setRemarks(request.getParameter("remarks2"));
					}else{
						mmpt.setRemarks(null);
						}
				if(request.getParameter("holderName2")!=null && !request.getParameter("holderName2").equals("")){	
					mmpt.setCardHolderName(request.getParameter("holderName2"));
				}else{
					mmpt.setCardHolderName(null);
					}
				if(request.getParameter("cardNumber2")!=null && !request.getParameter("cardNumber2").equals("")){	
					mmpt.setCardNo(request.getParameter("cardNumber2"));
				}else{
					mmpt.setCardNo(null);
				}
				if(request.getParameter("bank2")!=null && !request.getParameter("bank2").equals("") && !request.getParameter("amt2").equals("null")){
					mbt = new MasterBankTbl();
					mbt.setBankId(Integer.parseInt(request.getParameter("bank2")));
					mmpt.setMasterBankTbl(mbt);
				}else{
					mmpt.setMasterBankTbl(null);
				}
				if(request.getParameter("cardType2")!=null && !request.getParameter("cardType2").equals("")){
					mmpt.setCardType(request.getParameter("cardType2"));
				}else{
					mmpt.setCardType(null);
				}
				if(request.getParameter("batchNo2")!=null && !request.getParameter("batchNo2").equals("")){
					mmpt.setBatchNo(request.getParameter("batchNo2"));
				}else{
					mmpt.setBatchNo(null);
				}
				if(request.getParameter("approvalNo2")!=null && !request.getParameter("approvalNo2").equals("")){
					mmpt.setApprovalNo(request.getParameter("approvalNo2"));
				}else{
					mmpt.setApprovalNo(null);
				}
				if(request.getParameter("tid2")!=null && !request.getParameter("tid2").equals("") && !request.getParameter("tid2").equals("null")){
					mmpt.setTidNo(Long.parseLong(request.getParameter("tid2")));
				}else{
					mmpt.setTidNo(null);
				}
				if(request.getParameter("chequeNeftRno2")!=null && !request.getParameter("chequeNeftRno2").equals("")){
				mmpt.setChequeNeftRno(request.getParameter("chequeNeftRno2"));
				}else{
					mmpt.setChequeNeftRno(null);
				}
				mmpt.setUpdatedBy(genBy);
				mmpt.setUpdatedDate(resultDate);
			boolean updateFlag=util.update(mmpt);
					if(updateFlag){
						request.setAttribute("status","Updated payment mode  Successfully");
					}else{
						request.setAttribute("status","Failed To Update");
					}

	 }catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	 
	//added by sagar for backdated reprint like(original bill date)
	 
	 public ActionForward opdBackDateBillReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
			
			try{
				String patientId	=	"";
				String episodeId	=	"";
				String receiptId	=	"";
				String episodeType	=	"";
				String rectId		=	"";
				String invoiceNo	=	"";
				String billno		=	"";
				Integer printCount	=	0;
				String authId		=	"";
				String logoStatus 	=   "";
				
				
				if(request.getParameter("logoStatus")!=null && !request.getParameter("logoStatus").equals("") && request.getParameter("logoStatus").equalsIgnoreCase("withoutLogo")){
					logoStatus = request.getParameter("logoStatus");
				}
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
				if(request.getParameter("printCount")!=null && !request.getParameter("printCount").equals("") && !request.getParameter("printCount").equals("null")){
					printCount		=	Integer.parseInt(request.getParameter("printCount"));
				}
				if(request.getParameter("printCount")!=null && !request.getParameter("printCount").equals("")){
					invoiceNo		=	request.getParameter("invoiceNo");
				}
				if(request.getParameter("billno")!=null && !request.getParameter("billno").equals("")){
					billno		=	request.getParameter("billno");
				}
				if("ipd,dac".contains(episodeType)){
					rectId	=	dao.ipdBillReprint(patientId,episodeId,receiptId,printCount+1,request,logoStatus);
					if(rectId!=null && !rectId.equals("")){
						dao.updatePrintCount(receiptId,printCount+1);
						request.setAttribute("receiptId", rectId);
					}
				}
				else if("rtd".contains(episodeType)){
					rectId	=	dao.rtdBillReprint(patientId,episodeId,receiptId,printCount+1,request,logoStatus);
					if(rectId!=null && !rectId.equals("")){
						dao.updatePrintCount(receiptId,printCount+1);
						request.setAttribute("receiptId", rectId);
					}
				}
				else{
					authId = dao.getAuthorizeIdByReceipt(receiptId);
					if(authId==null || authId.equals("")){
						//for OPD credit
						if(receiptId.substring(0,4).equalsIgnoreCase("OPCR")){
							dao.updatePrintCount(receiptId,printCount+1);
							rectId = dao.getOPCreditRePrint(patientId,episodeId,receiptId,request,printCount+1,logoStatus);
							if(rectId!=null && !rectId.equals("")){
								dao.updatePrintCount(receiptId,printCount+1);
								request.setAttribute("receiptId", rectId);
							}
						}else{//for OPCS
							//check the patient on receipt basis by passing patientId, episodeId  and receiptId
						    String receiptStatus = dao.checkWithReceipt(receiptId);
							if(receiptStatus.equalsIgnoreCase("exists")){//for credit patient
								dao.updatePrintCount(receiptId,printCount+1); 
								rectId = dao.opdBillReprintPatientPaid(patientId, episodeId,receiptId,printCount+1,request,logoStatus);
							}else{// for cash patient
								dao.updatePrintCount(receiptId,printCount+1);
								rectId	=	dao.opdBackDateBillReprint(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo,logoStatus);
							}
							if(rectId!=null && !rectId.equals("")){
								dao.updatePrintCount(receiptId,printCount+1);
								request.setAttribute("receiptId", rectId);
							}
						}
					}
					else{
						rectId=dao.opdAuthBillReprint(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo,logoStatus);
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
			return mapping.findForward("success");
		}
	 //ADED BY SAGR FOR FULL OUTSTANDING REPRINT
	 public ActionForward outStandingBillReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			try{
					String authenId 	=	request.getParameter("authenId");
				    String patientId	=	request.getParameter("patientId");
				    String episodeId	=	request.getParameter("episodeId");
				    String billNo		=	request.getParameter("billNo");
				    String logoStatus 	=   "";
					if(request.getParameter("logoStatus")!=null && !request.getParameter("logoStatus").equals("") && request.getParameter("logoStatus").equalsIgnoreCase("withoutLogo")){
						logoStatus = request.getParameter("logoStatus");
					}
					PaymentDetailsTbl pbean		    =	new PaymentDetailsTbl();
					EpisodeDetailsTbl epi		    =   new EpisodeDetailsTbl();
					PatientDetailsTbl pat		    = 	new PatientDetailsTbl();
					PatientPaymentHeaderTbl	ppht	=	new PatientPaymentHeaderTbl();
					String patientType				=	"";
					Integer printCount				=	0;
					Boolean appStatus 				=	false;
					ArrayList list					=	new ArrayList();
				    pat.setPatientId(patientId);
				    pbean.setPatientDetailsTbl(pat);
				    epi.setEpisodeId(episodeId);
				    pbean.setEpisodeDetailsTbl(epi);
				    ppht.setBillNo(billNo);
				    pbean.setPatientPaymentHeaderTbl(ppht);
				    
					appStatus 					=	dao.isApportionmentDone(patientId, episodeId);
					//for patient type: either cash or credit
					patientType          =  dao.getPatientType(patientId,episodeId);
					list				 = 	dao.selectFromDbForPrintOutstanding(pbean,patientType,appStatus);
					String  authorizeId ="";
					if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")) {
						authorizeId  = dao.outStandingOPBillReprint1(pbean,authenId,list,request,logoStatus); //payingAmount,dueAmount,authAmount,authDisAmt,
					}else {
						authorizeId  = dao.outStandingOPBillReprint(pbean,authenId,list,request,logoStatus); //payingAmount,dueAmount,authAmount,authDisAmt,
					}
					
					
					if(authorizeId!=null && !authorizeId.equals("")){
						dao.updatePrintCount(authorizeId,printCount+1);
						request.setAttribute("authorizeId", authorizeId);
					}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
	 
	 public ActionForward rePrintDoctorPrescription1(ActionMapping mapping,ActionForm form,
				HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			try{
				String patientId	=	"";
				String episodeId	=	"";
				String receiptId	=	"";
				String episodeType	=	"";
				String rectId		=	"";
				String invoiceNo	=	"";
				String billno		=	"";
				Integer printCount	=	0;
				String authId		=	"";
				AuthorizeHeaderTbl pbean = null ;
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId		=	request.getParameter("patientId");
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId		=	request.getParameter("episodeId");
				}
				if(request.getParameter("authenId")!=null && !request.getParameter("authenId").equals("")){
					authId		=	request.getParameter("authenId");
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
				
				pbean = (AuthorizeHeaderTbl)util.getObjectWithTwoConditions("AuthorizeHeaderTbl", "patientDetailsTbl.patientId", patientId, "authorizeHeaderId",authId );
				
				
				if(pbean!=null){
					ArrayList<AuthorizeHeaderTbl> list =  new ArrayList<AuthorizeHeaderTbl>();
					list.add(pbean);
					
					dao.printDoctorPrescription1(pbean,list,null,0.0,0.0,0.0,0.0,request);
				}
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			
			return mapping.findForward("success");
		}
	 //Rahiman serach code start here
	 
	 public ActionForward searchIpInvest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {

			
			try{
				HttpSession session							=	request.getSession(false);
				ArrayList<PaymentDetailsTbl> list			=	new ArrayList<PaymentDetailsTbl>();
				ArrayList<MaterialGroupAmountVO> list1		=	new ArrayList<MaterialGroupAmountVO>();
				PaymentDetailsTbl pbean1						=	new PaymentDetailsTbl();
				
				PatientDetailsTbl pat						=	null;
				EpisodeDetailsTbl epi						=	null;
				String episodeId							=	"";
				String patientId							=	"";
				String patinetType							=	"";
				String episodeType							=	"";
				Double patientAmount						= 	0.00;
				Double totalServicesDiscAmount				=	0.00;
				Double totalPayAmountByEpisodeServices		=	0.00;
				Double totalBillAmount 						=	0.00;
				Boolean appStatus 							=	false;
				ArrayList<Integer> 		renderIdList		=	 new ArrayList<Integer>();
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
					pat						=	  new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
					patientId	=		request.getParameter("patientId");
					pbean1.setPatientDetailsTbl(pat)    ;
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
					episodeId	=		(request.getParameter("episodeId"));
					epi						=	 new EpisodeDetailsTbl();
					epi.setEpisodeId(request.getParameter("episodeId"));
					pbean1.setEpisodeDetailsTbl(epi);
					
				}
				//for patient type: either cash or credit
				patinetType = dao.getPatientType(patientId,episodeId);
				//is patient apportionment done
				if(patinetType!=null && !patinetType.equals("") && !patinetType.equals("CASH")){
					appStatus = dao.isApportionmentDone(patientId, episodeId);
				}
				request.setAttribute("appStatus", appStatus.toString());
				
				IpdPackageHdrPatientTbl ipPack=(IpdPackageHdrPatientTbl)util.getObjectWithTwoConditions("IpdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", pbean1.getEpisodeDetailsTbl().getEpisodeId(), "cancelPackageFlag","0");
				ArrayList<EpisodeServiceRenderedTbl> ipPackSerList			=		new ArrayList<EpisodeServiceRenderedTbl>();
				if(ipPack!=null){
					list						=		dao.getDetailsOfPaymentForSelf(ipPackSerList,pbean1);
				}else{
					list						= 		dao.selectFromDb(pbean1);
				}
				episodeType = dao.EpType(episodeId);
				if(((episodeType.equalsIgnoreCase("opd")) ||(episodeType.equalsIgnoreCase("proc"))||(episodeType.equalsIgnoreCase("hlck"))||(episodeType.equalsIgnoreCase("diag"))) && patinetType.equals("CREDIT")){
					patientAmount	=	dao.getPatientContribution(patientId, episodeId);
				}
				if(patientAmount >0.00){
					request.setAttribute("patientAmount", patientAmount);
				}
				
					if(list.size()	!=	0) {
					Iterator<PaymentDetailsTbl> iterator							=	list.iterator();
					PaymentDetailsTbl outpatientbean1  = null;
					while(iterator.hasNext()){
						outpatientbean1 		= 	iterator.next();
						renderIdList.add(outpatientbean1.getRenderId());
					}
					outpatientbean1.setRenderedList(renderIdList);
					request.setAttribute("FormBean", outpatientbean1);
					if(outpatientbean1 != null && outpatientbean1.getEpisodeDetailsTbl() != null && !"ipd,dac".contains(outpatientbean1.getEpisodeType())) {
						list1								   =	dao.materialGroupAmount(pbean1,"");//not for IP
						if(list1.size()	!=	0){
							request.setAttribute("totalAmount",list1);
						}
						totalServicesDiscAmount = dao.getTotalDiscountAmountByEpisodeServices(patientId,episodeId);
						if(totalServicesDiscAmount!=null){
							request.setAttribute("totalDiscAmount",totalServicesDiscAmount); //totalDiscAmount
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
							totalBillAmount		=	totalPayAmountByEpisodeServices-totalServicesDiscAmount;
							request.setAttribute("totalBillAmount",totalBillAmount);
						}
					}
					
					request.setAttribute("list",list);
				}else{
					request.setAttribute("status","There is No Record With This Search Criteria");
				}
				
				request.setAttribute("patientType", patinetType);	
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
	 //Rahiman serach code end here
	 
	 //Added by srikar
	 
	 public ActionForward searchOpdService(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {

			
			try{
				PatientDetailsTbl pat						=	null;
				String episodeId							=	"";
				String patinetType                          =   "";
				String patientId                            =   "";
				EpisodeDetailsTbl 		episodeDetailsTbl		=	 new EpisodeDetailsTbl();
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
					pat						=	  new PatientDetailsTbl();
					patientId=request.getParameter("patientId");
					pat.setPatientId(request.getParameter("patientId"));
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
					episodeId	=		(request.getParameter("episodeId"));
					episodeDetailsTbl			= (EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0,0);
				}
				patinetType = dao.getPatientType(patientId,episodeId);
				String episodeStaus="";
				if(episodeDetailsTbl!=null){
					episodeStaus=episodeDetailsTbl.getStatus();
				}
				if(episodeStaus!=null && episodeStaus.equals("open")){
					EpisodePayerPlanTbl epiPay=(EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId", episodeId, "activePayer", "1", "");
					if(epiPay!=null){
						request.setAttribute("epiPayer", epiPay.getMsCustomerSpTbl().getName1());
						request.setAttribute("epiPayerId", epiPay.getMsCustomerSpTbl().getCustomerSpCode());
					}
					request.setAttribute("FormBean", episodeDetailsTbl);
					request.setAttribute("patientType", patinetType);	
				}else{
					request.setAttribute("Status", "No Records Matchs .");
				}
				}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
	 
	 
	 //Added by srikar
		public ActionForward saveOpServiceBilling(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			try{
				boolean serviceFlag				=	true;
				boolean drugFlag				=	true;
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date resultDate		 			=	new Date(serverTime);
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				Integer empTypeId = 0;
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null){
					empTypeId = user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				PatientDetailsTbl pat			=	null;
				EpisodeDetailsTbl epd			=	null;
				EmpDetailsTbl emp				=	new EmpDetailsTbl();
				PatientPhysicianAdviceTbl physicianAdvice = null; 
				String message					=	"";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
					pat				=	new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
					epd				=	new EpisodeDetailsTbl();
					epd.setEpisodeId(request.getParameter("episodeId"));
				}
				EpisodePayerPlanTbl epPlan=util.getActivePayerPlanForPatient(request.getParameter("patientId"),request.getParameter("episodeId"));
				int serRows			=	0 ;
				int drugRows		=	0 ;
				int bloodBankSerRows = 0;
				
				if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
					serRows		=	Integer.parseInt(request.getParameter("serviceTblLength"));
					serviceFlag	=	false;
				}
				if(request.getParameter("drugstablelength")!=null && !request.getParameter("drugstablelength").equals("")){
					drugRows	=	Integer.parseInt(request.getParameter("drugstablelength"));
					drugFlag	=	false;
				}
				if(request.getParameter("bloodBankServiceTblLength")!=null && !request.getParameter("bloodBankServiceTblLength").equals("")){
					bloodBankSerRows	=	Integer.parseInt(request.getParameter("bloodBankServiceTblLength"));
				}
				if(request.getParameter("consultingDrId")!=null && !request.getParameter("consultingDrId").equalsIgnoreCase("")){
					emp.setEmployeeId(Long.parseLong(request.getParameter("consultingDrId")));
				}
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				String orderId	=	"";
				if(serRows>0 || drugRows>0 || bloodBankSerRows>0){
					orderId	=	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				}
				MsMatServiceHeaderSpTbl matSer=null;
				MasterMaterialGroupSpTbl matSergrp=null;
				MasterDepartmentTbl dept=null;
				ArrayList serviceList	=	new ArrayList();
				EpisodeServiceRenderedTbl  esr  = null;
				MsMatServiceHeaderSpTbl msMatService	=null;
				String materialServiceSpId	=	"";
				for(int i=1;i<=serRows;i++){
					
					int noOfRows = 1,frequency = 1, duration =1;
					boolean insertFlag	=	true;
					if(request.getParameter("frequency"+i)!=null && !request.getParameter("frequency"+i).equals("")){
						frequency =Integer.parseInt(request.getParameter("frequency"+i));
					}
					else{
					}
					if(request.getParameter("durationS"+i)!=null && !request.getParameter("durationS"+i).equals("")){
						duration = Integer.parseInt(request.getParameter("durationS"+i));
					}
					noOfRows = frequency * duration;
					if(request.getParameter("serviceItemID"+i)!=null && !request.getParameter("serviceItemID"+i).equals("")){
						materialServiceSpId	=	(request.getParameter("serviceItemID"+i));
					}
					if(materialServiceSpId!=null && materialServiceSpId.length()>0){
						msMatService	=	(MsMatServiceHeaderSpTbl)util.getObject("MsMatServiceHeaderSpTbl", "materialServiceSpId", materialServiceSpId, 0, 0);
					}
					
					for(int j=1;j<=noOfRows;j++){
						if(request.getParameter("matMtposMara"+i)!=null && request.getParameter("matMtposMara"+i).equalsIgnoreCase("ZSUR")){}
						if(insertFlag){
							esr  = new EpisodeServiceRenderedTbl();
							esr.setPatientDetailsTbl(pat);
							esr.setEpisodeDetailsTbl(epd);
							esr.setEmpDetailsTblOnBehalfOrderBy(emp);
							if(request.getParameter("serviceGroupID"+i)!=null && !request.getParameter("serviceGroupID"+i).equals("")){
								matSergrp=new MasterMaterialGroupSpTbl();
								matSergrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("serviceGroupID"+i)));
							}
							esr.setMasterMaterialGroupSpTbl(matSergrp);
							if(request.getParameter("serviceDepartmentID"+i)!=null && !request.getParameter("serviceDepartmentID"+i).equals("")){
								dept=new MasterDepartmentTbl();
								dept.setDeptId(Integer.parseInt(request.getParameter("serviceDepartmentID"+i)));
								esr.setMasterDepartmentTbl(dept);
							}
							esr.setMasterDepartmentTbl(dept);
							
							if(request.getParameter("serviceItemID"+i)!=null && !request.getParameter("serviceItemID"+i).equals("")){
								matSer=new MsMatServiceHeaderSpTbl();
								matSer.setMaterialServiceSpId(request.getParameter("serviceItemID"+i));
							}
							esr.setMsMatServiceHeaderSpTbl(matSer);
							
							if(msMatService!=null){
								esr.setMsMatServiceHeaderSpTbl(msMatService);
								esr.setServiceAlias(msMatService.getMaterialDesc());
							}
							esr.setServiceAvail((byte)0)  ;
							esr.setConfirmedQty(0);
							MsServicePackRateTbl serPack=null;
							if(request.getParameter("serPackId"+i) != null && !request.getParameter("serPackId"+i).equals("")) {
								serPack=new MsServicePackRateTbl();
								serPack.setServicePackRateId(Integer.parseInt(request.getParameter("serPackId"+i)));
							}
							esr.setMsServicePackRateTbl(serPack);
							if(request.getParameter("servicePrice"+i)!=null && !request.getParameter("servicePrice"+i).equals("")){
								esr.setServicePrice(Double.parseDouble(request.getParameter("servicePrice"+i)));
							} else {
								esr.setServicePrice(0d);
							}
							esr.setQuantity(1);
							
							
							esr.setDeleteFlag((byte)1);
							if(orderId!=null && !orderId.equals("")){
								esr.setOrderId(orderId);
							}
							if(request.getParameter("frequency"+i)!=null && !request.getParameter("frequency"+i).equals("")){
								esr.setDosage(request.getParameter("frequency"+i));  
							}
							if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
								esr.setDurationUom(request.getParameter("uom"+i));
							}
							if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equals("")){
								esr.setPharmacyDuration(request.getParameter("duration"+i)); 
							}
							if(request.getParameter("serReasons"+i)!=null && !request.getParameter("serReasons"+i).equals("")){
								esr.setReasonForProcedures(request.getParameter("serReasons"+i)); 
							}
							if(request.getParameter("serComments"+i)!=null && !request.getParameter("serComments"+i).equals("")){
								esr.setRemarks(request.getParameter("serComments"+i)); 
							}
							if(request.getParameter("serPriority"+i)!=null && !request.getParameter("serPriority"+i).equals("")){
								esr.setPriority((byte)1); 
							}else{
								esr.setPriority((byte)0); 
							}
							
							if(request.getParameter("serviceCode"+i)!=null && !request.getParameter("serviceCode"+i).equals("")){
								 esr.setServiceCode(request.getParameter("serviceCode"+i));
							}
							if(request.getParameter("capturedFrom"+i)!=null && !request.getParameter("capturedFrom"+i).equals("")){
								esr.setCaptureFrom(request.getParameter("capturedFrom"+i));
							}else{
								esr.setCaptureFrom("OPServiceBilling");
							}
							esr.setMsCustomerSpTbl(epPlan.getMsCustomerSpTbl());
							esr.setGeneratedTime(resultDate);
							
							esr.setPharmacyConfirmQuantity(0);
							esr.setDiscountFlag((byte)0);
							esr.setPaymentFlag((byte)0);
							esr.setDeleteFlag((byte)1);
							esr.setBomId(0);
							esr.setServiceStatus((byte)0);
							esr.setGeneratedBy(genBy);
							esr.setGeneratedDate(resultDate);
							esr.setIsCompletelyPaid((byte)0);
							esr.setProcessId(request.getParameter("episodeId"));
							esr.setAuthorizeFlag((byte)0);
							esr.setEmpDetailsTblOnBehalfOrderBy(emp);
							esr.setRefundFlag((byte)0);
							esr.setDelete((byte)0);
							esr.setAbhaLinked("false");
							serviceList.add(esr);
							
						}//end of insert if
						
					}//end of for loop
				}
				
				synchronized (this) {
					if(serviceList.size()>0){
						
							Iterator sit=serviceList.iterator();
							EpisodeServiceRenderedTbl ep	= null;
							EpisodeServiceRenderedTbl eps	= null;
							while(sit.hasNext()){
								ep	=	(EpisodeServiceRenderedTbl)sit.next();
								if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
									ep.setPageId("Request");
								}
								serviceFlag=util.save(ep);
									if(serviceFlag){
										if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
											eps	=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", ep.getServiceRenderedId(), 0);
											xmlDao.createRadiologyXMLFile(eps);
										}
										if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==29){
											eps	=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", ep.getServiceRenderedId(), 0);
											xmlDao.getLabFilteredParamList(eps);
										}
									}
							}
							serviceFlag=true;
						
					}else{
						serviceFlag=true;
					}
				}
				if(serviceFlag){
					PatientPrescribeDrugsTbl drugs = null;
					EpisodeServiceRenderedTbl  espd =null;
					MasterDepartmentTbl  mdtd 		=null;
					MasterRouteTbl route			=	null;
					
					MasterMaterialGroupSpTbl matGrp	=	null;
					for(int i=1;i<=drugRows;i++){
						
						if(request.getParameter("hdrugss"+i)!=null && !request.getParameter("hdrugss"+i).equals("")){
							materialServiceSpId	=	request.getParameter("hdrugss"+i);
						}
						if(materialServiceSpId!=null && materialServiceSpId.length()>0){
							msMatService	=	(MsMatServiceHeaderSpTbl)util.getObject("MsMatServiceHeaderSpTbl", "materialServiceSpId", materialServiceSpId, 0, 0);
						}
						if(request.getParameter("epdType")!=null && (request.getParameter("epdType").equalsIgnoreCase("OPD") || request.getParameter("epdType").equalsIgnoreCase("proc") || request.getParameter("epdType").equalsIgnoreCase("hlck") || request.getParameter("epdType").equalsIgnoreCase("diag"))){
							drugs = new PatientPrescribeDrugsTbl();
							drugs.setPatientDetailsTbl(pat);
							drugs.setEpisodeDetailsTbl(epd);
							drugs.setEmpDetailsTblOnBehalfOrderBy(emp);
							if(request.getParameter("hdrugss"+i)!=null && !request.getParameter("hdrugss"+i).equals("")){
								matSer	=	new MsMatServiceHeaderSpTbl();
								matSer.setMaterialServiceSpId(request.getParameter("hdrugss"+i));
							}
							drugs.setMsMatServiceHeaderSpTbl(matSer);
							if(request.getParameter("route"+i)!=null && !request.getParameter("route"+i).equals("")){
								route	=	new MasterRouteTbl();
								route.setRouteCode(request.getParameter("route"+i));
							}
							drugs.setMasterRouteTbl(route);
							if(request.getParameter("durationUom"+i)!=null && !request.getParameter("durationUom"+i).equalsIgnoreCase("")){
								drugs.setDurationUom(request.getParameter("durationUom"+i));
							}
							if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equalsIgnoreCase("")){
								drugs.setDuration(request.getParameter("duration"+i));
							}
							if(request.getParameter("predescription"+i)!=null && !request.getParameter("predescription"+i).equalsIgnoreCase("")){
								drugs.setDescription(request.getParameter("predescription"+i));
							}
							if(request.getParameter("hQuantity"+i)!=null && !request.getParameter("hQuantity"+i).equalsIgnoreCase("")){
								Double qty=Math.ceil(Integer.parseInt(request.getParameter("hQuantity"+i))*Double.parseDouble(request.getParameter("dosageQty"+i)));
								drugs.setQuantity(qty.intValue());
							}
							if(request.getParameter("dosages"+i)!=null && !request.getParameter("dosages"+i).equalsIgnoreCase("")){
								drugs.setDosage(request.getParameter("dosages"+i));
							}
							if(request.getParameter("dosageQty"+i)!=null && !request.getParameter("dosageQty"+i).equalsIgnoreCase("")){
								drugs.setDosageQuantity(request.getParameter("dosageQty"+i));
							}
							drugs.setCaptureFrom("ClinicalRecord");
							drugs.setPaymentFlag((byte)0);
							drugs.setGeneratedDate(resultDate);
							drugs.setGeneratedTime(resultDate);
							drugs.setGeneratedBy(genBy);
							drugs.setChangeQuantity(0);
							if(orderId!=null && !orderId.equals("")){
								drugs.setOrderId(orderId);
							}
							drugFlag	=	util.save(drugs);
							message="Saved Successfully";
							drugFlag=true;
						} else {
							
							espd = new EpisodeServiceRenderedTbl();
							mdtd 		= new MasterDepartmentTbl();
							espd.setPatientDetailsTbl(pat);
							espd.setEpisodeDetailsTbl(epd);
							espd.setEmpDetailsTblOnBehalfOrderBy(emp);
							if(msMatService!=null ){
									mdtd=new MasterDepartmentTbl();
									matGrp=new MasterMaterialGroupSpTbl();
									if(msMatService.getMasterDepartmentTbl()!=null)
									mdtd.setDeptId(msMatService.getMasterDepartmentTbl().getDeptId());
									espd.setMasterDepartmentTbl(mdtd);
									
									if(msMatService.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null)
									matGrp.setMaterialGroupSpId(msMatService.getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
									espd.setMasterMaterialGroupSpTbl(matGrp);
							}
							if(request.getParameter("hdrugss"+i)!=null && !request.getParameter("hdrugss"+i).equals("")){
								matSer	=	new MsMatServiceHeaderSpTbl();
								matSer.setMaterialServiceSpId(request.getParameter("hdrugss"+i));
								espd.setMsMatServiceHeaderSpTbl(matSer);
							}
							
							
							if(request.getParameter("route"+i)!=null && !request.getParameter("route"+i).equals("")){
								route	=	new MasterRouteTbl();
								route.setRouteCode(request.getParameter("route"+i));
							}
							if(request.getParameter("startTime"+i)!=null && !request.getParameter("startTime"+i).equalsIgnoreCase("")){
								String tim[]=request.getParameter("startTime"+i).split(":");
								Calendar cal = Calendar.getInstance();
								cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(tim[0]));
								cal.set(Calendar.MINUTE,Integer.parseInt(tim[1]));
								cal.set(Calendar.SECOND,0);
								cal.set(Calendar.MILLISECOND,0);
								espd.setMarStartTime(cal.getTime());
							}
							espd.setMasterRouteTbl(route);
							espd.setServicePrice(0.00);
							espd.setServiceAvail((byte )0);
							espd.setMsCustomerSpTbl(epPlan.getMsCustomerSpTbl());
							String dosages	=	"";
							double dosageQty=0.00;
							if(request.getParameter("dosages"+i)!=null && !request.getParameter("dosages"+i).equalsIgnoreCase("")){
								espd.setDosage(request.getParameter("dosages"+i));
								dosages     = request.getParameter("dosages"+i);
							}
							else{
								dosageQty=0.00;
							}
								
							String durationUom    = "";
							if(request.getParameter("durationUom"+i)!=null && !request.getParameter("durationUom"+i).equalsIgnoreCase("")){
								espd.setDurationUom(request.getParameter("durationUom"+i));
								durationUom        = request.getParameter("durationUom"+i);
							}
							String duration	=	"";
							if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equalsIgnoreCase("")){
								espd.setPharmacyDuration(request.getParameter("duration"+i));
								duration    = request.getParameter("duration"+i);
							}
							if(request.getParameter("dosageQty"+i)!=null && !request.getParameter("dosageQty"+i).equalsIgnoreCase("")){
								espd.setDosageQuantity(request.getParameter("dosageQty"+i));
								dosageQty=Double.parseDouble(request.getParameter("dosageQty"+i));
							}
							int quant 		=	0;
							if(dosages!=null && !dosages.equals("")){
								int calDosage = 0;
								if(dosages.equals("OD") || dosages.equals("HS") || dosages.equals("SOS") || dosages.equals("STAT")){
									calDosage 	= 	1;
								} else if(dosages.equals("BD")){
									calDosage 	= 	2;
								} else if(dosages.equals("TD")){
									calDosage 	= 	3;
								} else if(dosages.equals("QD")){
									calDosage 	= 	4;
								} 
								if(duration!=null && !duration.equals("")){
									int dur =	Integer.parseInt(duration);
									int calDUom = 0;												
									if(durationUom!=null && !durationUom.equals("")){
										if(durationUom.equals("Day(s)")) {
											calDUom = 	1;
										} else if(durationUom.equals("Week(s)")) {
											calDUom = 	7;
										} else if(durationUom.equals("Month(s)")) {
											calDUom = 	30;
										} else if(durationUom.equals("Year(s)")) {
											calDUom = 	365;
										}
										Double qty= Math.ceil(calDosage * dur * calDUom * dosageQty);
										quant = qty.intValue(); ;
									}
								}
							}
							
							
							if(request.getParameter("buildMar"+i)!=null && !request.getParameter("buildMar"+i).equals("")){
								espd.setMarFlag((byte)1); 
							}else{
								espd.setMarFlag((byte)0); 
							}
							if(request.getParameter("predescription"+i)!=null && !request.getParameter("predescription"+i).equalsIgnoreCase("")){
								espd.setRemarks(request.getParameter("predescription"+i));
							}
							if(request.getParameter("drugCapturedFrom"+i)!=null && !request.getParameter("drugCapturedFrom"+i).equalsIgnoreCase("")){
								espd.setCaptureFrom(request.getParameter("drugCapturedFrom"+i));
							}else{
								espd.setCaptureFrom("ClinicalRecord");
							}
							espd.setQuantity(quant);
							espd.setConfirmedQty(0);
							espd.setMarQuantity(0);
							espd.setPharmacyConfirmQuantity(0);
							espd.setReturnQty(0l);
							espd.setPriority((byte)0);
							espd.setBomId(0);
							espd.setDiscountFlag((byte)0);
							espd.setPaymentFlag((byte)0);
							espd.setDeleteFlag((byte)1);
							espd.setAuthorizeFlag((byte)0);
							espd.setGeneratedBy(genBy);
							espd.setGeneratedDate(resultDate);
							espd.setGeneratedTime(resultDate);
							espd.setEmpDetailsTblOnBehalfOrderBy(emp);
							espd.setRefundFlag((byte)0);
							espd.setAbhaLinked("false");
							if(orderId!=null && !orderId.equals("")){
								espd.setOrderId(orderId);
							}
							if(empTypeId==1014 || empTypeId==1109 || empTypeId==1001 || empTypeId==1212 || empTypeId==1076 || empTypeId==1043 || empTypeId==1171 || empTypeId==1075 ){
								espd.setStatus("OT Pharmacy");
							}else{
								espd.setStatus("IP Pharmacy");
							}
							synchronized (this) {
								util.save(espd);
							}
							message="Saved Successfully";
							drugFlag=true;
						}
					}
				}
				if(drugFlag){
					DieticianWorklistTbl ipDiet=null;
					MasterDietTypeTbl dietType=null;
					for (int i=1;i<=3;i++){
						ipDiet=new DieticianWorklistTbl();
						if(request.getParameter("dietType"+i)!=null && !request.getParameter("dietType"+i).equalsIgnoreCase("")){
							dietType=new MasterDietTypeTbl();
							dietType.setDietTypeId(Integer.parseInt(request.getParameter("dietType"+i)));
						}
						ipDiet.setMasterDietTypeTbl(dietType);
						ipDiet.setPatientDetailsTbl(pat);
						ipDiet.setEpisodeDetailsTbl(epd);
						ipDiet.setIsDelivered("0");
						ipDiet.setEmpDetailsTblOnBehalfOrderBy(emp);
						ipDiet.setMealType(request.getParameter("mealType"+i));
						ipDiet.setGeneratedBy(genBy);
						ipDiet.setGeneratedDate(resultDate);
						if(request.getParameter("dietType"+i)!=null && !request.getParameter("dietType"+i).equalsIgnoreCase("")){
							dietType=new MasterDietTypeTbl();
							dietType.setDietTypeId(Integer.parseInt(request.getParameter("dietType"+i)));
							boolean checkFlag	=	util.checkDietOrderFromClinical(pat.getPatientId(), epd.getEpisodeId(), ipDiet.getMealType());
							if(!checkFlag){
								util.save(ipDiet);
							}
							message="Saved Successfully";
						}
					}
				}
				TurnAroundConsTbl turn		=	null;
				if((request.getParameter("physianAdvice")!=null && !request.getParameter("physianAdvice").equals("")) || (request.getParameter("adviceAdmissionCheck")!=null && request.getParameter("adviceAdmission")!=null && !request.getParameter("adviceAdmission").equals("")) ){
					physicianAdvice = new PatientPhysicianAdviceTbl();
					if(request.getParameter("tatId")!=null && !request.getParameter("tatId").equalsIgnoreCase("")){
						turn			=	new TurnAroundConsTbl();
						turn.setTatId(Integer.parseInt(request.getParameter("tatId")));
						physicianAdvice.setTurnAroundConsTbl(turn);
					}
					physicianAdvice.setPatientDetailsTbl(pat);
					physicianAdvice.setEpisodeDetailsTbl(epd);
					if(request.getParameter("physianAdvice")!=null && !request.getParameter("physianAdvice").equalsIgnoreCase("")){
						physicianAdvice.setRemarks(request.getParameter("physianAdvice"));
					}
					physicianAdvice.setGeneratedDate(resultDate);
					physicianAdvice.setEmpDetailsTbl(emp);
					physicianAdvice.setUserProfilesTbl(user);
					
					if(request.getParameter("adviceAdmissionCheck")!=null && request.getParameter("adviceAdmission")!=null && !request.getParameter("adviceAdmission").equals("")){
						physicianAdvice.setIsAdmissionAdvice((byte)1);
						physicianAdvice.setAdmissionAdvice(request.getParameter("adviceAdmission"));
					}else{
						physicianAdvice.setIsAdmissionAdvice((byte)0);
					}
					util.save(physicianAdvice);
					message="Saved Successfully";
				}
				
				turn		=	null;
				PatientPendingInvestigationsTbl pendingInvestigations = null;
				if(request.getParameter("pendingInvestigations")!=null && !request.getParameter("pendingInvestigations").equals("") ){
					pendingInvestigations = new PatientPendingInvestigationsTbl();
					if(request.getParameter("tatId")!=null && !request.getParameter("tatId").equalsIgnoreCase("")){
						turn			=	new TurnAroundConsTbl();
						turn.setTatId(Integer.parseInt(request.getParameter("tatId")));
						pendingInvestigations.setTurnAroundConsTbl(turn);
					}
					pendingInvestigations.setPatientDetailsTbl(pat);
					pendingInvestigations.setEpisodeDetailsTbl(epd);
					pendingInvestigations.setRemarks(request.getParameter("pendingInvestigations"));
					pendingInvestigations.setGeneratedDate(resultDate);
					pendingInvestigations.setEmpDetailsTbl(emp);
					pendingInvestigations.setUserProfilesTbl(user);
					util.save(pendingInvestigations);
					message="Saved Successfully";
				}
				
				turn		=	null;
				PatientFollowupAdviseTbl followupAdvise = null;
				if(request.getParameter("followupAdvice")!=null && !request.getParameter("followupAdvice").equals("") ){
					followupAdvise = new PatientFollowupAdviseTbl();
					if(request.getParameter("tatId")!=null && !request.getParameter("tatId").equalsIgnoreCase("")){
						turn			=	new TurnAroundConsTbl();
						turn.setTatId(Integer.parseInt(request.getParameter("tatId")));
						followupAdvise.setTurnAroundConsTbl(turn);
					}
					followupAdvise.setPatientDetailsTbl(pat);
					followupAdvise.setEpisodeDetailsTbl(epd);
					followupAdvise.setRemarks(request.getParameter("followupAdvice"));
					followupAdvise.setGeneratedDate(resultDate);
					followupAdvise.setEmpDetailsTbl(emp);
					followupAdvise.setUserProfilesTbl(user);
					util.save(followupAdvise);
					message="Saved Successfully";
				}
				
				if(request.getParameter("appointmentDate")!=null && !request.getParameter("appointmentDate").equals("")){
					boolean apptFlag	=	false;
					boolean availflag	=	util.checkNextAppointmentDate(epd.getEpisodeId(),request.getParameter("tatId"));
					if(!availflag){
						if(request.getParameter("appointmentTableLength")!=null && !request.getParameter("appointmentTableLength").equals("")){
							if(Integer.parseInt(request.getParameter("appointmentTableLength")) == 0){
								apptFlag	=	true;
							}
						}else{
							apptFlag		=	true;
						}
						if(apptFlag){
							followupAdvise = new PatientFollowupAdviseTbl();
							if(request.getParameter("tatId")!=null && !request.getParameter("tatId").equalsIgnoreCase("")){
								turn			=	new TurnAroundConsTbl();
								turn.setTatId(Integer.parseInt(request.getParameter("tatId")));
								followupAdvise.setTurnAroundConsTbl(turn);
							}
							followupAdvise.setPatientDetailsTbl(pat);
							followupAdvise.setEpisodeDetailsTbl(epd);
							followupAdvise.setGeneratedDate(resultDate);
							followupAdvise.setEmpDetailsTbl(emp);
							followupAdvise.setUserProfilesTbl(user);
							util.save(followupAdvise);
							message="Saved Successfully";
						}
					}
				}
				
				response.getWriter().print(message);
				response.setContentType("text/html");
			    PrintWriter out 				= 	response.getWriter();
			    out.flush();
			    if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			    	request.setAttribute("patientId",request.getParameter("patientId").toString());
			    }
			    if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			    	request.setAttribute("episodeId",request.getParameter("episodeId").toString());
			    }
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    } else {
			    	request.setAttribute("stat",message);
					return mapping.findForward("success");
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
	 
	 //Added by srikar
	 public ActionForward oPServiceBillingRdirect(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
				String epdPatId	=	request.getParameter("patientId");
				request.setAttribute("epdPatId",epdPatId);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
				String epdEpisodeId	=	request.getParameter("episodeId");
				request.setAttribute("epdid",epdEpisodeId);
			}
			return mapping.findForward("oPServiceBillingRdirect");
		}
	 
	 public ActionForward oPServiceDiscountRedirect(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			try {
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
					String epdPatId	=	request.getParameter("patientId");
					request.setAttribute("epdPatId",epdPatId);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
					String epdEpisodeId	=	request.getParameter("episodeId");
					request.setAttribute("epdid",epdEpisodeId);
				}
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				e.printStackTrace();
			}
			return mapping.findForward("oPServiceDiscountRedirect");
		}
	 // added Anilkumar..... for ip investigation billing. 
	 public ActionForward saveIpServiceBilling(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			try{
				long serverTime 				=	System.currentTimeMillis(); // Get current server time.
				Date resultDate		 			=	new Date(serverTime);
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				String sucess ="";
				Double payingAmount=0.00,totAmt=0.00,bal=0.00;
				int fullPayment								=	0;
				String patientId							=	"";
				String episodeId							=	"";		
				String paymentType							=	"";	
				String servicePrice							=	"";
				boolean appStatus 							=	false;
				PatientDetailsTbl pat			=	null;
				EpisodeDetailsTbl epd			=	null;
				EmpDetailsTbl emp				=	new EmpDetailsTbl();
				PaymentDetailsTbl pbean						=	new PaymentDetailsTbl();
				PaymentInvoiceVO	paymentVO2	=	null;
				MultiModePaymentDetailsTbl multiModePay		=	null;
				MasterPaymentModeTbl payMode				=	null;
				ArrayList<PaymentInvoiceVO>	dzList	=	new		ArrayList<PaymentInvoiceVO>();
				ArrayList<MultiModePaymentDetailsTbl>	payModeList		=	new		ArrayList<MultiModePaymentDetailsTbl>();
				String message					=	"";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
					pat				=	new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
					patientId = request.getParameter("patientId");
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
					epd				=	new EpisodeDetailsTbl();
					epd.setEpisodeId(request.getParameter("episodeId"));
					episodeId = request.getParameter("episodeId");
				}
				String episodeType							=	"";
				EpisodeDetailsTbl e =(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0l);
				if(e!=null && e.getEpisodeType()!=null){
					episodeType=e.getEpisodeType();
				}
				if(request.getParameter("paymentType")!=null && !request.getParameter("paymentType").equalsIgnoreCase("") && request.getParameter("paymentType").equalsIgnoreCase("cash")){
					 paymentType							=	"IPAR";
				}else if(request.getParameter("paymentType")!=null && !request.getParameter("paymentType").equalsIgnoreCase("") && request.getParameter("paymentType").equalsIgnoreCase("credit")){
					 paymentType							=	"CREDIT";
				}
				if(request.getParameter("recAmt")!=null && !request.getParameter("recAmt").equals("")){
					payingAmount						=	Double.parseDouble(request.getParameter("recAmt"));
				}
				if(request.getParameter("netAmt")!=null && !request.getParameter("netAmt").toString().equals("")){
					totAmt							= 	Double.parseDouble(request.getParameter("netAmt"));
				}if(request.getParameter("bal")!=null && !request.getParameter("bal").toString().equals("")){
					bal							= 	Double.parseDouble(request.getParameter("bal"));
				}
			    int compare = Double.compare(payingAmount,totAmt);
			    if (compare == 0) {
			    	fullPayment = 1;
			    }
				EpisodePayerPlanTbl epPlan=util.getActivePayerPlanForPatient(request.getParameter("patientId"),request.getParameter("episodeId"));
				int serRows			=	0 ;
				int drugRows		=	0 ;
				int bloodBankSerRows = 0;
				
				if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
					serRows		=	Integer.parseInt(request.getParameter("serviceTblLength"));
				}
				if(request.getParameter("orderById")!=null && !request.getParameter("orderById").equalsIgnoreCase("")){
					emp.setEmployeeId(Long.parseLong(request.getParameter("orderById")));
				}else{
					emp=user.getEmpDetailsTbl();
				}
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				String orderId	=	"";
				if(serRows>0 || drugRows>0 || bloodBankSerRows>0){
					orderId	=	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
				}
				MsMatServiceHeaderSpTbl matSer=null;
				MasterMaterialGroupSpTbl matSergrp=null;
				MasterDepartmentTbl dept=null;
				ArrayList serviceList	=	new ArrayList();
				EpisodeServiceRenderedTbl  esr  = null;
				String materialServiceSpId	=	"";
				for(int i=1;i<=serRows;i++){
					
					int noOfRows = 1,frequency = 1, duration =1;
					boolean insertFlag	=	true;
					if(request.getParameter("frequency"+i)!=null && !request.getParameter("frequency"+i).equals("")){
						frequency =Integer.parseInt(request.getParameter("frequency"+i));
					}
					if(request.getParameter("durationS"+i)!=null && !request.getParameter("durationS"+i).equals("")){
						duration = Integer.parseInt(request.getParameter("durationS"+i));
					}
					noOfRows = frequency * duration;
					if(request.getParameter("serviceItemID"+i)!=null && !request.getParameter("serviceItemID"+i).equals("")){
						materialServiceSpId	=	(request.getParameter("serviceItemID"+i));
					}
					for(int j=1;j<=noOfRows;j++){
						if(request.getParameter("matMtposMara"+i)!=null && request.getParameter("matMtposMara"+i).equalsIgnoreCase("ZSUR")){}
						if(insertFlag){
							esr  = new EpisodeServiceRenderedTbl();
							esr.setPatientDetailsTbl(pat);
							esr.setEpisodeDetailsTbl(epd);
							esr.setEmpDetailsTblOnBehalfOrderBy(emp);
							if(request.getParameter("serviceGroupID"+i)!=null && !request.getParameter("serviceGroupID"+i).equals("")){
								matSergrp=new MasterMaterialGroupSpTbl();
								matSergrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("serviceGroupID"+i)));
							}
							esr.setMasterMaterialGroupSpTbl(matSergrp);
							if(request.getParameter("serviceDepartmentID"+i)!=null && !request.getParameter("serviceDepartmentID"+i).equals("")){
								dept=new MasterDepartmentTbl();
								dept.setDeptId(Integer.parseInt(request.getParameter("serviceDepartmentID"+i)));
								esr.setMasterDepartmentTbl(dept);
							}
							esr.setMasterDepartmentTbl(dept);
							
							if(request.getParameter("serviceItemID"+i)!=null && !request.getParameter("serviceItemID"+i).equals("")){
								matSer=new MsMatServiceHeaderSpTbl();
								matSer.setMaterialServiceSpId(request.getParameter("serviceItemID"+i));
							}
							esr.setMsMatServiceHeaderSpTbl(matSer);
							esr.setConfirmedQty(0);
							MsServicePackRateTbl serPack=null;
							if(request.getParameter("serPackId"+i) != null && !request.getParameter("serPackId"+i).equals("")) {
								serPack=new MsServicePackRateTbl();
								serPack.setServicePackRateId(Integer.parseInt(request.getParameter("serPackId"+i)));
							}
							esr.setMsServicePackRateTbl(serPack);
							if(request.getParameter("servicePrice"+i)!=null && !request.getParameter("servicePrice"+i).equals("")){
								servicePrice = request.getParameter("servicePrice"+i);
								esr.setServicePrice(Double.parseDouble(request.getParameter("servicePrice"+i)));
							} else {
								esr.setServicePrice(0d);
							}
							if(servicePrice.equals("0.0")) {
							esr.setServiceAvail((byte)0);
							}else {
								esr.setServiceAvail((byte)0);
							}
							esr.setQuantity(1);
							esr.setDeleteFlag((byte)1);
							esr.setDelete((byte)0);
							if(orderId!=null && !orderId.equals("")){
								esr.setOrderId(orderId);
							}
							if(request.getParameter("frequency"+i)!=null && !request.getParameter("frequency"+i).equals("")){
								esr.setDosage(request.getParameter("frequency"+i));  
							}
							if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
								esr.setDurationUom(request.getParameter("uom"+i));
							}
							if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equals("")){
								esr.setPharmacyDuration(request.getParameter("duration"+i)); 
							}
							if(request.getParameter("serReasons"+i)!=null && !request.getParameter("serReasons"+i).equals("")){
								esr.setReasonForProcedures(request.getParameter("serReasons"+i)); 
							}
							if(request.getParameter("serComments"+i)!=null && !request.getParameter("serComments"+i).equals("")){
								esr.setRemarks(request.getParameter("serComments"+i)); 
							}
							if(request.getParameter("serPriority"+i)!=null && !request.getParameter("serPriority"+i).equals("")){
								esr.setPriority((byte)1); 
							}else{
								esr.setPriority((byte)0); 
							}
							if(request.getParameter("serviceAlias"+i)!=null && !request.getParameter("serviceAlias"+i).equals("")){
								 esr.setServiceAlias(request.getParameter("serviceAlias"+i));
							}
							if(request.getParameter("serviceCode"+i)!=null && !request.getParameter("serviceCode"+i).equals("")){
								 esr.setServiceCode(request.getParameter("serviceCode"+i));
							}
							if(request.getParameter("capturedFrom"+i)!=null && !request.getParameter("capturedFrom"+i).equals("")){
								esr.setCaptureFrom(request.getParameter("capturedFrom"+i));
							}else{
								esr.setCaptureFrom("IPServiceBilling");
							}
							esr.setMsCustomerSpTbl(epPlan.getMsCustomerSpTbl());
							esr.setGeneratedTime(resultDate);
							esr.setPharmacyConfirmQuantity(0);
							esr.setDiscountFlag((byte)0);
							esr.setPaymentFlag((byte)1);
							esr.setDeleteFlag((byte)1);
							esr.setBomId(0);
							esr.setServiceStatus((byte)0);
							esr.setGeneratedBy(genBy);
							esr.setGeneratedDate(resultDate);
							esr.setIsCompletelyPaid((byte)0);
							esr.setProcessId(request.getParameter("episodeId"));
							esr.setAuthorizeFlag((byte)0);
							esr.setEmpDetailsTblOnBehalfOrderBy(emp);
							esr.setRefundFlag((byte)0);
							esr.setAbhaLinked("false");
							serviceList.add(esr);
						}//end of insert if
					}//end of for loop
				}
				synchronized (this) {
					if(serviceList.size()>0){
						if(episodeType!=null && (episodeType.equalsIgnoreCase("IPD") || episodeType.equalsIgnoreCase("DAC") || episodeType.equalsIgnoreCase("EMG"))){
									Iterator sit=serviceList.iterator();
									EpisodeServiceRenderedTbl ep	= null;
									while(sit.hasNext()){
										ep	=	(EpisodeServiceRenderedTbl)sit.next();
										if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
											ep.setPageId("Request");
										}
										boolean flag=util.save(ep);
										EpisodeServiceRenderedTbl eps	= null;
										if(flag){
											if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
												eps	=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", ep.getServiceRenderedId(), 0);
												xmlDao.createRadiologyXMLFile(eps);
											}
											if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==29){
												eps	=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", ep.getServiceRenderedId(), 0);
												xmlDao.getLabFilteredParamList(eps);
											}
										}
										message="Saved Successfully";
									}
						}else{
							Iterator sit=serviceList.iterator();
							EpisodeServiceRenderedTbl ep	= null;
							while(sit.hasNext()){
								ep	=	(EpisodeServiceRenderedTbl)sit.next();
								if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
									ep.setPageId("Request");
								}
							}
						}
				if(paymentType!=null && !paymentType.equals("") && !paymentType.equals("CREDIT") && payingAmount!=null )	{				
						if(request.getParameter("recAmt")!=null && !request.getParameter("recAmt").equals("")){
						 payingAmount = Double.parseDouble(request.getParameter("recAmt"));	
						 pbean.setTotalAmount(payingAmount);
						}
						String receiptId = "";
						String patientname							=	request.getParameter("patientName");	
						pbean.setPatientName(patientname);
					    if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
					    	orderId     =   request.getParameter("orderId");
					    }
						request.setAttribute("form",pbean);	
						pbean.setEpisodeType(episodeType);
						pat.setPatientId(patientId);
						pbean.setPatientDetailsTbl(pat);
						epd.setEpisodeId(episodeId);
						pbean.setEpisodeDetailsTbl(epd);
						pbean.setPaymentType(paymentType);	
						pbean.setTotalAmount(payingAmount);			
						pbean.setFullPayment((byte)fullPayment);		
						pbean.setIpAddress(util.getClientIpAddress(request));
						Integer payModeTblLength		=	0;
						if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
							payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
						}
						String	holderName	=	"";
						String	cardNumber	=	"";
						String	bankName	=	"";
						String	cardType	=	"";
						String	batchNo		=	"";
						String  approvalNo	=	"";
						Long    tidNo		=	0l;
						Integer patCategoryId	=	dao.getPatientCategory(patientId);
						if(user.getEmpDetailsTbl()!=null){
							genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
						}
						String userBy="";
						if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
							userBy				=	user.getEmpDetailsTbl().getFirstName();
						}
						if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
							userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
						}
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						if(payModeTblLength >= 2){
							for(int i=2; i<=payModeTblLength;i++){
								paymentVO2			=	new PaymentInvoiceVO();
								multiModePay		=	new MultiModePaymentDetailsTbl();
								Double	amt			=	0.0;
								paymentVO2.setPatientId(patientId);
								paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO2.setGenerateDate(resultdate);
								paymentVO2.setPayingAmount(payingAmount);
								paymentVO2.setDisAmount(0.0);//discount is zero in dz
								paymentVO2.setDisByService(0.0);
								paymentVO2.setPatientCategoryCode(patCategoryId);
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
									payMode				=	new  MasterPaymentModeTbl();
									payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
									multiModePay.setMasterPaymentModeTbl(payMode);
								}
								dzList.add(paymentVO2);
								payModeList.add(multiModePay);
							}
						}
						pbean.setPrintCount(0);
						String paymentNo="";
						String id	=	"";
						if(dzList.size()>0){
							id			=	dao.insertIPServicesIntoDb(pbean,user);
						}
						ArrayList list								=	new ArrayList();
						ArrayList	authFinalList = new ArrayList();
						EpisodeServiceRenderedTbl epiBean	=	null;
						
						if(id!=null && !id.equals("")){
							ArrayList<EpisodeServiceRenderedTbl> detailedList	=	(ArrayList<EpisodeServiceRenderedTbl>)util.tableDetailsListOfIpSerBilling("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", episodeId, "orderId", request.getParameter("orderID"), "masterMaterialGroupSpTbl.materialGroupSpId","166","116");
							Iterator it				=	detailedList.iterator();
							while(it.hasNext()) {
								epiBean			=	(EpisodeServiceRenderedTbl)it.next();
								epiBean.setPaymentFlag((byte)1);
								util.update(epiBean);
							}
							if(payModeList.size()>0){
								MultiModePaymentDetailsTbl	bean	=	new MultiModePaymentDetailsTbl();
								Iterator<MultiModePaymentDetailsTbl> payModeIt	=	payModeList.iterator();
								while(payModeIt.hasNext()){
									bean	=	payModeIt.next();
									bean.setPaymentDetailsTbl(pbean);
									util.save(bean);
								}
							}
							request.setAttribute("form",pbean);	
							request.setAttribute("payingAmount",payingAmount);
							pbean.setReceiptId(id);
						if((pbean.getPaymentType().equals("IPAR"))) {
								Integer printCount	=	0;
						    receiptId   =	dao.ipdBillReprint(patientId,episodeId,id,request,payingAmount,totAmt,orderId,bal,paymentType);
							request.setAttribute("receiptId",receiptId);		
							request.setAttribute("status","Services Saved Successfully");	
							sucess								=	"success";
							}
						}else{
							request.setAttribute("status","Services Saving Failed");	
							request.setAttribute("FormBean",pbean);
							sucess="failure";
						}
						for(int i=0;i<dzList.size();i++){
							PaymentInvoiceVO	vo=dzList.get(i);
							vo.setUniqueId(id+"DZ");
							dzList.remove(i);
							dzList.add(i, vo);
						}
						if(dzList.size()>0){
								year = Calendar.getInstance().get(Calendar.YEAR);
								if(paymentNo!=null && !paymentNo.equals("") && !paymentNo.equals("$&") && !paymentNo.equals("$")){
									if((pbean.getPaymentType().equals("IPAR"))) {
										paymentNo			=	paymentNo.substring(0, 10);
									}
									pbean.setBillSpNo(year+"_"+paymentNo);
								}
								pbean.setPaymentDzRefNo(id+"DZ");
								pbean.setIpAddress(util.getClientIpAddress(request));
								pbean.setEpsrtOrderId(orderId);
								util.update(pbean);
						}
					}else{
						String receiptId = "",id="";
						Integer printCount	=	0;
					    receiptId   =	dao.ipdBillReprint(patientId,episodeId,id,request,payingAmount,totAmt,orderId,bal,paymentType);
						request.setAttribute("receiptId",receiptId);		
						request.setAttribute("status","Services Saved Successfully");	
						sucess								=	"success";
					}
				}
			}	
				response.getWriter().print(message);
				response.setContentType("text/html");
			    PrintWriter out 				= 	response.getWriter();
			    out.flush();
			    if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			    	request.setAttribute("patientId",request.getParameter("patientId").toString());
			    }
			    if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			    	request.setAttribute("episodeId",request.getParameter("episodeId").toString());
			    }
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    } else {
			    	request.setAttribute("stat",message);
					return mapping.findForward("success");
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
	// added by Anilkumar for (tarrif updating).
	 
	 public ActionForward chargelist(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		   
			MsServicePackRateTbl bean		=  	null;
			try {
						JsonArray array 				= 	new JsonArray();
						JsonObject object			= 	new JsonObject();
						org.hibernate.classic.Session session  				=	HibernateUtil.getSessionFactory().openSession();
						ArrayList<Object[]> List =	null;	
						
						JsonObject row = null;
						Double charge  = null;
						String materialServiceSpId  = null;
						boolean saveFlag 					=	false;
						MsMatServiceHeaderSpTbl msht 		=	null;
						MasterRateTbl mrt					=	null;
						EmpDetailsTbl empt					=	null;
						MasterRateTypeTbl mrtt				=	null;
						MasterWardOccupancyTypeTbl mwot		=	null;
						MasterClinicTypeTbl mctt			=	null;
						MasterTpaCorporateTbl mtct			=	null;
						MasterCategoryTbl mcat				=	null;
						MasterDepartmentTbl mdept			=	null;
						MsCustomerSpTbl mcust				=	null;
						String genBy="";
						String rateId		=	"";
						String customerId		=	"";
						String rateTypeId		=	"";
						String customerSpCode				=	"";
						UserProfilesTbl user=null;
						String description ="";
						String   charges="";
						bean	=	new 	MsServicePackRateTbl();
						if(request.getParameter("rateId")!=null && !request.getParameter("rateId").equals("")){
							rateId  = request.getParameter("rateId");
							mcust				=	new MsCustomerSpTbl();
							mcust.setCustomerSpCode(request.getParameter("rateId"));
						}
						if(request.getParameter("customerId")!=null && !request.getParameter("customerId").equals("")){
							customerId  =request.getParameter("customerId") ;
							mcust				=	new MsCustomerSpTbl();
							mcust.setCustomerSpCode(request.getParameter("customerId"));
						}
						if(request.getParameter("customerSpCode")!=null && !request.getParameter("customerSpCode").equals("")){
							customerSpCode  =request.getParameter("customerSpCode") ;
						}
						if(request.getParameter("rateTypeId")!=null && !request.getParameter("rateTypeId").equals("")){
							rateTypeId  = request.getParameter("rateTypeId");
							mrtt				=	new MasterRateTypeTbl();
							mrtt.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId")));
						}
						 List                         =         dao.getchargelist(rateId,customerId,rateTypeId);
						if(List!=null && List.size()>0){
							for(Object[] obj:List ){
								row 		= 	new JsonObject();
								if(obj[0]!=null){
									row.addProperty("serviceid",obj[0].toString());
								}else{
									row.addProperty("serviceid","");
								}
								if(obj[1]!=null){
									row.addProperty("charge",obj[1].toString());
								}else{
									row.addProperty("charge","");
								}
								if(obj[2]!=null){
									row.addProperty("Id",obj[2].toString());
								}else{
									row.addProperty("Id","");
								}if(obj[3]!=null){
									row.addProperty("desc1",obj[3].toString());
								}else{
									row.addProperty("desc1","");
								}
								array.add(row);
							}
						}
						List.clear();
						response.setContentType("text/html");
						response.getWriter().print("{\"charge\":"+array.toString()+"}");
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
	  
	   public ActionForward Updatecharge(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		 
			MsServicePackRateTbl bean		=  	null;
			try{
				TokenProcessor tp		=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
				    boolean updateFlag 					=	false;
					MsServicePackRateTbl  msServicePackRateTbl= null;
					MsMatServiceHeaderSpTbl msht 		=	null;
					MasterRateTbl mrt					=	null;
					EmpDetailsTbl empt					=	null;
					MasterRateTypeTbl mrtt				=	null;
					MasterWardOccupancyTypeTbl mwot		=	null;
					MasterClinicTypeTbl mctt			=	null;
					MasterTpaCorporateTbl mtct			=	null;
					MasterCategoryTbl mcat				=	null;
					MasterDepartmentTbl mdept			=	null;
					MsCustomerSpTbl mcust				=	null;
					Date date=null;
					String genBy="";
					UserProfilesTbl user=null;
					String charge ="";
					String rateId		=	"";
					String customerId		=	"";
					String rateTypeId		=	"";
					String customerSpCode				=	"";
					HttpSession userSession	=	request.getSession(false);
					if(request.getParameter("dynamicAppendLength")!=null && !request.getParameter("dynamicAppendLength").equalsIgnoreCase("")){
							int lenthOFcharge=0;
							lenthOFcharge = Integer.parseInt(request.getParameter("dynamicAppendLength"));
							for(int i=1;i<=lenthOFcharge;i++){
								MsServicePackRateTbl mspt= new MsServicePackRateTbl();
								if(request.getParameter("serviceid"+i) != null && !request.getParameter("serviceid"+i).equals("")) {
									String serviceid = request.getParameter("serviceid"+i).toString();
									bean = (MsServicePackRateTbl) util.getObject("MsServicePackRateTbl", "servicePackRateId", serviceid, 0, 0l);
								}
								if(request.getParameter("charge"+i) != null && !request.getParameter("charge"+i).equals("")) {
									bean.setCharge(Double.parseDouble(request.getParameter("charge"+i)));
								}else{
									bean.setCharge(null);
								}
								if(bean.getEmpDetailsTbl() != null){
								}
									updateFlag						    =	util.update(bean);
									
									if(updateFlag) {
									   request.setAttribute("status","charge Updated Successfully");
									} else {
										request.setAttribute("status","Failed To Update charge");
									}
									
							}
				  }
				}
			
			}catch(Exception e){
				log.error(e);
			}
			return mapping.findForward("success");
		}
	   
	    //Added by srikar for IP Investigation Bill reprint 
		 public ActionForward ipInvBillReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
				
				try{
					String patientId	=	"";
					String episodeId	=	"";
					String receiptId	=	"";
					String episodeType	=	"";
					String rectId		=	"";
					String invoiceNo	=	"";
					String billno		=	"";
					Integer printCount	=	0;
					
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
					rectId	=	dao.ipInvBillReprint(patientId,episodeId,receiptId,printCount+1,request);
						if(rectId!=null && !rectId.equals("")){
							dao.updatePrintCount(receiptId,printCount+1);
							request.setAttribute("receiptId", rectId);
						}
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
				}
				return mapping.findForward("success");
			}
		 public ActionForward searchBillReprint(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				//log.info("-----: searchBillReprint Method :-----"+LoginUserInfo.getUserInfo(request));
				String fromDate1=request.getParameter("fromDate");
				String toDate1=request.getParameter("toDate");
				
				Date fromDate			=	null;
				Date toDate				=	null;
				String patId	=	"";
				SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
				if(fromDate1!=null && !fromDate1.equals("")){
					fromDate=util.convertStringToDateFormat(fromDate1);
				}
				if(toDate1!=null && !toDate1.equals("")){
					toDate=util.convertStringToDateFormat(toDate1);
				}
				if(request.getParameter("patId")!=null && !request.getParameter("patId").equalsIgnoreCase("")){
					patId=request.getParameter("patId");
				}
				Collection<PharStockIssueHeaderTbl> list	=	new ArrayList<PharStockIssueHeaderTbl>();
				JQueryDataTableParamModel param 			= 	DataTablesParamUtility.getParam(request);
				String sEcho 								= 	param.sEcho;
				long pageNo									=	0;
				if(param.iDisplayStart==0){
					pageNo				=	1;
				}else{
					pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				EntityWithPageCount ep	=	dao.searchBillReprint(fromDate, toDate,patId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
				list					=	ep.getObjects();
				int iTotalRecords;
				int iTotalDisplayRecords; 
				JsonArray data 			= 	new JsonArray();
				iTotalRecords 			= 	ep.getPageCount();
				iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse = 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					if(list!=null && list.size()>0){
						Iterator it = list.iterator();
						while(it.hasNext()){
							Object obj[] = (Object[])it.next();
							JsonArray row 	= 	new JsonArray();
							String receiptId = obj[0].toString();
							
							if(obj.length>=1 && obj[0]!=null){
								row.add(new JsonPrimitive(obj[0].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(obj.length>=2 && obj[1]!=null){
								row.add(new JsonPrimitive(obj[1].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(obj.length>=3 && obj[2]!=null){
								row.add(new JsonPrimitive(obj[2].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							
							if(obj.length>=4 && obj[3]!=null){
								row.add(new JsonPrimitive(obj[3].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
						
							if(obj.length>=5 && obj[4]!=null){
								Date createdDate = (Date) obj[4];
								row.add(new JsonPrimitive(sdf1.format(createdDate)));
							}else{
								row.add(new JsonPrimitive(""));
							}
							row.add(new JsonPrimitive(""));
							if(obj.length>=6 && obj[5]!=null){
								row.add(new JsonPrimitive(obj[5].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
						
							if(obj.length>=7 && obj[6]!=null){
								row.add(new JsonPrimitive(obj[6].toString()));
								
							}else{
								row.add(new JsonPrimitive("0"));
							}
					
							if(receiptId.contains("OPCS")){
								row.add(new JsonPrimitive("opd"));
							}
							else if(receiptId.contains("OPCR")){
								row.add(new JsonPrimitive("opd"));
							}
							else if(receiptId.contains("IPAR")){
								row.add(new JsonPrimitive("ipd"));
							}
							else if(receiptId.contains("RTAR")){
								row.add(new JsonPrimitive("rtd"));
							}else if(receiptId.contains("IPRC")){
								row.add(new JsonPrimitive("ipd"));
							}
							row.add(new JsonPrimitive(""));
							row.add(new JsonPrimitive(""));
							data.add(row);
						}
					}
				
					jsonResponse.add("aaData", data);
					response.getWriter().print(jsonResponse.toString());
					response.setContentType("text/html");
				    PrintWriter out 	= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()) {
				    	return mapping.findForward("success1");
				    } else {
				    	return null;
				    }	
				} catch (JsonIOException e) {
					util.printStackTraceMessage(e);
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					return mapping.findForward("failure1");
				}finally{
					if(list!=null && list.size()>0){
						list.clear();
					}
					sdf1=null;
					ep=null;
					fromDate1=null;
					toDate1=null;
				}
			}
		 public ActionForward searchBillReprint1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				//log.info("-----: searchBillReprint1 Method :-----"+LoginUserInfo.getUserInfo(request));
				String fromDate1=request.getParameter("fromDate");
				String toDate1=request.getParameter("toDate");
				
				Date fromDate			=	null;
				Date toDate				=	null;
				String patId	=	"";
				SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
				if(fromDate1!=null && !fromDate1.equals("")){
					fromDate=util.convertStringToDateFormat(fromDate1);
				}
				if(toDate1!=null && !toDate1.equals("")){
					toDate=util.convertStringToDateFormat(toDate1);
				}
				if(request.getParameter("patId")!=null && !request.getParameter("patId").equalsIgnoreCase("")){
					patId=request.getParameter("patId");
				}
				Collection<PharStockIssueHeaderTbl> list	=	new ArrayList<PharStockIssueHeaderTbl>();
				JQueryDataTableParamModel param 			= 	DataTablesParamUtility.getParam(request);
				String sEcho 								= 	param.sEcho;
				long pageNo									=	0;
				if(param.iDisplayStart==0){
					pageNo				=	1;
				}else{
					pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				EntityWithPageCount ep	=	dao.searchBillReprint1(fromDate, toDate,patId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
				list					=	ep.getObjects();
				int iTotalRecords;
				int iTotalDisplayRecords; 
				JsonArray data 			= 	new JsonArray();
				iTotalRecords 			= 	ep.getPageCount();
				iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse = 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					if(list!=null && list.size()>0){
						Iterator it = list.iterator();
						while(it.hasNext()){
							Object obj[] = (Object[])it.next();
							JsonArray row 	= 	new JsonArray();
							String receiptId = obj[0].toString();
							
							if(obj.length>=1 && obj[0]!=null){
								row.add(new JsonPrimitive(obj[0].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(obj.length>=2 && obj[1]!=null){
								row.add(new JsonPrimitive(obj[1].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(obj.length>=3 && obj[2]!=null){
								row.add(new JsonPrimitive(obj[2].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							
							if(obj.length>=4 && obj[3]!=null){
								row.add(new JsonPrimitive(obj[3].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
						
							if(obj.length>=5 && obj[4]!=null){
								Date createdDate = (Date) obj[4];
								row.add(new JsonPrimitive(sdf1.format(createdDate)));
							}else{
								row.add(new JsonPrimitive(""));
							}
							row.add(new JsonPrimitive(""));
							if(obj.length>=6 && obj[5]!=null){
								row.add(new JsonPrimitive(obj[5].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
						
							if(obj.length>=7 && obj[6]!=null){
								row.add(new JsonPrimitive(obj[6].toString()));
								
							}else{
								row.add(new JsonPrimitive("0"));
							}
					
							if(receiptId.contains("OPCS")){
								row.add(new JsonPrimitive("opd"));
							}
							else if(receiptId.contains("OPCR")){
								row.add(new JsonPrimitive("opd"));
							}
							else if(receiptId.contains("IPAR")){
								row.add(new JsonPrimitive("ipd"));
							}
							else if(receiptId.contains("RTAR")){
								row.add(new JsonPrimitive("rtd"));
							}else if(receiptId.contains("IPRC")){
								row.add(new JsonPrimitive("ipd"));
							}
							row.add(new JsonPrimitive(""));
							row.add(new JsonPrimitive(""));
							data.add(row);
						}
					}
				
					jsonResponse.add("aaData", data);
					response.getWriter().print(jsonResponse.toString());
					response.setContentType("text/html");
				    PrintWriter out 	= 	response.getWriter();
				    out.flush();
				    if(!response.isCommitted()) {
				    	return mapping.findForward("success1");
				    } else {
				    	return null;
				    }	
				} catch (JsonIOException e) {
					util.printStackTraceMessage(e);
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					return mapping.findForward("failure1");
				}finally{
					if(list!=null && list.size()>0){
						list.clear();
					}
					sdf1=null;
					ep=null;
					fromDate1=null;
					toDate1=null;
				}
			}
		 public ActionForward billReprintNew(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
				String patientId	=	"";
				String episodeId	=	"";
				String receiptId	=	"";
				String episodeType	=	"";
				String rectId		=	"";
				String invoiceNo	=	"";
				String billno="";
				Integer printCount	=	0;
				Date billdate = null;
				String receiptStatus=null;
				Date gstdate=null;
				String inputtext=null;
				String logoStatus ="";
				
				try{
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
					if(request.getParameter("billdate")!=null && !request.getParameter("billdate").equals("")){
						inputtext	=	request.getParameter("billdate");
						billdate = sdf.parse(inputtext);
					}
					
					
					if("ipd,dac".contains(episodeType)){
						
						rectId	=	dao.ipdBillReprintNew(patientId,episodeId,receiptId,printCount+1,request);
						if(rectId!=null && !rectId.equals("")){
							dao.updatePrintCount(receiptId,printCount+1);
							request.setAttribute("receiptId", rectId);
						}
					}
					else if("rtd".contains(episodeType)){
						
						gstdate = sdf.parse("2017-06-30");
						if(billdate.after(gstdate)){
							//rectId	=	dao.rtdBillReprintGST(patientId,episodeId,receiptId,printCount+1,request);
						}else{
							//rectId	=	dao.rtdBillReprintNew(patientId,episodeId,receiptId,printCount+1,request);
						}
						if(rectId!=null && !rectId.equals("")){
							dao.updatePrintCount(receiptId,printCount+1);
							request.setAttribute("receiptId", rectId);
						}
						
						
					}
					else{
						
							if(receiptId.substring(0,4).equalsIgnoreCase("OPCR")){
								gstdate = sdf.parse("2017-06-30");
								
								if(billdate.after(gstdate)){
									//rectId = dao.getOPCreditRePrintGST(patientId,episodeId,receiptId,request);
								}else{
									//rectId = dao.getOPCreditRePrint(patientId,episodeId,receiptId,request);
								}
								
								
								if(rectId!=null && !rectId.equals("")){
									dao.updatePrintCount(receiptId,printCount+1);
									request.setAttribute("receiptId", rectId);
								}
								
							}else{
							    receiptStatus = dao.checkWithReceipt(receiptId);
							    
								if(receiptStatus.equalsIgnoreCase("exists")){
									rectId = dao.opdBillReprintPatientPaid(patientId, episodeId, receiptId,printCount+1,request,logoStatus);
								}else{
									/*gstdate = sdf.parse("2017-06-30");
									
									if(billdate.after(gstdate)){
										//rectId	=	dao.opdBillReprintGST(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo);
									}else{
										rectId	=	dao.opdBillReprint(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo);
									}
								
								}*/
									log.info("--------------opd--"+episodeType);
									rectId	=	dao.opdBillReprints(patientId,billno,episodeId,receiptId,printCount+1,request,invoiceNo,logoStatus);
									log.info("================================"+rectId);
									if(rectId!=null && !rectId.equals("")){
										dao.updatePrintCount(receiptId,printCount+1);
										request.setAttribute("receiptId", rectId);
										
									}
								}
								/*if(rectId!=null && !rectId.equals("")){
									dao.updatePrintCount(receiptId,printCount+1);
									request.setAttribute("receiptId", rectId);
								}
							
							
						}*/
					
					}	
					}
				}
				catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
				}finally{
					
					patientId=null;
					episodeId=null;
					receiptId=null;
					episodeType=null;
					invoiceNo=null;
					billno=null;
					episodeType=null;
					billdate=null;
					receiptStatus=null;
					gstdate=null;
					inputtext=null;
				}
				return mapping.findForward("success1");
			}
} 
	