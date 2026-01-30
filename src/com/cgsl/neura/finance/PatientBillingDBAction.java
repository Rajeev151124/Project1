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
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes"})

public class PatientBillingDBAction  extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(PatientBillingDBAction.class);
	PatientBillingDAO dao	=	new PatientBillingDAO();
	Utility util = Utility.getInstance();
	public ActionForward esearch(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		String  discountID="";
		try{
			HttpSession userses=request.getSession(true);
			ArrayList list=new ArrayList();
			PatientBillingDAO pDao	=	new PatientBillingDAO();
			String patid         	=	request.getParameter("patientId");
			String billId        	=	request.getParameter("billNo"); 
			String episodeId        =	request.getParameter("episodeId");
			if(billId!=null && !billId.equals("")){
				request.setAttribute("billFlag","1");
				discountID = pDao.getDiscountIDfromBillID(billId);
				patid= pDao.selectPatIDEpIIDFromDB(billId);
				episodeId=pDao.selectEpIIDFromDB(billId);
				request.setAttribute("BillDisable","Yes");
			}else if(patid!=null && !patid.equalsIgnoreCase("")){
				episodeId=pDao.getEpisodeIdByPatientId(patid,episodeId);
				request.setAttribute("billFlag","0");
			}
			String s="";
			s=util.getEpisodeTypeFromPatientID(patid,episodeId);
			if(s!=null && !s.equalsIgnoreCase("") && s.equalsIgnoreCase("opd")){
				list=pDao.selectFromDb(patid,episodeId,billId);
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
}