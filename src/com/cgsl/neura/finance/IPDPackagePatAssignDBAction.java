package com.cgsl.neura.finance;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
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

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpdPacBedTypePatTbl;
import com.cgsl.neura.bean.IpdPacBillHeadsPatTbl;
import com.cgsl.neura.bean.IpdPacExcludeServicesPatTbl;
import com.cgsl.neura.bean.IpdPacServiceAssgnTbl;
import com.cgsl.neura.bean.IpdPacServicePackPatTbl;
import com.cgsl.neura.bean.IpdPackageHdrCustTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author Anil Kumar
 *
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})
public class IPDPackagePatAssignDBAction  extends DispatchAction {
	IPDPackagePatAssignDAO dao     							=   new IPDPackagePatAssignDAO();
	Utility	util									=	Utility.getInstance();
	org.apache.log4j.Logger log						=	Logger.getLogger(IPDPackagePatAssignDBAction.class);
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
			IpdPackageHdrPatientTbl bean		    =  	(IpdPackageHdrPatientTbl) form;	
			PatientDetailsTbl patient				=	null;
			EpisodeDetailsTbl episode				=	null;
			MsCustomerSpTbl    mcust				=	null;
			IpdPackageHdrCustTbl ipdHdr				= 	null;
			MasterRateTypeTbl rateType				=	null;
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
					ipdHdr 						=	new IpdPackageHdrCustTbl();
					ipdHdr.setIpdPackageHdrCustId(Integer.parseInt(request.getParameter("service")));
				}
				bean.setIpdPackageHdrCustTbl(ipdHdr);
				if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
					bean.setValidityFrom(util.convertStringToDateFormat(request.getParameter("fromDate")));
				}
				
				if(request.getParameter("toDate") != null && !request.getParameter("toDate").equals("")) {
					bean.setValidityTo(util.convertStringToDateFormat(request.getParameter("toDate")));
				}
				bean.setCancelPackageFlag((byte)0);
				boolean ipdFlag	=  	dao.checkIPDPackagePatientDetails(bean);
				if(ipdFlag) {
					IpdPackageHdrCustTbl packHead=(IpdPackageHdrCustTbl)util.getObject("IpdPackageHdrCustTbl", "ipdPackageHdrCustId", "", ipdHdr.getIpdPackageHdrCustId(), 0);
					
					IpdPacServiceAssgnTbl ipdSer=(IpdPacServiceAssgnTbl)util.getObject("IpdPacServiceAssgnTbl", "msMatServiceHeaderSpTblByMaterialPackageSpId.materialServiceSpId", packHead.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(), 0, 0);
					
					String orderId	=	"";
					boolean serviceFlag=false;
					boolean orderFlag=false;
					EpisodePayerPlanTbl epPlan=util.getActivePayerPlanForPatient(request.getParameter("patientId"),request.getParameter("episodeId"));
					if(ipdSer!=null){
						List orderList=dao.checkServiceOrder(bean,ipdSer.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialServiceSpId());
						
						if(orderList.size()==0 ){
							Double interPatCat	=	0.00;
							String payer	=	"";
							String cusAcGrp	=	"";
							int ratetype	=	0;
							String payerTarrif=	"";
							MsCustomerSpTbl custObj=new MsCustomerSpTbl();
							if(epPlan!=null){
								custObj		=	epPlan.getMsCustomerSpTbl();
								payer		=	epPlan.getMsCustomerSpTbl().getCustomerSpCode();
								cusAcGrp	=	epPlan.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode();
								ratetype	=	epPlan.getMasterRateTypeTbl().getRateTypeId();
								payerTarrif	=	epPlan.getMsCustomerSpTblByTariff().getCustomerSpCode();
							}
							if(epPlan.getPatientDetailsTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()>0){
								interPatCat	=	epPlan.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer();
							}
							List<?> serlist			=	util.getPriceForService(cusAcGrp,ipdSer.getMsMatServiceHeaderSpTblByMaterialServiceSpId().getMaterialServiceSpId(),payer,payerTarrif, "",ratetype,interPatCat,custObj);
							if(serlist.size()==0){
								orderFlag			=	true;
							}
							
							serviceFlag=true;
						}else{
							serviceFlag=true;
						}
					}
					if(serviceFlag){
						flag			=	util.save(bean);
						
						EpisodeServiceRenderedTbl e=null;
						if(flag) {
							request.setAttribute("status","IPD Package Assigned  successfully To Patient");
							//Ordering service for OT
							//End
							//Bed Type Save
							
							//saving package as a service in episodeservice rendered tbl
							e  = new EpisodeServiceRenderedTbl();
							e.setPatientDetailsTbl(patient);
							e.setEpisodeDetailsTbl(episode);
							e.setEmpDetailsTblOnBehalfOrderBy(epPlan.getEpisodeDetailsTbl().getEmpDetailsTbl());
							e.setMasterMaterialGroupSpTbl(packHead.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMasterMaterialGroupSpTbl());
							e.setServiceAvail((byte)1)  ;
							e.setConfirmedQty(1);
							e.setMasterDepartmentTbl(packHead.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl());
							e.setMsMatServiceHeaderSpTbl(packHead.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl());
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
								e.setServiceAlias(packHead.getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc());
							}
							if(packHead.getPackageCode()!=null){
								e.setServiceCode(packHead.getPackageCode());
							}else{
								e.setServiceCode("");
							}
							e.setGeneratedTime(new Date(System.currentTimeMillis()));
							e.setPharmacyConfirmQuantity(0);
							e.setDiscountFlag((byte)0);
							e.setPaymentFlag((byte)0);
							e.setDeleteFlag((byte)1);
							e.setBomId(0);
							e.setServiceStatus((byte)0);
							e.setCaptureFrom("IPD Package Assignment");
							e.setGeneratedBy(genBy);
							if(request.getParameter("fromDate") != null && !request.getParameter("fromDate").equals("")) {
								e.setGeneratedDate(util.convertStringToDateFormat(request.getParameter("fromDate")));
							}else{
								e.setGeneratedDate(new Date(System.currentTimeMillis()));
							}
							e.setIsCompletelyPaid((byte)0);
							e.setProcessId("");
							e.setAuthorizeFlag((byte)0);
							util.save(e);
							dao.deleteDiscountAntPaymentApportionmentItems(request.getParameter("episodeId"));
							
							int totBedRows				=	0;
							if(request.getParameter("bedDetailsTblLength")!=null && !request.getParameter("bedDetailsTblLength").equals("")){
								totBedRows				=	Integer.parseInt(request.getParameter("bedDetailsTblLength"));		
							}	
							
							for(int i=1;i<=totBedRows;i++) {
								IpdPacBedTypePatTbl ipBed	=	new IpdPacBedTypePatTbl();
								ipBed.setIpdPackageHdrPatientTbl(bean);
								MasterRateTypeTbl	 bedCat	=	null;
								if(request.getParameter("bedTypeId"+i) != null && !request.getParameter("bedTypeId"+i).equals("")) {
									bedCat				=	new MasterRateTypeTbl();
									bedCat.setRateTypeId(Integer.parseInt(request.getParameter("bedTypeId"+i)));
								}
								ipBed.setMasterRateTypeTbl(bedCat);
								if(request.getParameter("bedQuantity"+i) != null && !request.getParameter("bedQuantity"+i).equals("")) {
									ipBed.setQuantity(Integer.parseInt(request.getParameter("bedQuantity"+i)));
								}
								util.save(ipBed);
							}
							//Bill Head Save
							int totBillHRows			=	0;
							if(request.getParameter("billHDetailsTblLength")!=null && !request.getParameter("billHDetailsTblLength").equals("")){
								totBillHRows			=	Integer.parseInt(request.getParameter("billHDetailsTblLength"));		
							}	
							
							for(int i=1;i<=totBillHRows;i++) {
								IpdPacBillHeadsPatTbl ipBillHead	=	new IpdPacBillHeadsPatTbl();
								ipBillHead.setIpdPackageHdrPatientTbl(bean);
								MasterBillHeadsTbl	 billHead	=	null;	
								if(request.getParameter("billHeadId"+i) != null && !request.getParameter("billHeadId"+i).equals("")) {
									billHead			=	new MasterBillHeadsTbl();
									billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHeadId"+i)));
								}
								ipBillHead.setMasterBillHeadsTbl(billHead);
								if(request.getParameter("billHeadAmt"+i) != null && !request.getParameter("billHeadAmt"+i).equals("")) {
									ipBillHead.setLimit(Double.parseDouble(request.getParameter("billHeadAmt"+i)));
								}
								util.save(ipBillHead);
							}
							//Bill Sub Head Save
							int totBillSubHRows			=	0;
							if(request.getParameter("billSubHDetailsTblLength")!=null && !request.getParameter("billSubHDetailsTblLength").equals("")){
								totBillSubHRows			=	Integer.parseInt(request.getParameter("billSubHDetailsTblLength"));		
							}	
							
							for(int i=1;i<=totBillSubHRows;i++) {
								IpdPacBillHeadsPatTbl ipBillSubHead		=	new IpdPacBillHeadsPatTbl();
								ipBillSubHead.setIpdPackageHdrPatientTbl(bean);
								MasterBillHeadsTbl	 billHead	=	null;	
								if(request.getParameter("billSubHeadId"+i) != null && !request.getParameter("billSubHeadId"+i).equals("")) {
									billHead			=	new MasterBillHeadsTbl();
									billHead.setBillHeadsId(Long.parseLong(request.getParameter("billSubHeadId"+i)));
								}
								ipBillSubHead.setMasterBillHeadsTbl(billHead);
								if(request.getParameter("billSubHeadAmt"+i) != null && !request.getParameter("billSubHeadAmt"+i).equals("")) {
									ipBillSubHead.setLimit(Double.parseDouble(request.getParameter("billSubHeadAmt"+i)));
								}
								util.save(ipBillSubHead);
							}
							//Service Package Save
							int totSerRows				=	0;
							if(request.getParameter("serDetailsTblLength")!=null && !request.getParameter("serDetailsTblLength").equals("")){
								totSerRows				=	Integer.parseInt(request.getParameter("serDetailsTblLength"));		
							}	
							
							for(int i=1;i<=totSerRows;i++) {
								IpdPacServicePackPatTbl ipSer	=	null;
								ipSer					=	new IpdPacServicePackPatTbl();
								ipSer.setIpdPackageHdrPatientTbl(bean);
								MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
								if(request.getParameter("servicesId"+i) != null && !request.getParameter("servicesId"+i).equals("")) {
									ipMatser			=	new MsMatServiceHeaderSpTbl();
									ipMatser.setMaterialServiceSpId(request.getParameter("servicesId"+i));
								}
								ipSer.setMsMatServiceHeaderSpTbl(ipMatser);
								if(request.getParameter("serviceQty"+i) != null && !request.getParameter("serviceQty"+i).equals("")) {
									ipSer.setQuantity(Integer.parseInt(request.getParameter("serviceQty"+i)));
								}
								util.save(ipSer);
							}
							//Exclude Service Package Save
							int totExcSerRows				=	0;
							if(request.getParameter("excSerDetailsTblLength")!=null && !request.getParameter("excSerDetailsTblLength").equals("")){
								totExcSerRows				=	Integer.parseInt(request.getParameter("excSerDetailsTblLength"));		
							}	
							for(int i=1;i<=totExcSerRows;i++) {
								IpdPacExcludeServicesPatTbl ipExcSer	=	null;
								ipExcSer					=	new IpdPacExcludeServicesPatTbl();
								ipExcSer.setIpdPackageHdrPatientTbl(bean);
								MsMatServiceHeaderSpTbl	 ipMatser	=	null;	
								if(request.getParameter("excServicesId"+i) != null && !request.getParameter("excServicesId"+i).equals("")) {
									ipMatser			=	new MsMatServiceHeaderSpTbl();
									ipMatser.setMaterialServiceSpId(request.getParameter("excServicesId"+i));
								}
								ipExcSer.setMsMatServiceHeaderSpTbl(ipMatser);
								util.save(ipExcSer);
							}
						}else{
							request.setAttribute("status","Failed to Assign IPD Package");
						}
					}else{
						if(orderFlag){
							request.setAttribute("status","Please configure price for procedure");
						}else{
							request.setAttribute("status","No surgical procedure assign for this package to order. Please check in assignment");
						}
					}
				}else{
					//request.setAttribute("status","IPD Package  Already Assigned To Patient");
					request.setAttribute("status","IPD Package  already assigned to patient in this dates");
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
				if(request.getParameter("ipdPackageHdrPatientId")!=null && !request.getParameter("ipdPackageHdrPatientId").equals("")){
					IpdPackageHdrPatientTbl ipdPack=(IpdPackageHdrPatientTbl)util.getObject("IpdPackageHdrPatientTbl", "ipdPackageHdrPatientId", "",Integer.parseInt(request.getParameter("ipdPackageHdrPatientId")), 0);
					ipdPack.setCancelPackageFlag((byte)1);
					flagCancel=util.update(ipdPack);
					if(flagCancel){
						dao.deleteServiceFromEpisodeService(ipdPack);
					}
				}
				if(flagCancel){
					request.setAttribute("status","Ipd Package Cancelled");
					dao.deleteDiscountAntPaymentApportionmentItems(request.getParameter("episodeId"));
					
				}else{
					request.setAttribute("status","Failed To Cancel Ipd Package");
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
	public ActionForward searchIPDPackagePatientAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<IpdPackageHdrPatientTbl> list1		=	new ArrayList<IpdPackageHdrPatientTbl>();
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
			for(IpdPackageHdrPatientTbl l: list1) {
				JsonArray row 					= 	new JsonArray();
				row.add(new JsonPrimitive(l.getIpdPackageHdrPatientId()));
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
				if(l.getIpdPackageHdrCustTbl()!=null && l.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl()!=null &&  l.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl()!=null){
					row.add(new JsonPrimitive(l.getIpdPackageHdrCustTbl().getIpdPackageHdrTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()));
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
			
				if(l.getCancelPackageFlag()!= null && (byte)l.getCancelPackageFlag()==1) {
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
	public ActionForward displayIPDPackagePatientAssign(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		try{
			IpdPackageHdrPatientTbl bean							= 	new IpdPackageHdrPatientTbl();
			ArrayList<IpdPacBedTypePatTbl> bedTypeDetails		=	null;
			ArrayList<IpdPacBillHeadsPatTbl> billHDetails =	null;
			ArrayList<IpdPacBillHeadsPatTbl> billSHDetails=	null;
			ArrayList<IpdPacServicePackPatTbl> serDetails 	=	null;
			ArrayList<IpdPacExcludeServicesPatTbl> excSerDetails 	=	null;
			String ipdPackageHdrPatientId						=	"";
			if(request.getParameter("ipdPackageHdrPatientId")!=null && !request.getParameter("ipdPackageHdrPatientId").equals("")){
				ipdPackageHdrPatientId							=	request.getParameter("ipdPackageHdrPatientId");
				bean										=	(IpdPackageHdrPatientTbl)util.getObject("IpdPackageHdrPatientTbl", "ipdPackageHdrPatientId", ipdPackageHdrPatientId, 0,0);
				bedTypeDetails								=	util.tableDetails("IpdPacBedTypePatTbl", "ipdPackageHdrPatientTbl.ipdPackageHdrPatientId", ipdPackageHdrPatientId);
				serDetails									=	util.tableDetails("IpdPacServicePackPatTbl", "ipdPackageHdrPatientTbl.ipdPackageHdrPatientId", ipdPackageHdrPatientId);
				excSerDetails								=	util.tableDetails("IpdPacExcludeServicesPatTbl", "ipdPackageHdrPatientTbl.ipdPackageHdrPatientId", ipdPackageHdrPatientId);
				billHDetails								=	dao.getBillHeadAndSubHeaddetailsForPayerRate(ipdPackageHdrPatientId, "billHeads");
				billSHDetails								=	dao.getBillHeadAndSubHeaddetailsForPayerRate(ipdPackageHdrPatientId, "billSubHeads");
				request.setAttribute("ipdPacPayerRateHeader", bean);
				request.setAttribute("bedTypeDetails", bedTypeDetails);
				request.setAttribute("serDetails", serDetails);
				request.setAttribute("excSerDetails", excSerDetails);
				request.setAttribute("billHDetails", billHDetails);
				request.setAttribute("billSHDetails", billSHDetails);
				request.setAttribute("buttonText","update");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
}