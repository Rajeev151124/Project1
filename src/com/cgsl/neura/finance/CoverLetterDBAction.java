package com.cgsl.neura.finance;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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

import com.cgsl.neura.bean.CorporateCoverLetterTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.InsuranceCoverLetterTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;

public class CoverLetterDBAction extends DispatchAction {
	
	org.apache.log4j.Logger log	=	Logger.getLogger(CoverLetterDBAction.class);
	Utility util				=	Utility.getInstance();
	CoverLetterDAO dao			=	new CoverLetterDAO();
	SimpleDateFormat sdf	    =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
   
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: CoverLetterDBAction save method  :------"+LoginUserInfo.getUserInfo(request));
		TokenProcessor tp				=	TokenProcessor.getInstance();
    	org.apache.log4j.Logger log	    =	Logger.getLogger(CoverLetterDBAction.class);
    	SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
    	try{
    	
			if(tp.isTokenValid(request,true)) {
				CorporateCoverLetterTbl bean	=	(CorporateCoverLetterTbl)form;
				PatientDetailsTbl   pat         =   null;
				EpisodeDetailsTbl   epd			=   null;
				HttpSession session			=	request.getSession(false);
				bean.setLetterId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedTime(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setUpdatedBy(null);
				bean.setUpdatedTime(null);
				if(request.getParameter("billNoforCorp")!=null && !request.getParameter("billNoforCorp").equals("")){
					bean.setBillNo(request.getParameter("billNoforCorp"));
				}
				if(request.getParameter("dischargeDateforCorp")!=null && !request.getParameter("dischargeDateforCorp").equals("")){
					bean.setDischargeDate(sdf1.parse(new SimpleDateFormat("yyyy-MM-dd").format(sdf2.parse(request.getParameter("dischargeDateforCorp")))));
				} 
				if(request.getParameter("totalBillAmt")!=null && !request.getParameter("totalBillAmt").equals("")){
					bean.setTotalBillAmt(Double.parseDouble(request.getParameter("totalBillAmt")));
				}
				if(request.getParameter("payerName")!=null && !request.getParameter("payerName").equals("")){
					bean.setPayerName(request.getParameter("payerName"));
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat         = new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					epd         = new EpisodeDetailsTbl();
					epd.setEpisodeId(request.getParameter("episodeId"));
				}
				bean.setEpisodeDetailsTbl(epd);
				if(request.getParameter("empName")!=null && !request.getParameter("empName").equals("")){
					bean.setEmplyoeeName(request.getParameter("empName"));
				}
				if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
					bean.setPatientName(request.getParameter("patientName"));
				}
				boolean flag 			    = 	checkAvailability(bean);
				if(flag) {
					boolean saveflag       	= 	util.save(bean);
					if(saveflag) {
						request.setAttribute("status","saved successfully");
						
					}else{
						request.setAttribute("status","Failed To save");
					}
				}else{
					request.setAttribute("status","Already saved with Same Amount");
				}
				
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			 }
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info("-----:update Method :-----"+LoginUserInfo.getUserInfo(request));
		//System.out.println("****update method *************");
		try{
			CorporateCoverLetterTbl bean	=  	(CorporateCoverLetterTbl) form;
			TokenProcessor tp				=	TokenProcessor.getInstance();
			PatientDetailsTbl   pat         =   null;
			EpisodeDetailsTbl   epd			=   null;
			SimpleDateFormat sdf1 			= new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf2 			= new SimpleDateFormat("dd/MM/yyyy");
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("letterId") != null && !request.getParameter("letterId").equals("")) {
					bean.setLetterId(Integer.parseInt(request.getParameter("letterId")));
				}
				boolean flag	=  	checkAvailability(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedTime(resultdate);
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						//bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
						bean.setGeneratedTime(sdf1.parse(new SimpleDateFormat("yyyy-MM-dd").format(sdf2.parse(request.getParameter("genTime")))));
					}
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						bean.setGeneratedBy(request.getParameter("genBy"));
					}
					if(request.getParameter("totalBillAmt")!=null && !request.getParameter("totalBillAmt").equals("")){
						bean.setTotalBillAmt(Double.parseDouble(request.getParameter("totalBillAmt")));
					}
					if(request.getParameter("payerName")!=null && !request.getParameter("payerName").equals("")){
						bean.setPayerName(request.getParameter("payerName"));
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						pat         = new PatientDetailsTbl();
						pat.setPatientId(request.getParameter("patientId"));
					}
					bean.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						epd         = new EpisodeDetailsTbl();
						epd.setEpisodeId(request.getParameter("episodeId"));
					}
					bean.setEpisodeDetailsTbl(epd);
					if(request.getParameter("empName")!=null && !request.getParameter("empName").equals("")){
						bean.setEmplyoeeName(request.getParameter("empName"));
					}
					if(request.getParameter("billNoforCorp")!=null && !request.getParameter("billNoforCorp").equals("")){
						bean.setBillNo(request.getParameter("billNoforCorp"));
					}
					if(request.getParameter("dischargeDateforCorp")!=null && !request.getParameter("dischargeDateforCorp").equals("")){
						bean.setDischargeDate(sdf1.parse(new SimpleDateFormat("yyyy-MM-dd").format(sdf2.parse(request.getParameter("dischargeDateforCorp")))));
					} 
					if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
						bean.setPatientName(request.getParameter("patientName"));
					}
					
					boolean saveFlag			=	util.update(bean);
					if(saveFlag) {
						request.setAttribute("status","Updated Successfully");
					}else{
						request.setAttribute("status","Failed TO Update");
					}
				} else {
					//System.out.println("flag false block");
					request.setAttribute("status"," Already Exist");
				} 
				//return mapping.findForward("failure");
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
	
	public boolean checkAvailability(CorporateCoverLetterTbl bean) {
		log.info("-----: Check Availability Method :-----");
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			Double amt				= 	bean.getTotalBillAmt();
			////System.out.println("****amt***"+amt);
			StringBuffer qry		= new StringBuffer();
			if(bean.getLetterId()!= null){
				qry.append(" select c.letterId from CorporateCoverLetterTbl c where c.totalBillAmt='"+amt+"' and c.letterId !="+bean.getLetterId()+" ");
            }else{
                qry.append(" select c.letterId from CorporateCoverLetterTbl c where c.totalBillAmt='"+amt+"' ");	
				
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
	}	
	//added by varshini
	public ActionForward getCorporateLetterId(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("---------------:getCorporateLetterId:-------------------");
		String episodeId = request.getParameter("episodeId");
		String columns = "";
		try {
			//twoColumns = util.getTwoColumnsFromTblWithTwoConditions("splDepHeaderId", "depositedAmount", "SplDepHeaderTbl", "patientDetailsTbl.patientId", patientId, "", "");
			columns = dao.getColumnsFromTblWithTwoConditions("letterId", "totalBillAmt","billNo","emplyoeeName","claimId","dischargeDate","generatedBy","generatedTime", "CorporateCoverLetterTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
			response.getWriter().print(columns);
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward getPatientTotalAmount(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getPatientTotalAmount Method :-----");
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
		//SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		//SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
		Double qry = 0.00;
		String qry1 ="";
		String qry2 ="";
	//	Date gen   = null;
		try {
			String episodeId		=	request.getParameter("episodeId");
			try {
				session.beginTransaction();
				qry = (Double) session.createQuery("select sum(tpa1Contribution) from PatientPaymentApportionmentTbl p where p.episodeDetailsTbl.episodeId='"+request.getParameter("episodeId")+"'").uniqueResult();
				qry1 = util.getSingleColumnFromTblWithTwoConditions("billNo","PatientPaymentHeaderTbl ","episodeDetailsTbl.episodeId",episodeId,"","");
				//qry2 = util.getSingleColumnFromTblWithTwoConditions("generatedDate","MedicalDischargeDetailsTbl ","episodeDetailsTbl.episodeId",episodeId,"cancelFlag", "0");
				qry2 = util.getSingleColumnFromTblWithTwoConditions("generatedDate","MedicalDischargeDetailsTbl ","episodeDetailsTbl.episodeId",episodeId,"cancelFlag", "0");
				
				session.getTransaction().commit();
			}catch (Exception e) {	
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }

			
			//Date gendate = sdf.parse(qry2);
			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			ccRow			=	new JsonObject();
			ccRow.addProperty("totalAmount",qry);
			ccRow.addProperty("billNo",qry1);
			//ccRow.addProperty("dischargeDate",sdf2.format(new SimpleDateFormat("yyyy-MM-dd").parse(qry2)));
			//ccRow.addProperty("dischargeDate",qry2);
			ccRow.addProperty("dischargeDate",(sdf2.format(sdf1.parse(qry2))));
			ccArray.add(ccRow);
			response.setContentType("text/html");
			response.getWriter().print("{\"billData\":"+ccArray.toString()+"}");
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
	
	
	public ActionForward getCorporateLetterDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	log.info("-----: getCorporateLetterId Method :-----");
	////System.out.println("*****getCorporateLetterId*****");
	String episodeId = request.getParameter("episodeId");
	try {
		SimpleDateFormat sdf2 			= 	new SimpleDateFormat("dd/MM/yyyy");
		//List<MasterCancerTypesTbl> tnmList	=	util.getTnmSearchFromAjax();
		List<CorporateCoverLetterTbl> cList	=	util.getCorporateDetailsTbl(episodeId);
		////System.out.println("=============getCorporateLetterId================="+cList.size());
		JsonArray ccArray		 		= 	new JsonArray();
		JsonObject ccRow				=	null;
		if(cList!=null){
			for(CorporateCoverLetterTbl ccObj:cList){
				ccRow			=	new JsonObject();
				if(ccObj.getLetterId()!=null){
					ccRow.addProperty("letterId",ccObj.getLetterId());
				}else{
					ccRow.addProperty("letterId","");
				}
				if(ccObj.getTotalBillAmt()!=null ){
					ccRow.addProperty("totalAmount",ccObj.getTotalBillAmt());
				}else{
					ccRow.addProperty("totalAmount","");
				}
				if(ccObj.getBillNo()!=null ){
					ccRow.addProperty("billNo",ccObj.getBillNo());
				}else{
					ccRow.addProperty("billNo","");
				}
				if(ccObj.getEmplyoeeName()!=null && !ccObj.getEmplyoeeName().equals("") ){
					ccRow.addProperty("empName",ccObj.getEmplyoeeName());
				}else{
					ccRow.addProperty("empName","");
				}
				if(ccObj.getClaimId()!=null ){
					ccRow.addProperty("claimId",ccObj.getClaimId());
				}else{
					ccRow.addProperty("claimId","");
				}
				if(ccObj.getDischargeDate()!=null ){
					ccRow.addProperty("discDate",sdf2.format(ccObj.getDischargeDate()));
				}else{
					ccRow.addProperty("discDate","");
				}
				
				ccArray.add(ccRow);
			}
			cList.clear();
		}
		response.setContentType("text/html");
		response.getWriter().print("{\"coverData\":"+ccArray.toString()+"}");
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
//For insurance cover letter
	public ActionForward getInsuranceLetterId(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("---------------:getInsuranceLetterId:-------------------");
		String episodeId = request.getParameter("episodeId");
		String columns = "";
		try {
			//columns = dao.getColumnsFromTblWithTwoConditions("insuranceId", "totalBillAmt","billNo","","","dischargeDate","generatedBy","generatedTime", "InsuranceCoverLetterTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
			columns = dao.getSevenColumnsFromTblWithTwoConditions("insuranceId","claimId","billNo", "totalBillAmt","dischargeDate","generatedBy","generatedTime","referenceNo", "InsuranceCoverLetterTbl", "episodeDetailsTbl.episodeId", episodeId, "", "");
			response.getWriter().print(columns);
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward saveInsuranceLetter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: saveInsuranceLetter  method  :------"+LoginUserInfo.getUserInfo(request));
		TokenProcessor tp				=	TokenProcessor.getInstance();
    	org.apache.log4j.Logger log	    =	Logger.getLogger(CoverLetterDBAction.class);
    	SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
    	try{
    	
			if(tp.isTokenValid(request,true)) {
				InsuranceCoverLetterTbl bean	=	(InsuranceCoverLetterTbl)form;
				PatientDetailsTbl   pat         =   null;
				EpisodeDetailsTbl   epd			=   null;
				HttpSession session			=	request.getSession(false);
				bean.setInsuranceId(null);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				bean.setGeneratedTime(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setUpdatedBy(null);
				bean.setUpdatedTime(null);
				if(request.getParameter("referenceNo")!=null && !request.getParameter("referenceNo").equals("")){
					////System.out.println("**********"+request.getParameter("referenceNo"));
					bean.setReferenceNo(request.getParameter("referenceNo"));
				}
				if(request.getParameter("billNoforCorp")!=null && !request.getParameter("billNoforCorp").equals("")){
					bean.setBillNo(request.getParameter("billNoforCorp"));
				}
				if(request.getParameter("dischargeDateforCorp")!=null && !request.getParameter("dischargeDateforCorp").equals("")){
					bean.setDischargeDate(sdf1.parse(new SimpleDateFormat("yyyy-MM-dd").format(sdf2.parse(request.getParameter("dischargeDateforCorp")))));
				} 
				if(request.getParameter("totalBillAmt")!=null && !request.getParameter("totalBillAmt").equals("")){
					bean.setTotalBillAmt(Double.parseDouble(request.getParameter("totalBillAmt")));
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat         = new PatientDetailsTbl();
					pat.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					epd         = new EpisodeDetailsTbl();
					epd.setEpisodeId(request.getParameter("episodeId"));
				}
				bean.setEpisodeDetailsTbl(epd);
				
				if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
					bean.setPatientName(request.getParameter("patientName"));
				}
				boolean flag 			    = 	checkAvailabilityForInsurance(bean);
				if(flag) {
					boolean saveflag       	= 	util.save(bean);
					if(saveflag) {
						request.setAttribute("status","saved successfully");
						
					}else{
						request.setAttribute("status","Failed To save");
					}
				}else{
					request.setAttribute("status","Already saved with Same Amount");
				}
				
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			 }
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward updateInsuranceLetter(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info("-----:updateInsuranceLetter Method :-----"+LoginUserInfo.getUserInfo(request));
		////System.out.println("****updateInsuranceLetter method *************");
		try{
			InsuranceCoverLetterTbl bean	=  	(InsuranceCoverLetterTbl) form;
			TokenProcessor tp				=	TokenProcessor.getInstance();
			PatientDetailsTbl   pat         =   null;
			EpisodeDetailsTbl   epd			=   null;
			SimpleDateFormat sdf1 			= new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf2 			= new SimpleDateFormat("dd/MM/yyyy");
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("insuranceId") != null && !request.getParameter("insuranceId").equals("")) {
					bean.setInsuranceId(Integer.parseInt(request.getParameter("insuranceId")));
				}
				boolean flag	=  	checkAvailabilityForInsurance(bean);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedTime(resultdate);
					//System.out.println("***genTime***"+request.getParameter("genTime"));
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						//bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
						bean.setGeneratedTime(sdf1.parse(new SimpleDateFormat("yyyy-MM-dd").format(sdf2.parse(request.getParameter("genTime")))));
					}
					////System.out.println("***genBy***"+request.getParameter("genBy"));
					if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
						bean.setGeneratedBy(request.getParameter("genBy"));
					}
					if(request.getParameter("referenceNo")!=null && !request.getParameter("referenceNo").equals("")){
						//System.out.println("**********"+request.getParameter("referenceNo"));
						bean.setReferenceNo(request.getParameter("referenceNo"));
					}
					if(request.getParameter("totalBillAmt")!=null && !request.getParameter("totalBillAmt").equals("")){
						bean.setTotalBillAmt(Double.parseDouble(request.getParameter("totalBillAmt")));
					}
					
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						pat         = new PatientDetailsTbl();
						pat.setPatientId(request.getParameter("patientId"));
					}
					bean.setPatientDetailsTbl(pat);
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						epd         = new EpisodeDetailsTbl();
						epd.setEpisodeId(request.getParameter("episodeId"));
					}
					bean.setEpisodeDetailsTbl(epd);
					//System.out.println("***billNoforCorp***"+request.getParameter("billNoforCorp"));
					if(request.getParameter("billNoforCorp")!=null && !request.getParameter("billNoforCorp").equals("")){
						bean.setBillNo(request.getParameter("billNoforCorp"));
					}
					//System.out.println("***dischargeDateforCorp***"+request.getParameter("dischargeDateforCorp"));
					if(request.getParameter("dischargeDateforCorp")!=null && !request.getParameter("dischargeDateforCorp").equals("")){
						bean.setDischargeDate(sdf1.parse(new SimpleDateFormat("yyyy-MM-dd").format(sdf2.parse(request.getParameter("dischargeDateforCorp")))));
					} 
					if(request.getParameter("patientName")!=null && !request.getParameter("patientName").equals("")){
						bean.setPatientName(request.getParameter("patientName"));
					}
					
					boolean saveFlag			=	util.update(bean);
					if(saveFlag) {
						request.setAttribute("status","Updated Successfully");
					}else{
						request.setAttribute("status","Failed TO Update");
					}
				} else {
					//System.out.println("flag false block");
					request.setAttribute("status"," Already Exist");
				} 
				//return mapping.findForward("failure");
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
	public boolean checkAvailabilityForInsurance(InsuranceCoverLetterTbl bean) {
		log.info("-----:checkAvailabilityForInsurance Method :-----");
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			Double amt				= 	bean.getTotalBillAmt();
			//System.out.println("****amt***"+amt);
			StringBuffer qry		= new StringBuffer();
			if(bean.getInsuranceId()!= null){
				qry.append(" select i.insuranceId from InsuranceCoverLetterTbl i where i.totalBillAmt='"+amt+"' and i.insuranceId !="+bean.getInsuranceId()+" ");
            }else{
                qry.append(" select i.insuranceId from InsuranceCoverLetterTbl i where i.totalBillAmt='"+amt+"' ");	
				
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
	}	
	
	public ActionForward getInsuranceLetterDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getInsuranceLetterDetails Method :-----");
		String episodeId = request.getParameter("episodeId");
		try {
			SimpleDateFormat sdf2 			= 	new SimpleDateFormat("dd/MM/yyyy");
			//List<MasterCancerTypesTbl> tnmList	=	util.getTnmSearchFromAjax();
			List<InsuranceCoverLetterTbl> cList	=	dao.getInsuranceDetailsTbl(episodeId);
			////System.out.println("=============getCorporateLetterId================="+cList.size());
			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			if(cList!=null){
				for(InsuranceCoverLetterTbl ccObj:cList){
					ccRow			=	new JsonObject();
					if(ccObj.getInsuranceId()!=null){
						ccRow.addProperty("insuranceId",ccObj.getInsuranceId());
					}else{
						ccRow.addProperty("insuranceId","");
					}
					if(ccObj.getTotalBillAmt()!=null ){
						ccRow.addProperty("totalAmount",Math.round((ccObj.getTotalBillAmt())));
					}else{
						ccRow.addProperty("totalAmount","");
					}
					if(ccObj.getBillNo()!=null ){
						ccRow.addProperty("billNo",ccObj.getBillNo());
					}else{
						ccRow.addProperty("billNo","");
					}
					if(ccObj.getClaimId()!=null ){
						ccRow.addProperty("claimId",ccObj.getClaimId());
					}else{
						ccRow.addProperty("claimId","");
					}
					if(ccObj.getDischargeDate()!=null ){
						ccRow.addProperty("discDate",sdf2.format(ccObj.getDischargeDate()));
					}else{
						ccRow.addProperty("discDate","");
					}
					if(ccObj.getReferenceNo()!=null ){
						ccRow.addProperty("referenceNo",ccObj.getReferenceNo());
					}else{
						ccRow.addProperty("referenceNo","");
					}
					ccArray.add(ccRow);
				}
				cList.clear();
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"insuranceData\":"+ccArray.toString()+"}");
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
/*	public ActionForward getPatientDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: getPatientDetails Method :-----");
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String qry ="";
		String qry1 ="";
		try {
			String episodeId		=	request.getParameter("episodeId");
			try {
				session.beginTransaction();
				//qry = (Double) session.createQuery("select sum(tpa1Contribution) from PatientPaymentApportionmentTbl p where p.episodeDetailsTbl.episodeId='"+request.getParameter("episodeId")+"'").uniqueResult();
				qry = util.getSingleColumnFromTblWithTwoConditions("billNo","PatientPaymentHeaderTbl ","episodeDetailsTbl.episodeId",episodeId,"","");
				qry1 = util.getSingleColumnFromTblWithTwoConditions("generatedDate","MedicalDischargeDetailsTbl ","episodeDetailsTbl.episodeId",episodeId,"","");
				
				session.getTransaction().commit();
			}catch (Exception e) {	
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }
			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			ccRow			=	new JsonObject();
			ccRow.addProperty("billNo",qry);
			ccRow.addProperty("dischargeDate",qry1);
			ccArray.add(ccRow);
			response.setContentType("text/html");
			response.getWriter().print("{\"billData\":"+ccArray.toString()+"}");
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
	}*/
	/*//searchCorporateLetterDetails
	public ActionForward searchCorporateLetterDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchCompnyName Method :-----");
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String qry = "";
		try {
			String patientId		=	request.getParameter("patientId");
			String episodeId		=	request.getParameter("episodeId");
			try {
				session.beginTransaction();
				qry = (String) session.createQuery("select letterId,totalBillAmt from CorporateCoverLetterTbl c where c.patientDetailsTbl.patientId='"+patientId+"' and c.episodeDetailsTbl.episodeId='"+episodeId+"' ").setMaxResults(1).;
				session.getTransaction().commit();
			}catch (Exception e) {	
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }
			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			ccRow			=	new JsonObject();
			ccRow.addProperty("companyName",qry);
			ccArray.add(ccRow);
			response.setContentType("text/html");
			response.getWriter().print("{\"CoverData\":"+ccArray.toString()+"}");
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
	}*/
	
/*public ActionForward printCorporateCoverletter(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("----------------------printCorporateCoverletter method--------------------------");
		try{
			String patientId	=	"";
			String episodeId	=	"";
			String receiptId	=	"";
			String episodeType	=	"";
			String rectId		=	"";
			String billno		=	"";
			String company      =  "";
			Integer printCount	=	0;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId		=	request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId		=	request.getParameter("episodeId");
			}
			if(request.getParameter("episodeType")!=null && !request.getParameter("episodeType").equals("")){
				episodeType		=	request.getParameter("episodeType");
			}
			if(request.getParameter("companyName")!=null && !request.getParameter("companyName").equals("")){
				company	=	request.getParameter("companyName");
			}
			
			if("ipd,dac".contains(episodeType)){
				rectId	=	dao.ipCorporateCoverletter(patientId,episodeId,company,request);
				if(rectId!=null && !rectId.equals("")){
					request.setAttribute("coverLetterId", episodeId);
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}*/
/*	public ActionForward searchPayerName(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchCompnyName Method :-----");
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		String qry = "";
		try {
			String patientId		=	request.getParameter("patientId");
			try {
				session.beginTransaction();
				qry = (String) session.createQuery("select e.msCustomerSpTbl.name1 from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.activePayer='1' and e.episodeDetailsTbl.episodeType in ('ipd','dac') ").setMaxResults(1).uniqueResult();
				session.getTransaction().commit();
			}catch (Exception e) {	
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
		    }
			JsonArray ccArray		 		= 	new JsonArray();
			JsonObject ccRow				=	null;
			ccRow			=	new JsonObject();
			ccRow.addProperty("companyName",qry);
			ccArray.add(ccRow);
			response.setContentType("text/html");
			response.getWriter().print("{\"CoverData\":"+ccArray.toString()+"}");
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
	}*/
}
