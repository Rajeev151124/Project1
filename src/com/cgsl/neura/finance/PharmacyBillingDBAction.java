package com.cgsl.neura.finance;

import java.io.IOException;
import java.util.ArrayList;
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

import com.cgsl.neura.bean.PatientBillingVO;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PharmacyStockIssueItemTbl;
import com.cgsl.neura.operations.PharmacyStockDBAction;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes"})
public class PharmacyBillingDBAction  extends DispatchAction {
	PharmacyBillingDAO dao	=	new PharmacyBillingDAO();
	org.apache.log4j.Logger log	=	Logger.getLogger(PharmacyBillingDBAction.class);
	Utility util = Utility.getInstance();
	PharmacyStockDBAction ph=new PharmacyStockDBAction();
	public ActionForward esearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String  discountID="";
		try{
			HttpSession userses=request.getSession(true);
			ArrayList list=new ArrayList();
			String patid         	=	request.getParameter("patientId");
			String InvNo        	=	request.getParameter("billNo"); 
			String episodeId        =	request.getParameter("episodeId");
			String billId			=	"";
			if(InvNo!=null && !InvNo.equals("")){
				PaymentDetailsTbl pay=dao.getBillIdFromInvNo(InvNo);
				if(pay!=null){
					billId=pay.getReceiptId();
					discountID = dao.getDiscountIDfromBillID(pay.getReceiptId());
					patid= pay.getPatientDetailsTbl().getPatientId();
					episodeId=pay.getEpisodeDetailsTbl().getEpisodeId();
					request.setAttribute("BillDisable","Yes");
				}else{
					request.setAttribute("status","Please Enter correct invoice number");
				}
				request.setAttribute("billFlag","1");
			}else if(patid!=null && !patid.equalsIgnoreCase("")){
				episodeId=dao.getEpisodeIdByPatientId(patid);
				request.setAttribute("billFlag","0");
			}
			String s="";
			s=util.getEpisodeTypeFromPatientID(patid,episodeId);
			if(s!=null && !s.equalsIgnoreCase("") && s.equalsIgnoreCase("opd")){
				list=dao.selectFromDb(patid,episodeId,billId);
			}else{
				request.setAttribute("status","There is No Record With This Search Criteria");	
			}
			if(list.size()!=0){
				request.setAttribute("list",list);
				userses.setAttribute("outpatientlist",list);	
			}else{
				request.setAttribute("status","There is No Record With This Search Criteria");
			}
			request.setAttribute("Banner","patientpayment");
			Utility util = Utility.getInstance();
			ArrayList bannerList = util.getBannerDetails(patid,episodeId);
			javax.servlet.http.HttpSession sess = request.getSession(true);
			sess.setAttribute("BannerList",bannerList);				
			Iterator iterator = list.iterator();
			while (iterator.hasNext()){
				PatientBillingVO pbean = (PatientBillingVO)iterator.next();
				request.setAttribute("list1", pbean);					
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}  
		request.setAttribute("Dis_Count",discountID);	
		return mapping.findForward("success");	
	}
	public ActionForward billsearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		 return mapping.findForward("success");
	}		
	public ActionForward dicount(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		return mapping.findForward("successdiscount");
	}
	public ActionForward resetbill(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {		
		
		return mapping.findForward("success");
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
				success								= 	"payRedirect";
			}else{
				request.setAttribute("status","Please enter patientId for Payment");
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
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward refundRedirect(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String success								=	"success";
		try{
			if(request.getParameter("billNo")!=null && !request.getParameter("billNo").equals("")){
				String billNo					=	request.getParameter("billNo");
				request.setAttribute("billNo",billNo);
				success								= 	"refRedirect";
			}else{
				request.setAttribute("status","Please enter Bill No for Refund");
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
	 * @return patientId
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward discountRedirect(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String success								=	"success";
		try{
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") && request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				String patientId					=	request.getParameter("patientId");
				String episodeId					=	request.getParameter("episodeId");
				request.setAttribute("patientId",patientId);
				request.setAttribute("episodeId",episodeId);
				success								= 	"discRedirect";
			}else{
				request.setAttribute("status","Please enter patientId  and EpisodeId for Discount");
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
	 * @return patientId
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward print(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String success								=	"success";
		try{
			if(request.getParameter("billNo")!=null && !request.getParameter("billNo").equals("")){
				ArrayList list					=	dao.getPharmacyDetails(request.getParameter("billNo"));
				if(list!=null){
					Iterator it=list.iterator();
					while(it.hasNext()){
						PharmacyStockIssueItemTbl item=(PharmacyStockIssueItemTbl)it.next();
					}
					
					success								= 	"success";
				}else{
					request.setAttribute("status","No Records Found");
					success								= 	"success";
				}
			}else{
				request.setAttribute("status","Please enter Bill No For Print");
				success								=	"success";
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status", "Transaction Failed");
		}	
		return mapping.findForward(success);
	}
}