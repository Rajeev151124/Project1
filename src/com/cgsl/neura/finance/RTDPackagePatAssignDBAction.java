package com.cgsl.neura.finance;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.RtdPacServicePackPatTbl;
import com.cgsl.neura.bean.RtdPacServicePackageTbl;
import com.cgsl.neura.bean.RtdPackageHdrCustTbl;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})
public class RTDPackagePatAssignDBAction extends DispatchAction {
	RTDPackagePatAssignDAO dao     					=   new RTDPackagePatAssignDAO();
	Utility	util									=	Utility.getInstance();
	org.apache.log4j.Logger log						=	Logger.getLogger(RTDPackagePatAssignDBAction.class);
	SimpleDateFormat 		formatter 				=	 new SimpleDateFormat(util.getDateFormat());
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			RtdPackageHdrPatientTbl bean		    =  	(RtdPackageHdrPatientTbl) form;	
			PatientDetailsTbl patient				=	null;
			EpisodeDetailsTbl episode				=	null;
			MsCustomerSpTbl    mcust				=	null;
			RtdPackageHdrCustTbl rtdHdr				= 	null;
			MasterRateTypeTbl rateType				=	null;
			String episodeId						=   null;
			TokenProcessor tp						=	TokenProcessor.getInstance();
			boolean flag							=	false;
			if(tp.isTokenValid(request,true)) {
				HttpSession session					=	request.getSession(false);
				UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				if(request.getParameter("patientId") != null && !request.getParameter("patientId").equals("")) {
					patient		=		new PatientDetailsTbl();
					patient.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(patient);
				if(request.getParameter("episodeId") != null && !request.getParameter("episodeId").equals("")) {
					episode		=		new EpisodeDetailsTbl();
					episodeId	= 		request.getParameter("episodeId");
					episode.setEpisodeId(request.getParameter("episodeId"));
				}
				bean.setEpisodeDetailsTbl(episode);
				if(request.getParameter("rateId") != null && !request.getParameter("rateId").equals("")) {
					mcust	=	new MsCustomerSpTbl();
					mcust.setCustomerSpCode(request.getParameter("rateId"));
					bean.setMsCustomerSpTbl(mcust);
				}
				if(request.getParameter("payerId") != null && !request.getParameter("payerId").equals("")) {
					mcust	=	new MsCustomerSpTbl();
					mcust.setCustomerSpCode(request.getParameter("payerId"));
					bean.setMsCustomerSpTbl(mcust);
				}
				if(request.getParameter("tpaCorporateId") != null && !request.getParameter("tpaCorporateId").equals("")) {
					mcust	=	new MsCustomerSpTbl();
					mcust.setCustomerSpCode(request.getParameter("tpaCorporateId"));
					bean.setMsCustomerSpTbl(mcust);
				}
				if(request.getParameter("rateTypeId") != null && !request.getParameter("rateTypeId").equals("")) {
					rateType	=	new MasterRateTypeTbl();
					rateType.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeId")));
					bean.setMasterRateTypeTbl(rateType);
				}
				if(request.getParameter("service") != null && !request.getParameter("service").equals("")) {
					rtdHdr 						=	new RtdPackageHdrCustTbl();
					rtdHdr.setRtdPackageHdrCustId(Long.parseLong(request.getParameter("service")));
				}
				bean.setRtdPackageHdrCustTbl(rtdHdr);
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				bean.setCancelPackageFlag("0");
				ArrayList<RtdPackageHdrPatientTbl> plist	=  	dao.checkRTDPackagePatientDetails(bean);
				if(plist!=null && plist.size() == 0) {
					int year 		= 	Calendar.getInstance().get(Calendar.YEAR);
					flag			=	util.save(bean);
					
					EpisodeServiceRenderedTbl e=null;
					if(flag) {
						request.setAttribute("status","RTD Package Assigned  successfully To Patient");
						String orderId	=	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						EpisodePayerPlanTbl epPlan=util.getActivePayerPlanForPatient(request.getParameter("patientId"),request.getParameter("episodeId"));
						RtdPackageHdrCustTbl packHead=(RtdPackageHdrCustTbl)util.getObject("RtdPackageHdrCustTbl", "rtdPackageHdrCustId", "", Integer.parseInt((rtdHdr.getRtdPackageHdrCustId().toString())), 0);
						
						
						//saving package as a service in episodeservice rendered tbl
						e  = new EpisodeServiceRenderedTbl();
						e.setPatientDetailsTbl(patient);
						e.setEpisodeDetailsTbl(episode);
						e.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
						e.setMasterMaterialGroupSpTbl(packHead.getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
						e.setServiceAvail((byte)1)  ;
						e.setConfirmedQty(1);
						e.setMasterDepartmentTbl(packHead.getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
						e.setMsMatServiceHeaderSpTbl(packHead.getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl());
						e.setMsServicePackRateTbl(null);
						e.setMsCustomerSpTbl(bean.getMsCustomerSpTbl());
						e.setServicePrice(packHead.getPackageAmount());
						e.setQuantity(1);
						e.setDeleteFlag((byte)1);
						e.setOrderId(orderId);
						e.setPriority((byte)0);
						if(packHead.getPackageAlias()!=null){
							e.setServiceAlias(packHead.getPackageAlias());
						}else{
							e.setServiceAlias(packHead.getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
						}
						e.setServiceCode("");
						e.setGeneratedTime(new Date(System.currentTimeMillis()));
						e.setPharmacyConfirmQuantity(0);
						e.setDiscountFlag((byte)0);
						e.setPaymentFlag((byte)0);
						e.setDeleteFlag((byte)1);
						e.setBomId(0);
						e.setServiceStatus((byte)0);
						e.setCaptureFrom("RTD Package Assignment");
						e.setGeneratedBy(genBy);
						e.setGeneratedDate(new Date(System.currentTimeMillis()));
						e.setIsCompletelyPaid((byte)0);
						e.setProcessId("");
						e.setAuthorizeFlag((byte)0);
						util.save(e);
						
						String payer	=	"";
						String payerTarrif	=	"";
						String cusAcGrp	=	"";
						int ratetype	=	0;
						//Double interPatCat	=	0.00;
						MsCustomerSpTbl custObj = new MsCustomerSpTbl();
						Double interPatCat	=	0.00;
						if(epPlan!=null){
							custObj		=	epPlan.getMsCustomerSpTbl();
							payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
							cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
							ratetype	=	epPlan.getMasterRateTypeTbl().getRateTypeId();
							payerTarrif	=	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
							if(epPlan.getPatientDetailsTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()>0){
								interPatCat	=	epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
							}
						}
						ArrayList list	    =	null;
						ArrayList<RtdPacServicePackageTbl> serList = new ArrayList<RtdPacServicePackageTbl>();
						
						Long pacHeaderId = packHead.getRtdPackageHdrTbl().getRtdPackageHdrId();
						serList = dao.getServiceList(pacHeaderId);
						if(serList!=null && serList.size()>0){
							for (RtdPacServicePackageTbl rt : serList) {
								list			=	util.getPriceForService(cusAcGrp,rt.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),payer,payerTarrif, "",ratetype,interPatCat,custObj);
								if(list!=null && list.size()>0){
									Iterator it				 =	list.iterator();
									MsServicePackRateTbl con =  null;
									while (it.hasNext()) {
										con = 	(MsServicePackRateTbl)it.next();
										e  = new EpisodeServiceRenderedTbl();
										e.setPatientDetailsTbl(patient);
										e.setEpisodeDetailsTbl(episode);
										e.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
										e.setMasterMaterialGroupSpTbl(rt.getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
										e.setServiceAvail((byte)0);
										e.setConfirmedQty(0);
										e.setMasterDepartmentTbl(rt.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
										e.setMsMatServiceHeaderSpTbl(rt.getMsMatServiceHeaderSpTbl());
										e.setMsServicePackRateTbl(con);
										e.setMsCustomerSpTbl(bean.getMsCustomerSpTbl());
										e.setServicePrice(con.getCharge());
										e.setQuantity(rt.getQuantity().intValue());
										e.setDeleteFlag((byte)1);
										e.setOrderId(orderId);
										e.setPriority((byte)0);
										e.setGeneratedBy(genBy);
										e.setGeneratedDate(new Date(System.currentTimeMillis()));
										e.setGeneratedTime(new Date(System.currentTimeMillis()));
										e.setProcessId(episodeId);
										e.setCaptureFrom("RTD Package Assignment");
										e.setPaymentFlag((byte)0);
										e.setServiceAlias(rt.getMsMatServiceHeaderSpTbl().getMaterialDesc());
										e.setServiceCode("");
										e.setBomId(0);
										e.setAuthorizeFlag((byte)0);
										e.setPriority((byte)0);
										e.setPharmacyConfirmQuantity(0);
										e.setDiscountFlag((byte)0);
										util.save(e);
									}
								}
						}
						}
							dao.deleteDiscountAntPaymentApportionmentItems(request.getParameter("episodeId"));
						
						//Service Package Save
						int totSerRows				=	0;
						if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
							totSerRows				=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
						}	
						
						for(int i=1;i<=totSerRows;i++) {
							RtdPacServicePackPatTbl ipSer	=	null;
							ipSer					=	new RtdPacServicePackPatTbl();
							ipSer.setRtdPackageHdrPatientTbl(bean);
							MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
							if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
								ipMatser			=	new MsMatServiceHeaderSpTbl();
								ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
							}
							ipSer.setMsMatServiceHeaderSpTbl(ipMatser);
							if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
								ipSer.setQuantity(Double.parseDouble(request.getParameter("serviceQty"+i)));
							}
							util.save(ipSer);
						}
						
					}else{
						request.setAttribute("status","Failed to Assign RTD Package");
					}
				}else{
					request.setAttribute("status","RTD Package  Already Assigned To Patient");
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
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward cancelPackage(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		
		try{
			TokenProcessor tp						=	TokenProcessor.getInstance();
			boolean flagCancel							=	false;
			if(tp.isTokenValid(request,true)) {
				if(request.getParameter("rtdPackageHdrPatientId")!=null && !request.getParameter("rtdPackageHdrPatientId").equals("")){
					
					RtdPackageHdrPatientTbl rtdPack=(RtdPackageHdrPatientTbl)util.getObject("RtdPackageHdrPatientTbl", "rtdPackageHdrPatientId", "",Integer.parseInt(request.getParameter("rtdPackageHdrPatientId")), 0);
					rtdPack.setCancelPackageFlag("1");
					flagCancel=util.update(rtdPack);
					
					if(flagCancel){
						dao.deleteServiceFromEpisodeService(rtdPack);
					}
				}
				if(flagCancel){
					
					request.setAttribute("status","Rtd Package Cancelled");
					boolean deleteflag=dao.deleteDiscountAntPaymentApportionmentItems(request.getParameter("episodeId"));
					if(deleteflag){
						
						
					}
				}else{
					request.setAttribute("status","Failed To Cancel Rtd Package");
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
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchRTDPackagePatientAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<RtdPackageHdrPatientTbl> list1		=	new ArrayList<RtdPackageHdrPatientTbl>();
		JQueryDataTableParamModel param 		= 	DataTablesParamUtility.getParam(request);
		String sEcho 							= 	param.sEcho;
		long pageNo								=	0;
		if(param.iDisplayStart==0){
			pageNo								=	1;
		}else{
			pageNo								=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep					=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list1									=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 							= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 							= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 					= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 			= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(RtdPackageHdrPatientTbl l: list1) {
				JsonArray row 					= 	new JsonArray();
				row.add(new JsonPrimitive(l.getRtdPackageHdrPatientId()));
				if(l.getPatientDetailsTbl()!=null){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getPatientId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName() != null && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName() != null && !l.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getMiddleName() != null && !l.getPatientDetailsTbl().getMiddleName().equals("")) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getMiddleName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("") && l.getPatientDetailsTbl().getLastName() != null && !l.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()+" "+l.getPatientDetailsTbl().getLastName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("") && l.getPatientDetailsTbl().getLastName() != null && !l.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()+" "+l.getPatientDetailsTbl().getLastName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getFirstName()!=null && !l.getPatientDetailsTbl().getFirstName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getFirstName()));
				} else if(l.getPatientDetailsTbl() != null && l.getPatientDetailsTbl().getMiddleName()!=null && !l.getPatientDetailsTbl().getMiddleName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getMiddleName()));
				} else if(l.getPatientDetailsTbl() != null  && l.getPatientDetailsTbl().getLastName()!=null && !l.getPatientDetailsTbl().getLastName().equals("")){
					row.add(new JsonPrimitive(l.getPatientDetailsTbl().getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getEpisodeDetailsTbl()!=null){
					row.add(new JsonPrimitive(l.getEpisodeDetailsTbl().getEpisodeId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getRtdPackageHdrCustTbl()!=null && l.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl()!=null &&  l.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl()!=null){
					row.add(new JsonPrimitive(l.getRtdPackageHdrCustTbl().getRtdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPackageAmount()!=null){
					row.add(new JsonPrimitive(l.getPackageAmount()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsCustomerSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMsCustomerSpTbl().getName1()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getNoOfDaysStay()!=null){
					row.add(new JsonPrimitive(l.getNoOfDaysStay()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getValidityFrom()!= null && !l.getValidityFrom().equals("")) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityFrom())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidityTo()!= null && !l.getValidityTo().equals("")) {
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidityTo())));
				} else {
					row.add(new JsonPrimitive(""));
				}
			
				if(l.getCancelPackageFlag()!= null && l.getCancelPackageFlag().equals("1")) {
					row.add(new JsonPrimitive("Cancel"));
				} else {
					row.add(new JsonPrimitive("Assigned"));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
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
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayRTDPackagePatientAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
	
		try{
			
			RtdPackageHdrPatientTbl bean						= 	new RtdPackageHdrPatientTbl();
			ArrayList<RtdPacServicePackPatTbl> serDetails 	=	null;
			String rtdPackageHdrPatientId						=	"";
			if(request.getParameter("rtdPackageHdrPatientId")!=null && !request.getParameter("rtdPackageHdrPatientId").equals("")){
				
				rtdPackageHdrPatientId							=	request.getParameter("rtdPackageHdrPatientId");
				bean										=	(RtdPackageHdrPatientTbl)util.getObject("RtdPackageHdrPatientTbl", "rtdPackageHdrPatientId", rtdPackageHdrPatientId, 0,0);
				serDetails									=	util.tableDetails("RtdPacServicePackPatTbl", "rtdPackageHdrPatientTbl.rtdPackageHdrPatientId", rtdPackageHdrPatientId);
				request.setAttribute("rtdPacPayerRateHeader", bean);
				request.setAttribute("serDetails", serDetails);
				request.setAttribute("buttonText","update");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	
}
