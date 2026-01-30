package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.DateFormat;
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

import com.cgsl.neura.bean.DrugsVo;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDPharmacyWorkListVO;
import com.cgsl.neura.bean.MasterPricingMatrixItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class EmergencyworklistDBAction extends DispatchAction {
	PharmacyWorkListDAO  dao  	= 	new PharmacyWorkListDAO();
	
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(PharmacyWorkListDBAction.class);
	DateFormat timeFormatter	=	new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdfTime1			=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
	String highRiskColor		=	"Red";
	String laslColor			=	"Blue";
	String antiBioColor			=	"Orange";
	String narcoticColor		=	"Green";

	//searchEmg
		public ActionForward searchEmg(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			String fromDate1=request.getParameter("fromDate");
			String toDate1=request.getParameter("toDate");
			
			Date fromDate=null;
			Date toDate=null;
			if(fromDate1!=null && !fromDate1.equals("")){
				fromDate=util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1!=null && !toDate1.equals("")){
				toDate=util.convertStringToDateFormat(toDate1);
			}
			Collection<IPDPharmacyWorkListVO> list	=	new ArrayList<IPDPharmacyWorkListVO>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchEmgPWL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				int i=list.size();
				for(IPDPharmacyWorkListVO es : list) {
					JsonArray row 	= 	new JsonArray();
					if(es!=null){
						if(es.getPatientId()!=null && !es.getPatientId().equals("")){
							row.add(new JsonPrimitive(es.getPatientId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//patient Name1
						String patientName	=	"";
						if(es.getFirstName()!=null && !es.getFirstName().equals("")){
							patientName	=	es.getFirstName();
						}
						if(es.getLastName()!=null && !es.getLastName().equals("")){
							patientName	=	patientName +" "+ es.getLastName();
						}
						row.add(new JsonPrimitive(patientName));
						
						// Episode Id 2
						String  episodeId="";
						if(es.getEpisodeId()!=null && !es.getEpisodeId().equals("")){
							episodeId = es.getEpisodeId();
							row.add(new JsonPrimitive(es.getEpisodeId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						// prescribedBy 3
						
						if(es.getGeneratedBy()!=null && !es.getGeneratedBy().equals("")){
							row.add(new JsonPrimitive(es.getGeneratedBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						// indented by 4
						if(es.getIndentedBy()!=null && !es.getIndentedBy().equals("")){
							row.add(new JsonPrimitive(es.getIndentedBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}

						//patient category 5
						if(es.getPatientCategory() != null && !es.getPatientCategory().equals("")) {
							row.add(new JsonPrimitive(es.getPatientCategory()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//Floor/Nursing Station 6
						String floorNS="";
						if(es.getFloor()!=null && !es.getFloor().equals("")){
							floorNS	=	es.getFloor();
						}
						if(es.getNursinStationName()!=null && !es.getNursinStationName().equals("")){
							floorNS	=	floorNS + " / "+es.getNursinStationName();
						}
						row.add(new JsonPrimitive(floorNS));
						
						//Room/Bed 7
						String roomBed="";
						if(es.getRoomName()!=null && !es.getRoomName().equals("")){
							roomBed	=	es.getRoomName();
						}
						if(es.getBedName()!=null && !es.getBedName().equals("")){
							roomBed	=	roomBed + " / "+es.getBedName();
						}
						row.add(new JsonPrimitive(roomBed));
						
						// Pharmacy generated Date 8 
						String dateTime="";
						if(es.getGeneratedDate() != null && !es.getGeneratedDate().equals("")) {
							String date1	=	util.convertDateFormat(es.getGeneratedDate());
							dateTime		=	date1;
						}
						if(es.getGeneratedTime() != null && !es.getGeneratedTime().equals("")) {
							String time1	=	timeFormatter.format(es.getGeneratedTime());
							dateTime = dateTime+" "+time1;
						}
						row.add(new JsonPrimitive(dateTime));
						
						//DOB -Age-9
						if(es.getDob()!=null && !es.getDob().equals("")){
							row.add(new JsonPrimitive(es.getDob()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//ServiceRenderId -10
						if(es.getOrderId()!=null && !es.getOrderId().equals("")){
							row.add(new JsonPrimitive(es.getOrderId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//11
						String patCategoryId="",billingType="";
						Integer rateTypeId=0;
						EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
						if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
							rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
						}
						if(es.getPatientCategoryId()!=null && !es.getPatientCategoryId().equals("")){
							patCategoryId = es.getPatientCategoryId();
							MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "166", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCategoryId, "masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
					        if(mpmi!=null && mpmi.getBillingType()!=null) {
					        	billingType = mpmi.getBillingType();
					        }
						}
						if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) {
							row.add(new JsonPrimitive("1"));
						}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
							row.add(new JsonPrimitive("0"));
						}else{
							row.add(new JsonPrimitive("1"));//11
						}
						data.add(row);
						i--;
					}
				}
				
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out 	= 	response.getWriter();
			    out.flush();
			    if(!response.isCommitted()) {
			    	return mapping.findForward("ersuccess");
			    } else {
			    	return null;
			    }	
			} catch (JsonIOException e) {
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("ersuccess");
			}
		}
		//emergency 
		
		public ActionForward displayEmg(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			EpisodeServiceRenderedTbl bean	=	new EpisodeServiceRenderedTbl();
			String orderId					=	request.getParameter("orderID");
			String episodeId				=	request.getParameter("episodeId");
			SimpleDateFormat sdfDate		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			
			HttpSession userSession			=	request.getSession(false);
			UserProfilesTbl user			=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			ArrayList<DrugsVo> listOfIDs	=	null;
			
			ArrayList<DrugsVo>  drugsList	=	new ArrayList<DrugsVo>();
			DrugsVo	drugsVO					=	null;
			try{
				if(orderId!=null && !orderId.equals("")){
					ArrayList arrayList 			=	util.tableDetailsList("EpisodeServiceRenderedTbl", "orderId", orderId, "episodeDetailsTbl.episodeId", episodeId, "msMatServiceHeaderSpTbl.mtposMara", "NORM");
					Iterator it						=	arrayList.iterator();
					while(it.hasNext()) {
						String drugsId				=	null;
						bean						=	(EpisodeServiceRenderedTbl)it.next();
						if(bean!=null){
							int returnedQuant	=	0;
							if(bean.getPharmacyConfirmQuantity()!=null){
								returnedQuant	=	bean.getPharmacyConfirmQuantity();
							}
							if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
								if(bean.getQuantity()>(bean.getConfirmedQty()+returnedQuant)){
									if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
										drugsId	= bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();	
										if(user.getMasterLocationTbl()==null || user.getMasterStoreTbl()==null){
											request.setAttribute("status","User is not Assigned a Store");
											return mapping.findForward("displayEMG");
										}
										int pendingQuantity			=	bean.getQuantity() - (bean.getConfirmedQty()+returnedQuant);
										listOfIDs					=	util.getDrugsMaster(drugsId,user.getMasterLocationTbl().getLocationCode(),user.getMasterStoreTbl().getStoreCode());
										if(listOfIDs.size()>0){
											boolean isStock	=	false;
											DrugsVo ed	=	null;
											for(int i=listOfIDs.size()-1; i>=0;i--) {
												ed	=	(DrugsVo)listOfIDs.get(i);
												if(ed.getQuantity()!=null && ed.getQuantity()>0){
													isStock	=	true;
													drugsVO	=	new DrugsVo();
													if(ed.getPlant()!=null && !ed.getPlant().equals("")){
														drugsVO.setPlant(ed.getPlant());
													}
													if(ed.getStorageLoc()!=null && !ed.getStorageLoc().equals("")){
														drugsVO.setStorageLoc(ed.getStorageLoc());
													}
													if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
														drugsVO.setServiceRenderId(bean.getServiceRenderedId());
													}
													if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null && !bean.getMsMatServiceHeaderSpTbl().getMaterialDesc().equals("")){
														drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
													}
													if(ed.getMaterialNo()!=null && !ed.getMaterialNo().equals("")){
														drugsVO.setMaterialNo(ed.getMaterialNo());
													}
													if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
														drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
													}
													if(ed.getBatchNo()!=null && !ed.getBatchNo().equals("")){
														drugsVO.setBatchNo(ed.getBatchNo());
													}
													if(ed.getExpDate()!=null && !ed.getExpDate().equals("")){
														drugsVO.setExpDate(ed.getExpDate());
													}
													if(ed.getPrice()!=null && !ed.getPrice().equals("")){
														drugsVO.setPrice(ed.getPrice());
													}
													if(ed.getVatPer()!=null && !ed.getVatPer().equals("")){
														String vatString	=	util.getIDFromDesc("vatCode", "vatDesc", "MasterVatTbl", ed.getVatPer());
														if(vatString!=null && !vatString.equals("")){
															drugsVO.setVatPer(vatString);
														}else{
															drugsVO.setVatPer("");
														}
													}
													if(ed.getQuantity()!=null && !ed.getQuantity().equals("")){//stock
														drugsVO.setQuantity(ed.getQuantity());
														if(pendingQuantity>=ed.getQuantity().intValue()){
															drugsVO.setConfirmQty(ed.getQuantity().intValue());
														}else{
															drugsVO.setConfirmQty(pendingQuantity);
														}
														pendingQuantity	=	pendingQuantity	- ed.getQuantity().intValue();	
													}
													if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){//quant Ordered
														drugsVO.setQuantityOrdered(bean.getQuantity());
													}
													if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
														int confrmdQuant	=	bean.getConfirmedQty();
														if(bean.getPharmacyConfirmQuantity()!=null){														
															confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
														}
														drugsVO.setChangedQty(confrmdQuant);
													}
													if(bean.getReasonForChange()!=null && !bean.getReasonForChange().equals("")){
														drugsVO.setReasonForChange(bean.getReasonForChange());
													}
													if(bean.getGeneratedDate()!=null && !bean.getGeneratedDate().equals("")){
														String dateTime	=	sdfDate.format(bean.getGeneratedDate());
														drugsVO.setDate(dateTime);
													}
													if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
														drugsVO.setDescription(bean.getRemarks());
													}
													String Dosage	=	"";
													if(bean.getDosage()!=null){
														if(bean.getDosage().equals("OD")){
															Dosage	=	"1";
														}
														else if(bean.getDosage().equals("BD")){
															Dosage	=	"2";
														}
														else if(bean.getDosage().equals("TD")){
															Dosage	=	"3";
														}
														else if(bean.getDosage().equals("QD")){
															Dosage	=	"4";
														}
														else{
															Dosage	=	"5";
														}
													}
													String concatDosageDetails	=	"0";
													String dosageDetails		=	"";
													if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
														concatDosageDetails	=	bean.getDosageQuantity();
													}
													if(!Dosage.equals("")){
														if(Dosage.equals("5")){
															dosageDetails	=	concatDosageDetails+" Tab(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
														}
														else{
															dosageDetails	=	concatDosageDetails+" Tab(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
														}
													}
													if(dosageDetails!=null && !dosageDetails.equals("")){
														drugsVO.setDosageDetails(dosageDetails);
													}
													
													if(ed.getMaterialDocumentId()!=null && !ed.getMaterialDocumentId().equals("")){
														drugsVO.setMaterialDocumentId(ed.getMaterialDocumentId());
													}
													if(ed.getCompanyCode()!=null && !ed.getCompanyCode().equals("")){
														drugsVO.setCompanyCode(ed.getCompanyCode());
													}					
													if(ed.getMfgDate()!=null && !ed.getMfgDate().equals("")){
														drugsVO.setMfgDate(ed.getMfgDate());
													}
													if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
														drugsVO.setRowColor(highRiskColor);
													}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
														drugsVO.setRowColor(laslColor);
													}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("1")){
														drugsVO.setRowColor(narcoticColor);
													}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
														drugsVO.setRowColor(antiBioColor);
													}else{
														drugsVO.setRowColor("");
													}
													drugsList.add(drugsVO);
													if(pendingQuantity<=0){
														break;
													}
												}	
												
											}//end of for loop
											if(!isStock){//there is no stock
												drugsVO	=	new DrugsVo();
												if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
													drugsVO.setServiceRenderId(bean.getServiceRenderedId());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
													drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
													drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
													drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
												}
												if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
													int confrmdQuant	=	bean.getConfirmedQty();
													if(bean.getPharmacyConfirmQuantity()!=null){														
														confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
													}
													drugsVO.setChangedQty(confrmdQuant);
												}
												if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
													drugsVO.setQuantityOrdered(bean.getQuantity());
												}
												if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
													drugsVO.setDescription(bean.getRemarks());
												}
												String Dosage	=	"";
												if(bean.getDosage()!=null){
													if(bean.getDosage().equals("OD")){
														Dosage	=	"1";
													}
													else if(bean.getDosage().equals("BD")){
														Dosage	=	"2";
													}
													else if(bean.getDosage().equals("TD")){
														Dosage	=	"3";
													}
													else if(bean.getDosage().equals("QD")){
														Dosage	=	"4";
													}
													else{
														Dosage	=	"5";
													}
												}
												String concatDosageDetails	=	"0";
												String dosageDetails		=	"";
												if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
													concatDosageDetails	=	bean.getDosageQuantity();
												}
												if(!Dosage.equals("")){
													if(Dosage.equals("5")){
														dosageDetails	=	concatDosageDetails+" Tab(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
													}
													else{
														dosageDetails	=	concatDosageDetails+" Tab(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
													}
												}
												if(dosageDetails!=null && !dosageDetails.equals("")){
													drugsVO.setDosageDetails(dosageDetails);
												}
												if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
													drugsVO.setRowColor(highRiskColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
													drugsVO.setRowColor(laslColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
													drugsVO.setRowColor(narcoticColor);
												}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
													drugsVO.setRowColor(antiBioColor);
												}else{
													drugsVO.setRowColor("");
												}
												drugsList.add(drugsVO);
											}//end of stock condition
										}//end of list size if
										else{
											drugsVO	=	new DrugsVo();
											if(bean.getServiceRenderedId()!=null && !bean.getServiceRenderedId().equals("")){
												drugsVO.setServiceRenderId(bean.getServiceRenderedId());
											}
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
												drugsVO.setMaterialNo(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
											}
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){
												drugsVO.setMaterialName(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
											}
											
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!= null && !bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
												drugsVO.setGenericName(bean.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
											}
											if(bean.getConfirmedQty()!=null && !bean.getConfirmedQty().equals("")){
												int confrmdQuant	=	bean.getConfirmedQty();
												if(bean.getPharmacyConfirmQuantity()!=null){														
													confrmdQuant	=	confrmdQuant+bean.getPharmacyConfirmQuantity();
												}
												drugsVO.setChangedQty(confrmdQuant);
											}
											if(bean.getQuantity()!=null && !bean.getQuantity().equals("")){
												drugsVO.setQuantityOrdered(bean.getQuantity());
											}
											if(bean.getRemarks()!=null && !bean.getRemarks().equals("")){
												drugsVO.setDescription(bean.getRemarks());
											}
											String Dosage	=	"";
											if(bean.getDosage()!=null){
												if(bean.getDosage().equals("OD")){
													Dosage	=	"1";
												}
												else if(bean.getDosage().equals("BD")){
													Dosage	=	"2";
												}
												else if(bean.getDosage().equals("TD")){
													Dosage	=	"3";
												}
												else if(bean.getDosage().equals("QD")){
													Dosage	=	"4";
												}
												else{
													Dosage	=	"5";
												}
											}
											String concatDosageDetails	=	"0";
											String dosageDetails		=	"";
											if(bean.getDosageQuantity()!=null && !bean.getDosageQuantity().equals("")){
												concatDosageDetails	=	bean.getDosageQuantity();
											}
											if(!Dosage.equals("")){
												if(Dosage.equals("5")){
													dosageDetails	=	concatDosageDetails+" Dose(s) 1 time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom()+" - "+bean.getDosage();
												}
												else{
													dosageDetails	=	concatDosageDetails+" Dose(s) "+Dosage+" time(s) in a day for "+bean.getPharmacyDuration()+" "+bean.getDurationUom();
												}
											}
											if(dosageDetails!=null && !dosageDetails.equals("")){
												drugsVO.setDosageDetails(dosageDetails);
											}
											if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs()!=null && !bean.getMsMatServiceHeaderSpTbl().getHighlyRiskyDrugs().equals("")){
												drugsVO.setRowColor(highRiskColor);
											}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getLaslDrug()!=null && !bean.getMsMatServiceHeaderSpTbl().getLaslDrug().equals("")){
												drugsVO.setRowColor(laslColor);
											}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs()!=null && bean.getMsMatServiceHeaderSpTbl().getNarcoticsDrugs().equals("0")){
												drugsVO.setRowColor(narcoticColor);
											}else if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics()!=null && !bean.getMsMatServiceHeaderSpTbl().getRestrictedAntibiotics().equals("")){
												drugsVO.setRowColor(antiBioColor);
											}else{
												drugsVO.setRowColor("");
											}
											drugsList.add(drugsVO);
										}
									}
								}
							}
						}
					}//end of while loop
				}else{
					return mapping.findForward("failure");
				}
				
			}
			catch(Exception e){
				log.error(e);
			}
			request.setAttribute("formBeanDetails", drugsList);
			return mapping.findForward("displayEMG");	
		}
		protected ActionForward unspecified(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			return mapping.findForward("noDispatchMethod");
		}	
		
}
