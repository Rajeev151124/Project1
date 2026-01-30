package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.RtFractionIssueDetalisTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"rawtypes","unchecked"})
public class RadiotheraphyServiceWorkListDBAction  extends DispatchAction{
	org.apache.log4j.Logger log		=	Logger.getLogger(LaboratoryWorkListDBAction.class);
	RadiotheraphyServiceWorkListDAO  dao  	= 	new RadiotheraphyServiceWorkListDAO();
	Utility	util					=	Utility.getInstance();
	SimpleDateFormat sdf 			= 	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfT			=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
	
	public ActionForward searchRadiotheraphyhOpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRadiotheraphyhOpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			int k=1;
			for(Object[] ed : list) {
				//type of the test
				JsonArray row 	= 	new JsonArray();
				/*row.add(new JsonPrimitive(ed.getServiceRenderedId()));*/
				row.add(new JsonPrimitive(k));
				//patient Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed[1]!=null){
					patName=ed[1].toString();
				}
				if(ed[2]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//patient gender
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//episode id
				if(ed[4] !=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed[5] !=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//radiotheraphy Id
				if(ed[13]!=null ){
					row.add(new JsonPrimitive(ed[13].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//order id
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// No of Fraction
				if(ed[7] != null) {
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Pending Fraction
			//	int pending=0;
				if(ed[8] != null) {
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Fraction done
				if(ed[9] != null) {
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// Episode generated Time
				if(ed[11] != null) {
					row.add(new JsonPrimitive(sdfT.format((Date)ed[11])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed[10]!=null && !ed[10].toString().equalsIgnoreCase("")){
						row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive("0"));
				}
				//service render id
				if(ed[12]!=null && !ed[12].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[12].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
				k++;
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
	
	
	public ActionForward searchRadiotheraphyhForCancelPatient(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchRadiotheraphyhForCancelPatient(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			int k=1;
			for(Object[] ed : list) {
				//type of the test
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(k));
				//patient Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed[1]!=null){
					patName=ed[1].toString();
				}
				if(ed[2]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//patient gender
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episode id
				if(ed[4] !=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed[5] !=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//radiotheraphy Id
				if(ed[13]!=null ){
					row.add(new JsonPrimitive(ed[13].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//order id
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// No of Fraction
				if(ed[7] != null) {
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Pending Fraction
			//	int pending=0;
				if(ed[8] != null) {
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Fraction done
				if(ed[9] != null) {
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//CancelledReason
				if(ed[14] != null) {
					row.add(new JsonPrimitive(ed[14].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// Episode generated Time
				if(ed[11] != null) {
					row.add(new JsonPrimitive(sdfT.format((Date)ed[11])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed[10]!=null && !ed[10].toString().equalsIgnoreCase("")){
						row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive("0"));
				}
				//service render id
				if(ed[12]!=null && !ed[12].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[12].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
				k++;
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
	
	public ActionForward getFractionDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			EpisodeDetailsTbl ers              	=	new EpisodeDetailsTbl();
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				ers		=	(EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", request.getParameter("episodeId"), 0, 0);
			}
			request.setAttribute("episodeBean", ers);
			request.setAttribute("confirmQuantity",request.getParameter("confirmquantity") );
			request.setAttribute("pendinQuantity",request.getParameter("pendinQuantity") );
			request.setAttribute("serviceRenderId",request.getParameter("serviceRenderId") );
			request.setAttribute("radiotheraphyId",request.getParameter("radiotheraphyId") );
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
		
	}
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		long serverTime 				=	System.currentTimeMillis(); // Get current server time.
		Date resultDate		 			=	new Date(serverTime);
		Utility	util					=	Utility.getInstance();
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy					=	user.getUserName()+"-";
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
		PatientDetailsTbl pat			=	null;
		EpisodeDetailsTbl epd			=	null;
		EpisodeServiceRenderedTbl ers	=	null;
		boolean saveFlag=false;
		RtFractionIssueDetalisTbl rt	=	new RtFractionIssueDetalisTbl();
		rt.setUserProfilesTbl(user);
		int confQty=0;
		int issueQty=0;
		if(request.getParameter("confirmQuantity")!=null && !request.getParameter("confirmQuantity").equalsIgnoreCase("")){
			confQty	=	confQty+Integer.parseInt(request.getParameter("confirmQuantity"));
		}
		if(request.getParameter("issueQuantity")!=null && !request.getParameter("issueQuantity").equalsIgnoreCase("")){
			 issueQty=Integer.parseInt(request.getParameter("issueQuantity"));
		}
		confQty	=	confQty+issueQty;
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equalsIgnoreCase("")){
			pat				=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
		}
		rt.setPatientDetailsTbl(pat);
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equalsIgnoreCase("")){
			epd				=	new EpisodeDetailsTbl();
			epd.setEpisodeId(request.getParameter("episodeId"));
		}
		rt.setEpisodeDetailsTbl(epd);
		if(request.getParameter("radiotheraphyId")!=null && !request.getParameter("radiotheraphyId").equalsIgnoreCase("")){
			rt.setRadiotherapyNo(request.getParameter("radiotheraphyId"));
		}
		if(request.getParameter("pendingFraction")!=null && !request.getParameter("pendingFraction").equalsIgnoreCase("")){
			rt.setPendingQuantity(Long.parseLong(request.getParameter("pendingFraction")));
		}
		if(request.getParameter("issueQuantity")!=null && !request.getParameter("issueQuantity").equalsIgnoreCase("")){
			rt.setIssueQuantity(Long.parseLong(request.getParameter("issueQuantity")));
		}
		if(request.getParameter("serviceRenderId")!=null && !request.getParameter("serviceRenderId").equalsIgnoreCase("")){
			ers	=	new EpisodeServiceRenderedTbl();
			ers.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRenderId")));
		}
		rt.setEpisodeServiceRenderedTbl(ers);
		if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equalsIgnoreCase("")){
			rt.setRemarks(request.getParameter("remarks"));
		}
		rt.setGeneratedDate(resultDate);
		rt.setGeneratedTime(resultDate);
		rt.setGeneratedBy(genBy);
		saveFlag=util.save(rt);
		if(saveFlag){
			dao.updateEpisodeServiceRenderedRadiotheraphy(request.getParameter("serviceRenderId"), confQty,request.getParameter("remarks"));
			request.setAttribute("status1","Saved Succesfully");	
		}
		return mapping.findForward("success");
		
	}
	
	public ActionForward getCancelFractionDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			EpisodeDetailsTbl ers              	=	new EpisodeDetailsTbl();
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				ers		=	(EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", request.getParameter("episodeId"), 0, 0);
			}
			request.setAttribute("episodeBean", ers);
			request.setAttribute("confirmQuantity",request.getParameter("confirmquantity") );
			request.setAttribute("pendinQuantity",request.getParameter("pendinQuantity") );
			request.setAttribute("serviceRenderId",request.getParameter("serviceRenderId") );
			request.setAttribute("radiotheraphyId",request.getParameter("radiotheraphyId") );
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("cancel");
		
	}
	
	public ActionForward cancelFractionService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Utility	util					=	Utility.getInstance();
		String dateformat              = "";
		try{
			
			if(request.getParameter("cancelDate")!=null && !request.getParameter("cancelDate").equalsIgnoreCase("")){
				SimpleDateFormat formatter5=new SimpleDateFormat("yyyy-MM-dd");
				SimpleDateFormat formatter3=new SimpleDateFormat("dd/MM/yyyy");
				Date date123 = formatter3.parse(request.getParameter("cancelDate"));
				 dateformat = formatter5.format(date123);
			}	
			
			dao.updateEpisodeServiceRenderedForCancelFractions(request.getParameter("serviceRenderId"),request.getParameter("cancelBywhom"), dateformat,request.getParameter("remarks"),request.getParameter("authorizedBy") );
			request.setAttribute("status","Cancelled Successfully" );
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping .findForward("cancel");
	}
	
	public ActionForward getPostPoneFractionDeatils(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			EpisodeDetailsTbl ers              	=	new EpisodeDetailsTbl();
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				ers		=	(EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", request.getParameter("episodeId"), 0, 0);
			}
			request.setAttribute("episodeBean", ers);
			request.setAttribute("confirmQuantity",request.getParameter("confirmquantity") );
			request.setAttribute("pendinQuantity",request.getParameter("pendinQuantity") );
			request.setAttribute("serviceRenderId",request.getParameter("serviceRenderId") );
			request.setAttribute("radiotheraphyId",request.getParameter("radiotheraphyId") );
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("postpone");
	}
	
	public ActionForward postponeFractionService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			EpisodeDetailsTbl ers              	=	new EpisodeDetailsTbl();
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				ers		=	(EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", request.getParameter("episodeId"), 0, 0);
			}
			request.setAttribute("episodeBean", ers);
			request.setAttribute("confirmQuantity",request.getParameter("confirmquantity") );
			request.setAttribute("pendinQuantity",request.getParameter("pendinQuantity") );
			request.setAttribute("serviceRenderId",request.getParameter("serviceRenderId") );
			request.setAttribute("radiotheraphyId",request.getParameter("radiotheraphyId") );
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping .findForward("postpone");
	}
	
	
	public ActionForward searchPatPaymentInfo1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Session session = HibernateUtil.getSessionFactory().openSession();
		String remarks          =	"";
		String custSpCode 		=   "";
		String patientId		=	"";
		String episodeId		=	"";
		String detailedAmount 	= 	"";
		String episodeRemarks	=	"";
		Double patPaidAmount	= 	0.00;
		Double payingAmt		=	0.00;
		Double remAmount		=	0.00;
		String patType			="";
		ArrayList palist = new ArrayList();
		if(request.getParameter("patientId") !=null && !request.getParameter("patientId").equals("")){
			patientId			=	request.getParameter("patientId");
		}
		if(request.getParameter("episodeId") !=null && !request.getParameter("episodeId").equals("")){
			episodeId			=	request.getParameter("episodeId");
		}
		try {
			try{
				session.beginTransaction();
				custSpCode = (String)session.createQuery("select msCustomerSpTbl.customerSpCode from EpisodePayerPlanTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and activePayer='1' ").uniqueResult();
				remarks    = (String)session.createQuery("select e.remarks from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+episodeId+"'").uniqueResult();
				palist = (ArrayList)session.createQuery("select captureFrom from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'").list();				
				if(palist.contains("RTD Package Assignment")){
					patType="pkg";
				}
				
				if(custSpCode!=null && !custSpCode.equals("") && custSpCode.equals("0110000006")){
					//Cash Patient
					payingAmt = (Double)session.createQuery("select sum(e.servicePrice*e.confirmedQty) from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.deleteFlag='1' and e.serviceAvail='1'  ").uniqueResult();
					
					ArrayList payList = (ArrayList)session.createQuery("from PaymentDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'").list();
					if(payList!= null && payList.size()>0){
						Iterator itr = payList.iterator();
						while(itr.hasNext())
						{
							PaymentDetailsTbl pay=(PaymentDetailsTbl)itr.next();
							patPaidAmount =patPaidAmount+ pay.getTotalAmount();
						}
					}
					
					if(payingAmt!=null){
						remAmount = payingAmt-patPaidAmount;
					}else{
						payingAmt	=	0.00;
					}
					if(remarks!=null && !remarks.equalsIgnoreCase("null")){
						episodeRemarks = remarks;
					}
					detailedAmount = payingAmt+"@"+remAmount+"@"+patPaidAmount+"@"+episodeRemarks+"@"+patType;
				}else{
					detailedAmount = payingAmt+"@"+remAmount+"@"+patPaidAmount+"@"+episodeRemarks+"@"+patType;
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			response.setContentType("text/html");
			response.getWriter().print(detailedAmount);
			PrintWriter out 	= 	response.getWriter();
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
	
}
