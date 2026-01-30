package com.cgsl.neura.operations;

import java.awt.Color;
import java.awt.print.Book;
import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.administration.PharmacyWorkListDAO;
import com.cgsl.neura.bean.AuthorizeDetailsTbl;
import com.cgsl.neura.bean.AuthorizeHeaderTbl;
import com.cgsl.neura.bean.DrugsReturnVO;
import com.cgsl.neura.bean.DrugsVo;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterGstTaxTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterPatientcategoryTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.MasterReasonReturnTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterTitleTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.PharmacySaleGstTbl;
import com.cgsl.neura.bean.PharmacyStockIssueItemTbl;
import com.cgsl.neura.bean.RefundServiceDetailsTbl;
import com.cgsl.neura.bean.RetServiceDrugsItemTbl;
import com.cgsl.neura.bean.ReturnedServiceDrugsHeaderTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfCell;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.sun.pdfview.PDFFile;
import com.sun.pdfview.PDFPrintPage;

@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type","static-access"})
public class PharmacyStockDBAction extends DispatchAction {
	PharmacyStockDAO 		dao 			= 	new PharmacyStockDAO();
	PaymentDAO 				dao1			=	new PaymentDAO();
	PharmacyWorkListDAO 	pdao			= 	new PharmacyWorkListDAO();
	Utility util									=	Utility.getInstance();
	SimpleDateFormat sdf							=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfDB							=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf2	=	 new SimpleDateFormat("dd-MM-yyyy hh:mm aa");
	/**
	 * Fetching OPD Patient Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward fetchPatientDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try {
			PharmacyStockIssueItemTbl bean			=  	(PharmacyStockIssueItemTbl)form;
			PharStockIssueHeaderTbl	pshBean			=	new PharStockIssueHeaderTbl();
			PatientDetailsTbl pat					=	new PatientDetailsTbl();
			pat.setPatientId(request.getParameter("patientId"));
			pshBean.setPatientDetailsTbl(pat);
			EpisodeDetailsTbl ed					=	new EpisodeDetailsTbl();
			ed.setEpisodeId(request.getParameter("episodeId"));
			pshBean.setEpisodeDetailsTbl(ed);
			pshBean.setCustomerType(request.getParameter("customerType"));
			ArrayList prescribedList				=	new ArrayList();
			HttpSession userSession					=	request.getSession(false);
			UserProfilesTbl user					=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			bean 									=	dao.getPatientDetails(pshBean.getPatientDetailsTbl().getPatientId());
			request.setAttribute("formBean", bean);
			if(bean != null ) {
				prescribedList						=	dao.getPrescribedDetails(pshBean.getPatientDetailsTbl().getPatientId(),pshBean.getEpisodeDetailsTbl().getEpisodeId(),user);
				request.setAttribute("prescribedList", prescribedList);
			} else {
				request.setAttribute("status", "Clinical Record is not created for this patient");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * save Pharmacy Stock Issue
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward savePharmacyStockIssue(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat sd								=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PatientPrescribeDrugsTbl patPrescBean	=	null;
				MsMatServiceHeaderSpTbl msMatChangeSpId = 	null;
				PharStockIssueHeaderTbl	pshBean			=	null;
				PatientDetailsTbl pat					=	null;
				EpisodeDetailsTbl ed					=	null;
				MasterLocationTbl loc					=	null;
				MasterStoreTbl store					=	null;
				String locationId 						=	null;	
				String storeId 	  						=	null;
				Calendar cal 							= 	Calendar.getInstance();
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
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
				pat										=	new PatientDetailsTbl();
				if(request.getParameter("customerType").equals("ipd")) {
					PatientDetailsTbl patDet			=	null;
					pshBean								=	new PharStockIssueHeaderTbl();
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					pshBean.setGeneratedDate(resultdate);
					pshBean.setGeneratedBy(genBy);
					pshBean.setGeneratedTime(cal.getTime());
			//		pshBean.setInvoiceLinked("false");
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patDet	=	new PatientDetailsTbl();
						patDet.setPatientId(request.getParameter("patientId"));
						pshBean.setPatientDetailsTbl(patDet);
					}
					
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						ed	=	new EpisodeDetailsTbl();
						ed.setEpisodeId(request.getParameter("episodeId"));
						pshBean.setEpisodeDetailsTbl(ed);
					}
				
					if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
						locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
					}
					if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
						storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
					}
					if(storeId!=null && !storeId.equals("")){
						store	=	new MasterStoreTbl();
						store.setStoreId(Integer.parseInt(storeId));
						pshBean.setMasterStoreTbl(store);
					}
					if(locationId!=null && !locationId.equals("")){
						loc	=	new MasterLocationTbl();
						loc.setLocationId(Integer.parseInt(locationId));
						pshBean.setMasterLocationTbl(loc);
					}
					boolean saveFlag			=	false;
					String stockIssueId 		= 	null;
					synchronized (this) {
						if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
							stockIssueId 			= 	util.getCurrentRunningNumber(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}
						if(stockIssueId!=null && !stockIssueId.equals("")){
							pshBean.setStockIssueId(stockIssueId);
							saveFlag				=	dao.save(pshBean);
							if(saveFlag){
								util.updateCurrentRunningNumber(1071, year, user.getMasterServiceEntityTbl().getServiceEntityId(), stockIssueId);
							}
						}
					}
					if(saveFlag){
						PharmacyStockIssueItemTbl item			=	null;
						ArrayList list							=	new ArrayList();
						boolean flagItem						=	false;
						DrugsVo bean							=	null; 
						EpisodeServiceRenderedTbl epServ		=	null;
						if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
							int length	=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
							patPrescBean	=	new PatientPrescribeDrugsTbl();
							for(int i =1;i<=length;i++){
								String issueQtyText	=	null;
								bean	=	new DrugsVo();
								item	=	new PharmacyStockIssueItemTbl();
								epServ	=	new EpisodeServiceRenderedTbl();
								item.setPharStockIssueHeaderTbl(pshBean);
								if(request.getParameter("issueQtyText"+i)!=null && !request.getParameter("issueQtyText"+i).equals("")){
									issueQtyText	=	request.getParameter("issueQtyText"+i);
								}
								if(request.getParameter("issueQty"+i)!=null && !request.getParameter("issueQty"+i).equals("")){
								}								
								
								item.setLineItemNo(i);
								MsMatServiceHeaderSpTbl	msMatServChangMatServSpTbl	=	null;
								if(request.getParameter("pharmacyCheck"+i)!=null && !request.getParameter("pharmacyCheck"+i).equals("") && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
									if(issueQtyText!=null){
										if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
											patDet	=	new PatientDetailsTbl();
											patDet.setPatientId(request.getParameter("patientId"));
											patPrescBean.setPatientDetailsTbl(patDet);
											pshBean.setPatientDetailsTbl(patDet);
											epServ.setPatientDetailsTbl(patDet);
										}
										if(request.getParameter("reasonForChange"+i)!=null && !request.getParameter("reasonForChange"+i).equals("")){
											patPrescBean.setReasonForChange(request.getParameter("reasonForChange"+i));
											epServ.setReasonForChange(request.getParameter("reasonForChange"+i));
										}
										if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
											bean.setMaterialNo(request.getParameter("drugsId"+i));
											msMatServChangMatServSpTbl	=	new MsMatServiceHeaderSpTbl();
											msMatServChangMatServSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
											patPrescBean.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
											item.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
											epServ.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											patPrescBean.setChangeQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											epServ.setConfirmedQty(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										}
										if(request.getParameter("changedQnty"+i)!=null && !request.getParameter("changedQnty"+i).equals("")){
											epServ.setQuantityChanged(Integer.parseInt(request.getParameter("changedQnty"+i)));
											epServ.setChangeQuantity(request.getParameter("changedQnty"+i));
										}
										if(request.getParameter("issueQtyText"+i) != null && !request.getParameter("issueQtyText"+i).equals("")){
										}
										if(request.getParameter("drugQtyText"+i) != null && !request.getParameter("drugQtyText"+i).equals("")){
										}
										if(request.getParameter("drugCfrmQty"+i) != null && !request.getParameter("drugCfrmQty"+i).equals("")){
										}
										if(request.getParameter("balQty"+i) != null && !request.getParameter("balQty"+i).equals("")){
										}
										
										if(request.getParameter("issueQtyText"+i) != null && !request.getParameter("issueQtyText"+i).equals("")) {
											int issueQty	=	Integer.parseInt(request.getParameter("issueQtyText"+i));
											String drugId	=	null;
											String patId	=	null;
											if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
												drugId	=	request.getParameter("drugsId"+i);
											}
											if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
												patId	=	request.getParameter("patientId");
											}
											int cnfQnty		=	0;
											if(issueQty>0 && patId!=null && drugId!=null){
												 cnfQnty		=	dao.getIssueQty(patId,drugId);
											}
											if(cnfQnty > 0){
												epServ.setConfirmedQty(cnfQnty);
											}
										}
										
										if(request.getParameter("drugCfrmQty"+i) != null && !request.getParameter("drugCfrmQty"+i).equals("")) {
											int confirmQty		=	Integer.parseInt(request.getParameter("drugCfrmQty"+i));
											String drugId	=	null;
											String patId	=	null;
											if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
												drugId	=	request.getParameter("drugsId"+i);
												bean.setMaterialNo(drugId);
											}
											if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
												patId	=	request.getParameter("patientId");
											}
											int cnfQnty			=	dao.getIssueQty( patId,drugId);
											int retQty1			=	0;
											if(cnfQnty > 0){
												retQty1			=	confirmQty	+	cnfQnty	;
											}else{
												cnfQnty=0;
												retQty1			=	confirmQty	+	cnfQnty	;
											}
										dao.updateIssueQty(retQty1, patId, drugId,i);
										}
										
										if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
											msMatChangeSpId = new MsMatServiceHeaderSpTbl();
											msMatChangeSpId.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
											patPrescBean.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(msMatChangeSpId);
											epServ.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(msMatChangeSpId);
										}
										if(request.getParameter("drugQtyText"+i)!=null && !request.getParameter("drugQtyText"+i).equals("")){
											patPrescBean.setChangeQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
											epServ.setQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
										}
										if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
											patPrescBean.setQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
										}//drugCfrmQty
										if(request.getParameter("scheduled"+i)!=null && !request.getParameter("scheduled"+i).equals("")){
											item.setScheduled(request.getParameter("scheduled"+i));
										}
										if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
											item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
											epServ.setServicePrice(Double.parseDouble(request.getParameter("mrp"+i)));
										}
										if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
											item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
										}
										if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
											item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
										}
										if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
											item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										}
										if(request.getParameter("movementType"+i)!=null && !request.getParameter("movementType"+i).equals("")){
											bean.setMovementType(request.getParameter("movementType"+i));
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											bean.setStorageLoc(request.getParameter("storeId1"));
										}
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											bean.setPlant(request.getParameter("locationId1"));
										}
										bean.setCostCenter("C888");
										
										if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
											bean.setBatchNo(request.getParameter("batchNo"+i));
											item.setBatchNo(request.getParameter("batchNo"+i));
										}
										if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
											bean.setExpDate(request.getParameter("expDate"+i));
											item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											bean.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										}//drugCfrmQty
										
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
											item.setLocationId(locationId);
											bean.setPlant(request.getParameter("locationId1"));
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
											item.setStoreId(storeId);
											bean.setStorageLoc(request.getParameter("storeId1"));
										}
										bean.setCostCenter("C888");
										if(storeId!=null && !storeId.equals("")){
											store	=	new MasterStoreTbl();
											store.setStoreId(Integer.parseInt(storeId));
											pshBean.setMasterStoreTbl(store);
										}
										if(locationId!=null && !locationId.equals("")){
											loc	=	new MasterLocationTbl();
											loc.setLocationId(Integer.parseInt(locationId));
											pshBean.setMasterLocationTbl(loc);
										}
										if(request.getParameter("balQty"+i)!=null && !request.getParameter("balQty"+i).equals("")){
											epServ.setBalQty(Integer.parseInt(request.getParameter("balQty"+i)));
										}
										
										list.add(bean);
										flagItem= util.save(item);
										if(flagItem){
											if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
												dao.updatePharmacyIPD(epServ);
												String patId	=	epServ.getPatientDetailsTbl().getPatientId();
												String drugId	=	epServ.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
												int epiServId	=	dao.getEpisodeServiceId(patId,drugId);
												epServ.setServiceRenderedId(epiServId);
												item.setEpisodeServiceRenderedTbl(epServ);
												util.update(item);
											}
											request.setAttribute("status","Drugs Saved Successfully");
											request.setAttribute("patientId",pshBean.getPatientDetailsTbl().getPatientId());
										}
										else{
											request.setAttribute("status","Pharmacy Failed to Save");
										}
									}
									if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
										
										if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
											patDet	=	new PatientDetailsTbl();
											patDet.setPatientId(request.getParameter("patientId"));
											patPrescBean.setPatientDetailsTbl(patDet);
											pshBean.setPatientDetailsTbl(patDet);
											epServ.setPatientDetailsTbl(patDet);
										}
										if(request.getParameter("reasonForChange"+i)!=null && !request.getParameter("reasonForChange"+i).equals("")){
											patPrescBean.setReasonForChange(request.getParameter("reasonForChange"+i));
											epServ.setReasonForChange(request.getParameter("reasonForChange"+i));
										}
										if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
											bean.setMaterialNo(request.getParameter("drugsId"+i));
											msMatServChangMatServSpTbl	=	new MsMatServiceHeaderSpTbl();
											msMatServChangMatServSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
											patPrescBean.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
											item.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
											epServ.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
										}	
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											patPrescBean.setChangeQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											epServ.setConfirmedQty(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										}
										if(request.getParameter("changedQnty"+i)!=null && !request.getParameter("changedQnty"+i).equals("")){
											epServ.setQuantityChanged(Integer.parseInt(request.getParameter("changedQnty"+i)));
											epServ.setChangeQuantity(request.getParameter("changedQnty"+i));
										}
										
										if(request.getParameter("issueQtyText"+i) != null && !request.getParameter("issueQtyText"+i).equals("")) {
											int issueQty	=	Integer.parseInt(request.getParameter("issueQtyText"+i));
											String drugId	=	null;
											int cnfQnty		=	0;
											String patId	=	null;
											if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
												drugId	=	request.getParameter("drugsId"+i);
											}
											if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
												patId	=	request.getParameter("patientId");
											}
											if(issueQty>0 && patId!=null && drugId!=null){
												 cnfQnty		=	dao.getIssueQty(patId,drugId);
											}
											if(cnfQnty > 0){
												epServ.setConfirmedQty(cnfQnty);
											}
										}
										
										if(request.getParameter("drugCfrmQty"+i) != null && !request.getParameter("drugCfrmQty"+i).equals("")) {
											int confirmQty		=	Integer.parseInt(request.getParameter("drugCfrmQty"+i));
											String drugId	=	null;
											String patId	=	null;
											if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
												drugId	=	request.getParameter("drugsId"+i);
											}
											if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
												patId	=	request.getParameter("patientId");
											}
											int cnfQnty			=	dao.getIssueQty( patId,drugId);
																					
											int retQty1			=	0;
											if(cnfQnty > 0){
												retQty1			=	confirmQty	+	cnfQnty	;
											}else{
												cnfQnty=0;
												retQty1			=	confirmQty	+	cnfQnty	;
											}
											dao.updateIssueQty(retQty1, patId, drugId,i);
										}
										
										if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
											msMatChangeSpId = new MsMatServiceHeaderSpTbl();
											msMatChangeSpId.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
											patPrescBean.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(msMatChangeSpId);
											epServ.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(msMatChangeSpId);
										}
										if(request.getParameter("drugQtyText"+i)!=null && !request.getParameter("drugQtyText"+i).equals("")){
											patPrescBean.setChangeQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
											epServ.setQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
										}
										if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
											patPrescBean.setQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
										}//drugCfrmQty
										if(request.getParameter("scheduled"+i)!=null && !request.getParameter("scheduled"+i).equals("")){
											item.setScheduled(request.getParameter("scheduled"+i));
										}
										if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
											item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
											epServ.setServicePrice(Double.parseDouble(request.getParameter("mrp"+i)));
										}
										if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
											item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
										}
										if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
											item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
										}
										if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
											item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										}
										if(request.getParameter("movementType"+i)!=null && !request.getParameter("movementType"+i).equals("")){
											bean.setMovementType(request.getParameter("movementType"+i));
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											bean.setStorageLoc(request.getParameter("storeId1"));
										}
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											bean.setPlant(request.getParameter("locationId1"));
										}
										bean.setCostCenter("C888");
										
										if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
											bean.setBatchNo(request.getParameter("batchNo"+i));
											item.setBatchNo(request.getParameter("batchNo"+i));
										}
										if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
											bean.setExpDate(request.getParameter("expDate"+i));
											item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											bean.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										}//drugCfrmQty
										
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
											item.setLocationId(locationId);
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
											item.setStoreId(storeId);
										}
										if(storeId!=null && !storeId.equals("")){
											store	=	new MasterStoreTbl();
											store.setStoreId(Integer.parseInt(storeId));
											pshBean.setMasterStoreTbl(store);
										}
										if(locationId!=null && !locationId.equals("")){
											loc	=	new MasterLocationTbl();
											loc.setLocationId(Integer.parseInt(locationId));
											pshBean.setMasterLocationTbl(loc);
										}
										if(request.getParameter("balQty"+i)!=null && !request.getParameter("balQty"+i).equals("")){
											epServ.setBalQty(Integer.parseInt(request.getParameter("balQty"+i)));
										}
										list.add(bean);
										flagItem= util.save(item);
										if(flagItem){
											if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
												dao.updatePharmacyIPD(epServ);
												String drugId	=	null;
												String patId	=	null;
												if(epServ.getMsMatServiceHeaderSpTbl()!=null && !epServ.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("") && epServ.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
													drugId	=	epServ.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
												}
												if(epServ.getPatientDetailsTbl()!=null && !epServ.getPatientDetailsTbl().getPatientId().equals("") && epServ.getPatientDetailsTbl().getPatientId()!=null){
													patId	=	epServ.getPatientDetailsTbl().getPatientId();
												}
												int epiServId	=	dao.getEpisodeServiceId(patId,drugId);
												epServ.setServiceRenderedId(epiServId);
												item.setEpisodeServiceRenderedTbl(epServ);
												util.update(item);
											}
											request.setAttribute("status","Drugs Saved Successfully");
											request.setAttribute("patientId",pshBean.getPatientDetailsTbl().getPatientId());
										}
										else{
											request.setAttribute("status","Pharmacy Failed to Save");
										}
									
									}
								}//drugid changed
							}//forloop
						}
					}					
					return mapping.findForward("successIPD");
				}
				
				//Emergency 
				
				
				if(request.getParameter("customerType").equals("emg")) {
					PatientDetailsTbl patDet			=	null;
					pshBean								=	new PharStockIssueHeaderTbl();
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					pshBean.setGeneratedDate(resultdate);
					pshBean.setGeneratedBy(genBy);
					pshBean.setGeneratedTime(cal.getTime());
				//	pshBean.setInvoiceLinked("false");
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						patDet	=	new PatientDetailsTbl();
						patDet.setPatientId(request.getParameter("patientId"));
						pshBean.setPatientDetailsTbl(patDet);
					}
					
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						ed	=	new EpisodeDetailsTbl();
						ed.setEpisodeId(request.getParameter("episodeId"));
						pshBean.setEpisodeDetailsTbl(ed);
					}
				
					if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
						locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
					}
					if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
						storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
					}
					if(storeId!=null && !storeId.equals("")){
						store	=	new MasterStoreTbl();
						store.setStoreId(Integer.parseInt(storeId));
						pshBean.setMasterStoreTbl(store);
					}
					if(locationId!=null && !locationId.equals("")){
						loc	=	new MasterLocationTbl();
						loc.setLocationId(Integer.parseInt(locationId));
						pshBean.setMasterLocationTbl(loc);
					}
					
					boolean saveFlag			=	false;
					String stockIssueId 		= 	null;
					synchronized (this) {
						if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
							stockIssueId 			= 	util.getCurrentRunningNumber(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}
						if(stockIssueId!=null && !stockIssueId.equals("")){
							pshBean.setStockIssueId(stockIssueId);
							saveFlag				=	dao.save(pshBean);
							if(saveFlag){
								util.updateCurrentRunningNumber(1071, year, user.getMasterServiceEntityTbl().getServiceEntityId(), stockIssueId);
							}
						}
					}
					
					if(saveFlag){
						PharmacyStockIssueItemTbl item			=	null;
						ArrayList list							=	new ArrayList();
						boolean flagItem						=	false;
						DrugsVo bean							=	null; 
						EpisodeServiceRenderedTbl epServ		=	null;
						if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
							int length	=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
							patPrescBean	=	new PatientPrescribeDrugsTbl();
							
							for(int i =1;i<=length;i++){
								patPrescBean.setGeneratedDate(resultdate);
								patPrescBean.setGeneratedBy(genBy);
								
								String issueQtyText	=	null;
								bean	=	new DrugsVo();
								item	=	new PharmacyStockIssueItemTbl();
								epServ	=	new EpisodeServiceRenderedTbl();
								
								epServ.setGeneratedDate(resultdate);
								epServ.setGeneratedBy(genBy);
								epServ.setGeneratedTime(cal.getTime());
								
								item.setPharStockIssueHeaderTbl(pshBean);
								if(request.getParameter("issueQtyText"+i)!=null && !request.getParameter("issueQtyText"+i).equals("")){
									issueQtyText	=	request.getParameter("issueQtyText"+i);
								}
								item.setLineItemNo(i);
								MsMatServiceHeaderSpTbl	msMatServChangMatServSpTbl	=	null;
								if(request.getParameter("pharmacyCheck"+i)!=null && !request.getParameter("pharmacyCheck"+i).equals("") && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
									if(issueQtyText!=null){
										if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
											patDet	=	new PatientDetailsTbl();
											patDet.setPatientId(request.getParameter("patientId"));
											patPrescBean.setPatientDetailsTbl(patDet);
											pshBean.setPatientDetailsTbl(patDet);
											epServ.setPatientDetailsTbl(patDet);
										}
										if(request.getParameter("reasonForChange"+i)!=null && !request.getParameter("reasonForChange"+i).equals("")){
											patPrescBean.setReasonForChange(request.getParameter("reasonForChange"+i));
											epServ.setReasonForChange(request.getParameter("reasonForChange"+i));
										}
										if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
											bean.setMaterialNo(request.getParameter("drugsId"+i));
											msMatServChangMatServSpTbl	=	new MsMatServiceHeaderSpTbl();
											msMatServChangMatServSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
											patPrescBean.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
											item.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
											epServ.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											patPrescBean.setChangeQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											epServ.setConfirmedQty(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										}
										if(request.getParameter("changedQnty"+i)!=null && !request.getParameter("changedQnty"+i).equals("")){
											epServ.setQuantityChanged(Integer.parseInt(request.getParameter("changedQnty"+i)));
											epServ.setChangeQuantity(request.getParameter("changedQnty"+i));
										}
										if(request.getParameter("issueQtyText"+i) != null && !request.getParameter("issueQtyText"+i).equals("")) {
											int issueQty	=	Integer.parseInt(request.getParameter("issueQtyText"+i));
											String drugId	=	null;
											String patId	=	null;
											if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
												drugId	=	request.getParameter("drugsId"+i);
											}
											if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
												patId	=	request.getParameter("patientId");
											}
											int cnfQnty		=	0;
											if(issueQty>0 && patId!=null && drugId!=null){
												 cnfQnty		=	dao.getIssueQty( patId,drugId);
											}
											if(cnfQnty > 0){
												epServ.setConfirmedQty(cnfQnty);
											}
										}
										
										if(request.getParameter("drugCfrmQty"+i) != null && !request.getParameter("drugCfrmQty"+i).equals("")) {
											int confirmQty		=	Integer.parseInt(request.getParameter("drugCfrmQty"+i));
											String drugId	=	null;
											String patId	=	null;
											if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
												drugId	=	request.getParameter("drugsId"+i);
												bean.setMaterialNo(drugId);
											}
											if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
												patId	=	request.getParameter("patientId");
											}
											int cnfQnty			=	dao.getIssueQty( patId,drugId);
											int retQty1			=	0;
											if(cnfQnty > 0){
												retQty1			=	confirmQty	+	cnfQnty	;
											}else{
												cnfQnty=0;
												retQty1			=	confirmQty	+	cnfQnty	;
											}
											dao.updateIssueQty(retQty1, patId, drugId,i);
										}
										
										if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
											msMatChangeSpId = new MsMatServiceHeaderSpTbl();
											msMatChangeSpId.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
											patPrescBean.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(msMatChangeSpId);
											epServ.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(msMatChangeSpId);
										}
										if(request.getParameter("drugQtyText"+i)!=null && !request.getParameter("drugQtyText"+i).equals("")){
											patPrescBean.setChangeQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
											epServ.setQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
										}
										if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
											patPrescBean.setQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
										}//drugCfrmQty
										if(request.getParameter("scheduled"+i)!=null && !request.getParameter("scheduled"+i).equals("")){
											item.setScheduled(request.getParameter("scheduled"+i));
										}
										if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
											item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
											epServ.setServicePrice(Double.parseDouble(request.getParameter("mrp"+i)));
										}
										if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
											item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
										}
										if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
											item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
										}
										if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
											item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										}
										if(request.getParameter("movementType"+i)!=null && !request.getParameter("movementType"+i).equals("")){
											bean.setMovementType(request.getParameter("movementType"+i));
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											bean.setStorageLoc(request.getParameter("storeId1"));
										}
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											bean.setPlant(request.getParameter("locationId1"));
										}
										bean.setCostCenter("C888");
										if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
											bean.setBatchNo(request.getParameter("batchNo"+i));
											item.setBatchNo(request.getParameter("batchNo"+i));
										}
										if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
											bean.setExpDate(request.getParameter("expDate"+i));
											item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											bean.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										}//drugCfrmQty
										
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
											item.setLocationId(locationId);
											bean.setPlant(request.getParameter("locationId1"));
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
											item.setStoreId(storeId);
											bean.setStorageLoc(request.getParameter("storeId1"));
										}
										bean.setCostCenter("C888");
										if(storeId!=null && !storeId.equals("")){
											store	=	new MasterStoreTbl();
											store.setStoreId(Integer.parseInt(storeId));
											pshBean.setMasterStoreTbl(store);
										}
										if(locationId!=null && !locationId.equals("")){
											loc	=	new MasterLocationTbl();
											loc.setLocationId(Integer.parseInt(locationId));
											pshBean.setMasterLocationTbl(loc);
										}
										if(request.getParameter("balQty"+i)!=null && !request.getParameter("balQty"+i).equals("")){
											epServ.setBalQty(Integer.parseInt(request.getParameter("balQty"+i)));
										}
										list.add(bean);
										flagItem= util.save(item);
										if(flagItem){
											if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
												dao.updatePharmacyIPD(epServ);
												String patId	=	epServ.getPatientDetailsTbl().getPatientId();
												String drugId	=	epServ.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
												int epiServId	=	dao.getEpisodeServiceId(patId,drugId);
												epServ.setServiceRenderedId(epiServId);
												item.setEpisodeServiceRenderedTbl(epServ);
												util.update(item);
											}
											request.setAttribute("status","Drugs Saved Successfully");
											request.setAttribute("patientId",pshBean.getPatientDetailsTbl().getPatientId());
										}
										else{
											request.setAttribute("status","Pharmacy Failed to Save");
										}
									}
									if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
										if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
											patDet	=	new PatientDetailsTbl();
											patDet.setPatientId(request.getParameter("patientId"));
											patPrescBean.setPatientDetailsTbl(patDet);
											pshBean.setPatientDetailsTbl(patDet);
											epServ.setPatientDetailsTbl(patDet);
										}
										if(request.getParameter("reasonForChange"+i)!=null && !request.getParameter("reasonForChange"+i).equals("")){
											patPrescBean.setReasonForChange(request.getParameter("reasonForChange"+i));
											epServ.setReasonForChange(request.getParameter("reasonForChange"+i));
										}
										if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
											bean.setMaterialNo(request.getParameter("drugsId"+i));
											msMatServChangMatServSpTbl	=	new MsMatServiceHeaderSpTbl();
											msMatServChangMatServSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
											patPrescBean.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
											item.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
											epServ.setMsMatServiceHeaderSpTbl(msMatServChangMatServSpTbl);
										}	
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											patPrescBean.setChangeQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											epServ.setConfirmedQty(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										}
										if(request.getParameter("changedQnty"+i)!=null && !request.getParameter("changedQnty"+i).equals("")){
											epServ.setQuantityChanged(Integer.parseInt(request.getParameter("changedQnty"+i)));
											epServ.setChangeQuantity(request.getParameter("changedQnty"+i));
										}
										if(request.getParameter("issueQtyText"+i) != null && !request.getParameter("issueQtyText"+i).equals("")) {
											String drugId	=	null;
											String patId	=	null;
											if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
												drugId	=	request.getParameter("drugsId"+i);
											}
											if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
												patId	=	request.getParameter("patientId");
											}
											int cnfQnty		=	dao.getIssueQty( patId,drugId);
											if(cnfQnty > 0){
												epServ.setQuantityChanged(cnfQnty);
											}
										}
										
										if(request.getParameter("drugCfrmQty"+i) != null && !request.getParameter("drugCfrmQty"+i).equals("")) {
											int confirmQty		=	Integer.parseInt(request.getParameter("drugCfrmQty"+i));
											String drugId	=	null;
											String patId	=	null;
											if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
												drugId	=	request.getParameter("drugsId"+i);
											}
											if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
												patId	=	request.getParameter("patientId");
											}
											int cnfQnty			=	dao.getIssueQty( patId,drugId);
																					
											int retQty1			=	0;
											if(cnfQnty > 0){
												retQty1			=	confirmQty	+	cnfQnty	;
											}else{
												cnfQnty=0;
												retQty1			=	confirmQty	+	cnfQnty	;
											}
											dao.updateIssueQty(retQty1, patId, drugId,i);
										}
										
										if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
											msMatChangeSpId = new MsMatServiceHeaderSpTbl();
											msMatChangeSpId.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
											patPrescBean.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(msMatChangeSpId);
											epServ.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(msMatChangeSpId);
										}
										if(request.getParameter("drugQtyText"+i)!=null && !request.getParameter("drugQtyText"+i).equals("")){
											patPrescBean.setChangeQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
											epServ.setQuantity(Integer.parseInt(request.getParameter("drugQtyText"+i)));
										}
										if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
											patPrescBean.setQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
										}//drugCfrmQty
										if(request.getParameter("scheduled"+i)!=null && !request.getParameter("scheduled"+i).equals("")){
											item.setScheduled(request.getParameter("scheduled"+i));
										}
										if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
											item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
											epServ.setServicePrice(Double.parseDouble(request.getParameter("mrp"+i)));
										}
										if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
											item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
										}
										if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
											item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
										}
										if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
											item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										}
										if(request.getParameter("movementType"+i)!=null && !request.getParameter("movementType"+i).equals("")){
											bean.setMovementType(request.getParameter("movementType"+i));
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											bean.setStorageLoc(request.getParameter("storeId1"));
										}
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											bean.setPlant(request.getParameter("locationId1"));
										}
										bean.setCostCenter("C888");
										
										if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
											bean.setBatchNo(request.getParameter("batchNo"+i));
											item.setBatchNo(request.getParameter("batchNo"+i));
										}
										if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
											bean.setExpDate(request.getParameter("expDate"+i));
											item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											bean.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										}//drugCfrmQty
										
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
											item.setLocationId(locationId);
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
											item.setStoreId(storeId);
										}
										if(storeId!=null && !storeId.equals("")){
											store	=	new MasterStoreTbl();
											store.setStoreId(Integer.parseInt(storeId));
											pshBean.setMasterStoreTbl(store);
										}
										if(locationId!=null && !locationId.equals("")){
											loc	=	new MasterLocationTbl();
											loc.setLocationId(Integer.parseInt(locationId));
											pshBean.setMasterLocationTbl(loc);
										}
										if(request.getParameter("balQty"+i)!=null && !request.getParameter("balQty"+i).equals("")){
											epServ.setBalQty(Integer.parseInt(request.getParameter("balQty"+i)));
										}
										list.add(bean);
										flagItem= util.save(item);//coments 
										if(flagItem){
											if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
												dao.updatePharmacyIPD(epServ);
												String drugId	=	null;
												String patId	=	null;
												if(epServ.getMsMatServiceHeaderSpTbl()!=null && !epServ.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("") && epServ.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
													drugId	=	epServ.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
												}
												if(epServ.getPatientDetailsTbl()!=null && !epServ.getPatientDetailsTbl().getPatientId().equals("") && epServ.getPatientDetailsTbl().getPatientId()!=null){
													patId	=	epServ.getPatientDetailsTbl().getPatientId();
												}
												int epiServId	=	dao.getEpisodeServiceId(patId,drugId);
												epServ.setServiceRenderedId(epiServId);
												item.setEpisodeServiceRenderedTbl(epServ);
												util.update(item);
											}
											request.setAttribute("status","Drugs Saved Successfully");
											request.setAttribute("patientId",pshBean.getPatientDetailsTbl().getPatientId());
										}
										else{
											request.setAttribute("status","Pharmacy Failed to Save");
										}
									
									}
								}//drugid changed
							}//forloop
						}
					}					
					return mapping.findForward("successEMG");
				}
				
				//end Emergency
				if(request.getParameter("customerType").equals("opd")) {}
				request.setAttribute("buttonText", new String("bill"));
				request.setAttribute("printPatientId",pat.getPatientId());
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * save Pharmacy Stock Issue for EMG
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward savePharmacyStockIssueForEMG(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat sd								=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PharStockIssueHeaderTbl	head			=	null;
				PharmacyStockIssueItemTbl item			=	null;
				PatientDetailsTbl pat					=	null;
				EpisodeDetailsTbl ed					=	null;
				MasterLocationTbl loc					=	null;
				MasterStoreTbl store					=	null;
				String locationId 						=	null;	
				String storeId 	  						=	null;
				MsMatServiceHeaderSpTbl matSp			=	null;
				MsMatServiceHeaderSpTbl	ChangMatSpTbl	=	null;
				ArrayList	itemList					=	null;
				boolean extraQuantFlag					=	false;
				
				Calendar cal 							= 	Calendar.getInstance();
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 						=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 				=	new java.util.Date(serverTime);
				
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
				
				if(request.getParameter("customerType").equals("emg")) {
					if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
						if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
							int length		=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
							itemList		=	new ArrayList();
							EpisodeServiceRenderedTbl	eps	=	null;
							DrugsVo	drugsVo					=	null;
							ArrayList drugList				=	null;
							int totIssuedQty				=	0;
							Integer reqQuant				=	0;
							for(int i =1;i<=length;i++){
								if(request.getParameter("pharmacyCheck"+i)!=null && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
									eps					=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderId"+i)), 0);
									drugsVo				=	new DrugsVo();
									drugList			=	new ArrayList();
									totIssuedQty		=	0;
									reqQuant			=	0;
									item				=	new PharmacyStockIssueItemTbl();
									
									item.setLineItemNo(i);
									if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
										eps.setServicePrice(Double.parseDouble(request.getParameter("mrp"+i)));
										item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
									}
									if(eps.getConfirmedQty()!=null){
										totIssuedQty	=	eps.getConfirmedQty();
									}
									if(eps.getQuantity()!=null){
										reqQuant	=	eps.getQuantity();
									}
									if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
										totIssuedQty	=	totIssuedQty+Integer.parseInt(request.getParameter("drugCfrmQty"+i));
										eps.setConfirmedQty(totIssuedQty);
									}
									if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
										if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
											matSp	=	new MsMatServiceHeaderSpTbl();//original Drug Ordered
											matSp.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
											ChangMatSpTbl	=	new MsMatServiceHeaderSpTbl();
											ChangMatSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
											eps.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
											eps.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(matSp);
											item.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
										}else{
											matSp	=	new MsMatServiceHeaderSpTbl();
											matSp.setMaterialServiceSpId(request.getParameter("drugsId"+i));
											item.setMsMatServiceHeaderSpTbl(matSp);
										}
										drugsVo.setMaterialNo(request.getParameter("drugsId"+i));
									}
									if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
										item.setBatchNo(request.getParameter("batchNo"+i));
										drugsVo.setBatchNo(request.getParameter("batchNo"+i));
									}
									if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
										item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
									}
									if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
										item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
										drugsVo.setExpDate(request.getParameter("expDate"+i));
									}
									if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
										item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
									}
									if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
										item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
									}
									if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
										item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
									}
									if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
										item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
									}
									if(request.getParameter("vatAmt"+i)!=null && !request.getParameter("vatAmt"+i).equals("")){
										item.setVatAmt(Double.parseDouble(request.getParameter("vatAmt"+i)));
									}
									if(request.getParameter("locationId"+i)!=null && !request.getParameter("locationId"+i).equals("")){
										drugsVo.setPlant(request.getParameter("locationId"+i));
									}
									if(request.getParameter("storeId"+i)!=null && !request.getParameter("storeId"+i).equals("")){
										drugsVo.setStorageLoc(request.getParameter("storeId"+i));
									}
									drugsVo.setPatientId(eps.getPatientDetailsTbl().getPatientId());
									String costCenter	=	util.getCostCenter().trim();
									drugsVo.setCostCenter(costCenter);
									drugsVo.setMovementType("");
									
									item.setReturnQuantity(0);
									item.setReturnFlag((byte)0);
									item.setEpisodeServiceRenderedTbl(eps);
									item.setDiscAmt(0.00);
									synchronized (this) {
										String dispatchedQuant	=	util.getIDFromDesc("serviceRenderedId", "confirmedQty", "EpisodeServiceRenderedTbl", request.getParameter("serviceRenderId"+i));	
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											totIssuedQty	=	Integer.parseInt(dispatchedQuant)+Integer.parseInt(request.getParameter("drugCfrmQty"+i));
											eps.setConfirmedQty(totIssuedQty);
											drugsVo.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											eps.setServiceAvail((byte)1);
										}
										if(reqQuant.intValue()>=totIssuedQty){
											drugList.add(drugsVo);//for stock Reduction
											String materialNo	= 	dao.saveDrugsReduction(drugList);
											if(materialNo!=null && !materialNo.equals("")){
												util.update(eps);
												itemList.add(item);
											}
										}else{
											extraQuantFlag		=	true;
										}
										drugList.clear();
									}
								}//end of checkbox cond
							}//end of for loop
						}	
						if(itemList!=null && itemList.size()>0){
							boolean saveFlag	=	false;
							head				=	new PharStockIssueHeaderTbl();
							if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								pat	=	new PatientDetailsTbl();
								pat.setPatientId(request.getParameter("patientId"));
								head.setPatientDetailsTbl(pat);
							}
							if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
								ed	=	new EpisodeDetailsTbl();
								ed.setEpisodeId(request.getParameter("episodeId"));
								head.setEpisodeDetailsTbl(ed);
							}
							if(request.getParameter("customerType")!=null && !request.getParameter("customerType").equals("")){
								head.setCustomerType(request.getParameter("customerType"));
							}
							
							if(request.getParameter("prescribedBy")!=null && !request.getParameter("prescribedBy").equals("")){
								head.setPrescribedBy(request.getParameter("prescribedBy"));
							}
							head.setGeneratedDate(resultdate);
							head.setGeneratedBy(genBy);
							head.setGeneratedTime(cal.getTime());
					//		head.setInvoiceLinked("false");
							if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
								locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
								if(locationId!=null && !locationId.equals("")){
									loc	=	new MasterLocationTbl();
									loc.setLocationId(Integer.parseInt(locationId));
									head.setMasterLocationTbl(loc);
								}
							}else{
								head.setMasterLocationTbl(user.getMasterLocationTbl());
							}
							if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
								storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
								if(storeId!=null && !storeId.equals("")){
									store	=	new MasterStoreTbl();
									store.setStoreId(Integer.parseInt(storeId));
									head.setMasterStoreTbl(store);
								}
							}else{
								head.setMasterStoreTbl(user.getMasterStoreTbl());
							}
							
							synchronized (this) {
								String stockIssueId 		= 	null;
								if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
									stockIssueId 			= 	util.getCurrentRunningNumberAndUpdateWithYear(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
								}
								if(stockIssueId!=null && !stockIssueId.equals("")){
									head.setStockIssueId(stockIssueId);
									saveFlag				=	dao.save(head);
									if(saveFlag){
										Iterator itemIt		=	itemList.iterator();
										PharmacyStockIssueItemTbl	itemBean		=	null;
										while(itemIt.hasNext()){
											itemBean	=	(PharmacyStockIssueItemTbl)itemIt.next();
											itemBean.setPharStockIssueHeaderTbl(head);
											util.save(itemBean);
										}
										
										ArrayList itemPrintList	=	util.tableDetailsList("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId", stockIssueId, "", "", "", "");
										String pdfId = dao.printForIPDPharmacyStockIssue(request.getParameter("patientId"),stockIssueId, request.getParameter("episodeId"),itemPrintList,resultdate, request);
										request.setAttribute("pdfId", pdfId);
										itemPrintList.clear();
										if(extraQuantFlag){
											request.setAttribute("status","Drugs Issued Successfully But Still Someone was also issuing.");
										}else{
											request.setAttribute("status","Drugs Issued Successfully");
										}
									}else{
										request.setAttribute("status","Failure To Issue Data");
									}
								}
							}
						}else{
							request.setAttribute("status","No Drugs To Issue");
						}
						return mapping.findForward("successEMG");
					}else{
						request.setAttribute("status","Failure in Processing Request");
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("successEMG");
	}
	/**
	 * save Pharmacy Stock Issue for IPD
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward savePharmacyStockIssueForIPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat sd								=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean medicalDischargeFlag = false;
				String episodeId						=	"";
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					medicalDischargeFlag = dao.checkMedicalDischargeStatus(episodeId);
				}
				if(medicalDischargeFlag){
					request.setAttribute("status","Medical Discharge has been done for this patient, so you cannot issue the Drug(s).");
				}else{
					PharStockIssueHeaderTbl	head			=	null;
					PharmacyStockIssueItemTbl item			=	null;
					PatientDetailsTbl pat					=	null;
					EpisodeDetailsTbl ed					=	null;
					MasterLocationTbl loc					=	null;
					MasterStoreTbl store					=	null;
					MsMatServiceHeaderSpTbl matSp			=	null;
					MsMatServiceHeaderSpTbl	ChangMatSpTbl	=	null;
					ArrayList	itemList					=	null;
					PharmacySaleGstTbl psg					=	null;
					PharmacySaleGstTbl psgt					=	null;
					boolean extraQuantFlag					=	false;
					int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
					String patientId						=	"";
					long serverTime 						=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 				=	new java.util.Date(serverTime);
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy				=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					if(user!=null){
				     }
					int locationId = 0;
					int storeId = 0;
					Double totalAmt = 0d;
					if(request.getParameter("customerType").equals("ipd")) {
						if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
							if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
								int length		=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
								itemList		=	new ArrayList();
								EpisodeServiceRenderedTbl	eps	=	null;
								DrugsVo	drugsVo					=	null;
								ArrayList drugList				=	null;
								int totIssuedQty				=	0;
								Integer reqQuant				=	0;
								for(int i =1;i<=length;i++){
									if(request.getParameter("pharmacyCheck"+i)!=null && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
										eps				=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderId"+i)), 0);
										drugsVo			=	new DrugsVo();
										drugList		=	new ArrayList();
										totIssuedQty	=	0;
										reqQuant		=	0;
										item			=	new PharmacyStockIssueItemTbl();
										
										item.setLineItemNo(i);
										if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
											eps.setServicePrice(Double.parseDouble(request.getParameter("mrp"+i)));
											item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
										}
										if(eps.getConfirmedQty()!=null){
											totIssuedQty	=	eps.getConfirmedQty();
										}
										if(eps.getQuantity()!=null){
											reqQuant	=	eps.getQuantity();
										}
										if(request.getParameter("drugName"+i)!=null && !request.getParameter("drugName"+i).equals("")){
											eps.setServiceAlias(request.getParameter("drugName"+i));
										}
										if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
											if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
												matSp	=	new MsMatServiceHeaderSpTbl();//original Drug Ordered
												matSp.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
												ChangMatSpTbl	=	new MsMatServiceHeaderSpTbl();
												ChangMatSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
												eps.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
												eps.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(matSp);
												item.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
											}else{
												matSp	=	new MsMatServiceHeaderSpTbl();
												matSp.setMaterialServiceSpId(request.getParameter("drugsId"+i));
												item.setMsMatServiceHeaderSpTbl(matSp);
											}
											drugsVo.setMaterialNo(request.getParameter("drugsId"+i));
										}
										if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
											item.setBatchNo(request.getParameter("batchNo"+i));
											drugsVo.setBatchNo(request.getParameter("batchNo"+i));
										}
										if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
											item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
										}
										if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
											item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
											drugsVo.setExpDate(request.getParameter("expDate"+i));
										}
										if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											item.setRemainingQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										}
										if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
											totalAmt = totalAmt+Double.parseDouble(request.getParameter("drugAmount"+i));
											item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										}
										if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
											item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
										}
										if(request.getParameter("vatAmt"+i)!=null && !request.getParameter("vatAmt"+i).equals("")){
											item.setVatAmt(Double.parseDouble(request.getParameter("vatAmt"+i)));
										}
										if(request.getParameter("locationId"+i)!=null && !request.getParameter("locationId"+i).equals("")){
											locationId = Integer.parseInt(request.getParameter("locationId"+i));
											drugsVo.setPlant(request.getParameter("locationId"+i));
										}
										/*if(request.getParameter("StoreID"+i)!=null && !request.getParameter("StoreID"+i).equals("")){
											if(request.getParameter("storeId"+i)!=null && !request.getParameter("storeId"+i).equals("")){
												storeId = Integer.parseInt(request.getParameter("storeId"+i));
												store	=	new MasterStoreTbl();
												store.setStoreId(storeId);
												eps.setMasterStoreTbl(store);
											//	eps.setBillDisplay(storeId);
												drugsVo.setStorageLoc(request.getParameter("storeId"+i));
											}				
											}*/
										if(request.getParameter("storeId"+i)!=null && !request.getParameter("storeId"+i).equals("")){
											storeId = Integer.parseInt(request.getParameter("storeId"+i));
											store	=	new MasterStoreTbl();
											store.setStoreId(storeId);
											eps.setMasterStoreTbl(store);
											drugsVo.setStorageLoc(request.getParameter("storeId"+i));
										}
										drugsVo.setPatientId(eps.getPatientDetailsTbl().getPatientId());
										String costCenter	=	util.getCostCenter().trim();
										drugsVo.setCostCenter(costCenter);
										drugsVo.setMovementType("");
										
										item.setReturnQuantity(0);
										item.setReturnFlag((byte)0);
										item.setTotalReturnFlag((byte)0);
										item.setEpisodeServiceRenderedTbl(eps); // anil
										 
										item.setDiscAmt(0.00);
										psg= new PharmacySaleGstTbl();
										if(request.getParameter("unitPriceWithoutGst"+i)!=null && !request.getParameter("unitPriceWithoutGst"+i).equals("")){
											item.setRateWiseAmt(Double.parseDouble(request.getParameter("unitPriceWithoutGst"+i)));
											psg.setRateWithOutGst(Double.parseDouble(request.getParameter("unitPriceWithoutGst"+i)));
										}
										
										if(request.getParameter("cgId"+i)!=null && !request.getParameter("cgId"+i).equals("")){
											MasterGstTaxTbl cgst= new MasterGstTaxTbl();
											cgst.setGstTaxId(Integer.parseInt(request.getParameter("cgId"+i)));
											item.setCgstTaxId(cgst);
											psg.setCgstTaxId(cgst);
										}
										if(request.getParameter("sgId"+i)!=null && !request.getParameter("sgId"+i).equals("")){
											MasterGstTaxTbl sgst= new MasterGstTaxTbl();
											sgst.setGstTaxId(Integer.parseInt(request.getParameter("sgId"+i)));
											item.setSgstTaxId(sgst);
											psg.setSgstTaxId(sgst);
										}
										if(request.getParameter("igId"+i)!=null && !request.getParameter("igId"+i).equals("")){
											MasterGstTaxTbl igst= new MasterGstTaxTbl();
											igst.setGstTaxId(Integer.parseInt(request.getParameter("igId"+i)));
											item.setIgstTaxId(igst);
											psg.setIgstTaxId(igst);
										}
										if(request.getParameter("cgAmt"+i)!=null && !request.getParameter("cgAmt"+i).equals("")){
											item.setCgstItemAmt(Double.parseDouble(request.getParameter("cgAmt"+i)));
											psg.setCgstItemAmt(Double.parseDouble(request.getParameter("cgAmt"+i)));
										}
										if(request.getParameter("sgAmt"+i)!=null && !request.getParameter("sgAmt"+i).equals("")){
											item.setSgstItemAmt(Double.parseDouble(request.getParameter("sgAmt"+i)));
											psg.setSgstItemAmt(Double.parseDouble(request.getParameter("sgAmt"+i)));											
										}
										if(request.getParameter("igAmt"+i)!=null && !request.getParameter("igAmt"+i).equals("")){
											item.setIgstItemAmt(Double.parseDouble(request.getParameter("igAmt"+i)));
											psg.setIgstItemAmt(Double.parseDouble(request.getParameter("igAmt"+i)));
										}
										if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
											pat	=	new PatientDetailsTbl();
											patientId = request.getParameter("patientId");
											pat.setPatientId(patientId);
											psg.setPatientDetailsTbl(pat);
										}
										if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
											ed	=	new EpisodeDetailsTbl();
											episodeId = request.getParameter("episodeId");
											ed.setEpisodeId(episodeId);
											psg.setEpisodeDetailsTbl(ed);
										}
										psg.setCaptureFrom("IP Phamacy Issue");
										Integer id = util.saveForID(psg);
										synchronized (this) {
											String dispatchedQuant	=	util.getIDFromDesc("serviceRenderedId", "confirmedQty", "EpisodeServiceRenderedTbl", request.getParameter("serviceRenderId"+i));	
											if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
												totIssuedQty	=	Integer.parseInt(dispatchedQuant)+Integer.parseInt(request.getParameter("drugCfrmQty"+i));
												eps.setConfirmedQty(totIssuedQty);
												drugsVo.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
												eps.setServiceAvail((byte)1);
												if(id!=null && !id.equals("")){
													psgt = new PharmacySaleGstTbl();
													psgt.setPharSaleGstId(id);
													eps.setPharmacySaleGstTbl(psgt);
												}
											}
											if(reqQuant.intValue()>=totIssuedQty){
												drugList.add(drugsVo);//for stock Reduction
												String materialNo	= 	dao.saveDrugsReduction(drugList);
												if(materialNo!=null && !materialNo.equals("")){
													util.update(eps);
													itemList.add(item);
												}
												
											}else{
												extraQuantFlag		=	true;
											}
											drugList.clear();
										}
									}//end of checkbox cond
								}//end of for loop
							}	
							if(itemList!=null && itemList.size()>0){
								boolean saveFlag	=	false;
								head				=	new PharStockIssueHeaderTbl();
								if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
									pat	=	new PatientDetailsTbl();
									patientId = request.getParameter("patientId");
									pat.setPatientId(patientId);
									head.setPatientDetailsTbl(pat);
									psg.setPatientDetailsTbl(pat);
								}
								if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
									ed	=	new EpisodeDetailsTbl();
									episodeId = request.getParameter("episodeId");
									ed.setEpisodeId(episodeId);
									head.setEpisodeDetailsTbl(ed);
									psg.setEpisodeDetailsTbl(ed);
								}
								if(request.getParameter("customerType")!=null && !request.getParameter("customerType").equals("")){
									head.setCustomerType(request.getParameter("customerType"));
								}
								if(request.getParameter("prescribedBy")!=null && !request.getParameter("prescribedBy").equals("")){
									head.setPrescribedBy(request.getParameter("prescribedBy"));
								}
								head.setGeneratedDate(resultdate);
								head.setGeneratedBy(genBy);
								head.setGeneratedTime(resultdate);
								head.setCancelFlag("0");
								head.setIpAddress(util.getClientIpAddress(request));
								head.setTotalAmount(totalAmt);
						//		head.setInvoiceLinked("false");
								if(locationId>0){
									loc	=	new MasterLocationTbl();
									loc.setLocationId(locationId);
									head.setMasterLocationTbl(loc);
								}else{
									head.setMasterLocationTbl(user.getMasterLocationTbl());
								}
								if(storeId>0){
									store	=	new MasterStoreTbl();
									store.setStoreId(storeId);
									head.setMasterStoreTbl(store);
								}else{
									head.setMasterStoreTbl(user.getMasterStoreTbl());
								}
								if(request.getParameter("gstTot")!=null && !request.getParameter("gstTot").equals("")){
									head.setGstTotAmt(Double.parseDouble(request.getParameter("gstTot")));
								}
								head.setGstFlag("1");
								
								synchronized (this) {
									String stockIssueId 		= 	null;
									if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
										stockIssueId 			= 	util.getCurrentRunningNumberAndUpdateWithYear(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
									}
									if(stockIssueId!=null && !stockIssueId.equals("")){
										head.setStockIssueId(stockIssueId);
										saveFlag				=	util.save(head);
										if(saveFlag){
											Iterator itemIt		=	itemList.iterator();
											PharmacyStockIssueItemTbl	itemBean		=	null;
											while(itemIt.hasNext()){
												itemBean	=	(PharmacyStockIssueItemTbl)itemIt.next();
												itemBean.setPharStockIssueHeaderTbl(head);
												util.save(itemBean);
											}
											
											ArrayList itemPrintList	=	util.tableDetailsList("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId", stockIssueId, "", "", "", "");
											request.setAttribute("itemList", itemPrintList);
											String pdfId = dao.printForIPDPharmacyStockIssue(patientId,stockIssueId, episodeId,itemPrintList,resultdate, request);
											request.setAttribute("pdfId", pdfId);
											//added by varshini
											String pdfId1 = dao.printBillForIPD(stockIssueId, genBy,episodeId , request.getRealPath("/"),request);
											String pdfId2 = dao.printBillForIPDwithoutLogo(stockIssueId, genBy,episodeId , request.getRealPath("/"));
											request.setAttribute("pdfId1", pdfId1);
											request.setAttribute("pdfId2", pdfId2);
											if(extraQuantFlag){
												request.setAttribute("status","Drugs Issued Successfully But Still Someone was also issuing.");
											}else{
												request.setAttribute("status","Drugs Issued Successfully");
											}
										}else{
											request.setAttribute("status","Failure To Issue Data");
										}
									}
								}
							}else{
								request.setAttribute("status","No Drugs To Issue");
							}
							return mapping.findForward("successIPD");
						}else{
							request.setAttribute("status","Failure in Processing Request");
						}
					}//IPD FLAG
				}//Medical Discharge Flag
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("successIPD");
	}
	
	/**
	 * save Pharmacy Stock Issue for OPD
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward savePharmacyStockIssueForOPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat sd								=	new SimpleDateFormat("dd/MM/yyyy");
	
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PatientPrescribeDrugsTbl patPrescBean	=	null;
				EpisodeServiceRenderedTbl  epsrv        =   null;
				PharStockIssueHeaderTbl	head			=	null;
				PatientPaymentHeaderTbl phBean			= 	null;
				PatientDetailsTbl pat					=	null;
				EpisodeDetailsTbl ed					=	null;
				PaymentDetailsTbl pdBean				=	new PaymentDetailsTbl();
				MasterPaymentModeTbl payMode			=	null;
				MasterLocationTbl loc					=	null;
				MasterStoreTbl store					=	null;
				String locationId 						=	null;	
				String storeId 	  						=	null;
				String patientId						=	"";
				String payerName 						= 	"";
				String episodeId							=	"";
				Double totAmt							= 	0.00;
				Double discAmount					    = 	0.00;
				Double gstAmount						= 	0.00;
				String patientname						=	request.getParameter("patientName");	
				pdBean.setPatientName(patientname);
				String prescribedBy         			= 	request.getParameter("prescribedBy");
				pdBean.setGeneratedBy(prescribedBy);
				
				
				Calendar cal 							= 	Calendar.getInstance();
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				String authId								=	"";
				Double authAmount							= 	0.00;
				String EmpCode                              =   "";
				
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
				if(user!=null){
			   	EmpCode=user.getEmpDetailsTbl().getEmpCode();
			    }
				if(request.getParameter("customerType").equals("opd")) {
					head						=	new PharStockIssueHeaderTbl();
					phBean 						= 	new PatientPaymentHeaderTbl(); 
					ed							=	new EpisodeDetailsTbl();
					patPrescBean 				=	new PatientPrescribeDrugsTbl();
					epsrv 						=   new EpisodeServiceRenderedTbl();
						patientId						=	request.getParameter("patientId");
						episodeId						=	request.getParameter("episodeId");
						PatientDetailsTbl patId			=	new PatientDetailsTbl();
						EpisodeDetailsTbl epdId			=	new EpisodeDetailsTbl();
						patId.setPatientId(patientId);
						epdId.setEpisodeId(episodeId);
						
					if(request.getParameter("pName")!=null && !request.getParameter("pName").equals("")){
						payerName = request.getParameter("pName");
					}
				//	head.setInvoiceLinked("false");
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						pat	=	 (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", request.getParameter("patientId"), 0, 0l);
						head.setPatientDetailsTbl(pat);
						phBean.setPatientDetailsTbl(pat);
						pdBean.setPatientDetailsTbl(pat);
						patientId	=	request.getParameter("patientId");
					}
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						ed	=	 (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", request.getParameter("episodeId"), 0, 0l);
						head.setEpisodeDetailsTbl(ed);
						phBean.setEpisodeDetailsTbl(ed);
						pdBean.setEpisodeDetailsTbl(ed);
					}
					if(request.getParameter("customerType")!=null && !request.getParameter("customerType").equals("")){
						head.setCustomerType(request.getParameter("customerType"));
					}
					
					if(request.getParameter("prescribedBy")!=null && !request.getParameter("prescribedBy").equals("")){
						head.setPrescribedBy(request.getParameter("prescribedBy"));
						
					}
				/*	if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
						EmpDetailsTbl empDetailsTbl             =   new EmpDetailsTbl();
						empDetailsTbl.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
					  head.setEmpDetailsTbl(empDetailsTbl);
					}*/
					if(request.getParameter("totAmount")!=null && !(request.getParameter("totAmount").equals(""))){
						head.setTotalAmount(Double.parseDouble(request.getParameter("totAmount")));
					}
					if(request.getParameter("discAmt")!=null && !(request.getParameter("discAmt").equals(""))){
						head.setDiscountAmount(Double.parseDouble(request.getParameter("discAmt")));
					}
					if(request.getParameter("disc")!=null && !(request.getParameter("disc").equals(""))){
						head.setDiscountPer(Double.parseDouble(request.getParameter("disc")));
					}
					if(request.getParameter("discAuthorisedBy")!=null && !request.getParameter("discAuthorisedBy").equals("")){
						head.setDiscAuthorisedBy(request.getParameter("discAuthorisedBy"));
					}
					if(request.getParameter("vat")!=null && !(request.getParameter("vat").equals(""))){
						head.setVatAmount(Double.parseDouble(request.getParameter("vat")));
					}
					if(request.getParameter("netAmt")!=null && !request.getParameter("netAmt").equals("")){
						head.setNetAmt(Double.parseDouble(request.getParameter("netAmt")));
						pdBean.setTotalAmount(Double.parseDouble(request.getParameter("netAmt")));
						phBean.setTotalBillAmount(Double.parseDouble(request.getParameter("netAmt")));
					}
					if(request.getParameter("recAmt")!=null && !(request.getParameter("recAmt").equals(""))){
						head.setReceivingAmount(Double.parseDouble(request.getParameter("recAmt")));
						phBean.setAmountReceived(Double.parseDouble(request.getParameter("recAmt")));
					}
					//for credit
					if(!payerName.equals("CASH")){
						phBean.setTotalPayerAmount(Double.parseDouble(request.getParameter("recAmt")));
						phBean.setTotalPatientAmount(0.00);
					}
					head.setGeneratedDate(resultdate);
					head.setGeneratedBy(genBy);
					head.setGeneratedTime(cal.getTime());
					if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
						locationId =	util.getIDFromDesc("locationId", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
						if(locationId!=null && !locationId.equals("")){
							loc	=	new MasterLocationTbl();
							loc.setLocationId(Integer.parseInt(locationId));
							head.setMasterLocationTbl(loc);
						}
					}else{
						head.setMasterLocationTbl(user.getMasterLocationTbl());
					}
					if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
						storeId 	  =	util.getIDFromDesc("storeId", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
						if(storeId!=null && !storeId.equals("")){
							store	=	new MasterStoreTbl();
							store.setStoreId(Integer.parseInt(storeId));
							head.setMasterStoreTbl(store);
						}
					}else{
						head.setMasterStoreTbl(user.getMasterStoreTbl());
					}
					phBean.setGeneratedDate(resultdate);
					phBean.setGenerateTime(cal.getTime());
					phBean.setGeneratedBy(genBy);
					
					if(request.getParameter("time")!=null && !request.getParameter("time").equals("")){
						Date startTime=util.convertStringToDateAndTimeFormat(request.getParameter("time"));
						head.setStartTime(startTime);
					}
					//if patient is self
					String receiptId 			= 	null;
					String pharReceiptId		=	null;
						if(!payerName.equals("CASH")){
							pdBean.setPaymentType("PHCR");
						}else if(payerName.equals("CASH")){
							pdBean.setPaymentType("PHCS");
						}
						
						if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
							 if(payerName.equals("CASH")){ //for cash
								 receiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2440,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							 }else{ //for credit
								 receiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2441,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							 }
						}
						
						if(receiptId!=null && !receiptId.equals("")){
							head.setReceiptId(receiptId);
							phBean.setBillNo(receiptId);
							pdBean.setReceiptId(receiptId);
							pdBean.setPatientPaymentHeaderTbl(phBean);
						}
						if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
							pharReceiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2295,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						}
						if(pharReceiptId!=null && !pharReceiptId.equals("")){
							pdBean.setInvoiceNo(pharReceiptId);
						}
				 		
					String invoiceRefNo	=	receiptId+"DR";
					String paymentRefNo	=	receiptId+"DZ";
					String ipAddress	=	util.getClientIpAddress(request);
					String matRefNo		=	receiptId+"SR";
					
					boolean saveFlag			=	true;
					String stockIssueId 		= 	null;
					
					if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
						stockIssueId 			= 	util.getCurrentRunningNumberAndUpdateWithYear(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					}
					if(stockIssueId!=null && !stockIssueId.equals("")){
						head.setStockIssueId(stockIssueId);
						head.setCancelFlag("0");
					}
					
					ArrayList	itemList	=	null;
					ArrayList	drugsList	=	null;
					if(saveFlag){
						String orderId	=	"";
						if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
							orderId		=	request.getParameter("orderId");
						}
						PharmacyStockIssueItemTbl item=null;
						ArrayList list							=	new ArrayList();
						DrugsVo bean							=	null; 
						if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
							int length		=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
							itemList		=	new ArrayList();
							drugsList		=	new ArrayList();
							int temp 		= 	1;
							for(int i =1;i<=length;i++){
								MsMatServiceHeaderSpTbl matSp			=	null;
								MsMatServiceHeaderSpTbl	ChangMatSpTbl	=	null;
								bean=new DrugsVo();
								item=new PharmacyStockIssueItemTbl();
								
								item.setPharStockIssueHeaderTbl(head);
								
								if(request.getParameter("pharmacyCheck"+i)!=null && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
									if(request.getParameter("issueQty"+i)!=null){
										item.setLineItemNo(temp++);
										if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
											if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
												matSp	=	new MsMatServiceHeaderSpTbl();//original Drug Ordered
												matSp.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
												ChangMatSpTbl	=	new MsMatServiceHeaderSpTbl();
												ChangMatSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
												item.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
												bean.setProfitCenter(dao.getProfitCenter(ChangMatSpTbl.getMaterialServiceSpId()));
												bean.setMaterialNo(ChangMatSpTbl.getMaterialServiceSpId());
											}else{
												matSp	=	new MsMatServiceHeaderSpTbl();//original Drug Ordered
												matSp.setMaterialServiceSpId(request.getParameter("drugsId"+i));
												item.setMsMatServiceHeaderSpTbl(matSp);
												bean.setProfitCenter(dao.getProfitCenter(matSp.getMaterialServiceSpId()));
												bean.setMaterialNo(matSp.getMaterialServiceSpId());
											}
											bean.setMaterialDesc(request.getParameter("drugName"+i));
										}
										patPrescBean	=	(PatientPrescribeDrugsTbl)util.getObjectWithTwoConditions("PatientPrescribeDrugsTbl", "orderId", orderId, "msMatServiceHeaderSpTbl.materialServiceSpId", matSp.getMaterialServiceSpId());
										epsrv			=	(EpisodeServiceRenderedTbl)util.getObjectWithTwoConditions("EpisodeServiceRenderedTbl", "orderId", orderId, "msMatServiceHeaderSpTbl.materialServiceSpId", matSp.getMaterialServiceSpId());
										
										if(ChangMatSpTbl!=null){
											if(patPrescBean!=null) {
												patPrescBean.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(ChangMatSpTbl);
												if(request.getParameter("reasonForChange"+i)!=null && !request.getParameter("reasonForChange"+i).equals("")){
													patPrescBean.setReasonForChange(request.getParameter("reasonForChange"+i));
												}
											}
											if(epsrv!=null) {
												epsrv.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(ChangMatSpTbl);
												if(request.getParameter("reasonForChange"+i)!=null && !request.getParameter("reasonForChange"+i).equals("")){
													epsrv.setReasonForChange(request.getParameter("reasonForChange"+i));
												}
											}
											
											
										}
										if(patPrescBean!=null){  // added by Anil kumar for Delete conditions....
											patPrescBean.setPaymentFlag((byte)1);
											util.update(patPrescBean);
											item.setPatientPrescribeDrugsTbl(patPrescBean);
										}
										if(epsrv!=null){  // added by Anil kumar for Delete conditions....
											epsrv.setPaymentFlag((byte)1);
											util.update(epsrv);
											item.setEpisodeServiceRenderedTbl(epsrv);
										}
										
										if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
											bean.setBatchNo(request.getParameter("batchNo"+i));
											item.setBatchNo(request.getParameter("batchNo"+i));
										}
										if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
											item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
										}
										if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
											item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
										}
										if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
											bean.setExpDate(request.getParameter("expDate"+i));
											item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
										}
										if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											if(patPrescBean!=null) {
												patPrescBean.setQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											}
											if(epsrv!=null) {
												epsrv.setQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											}
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											bean.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											if(request.getParameter("balQty"+i)!=null && !request.getParameter("balQty"+i).equals("")){
												Integer quantOrd	=	Integer.parseInt(request.getParameter("drugQty"+i))-Integer.parseInt(request.getParameter("balQty"+i));
												if(patPrescBean!=null) {
													patPrescBean.setChangeQuantity(quantOrd);
												}
												if(epsrv!=null) {
													epsrv.setChangeQuantity(quantOrd.toString());
												}
											}
										}
										if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
											item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
											bean.setItemAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										}
										if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
											item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
										}
										
										if(request.getParameter("vatAmt"+i)!=null && !request.getParameter("vatAmt"+i).equals("")){
											item.setVatAmt(Double.parseDouble(request.getParameter("vatAmt"+i)));
											bean.setVatAmt(request.getParameter("vatAmt"+i));
										}else{
											bean.setVatAmt("0");
										}
										
										if(request.getParameter("scheduled"+i)!=null && !request.getParameter("scheduled"+i).equals("")){
											item.setScheduled(request.getParameter("scheduled"+i));
										}
										if(request.getParameter("discountPer"+i)!=null && !request.getParameter("discountPer"+i).equals("")){
											item.setDiscPer(Double.parseDouble(request.getParameter("discountPer"+i)));
										}
										if(request.getParameter("discAmnt"+i)!=null && !request.getParameter("discAmnt"+i).equals("")){
											item.setDiscAmt(Double.parseDouble(request.getParameter("discAmnt"+i)));
											bean.setDiscAmt(request.getParameter("discAmnt"+i));
										}else{
											bean.setDiscAmt("0");
											item.setDiscAmt(0.0);
										}
										drugsList.add(patPrescBean);
										drugsList.add(epsrv);
										if(request.getParameter("movementType"+i)!=null && !request.getParameter("movementType"+i).equals("")){
											bean.setMovementType(request.getParameter("movementType"+i));
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											bean.setStorageLoc(request.getParameter("storeId1"));
										}
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											bean.setPlant(request.getParameter("locationId1"));
										}
										String costCenter	=	util.getCostCenter().trim();
										bean.setCostCenter(costCenter);
										
										
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
											item.setLocationId(locationId);
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
											item.setStoreId(storeId);
										}
										if(storeId!=null && !storeId.equals("")){
											store	=	new MasterStoreTbl();
											store.setStoreId(Integer.parseInt(storeId));
										}
										if(locationId!=null && !locationId.equals("")){
											loc	=	new MasterLocationTbl();
											loc.setLocationId(Integer.parseInt(locationId));
										}
										bean.setPatientId(pat.getPatientId());
										bean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
										bean.setGeneratedDate(resultdate);
										bean.setGeneratedBy(genBy);
										bean.setEpisodeId(ed.getEpisodeId());
										bean.setStockReductionRefNo(matRefNo);
										list.add(bean);
										itemList.add(item);
									}
									
								}//end of pharmacy check
							}//end of for loop
							
							
							String billNo			=	null;
							String clearanceNo		=	null;
							int payModeTblLength	=	0;
							ArrayList payModeList	=	new ArrayList();
							ArrayList payModeAmtList=	new ArrayList();
							
							if(list!=null && list.size()>0){
								String  approvalNo	=	"";
								Long    tidNo		=	0l;
								if(request.getParameter("multiPaymentTblLength")!=null && !request.getParameter("multiPaymentTblLength").equals("")){
									payModeTblLength			=	Integer.parseInt(request.getParameter("multiPaymentTblLength"));
								}
								if(payModeTblLength >= 2){
									for(int i=2; i<=payModeTblLength;i++){
										PaymentInvoiceVO	paymentVO2				=	new PaymentInvoiceVO();
										MultiModePaymentDetailsTbl multiModePay		=	new MultiModePaymentDetailsTbl();
										payMode										=	new  MasterPaymentModeTbl();
										Double amt									=	0.0;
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
											}
											else{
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
										payModeList.add(multiModePay);
										payModeAmtList.add(paymentVO2);
									}
								}
								
								head.setInvoiceRefNo(invoiceRefNo);
								head.setPaymentRefNo(paymentRefNo);
								head.setIpAddress(ipAddress);
								head.setStockReductionRefNo(matRefNo);
								
								pdBean.setGeneratedBy(genBy);
								pdBean.setGeneratedTime(resultdate);
								pdBean.setGeneratedDate(resultdate);
								
								boolean	stockHead	=	util.save(head);
								boolean	allFlag		=	false;
								boolean authSaveFlag=false;
								if(stockHead){
									boolean	itemFlg	=	false;
									Iterator it		=	itemList.iterator();
									while(it.hasNext()){
										PharmacyStockIssueItemTbl	itemBean	=	(PharmacyStockIssueItemTbl)it.next();
										itemFlg		=	util.save(itemBean);
									}
									if(itemFlg){
										Iterator dit	=	drugsList.iterator();
										while(dit.hasNext()){
											Object next = dit.next();
											if(next instanceof PatientPrescribeDrugsTbl) {
												PatientPrescribeDrugsTbl presBean	=	(PatientPrescribeDrugsTbl)next;
												util.update(presBean);
											}
											if(next instanceof EpisodeServiceRenderedTbl) {
												EpisodeServiceRenderedTbl episerBean	=	(EpisodeServiceRenderedTbl)next;
												util.update(episerBean);
											}
										}
										if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
											phBean.setOrderId(request.getParameter("orderId"));
										}
										boolean phFlag	=	util.save(phBean);
										boolean pdFlag	=	false;
										boolean headUpdateFlag	=	false;
										boolean multimodeFlag	=	false;
										
										if(request.getParameter("bal")!= null && !request.getParameter("bal").equals("")){
											 authAmount							= 	Double.parseDouble(request.getParameter("bal"));
										}
										//added by varshini for 100% discount
									 	if(request.getParameter("totAmount")!=null && !(request.getParameter("totAmount").equals(""))){
											totAmt = Double.parseDouble(request.getParameter("totAmount"));
										}if(request.getParameter("discAmt")!=null && !(request.getParameter("discAmt").equals(""))){
											discAmount	= Double.parseDouble(request.getParameter("discAmt"));
										}if(request.getParameter("GSTAmt")!=null && !(request.getParameter("GSTAmt").equals(""))){
											gstAmount = Double.parseDouble(request.getParameter("GSTAmt"));
										}
										AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
										if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("") &&
												((authAmount>0 && Double.parseDouble(request.getParameter("netAmt"))!=Double.parseDouble(request.getParameter("recAmt")))
												||((totAmt+gstAmount)==discAmount)) ){
										authId		=	pdao.insertIntoDb1(user);
										String authBy = request.getParameter("authenticatedBy");
										if(authId!=null && !authId.equals("")){
											authHeader.setAuthorizeHeaderId(authId);
											authHeader.setPatientPaymentHeaderTbl(phBean);
											authHeader.setPatientDetailsTbl(pat);
											authHeader.setEpisodeDetailsTbl(ed);
											authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
											authHeader.setAuthorizeDate(resultdate);
											authHeader.setAuthorizeTime(cal.getTime());
											authHeader.setAuthorizeAmount(authAmount);
											if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
												authHeader.setOrderId(request.getParameter("orderId"));
											}
											util.update(authHeader);
											AuthorizeDetailsTbl authDet = new AuthorizeDetailsTbl();
											authDet.setAuthorizeHeaderTbl(authHeader);
											authDet.setAmount(authAmount);
											authSaveFlag	=	util.save(authDet);
											pdBean.setPatientPaymentHeaderTbl(phBean);
											pdBean.setAuthorizeHeaderTbl(authHeader);
											head.setAuthorizeHeaderTbl(authHeader);
											util.update(head);
										}
									}
										String printForOp="",mobile="",patFullName="";Date prescribedOn=null;
										if(item!=null && item.getEpisodeServiceRenderedTbl()!=null && item.getEpisodeServiceRenderedTbl().getGeneratedTime()!=null) {
											prescribedOn = item.getEpisodeServiceRenderedTbl().getGeneratedTime();
										}
										if(pat.getMobile()!=null){
											mobile			=	pat.getMobile();
										}
										if(pat!=null) {
											patFullName= util.getPatientName2(pat);
										}
										if(phFlag &&  Double.parseDouble(request.getParameter("recAmt"))>0){
											pdFlag		=	util.save(pdBean);
											
											if(pdFlag){
												head.setPaymentDetailsTbl(pdBean);
												headUpdateFlag		=	util.update(head);
												Iterator modeIt		=	payModeList.iterator();
												while(modeIt.hasNext()){
													MultiModePaymentDetailsTbl	multiBean	=	(MultiModePaymentDetailsTbl)modeIt.next();
													multiBean.setPaymentDetailsTbl(pdBean);
													multimodeFlag	=	util.save(multiBean);
												}
												if(multimodeFlag && headUpdateFlag || authSaveFlag){
													allFlag			=	true;
													request.setAttribute("status","Drugs Issued Successfully");
												
													String msg="Dear "+patFullName+", your medicine prescribed on "+sdf2.format(head.getGeneratedTime())+" by Dr. "+prescribedBy+" is ready to collect from the pharmacy - Crane Global Solutions Limited. -CGSL";
													util.smsMethod(mobile, msg);
													printBillOPD(pdBean,list,itemList,0.0,receiptId,request,"",EmpCode,resultdate,printForOp);
													printBillOPDwithoutLogo(pdBean,list,itemList,0.0,receiptId,request,"",EmpCode,resultdate,printForOp);
													request.setAttribute("printPatientId",head.getStockIssueId());
													request.setAttribute("printPatientId1",head.getStockIssueId());
												}else{//multimode save
														request.setAttribute("status","Fail To Save Data");
												}
											}else{//Payment Item save
												request.setAttribute("status","Fail To Save Data");
											}
										}else{//Payment header save
											if(phFlag){
												
												printBillOPD(pdBean,list,itemList,0.0,receiptId,request,authId,EmpCode,resultdate,printForOp);
												printBillOPDwithoutLogo(pdBean,list,itemList,0.0,receiptId,request,authId,EmpCode,resultdate,printForOp);
												request.setAttribute("printPatientId",head.getStockIssueId());
												request.setAttribute("printPatientId1",head.getStockIssueId());
												request.setAttribute("status","Drugs Issued Successfully");
												String msg="Dear "+patFullName+", your medicine prescribed on "+sdf2.format(prescribedOn)+" by Dr. "+prescribedBy+" is ready to collect from the pharmacy - Crane Global Solutions Limited. -CGSL";
												util.smsMethod(mobile, msg);
											}else{
												request.setAttribute("status","Fail To Save Data");
											}
										}
									}else{//Phar item save
										request.setAttribute("status","Fail To Save Data");
									}
								}else{//Phar head save
									request.setAttribute("status","Fail To Save Data");
								}
								
								if(allFlag){
									String materialNo	= dao.saveDrugsReduction(list);
									if(materialNo!=null && !materialNo.equals("")){
										head.setStockReductionNo(materialNo);
										util.update(head);
									}
									pdBean.setBillSpNo(billNo);
									pdBean.setClearanceSpNo(clearanceNo);
									head.setPaymentNo(billNo);
									head.setClearanceNo(clearanceNo);
									util.update(head);
									util.update(pdBean);
								}else{
									if(authSaveFlag && Double.parseDouble(request.getParameter("recAmt"))<=0 || (request.getParameter("disc")!=null && request.getParameter("disc").equalsIgnoreCase("100.00"))){
										String invBatchNo = dao.saveDrugsReduction(list);
										if(invBatchNo!=null && !invBatchNo.equals("")){
											head.setStockReductionNo(invBatchNo);
											util.update(head);
										}
									}
								}
							}
						}//end of length if
					}//End of save flag
					return mapping.findForward("successOPD");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("successOPD");
	}
	
	/**
	 * save Pharmacy Stock Issue for retail
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	@SuppressWarnings("unused")
	public ActionForward savePharmacyStockIssueForRetail(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		SimpleDateFormat sd								=	new SimpleDateFormat("dd/MM/yyyy");
		new SimpleDateFormat("hh:mm:ss");
		SimpleDateFormat sdfPayment						=	new SimpleDateFormat("yyyy");
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PharStockIssueHeaderTbl	head			=	null;
				PatientPaymentHeaderTbl phBean			= 	null;
				PatientDetailsTbl pat					=	null;
				EpisodeDetailsTbl ed					=	null;
				PaymentDetailsTbl pdBean				=	new PaymentDetailsTbl();	
				MasterPaymentModeTbl payMode			=	null;
				MasterLocationTbl loc					=	null;
				MasterStoreTbl store					=	null;
				String patientId						=	"";
				String episodeId						=	"";
				String authId							=	"";
				Double authAmount						= 	0.00;
				Double totAmt							= 	0.00;
				Double discAmount					    = 	0.00;
				Double gstAmount						= 	0.00;
				String EmpCode   = "";
				Calendar cal 							= 	Calendar.getInstance();
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				if(user!=null){
				EmpCode=user.getEmpDetailsTbl().getEmpCode();
				}
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				if(request.getParameter("customerType").equals("retail")) {
					head	=	new PharStockIssueHeaderTbl();
					phBean	=	new PatientPaymentHeaderTbl();
					pat		=	new PatientDetailsTbl();
					ed		=	new EpisodeDetailsTbl();
					patientId						=	request.getParameter("patientId");
					episodeId						=	request.getParameter("episodeId");
					PatientDetailsTbl patId1			=	new PatientDetailsTbl();
					EpisodeDetailsTbl epdId			=	new EpisodeDetailsTbl();
					patId1.setPatientId(patientId);
					epdId.setEpisodeId(episodeId);
					//saving patient details
					pat.setGeneratedTime(cal.getTime());
					pat.setGeneratedDate(resultdate);
					if(request.getParameter("firstName")!=null && !request.getParameter("firstName").equals("")){
						pat.setFirstName(request.getParameter("firstName"));
					}
					if(request.getParameter("lastName")!=null && !request.getParameter("lastName").equals("")){
						pat.setLastName(request.getParameter("lastName"));
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						MasterGenderTbl gender	=	new MasterGenderTbl();
						gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
						pat.setMasterGenderTbl(gender);
						
						MasterTitleTbl title	=	new MasterTitleTbl();
						if(request.getParameter("gender").equals("1001")) {
							title.setTitleId(1001);
						} else {
							title.setTitleId(1002);
						}
						pat.setMasterTitleTbl(title);
					}
					
					if(request.getParameter("mobileNo")!=null && !request.getParameter("mobileNo").equals("")){
						pat.setMobile(request.getParameter("mobileNo"));
					}
					if(request.getParameter("emailId")!=null && !request.getParameter("emailId").equals("")){
						pat.setEmail(request.getParameter("emailId"));
					}
					if(request.getParameter("dateOfBirth")!= null && !request.getParameter("dateOfBirth").equals("")) {
						Date converteddate	=	util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
						pat.setDob(converteddate);
					}
					
					String patId 		= 	"";
					if(request.getParameter("existingPatientId")!=null && !request.getParameter("existingPatientId").equals("")){
						synchronized (this) {
							pat.setPatientId(request.getParameter("existingPatientId"));
							patId 		= 	request.getParameter("existingPatientId");
							if(patId.startsWith("XT")){
								pat.setDueFlag((byte)1);
								util.update(pat);
							}
						}
					}else{
						synchronized (this) {
							if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
								patId 			= 	util.getCurrentRunningNumberAndUpdateForRetailPatient(2001,year,user.getMasterServiceEntityTbl().getServiceEntityId());
								
							}
							if(patId!=null && !patId.equals("")){
								pat.setPatientId(patId);
								pat.setDueFlag((byte)1);
								MasterPatientcategoryTbl masterPat = new MasterPatientcategoryTbl();
								masterPat.setPatientCategoryId(1001);
								pat.setMasterPatientcategoryTbl(masterPat);
								dao.save(pat);
								
							}
						}
					}
					
					episodeId 		= 	null;
					
					//saving episode details
					ed.setGeneratedTime(cal.getTime());
					ed.setGeneratedDate(resultdate);
					if(user.getMasterServiceEntityTbl()!=null && user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
						episodeId			=	util.getCurrentRunningNumberAndUpdateWithYear(2002,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						if(episodeId!=null && !episodeId.equals("")){
							ed.setPatientDetailsTbl(pat);
							ed.setEpisodeId(episodeId);
							ed.setEpisodeType("retail");
							util.save(ed);
							
						}
					}
					if(pat!=null){
						head.setPatientDetailsTbl(pat);
						phBean.setPatientDetailsTbl(pat);
						pdBean.setPatientDetailsTbl(pat);
					}
					if(ed!=null){
						head.setEpisodeDetailsTbl(ed);
						phBean.setEpisodeDetailsTbl(ed);
						pdBean.setEpisodeDetailsTbl(ed);
					}
					head.setPatientClinicalRecordTbl(null);
					head.setGeneratedDate(resultdate);
					head.setGeneratedBy(genBy);
					head.setGeneratedTime(cal.getTime());
			//		head.setInvoiceLinked("false");
					
					phBean.setGeneratedDate(resultdate);
					phBean.setGenerateTime(cal.getTime());
					phBean.setGeneratedBy(genBy);
					
					if(request.getParameter("rPrescribedBy") != null && !request.getParameter("rPrescribedBy").equals("")) {
						head.setPrescribedBy(request.getParameter("rPrescribedBy"));
					}
					if(request.getParameter("doctorId") != null && !request.getParameter("doctorId").equals("")) {
						EmpDetailsTbl empDetailsTbl             =   new EmpDetailsTbl();
						empDetailsTbl.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
					  head.setEmpDetailsTbl(empDetailsTbl);
					}
						
					if(request.getParameter("customerType")!=null && !(request.getParameter("customerType").equals(""))){
						head.setCustomerType(request.getParameter("customerType"));
					}
					if(request.getParameter("totAmount")!=null && !(request.getParameter("totAmount").equals(""))){
						head.setTotalAmount(Double.parseDouble(request.getParameter("totAmount")));
					}
					if(request.getParameter("discAmt")!=null && !(request.getParameter("discAmt").equals(""))){
						head.setDiscountAmount(Double.parseDouble(request.getParameter("discAmt")));
					}else{
						head.setDiscountAmount(0.00);
					}
					if(request.getParameter("disc")!=null && !(request.getParameter("disc").equals(""))){
						head.setDiscountPer(Double.parseDouble(request.getParameter("disc")));
					}else{
						head.setDiscountPer(0.00);
					}
					if(request.getParameter("discAuthorisedBy")!=null && !request.getParameter("discAuthorisedBy").equals("")){
						head.setDiscAuthorisedBy(request.getParameter("discAuthorisedBy"));
					}
					if(request.getParameter("vat")!=null && !(request.getParameter("vat").equals(""))){
						head.setVatAmount(Double.parseDouble(request.getParameter("vat")));
					}else{
						head.setVatAmount(0.00);
					}
					//gst amt
					
					if(request.getParameter("GSTAmt")!=null && !(request.getParameter("GSTAmt").equals(""))){
						head.setGstTotAmt(Double.parseDouble(request.getParameter("GSTAmt")));
					}else{
						head.setVatAmount(0.00);
					}
					if(request.getParameter("netAmt")!=null && !request.getParameter("netAmt").equals("")){
						head.setNetAmt(Double.parseDouble(request.getParameter("netAmt")));
						pdBean.setAmount(Double.parseDouble(request.getParameter("netAmt")));
						pdBean.setTotalAmount(Double.parseDouble(request.getParameter("netAmt")));
						phBean.setTotalBillAmount(Double.parseDouble(request.getParameter("netAmt")));
					}
					if(request.getParameter("recAmt")!=null && !(request.getParameter("recAmt").equals(""))){
						head.setReceivingAmount(Double.parseDouble(request.getParameter("recAmt")));
						phBean.setAmountReceived(Double.parseDouble(request.getParameter("recAmt")));
					}
					
					if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
						loc	=	new MasterLocationTbl();
						loc.setLocationId(Integer.parseInt(request.getParameter("locationId1")));
						head.setMasterLocationTbl(loc);
					}
					if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
						store	=	new MasterStoreTbl();
						store.setStoreId(Integer.parseInt(request.getParameter("storeId1")));
						head.setMasterStoreTbl(store);
					}
					if(request.getParameter("time")!=null && !request.getParameter("time").equals("")){
						Date startTime=util.convertStringToDateAndTimeFormat(request.getParameter("time"));
						head.setStartTime(startTime);
					}
					
					//if patient is self
					String pharReceiptId		=	null;
					String receiptId 			= 	null;
					pdBean.setPaymentType("OPCS");
			 		boolean saveFlag			=	true;
					String stockIssueId 		= 	null;
			 		
		 			if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
		 				receiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2440,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					}
					if(receiptId!=null && !receiptId.equals("")){
						phBean.setBillNo(receiptId);
						pdBean.setReceiptId(receiptId);
						pdBean.setPatientPaymentHeaderTbl(phBean);
					}
						
					if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
						pharReceiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2296,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					}
					if(pharReceiptId!=null && !pharReceiptId.equals("")){
						pdBean.setInvoiceNo(pharReceiptId);
					}
			 		
					if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
						stockIssueId 			= 	util.getCurrentRunningNumberAndUpdateWithYear(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						if(stockIssueId!=null && !stockIssueId.equals("")){
							head.setStockIssueId(stockIssueId);
							head.setCancelFlag("0");
								head.setGstFlag("1");
						}
					}

					String invoiceRefNo	=	receiptId+"DR";
					String paymentRefNo	=	receiptId+"DZ";
					String ipAddress	=	util.getClientIpAddress(request);
					String matRefNo		=	receiptId+"SR";
					
					ArrayList listDZ							=	new ArrayList();
					if(saveFlag){
						PharmacyStockIssueItemTbl item=null;
						
						ArrayList list							=	new ArrayList();
						DrugsVo bean							=	null; 
						MsMatServiceHeaderSpTbl matSp			=	null;
						MasterGstTaxTbl cgst					= 	null;
						MasterGstTaxTbl sgst					= 	null;
						MasterGstTaxTbl igst					=   null;
						ArrayList	itemList					=	new ArrayList();
						
						if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
							int length	=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
							Double totDisc	=	0.0;
							int temp = 1;
							for(int i =1;i<=length;i++){
								bean=new DrugsVo();
								item=new PharmacyStockIssueItemTbl();
								if(request.getParameter("pharmacyCheck"+i)!=null && !request.getParameter("pharmacyCheck"+i).equals("") && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
									item.setLineItemNo(temp++);
									if(head!=null){
										item.setPharStockIssueHeaderTbl(head);
									}
									if(request.getParameter("scheduled"+i)!=null && !request.getParameter("scheduled"+i).equals("")){
										item.setScheduled(request.getParameter("scheduled"+i));
									}
									if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
										item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
									}
									if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
										item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
									}
									if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
										item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										bean.setItemAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
									}
									if(request.getParameter("movementType"+i)!=null && !request.getParameter("movementType"+i).equals("")){
										bean.setMovementType(request.getParameter("movementType"+i));
									}
									if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
										bean.setStorageLoc(request.getParameter("storeId1"));
									}
									if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
										bean.setPlant(request.getParameter("locationId1"));
									}
									if(request.getParameter("materialId"+i)!=null && !request.getParameter("materialId"+i).equals("")){
										matSp=new MsMatServiceHeaderSpTbl();
										matSp.setMaterialServiceSpId(request.getParameter("materialId"+i));
										item.setMsMatServiceHeaderSpTbl(matSp);
										bean.setMaterialNo(request.getParameter("materialId"+i));
									}
									if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
										bean.setBatchNo(request.getParameter("batchNo"+i));
										item.setBatchNo(request.getParameter("batchNo"+i));
									}
									if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
										bean.setExpDate(request.getParameter("expDate"+i));
										item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
									}
									if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
										bean.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										item.setReqQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
									}
									item.setReturnQuantity(0);
									if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
										bean.setUom(request.getParameter("UOM"+i));
										item.setUomCode(request.getParameter("UOM"+i));
									}
									if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
										bean.setVatPer(request.getParameter("vat"+i));
										item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
									}
									if(request.getParameter("vatAmt"+i)!=null && !request.getParameter("vatAmt"+i).equals("")){
										bean.setVatAmt(request.getParameter("vatAmt"+i));
										item.setVatAmt(Double.parseDouble(request.getParameter("vatAmt"+i)));
									}else{
										bean.setVatAmt("0");
									}
									if(request.getParameter("discountPer"+i)!=null && !request.getParameter("discountPer"+i).equals("")){
										bean.setDiscPer(request.getParameter("discountPer"+i));
										item.setDiscPer(Double.parseDouble(request.getParameter("discountPer"+i)));
									}
									if(request.getParameter("discAmnt"+i)!=null && !request.getParameter("discAmnt"+i).equals("")){
										bean.setDiscAmt(request.getParameter("discAmnt"+i));
										item.setDiscAmt(Double.parseDouble(request.getParameter("discAmnt"+i)));
										Double disc=Double.parseDouble(request.getParameter("discAmnt"+i));
										totDisc	=	totDisc + disc;
									}else{
										item.setDiscAmt(0.00);
									}
									//cgstAmt
									if(request.getParameter("cgstAmt"+i)!=null && !request.getParameter("cgstAmt"+i).equals("")){
										bean.setCgstAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
										item.setCgstItemAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
									}else{
										item.setCgstItemAmt(0.00);
									}
									
									//sgstitemAmt
									if(request.getParameter("sgstAmt"+i)!=null && !request.getParameter("sgstAmt"+i).equals("")){
										bean.setSgstAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
										item.setSgstItemAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
									}else{
										item.setSgstItemAmt(0.00);
									}
									//igst item Amt
									if(request.getParameter("igstAmt"+i)!=null && !request.getParameter("igstAmt"+i).equals("")){
										bean.setIgstAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
										item.setIgstItemAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
									}else{
										item.setIgstItemAmt(0.00);
									}
									//cgstId
									if(request.getParameter("cgstId"+i)!=null && !request.getParameter("cgstId"+i).equals("")){
										cgst	=	new MasterGstTaxTbl();
										cgst.setGstTaxId(Integer.parseInt(request.getParameter("cgstId"+i)));
										item.setCgstTaxId(cgst);
										bean.setCgstId(Integer.parseInt(request.getParameter("cgstId"+i)));
									}
									//sgstId
									if(request.getParameter("sgstId"+i)!=null && !request.getParameter("sgstId"+i).equals("")){
										sgst	=	new MasterGstTaxTbl();
										sgst.setGstTaxId(Integer.parseInt(request.getParameter("sgstId"+i)));
										item.setSgstTaxId(sgst);
										bean.setSgstId(Integer.parseInt(request.getParameter("sgstId"+i)));
									}
									//igstId
									if(request.getParameter("igstId"+i)!=null && !request.getParameter("igstId"+i).equals("")){
										igst	=	new MasterGstTaxTbl();
										igst.setGstTaxId(Integer.parseInt(request.getParameter("igstId"+i)));
										item.setIgstTaxId(igst);
										bean.setIgstId(Integer.parseInt(request.getParameter("igstId"+i)));
									}
									Double rate=0.0;
									if(request.getParameter("rate"+i)!=null && !request.getParameter("rate"+i).equals("")){
									rate	=	Double.parseDouble(request.getParameter("rate"+i));
									item.setRateWiseAmt(rate);
									}else{
										item.setRateWiseAmt(0.0);
									}
									
									if(head!=null && head.getPatientDetailsTbl()!=null && head.getPatientDetailsTbl().getPatientId()!=null && !head.getPatientDetailsTbl().getPatientId().equals("")){
										bean.setPatientId(head.getPatientDetailsTbl().getPatientId());
									}
									if(head.getGeneratedDate()!=null && !head.getGeneratedDate().equals("")){
										bean.setGeneratedDate(head.getGeneratedDate());
									}
									if(user!=null && user.getMasterServiceEntityTbl()!=null && user.getMasterServiceEntityTbl().getServiceEntityCode()!=null && !user.getMasterServiceEntityTbl().getServiceEntityCode().equals("")){
										bean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
									}
									if(bean.getMaterialNo()!=null && !bean.getMaterialNo().equals("")){
										String pcenter			=	dao.getProfitCenter(bean.getMaterialNo());
										if(pcenter!=null && !pcenter.equals("")){
											bean.setProfitCenter(pcenter);
										}
										String matDesc		=	dao.getMaterialDesc(bean.getMaterialNo());
										if(matDesc!=null && !matDesc.equals("")){
											bean.setMaterialDesc(matDesc);
										}
									}
									bean.setGeneratedBy(genBy);
									bean.setEpisodeId(episodeId);
									bean.setStockReductionRefNo(matRefNo);
									list.add(bean);// sending for drugs reduction
									listDZ.add(bean);//for sending to the dz
									itemList.add(item);

									}
								
							}
							if(list.size()>0){
								
								int payModeTblLength	=	0;
								ArrayList payModeList	=	new ArrayList();
								ArrayList payModeAmtList=	new ArrayList();
								String  approvalNo	=	"";
								Long    tidNo		=	0l;
								if(request.getParameter("multiPaymentTblLength")!=null && !request.getParameter("multiPaymentTblLength").equals("")){
									payModeTblLength			=	Integer.parseInt(request.getParameter("multiPaymentTblLength"));
								}
								if(payModeTblLength >= 2){
									for(int i=2; i<=payModeTblLength;i++){
										PaymentInvoiceVO	paymentVO2				=	new PaymentInvoiceVO();
										MultiModePaymentDetailsTbl multiModePay		=	new MultiModePaymentDetailsTbl();
										payMode										=	new  MasterPaymentModeTbl();
										Double amt									=	0.0;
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
											}
											else{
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
										payModeList.add(multiModePay);
										payModeAmtList.add(paymentVO2);
									}
								}
							
								head.setInvoiceRefNo(invoiceRefNo);
								head.setPaymentRefNo(paymentRefNo);
								head.setIpAddress(ipAddress);
								head.setStockReductionRefNo(matRefNo);
								
								pdBean.setGeneratedBy(genBy);
								pdBean.setGeneratedTime(resultdate);
								pdBean.setGeneratedDate(resultdate);
								
								boolean	stockHead		=	util.save(head);
								boolean stockItemFlag	=	false;
								boolean payItemFlag		=	false;
								boolean multiModeFlag	=	false;
								boolean allSaveFlag		=	false;
								boolean authSaveFlag=false;
								if(stockHead){
									Iterator it		=	itemList.iterator();
									PharmacyStockIssueItemTbl	itemBean		=	new PharmacyStockIssueItemTbl();
									while(it.hasNext()){
										itemBean		=	(PharmacyStockIssueItemTbl)it.next();
										stockItemFlag	=	util.save(itemBean);
									}
									if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
										phBean.setOrderId(request.getParameter("orderId"));
									}
									
									if(stockItemFlag){
										boolean phFlag	=	util.save(phBean);
										if(request.getParameter("bal")!= null && !request.getParameter("bal").equals("")){
											 authAmount							= 	Double.parseDouble(request.getParameter("bal"));
										}
										//added by varshini for 100% discount
									 	if(request.getParameter("totAmount")!=null && !(request.getParameter("totAmount").equals(""))){
											totAmt = Double.parseDouble(request.getParameter("totAmount"));
										}if(request.getParameter("discAmt")!=null && !(request.getParameter("discAmt").equals(""))){
											discAmount	= Double.parseDouble(request.getParameter("discAmt"));
										}if(request.getParameter("GSTAmt")!=null && !(request.getParameter("GSTAmt").equals(""))){
											gstAmount = Double.parseDouble(request.getParameter("GSTAmt"));
										}
										AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
										if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("") &&
												((authAmount>0 && Double.parseDouble(request.getParameter("netAmt"))!=Double.parseDouble(request.getParameter("recAmt")))
												||((totAmt+gstAmount)==discAmount)) ){
												authId		=	pdao.insertIntoDb1(user);
											if(authId!=null && !authId.equals("")){
														authHeader.setAuthorizeHeaderId(authId);
														authHeader.setPatientPaymentHeaderTbl(phBean);
														authHeader.setPatientDetailsTbl(pat);
														authHeader.setEpisodeDetailsTbl(ed);
														authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
														authHeader.setAuthorizeDate(resultdate);
														authHeader.setAuthorizeTime(cal.getTime());
														authHeader.setAuthorizeAmount(authAmount);
														if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
															authHeader.setOrderId(request.getParameter("orderId"));
														}
														util.update(authHeader);
														AuthorizeDetailsTbl authDet = new AuthorizeDetailsTbl();
														authDet.setAuthorizeHeaderTbl(authHeader);
														authDet.setAmount(authAmount);
														authSaveFlag	=	util.save(authDet);
														pdBean.setAuthorizeHeaderTbl(authHeader);
														head.setAuthorizeHeaderTbl(authHeader);
														util.update(head);
													}
										}
										if(phFlag && Double.parseDouble(request.getParameter("recAmt"))>0){
											pdBean.setPatientPaymentHeaderTbl(phBean);
											payItemFlag	=	util.save(pdBean);
											if(payItemFlag){
												head.setPaymentDetailsTbl(pdBean);
												stockHead	=	util.update(head);
												Iterator modeIt		=	payModeList.iterator();
												MultiModePaymentDetailsTbl	multiBean		=	null;
												while(modeIt.hasNext()){
													multiBean		=	(MultiModePaymentDetailsTbl)modeIt.next();
													multiBean.setPaymentDetailsTbl(pdBean);
													multiModeFlag	=	util.save(multiBean);
												}
												if(multiModeFlag && stockHead || authSaveFlag){
													allSaveFlag		=	true;
													
													request.setAttribute("status","Drugs Issued Successfully");
													request.setAttribute("buttonText", new String("bill"));
													request.setAttribute("printPatientId",pat.getPatientId());
													request.setAttribute("printStockId",stockIssueId);
													System.out.println(receiptId+"ReciptId and Auth Id"+authId);
													String pdfId = dao.printForPharmacyStockIssue(receiptId, genBy, request.getRealPath("/"),authId,EmpCode);
													request.setAttribute("pharmacyStockIssueId", pdfId);
												}else{//if multimode not saved and stock head is not updated
													request.setAttribute("status","Fail To Save Data");
												}
											}else{//if payment item not saved
												request.setAttribute("status","Fail To Save Data");
											}
										}else{//if payment header not saved
											if(phFlag){
												System.out.println(receiptId+"ReceiptId and Auth Id"+authId);
												String pdfId = dao.printForPharmacyStockIssue(receiptId, genBy, request.getRealPath("/"),authId,EmpCode);
												request.setAttribute("pharmacyStockIssueId", pdfId);
											}else{
												request.setAttribute("status","Fail To Save Data");
											}
										}
									}else{//if item table is not save
										request.setAttribute("status","Fail To Save Data");
									}
								}else{//If header is not saved
									request.setAttribute("status","Fail To Save Data");
								}
								
								if(allSaveFlag){
									String invBatchNo = dao.saveDrugsReduction(list);
									if(invBatchNo!=null && !invBatchNo.equals("")){
										head.setStockReductionNo(invBatchNo);
									}
									
									if(request.getParameter("netAmt")!=null && !request.getParameter("netAmt").equals("")){
									}
									if(request.getParameter("totAmount")!=null && !request.getParameter("totAmount").equals("")){
									}
									if(request.getParameter("discAmt")!=null && !request.getParameter("discAmt").equals("")){
									}
									if(request.getParameter("vat")!=null && !request.getParameter("vat").equals("")){
									}
									String InvNumber		=	null;
									String InvoiceNumber	=	null;
									String concatNo[]		=	null;
									String billNo			=	null;
									String clearanceNo		=	null;
									
									//hitting for DZ
									
									if(payModeAmtList.size()>0){
										if(InvoiceNumber!=null && !InvoiceNumber.equals("") && !InvoiceNumber.equals("$") && !InvoiceNumber.equals("$&")){
											concatNo		=	InvoiceNumber.split("&");
											if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("")){
												billNo			=	sdfPayment.format(resultdate)+"_"+concatNo[0];
											}
											if(concatNo.length > 1 && concatNo[1]!=null && !concatNo[1].equals("") ){
												clearanceNo		=	sdfPayment.format(resultdate)+"_"+concatNo[1];
											}
											if(billNo!=null && !billNo.equals("") && (clearanceNo==null || clearanceNo.equals(""))){
												patientId	=	"";
												if(patId.contains("CH") || patId.contains("XT")){
													patientId	=	"00"+patId.substring(2);
								        		}else{
								        			patientId	=	patId.substring(3);
								        		}
												String invoiceStr	= sdfPayment.format(resultdate)+"_"+InvNumber +"@"+ billNo;
											}
										}
										payModeAmtList.clear();
									}
									
									pdBean.setBillSpNo(billNo);
									pdBean.setReceiptNo(billNo);
									pdBean.setClearanceSpNo(clearanceNo);
									head.setPaymentNo(billNo);
									head.setClearanceNo(clearanceNo);
									util.update(head);
									util.update(pdBean);
								}else{
									if((authSaveFlag && Double.parseDouble(request.getParameter("recAmt"))<=0) || (request.getParameter("disc")!=null && request.getParameter("disc").equalsIgnoreCase("100.00"))){
										String invBatchNo = dao.saveDrugsReduction(list);
										if(invBatchNo!=null && !invBatchNo.equals("")){
											head.setStockReductionNo(invBatchNo);
											util.update(head);
										}
									}
								}
								list.clear();// sending for drugs reduction
								listDZ.clear();//for sending to the dz
								itemList.clear();	
							}
						}
					}
				}

			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public void printReceipt(PharStockIssueHeaderTbl bean,ArrayList itemList, HttpServletRequest request, HttpServletResponse response){
		try {
			DecimalFormat df     	= 	new DecimalFormat("#0.00");
			SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");
			Document document 						= 	new Document(PageSize.A4, 50, 50, 30, 30);
			Properties imgProperty  = new Properties(); 
			InputStream inStream = Thread.currentThread().getContextClassLoader()
	                .getResourceAsStream("MailProperties.properties");
			try {     
				imgProperty.load(inStream);   
			} catch (IOException e) {    
					log.error(e);    
			} 
			String str = request.getRealPath("/");
			str = str+"/Prints/123.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			try{
				Image qrimg	    					=	Image.getInstance(request.getRealPath("/")+"/images/Maven_logo.JPG");
				qrimg.setAlignment(Image.MIDDLE);
				float[] widths						=	{0.2f};
				PdfPTable table 					= 	new PdfPTable(widths);
				table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table.setWidthPercentage(55);
				table.addCell(qrimg);
				table.setHorizontalAlignment(Element.ALIGN_MIDDLE);
				document.add(table);
			}catch(Exception e){
				log.error(e);
			}
			float[] widths2							=	{0.1f,0.8f,0.01f};
			PdfPTable table2 						= 	new PdfPTable(widths2);
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell cell =new PdfPCell(new Paragraph("Shop No : "+bean.getMasterStoreTbl().getStreetNo()+" Address : "+bean.getMasterStoreTbl().getCity() ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK)));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setBorder(0);
			table2.addCell("");
			table2.addCell(cell);
			table2.addCell("");
			document.add(table2);
			
			float[] widths1							=	{0.05f,0.9f,0.05f};
			PdfPTable table1 						= 	new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			Paragraph p1 							= 	new Paragraph("DL No :"+ bean.getMasterStoreTbl().getLicenseNo()+", TIN No : "+bean.getMasterStoreTbl().getLicenseNo()+", Store ID : "+bean.getMasterStoreTbl().getStoreCode()+", Phone No: "+bean.getMasterStoreTbl().getMobile()+"" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell("");
			table1.addCell(p1);
			table1.addCell("");
			document.add(table1);
			document.add(new Paragraph("\n"));
			float[] widths3							=	{0.2f,0.4f,0.1f,0.25f,0.2f,0.4f};
			PdfPTable table3 						= 	new PdfPTable(widths3);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			Paragraph p3 							= 	new Paragraph("Invoice No",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
            PdfPCell cell0 =new PdfPCell(new Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK)));
            cell0.setHorizontalAlignment(Element.ALIGN_RIGHT);
            cell0.setBorder(0);
            table3.addCell(p3);
            table3.addCell("");
            table3.addCell("");
            table3.addCell(cell0);
            document.add(table3);
            String age="";
            String dob=sdf.format(bean.getPatientDetailsTbl().getDob());
			age = util.convertDatetoAge(dob);
			
        	float[] widths4							=	{0.2f,0.4f,0.1f,0.25f,0.2f,0.4f};
			PdfPTable table4 						= 	new PdfPTable(widths4);
			table4.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table4.setWidthPercentage(100);
			Paragraph c1 							= 	new Paragraph("Cust ID",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            Paragraph c11							= 	new Paragraph(": "+bean.getPatientDetailsTbl().getPatientId(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            Paragraph c2 							=	new Paragraph("Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            Paragraph c22							= 	new Paragraph(": "+bean.getPatientDetailsTbl().getFirstName()+" "+bean.getPatientDetailsTbl().getLastName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            PdfPCell cell14 =new PdfPCell(new Paragraph("Gender/Age",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
            cell14.setHorizontalAlignment(Element.ALIGN_RIGHT);
            cell14.setBorder(0);
            PdfPCell cell13 =new PdfPCell(new Paragraph(": "+bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().substring(0,1)+"/"+age,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
            cell13.setHorizontalAlignment(Element.ALIGN_LEFT);
            cell13.setBorder(0);
            table4.addCell(c1);
            table4.addCell(c11);
            table4.addCell(c2);
            table4.addCell(c22);
            table4.addCell(cell14);
            table4.addCell(cell13);
            document.add(table4);
            
            String refDoc="";
            String refHos="";
            if(bean.getEpisodeDetailsTbl().getRefDoctor()!=null && !bean.getEpisodeDetailsTbl().getRefDoctor().equals("")){
            	refDoc=bean.getEpisodeDetailsTbl().getRefDoctor();
            }
            if(bean.getEpisodeDetailsTbl().getRefHospital()!=null && !bean.getEpisodeDetailsTbl().getRefHospital().equals("")){
            	refHos=bean.getEpisodeDetailsTbl().getRefHospital();
            }
                       
            float[] widths						=	{0.2f,0.4f,0.1f,0.25f,0.2f,0.4f};
			PdfPTable table 						= 	new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			Paragraph x 							= 	new Paragraph("Doctor ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph y								= 	new Paragraph(": "+refDoc,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			PdfPCell cell18 =new PdfPCell(new Paragraph("Doc.Reg.no",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			cell18.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell18.setBorder(0);
			Paragraph k 							= 	new Paragraph(":"+refHos,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	        table.addCell(x);
	        table.addCell(y);
	        table.addCell("");
	        table.addCell("");
	        table.addCell(cell18);
	        table.addCell(k);
            document.add(table);
            document.add(new Paragraph("\n"));
        	
            float[] widths5							=	{0.1f,0.35f,0.1f,0.15f,0.15f,0.2f,0.1f,0.15f,0.1f,0.15f};
			PdfPTable table5 						=	new PdfPTable(widths5);
			table5.getDefaultCell().setBorder(PdfCell.NO_BORDER);
			table5.setWidthPercentage(100);
			double mrp=0.00;
			double amt=0.00;
            int i									=	1;
            Iterator it=itemList.iterator();
        	while(it.hasNext()) {
        		PharmacyStockIssueItemTbl item=(PharmacyStockIssueItemTbl)it.next();
        		mrp=mrp+(item.getMrp()*item.getConfirmQuantity());
        		amt=amt+(item.getPrice()*item.getConfirmQuantity());
        		if(i==1) {
        			PdfPCell cell21 =new PdfPCell(new Paragraph("SL No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
        			cell21.setBorderWidthBottom(1);
        			cell21.setBorderWidthTop(0.5f);
        			cell21.setBorderWidthRight(0);
        			cell21.setBorderWidthLeft(0);
        			cell21.setPaddingBottom(5);
        			table5.addCell(cell21);
        			PdfPCell cell22 =new PdfPCell(new Paragraph("Product",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
        			cell22.setBorderWidthBottom(1);
        			cell22.setBorderWidthTop(0.5f);
        			cell22.setBorderWidthRight(0);
        			cell22.setBorderWidthLeft(0);
        			cell22.setPaddingBottom(5);
        			table5.addCell(cell22);
        			PdfPCell cell23 =new PdfPCell(new Paragraph("Mfgr",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
        			cell23.setBorderWidthBottom(1);
        			cell23.setBorderWidthTop(0.5f);
        			cell23.setBorderWidthRight(0);
        			cell23.setBorderWidthLeft(0);
        			cell23.setPaddingBottom(5);
        			table5.addCell(cell23);
        			PdfPCell cell24 =new PdfPCell(new Paragraph("Scheduled",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
        			cell24.setBorderWidthBottom(1);
        			cell24.setBorderWidthTop(0.5f);
        			cell24.setBorderWidthRight(0);
        			cell24.setBorderWidthLeft(0);
        			cell24.setPaddingBottom(5);
                    table5.addCell(cell24);
                    PdfPCell cell25 =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
         			cell25.setBorderWidthBottom(1);
         			cell25.setBorderWidthTop(0.5f);
         			cell25.setBorderWidthRight(0);
         			cell25.setBorderWidthLeft(0);
         			cell25.setPaddingBottom(5);
         			table5.addCell(cell25);
         			PdfPCell cell26 =new PdfPCell(new Paragraph("Expiry",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
          			cell26.setBorderWidthBottom(1);
          			cell26.setBorderWidthTop(0.5f);
          			cell26.setBorderWidthRight(0);
          			cell26.setBorderWidthLeft(0);
          			cell26.setPaddingBottom(5);
          			table5.addCell(cell26);
          			PdfPCell cell27 =new PdfPCell(new Paragraph("MRP",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
           			cell27.setBorderWidthBottom(1);
           			cell27.setBorderWidthTop(0.5f);
           			cell27.setBorderWidthRight(0);
           			cell27.setBorderWidthLeft(0);
           			cell27.setPaddingBottom(5);
           			table5.addCell(cell27);
           			PdfPCell cell28 =new PdfPCell(new Paragraph("RATE",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
           			cell28.setBorderWidthBottom(1);
           			cell28.setBorderWidthTop(0.5f);
           			cell28.setBorderWidthRight(0);
           			cell28.setBorderWidthLeft(0);
           			cell28.setPaddingBottom(5);
           			table5.addCell(cell28);
           			PdfPCell cell29 =new PdfPCell(new Paragraph("QTY",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
           			cell29.setBorderWidthBottom(1);
           			cell29.setBorderWidthTop(0.5f);
           			cell29.setBorderWidthRight(0);
           			cell29.setBorderWidthLeft(0);
           			cell29.setPaddingBottom(5);
           			table5.addCell(cell29);
           			PdfPCell cell30 =new PdfPCell(new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
           			cell30.setBorderWidthBottom(1);
           			cell30.setBorderWidthTop(0.5f);
           			cell30.setBorderWidthRight(0);
           			cell30.setBorderWidthLeft(0);
           			cell30.setPaddingBottom(5);
           			table5.addCell(cell30);
        		}
        	}
        	document.add(table5);
        	document.add(new Paragraph("\n"));
        	
        	float[] widths6={0.2f,0.1f,0.4f,0.2f,0.2f,0.1f};
			PdfPTable table6 = new PdfPTable(widths6);
			table6.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table6.setWidthPercentage(100);
			Paragraph t1 = new Paragraph("Amount Saved",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            Paragraph t11= new Paragraph(": "+df.format(mrp-amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            PdfPCell cell19 =new PdfPCell(new Paragraph("Vat on@5%",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
            cell19.setHorizontalAlignment(Element.ALIGN_RIGHT);
            cell19.setBorder(0);
            Paragraph t33 = new Paragraph(": "+00,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            PdfPCell cell7 =new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
            cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
            cell7.setBorder(0);
            /*PdfPCell cell4 =new PdfPCell(new Paragraph(":"+df.format(bean.getPaymentDetailsTbl().getTotalAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
            cell4.setHorizontalAlignment(Element.ALIGN_RIGHT);
            cell4.setBorder(0);*/
            table6.addCell(t1);
            table6.addCell(t11);
            table6.addCell(cell19);
            table6.addCell(t33);
            table6.addCell(cell7);
            document.add(table6);
            document.add(new Paragraph("\n"));
            
        	float[] widths7={0.2f,0.1f,0.4f,0.2f,0.2f,0.1f};
			PdfPTable table7 = new PdfPTable(widths7);
			table7.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table7.setWidthPercentage(100);
			
			Paragraph s1 = new Paragraph("E&OE",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            Paragraph s2 = new Paragraph("Authorized Pharmacist Signature",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            PdfPCell cell6 =new PdfPCell(new Paragraph("Rounded Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
            cell6.setHorizontalAlignment(Element.ALIGN_RIGHT);
            cell6.setBorder(0);
            
            table7.addCell(s1);
            table7.addCell("");
            table7.addCell(s2);
            table7.addCell("");
            table7.addCell(cell6);
            document.add(table7);
        	document.add(new Paragraph("\n"));
        	
        	float[] widths8={0.07f,0.9f};
			PdfPTable table8 = new PdfPTable(widths8);
			table8.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table8.setWidthPercentage(100);
			PdfPCell cell17 =new PdfPCell(new Paragraph("Note:1.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			cell17.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell17.setBorder(0);
			Paragraph x2= new Paragraph("Exchange accepted with relevant bill and within 72 hrs of transaction.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            PdfPCell cell15 =new PdfPCell(new Paragraph("2.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
            cell15.setHorizontalAlignment(Element.ALIGN_RIGHT);
            cell15.setBorder(0);
            Paragraph y2= new Paragraph("Fridge items will not be taken back or exchanged .",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
            PdfPCell cell16 =new PdfPCell(new Paragraph("3.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
            cell16.setHorizontalAlignment(Element.ALIGN_RIGHT);
            cell16.setBorder(0);
            Paragraph z2 = new Paragraph("Discounts applicable on every purchase ,15%* on Medicines and 5% on General Products.",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
            table8.addCell(cell17);
            table8.addCell(x2);
            table8.addCell(cell15);
            table8.addCell(y2);
            table8.addCell(cell16);
            table8.addCell(z2);
            document.add(table8);
            document.add(new Paragraph("\n"));
            float[] widths9={0.06f};
			PdfPTable table9 = new PdfPTable(widths9);
			Color col=new Color(205,205,205);
			table9.setHorizontalAlignment(Element.ALIGN_CENTER);
        	PdfPCell cell20 =new PdfPCell(new Paragraph("FOR FREE HOME DELIVERY PLEASE CALL : 040-32556677",FontFactory.getFont(FontFactory.TIMES_ROMAN,10)));
        	cell20.setHorizontalAlignment(Element.ALIGN_CENTER);
        	cell20.setBackgroundColor(col);
            table9.addCell(cell20);
			document.add(table9);
			document.close();
			response.setContentType("APPLICATION/pdf");
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	// Pharmacy Stock Return
	
	/**
	 * search Pharmacy Stock Return
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward searchPharmacyStockReturn(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			PharStockIssueHeaderTbl psht			=   new PharStockIssueHeaderTbl();
			PharmacyStockIssueItemTbl psit			=   null;
			PatientDetailsTbl pat					=	new PatientDetailsTbl();
			String billNo							=	null;
			if(request.getParameter("patientId") != null && !request.getParameter("patientId").equals("")) {
				pat.setPatientId(request.getParameter("patientId"));
				psht.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("patientName") != null && !request.getParameter("patientName").equals("")) {
				pat.setFirstName(request.getParameter("patientName"));
				psht.setPatientDetailsTbl(pat);
			}
		
			if(request.getParameter("billingNo") != null && !request.getParameter("billingNo").equals("")) {
				billNo		=	request.getParameter("billingNo");
				psht.setInvoiceNo(request.getParameter("billingNo"));
			}
			ArrayList pharmacyList 					= 	new ArrayList();
			psit									=	new PharmacyStockIssueItemTbl();
			psit.setPharStockIssueHeaderTbl(psht);
			pharmacyList.add(psit);
			
			pharmacyList 							= 	dao.searchPharmacyStockRetrieve(billNo);
			request.setAttribute("formBean", psht);
			if(pharmacyList.size()>0) {
				request.setAttribute("pharmacyList", pharmacyList);
			} else {
				request.setAttribute("status", "Thers is No Record for This Patient");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * save Pharmacy Stock Return
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward savePharmacyStockReturn(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat sd							=	new SimpleDateFormat("dd/MM/yyyy");
		
		try {
			RetServiceDrugsItemTbl rsit				=	null;
			ReturnedServiceDrugsHeaderTbl rsht		=	new ReturnedServiceDrugsHeaderTbl();
			boolean saveFlag						=	false;
			String deliveryDate						=	"";	
			
			Date date								=	new Date();
			Calendar cal 							= 	Calendar.getInstance();
			int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
			PatientDetailsTbl pat					=	new PatientDetailsTbl();
			pat.setGeneratedTime(cal.getTime());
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
			if(request.getParameter("patId") != null && request.getParameter("patId") != "") {
				pat.setPatientId(request.getParameter("patId"));
				rsht.setPatientDetailsTbl(pat);
			}
			EpisodeDetailsTbl ed					=	new EpisodeDetailsTbl();
			ed.setGeneratedTime(cal.getTime());
			String episodeId						=	"";
			synchronized (this) {
				episodeId								=		util.getCurrentRunningNumber(2002,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(episodeId!=null && !episodeId.equals("")){
					ed.setEpisodeId(episodeId);
					boolean flag	=	dao.save(ed);
					if(flag){
						util.updateCurrentRunningNumber(2002, year, user.getMasterServiceEntityTbl().getServiceEntityId(), episodeId);
					}
				}
			}
			rsht.setEpisodeDetailsTbl(ed);
			if(request.getParameter("billNo") != null && !request.getParameter("billNo").equals("")) {
				rsht.setInvoiceNo(request.getParameter("billNo"));
			}
			rsht.setGeneratedBy(genBy);
			rsht.setGeneratedDate(date);
			rsht.setGeneratedTime(cal.getTime());
			ArrayList<PharmacyStockIssueItemTbl> arrayList	= 	null;
			PharmacyStockIssueItemTbl psit					=	null;
			String billingNo								=	null;
			if(request.getParameter("billNo")!=null && !request.getParameter("billNo").equals("")){
				billingNo									=	request.getParameter("billNo");
			}
			arrayList										=	dao.getPharDetails(billingNo);
			Iterator it										=	arrayList.iterator();
			while(it.hasNext()) {
				psit										=	(PharmacyStockIssueItemTbl)it.next();
				
				if(psit.getPharStockIssueHeaderTbl()!=null){
					rsht.setPharStockIssueHeaderTbl(psit.getPharStockIssueHeaderTbl());
				}
				
			}
			synchronized (this) {
				String returnedId 						= 	util.getCurrentRunningNumber(1073,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(returnedId!=null && !returnedId.equals("")){
					rsht.setReturnedId(returnedId);
					saveFlag								=	dao.save(rsht);
					if(saveFlag){
						util.updateCurrentRunningNumber(1073, year, user.getMasterServiceEntityTbl().getServiceEntityId(), returnedId);
					}
				}
			}
			MsMatServiceHeaderSpTbl mat				=	null;
			MasterStoreTbl store					=	null;
			MasterLocationTbl loc					=	null;
			ArrayList list							=	new ArrayList();
			ArrayList list1							=	new ArrayList();
			DrugsReturnVO	drugsVO					=	new DrugsReturnVO();
			Double totDisc							=	0.0;
			boolean flagItem 						=	false;
			
			if(saveFlag) {
				if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
					int length	=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
					for(int i =1;i<=length;i++){
						if(request.getParameter("returningQty"+i) != null && !request.getParameter("returningQty"+i).equals("0") && !request.getParameter("returningQty"+i).equals("")) {
							rsit = new RetServiceDrugsItemTbl();
							rsit.setReturnedServiceDrugsHeaderTbl(rsht);
							rsit.setLineItemId(i);					
							if(request.getParameter("drugsId"+i) != null && !request.getParameter("drugsId"+i).equals("")) {
								drugsVO.setMaterialDocumentId(request.getParameter("drugsId"+i));
								mat	=	new MsMatServiceHeaderSpTbl();
								mat.setMaterialServiceSpId(request.getParameter("drugsId"+i));
								rsit.setMsMatServiceHeaderSpTbl(mat);
							}
							if(request.getParameter("drugsName"+i) != null && !request.getParameter("drugsName"+i).equals("")) {
								drugsVO.setDrugsName(request.getParameter("drugsName"+i));
								String drgId 	  =	util.getIDFromDesc("materialDesc", "materialServiceSpId", "MsMatServiceHeaderSpTbl",request.getParameter("drugsName"+i));
								if(drgId!=null && !drgId.equals("")){
									mat	=	new MsMatServiceHeaderSpTbl();
									mat.setMaterialServiceSpId(drgId);
								}
							}
							if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
								drugsVO.setPlant(request.getParameter("locationId1"));
							}
							if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
								drugsVO.setStorageLoc(request.getParameter("storeId1"));
							}
							String storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId"+i));
							String locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId"+i));
							if(storeId!=null && !storeId.equals("")){
								store	=	new MasterStoreTbl();
								store.setStoreId(Integer.parseInt(storeId));
								rsit.setMasterStoreTbl(store);
							}
							if(locationId!=null && !locationId.equals("")){
								loc	=	new MasterLocationTbl();
								loc.setLocationId(Integer.parseInt(locationId));
								rsit.setMasterLocationTbl(loc);
							}
							if(request.getParameter("batchNo"+i) != null && !request.getParameter("batchNo"+i).equals("")) {
								drugsVO.setBatchNo(request.getParameter("batchNo"+i));
								rsit.setBatchNo(request.getParameter("batchNo"+i));
							}
							String costCenter	=	util.getCostCenter().trim();
							drugsVO.setCostCenter(costCenter);
							if(request.getParameter("expDate"+i) != null && !request.getParameter("expDate"+i).equals("")) {
								drugsVO.setExpDate(request.getParameter("expDate"+i));
								rsit.setExpDate(sd.parse(request.getParameter("expDate"+i)));
							}
							if(request.getParameter("mrp"+i) != null && !request.getParameter("mrp"+i).equals("")) {
								drugsVO.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
								rsit.setUnitPrice(Float.parseFloat(request.getParameter("mrp"+i)));
							} 
							if(request.getParameter("stock"+i) != null && !request.getParameter("stock"+i).equals("")) {
								drugsVO.setMaterialNo(request.getParameter("stock"+i));
								rsit.setConfirmedQty(Integer.parseInt(request.getParameter("stock"+i)));
							}
							if(request.getParameter("drugCfrmQty"+i) != null && !request.getParameter("drugCfrmQty"+i).equals("")) {
								drugsVO.setOrderedQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
								rsit.setOrderedQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
							}
							if(request.getParameter("drugAmount"+i) != null && !request.getParameter("drugAmount"+i).equals("")) {
								drugsVO.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
							}
							if(request.getParameter("retQty"+i) != null && !request.getParameter("retQty"+i).equals("")) {
								drugsVO.setReturnedQuantity(Integer.parseInt(request.getParameter("retQty"+i)));
								int returnQty	=	Integer.parseInt(request.getParameter("retQty"+i));
								String drugId	=	request.getParameter("drugsId"+i);
								int retQnty		=	dao.getRetQty(returnQty, rsht.getInvoiceNo(),rsht.getPharStockIssueHeaderTbl().getStockIssueId(),drugId);
								if(retQnty > 0){
									rsit.setReturnedQuantity(retQnty);
								}
							}//returningQty
							if(request.getParameter("returningQty"+i) != null && !request.getParameter("returningQty"+i).equals("")) {
								drugsVO.setReturningQuantity(Integer.parseInt(request.getParameter("returningQty"+i)));
								rsit.setReturnedQuantity(Integer.parseInt(request.getParameter("returningQty"+i)));
								psit.setReturnQuantity(Integer.parseInt(request.getParameter("returningQty"+i)));
								int returningQty	=	Integer.parseInt(request.getParameter("returningQty"+i));
								String drugId		=	request.getParameter("drugsId"+i);
								int retQnty			=	dao.getRetQty(returningQty, rsht.getInvoiceNo(),rsht.getPharStockIssueHeaderTbl().getStockIssueId(),drugId);
								int retQty1			=	0;
								retQty1				=	returningQty	+	retQnty	;
								dao.updateRetQty(retQty1, rsht.getInvoiceNo(), rsht.getPharStockIssueHeaderTbl().getStockIssueId(),drugId);
								
							}
							if(request.getParameter("price"+i) != null && !request.getParameter("price"+i).equals("")) {
								drugsVO.setPrice(Double.parseDouble(request.getParameter("price"+i)));
								rsit.setUnitPrice(Float.parseFloat(request.getParameter("price"+i)));
							}
							if(request.getParameter("disc"+i) != null && !request.getParameter("disc"+i).equals("")) {
								drugsVO.setDiscPer(request.getParameter("disc"+i));
							}
							if(request.getParameter("discAmt"+i) != null && !request.getParameter("discAmt"+i).equals("")) {
								drugsVO.setDiscAmt(request.getParameter("discAmt"+i));
								Double disc=Double.parseDouble(request.getParameter("discAmt"+i));
								totDisc	=	totDisc + disc;
							}
							if(request.getParameter("vatPer"+i) != null && !request.getParameter("vatPer"+i).equals("")) {
								drugsVO.setVatPer(request.getParameter("vatPer"+i));
							}
							if(request.getParameter("vatAmt"+i) != null && !request.getParameter("vatAmt"+i).equals("")) {
								drugsVO.setVatAmt(request.getParameter("vatAmt"+i));
							}
							if(request.getParameter("reasonForReturn"+i) != null && !request.getParameter("reasonForReturn"+i).equals("")) {
								MasterReasonReturnTbl mrt	=	null;
								mrt	=	new MasterReasonReturnTbl();
								mrt.setReasonDesc(request.getParameter("reasonForReturn"+i));
								util.save(mrt);
								rsit.setMasterReasonReturnTbl(mrt);
								
								drugsVO.setReasonForReturn(request.getParameter("reasonForReturn"+i));
							}
							if(deliveryDate!=null && !deliveryDate.equals("")){
								drugsVO.setDeliveryDate(deliveryDate);
								rsit.setDeliveryDate(util.convertStringToDateFormat(deliveryDate));
							}
							list.add(drugsVO);
							
							Date dt	=	psit.getPharStockIssueHeaderTbl().getGeneratedDate();
							Date date1 = new Date();
							Calendar cal1 = Calendar.getInstance();
						    cal1.setTime(dt);
						    cal1.add(Calendar.MONTH, 3);
						    java.util.Date expirationDate = cal1.getTime();
						    SimpleDateFormat    sdf1	=	new SimpleDateFormat("yyyy-MM-dd");
						    String dt1	=	sdf1.format(expirationDate);
						    String dt2	=	sdf1.format(date1);
							
						    if(dt1.compareTo(dt2)>0){
						    	flagItem = util.save(rsit);//comments
						    	if(flagItem){
						    		request.setAttribute("status", "Pharmacy Stock Returned Sucessfully");
						    	}else{
						    		request.setAttribute("status", "Pharmacy Stock Returned Failed");
						    	}
				        	}
						    else{
						    	request.setAttribute("status", "Stock cannot be Return After 3Months");
						    }
						}
						else{
							rsit = new RetServiceDrugsItemTbl();	
							rsit.setReturnedServiceDrugsHeaderTbl(rsht);
							rsit.setLineItemId(i);
							if(request.getParameter("drugsId"+i) != null && !request.getParameter("drugsId"+i).equals("")) {
								drugsVO.setMaterialDocumentId(request.getParameter("drugsId"+i));
								mat	=	new MsMatServiceHeaderSpTbl();
								mat.setMaterialServiceSpId(request.getParameter("drugsId"+i));
								rsit.setMsMatServiceHeaderSpTbl(mat);
							}
							if(request.getParameter("drugsName"+i) != null && !request.getParameter("drugsName"+i).equals("")) {
								drugsVO.setDrugsName(request.getParameter("drugsName"+i));
								String drgId 	  =	util.getIDFromDesc("materialDesc", "materialServiceSpId", "MsMatServiceHeaderSpTbl",request.getParameter("drugsName"+i));
								if(drgId!=null && !drgId.equals("")){
									mat	=	new MsMatServiceHeaderSpTbl();
									mat.setMaterialServiceSpId(drgId);
								}
							}
							if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
								drugsVO.setPlant(request.getParameter("locationId1"));
							}
							if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
								drugsVO.setStorageLoc(request.getParameter("storeId1"));
							}
							String storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId"+i));
							String locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId"+i));
							if(storeId!=null && !storeId.equals("")){
								store	=	new MasterStoreTbl();
								store.setStoreId(Integer.parseInt(storeId));
								rsit.setMasterStoreTbl(store);
								drugsVO.setStorageLoc(request.getParameter("storeId"+i));
							}
							if(locationId!=null && !locationId.equals("")){
								loc	=	new MasterLocationTbl();
								loc.setLocationId(Integer.parseInt(locationId));
								rsit.setMasterLocationTbl(loc);
								drugsVO.setPlant(request.getParameter("locationId"+i));
								
							}
							if(request.getParameter("batchNo"+i) != null && !request.getParameter("batchNo"+i).equals("")) {
								drugsVO.setBatchNo(request.getParameter("batchNo"+i));
								rsit.setBatchNo(request.getParameter("batchNo"+i));
							}
							String costCenter	=	util.getCostCenter().trim();
							drugsVO.setCostCenter(costCenter);
							if(request.getParameter("expDate"+i) != null && !request.getParameter("expDate"+i).equals("")) {
								drugsVO.setExpDate(request.getParameter("expDate"+i));
								rsit.setExpDate(sd.parse(request.getParameter("expDate"+i)));
							}
							if(request.getParameter("mrp"+i) != null && !request.getParameter("mrp"+i).equals("")) {
								drugsVO.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
								rsit.setUnitPrice(Float.parseFloat(request.getParameter("mrp"+i)));
							} 
							if(request.getParameter("stock"+i) != null && !request.getParameter("stock"+i).equals("")) {
								drugsVO.setMaterialNo(request.getParameter("stock"+i));
								rsit.setConfirmedQty(Integer.parseInt(request.getParameter("stock"+i)));
							}
							if(request.getParameter("drugCfrmQty"+i) != null && !request.getParameter("drugCfrmQty"+i).equals("")) {
								drugsVO.setOrderedQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
								rsit.setOrderedQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
							}
							if(request.getParameter("drugAmount"+i) != null && !request.getParameter("drugAmount"+i).equals("")) {
								drugsVO.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
							}
							if(request.getParameter("retQty"+i) != null && !request.getParameter("retQty"+i).equals("")) {
								drugsVO.setReturnedQuantity(Integer.parseInt(request.getParameter("retQty"+i)));
								int returnQty	=	Integer.parseInt(request.getParameter("retQty"+i));
								String drugId	=	request.getParameter("drugsId"+i);
								int retQnty		=	dao.getRetQty(returnQty, rsht.getInvoiceNo(),rsht.getPharStockIssueHeaderTbl().getStockIssueId(),drugId);
								if(retQnty > 0){
									rsit.setReturnedQuantity(retQnty);
								}
							}
							if(request.getParameter("returningQty"+i) == null || request.getParameter("returningQty"+i).equals("") || request.getParameter("returningQty"+i).equals("0") ) {//checking for null and empty and zero conditions
								drugsVO.setReturningQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
								rsit.setReturnedQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
								psit.setReturnQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
								int returningQty	=	Integer.parseInt(request.getParameter("drugCfrmQty"+i));
								String drugId		=	request.getParameter("drugsId"+i);
								int retQty1			=	0;
								retQty1				=	returningQty;
								dao.updateRetQty(retQty1, rsht.getInvoiceNo(), rsht.getPharStockIssueHeaderTbl().getStockIssueId(),drugId);
								
							}
							if(request.getParameter("price"+i) != null && !request.getParameter("price"+i).equals("")) {
								drugsVO.setPrice(Double.parseDouble(request.getParameter("price"+i)));
								rsit.setUnitPrice(Float.parseFloat(request.getParameter("price"+i)));
							}
							if(request.getParameter("disc"+i) != null && !request.getParameter("disc"+i).equals("")) {
								drugsVO.setDiscPer(request.getParameter("disc"+i));
							}
							if(request.getParameter("discAmt"+i) != null && !request.getParameter("discAmt"+i).equals("")) {
								drugsVO.setDiscAmt(request.getParameter("discAmt"+i));
								Double disc=Double.parseDouble(request.getParameter("discAmt"+i));
								totDisc	=	totDisc + disc;
							}
							if(request.getParameter("vatPer"+i) != null && !request.getParameter("vatPer"+i).equals("")) {
								drugsVO.setVatPer(request.getParameter("vatPer"+i));
							}
							if(request.getParameter("vatAmt"+i) != null && !request.getParameter("vatAmt"+i).equals("")) {
								drugsVO.setVatAmt(request.getParameter("vatAmt"+i));
							}
							if(request.getParameter("reasonForReturn"+i) != null && !request.getParameter("reasonForReturn"+i).equals("")) {
								MasterReasonReturnTbl mrt	=	null;
								mrt	=	new MasterReasonReturnTbl();
								mrt.setReasonDesc(request.getParameter("reasonForReturn"+i));
								util.save(mrt);
								rsit.setMasterReasonReturnTbl(mrt);
								drugsVO.setReasonForReturn(request.getParameter("reasonForReturn"+i));
							}
							if(deliveryDate!=null && !deliveryDate.equals("")){
								drugsVO.setDeliveryDate(deliveryDate);
								rsit.setDeliveryDate(util.convertStringToDateFormat(deliveryDate));
							}
							list1.add(drugsVO);
						}
					}
				}
			} else{
				request.setAttribute("status", "Pharmacy Stock Return failed");
			}
		} catch(Exception e) {	
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	
	//Pharmacy Stock return with vat and discount lineitemwise
	
	public ActionForward savePharmacyStockReturnWithVat(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		SimpleDateFormat sd							=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			RetServiceDrugsItemTbl rsit				=	null;
			ReturnedServiceDrugsHeaderTbl rsht		=	new ReturnedServiceDrugsHeaderTbl();
			boolean saveFlag						=	true;
			String invoiceNo						=	null;
			String billingNo						=	null;  
			Integer pharCofmQty 					= 0;
			Date date								=	new Date();
			Long tidNo                              = 0l;
			Calendar cal 							= 	Calendar.getInstance();
			int year 								= 	Calendar.getInstance().get(Calendar.YEAR);

			PatientDetailsTbl pat					=	new PatientDetailsTbl();
			MasterPaymentModeTbl mpt = new MasterPaymentModeTbl();
			MasterBankTbl mb         = new MasterBankTbl();
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy							=	user.getUserName()+"-";
			String EmpCode                          =   "";
			if(user.getEmpDetailsTbl()!=null){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(user!=null){
			 EmpCode=user.getEmpDetailsTbl().getEmpCode();
		    }
			MasterGstTaxTbl cgst = null;
			MasterGstTaxTbl sgst = null;
			MasterGstTaxTbl igst = null;
			
			if(request.getParameter("patId") != null && !request.getParameter("patId").equals("")) {
				pat.setPatientId(request.getParameter("patId"));
				rsht.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("billNo") != null && !request.getParameter("billNo").equals("")) {
				rsht.setInvoiceNo(request.getParameter("billNo"));
				billingNo			=	request.getParameter("billNo");
			}
			
			rsht.setGeneratedBy(genBy);
			rsht.setGeneratedDate(date);
			rsht.setGeneratedTime(cal.getTime());
			if(request.getParameter("paymentMode2")!=null &&  !request.getParameter("paymentMode2").equals("")){
				if(request.getParameter("paymentMode2").equalsIgnoreCase("1001") || request.getParameter("paymentMode2").equalsIgnoreCase("1007") ){//cash
					if(request.getParameter("chequeDate2")!=null && !request.getParameter("chequeDate2").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate2"));
						rsht.setChequeDate(converteddate);
					}else{
						rsht.setChequeDate(null);
					}
				}else if(request.getParameter("paymentMode2").equalsIgnoreCase("1002")||request.getParameter("paymentMode2").equalsIgnoreCase("1003")){
					
					if(request.getParameter("tid2")!=null && !request.getParameter("tid2").equals("")){
						tidNo			=	Long.parseLong(request.getParameter("tid2"));
						rsht.setTidNo(tidNo);
					}
					else{
						rsht.setTidNo(null);
					}
					if(request.getParameter("chequeDate2")!=null && !request.getParameter("chequeDate2").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate2"));
						rsht.setChequeDate(converteddate);
					}else{
						rsht.setChequeDate(null);
					}
					if(request.getParameter("chequeNeftRno2")!=null && !request.getParameter("chequeNeftRno2").equals("")){
						rsht.setChequeNeftRno(request.getParameter("chequeNeftRno2"));	
					}
					else{
						rsht.setChequeNeftRno(null);
					}
					if(request.getParameter("holderName2")!= null && ! request.getParameter("holderName2").equals("")){
						rsht.setCardHolderName(request.getParameter("holderName2"));
					}
					else{
						rsht.setCardHolderName(null);
					}
					if(request.getParameter("cardNumber2")!=null && !request.getParameter("cardNumber2").equals("")){
						rsht.setCardNo(request.getParameter("cardNumber2"));	
					}
					else{
						rsht.setCardNo(null);
						
					}
					if(request.getParameter("cardType")!=null && !request.getParameter("cardType").equals("")){
						rsht.setCardType(request.getParameter("cardType"));
					}
					else{
						rsht.setCardType(null);
					}
					
					if(request.getParameter("bank2")!=null && !request.getParameter("bank2").equals("")){
						mb.setBankId(Integer.parseInt(request.getParameter("bank2")));
						rsht.setMasterBankTbl(mb);
					}
					else{
						rsht.setMasterBankTbl(null);
					}
				}else{
					
					if(request.getParameter("tid2")!=null && !request.getParameter("tid2").equals("")){
						tidNo			=	Long.parseLong(request.getParameter("tid2"));
						rsht.setTidNo(tidNo);
					}
					else{
						rsht.setTidNo(null);
					}
					if(request.getParameter("chequeDate2")!=null && !request.getParameter("chequeDate2").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate2"));
						rsht.setChequeDate(converteddate);
					}else{
						rsht.setChequeDate(null);
					}
					if(request.getParameter("chequeNeftRno2")!=null && !request.getParameter("chequeNeftRno2").equals("")){
						rsht.setChequeNeftRno(request.getParameter("chequeNeftRno2"));	
					}
					else{
						rsht.setChequeNeftRno(null);
					}
					if(request.getParameter("holderName2")!= null && ! request.getParameter("holderName2").equals("")){
						rsht.setCardHolderName(request.getParameter("holderName2"));
					}
					else{
						rsht.setCardHolderName(null);
					}
					if(request.getParameter("cardNumber2")!=null && !request.getParameter("cardNumber2").equals("")){
						rsht.setCardNo(request.getParameter("cardNumber2"));	
					}
					else{
						rsht.setCardNo(null);
						
					}
					if(request.getParameter("cardType")!=null && !request.getParameter("cardType").equals("")){
						rsht.setCardType(request.getParameter("cardType"));
					}
					else{
						rsht.setCardType(null);
					}
					
					if(request.getParameter("bank2")!=null && !request.getParameter("bank2").equals("")){
						mb.setBankId(Integer.parseInt(request.getParameter("bank2")));
						rsht.setMasterBankTbl(mb);
					}
					else{
						rsht.setMasterBankTbl(null);
					}		
				}
				
			
				mpt.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode2")));
				rsht.setMasterPaymentModeTbl(mpt);
			}
			
			ArrayList<PharmacyStockIssueItemTbl> arrayList	= 	null;
			PharmacyStockIssueItemTbl psit					=	null;
			
			arrayList										=	dao.getPharDetails(billingNo);
			Iterator it										=	arrayList.iterator();
			while(it.hasNext()) {
				psit										=	(PharmacyStockIssueItemTbl)it.next();
				rsht.setEpisodeDetailsTbl(psit.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl());
				if(psit.getPharStockIssueHeaderTbl()!=null){
					rsht.setPharStockIssueHeaderTbl(psit.getPharStockIssueHeaderTbl());
				}
				if(rsht.getPharStockIssueHeaderTbl()!=null){
				}
				if(rsht.getInvoiceNo()!=null && !rsht.getInvoiceNo().equals("")){
					invoiceNo			=	rsht.getInvoiceNo();
				}
				if(psit.getConfirmQuantity()!=null) {
					pharCofmQty  =  psit.getConfirmQuantity();
				}
				
			}
			Date dt	=	psit.getPharStockIssueHeaderTbl().getGeneratedDate();
			Date date1 = new Date();
			Calendar cal1 = Calendar.getInstance();
		    cal1.setTime(dt);
		    cal1.add(Calendar.MONTH, 3);
		    java.util.Date expirationDate = cal1.getTime();
		    SimpleDateFormat    sdf1	=	new SimpleDateFormat("yyyy-MM-dd");
		    String dt1				=	sdf1.format(expirationDate);
		    String dt2				=	sdf1.format(date1);
		   
			if(dt1.compareTo(dt2)>0){
				if(request.getParameter("totRetAmount")!=null && !request.getParameter("totRetAmount").equals("")){
					rsht.setTotalAmount(Double.parseDouble(request.getParameter("totRetAmount")));
				}
				if(request.getParameter("returnAmt")!=null && !request.getParameter("returnAmt").equals("")){
					rsht.setReturnedAmount(Double.parseDouble(request.getParameter("returnAmt")));
				}
				if(request.getParameter("retDiscAmt") != null && !request.getParameter("retDiscAmt").equals("")) {
					rsht.setTotalDiscountAmount(Double.parseDouble(request.getParameter("retDiscAmt")));
				}
				//gst total amt
				if(request.getParameter("GSTAmt") != null && !request.getParameter("GSTAmt").equals("")) {
					rsht.setTotalGstAmount(Double.parseDouble(request.getParameter("GSTAmt")));
				}else{
					rsht.setTotalGstAmount(0.0);
				}
				String returnedId 							=	"";
				String invoiceRefNo							=	"";
				String paymentRefNo							=	"";
				String matRefNo								=	"";
			
					returnedId 						= 	util.getCurrentRunningNumberAndUpdateWithYear(1073,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
			
				if(returnedId!=null && !returnedId.equals("")){
					rsht.setReturnedId(returnedId);
					//Added for differentiate between before gst(vat) prints and after gst prints
					rsht.setGstFlag("1");
					if(saveFlag){
						invoiceRefNo	=	returnedId+"DG";
						paymentRefNo	=	returnedId+"DZ";
						matRefNo		=	returnedId+"SA";
					}
				}
				String ipAddress	=	util.getClientIpAddress(request);
				
				MsMatServiceHeaderSpTbl mat				=	null;
				MasterStoreTbl store					=	null;
				MasterLocationTbl loc					=	null;
				ArrayList list							=	new ArrayList();
				ArrayList itemList						=	new ArrayList();
				ArrayList listDZ						=	new ArrayList();
				Double totVatAmt						=	0.0;
				if(saveFlag) {
					if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
						int length	=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
						for(int i =1;i<=length;i++){
							DrugsReturnVO	drugsVO					=	new DrugsReturnVO();
							if(request.getParameter("returningQty"+i) != null && !request.getParameter("returningQty"+i).equals("0") && !request.getParameter("returningQty"+i).equals("")) {
								rsit = new RetServiceDrugsItemTbl();
								rsit.setReturnedServiceDrugsHeaderTbl(rsht);
								rsit.setLineItemId(i);
								if(request.getParameter("drugsId"+i) != null && !request.getParameter("drugsId"+i).equals("")) {
									drugsVO.setMaterialDocumentId(request.getParameter("drugsId"+i));
									mat	=	new MsMatServiceHeaderSpTbl();
									mat.setMaterialServiceSpId(request.getParameter("drugsId"+i));
									rsit.setMsMatServiceHeaderSpTbl(mat);
									drugsVO.setMaterialNo(request.getParameter("drugsId"+i));
								}
								if(request.getParameter("drugsName"+i) != null && !request.getParameter("drugsName"+i).equals("")) {
									drugsVO.setDrugsName(request.getParameter("drugsName"+i));
									drugsVO.setMaterialDesc(request.getParameter("drugsName"+i));
								}
								String locationId = "";
								if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
									locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId"+i));
									drugsVO.setPlant(locationId);
								}
								String storeId = "";
								if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
									storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId"+i));
									drugsVO.setStorageLoc(storeId);
								}
								if(storeId!=null && !storeId.equals("")){
									store	=	new MasterStoreTbl();
									store.setStoreId(Integer.parseInt(storeId));
									rsit.setMasterStoreTbl(store);
								}
								if(locationId!=null && !locationId.equals("")){
									loc	=	new MasterLocationTbl();
									loc.setLocationId(Integer.parseInt(locationId));
									rsit.setMasterLocationTbl(loc);
								}
								if(request.getParameter("batchNo"+i) != null && !request.getParameter("batchNo"+i).equals("")) {
									drugsVO.setBatchNo(request.getParameter("batchNo"+i));
									rsit.setBatchNo(request.getParameter("batchNo"+i));
								}
								String costCenter	=	util.getCostCenter().trim();
								drugsVO.setCostCenter(costCenter);
								if(request.getParameter("expDate"+i) != null && !request.getParameter("expDate"+i).equals("")) {
									drugsVO.setExpDate(request.getParameter("expDate"+i));
									rsit.setExpDate(sd.parse(request.getParameter("expDate"+i)));
								}
								if(request.getParameter("mrp"+i) != null && !request.getParameter("mrp"+i).equals("")) {
									drugsVO.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
									rsit.setUnitPrice(Float.parseFloat(request.getParameter("mrp"+i)));
								}
								//cgstAmt
								if(request.getParameter("cgstAmt"+i) != null && !request.getParameter("cgstAmt"+i).equals("")) {
									rsit.setCgstItemAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
								}else{
									rsit.setCgstItemAmt(0.0);
								}
								//sgstAmt
								if(request.getParameter("sgstAmt"+i) != null && !request.getParameter("sgstAmt"+i).equals("")) {
									rsit.setSgstItemAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
								}else{
									rsit.setSgstItemAmt(0.0);
								}
								//igstAmt
								if(request.getParameter("igstAmt"+i) != null && !request.getParameter("igstAmt"+i).equals("")) {
									rsit.setIgstItemAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
								}else{
									rsit.setIgstItemAmt(0.0);
								}
								//cgstId
								if(request.getParameter("cgstId"+i) != null && !request.getParameter("cgstId"+i).equals("")) {
									cgst	= new MasterGstTaxTbl();
									cgst.setGstTaxId(Integer.parseInt(request.getParameter("cgstId"+i)));
									rsit.setCgstTaxId(cgst);
								}
								//sgstID
								if(request.getParameter("sgstId"+i) != null && !request.getParameter("sgstId"+i).equals("")) {
									sgst	= new MasterGstTaxTbl();
									sgst.setGstTaxId(Integer.parseInt(request.getParameter("sgstId"+i)));
									rsit.setSgstTaxId(sgst);
								}
								//igstID
								if(request.getParameter("igstId"+i) != null && !request.getParameter("igstId"+i).equals("")) {
									igst	= new MasterGstTaxTbl();
									igst.setGstTaxId(Integer.parseInt(request.getParameter("igstId"+i)));
									rsit.setIgstTaxId(igst);
								}
								if(request.getParameter("drugCfrmQty"+i) != null && !request.getParameter("drugCfrmQty"+i).equals("")) {
									drugsVO.setOrderedQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
									drugsVO.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
									rsit.setConfirmedQty(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
								}
								if(request.getParameter("drugAmount"+i) != null && !request.getParameter("drugAmount"+i).equals("")) {
									drugsVO.setItemAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
								}
								if(request.getParameter("retQty"+i) != null && !request.getParameter("retQty"+i).equals("")) {
									drugsVO.setReturnedQuantity(Integer.parseInt(request.getParameter("retQty"+i)));
									int returnQty	=	Integer.parseInt(request.getParameter("retQty"+i));
									if(returnQty > 0){
										rsit.setReturnedQuantity(returnQty);
									}
								}
								if(request.getParameter("returningQty"+i) != null && !request.getParameter("returningQty"+i).equals("")) {
									drugsVO.setReturningQuantity(Integer.parseInt(request.getParameter("returningQty"+i)));
									rsit.setReturnedQuantity(Integer.parseInt(request.getParameter("returningQty"+i)));
								}else{
									drugsVO.setReturningQuantity(0);
								}
								if(request.getParameter("price"+i) != null && !request.getParameter("price"+i).equals("")) {
									drugsVO.setPrice(Double.parseDouble(request.getParameter("price"+i)));
									rsit.setReturnAmount(Double.parseDouble(request.getParameter("price"+i)));
								}
								if(request.getParameter("disc"+i) != null && !request.getParameter("disc"+i).equals("")) {
									drugsVO.setDiscPer(request.getParameter("disc"+i));
								}
								if(request.getParameter("discAmtForRet"+i) != null && !request.getParameter("discAmtForRet"+i).equals("")) {
									drugsVO.setDiscAmt(request.getParameter("discAmtForRet"+i));
									rsit.setDiscountAmount(Double.parseDouble(request.getParameter("discAmtForRet"+i)));
								}
								if(request.getParameter("vatPer"+i) != null && !request.getParameter("vatPer"+i).equals("")) {
									drugsVO.setVatPer(request.getParameter("vatPer"+i));
								}
								if(request.getParameter("vatAmtForRet"+i) != null && !request.getParameter("vatAmtForRet"+i).equals("")) {
									drugsVO.setVatAmt(request.getParameter("vatAmtForRet"+i));
									rsit.setVatAmount(Double.parseDouble(request.getParameter("vatAmtForRet"+i)));
									Double vat=(Double.parseDouble(request.getParameter("vatAmtForRet"+i)));
									totVatAmt	=	totVatAmt + vat;
									drugsVO.setTotlLineItemRetVatAmt(totVatAmt);
								}else{
									drugsVO.setVatAmt("0");
									rsit.setVatAmount(0d);
									drugsVO.setTotlLineItemRetVatAmt(totVatAmt);
								}
								if(request.getParameter("reasonForReturn"+i) != null && !request.getParameter("reasonForReturn"+i).equals("")) {
									MasterReasonReturnTbl mrt	=	null;
									mrt	=	new MasterReasonReturnTbl();
									mrt.setReasonDesc(request.getParameter("reasonForReturn"+i));
									int reasonId	=	util.saveForID(mrt);
									mrt.setReasonId(reasonId);
									rsit.setMasterReasonReturnTbl(mrt);
									drugsVO.setReasonForReturn(request.getParameter("reasonForReturn"+i));
								}
								rsit.setReturnApprovalFlag((byte)0);
								if(request.getParameter("billNo") != null && !request.getParameter("billNo").equals("")) {
									drugsVO.setBillingNo(request.getParameter("billNo"));
								}
								if(request.getParameter("totRetAmount") != null && !request.getParameter("totRetAmount").equals("")) {
									drugsVO.setItemTotalAmount(Double.parseDouble(request.getParameter("totRetAmount")));
								}
								if(request.getParameter("retDiscAmt") != null && !request.getParameter("retDiscAmt").equals("")) {
									drugsVO.setTotlLineItemRetDiscAmt(Double.parseDouble(request.getParameter("retDiscAmt")));
								}
								if(request.getParameter("returnAmt")!=null && !request.getParameter("returnAmt").equals("")){
									drugsVO.setNetAmount(Double.parseDouble(request.getParameter("returnAmt")));
								}
								
								if(rsht!=null && rsht.getPatientDetailsTbl()!=null && rsht.getPatientDetailsTbl().getPatientId()!=null && !rsht.getPatientDetailsTbl().getPatientId().equals("")){
									drugsVO.setPatientId(rsht.getPatientDetailsTbl().getPatientId());
								}
								
								if(rsht.getGeneratedDate()!=null && !rsht.getGeneratedDate().equals("")){
									drugsVO.setGeneratedDate(rsht.getGeneratedDate());
								}
								if(user!=null && user.getMasterServiceEntityTbl()!=null && user.getMasterServiceEntityTbl().getServiceEntityCode()!=null && !user.getMasterServiceEntityTbl().getServiceEntityCode().equals("")){
									drugsVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								}
								if(drugsVO.getMaterialNo()!=null && !drugsVO.getMaterialNo().equals("")){
									String pcenter			=	dao.getProfitCenter(drugsVO.getMaterialNo());
									if(pcenter!=null && !pcenter.equals("")){
										drugsVO.setProfitCenter(pcenter);
									}
								}
								drugsVO.setGeneratedBy(genBy);
								if(rsht.getEpisodeDetailsTbl()!=null && rsht.getEpisodeDetailsTbl().getEpisodeId()!=null && !rsht.getEpisodeDetailsTbl().getEpisodeId().equals("")){
									drugsVO.setEpisodeId(rsht.getEpisodeDetailsTbl().getEpisodeId());
								}
								drugsVO.setStockReductionRefNo(matRefNo);
								
								itemList.add(rsit);
								//util.save(rsit);
								list.add(drugsVO);
								listDZ.add(drugsVO);
							}
						}
						if(totVatAmt!=null){
							rsht.setTotalVatAmount(totVatAmt);
						}
						
						synchronized(this) {
							if(list.size()>0){
								rsht.setInvoiceRefNo(invoiceRefNo);
								rsht.setPaymentRefNo(paymentRefNo);
								rsht.setIpAddress(ipAddress);
								rsht.setStockCancelRefNo(matRefNo);
								
								util.save(rsht);
								Iterator itemIt	=	itemList.iterator();
								while(itemIt.hasNext()){
									RetServiceDrugsItemTbl retItem	=	(RetServiceDrugsItemTbl)itemIt.next();
									util.save(retItem);
								}
								
								Iterator it1 	=	list.iterator();
					    		while(it1.hasNext()){
					    			DrugsReturnVO drugs	=	(DrugsReturnVO)it1.next();
					    			
					    			//int totalReturned	=	drugs.getReturnedQuantity()+drugs.getReturningQuantity();
					    			PharmacyStockIssueItemTbl pharamcyStckissueTbl = dao.getCurrentReturnQty(rsht.getPharStockIssueHeaderTbl().getStockIssueId(),drugs.getMaterialNo(),drugs.getBatchNo());			    			
					    			Integer confirmQuantity = 0;
					    			if(pharamcyStckissueTbl.getConfirmQuantity()!=null) {
					    				confirmQuantity=pharamcyStckissueTbl.getConfirmQuantity();
					    			}
					    			Integer returnQuantity = 0;
					    			if(pharamcyStckissueTbl.getReturnQuantity()!=null) {
					    				returnQuantity=pharamcyStckissueTbl.getReturnQuantity();
					    			}
					    			int totalReturned = 0;
					    			if(returnQuantity!=null && drugs.getReturningQuantity()!=null) {
					    				totalReturned = returnQuantity+ +drugs.getReturningQuantity();
					    			}
					    			
					    			if(confirmQuantity != null && returnQuantity != null && confirmQuantity > returnQuantity ) {
					    				int updatedRow = dao.updateRetQtyForPharmacy(totalReturned, rsht.getInvoiceNo(), rsht.getPharStockIssueHeaderTbl().getStockIssueId(),drugs.getMaterialNo(),drugs.getBatchNo());
					    				//Updating stock And Payment after returning
					    			}
					    			
					    		}
					    		String stockReturnNo = dao.updateStockAndPrice(list);
					    		
								if(stockReturnNo!=null && !stockReturnNo.equals("")){
									rsht.setStockCancelNo(stockReturnNo);
								}
						    		dao.updatePharInvCancel(invoiceNo);//setting pharmacy header tbl with cancel flag
						    		request.setAttribute("status", "Pharmacy Stock Returned Sucessfully");
						    		request.setAttribute("printPatientId",rsht.getInvoiceNo());
						    		request.setAttribute("returnedId",returnedId);
						    		
						    		//Generate pdf for Un Returned Items
									String pdfId = dao.printForPharmacyUnReturned(rsht.getInvoiceNo(),genBy,request.getRealPath("/"),request,EmpCode);
									String pdfId1 = dao.printForPharmacyUnReturnedwithoutLogo(rsht.getInvoiceNo(),genBy,request.getRealPath("/"),EmpCode);
									request.setAttribute("pdfUnReturnedId", pdfId);
									request.setAttribute("pdfUnReturnedId1", pdfId1);
					    		
								if(request.getParameter("retDiscAmt") != null && !request.getParameter("retDiscAmt").equals("")) {
								}else{
								}
								
								util.update(rsht);
							}//end of list size if
						}
						
					}//end of tablelength if
				} else{//failure of saving header return table
					request.setAttribute("status", "Pharmacy Stock Return failed");
				}
        	}else{
		    	request.setAttribute("status", "Stock cannot be Return After 90 Days");
		    }
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");	
	}

	
	//end of pharmacy stock return with vat and discount
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient ID
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward printReceipt(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		PharStockIssueHeaderTbl	pshBean			=	null;
		String patientId		=	request.getParameter("printPatientId");
		SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
		try{
			ArrayList arrayList 	=	util.tableDetails("PharStockIssueHeaderTbl", "patientDetailsTbl.patientId",patientId );
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				pshBean				=	(PharStockIssueHeaderTbl)it.next();
			}
			String patientid		=	"";
			String patientName		=	"";
			String contactNo		=	"";
			String episodeid		=	"";
			String paymentMode		=	"";
			String prescribedBy		=	"";
			String speciality		=	"";
			
			
			if(pshBean.getPatientDetailsTbl()!=null){
				patientName = util.getPatientFullName(pshBean.getPatientDetailsTbl());
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null && pshBean.getPatientDetailsTbl().getDob()!=null){
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMasterGenderTbl()!=null){
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMobile()!=null){
					contactNo		=	pshBean.getPatientDetailsTbl().getMobile();
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				patientid			=	pshBean.getPatientDetailsTbl().getPatientId();
			}
			
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				episodeid			=	pshBean.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				if(pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				}
			}
			if(pshBean.getMasterPaymentModeTbl()!=null){
				paymentMode			=	pshBean.getMasterPaymentModeTbl().getPaymentModeId().toString();
			}
			if(pshBean.getPrescribedBy()!=null){
				prescribedBy		=	pshBean.getPrescribedBy().toString();
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				episodeid			=	pshBean.getEpisodeDetailsTbl().getEpisodeId();
				if(episodeid!=null && !episodeid.equals("") && episodeid.startsWith("RTED")){
					
				}else if(pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					speciality = pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc();
				}
			}
		
			Date 		date		=	 new Date();
			Calendar	cal	 		=	 Calendar.getInstance();
			cal.getTime();
			String curentDate		=	 sdf1.format(date);
			Document document 		=	 new Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+patientid+".pdf";
			
			
			
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			document.add(new Paragraph("\n"));
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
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
			Paragraph mds			=	new Paragraph("OP PHARMACY BILL",FontFactory.getFont(FontFactory.COURIER_BOLD,16,Font.NORMAL));
			mds.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(mds);
			document.add(new Paragraph("\n"));
			
			document.add(new Paragraph("Particulars of the Patient	:",FontFactory.getFont(FontFactory.COURIER_BOLD,14)));
			document.add(new Paragraph("\n"));
	        float[] widths={0.3f,0.3f,0.3f,0.3f};
	        PdfPTable table = new PdfPTable(widths);
//	        table.set
	        table.getDefaultCell().setBorder(PdfPCell.BOX);
	        table.setWidthPercentage(100);

			Paragraph p1 = new  Paragraph("Patient ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p2 = new  Paragraph(": "+patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p3 = new  Paragraph("Bill No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph p4 = new  Paragraph(": "+patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			Paragraph n1 = 	new	 Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n2 =	new  Paragraph(": "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n3 =	new  Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph n4 =	new  Paragraph(": "+curentDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(n1);
			table.addCell(n2);
			table.addCell(n3);
			table.addCell(n4);
			Paragraph a1 = new Paragraph("Doctor Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a2 = new Paragraph(": "+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a3 = new Paragraph("Speciality",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph a4 = new Paragraph(":"+speciality,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			Paragraph c1 = new Paragraph("Contact No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c2 = new Paragraph(": "+contactNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c3 = new Paragraph("Mode Of Pyt",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph c4 = new Paragraph(": "+paymentMode,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			PdfPCell  g1 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g2 =	new PdfPCell(new  Paragraph("WB/NPG/783-S, WB/NPG/783-SB",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g3 =	new PdfPCell(new  Paragraph("Tin No",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
			PdfPCell  g4 =	new PdfPCell(new  Paragraph("36899324650",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
		
			table.addCell(g1);
			table.addCell(g2);
			table.addCell(g3);
			table.addCell(g4);
			document.add(table);
			//Govind
			
			//code1
			 	float[] widths5							=	{0.1f,0.35f,0.1f,0.15f,0.15f,0.2f,0.1f,0.15f};	
				PdfPTable table5 						=	new PdfPTable(widths5);
				table5.getDefaultCell().setBorder(PdfCell.BOX);
				table5.setWidthPercentage(100);
				int i									=	1;
	            ArrayList itemList 	=	util.tableDetails("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.patientDetailsTbl.patientId",patientId );
				Iterator itlist				=	itemList.iterator();
				
				while(itlist.hasNext()) {
					PharmacyStockIssueItemTbl item=(PharmacyStockIssueItemTbl)itlist.next();
	        		if(i==1) {
	        			PdfPCell cell21 =new PdfPCell(new Paragraph("SL No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	        			cell21.setPaddingBottom(5);
	        			table5.addCell(cell21);
	        			PdfPCell cell22 =new PdfPCell(new Paragraph("Product",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	        			cell22.setPaddingBottom(5);
	        			table5.addCell(cell22);
	        			PdfPCell cell23 =new PdfPCell(new Paragraph("Scheduled",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	        			cell23.setPaddingBottom(5);
	        			table5.addCell(cell23);
	        			PdfPCell cell24 =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	        			cell24.setPaddingBottom(5);
	                    table5.addCell(cell24);
	                    PdfPCell cell25 =new PdfPCell(new Paragraph("Expiry",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	         			cell25.setPaddingBottom(5);
	         			table5.addCell(cell25);
	         			PdfPCell cell26 =new PdfPCell(new Paragraph("QTY",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	          			cell26.setPaddingBottom(5);
	          			table5.addCell(cell26);
	          			PdfPCell cell27 =new PdfPCell(new Paragraph("MRP",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	           			cell27.setPaddingBottom(5);
	           			table5.addCell(cell27);
	           			PdfPCell cell28 =new PdfPCell(new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	           			cell28.setPaddingBottom(5);
	           			table5.addCell(cell28);
	           			}
	        			Paragraph d1 = new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    Paragraph d11= new Paragraph(item.getMsMatServiceHeaderSpTbl().getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    Paragraph d2 = new Paragraph(item.getManufacturerPrefix(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    Paragraph d22= new Paragraph(item.getScheduled(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    Paragraph d3 = new Paragraph(item.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    Paragraph d33 = new Paragraph(sd.format(item.getExpDate()).toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    PdfPCell cell5 =new PdfPCell(new Paragraph(df.format(item.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	                    cell5.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    cell5.setBorder(0);
	                    PdfPCell cell6 =new PdfPCell(new Paragraph(df.format(item.getPrice()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	                    cell6.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    cell6.setBorder(0);
	                    Paragraph d5 = new Paragraph(item.getConfirmQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    PdfPCell cell7 =new PdfPCell(new Paragraph(df.format(item.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
	                    cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    cell7.setBorder(0);
	                    table5.addCell(d1);
	                    table5.addCell(d11);
	                    table5.addCell(d2);
	                    table5.addCell(d22);
	                    table5.addCell(d3);
	                    table5.addCell(d33);
	                    table5.addCell(cell5);
	                    table5.addCell(cell6);
	                    table5.addCell(d5);
	                    table5.addCell(cell7);

	        	    i++;
	        	}
	        	document.add(table5);
	        	document.add(new Paragraph("\n"));
			document.close();
			patientId		=	request.getParameter("printPatientId");
			response.setContentType("APPLICATION/pdf");
			request.setAttribute("printPatientId",pshBean.getPatientDetailsTbl().getPatientId());
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
	
	
		return mapping.findForward("success");
	}
	
	/**
	 * @param fileName
	 */
	@SuppressWarnings("unused")
	private void PDFPrinter(String fileName) {
		try{
			File f									=	new File(fileName);
			FileInputStream fis 					=	new FileInputStream(f);
			FileChannel fc 							=	fis.getChannel();
			ByteBuffer bb 							=	fc.map(FileChannel.MapMode.READ_ONLY, 0, fc.size());
			PDFFile pdfFile 						=	new PDFFile(bb); // Create PDF Print Page
			PDFPrintPage pages 						=	new PDFPrintPage(pdfFile);
			// Create Print Job
			PrinterJob pjob 						=	PrinterJob.getPrinterJob();
			Paper paper 							=	new Paper();
			paper.setSize(875, 812);
			paper.setImageableArea(0, 0, 875, 812);
			PageFormat pf 							=	PrinterJob.getPrinterJob().defaultPage();
			pf.setPaper(paper);
			pjob.setJobName(f.getName());
			Book book 								=	new Book();
			book.append(pages, pf, pdfFile.getNumPages());
			pjob.setPageable(book);
			// Send print job to default printer
			pjob.print();
			if(!f.exists()) {
			} else {
				try {
					delete(f);
				} catch(IOException e) {
					log.error(e);
				}
			}
			fis.close();
		} catch(PrinterException e) {
			util.printStackTraceMessage(e);
			log.error(e);
		} catch(IOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}
	
	/**
	 * @param file
	 * @throws IOException
	 */
	public static void delete(File file)throws IOException {
		if(file.isDirectory()) {
			if(file.list().length == 0) {
				file.delete();
			} else {
				String files[] 						=	file.list();
				for (String temp : files) {
					File fileDelete 				=	new File(file, temp);
					delete(fileDelete);
				}
				if(file.list().length == 0) {
					file.delete();
				}
			}
		} else {
			//if file, then delete it
			file.delete();
		}
	}
	
	public ActionForward saveDrugsReduction(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try {
			ArrayList list							=	new ArrayList();
			DrugsVo bean							=	null; 
			
			if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
				int length	=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
				for(int i =1;i<=length;i++){
					bean=new DrugsVo();
					if(request.getParameter("movementType"+i)!=null && !request.getParameter("movementType"+i).equals("")){
						bean.setMovementType(request.getParameter("movementType"+i));
					}
					if(request.getParameter("storeId"+i)!=null && !request.getParameter("storeId"+i).equals("")){
						bean.setPlant(request.getParameter("storeId"+i));
					}
					if(request.getParameter("locationId"+i)!=null && !request.getParameter("locationId"+i).equals("")){
						bean.setStorageLoc(request.getParameter("locationId"+i));
					}
					String costCenter	=	util.getCostCenter().trim();
					bean.setCostCenter(costCenter);
					if(request.getParameter("stock"+i)!=null && !request.getParameter("stock"+i).equals("")){
						bean.setMaterialNo(request.getParameter("stock"+i));
					}
					if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
						bean.setBatchNo(request.getParameter("batchNo"+i));
					}
					if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
						bean.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
					}
					if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
						bean.setUom(request.getParameter("UOM"+i));
					}
					list.add(bean);
					
				}
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward deletePharmacyStockReturn(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try {
			ReturnedServiceDrugsHeaderTbl rsht		=	new ReturnedServiceDrugsHeaderTbl();
			Date date								=	new Date();
			Calendar cal 							= 	Calendar.getInstance();
			int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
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
			PatientDetailsTbl pat					=	new PatientDetailsTbl();
			pat.setGeneratedTime(cal.getTime());
			if(request.getParameter("patId") != null && request.getParameter("patId") != "") {
				pat.setPatientId(request.getParameter("patId"));
				rsht.setPatientDetailsTbl(pat);
			}
			EpisodeDetailsTbl ed					=	new EpisodeDetailsTbl();
			ed.setGeneratedTime(cal.getTime());
			synchronized (this) {
				String episodeId		=	util.getCurrentRunningNumber(2002,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(episodeId!=null && !episodeId.equals("")){
					ed.setEpisodeId(episodeId);
					boolean saveFlag1	=	util.save(ed);
					if(saveFlag1){
						util.updateCurrentRunningNumber(2002, year, user.getMasterServiceEntityTbl().getServiceEntityId(), episodeId);
					}
				}
			}
			rsht.setEpisodeDetailsTbl(ed);
			if(request.getParameter("episodeId") != null && request.getParameter("episodeId") != "") {
				ed.setEpisodeId(request.getParameter("episodeId"));
				rsht.setEpisodeDetailsTbl(ed);
			}
			if(request.getParameter("billNo") != null && request.getParameter("billNo") != "") {
				rsht.setInvoiceNo(request.getParameter("billNo"));
			}
			rsht.setGeneratedBy(genBy);
			rsht.setGeneratedDate(date);
			rsht.setGeneratedTime(cal.getTime());
			ArrayList<PharmacyStockIssueItemTbl> arrayList = null;
			PharmacyStockIssueItemTbl psit			=	null;
			String billingNo						=	request.getParameter("billNo");
			arrayList								=	dao.getPharDetails(billingNo);
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				psit				=	(PharmacyStockIssueItemTbl)it.next();
				
				if(psit.getPharStockIssueHeaderTbl()!=null){
					rsht.setPharStockIssueHeaderTbl(psit.getPharStockIssueHeaderTbl());
				}
			}
			util.delete(rsht);
			
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	//Vijay added for printBillWithOutLogo pdf
	public ActionForward printBillWithOutLogo(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			DecimalFormat df     	= 	new DecimalFormat("0.00");
			PharStockIssueHeaderTbl	pshBean			=	null;
			HttpSession userSession					=	request.getSession(false);
			long serverTime 						=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 				=	new java.util.Date(serverTime);
			String stockId		=	request.getParameter("printStockId");
			SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
			try{
				ArrayList arrayList 	=	util.tableDetails("PharStockIssueHeaderTbl", "stockIssueId",stockId);
				Iterator it				=	arrayList.iterator();
				while(it.hasNext()) {
					pshBean				=	(PharStockIssueHeaderTbl)it.next();
				}
				String patientid		=	"";
				Double discValue = 0.00;
				String patientName		=	"";
				String episodeid		=	"";
				String consultantName	=	"";
				Double grandTotal       =   0.0;
				String receiptId        =	"";
				String username 		= 	"";
				Integer printCount		= 0;
				String speciality        =	"";
				
				if(pshBean.getPrintCount()!=null){
					printCount		=	pshBean.getPrintCount();
				}else{
					printCount		= 0;
				}
				if(userSession.getAttribute("LoginUser") != null) {
					username		=	userSession.getAttribute("LoginUser").toString();
				}
				
				if(pshBean.getPaymentDetailsTbl().getReceiptId()!=null && !pshBean.getPaymentDetailsTbl().getReceiptId().equals("")){
					receiptId		=		pshBean.getPaymentDetailsTbl().getReceiptId();
				}
				
				if(pshBean.getPatientDetailsTbl()!=null){
					patientName = util.getPatientFullName(pshBean.getPatientDetailsTbl());
				}
				if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null && pshBean.getPatientDetailsTbl().getDob()!=null){
				}
				if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
					if(pshBean.getPatientDetailsTbl().getMasterGenderTbl()!=null){
					}
				}
				if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
					if(pshBean.getPatientDetailsTbl().getMobile()!=null){
					}
				}
				if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
					patientid			=	pshBean.getPatientDetailsTbl().getPatientId();
				}
				if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
					episodeid			=	pshBean.getEpisodeDetailsTbl().getEpisodeId();
					if(episodeid!=null && !episodeid.equals("") && episodeid.startsWith("RTED")){
						
					}else if(pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
						speciality = pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc();
					}
				}
				if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
					if(pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
						consultantName	=	pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
					}
				}
				if(pshBean.getPrescribedBy()!=null){
				}
				if(pshBean.getDiscountAmount()!=null){
					discValue = pshBean.getDiscountAmount();
				}
				
				dao.updatePrintCount(stockId, printCount+1);
				Date 		date		=	 new Date();
				Calendar	cal	 		=	 Calendar.getInstance();
				cal.getTime();
				String curentDate		=	 sdf1.format(date);
				Document document 		=	 new Document(PageSize.A4, 30, 30, 1, 10);
				String str 				=	 request.getRealPath("/");
				str 					=	 str+"/Prints/PharmacyIssue"+stockId+".pdf";
				PdfWriter.getInstance(document,new FileOutputStream(str));
				document.open();
				// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
				Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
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
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\t \t \t \t \t \t \t \t \t  \t \t \t \t \t \t \t \t \t  \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t \t               Pharmacy Detailed Print",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK)));
				document.add(new Paragraph("\n"));
		        float[] widths={0.15f,0.35f,0.35f,0.15f};
		        PdfPTable table = new PdfPTable(widths);
		        table.getDefaultCell().setBorder(PdfPCell.BOX);
		        table.setWidthPercentage(100);
				Paragraph p1 = new  Paragraph("Patient ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p2 = new  Paragraph(" "+patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p3 = new  Paragraph("Bill No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p4 = new  Paragraph(" "+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				table.addCell(p1);
				table.addCell(p2);
				table.addCell(p3);
				table.addCell(p4);
				Paragraph n1 = 	new	 Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n2 =	new  Paragraph(" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n3 =	new  Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n4 =	new  Paragraph(" "+curentDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				table.addCell(n1);
				table.addCell(n2);
				table.addCell(n3);
				table.addCell(n4);
				Paragraph a1 = new Paragraph("Doctor Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph a2 = new Paragraph(" "+consultantName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph a3 = new Paragraph("Speciality",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph a4 = new Paragraph(""+speciality,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				table.addCell(a1);
				table.addCell(a2);
				table.addCell(a3);
				table.addCell(a4);
				
				PdfPCell  c1 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  c2 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  c3 =	new PdfPCell(new  Paragraph("Tin No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  c4 =	new PdfPCell(new  Paragraph("36899324650",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			
				table.addCell(c1);
				table.addCell(c2);
				table.addCell(c3);
				table.addCell(c4);
				document.add(table);
				document.add(new Paragraph("\n"));
				 	float[] widths5							=	{0.05f,0.15f,0.1f,0.15f,0.15f,0.1f,0.1f,0.15f};	
					PdfPTable table5 						=	new PdfPTable(widths5);
					table5.getDefaultCell().setBorder(PdfCell.BOX);
					table5.setWidthPercentage(100);
					int i									=	1;
		            ArrayList itemList 	=	util.tableDetails("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId",stockId );
					Iterator itlist				=	itemList.iterator();
					while(itlist.hasNext()) {
						PharmacyStockIssueItemTbl item=(PharmacyStockIssueItemTbl)itlist.next();
		        		if(i==1){
		        			PdfPCell cell31 =new PdfPCell(new Paragraph("SL No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell31.setPaddingBottom(5);
		        			table5.addCell(cell31);
		        			PdfPCell cell32 =new PdfPCell(new Paragraph("Product",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell32.setPaddingBottom(5);
		        			table5.addCell(cell32);
		        			PdfPCell cell33 =new PdfPCell(new Paragraph("Scheduled",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell33.setPaddingBottom(5);
		        			table5.addCell(cell33);
		        			PdfPCell cell34 =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell34.setPaddingBottom(5);
		                    table5.addCell(cell34);
		                    PdfPCell cell35 =new PdfPCell(new Paragraph("Expiry",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		         			cell35.setPaddingBottom(5);
		         			table5.addCell(cell35);
		         			PdfPCell cell36 =new PdfPCell(new Paragraph("QTY",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		          			cell36.setPaddingBottom(5);
		          			table5.addCell(cell36);
		          			PdfPCell cell37 =new PdfPCell(new Paragraph("MRP",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		           			cell37.setPaddingBottom(5);
		           			table5.addCell(cell37);
		           			PdfPCell cell38 =new PdfPCell(new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		           			cell38.setPaddingBottom(5);
		           			table5.addCell(cell38);
		        		}
	        			Paragraph d1 = new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    Paragraph d11= new Paragraph(item.getMsMatServiceHeaderSpTbl().getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    Paragraph d2= new Paragraph(item.getScheduled(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    Paragraph d22 = new Paragraph(item.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    Paragraph d3 = new Paragraph(sd.format(item.getExpDate()).toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    PdfPCell cell5 =new PdfPCell(new Paragraph(item.getConfirmQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	                    cell5.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    Paragraph d5 = new Paragraph(df.format(item.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    PdfPCell cell7 =new PdfPCell(new Paragraph(df.format(item.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	                    cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    table5.addCell(d1);
	                    table5.addCell(d11);
	                    table5.addCell(d2);
	                    table5.addCell(d22);
	                    table5.addCell(d3);
	                    table5.addCell(cell5);
	                    table5.addCell(d5);
	                    table5.addCell(cell7);
		        		grandTotal=grandTotal+item.getAmount();
		        		i++;	
		        	}
		        	document.add(table5);
		        	float[] widthsDR33 = {0.55f};
					PdfPTable table333 = new PdfPTable(widthsDR33);        
					table333.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table333.setWidthPercentage(100);
					
					PdfPCell  m11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
					m11.disableBorderSide(Rectangle.RIGHT);
					m11.disableBorderSide(Rectangle.LEFT);
					m11.disableBorderSide(Rectangle.BOTTOM);
					table333.addCell(m11);
					document.add(table333);
		        	float[] widths2 = {0.35f,0.20f,0.05f};
					PdfPTable table2 = new PdfPTable(widths2);        
					table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table2.setWidthPercentage(100);
					PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m2  =new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m3  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m3.disableBorderSide(Rectangle.BOX);
					m2.disableBorderSide(Rectangle.BOX);
					m1.disableBorderSide(Rectangle.BOX);
					table2.addCell(m1);
					table2.addCell(m2);
					table2.addCell(m3);
					
					PdfPCell  n11 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  n22 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  n33 =new PdfPCell(new Paragraph(""+df.format(Math.round(discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					n33.disableBorderSide(Rectangle.BOX);
					n22.disableBorderSide(Rectangle.BOX);
					n11.disableBorderSide(Rectangle.BOX);
					table2.addCell(n11);
					table2.addCell(n22);
					table2.addCell(n33);
					if(receiptId.startsWith("PHCS")){
						PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						o3.disableBorderSide(Rectangle.BOX);
						o2.disableBorderSide(Rectangle.BOX);
						o1.disableBorderSide(Rectangle.BOX);
						table2.addCell(o1);
						table2.addCell(o2);
						table2.addCell(o3);
					}else if(receiptId.startsWith("PHCR")){
						PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  o2 =new PdfPCell(new Paragraph("Credit Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						o3.disableBorderSide(Rectangle.BOX);
						o2.disableBorderSide(Rectangle.BOX);
						o1.disableBorderSide(Rectangle.BOX);
						table2.addCell(o1);
						table2.addCell(o2);
						table2.addCell(o3);
					}
					
					document.add(table2);
					float[] widthsDR2 = {0.55f};
					PdfPTable table222 = new PdfPTable(widthsDR2);        
					table222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table222.setWidthPercentage(100);
					
					PdfPCell  k11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
					k11.disableBorderSide(Rectangle.RIGHT);
					k11.disableBorderSide(Rectangle.LEFT);
					k11.disableBorderSide(Rectangle.BOTTOM);
					table222.addCell(k11);
					
					document.add(table222);
					//newly added
					float[] widthsDR3={0.05f,0.05f,0.15f,0.05f,0.05f,0.05f};
					PdfPTable table33 = new PdfPTable(widthsDR3);
					table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table33.setWidthPercentage(100);
					ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
					paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
					if(paymentModeAmt.size()>0){
						Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
						Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
						Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
						Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
						Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
						Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
						table33.addCell(s01);
						table33.addCell(s02);
						table33.addCell(s03);
						table33.addCell(s04);
						table33.addCell(s07);
						table33.addCell(s08);
					}
					for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
						String	mode		=	"";
						Double	amt1			=	0.00;
						String holderName	=	"";
						String cardNo		=	"";
						String batchNo1		=	"";
						String appNo		=	"";
						if(bean.getMasterPaymentModeTbl()!=null){
							mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
						}
						if(bean.getAmount()>0){
							amt1	=	bean.getAmount();
						}
						if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
							holderName	=	bean.getCardHolderName();
						}
						if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
							cardNo		=	bean.getCardNo();
						}
						
						if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
							batchNo1		=	bean.getBatchNo();
						}
						if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
							appNo		=	bean.getApprovalNo();
						}
						Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						Paragraph s12 =new  Paragraph(""+df.format(amt1),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
						table33.addCell(s11);
						table33.addCell(s12);
						table33.addCell(s13);
						table33.addCell(s14);
						table33.addCell(s17);
						table33.addCell(s18);
					}
					document.add(table33);
					float[] widthsDR333 = {0.55f};
					PdfPTable table2222 = new PdfPTable(widthsDR333);        
					table2222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table2222.setWidthPercentage(100);
					
					PdfPCell  k111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
					k111.disableBorderSide(Rectangle.RIGHT);
					k111.disableBorderSide(Rectangle.LEFT);
					k111.disableBorderSide(Rectangle.BOTTOM);
					table2222.addCell(k111);
					
					document.add(table2222);
					Paragraph q11 =new  Paragraph("Received with Thanks from "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					document.add(q11);
					float[] widths3={0.05f,0.15f,0.15f,0.10f};
			        PdfPTable table3 = new PdfPTable(widths3);
			        table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			        table3.setWidthPercentage(100);
					Paragraph p11 = new  Paragraph("Printed By   : " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph p12 = new  Paragraph(" "+username,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph p13 = new  Paragraph("Generated By   : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph p14 = new  Paragraph(" "+pshBean.getGeneratedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					p11.setAlignment(Paragraph.ALIGN_RIGHT);
					p12.setAlignment(Paragraph.ALIGN_LEFT);
					p13.setAlignment(Paragraph.ALIGN_RIGHT);
					p14.setAlignment(Paragraph.ALIGN_LEFT);
					table3.addCell(p11);
					table3.addCell(p12);
					table3.addCell(p13);
					table3.addCell(p14);
					Paragraph n111 = 	new	 Paragraph("Printed Date : " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph n12 =	new  Paragraph(" "+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph n13 =	new  Paragraph("Generated Date : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph n14 =	new  Paragraph(" "+sd.format(pshBean.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					n111.setAlignment(Paragraph.ALIGN_RIGHT);
					n12.setAlignment(Paragraph.ALIGN_LEFT);
					n13.setAlignment(Paragraph.ALIGN_RIGHT);
					n14.setAlignment(Paragraph.ALIGN_LEFT);
					table3.addCell(n111);
					table3.addCell(n12);
					table3.addCell(n13);
					table3.addCell(n14);
					document.add(table3);
					PdfPTable table22 = new PdfPTable(widths2);
					table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
					table22.setWidthPercentage(100);
					Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					para1.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para1);
					Paragraph para2 =new  Paragraph("          Please consult with Physician before use.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					para2.setAlignment(Paragraph.ALIGN_LEFT);
					document.add(para2);
					Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					para3.setAlignment(Paragraph.ALIGN_CENTER);
					document.add(para3);
					
					Paragraph e4 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
					e4.setAlignment(Paragraph.ALIGN_RIGHT);
					document.add(e4);
				    document.close();
				stockId		=	request.getParameter("printStockId");
			   request.setAttribute("printStockId",pshBean.getStockIssueId());
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
		return mapping.findForward("success");
	}
	//vijay kumar.t added
	
	public String printBillOPD(PaymentDetailsTbl pdbean,ArrayList list,ArrayList itemList,Double authDisAmt,String pharReceiptId,HttpServletRequest request,String authId,String EmpCode,Date resultdate,String printForOp) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
		String	patientId	=	"";
		String	episodeId	=	"";
		String	patientName	=	"";
		String	age			=	"";
		String	discVal		=	"";
		String	netAmtVal	=	"";
		Double	totamt		=	0.00;
		Double  discVa      =   0.00;
		Double  grandTotal 	= 	0.0;
		Double  discValue   =  	0.0 ;
		String 	receiptId	=	"";
		String	date		=	"";
		String	time		=	"";
		String  caseNo 		= 	"";
		String  payer		=	"";
		String AgeOrGender  =   "";
		Date    age2		=	null;
		String Drname		=	"";
		String authHeadId	=	"";
		int deptId2					= 0;
		byte[] barcode1;
        String barCodeConvert =null;
		ArrayList payerList = new ArrayList();
		try{
			HttpSession session 	=	request.getSession(false);
			session.setAttribute("printPatientId", pdbean.getReceiptId());
			if(pdbean.getPatientDetailsTbl()!=null){
				patientId		=		pdbean.getPatientDetailsTbl().getPatientId();
			}
			if(pdbean.getEpisodeDetailsTbl()!=null){
				episodeId		=		pdbean.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(pdbean.getEpisodeDetailsTbl()!=null){
				if(pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null&&pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
					Drname		=Drname+" "+pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
				}
				if(pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null&&pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
					Drname		=Drname+" "+pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
				}
			}
			if(pdbean.getReceiptId()!=null && !pdbean.getReceiptId().equals("")){
				receiptId		=		pdbean.getReceiptId();
			}
			if(authId!=null && !authId.equals("")){
				authHeadId		=		authId;
			}
			
			if(pdbean.getPatientDetailsTbl()!=null){
				patientName = util.getPatientFullName(pdbean.getPatientDetailsTbl());
			}
			if(pdbean.getPatientDetailsTbl()!=null && pdbean.getPatientDetailsTbl().getDob()!=null){
				age2     = pdbean.getPatientDetailsTbl().getDob();
				SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
				age=sdf.format(age2);
				age=Utility.getInstance().convertDatetoAge(age);
				AgeOrGender=age;
			}
			if(pdbean.getPatientDetailsTbl()!=null && pdbean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
				AgeOrGender     = AgeOrGender+"/"+pdbean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
			}
			payerList = pdao.getEpiosdePayerPlanDetails(patientId, episodeId);
			Iterator itr= payerList.iterator();
			while(itr.hasNext()){
				EpisodePayerPlanTbl episodePayer = (EpisodePayerPlanTbl)itr.next();
				caseNo 	= 	episodePayer.getRank();
				payer	= 	episodePayer.getMsCustomerSpTbl().getName2();
			}
			discVal 					= 	util.getDiscountAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
			if(discVal!=null && !discVal.equals("")){
			}else{
				discVal = "0.0";
			}
			if(pdbean.getReceiptNo().startsWith("OPCS") || receiptId!=null){
				netAmtVal 				= 	util.getPaidAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
			}else{
				netAmtVal	=	"0.00";
			}
			if(pdbean.getReceiptNo()!=null && !pdbean.getReceiptNo().equals("")){
				
			}else if(pharReceiptId!=null && !pharReceiptId.equals("")){
				pdbean.setReceiptNo(pharReceiptId);
			}
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
			date						=		sdf2.format(resultDate);
			time						=		sdf1.format(resultDate);
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/Payment"+pdbean.getReceiptNo()+".pdf";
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
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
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
			float[] widtsDR={0.1f,0.2f,0.2f,0.1f};
			PdfPTable tble1 = new PdfPTable(widtsDR);
			tble1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tble1.setWidthPercentage(100);
			document.add(tble1);
			String header="";
			if(pdbean.getPaymentType().equalsIgnoreCase("PHCS")){
					header="OP PHARMACY - CASH BILL";
			}else{
					header="OP PHARMACY - CREDIT BILL";
			}
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("UH ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell();
			if(authHeadId!=null && !authHeadId.equals("")){
				a4 =new PdfPCell(new Paragraph(""+authHeadId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			}else{
				a4 =new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			}
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			PdfPCell kk1 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell kk2 =	new PdfPCell(new  Paragraph(""+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(kk1);
			table.addCell(kk2);
			PdfPCell v1 =	new PdfPCell(new  Paragraph("Doctor Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell v2 =	new PdfPCell(new  Paragraph(""+Drname,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(v1);
			table.addCell(v2);
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Date&Time ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			
			String tlno = "TS/HYD/2023-100214";
			String tino = "36899324650";
			PdfPCell  c11 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  c21 =	new PdfPCell(new  Paragraph(""+tlno,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  c31 =	new PdfPCell(new  Paragraph("Tin No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  c41 =	new PdfPCell(new  Paragraph(""+tino,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
		
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			
			if(pdbean.getPaymentType().equalsIgnoreCase("PHCR")){
				//for payer and case no
				PdfPCell d1 =	new PdfPCell(new  Paragraph("Payer Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell d2 =	new PdfPCell(new  Paragraph(""+payer,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				table.addCell(d1);
				table.addCell(d2);
				
				PdfPCell e1 =	new PdfPCell(new  Paragraph("Case No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell e2 =	new PdfPCell();
				if(caseNo!=null) {
					e2 =new PdfPCell(new Paragraph(""+caseNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				}else {
					e2 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				}
				table.addCell(e1);
				table.addCell(e2);
			}
			
			document.add(table);
			document.add(new Paragraph("\n"));
			if(printForOp=="") {
				float[] widthsDR={0.05f,0.20f,0.10f,0.15f,0.15f,0.15f,0.15f};
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				
				PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k3  =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k4  =new PdfPCell(new Paragraph("Exp Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k5  =new PdfPCell(new Paragraph("Qty",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k6  =new PdfPCell(new Paragraph("Unit Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k7  =new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				k1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				table1.addCell(k1);
				table1.addCell(k2);
				table1.addCell(k3);
				table1.addCell(k4);
				table1.addCell(k5);
				table1.addCell(k6);
				table1.addCell(k7);
				document.add(table1);
			//vijay added
			}else {
				float[] widthsDR={0.05f,0.20f,0.15f,0.15f};
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				
				PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k5  =new PdfPCell(new Paragraph("Qty",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k7  =new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				k1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				table1.addCell(k1);
				table1.addCell(k2);
				table1.addCell(k5);
				table1.addCell(k7);
				document.add(table1);
			}
			if(printForOp=="") {
			float[] widths1={0.08f,0.2f,0.125f,0.18f,0.125f,0.130f,0.2f};
			PdfPTable table3 = new PdfPTable(widths1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			Iterator it = itemList.iterator();
			Iterator it1 = list.iterator();
			String drugName= " ";
			while(it.hasNext()){
				drugName= " ";
				int i=1;
				while(it1.hasNext()){
					DrugsVo vo1=(DrugsVo)it1.next();
					if(vo1.getMaterialDesc()!=null){
						drugName = vo1.getMaterialDesc();
					}
					PharmacyStockIssueItemTbl vo = (PharmacyStockIssueItemTbl)it.next();
					totamt=vo.getAmount();
					grandTotal=grandTotal+totamt;
					discVa=vo.getDiscAmt();
					discValue=discValue+discVa;
					PdfPCell l0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l1 =	new PdfPCell(new  Paragraph(""+drugName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l3 =	new PdfPCell(new  Paragraph(""+vo.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l4 =	new PdfPCell(new  Paragraph(""+sdf2.format(vo.getExpDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l5 =	new PdfPCell(new  Paragraph(""+vo.getConfirmQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l7 =	new PdfPCell(new  Paragraph(""+totamt,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					l0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l0.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					l3.disableBorderSide(Rectangle.BOX);
					l4.disableBorderSide(Rectangle.BOX);
					l5.disableBorderSide(Rectangle.BOX);
					l6.disableBorderSide(Rectangle.BOX);
					l7.disableBorderSide(Rectangle.BOX);
					table3.addCell(l0);
					table3.addCell(l1);
					table3.addCell(l3);
					table3.addCell(l4);
					table3.addCell(l5);
					table3.addCell(l6);
					table3.addCell(l7);
					i++;
				 }
			}
			document.add(table3);
			}else {
				float[] widths1={0.08f,0.2f,0.125f,0.2f};
				PdfPTable table3 = new PdfPTable(widths1);
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setWidthPercentage(100);
				Iterator it = itemList.iterator();
				Iterator it1 = list.iterator();
				String drugName= " ";
				while(it.hasNext()){
					drugName= " ";
					int i=1;
					while(it1.hasNext()){
						DrugsVo vo1=(DrugsVo)it1.next();
						if(vo1.getMaterialDesc()!=null){
							drugName = vo1.getMaterialDesc();
						}
						PharmacyStockIssueItemTbl vo = (PharmacyStockIssueItemTbl)it.next();
						totamt=vo.getAmount();
						grandTotal=grandTotal+totamt;
						discVa=vo.getDiscAmt();
						discValue=discValue+discVa;
						PdfPCell l0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell l1 =	new PdfPCell(new  Paragraph(""+drugName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell l5 =	new PdfPCell(new  Paragraph(""+vo.getConfirmQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell l7 =	new PdfPCell(new  Paragraph(""+totamt,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						l0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						l1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						l5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						l7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						l0.disableBorderSide(Rectangle.BOX);
						l1.disableBorderSide(Rectangle.BOX);
						l5.disableBorderSide(Rectangle.BOX);
						l7.disableBorderSide(Rectangle.BOX);
						table3.addCell(l0);
						table3.addCell(l1);
						table3.addCell(l5);
						table3.addCell(l7);
						i++;
					 }
				}
				document.add(table3);
			}
			float[] widthsDR33 = {0.55f};
			PdfPTable table333 = new PdfPTable(widthsDR33);        
			table333.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table333.setWidthPercentage(100);
			
			PdfPCell  m11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			m11.disableBorderSide(Rectangle.RIGHT);
			m11.disableBorderSide(Rectangle.LEFT);
			m11.disableBorderSide(Rectangle.BOTTOM);
			table333.addCell(m11);
			document.add(table333);
			float[] widths2={0.30f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			if(printForOp=="") {
				PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  n2 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  n3 =new PdfPCell(new Paragraph(""+df.format(Math.round(discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				n3.disableBorderSide(Rectangle.BOX);
				n2.disableBorderSide(Rectangle.BOX);
				n1.disableBorderSide(Rectangle.BOX);
				table2.addCell(n1);
				table2.addCell(n2);
				table2.addCell(n3);
			}
			if(printForOp=="") {
				if(pdbean.getPaymentType().equalsIgnoreCase("PHCS")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}else if(pdbean.getPaymentType().equalsIgnoreCase("PHCR")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Credit Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}
			}
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell p3  =new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			//p3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table2.addCell(p1);
			table2.addCell(p2);
			table2.addCell(p3);

			if(printForOp=="") {
				PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  q3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	discValue	-	Double.parseDouble(netAmtVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				q3.disableBorderSide(Rectangle.BOX);
				q2.disableBorderSide(Rectangle.BOX);
				q1.disableBorderSide(Rectangle.BOX);
				table2.addCell(q1);
				table2.addCell(q2);
				table2.addCell(q3);
			}
			document.add(table2);
			float[] widthsDR2 = {0.55f};
			PdfPTable table222 = new PdfPTable(widthsDR2);        
			table222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table222.setWidthPercentage(100);
			
			PdfPCell  k11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			k11.disableBorderSide(Rectangle.RIGHT);
			k11.disableBorderSide(Rectangle.LEFT);
			k11.disableBorderSide(Rectangle.BOTTOM);
			table222.addCell(k11);
			
			document.add(table222);
			//newly added
			float[] widthsDR3={0.15f,0.35f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table33 = new PdfPTable(widthsDR3);
			table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table33.setWidthPercentage(100);
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				table33.addCell(s01);
				table33.addCell(s02);
				table33.addCell(s03);
				table33.addCell(s04);
				table33.addCell(s07);
				table33.addCell(s08);
			}
			for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
				String	mode		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				String cardNo		=	"";
				String batchNo1		=	"";
				String appNo		=	"";
				if(bean.getMasterPaymentModeTbl()!=null){
					mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(bean.getAmount()>0){
					amt	=	bean.getAmount();
				}
				if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
					holderName	=	bean.getCardHolderName();
				}
				if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
					cardNo		=	bean.getCardNo();
				}
				
				if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
					batchNo1		=	bean.getBatchNo();
				}
				if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
					appNo		=	bean.getApprovalNo();
				}
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				table33.addCell(s11);
				table33.addCell(s12);
				table33.addCell(s13);
				table33.addCell(s14);
				table33.addCell(s17);
				table33.addCell(s18);
			}
			if(authHeadId!=null && !authHeadId.equals("")){
				
			}else{
				if(printForOp!="") {
					
				}else {
					document.add(table33);
				}
				
			}
			float[] widthsDR333 = {0.55f};
			PdfPTable table2222 = new PdfPTable(widthsDR333);        
			table2222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2222.setWidthPercentage(100);
			
			PdfPCell  k111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			k111.disableBorderSide(Rectangle.RIGHT);
			k111.disableBorderSide(Rectangle.LEFT);
			k111.disableBorderSide(Rectangle.BOTTOM);
			table2222.addCell(k111);
			
			document.add(table2222);
			Paragraph q11 =new  Paragraph("Received with Thanks from "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			if(Double.parseDouble(netAmtVal)>0){
				document.add(q11);
			}
			
			float[] widths3={0.05f,0.15f,0.15f,0.10f};
	        PdfPTable table22 = new PdfPTable(widths3);
	        table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	        table22.setWidthPercentage(100);
			Paragraph p11 = new  Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p12 = new  Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p13 = new  Paragraph("Generated By   : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p14 = new  Paragraph(" "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			p11.setAlignment(Paragraph.ALIGN_RIGHT);
			p12.setAlignment(Paragraph.ALIGN_LEFT);
			p13.setAlignment(Paragraph.ALIGN_RIGHT);
			p14.setAlignment(Paragraph.ALIGN_LEFT);
			table22.addCell(p11);
			table22.addCell(p12);
			table22.addCell(p13);
			table22.addCell(p14);
			Paragraph n111 = 	new	 Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n12 =	new  Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n13 =	new  Paragraph("Generated Date : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n14 =	new  Paragraph(" "+sd.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			n111.setAlignment(Paragraph.ALIGN_RIGHT);
			n12.setAlignment(Paragraph.ALIGN_LEFT);
			n13.setAlignment(Paragraph.ALIGN_RIGHT);
			n14.setAlignment(Paragraph.ALIGN_LEFT);
			table22.addCell(n111);
			table22.addCell(n12);
			table22.addCell(n13);
			table22.addCell(n14);
			document.add(table22);
			
			Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para1);
			Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para2);
			Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("TIMES_ROMAN",8,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			Paragraph para4 =new  Paragraph("Wish You Speedy Recovery ",FontFactory.getFont("TIMES_ROMAN",8,Font.BOLD,Color.BLACK));
			para4.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para4);
			document.close();
			request.setAttribute("PhrOPDPrint", "Payment"+pdbean.getReceiptNo());
			}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return pdbean.getReceiptId();
	}
	public String printBillOPDwithoutLogo(PaymentDetailsTbl pdbean,ArrayList list,ArrayList itemList,Double authDisAmt,String pharReceiptId,HttpServletRequest request,String authId,String EmpCode,Date resultdate,String printForOp ) {
		
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
		String	patientId	=	"";
		String	episodeId	=	"";
		String	patientName	=	"";
		String	age			=	"";
		String	discVal		=	"";
		String	netAmtVal	=	"";
		Double	totamt		=	0.00;
		Double  discVa      =   0.00;
		Double  grandTotal 	= 	0.0;
		Double  discValue   =  	0.0 ;
		String 	receiptId	=	"";
		String	date		=	"";
		String	time		=	"";
		String  caseNo 		= 	"";
		String  payer		=	"";
		String AgeOrGender  =   "";
		Date    age2		=	null;
		String Drname		=	"";
		String authHeadId	=	"";
		byte[] barcode1;
        String barCodeConvert =null;
		ArrayList payerList = new ArrayList();
		try{
			HttpSession session 	=	request.getSession(false);
			session.setAttribute("printPatientId", pdbean.getReceiptId());
			if(pdbean.getPatientDetailsTbl()!=null){
				patientId		=		pdbean.getPatientDetailsTbl().getPatientId();
			}
			if(pdbean.getEpisodeDetailsTbl()!=null){
				episodeId		=		pdbean.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(pdbean.getEpisodeDetailsTbl()!=null){
				if(pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null&&pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
					Drname		=Drname+" "+pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
				}
				if(pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null&&pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
					Drname		=Drname+" "+pdbean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
				}
			}
			if(pdbean.getReceiptId()!=null && !pdbean.getReceiptId().equals("")){
				receiptId		=		pdbean.getReceiptId();
			}
			if(authId!=null && !authId.equals("")){
				authHeadId		=		authId;
			}
			if(pdbean.getPatientDetailsTbl()!=null){
				patientName = util.getPatientFullName(pdbean.getPatientDetailsTbl());
			}
			if(pdbean.getPatientDetailsTbl()!=null && pdbean.getPatientDetailsTbl().getDob()!=null){
				age2     = pdbean.getPatientDetailsTbl().getDob();
				SimpleDateFormat	sdf		=	new SimpleDateFormat(util.getDateFormat());
				age=sdf.format(age2);
				age=Utility.getInstance().convertDatetoAge(age);
				AgeOrGender=age;
			}
			if(pdbean.getPatientDetailsTbl()!=null && pdbean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
				AgeOrGender     = AgeOrGender+"/"+pdbean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
			}
			payerList = pdao.getEpiosdePayerPlanDetails(patientId, episodeId);
			Iterator itr= payerList.iterator();
			while(itr.hasNext()){
				EpisodePayerPlanTbl episodePayer = (EpisodePayerPlanTbl)itr.next();
				caseNo 	= 	episodePayer.getRank();
				payer	= 	episodePayer.getMsCustomerSpTbl().getName2();
			}
			discVal 					= 	util.getDiscountAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
			if(discVal!=null && !discVal.equals("")){
			}else{
				discVal = "0.0";
			}
			if(pdbean.getReceiptNo().startsWith("OPCS") ||  receiptId!=null){
				netAmtVal 				= 	util.getPaidAmtByPatidEpidBillNo(patientId,episodeId,receiptId);
			}else{
				netAmtVal	=	"0.00";
			}
			if(pdbean.getReceiptNo()!=null && !pdbean.getReceiptNo().equals("")){
				
			}else if(pharReceiptId!=null && !pharReceiptId.equals("")){
				pdbean.setReceiptNo(pharReceiptId);
			}
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date	resultDate 	=	new java.util.Date(serverTime);
			SimpleDateFormat	sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat	sdf1	=	new SimpleDateFormat("HH:mm");
			date						=		sdf2.format(resultDate);
			time						=		sdf1.format(resultDate);
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/PharmacyPayment"+pdbean.getReceiptNo()+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
					EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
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
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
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
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			float[] widtsDR={0.1f,0.2f,0.2f,0.1f};
			PdfPTable tble1 = new PdfPTable(widtsDR);
			tble1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			tble1.setWidthPercentage(100);
			document.add(tble1);
			String header="";
			if(pdbean.getPaymentType().equalsIgnoreCase("PHCS")){
				header="OP PHARMACY - CASH BILL";
			}else{
				header="OP PHARMACY - CREDIT BILL";
			}
			Paragraph pForm			=	new Paragraph(header ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pForm.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm);
			document.add(tableBar);
			document.add(new Paragraph("\n"));
			float[] widths={0.28f,0.35f,0.25f,0.35f};
			PdfPTable table = new PdfPTable(widths);
			table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table.setWidthPercentage(100);
			PdfPCell a1 =	new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a2 =	new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a3 =	new PdfPCell(new Paragraph("Bill No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell a4 =	new PdfPCell();
			if(authHeadId!=null && !authHeadId.equals("")){
				a4 =new PdfPCell(new Paragraph(""+authHeadId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			}else{
				a4 =new PdfPCell(new Paragraph(""+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			}
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell b1 =	new PdfPCell(new  Paragraph("Patient Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell b2 =	new PdfPCell(new  Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(b1);
			table.addCell(b2);
			PdfPCell kk1 =	new PdfPCell(new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell kk2 =	new PdfPCell(new  Paragraph(""+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(kk1);
			table.addCell(kk2);
			PdfPCell v1 =	new PdfPCell(new  Paragraph("Doctor Name :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell v2 =	new PdfPCell(new  Paragraph(""+Drname,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(v1);
			table.addCell(v2);
			PdfPCell c1 =	new PdfPCell(new  Paragraph("Date&Time ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell c2 =	new PdfPCell(new  Paragraph(""+date+" "+time,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			
			String tlno = "TS/HYD/2023-100214";
			String tino = "36899324650";
			PdfPCell  c11 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  c21 =	new PdfPCell(new  Paragraph(""+tlno,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  c31 =	new PdfPCell(new  Paragraph("Tin No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  c41 =	new PdfPCell(new  Paragraph(""+tino,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			
			table.addCell(c11);
			table.addCell(c21);
			table.addCell(c31);
			table.addCell(c41);
			
			if(pdbean.getPaymentType().equalsIgnoreCase("PHCR")){
				//for payer and case no
				PdfPCell d1 =	new PdfPCell(new  Paragraph("Payer Name ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell d2 =	new PdfPCell(new  Paragraph(""+payer,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				table.addCell(d1);
				table.addCell(d2);
				PdfPCell e1 =	new PdfPCell(new  Paragraph("Case No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell e2 =	new PdfPCell();
				if(caseNo!=null) {
					e2 =new PdfPCell(new Paragraph(""+caseNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				}else {
					e2 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				}
				table.addCell(e1);
				table.addCell(e2);
			}
			document.add(table);
			document.add(new Paragraph("\n"));
			if(printForOp=="") {
				float[] widthsDR={0.05f,0.20f,0.10f,0.15f,0.15f,0.15f,0.15f};
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				
				PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k3  =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k4  =new PdfPCell(new Paragraph("Exp Date ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k5  =new PdfPCell(new Paragraph("Qty",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k6  =new PdfPCell(new Paragraph("Unit Price",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k7  =new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				k1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				table1.addCell(k1);
				table1.addCell(k2);
				table1.addCell(k3);
				table1.addCell(k4);
				table1.addCell(k5);
				table1.addCell(k6);
				table1.addCell(k7);
				document.add(table1);
			//vijay added
			}else {
				float[] widthsDR={0.05f,0.20f,0.15f,0.15f};
				PdfPTable table1 = new PdfPTable(widthsDR);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				
				PdfPCell  k1  =new PdfPCell(new Paragraph("S.No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k2  =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k5  =new PdfPCell(new Paragraph("Qty",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  k7  =new PdfPCell(new Paragraph("Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				k1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				k7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				table1.addCell(k1);
				table1.addCell(k2);
				table1.addCell(k5);
				table1.addCell(k7);
				document.add(table1);
			}
			if(printForOp=="") {
			float[] widths1={0.08f,0.2f,0.125f,0.18f,0.125f,0.130f,0.2f};
			PdfPTable table3 = new PdfPTable(widths1);
			table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table3.setWidthPercentage(100);
			Iterator it = itemList.iterator();
			Iterator it1 = list.iterator();
			String drugName= " ";
			while(it.hasNext()){
				drugName= " ";
				int i=1;
				while(it1.hasNext()){
					DrugsVo vo1=(DrugsVo)it1.next();
					if(vo1.getMaterialDesc()!=null){
						drugName = vo1.getMaterialDesc();
					}
					PharmacyStockIssueItemTbl vo = (PharmacyStockIssueItemTbl)it.next();
					totamt=vo.getAmount();
					grandTotal=grandTotal+totamt;
					discVa=vo.getDiscAmt();
					discValue=discValue+discVa;
					PdfPCell l0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l1 =	new PdfPCell(new  Paragraph(""+drugName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l3 =	new PdfPCell(new  Paragraph(""+vo.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l4 =	new PdfPCell(new  Paragraph(""+sdf2.format(vo.getExpDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l5 =	new PdfPCell(new  Paragraph(""+vo.getConfirmQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l6 =	new PdfPCell(new  Paragraph(""+df.format(vo.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell l7 =	new PdfPCell(new  Paragraph(""+totamt,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					l0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					l0.disableBorderSide(Rectangle.BOX);
					l1.disableBorderSide(Rectangle.BOX);
					l3.disableBorderSide(Rectangle.BOX);
					l4.disableBorderSide(Rectangle.BOX);
					l5.disableBorderSide(Rectangle.BOX);
					l6.disableBorderSide(Rectangle.BOX);
					l7.disableBorderSide(Rectangle.BOX);
					table3.addCell(l0);
					table3.addCell(l1);
					table3.addCell(l3);
					table3.addCell(l4);
					table3.addCell(l5);
					table3.addCell(l6);
					table3.addCell(l7);
					i++;
				 }
			}
			document.add(table3);
			}else {
				float[] widths1={0.08f,0.2f,0.125f,0.2f};
				PdfPTable table3 = new PdfPTable(widths1);
				table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table3.setWidthPercentage(100);
				Iterator it = itemList.iterator();
				Iterator it1 = list.iterator();
				String drugName= " ";
				while(it.hasNext()){
					drugName= " ";
					int i=1;
					while(it1.hasNext()){
						DrugsVo vo1=(DrugsVo)it1.next();
						if(vo1.getMaterialDesc()!=null){
							drugName = vo1.getMaterialDesc();
						}
						PharmacyStockIssueItemTbl vo = (PharmacyStockIssueItemTbl)it.next();
						totamt=vo.getAmount();
						grandTotal=grandTotal+totamt;
						discVa=vo.getDiscAmt();
						discValue=discValue+discVa;
						PdfPCell l0 =	new PdfPCell(new  Paragraph(""+i,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell l1 =	new PdfPCell(new  Paragraph(""+drugName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell l5 =	new PdfPCell(new  Paragraph(""+vo.getConfirmQuantity(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell l7 =	new PdfPCell(new  Paragraph(""+totamt,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						l0.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						l1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						l5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						l7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						l0.disableBorderSide(Rectangle.BOX);
						l1.disableBorderSide(Rectangle.BOX);
						l5.disableBorderSide(Rectangle.BOX);
						l7.disableBorderSide(Rectangle.BOX);
						table3.addCell(l0);
						table3.addCell(l1);
						table3.addCell(l5);
						table3.addCell(l7);
						i++;
					 }
				}
				document.add(table3);
			}
			float[] widthsDR33 = {0.55f};
			PdfPTable table333 = new PdfPTable(widthsDR33);        
			table333.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table333.setWidthPercentage(100);
			
			PdfPCell  m11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			m11.disableBorderSide(Rectangle.RIGHT);
			m11.disableBorderSide(Rectangle.LEFT);
			m11.disableBorderSide(Rectangle.BOTTOM);
			table333.addCell(m11);
			document.add(table333);
			float[] widths2={0.30f,0.30f,0.15f};
			PdfPTable table2 = new PdfPTable(widths2);        
			table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  m2  =new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  m3  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			m3.disableBorderSide(Rectangle.BOX);
			m2.disableBorderSide(Rectangle.BOX);
			m1.disableBorderSide(Rectangle.BOX);
			table2.addCell(m1);
			table2.addCell(m2);
			table2.addCell(m3);
			if(printForOp=="") {
			PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  n2 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  n3 =new PdfPCell(new Paragraph(""+df.format(Math.round(discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			n3.disableBorderSide(Rectangle.BOX);
			n2.disableBorderSide(Rectangle.BOX);
			n1.disableBorderSide(Rectangle.BOX);
			table2.addCell(n1);
			table2.addCell(n2);
			table2.addCell(n3);}
			if(printForOp=="") {
				if(pdbean.getPaymentType().equalsIgnoreCase("PHCS")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}else if(pdbean.getPaymentType().equalsIgnoreCase("PHCR")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Credit Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}
			}
			PdfPCell p1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell p2  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell p3  =new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			p3.disableBorderSide(Rectangle.BOX);
			p2.disableBorderSide(Rectangle.BOX);
			p1.disableBorderSide(Rectangle.BOX);
			table2.addCell(p1);
			table2.addCell(p2);
			table2.addCell(p3);

			if(printForOp=="") {
			PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			PdfPCell  q3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	(discValue)	-	Double.parseDouble(netAmtVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			q3.disableBorderSide(Rectangle.BOX);
			q2.disableBorderSide(Rectangle.BOX);
			q1.disableBorderSide(Rectangle.BOX);
			table2.addCell(q1);
			table2.addCell(q2);
			table2.addCell(q3);
			}
			document.add(table2);
			float[] widthsDR2 = {0.55f};
			PdfPTable table222 = new PdfPTable(widthsDR2);        
			table222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table222.setWidthPercentage(100);
			
			PdfPCell  k11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			k11.disableBorderSide(Rectangle.RIGHT);
			k11.disableBorderSide(Rectangle.LEFT);
			k11.disableBorderSide(Rectangle.BOTTOM);
			table222.addCell(k11);
			
			document.add(table222);
			float[] widthsDR3={0.15f,0.35f,0.25f,0.15f,0.15f,0.15f};
			PdfPTable table33 = new PdfPTable(widthsDR3);
			table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table33.setWidthPercentage(100);
			ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
			paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
			if(paymentModeAmt.size()>0){
				Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
				Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
				table33.addCell(s01);
				table33.addCell(s02);
				table33.addCell(s03);
				table33.addCell(s04);
				table33.addCell(s07);
				table33.addCell(s08);
			}
			for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
				String	mode		=	"";
				Double	amt			=	0.00;
				String holderName	=	"";
				String cardNo		=	"";
				String batchNo1		=	"";
				String appNo		=	"";
				if(bean.getMasterPaymentModeTbl()!=null){
					mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
				}
				if(bean.getAmount()>0){
					amt	=	bean.getAmount();
				}
				if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
					holderName	=	bean.getCardHolderName();
				}
				if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
					cardNo		=	bean.getCardNo();
				}
				if(bean.getMasterBankTbl()!=null){
				}
				if(bean.getCardType()!=null && !bean.getCardType().equals("")){
				}
				if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
					batchNo1		=	bean.getBatchNo();
				}
				if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
					appNo		=	bean.getApprovalNo();
				}
				Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s12 =new  Paragraph(""+df.format(amt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				table33.addCell(s11);
				table33.addCell(s12);
				table33.addCell(s13);
				table33.addCell(s14);
				table33.addCell(s17);
				table33.addCell(s18);
			}
			if(authHeadId!=null && !authHeadId.equals("")){
				
			}else{
				if(printForOp!="") {
					
				}else {
					document.add(table33);
				}
			}
			float[] widthsDR333 = {0.55f};
			PdfPTable table2222 = new PdfPTable(widthsDR333);        
			table2222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table2222.setWidthPercentage(100);
			
			PdfPCell  k111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
			k111.disableBorderSide(Rectangle.RIGHT);
			k111.disableBorderSide(Rectangle.LEFT);
			k111.disableBorderSide(Rectangle.BOTTOM);
			table2222.addCell(k111);
			
			document.add(table2222);
			Paragraph q11 =new  Paragraph("Received with Thanks from "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			if(Double.parseDouble(netAmtVal)>0){
				document.add(q11);
			}
			float[] widths3={0.05f,0.15f,0.15f,0.10f};
	        PdfPTable table22 = new PdfPTable(widths3);
	        table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	        table22.setWidthPercentage(100);
			Paragraph p11 = new  Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p12 = new  Paragraph("" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p13 = new  Paragraph("Generated By   : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p14 = new  Paragraph(" "+EmpCode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			p11.setAlignment(Paragraph.ALIGN_RIGHT);
			p12.setAlignment(Paragraph.ALIGN_LEFT);
			p13.setAlignment(Paragraph.ALIGN_RIGHT);
			p14.setAlignment(Paragraph.ALIGN_LEFT);
			table22.addCell(p11);
			table22.addCell(p12);
			table22.addCell(p13);
			table22.addCell(p14);
			Paragraph n111 = 	new	 Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n12 =	new  Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n13 =	new  Paragraph("Generated Date : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n14 =	new  Paragraph(" "+sd.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			n111.setAlignment(Paragraph.ALIGN_RIGHT);
			n12.setAlignment(Paragraph.ALIGN_LEFT);
			n13.setAlignment(Paragraph.ALIGN_RIGHT);
			n14.setAlignment(Paragraph.ALIGN_LEFT);
			table22.addCell(n111);
			table22.addCell(n12);
			table22.addCell(n13);
			table22.addCell(n14);
			document.add(table22);
			Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para1.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para1);
			Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont("Calibri",8,Font.NORMAL,Color.BLACK));
			para2.setAlignment(Paragraph.ALIGN_LEFT);
			document.add(para2);
			//document.add(new Paragraph("\n"));
			Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont("TIMES_ROMAN",8,Font.NORMAL,Color.BLACK));
			para3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para3);
			Paragraph para4 =new  Paragraph("Wish You Speedy Recovery ",FontFactory.getFont("TIMES_ROMAN",8,Font.BOLD,Color.BLACK));
			para4.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(para4);
			document.close();
			request.setAttribute("PhrOPDPrint", "Payment"+pdbean.getReceiptNo());
			}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return pdbean.getReceiptId();
	}
	public ActionForward printBillReprint(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		DecimalFormat df     	= 	new DecimalFormat("0.00");
		PharStockIssueHeaderTbl	pshBean			=	null;
		HttpSession userSession					=	request.getSession(false);
		long serverTime 						=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 				=	new java.util.Date(serverTime);
		String stockId		=	request.getParameter("printStockId");
		SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;
		try{
			ArrayList arrayList 	=	util.tableDetails("PharStockIssueHeaderTbl", "stockIssueId",stockId);
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				pshBean				=	(PharStockIssueHeaderTbl)it.next();
			}
			String patientid		=	"";
			String episodeId		=	"";
			Double discValue = 0.00;
			String patientName		=	"";
			String episodeid		=	"";
			String consultantName	=	"";
			Double grandTotal       =   0.0;
			String receiptId        =	"";
			Integer printCount		= 0;
			String speciality        =	"";
			byte[] barcode1;
	        String barCodeConvert =null;
	        int deptId2					= 0;
	        String EmpCode   = "";
	    	if(pshBean.getPrintCount()!=null){
				printCount		=	pshBean.getPrintCount();
			}else{
				printCount		= 0;
			}
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user!=null){
			  EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				//genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				genBy =	genBy+util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
				
			}
			if(pshBean.getPaymentDetailsTbl()!=null && !pshBean.getPaymentDetailsTbl().equals("") && pshBean.getPaymentDetailsTbl().getReceiptId()!=null && !pshBean.getPaymentDetailsTbl().getReceiptId().equals("")){
				receiptId		=		pshBean.getPaymentDetailsTbl().getReceiptId();
			}else{
				if(pshBean.getAuthorizeHeaderTbl()!=null && !pshBean.getAuthorizeHeaderTbl().equals("")){
					receiptId=pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId();
				}
			}
			
			if(pshBean.getPatientDetailsTbl()!=null){
				patientName = util.getPatientFullName(pshBean.getPatientDetailsTbl());
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null && pshBean.getPatientDetailsTbl().getDob()!=null){
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMasterGenderTbl()!=null){
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMobile()!=null){
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				patientid			=	pshBean.getPatientDetailsTbl().getPatientId();
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				episodeId			=	pshBean.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				episodeid			=	pshBean.getEpisodeDetailsTbl().getEpisodeId();
				if(episodeid!=null && !episodeid.equals("") && episodeid.startsWith("RTED")){
					
				}else if(pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					speciality = pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc();
				}
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				if(pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
					consultantName = pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
					consultantName	=	consultantName+" "+pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
				}
				if(pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null){
					consultantName	=	consultantName+" "+pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
				}
				if(pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
					consultantName	=	consultantName+" "+pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
				}
			}
			if(pshBean.getPrescribedBy()!=null){
			}
			if(pshBean.getDiscountAmount()!=null){
				discValue = pshBean.getDiscountAmount();
			}
			
			dao.updatePrintCount(stockId, printCount+1);
			
			String	netAmtVal	=	"0.00";
			Double amounts=0.00;
			String totalPaid="0.00";
			boolean paidAmtShrt =false;
			PaymentDetailsTbl pdtbl =null;
			Double billOutTotalPartial=0.00;
			ArrayList al =new ArrayList();
			if(receiptId!=null){
				if(receiptId.contains("AUPH")){
					 al =util.getTableDetailsOrderBy("PaymentDetailsTbl", "authorizeHeaderTbl.authorizeHeaderId",receiptId, "receiptId");
				}else{
					if(pshBean.getAuthorizeHeaderTbl()!=null && pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId()!=null){
						al =util.getTableDetailsOrderBy("PaymentDetailsTbl", "authorizeHeaderTbl.authorizeHeaderId",pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId(), "receiptId");
					}
				}
				if(!receiptId.contains("AUPH")){
					totalPaid 				= 	util.getPaidAmtByPatidEpidBillNo(patientid,episodeid,receiptId);
				}else{
					paidAmtShrt=true;
				}
				if(request.getParameter("receiptIdForRec")!=null && !request.getParameter("receiptIdForRec").equals("")){
					receiptId=request.getParameter("receiptIdForRec");
					if(!receiptId.contains("AUPH") && al!=null && al.size()>=2){
						pdtbl=(PaymentDetailsTbl)util.getObject("PaymentDetailsTbl", "receiptId", receiptId, 0, 0);
						if(pdtbl!=null && pdtbl.getPartialAuthAmt()!=null && !pdtbl.getPartialAuthAmt().equals("")){
							billOutTotalPartial=pdtbl.getPartialAuthAmt();
							paidAmtShrt=false;
						}	
					}
				}
				ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
				paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
				for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
					if(bean.getAmount()>0){
						amounts	=	amounts+bean.getAmount();
					}
				}
				netAmtVal=amounts.toString();
				
			}else{
				netAmtVal	=	"0.00";
			}
			if(paidAmtShrt){
				totalPaid 				= 	netAmtVal;
			}
			Date 		date		=	 new Date();
			Calendar	cal	 		=	 Calendar.getInstance();
			cal.getTime();
			String curentDate		=	 sdf1.format(date);
			Document document 		=	 new Document(PageSize.A4, 30, 30, 1, 10);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+random4Digits+stockId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			//Added for barcode by srikar
			 //barcode start here 
          float[] widthBar={1f};
          PdfPTable tableBar = new PdfPTable(widthBar);
          tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
          tableBar.setWidthPercentage(100);
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientid);
			 if(episodeDetailsTbl!=null){
				 if(deptId2!=0){
	      				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
	      				}
				}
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
        PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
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
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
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
		//	tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
			document.add(tableBar);
			Paragraph para=new Paragraph("Pharmacy Detailed Print",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			para.setAlignment(Element.ALIGN_CENTER);
			document.add(para);
			document.add(new Paragraph("\n"));
	        float[] widths={0.15f,0.35f,0.35f,0.15f};
	        PdfPTable table = new PdfPTable(widths);
	        table.getDefaultCell().setBorder(PdfPCell.BOX);
	        table.setWidthPercentage(100);
			Paragraph p1 = new  Paragraph("Patient ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p2 = new  Paragraph(" "+patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p3 = new  Paragraph("Bill No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p4 = new  Paragraph(" "+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			Paragraph n1 = 	new	 Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n2 =	new  Paragraph(" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n3 =	new  Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n4 =	new  Paragraph(" "+curentDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(n1);
			table.addCell(n2);
			table.addCell(n3);
			table.addCell(n4);
			Paragraph a1 = new Paragraph("Doctor Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a2 = new Paragraph(" "+consultantName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a3 = new Paragraph("Speciality",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a4 = new Paragraph(""+speciality,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
	
			PdfPCell  c1 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 =	new PdfPCell(new  Paragraph("Tin No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 =	new PdfPCell(new  Paragraph("36899324650",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			document.add(table);
			document.add(new Paragraph("\n"));
			 	float[] widths5							=	{0.05f,0.15f,0.15f,0.15f,0.1f,0.1f,0.15f};	
				PdfPTable table5 						=	new PdfPTable(widths5);
				table5.getDefaultCell().setBorder(PdfCell.BOX);
				table5.setWidthPercentage(100);
				int i									=	1;
	            ArrayList itemList 	=	util.tableDetails("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId",stockId );
				Iterator itlist				=	itemList.iterator();
				while(itlist.hasNext()) {
					PharmacyStockIssueItemTbl item=(PharmacyStockIssueItemTbl)itlist.next();
					if(item.getBatchNo()!=null && item.getBatchNo().equalsIgnoreCase("B0001")) {
						if(i==1){
		        			PdfPCell cell31 =new PdfPCell(new Paragraph("SL No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell31.setPaddingBottom(5);
		        			table5.addCell(cell31);
		        			PdfPCell cell32 =new PdfPCell(new Paragraph("Product",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell32.setPaddingBottom(5);
		        			table5.addCell(cell32);
		        			PdfPCell cell34 =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell34.setPaddingBottom(5);
		                    table5.addCell(cell34);
		                    PdfPCell cell35 =new PdfPCell(new Paragraph("Expiry",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		         			cell35.setPaddingBottom(5);
		         			table5.addCell(cell35);
		         			PdfPCell cell36 =new PdfPCell(new Paragraph("QTY",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		          			cell36.setPaddingBottom(5);
		          			table5.addCell(cell36);
		          			PdfPCell cell37 =new PdfPCell(new Paragraph("MRP",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		           			cell37.setPaddingBottom(5);
		           			table5.addCell(cell37);
		           			PdfPCell cell38 =new PdfPCell(new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		           			cell38.setPaddingBottom(5);
		           			table5.addCell(cell38);
		        		}
	        			Paragraph d1 = new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    Paragraph d11= new Paragraph(item.getMsMatServiceHeaderSpTbl().getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    Paragraph d22 = new Paragraph(item.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    Paragraph d3 = new Paragraph(sd.format(item.getExpDate()).toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    PdfPCell cell5 =new PdfPCell(new Paragraph(item.getConfirmQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	                    cell5.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    Paragraph d5 = new Paragraph(df.format(item.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    PdfPCell cell7 =new PdfPCell(new Paragraph(df.format(item.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	                    cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    table5.addCell(d1);
	                    table5.addCell(d11);
	                    table5.addCell(d22);
	                    table5.addCell(d3);
	                    table5.addCell(cell5);
	                    table5.addCell(d5);
	                    table5.addCell(cell7);
		        		grandTotal=grandTotal+item.getAmount();
		        		i++;
					}else {
		        		if(i==1){
		        			PdfPCell cell31 =new PdfPCell(new Paragraph("SL No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell31.setPaddingBottom(5);
		        			table5.addCell(cell31);
		        			PdfPCell cell32 =new PdfPCell(new Paragraph("Product",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell32.setPaddingBottom(5);
		        			table5.addCell(cell32);
		        			PdfPCell cell34 =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		        			cell34.setPaddingBottom(5);
		                    table5.addCell(cell34);
		                    PdfPCell cell35 =new PdfPCell(new Paragraph("Expiry",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		         			cell35.setPaddingBottom(5);
		         			table5.addCell(cell35);
		         			PdfPCell cell36 =new PdfPCell(new Paragraph("QTY",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		          			cell36.setPaddingBottom(5);
		          			table5.addCell(cell36);
		          			PdfPCell cell37 =new PdfPCell(new Paragraph("MRP",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		           			cell37.setPaddingBottom(5);
		           			table5.addCell(cell37);
		           			PdfPCell cell38 =new PdfPCell(new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		           			cell38.setPaddingBottom(5);
		           			table5.addCell(cell38);
		        		}
	        			Paragraph d1 = new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
	                    Paragraph d11= new Paragraph(item.getMsMatServiceHeaderSpTbl().getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    Paragraph d22 = new Paragraph(item.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    Paragraph d3 = new Paragraph(sd.format(item.getExpDate()).toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    PdfPCell cell5 =new PdfPCell(new Paragraph(item.getConfirmQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	                    cell5.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    Paragraph d5 = new Paragraph(df.format(item.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
	                    PdfPCell cell7 =new PdfPCell(new Paragraph(df.format(item.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	                    cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    table5.addCell(d1);
	                    table5.addCell(d11);
	                    table5.addCell(d22);
	                    table5.addCell(d3);
	                    table5.addCell(cell5);
	                    table5.addCell(d5);
	                    table5.addCell(cell7);
		        		grandTotal=grandTotal+item.getAmount();
		        		i++;
	        		}	
	        	}
	        	document.add(table5);
	        	float[] widthsDR33 = {0.55f};
				PdfPTable table333 = new PdfPTable(widthsDR33);        
				table333.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table333.setWidthPercentage(100);
				
				PdfPCell  m11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				m11.disableBorderSide(Rectangle.RIGHT);
				m11.disableBorderSide(Rectangle.LEFT);
				m11.disableBorderSide(Rectangle.BOTTOM);
				table333.addCell(m11);
				document.add(table333);
	        	float[] widths2 = {0.35f,0.20f,0.05f};
				PdfPTable table2 = new PdfPTable(widths2);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  m2  =new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  m3  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				m3.disableBorderSide(Rectangle.BOX);
				m2.disableBorderSide(Rectangle.BOX);
				m1.disableBorderSide(Rectangle.BOX);
				table2.addCell(m1);
				table2.addCell(m2);
				table2.addCell(m3);
				
				PdfPCell  n11 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  n22 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  n33 =new PdfPCell(new Paragraph(""+df.format(Math.round(discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				n33.disableBorderSide(Rectangle.BOX);
				n22.disableBorderSide(Rectangle.BOX);
				n11.disableBorderSide(Rectangle.BOX);
				table2.addCell(n11);
				table2.addCell(n22);
				table2.addCell(n33);
				if(receiptId.startsWith("PHCS")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}else if(receiptId.startsWith("PHCR")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Credit Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}
				if(pshBean.getAuthorizeHeaderTbl()!=null && !pshBean.getAuthorizeHeaderTbl().equals("")){
					PdfPCell p111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell p112  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell p113  =new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					p113.disableBorderSide(Rectangle.BOX);
					p112.disableBorderSide(Rectangle.BOX);
					p111.disableBorderSide(Rectangle.BOX);
					table2.addCell(p111);
					table2.addCell(p112);
					table2.addCell(p113);
	
					PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  q3 =new PdfPCell();
					if(request.getParameter("receiptIdForRec")!=null && !request.getParameter("receiptIdForRec").equals("") && !paidAmtShrt){
						if(billOutTotalPartial!=null && !billOutTotalPartial.equals("")){
							q3=new PdfPCell(new Paragraph(""+df.format(Math.round(billOutTotalPartial)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}else{
							q3=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	(discValue)	-	Double.parseDouble(totalPaid))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}
					}else{
						q3=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	(discValue)	-Double.parseDouble(netAmtVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					}
					q3.disableBorderSide(Rectangle.BOX);
					q2.disableBorderSide(Rectangle.BOX);
					q1.disableBorderSide(Rectangle.BOX);
					table2.addCell(q1);
					table2.addCell(q2);
					table2.addCell(q3);
				}
				document.add(table2);
				float[] widthsDR2 = {0.55f};
				PdfPTable table222 = new PdfPTable(widthsDR2);        
				table222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table222.setWidthPercentage(100);
				
				PdfPCell  k11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				k11.disableBorderSide(Rectangle.RIGHT);
				k11.disableBorderSide(Rectangle.LEFT);
				k11.disableBorderSide(Rectangle.BOTTOM);
				table222.addCell(k11);
				
				document.add(table222);
				//newly added
				document.add(new Paragraph("\n"));
				document.add(new Paragraph("\n"));
				float[] widthsDR3={0.05f,0.05f,0.15f,0.05f,0.05f,0.05f};
				PdfPTable table33 = new PdfPTable(widthsDR3);
				table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table33.setWidthPercentage(100);
				ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
				paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
				if(paymentModeAmt.size()>0){
					Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					table33.addCell(s01);
					table33.addCell(s02);
					table33.addCell(s03);
					table33.addCell(s04);
					table33.addCell(s07);
					table33.addCell(s08);
				}
				for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
					String	mode		=	"";
					Double	amt1			=	0.00;
					String holderName	=	"";
					String cardNo		=	"";
					String batchNo1		=	"";
					String appNo		=	"";
					if(bean.getMasterPaymentModeTbl()!=null){
						mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
					}
					if(bean.getAmount()>0){
						amt1	=	bean.getAmount();
					}
					if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
						holderName	=	bean.getCardHolderName();
					}
					if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
						cardNo		=	bean.getCardNo();
					}
					
					if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
						batchNo1		=	bean.getBatchNo();
					}
					if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
						appNo		=	bean.getApprovalNo();
					}
					Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s12 =new  Paragraph(""+df.format(amt1),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					table33.addCell(s11);
					table33.addCell(s12);
					table33.addCell(s13);
					table33.addCell(s14);
					table33.addCell(s17);
					table33.addCell(s18);
				}
				document.add(table33);
				float[] widthsDR333 = {0.55f};
				PdfPTable table2222 = new PdfPTable(widthsDR333);        
				table2222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2222.setWidthPercentage(100);
				
				PdfPCell  k111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				k111.disableBorderSide(Rectangle.RIGHT);
				k111.disableBorderSide(Rectangle.LEFT);
				k111.disableBorderSide(Rectangle.BOTTOM);
				table2222.addCell(k111);
				
				document.add(table2222);
				Paragraph q11 =new  Paragraph("Received with Thanks from "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				document.add(q11);
				float[] widths3={0.05f,0.15f,0.15f,0.10f};
		        PdfPTable table3 = new PdfPTable(widths3);
		        table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		        table3.setWidthPercentage(100);
				Paragraph p11 = new  Paragraph("Printed By   : " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p12 = new  Paragraph(" "+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p13 = new  Paragraph("Generated By   : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p14 = new  Paragraph(" "+pshBean.getGeneratedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				p11.setAlignment(Paragraph.ALIGN_RIGHT);
				p12.setAlignment(Paragraph.ALIGN_LEFT);
				p13.setAlignment(Paragraph.ALIGN_RIGHT);
				p14.setAlignment(Paragraph.ALIGN_LEFT);
				table3.addCell(p11);
				table3.addCell(p12);
				table3.addCell(p13);
				table3.addCell(p14);
				Paragraph n111 = 	new	 Paragraph("Printed Date : " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n12 =	new  Paragraph(" "+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n13 =	new  Paragraph("Generated Date : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n14 =	new  Paragraph(" "+sdf1.format(pshBean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				n111.setAlignment(Paragraph.ALIGN_RIGHT);
				n12.setAlignment(Paragraph.ALIGN_LEFT);
				n13.setAlignment(Paragraph.ALIGN_RIGHT);
				n14.setAlignment(Paragraph.ALIGN_LEFT);
				table3.addCell(n111);
				table3.addCell(n12);
				table3.addCell(n13);
				table3.addCell(n14);
				document.add(table3);
				PdfPTable table22 = new PdfPTable(widths2);
				table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table22.setWidthPercentage(100);
				Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para1.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para1);
				Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para2.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para2);
				Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para3.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(para3);
				
				Paragraph e4 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				e4.setAlignment(Paragraph.ALIGN_RIGHT);
				document.add(e4);
			    document.close();
			stockId		=	request.getParameter("printStockId");
		   request.setAttribute("printStockId",random4Digits+pshBean.getStockIssueId());
		   request.setAttribute("fromDate",request.getParameter("fromDate"));
		   request.setAttribute("toDate",request.getParameter("toDate"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	return mapping.findForward("success");
	}
	
	public ActionForward printBillReprintWithOut(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		DecimalFormat df     	= 	new DecimalFormat("0.00");
		PharStockIssueHeaderTbl	pshBean			=	null;
		HttpSession userSession					=	request.getSession(false);
		long serverTime 						=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 				=	new java.util.Date(serverTime);
		String stockId		=	request.getParameter("printStockId");
		SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy hh:mm");
		try{
			ArrayList arrayList 	=	util.tableDetails("PharStockIssueHeaderTbl", "stockIssueId",stockId);
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				pshBean				=	(PharStockIssueHeaderTbl)it.next();
			}
			String patientid		=	"";
			Double discValue = 0.00;
			String patientName		=	"";
			String episodeid		=	"";
			String consultantName	=	"";
			Double grandTotal       =   0.0;
			String receiptId        =	"";
			Integer printCount		= 0;
			String speciality        =	"";
			String EmpCode   = "";
	        byte[] barcode1;
	        String barCodeConvert =null;
			if(pshBean.getPrintCount()!=null){
				printCount		=	pshBean.getPrintCount();
			}else{
				printCount		= 0;
			}
			if(userSession.getAttribute("LoginUser") != null) {
			}
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user!=null){
			  EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				//genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				genBy =	genBy+util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
				
			}
			if(pshBean.getPaymentDetailsTbl()!=null && pshBean.getPaymentDetailsTbl().getReceiptId()!=null && !pshBean.getPaymentDetailsTbl().getReceiptId().equals("")){
				receiptId		=		pshBean.getPaymentDetailsTbl().getReceiptId();
			}else{
				if(pshBean.getAuthorizeHeaderTbl()!=null && !pshBean.getAuthorizeHeaderTbl().equals("")){
					receiptId=pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId();
				}
			}
			
			if(pshBean.getPatientDetailsTbl()!=null){
				patientName = util.getPatientFullName(pshBean.getPatientDetailsTbl());
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null && pshBean.getPatientDetailsTbl().getDob()!=null){
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMasterGenderTbl()!=null){
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMobile()!=null){
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				patientid			=	pshBean.getPatientDetailsTbl().getPatientId();
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				episodeid			=	pshBean.getEpisodeDetailsTbl().getEpisodeId();
				if(episodeid!=null && !episodeid.equals("") && episodeid.startsWith("RTED")){
					
				}else if(pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
					speciality = pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc();
				}
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				if(pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
					consultantName	=	pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
				}
			}
			if(pshBean.getPrescribedBy()!=null){
			}
			if(pshBean.getDiscountAmount()!=null){
				discValue = pshBean.getDiscountAmount();
			}
			
			dao.updatePrintCount(stockId, printCount+1);
			
			String	netAmtVal	=	"0.00";
			Double amounts=0.00;
			String totalPaid="0.00";
			boolean paidAmtShrt =false;
			PaymentDetailsTbl pdtbl =null;
			Double billOutTotalPartial=0.00;
			ArrayList al =new ArrayList();
			if(receiptId!=null){
				if(receiptId.contains("AUPH")){
					 al =util.getTableDetailsOrderBy("PaymentDetailsTbl", "authorizeHeaderTbl.authorizeHeaderId",receiptId, "receiptId");
				}else{
					if(pshBean.getAuthorizeHeaderTbl()!=null && pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId()!=null){
						al =util.getTableDetailsOrderBy("PaymentDetailsTbl", "authorizeHeaderTbl.authorizeHeaderId",pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId(), "receiptId");
					}
				}
				if(!receiptId.contains("AUPH")){
					totalPaid 				= 	util.getPaidAmtByPatidEpidBillNo(patientid,episodeid,receiptId);
				}else{
					paidAmtShrt=true;
				}
				if(request.getParameter("receiptIdForRec")!=null && !request.getParameter("receiptIdForRec").equals("")){
					receiptId=request.getParameter("receiptIdForRec");
					if(!receiptId.contains("AUPH") && al!=null && al.size()>=2){
						pdtbl=(PaymentDetailsTbl)util.getObject("PaymentDetailsTbl", "receiptId", receiptId, 0, 0);
						if(pdtbl!=null && pdtbl.getPartialAuthAmt()!=null && !pdtbl.getPartialAuthAmt().equals("")){
							billOutTotalPartial=pdtbl.getPartialAuthAmt();
							paidAmtShrt=false;
						}	
					}
				}
				ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
				paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
				for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
					if(bean.getAmount()>0){
						amounts	=	amounts+bean.getAmount();
					}
				}
				netAmtVal=amounts.toString();
			}else{
				netAmtVal	=	"0.00";
			}
			if(paidAmtShrt){
				totalPaid 				= 	netAmtVal;
			}
			Date 		date		=	 new Date();
			Calendar	cal	 		=	 Calendar.getInstance();
			cal.getTime();
			String curentDate		=	 sdf1.format(date);
			Document document 		=	 new Document(PageSize.A4, 30, 30, 1, 10);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+stockId+".pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			
			 //Added for barcode by srikar
			 //barcode start here 
          float[] widthBar={1f};
                  PdfPTable tableBar = new PdfPTable(widthBar);
                  tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                  tableBar.setWidthPercentage(100);
      	        EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeid, "patientDetailsTbl.patientId", patientid);
      	      if(episodeDetailsTbl!=null){
  			}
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
                  PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                 tableBar2.disableBorderSide(Rectangle.BOX);
  				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
  				tableBar2.setPaddingTop(0);
  				tableBar2.setPaddingRight(60);
  				
  				tableBar.addCell(tableBar2);
  				document.add(tableBar);
                  }
              //barcode end here
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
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
			
			document.add(new Paragraph("\n"));
			
			Paragraph para=new Paragraph("Pharmacy Detailed Print",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			para.setAlignment(Element.ALIGN_CENTER);
			document.add(para);
			document.add(new Paragraph("\n"));
			
	        float[] widths={0.15f,0.35f,0.35f,0.15f};
	        PdfPTable table = new PdfPTable(widths);
	        table.getDefaultCell().setBorder(PdfPCell.BOX);
	        table.setWidthPercentage(100);
			Paragraph p1 = new  Paragraph("Patient ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p2 = new  Paragraph(" "+patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p3 = new  Paragraph("Bill No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p4 = new  Paragraph(" "+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			Paragraph n1 = 	new	 Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n2 =	new  Paragraph(" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n3 =	new  Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n4 =	new  Paragraph(" "+curentDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(n1);
			table.addCell(n2);
			table.addCell(n3);
			table.addCell(n4);
			Paragraph a1 = new Paragraph("Doctor Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a2 = new Paragraph(" "+consultantName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a3 = new Paragraph("Speciality",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a4 = new Paragraph(""+speciality,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			PdfPCell  c1 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 =	new PdfPCell(new  Paragraph("Tin No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 =	new PdfPCell(new  Paragraph("36899324650",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
		
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			document.add(table);
			document.add(new Paragraph("\n"));
			 	float[] widths5							=	{0.05f,0.15f,0.15f,0.15f,0.1f,0.1f,0.15f};	
				PdfPTable table5 						=	new PdfPTable(widths5);
				table5.getDefaultCell().setBorder(PdfCell.BOX);
				table5.setWidthPercentage(100);
				int i									=	1;
	            ArrayList itemList 	=	util.tableDetails("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId",stockId );
				Iterator itlist				=	itemList.iterator();
				while(itlist.hasNext()) {
					PharmacyStockIssueItemTbl item=(PharmacyStockIssueItemTbl)itlist.next();
	        		if(i==1){
	        			PdfPCell cell31 =new PdfPCell(new Paragraph("SL No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	        			cell31.setPaddingBottom(5);
	        			table5.addCell(cell31);
	        			PdfPCell cell32 =new PdfPCell(new Paragraph("Product",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	        			cell32.setPaddingBottom(5);
	        			table5.addCell(cell32);
	        			PdfPCell cell34 =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	        			cell34.setPaddingBottom(5);
	                    table5.addCell(cell34);
	                    PdfPCell cell35 =new PdfPCell(new Paragraph("Expiry",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	         			cell35.setPaddingBottom(5);
	         			table5.addCell(cell35);
	         			PdfPCell cell36 =new PdfPCell(new Paragraph("QTY",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	          			cell36.setPaddingBottom(5);
	          			table5.addCell(cell36);
	          			PdfPCell cell37 =new PdfPCell(new Paragraph("MRP",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	           			cell37.setPaddingBottom(5);
	           			table5.addCell(cell37);
	           			PdfPCell cell38 =new PdfPCell(new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
	           			cell38.setPaddingBottom(5);
	           			table5.addCell(cell38);
	        		}
        			Paragraph d1 = new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
                    Paragraph d11= new Paragraph(item.getMsMatServiceHeaderSpTbl().getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
                    Paragraph d22 = new Paragraph(item.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
                    Paragraph d3 = new Paragraph(sd.format(item.getExpDate()).toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
                    PdfPCell cell5 =new PdfPCell(new Paragraph(item.getConfirmQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
                    cell5.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    Paragraph d5 = new Paragraph(df.format(item.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
                    PdfPCell cell7 =new PdfPCell(new Paragraph(df.format(item.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
                    cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    table5.addCell(d1);
                    table5.addCell(d11);
                    table5.addCell(d22);
                    table5.addCell(d3);
                    table5.addCell(cell5);
                    table5.addCell(d5);
                    table5.addCell(cell7);
	        		grandTotal=grandTotal+item.getAmount();
	        		i++;	
	        	}
	        	document.add(table5);
	        	float[] widthsDR33 = {0.55f};
				PdfPTable table333 = new PdfPTable(widthsDR33);        
				table333.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table333.setWidthPercentage(100);
				
				PdfPCell  m11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				m11.disableBorderSide(Rectangle.RIGHT);
				m11.disableBorderSide(Rectangle.LEFT);
				m11.disableBorderSide(Rectangle.BOTTOM);
				table333.addCell(m11);
				document.add(table333);
	        	float[] widths2 = {0.35f,0.20f,0.05f};
				PdfPTable table2 = new PdfPTable(widths2);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  m2  =new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  m3  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				m3.disableBorderSide(Rectangle.BOX);
				m2.disableBorderSide(Rectangle.BOX);
				m1.disableBorderSide(Rectangle.BOX);
				table2.addCell(m1);
				table2.addCell(m2);
				table2.addCell(m3);
				
				PdfPCell  n11 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  n22 =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  n33 =new PdfPCell(new Paragraph(""+df.format(Math.round(discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				n33.disableBorderSide(Rectangle.BOX);
				n22.disableBorderSide(Rectangle.BOX);
				n11.disableBorderSide(Rectangle.BOX);
				table2.addCell(n11);
				table2.addCell(n22);
				table2.addCell(n33);
				if(receiptId.startsWith("PHCS")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Net Payable",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue-Double.parseDouble(netAmtVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}else if(receiptId.startsWith("PHCR")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Credit Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}
				PdfPCell p111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell p112  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell p113  =new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				p113.disableBorderSide(Rectangle.BOX);
				p112.disableBorderSide(Rectangle.BOX);
				p111.disableBorderSide(Rectangle.BOX);
				if(pshBean.getAuthorizeHeaderTbl()!=null && !pshBean.getAuthorizeHeaderTbl().equals("")){
					table2.addCell(p111);
					table2.addCell(p112);
					table2.addCell(p113);
				}

				PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  q3 =new PdfPCell();
				if(request.getParameter("receiptIdForRec")!=null && !request.getParameter("receiptIdForRec").equals("") && !paidAmtShrt){
					if(billOutTotalPartial!=null && !billOutTotalPartial.equals("")){
						q3=new PdfPCell(new Paragraph(""+df.format(Math.round(billOutTotalPartial)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					}else{
						q3=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	(discValue)	-	Double.parseDouble(totalPaid))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					}
				}else{
					q3=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	(discValue)	-Double.parseDouble(netAmtVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				}
				q3.disableBorderSide(Rectangle.BOX);
				q2.disableBorderSide(Rectangle.BOX);
				q1.disableBorderSide(Rectangle.BOX);
				if(pshBean.getAuthorizeHeaderTbl()!=null && !pshBean.getAuthorizeHeaderTbl().equals("")){
					table2.addCell(q1);
					table2.addCell(q2);
					table2.addCell(q3);
				}
				document.add(table2);
				float[] widthsDR2 = {0.55f};
				PdfPTable table222 = new PdfPTable(widthsDR2);        
				table222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table222.setWidthPercentage(100);
				
				PdfPCell  k11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				k11.disableBorderSide(Rectangle.RIGHT);
				k11.disableBorderSide(Rectangle.LEFT);
				k11.disableBorderSide(Rectangle.BOTTOM);
				table222.addCell(k11);
				
				document.add(table222);
				//newly added
				document.add(new Paragraph("\n"));
				float[] widthsDR3={0.05f,0.05f,0.15f,0.05f,0.05f,0.05f};
				PdfPTable table33 = new PdfPTable(widthsDR3);
				table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table33.setWidthPercentage(100);
				ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
				paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
				if(paymentModeAmt.size()>0){
					Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					table33.addCell(s01);
					table33.addCell(s02);
					table33.addCell(s03);
					table33.addCell(s04);
					table33.addCell(s07);
					table33.addCell(s08);
				}
				for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
					String	mode		=	"";
					Double	amt1			=	0.00;
					String holderName	=	"";
					String cardNo		=	"";
					String batchNo1		=	"";
					String appNo		=	"";
					if(bean.getMasterPaymentModeTbl()!=null){
						mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
					}
					if(bean.getAmount()>0){
						amt1	=	bean.getAmount();
					}
					if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
						holderName	=	bean.getCardHolderName();
					}
					if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
						cardNo		=	bean.getCardNo();
					}
					
					if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
						batchNo1		=	bean.getBatchNo();
					}
					if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
						appNo		=	bean.getApprovalNo();
					}
					Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s12 =new  Paragraph(""+df.format(amt1),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					table33.addCell(s11);
					table33.addCell(s12);
					table33.addCell(s13);
					table33.addCell(s14);
					table33.addCell(s17);
					table33.addCell(s18);
				}
				document.add(table33);
				float[] widthsDR333 = {0.55f};
				PdfPTable table2222 = new PdfPTable(widthsDR333);        
				table2222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2222.setWidthPercentage(100);
				
				PdfPCell  k111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				k111.disableBorderSide(Rectangle.RIGHT);
				k111.disableBorderSide(Rectangle.LEFT);
				k111.disableBorderSide(Rectangle.BOTTOM);
				table2222.addCell(k111);
				
				document.add(table2222);
				document.add(new Paragraph("\n"));
				Paragraph q11 =new  Paragraph("Received with Thanks from "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				document.add(q11);
				float[] widths3={0.05f,0.15f,0.15f,0.10f};
		        PdfPTable table3 = new PdfPTable(widths3);
		        table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		        table3.setWidthPercentage(100);
				Paragraph p11 = new  Paragraph("Printed By   : " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p12 = new  Paragraph(" "+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p13 = new  Paragraph("Generated By   : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p14 = new  Paragraph(" "+pshBean.getGeneratedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				p11.setAlignment(Paragraph.ALIGN_RIGHT);
				p12.setAlignment(Paragraph.ALIGN_LEFT);
				p13.setAlignment(Paragraph.ALIGN_RIGHT);
				p14.setAlignment(Paragraph.ALIGN_LEFT);
				table3.addCell(p11);
				table3.addCell(p12);
				table3.addCell(p13);
				table3.addCell(p14);
				Paragraph n111 = 	new	 Paragraph("Printed Date : " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n12 =	new  Paragraph(" "+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n13 =	new  Paragraph("Generated Date : ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n14 =	new  Paragraph(" "+sdf1.format(pshBean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				n111.setAlignment(Paragraph.ALIGN_RIGHT);
				n12.setAlignment(Paragraph.ALIGN_LEFT);
				n13.setAlignment(Paragraph.ALIGN_RIGHT);
				n14.setAlignment(Paragraph.ALIGN_LEFT);
				table3.addCell(n111);
				table3.addCell(n12);
				table3.addCell(n13);
				table3.addCell(n14);
				document.add(table3);
				PdfPTable table22 = new PdfPTable(widths2);
				table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table22.setWidthPercentage(100);
				Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para1.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para1);
				Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para2.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para2);
				Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para3.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(para3);
				
				Paragraph e4 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				e4.setAlignment(Paragraph.ALIGN_RIGHT);
				document.add(e4);
			    document.close();
			stockId		=	request.getParameter("printStockId");
		   request.setAttribute("printStockId",pshBean.getStockIssueId());
		   request.setAttribute("fromDate",request.getParameter("fromDate"));
		   request.setAttribute("toDate",request.getParameter("toDate"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	return mapping.findForward("success");
	}
	
	
	
	public ActionForward printReturnBill(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String patId	=	null;
		String retId	=	null;
		HttpSession session2						=	request.getSession(false);
		UserProfilesTbl user					    =	(UserProfilesTbl)session2.getAttribute("LoginDetails");                                               
		String EmpCode   = "";
		if(user!=null){
		EmpCode=user.getEmpDetailsTbl().getEmpCode();
		}
		
		if(request.getParameter("printPatientId")!=null && !request.getParameter("printPatientId").equals("")){//this will be invoice number from pharStockIssueHeaderTbl
			patId = request.getParameter("printPatientId");
		}
		if(request.getParameter("printReturnId")!=null && !request.getParameter("printReturnId").equals("")){//this will be returnedId of ReturnedServiceDrugsHeaderTbl
			retId = request.getParameter("printReturnId");
		}
		try{
			String pdfreturnId = dao.printForPharmacyReturned(patId,retId,EmpCode,request.getRealPath("/"));
			String pdfreturnId1 = dao.printForPharmacyReturnedwithoutLogo(patId,retId,EmpCode,request.getRealPath("/"));
			request.setAttribute("pdfReturnedId",pdfreturnId);
			request.setAttribute("pdfReturnedId1",pdfreturnId1);
			request.setAttribute("fromDate",request.getParameter("fromDate"));
			request.setAttribute("toDate",request.getParameter("toDate"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward reprintIPDBill(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String patientId	=	null;
		String episodeId	=	null;
		String stockIssueId	=	null;
		Date resultdate		=	null;
		String dispBy		=	null;
		String username 	= 	""; 
		Integer printCount  =   0;
		String empId        =    "";
		String authId ="";
		String  receiptId="";
		String  genBy="";
		String ipWlBill="";
		
		try{
			HttpSession userSession	=	request.getSession(false);
			if(userSession.getAttribute("LoginUser") != null) {
				username							=	userSession.getAttribute("LoginUser").toString();
			}
			
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user!=null){
			  empId=user.getEmpDetailsTbl().getEmpCode();
			}
			 username				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				//genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				username =	username+util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
				
			}
			if(request.getParameter("ipPharmacyWlBill")!=null && !request.getParameter("ipPharmacyWlBill").equals("")){
				ipWlBill = request.getParameter("ipPharmacyWlBill");
			}
			
			if(request.getParameter("printStockId")!=null && !request.getParameter("printStockId").equals("")){
				stockIssueId			=	request.getParameter("printStockId");
				ArrayList list			=	dao.getPharmacyHeaderDetails(stockIssueId);
				
				if(list!=null && list.size()>0){
					Object[] obj		=	(Object[])list.get(0);
					if(obj!=null){
						if(obj.length>0 && obj[0]!=null){
							patientId			=	obj[0].toString();
						}
						if(obj.length>1 && obj[1]!=null){
							episodeId			=	obj[1].toString();
						}
						if(obj.length>2 && obj[2]!=null){
							resultdate			=	(Date)obj[2];
						}
						if(obj.length>3 && obj[3]!=null){
							dispBy				=	obj[3].toString();
						}
						if(obj.length>4 && obj[4]!=null){
							printCount				=	Integer.parseInt(obj[4].toString());
						}
						if(obj.length>5 && obj[5]!=null){
							authId				=	obj[5].toString();
						}
						if(obj.length>6 && obj[6]!=null){
							receiptId				=	obj[6].toString();
						}
						if(obj.length>7 && obj[7]!=null){
							genBy				=	obj[7].toString();
						}
						ArrayList itemPrintList	=	util.tableDetailsList("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId", stockIssueId, "", "", "", "");
						
						String pdfId = "";
						if(ipWlBill!=null && !ipWlBill.equals("")){
							pdfId = dao.reprintForIPDPharmacyStockIssue(patientId,stockIssueId, episodeId,itemPrintList,resultdate,dispBy,printCount, request.getRealPath("/"),username,empId);
						}else{
							pdfId = dao.reprintForIPDPharmacyBilling(patientId,stockIssueId, episodeId,itemPrintList,resultdate,dispBy,printCount, request.getRealPath("/"),username,authId,receiptId,genBy);
							
						}
						request.setAttribute("pdfId", pdfId);
						request.setAttribute("fromDate",request.getParameter("fromDate"));
						request.setAttribute("toDate",request.getParameter("toDate"));
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("successIPD");
	}
	
	
	public ActionForward reprintIPDBillWithOut(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String patientId	=	null;
		String episodeId	=	null;
		String stockIssueId	=	null;
		Date resultdate		=	null;
		String dispBy		=	null;
		String username 	= 	""; 
		Integer printCount  =   0;
		String empId        =   "";
		String authId ="";
		String  receiptId="";
		String  genBy="";
		String ipWlBill="";
		try{
			HttpSession userSession	=	request.getSession(false);
			if(userSession.getAttribute("LoginUser") != null) {
				username							=	userSession.getAttribute("LoginUser").toString();
			}
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user!=null){
			  empId=user.getEmpDetailsTbl().getEmpCode();
			}
			 username				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				//genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				username =	username+util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
				
			}
			if(request.getParameter("ipPharmacyWlBill")!=null && !request.getParameter("ipPharmacyWlBill").equals("")){
				ipWlBill = request.getParameter("ipPharmacyWlBill");
			}
			if(request.getParameter("printStockId")!=null && !request.getParameter("printStockId").equals("")){
				stockIssueId			=	request.getParameter("printStockId");
				ArrayList list			=	dao.getPharmacyHeaderDetails(stockIssueId);
				if(list!=null && list.size()>0){
					Object[] obj		=	(Object[])list.get(0);
					if(obj!=null){
						if(obj.length>0 && obj[0]!=null){
							patientId			=	obj[0].toString();
						}
						if(obj.length>1 && obj[1]!=null){
							episodeId			=	obj[1].toString();
						}
						if(obj.length>2 && obj[2]!=null){
							resultdate			=	(Date)obj[2];
						}
						if(obj.length>3 && obj[3]!=null){
							dispBy				=	obj[3].toString();
						}
						if(obj.length>4 && obj[4]!=null){
							printCount				=	Integer.parseInt(obj[4].toString());
						}
						if(obj.length>5 && obj[5]!=null){
							authId				=	obj[5].toString();
						}
						if(obj.length>6 && obj[6]!=null){
							receiptId				=	obj[6].toString();
						}
						if(obj.length>7 && obj[7]!=null){
							genBy				=	obj[7].toString();
						}
						ArrayList itemPrintList	=	util.tableDetailsList("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId", stockIssueId, "", "", "", "");
						String pdfId = "";
						if(ipWlBill!=null && !ipWlBill.equals("")){
						 pdfId = dao.reprintForIPDPharmacyStockIssue1(patientId,stockIssueId, episodeId,itemPrintList,resultdate,dispBy,printCount, request.getRealPath("/"),username,empId);
						}else{
							pdfId = dao.reprintForIPDPharmacyBillingWithoutLogo(patientId,stockIssueId, episodeId,itemPrintList,resultdate,dispBy,printCount, request.getRealPath("/"),username,authId,receiptId,genBy);
						}
						request.setAttribute("pdfId", pdfId);
					}
				}
			}
			request.setAttribute("fromDate",request.getParameter("fromDate"));
			request.setAttribute("toDate",request.getParameter("toDate"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("successIPD");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchBillReprint(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		String authorizeGrid	= request.getParameter("authorizeGrid");
		Date fromDate			=	null;
		Date toDate				=	null;
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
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
		EntityWithPageCount ep	=	dao.searchBillReprint(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,authorizeGrid);
		list					=	ep.getObjects();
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//Receipt ID
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Id
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Net amount
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//6)generated Date
					if(obj.length>=5 && obj[4]!=null){
						Date createdDate = (Date) obj[4];
						row.add(new JsonPrimitive(sdf.format(createdDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(""));
					row.add(new JsonPrimitive(""));
					PharStockIssueHeaderTbl psihtbl =null;
					if(obj.length>=6 && obj[5]!=null){
						psihtbl =(PharStockIssueHeaderTbl)util.getObjectWithOneResult("PharStockIssueHeaderTbl", "paymentRefNo", obj[5].toString()+"DZ", 0, 0);
					}
					//stockissue Id
					if(obj.length>=6 && obj[5]!=null &&  !obj[5].equals("") && obj[5].toString().startsWith("PHSI") ){
						row.add(new JsonPrimitive(obj[5].toString()));
					}else{
						if(psihtbl!=null && !psihtbl.equals("")){
							row.add(new JsonPrimitive(psihtbl.getStockIssueId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
					}
					//customer type
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						
						if(psihtbl!=null && !psihtbl.equals("") && psihtbl.getCustomerType()!=null){
							row.add(new JsonPrimitive(psihtbl.getCustomerType().toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
					}
					
					data.add(row);
				}
			}
			jsonResponse.add("aaData", data);
			request.setAttribute("authorizeGrid", null);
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
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	protected ActionForward unspecified(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		return mapping.findForward("noDispatchMethod");
	}
	public ActionForward printBill(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{

		DecimalFormat df     	= 	new DecimalFormat("0.00");
		PharStockIssueHeaderTbl	pshBean			=	null;
		HttpSession userSession					=	request.getSession(false);
		long serverTime 						=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 				=	new java.util.Date(serverTime);
		String stockId		=	request.getParameter("printStockId");
		SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy hh:mm");
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;

		try{
			ArrayList arrayList 	=	util.tableDetails("PharStockIssueHeaderTbl", "stockIssueId",stockId);
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				pshBean				=	(PharStockIssueHeaderTbl)it.next();
			}
			String patientid		=	"";
			String episodeId		=	"";
			String patientName		=	"";
			String gender			=	"";
			String episodeid		=	"";
			Double grandTotal       =0.0,rate=0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
			String prescribedBy		=	"";
			Integer printCount		=	0;
		    String receiptId 		= 	"";
		    int deptId2					= 0;
		    byte[] barcode1;
            String barCodeConvert =null;
		    Double discValue = 0.00;
		    String EmpCode        =     "";
		    String gstFlag		=	null;
		    Date age2=null;
			String age="";
			
			if(pshBean.getPatientDetailsTbl()!=null){
				patientName = util.getPatientFullName(pshBean.getPatientDetailsTbl());
			}
			if(pshBean.getPatientDetailsTbl()!=null){
				patientName = util.getPatientFullName(pshBean.getPatientDetailsTbl());
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null && pshBean.getPatientDetailsTbl().getDob()!=null){
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMasterGenderTbl()!=null){
					gender			=	pshBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMobile()!=null){
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				patientid			=	pshBean.getPatientDetailsTbl().getPatientId();
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				episodeId			=	pshBean.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				episodeid			=	pshBean.getEpisodeDetailsTbl().getEpisodeId();
				if(episodeid!=null && !episodeid.equals("") && episodeid.startsWith("RTED")){
					
				}else if(pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
				}
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				if(pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				}
			}
			if(pshBean.getPrescribedBy()!=null){
				prescribedBy		=	pshBean.getPrescribedBy().toString();
			}
			if(pshBean.getPrintCount()!=null){
				printCount	=	pshBean.getPrintCount();
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl().getDob()!=null){
				age2 = pshBean.getPatientDetailsTbl().getDob();
				
				age=new SimpleDateFormat(util.getDateFormat()).format(age2);
				age=util.convertDatetoAge(age);
			}
			
			if(userSession.getAttribute("LoginUser") != null) {
			}
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user!=null){
			EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				//genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				genBy =	genBy+util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
				
			}
			if(pshBean.getPaymentDetailsTbl()!=null){
				receiptId = pshBean.getPaymentDetailsTbl().getReceiptId();
			}else{
				if(pshBean.getAuthorizeHeaderTbl()!=null && !pshBean.getAuthorizeHeaderTbl().equals("")){
					receiptId=pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId();
				}
			}
			String	netAmtVal	=	"0.00";
			Double amounts=0.00;
			String totalPaid="0.00";
			boolean paidAmtShrt =false;
			PaymentDetailsTbl pdtbl =null;
			Double billOutTotalPartial=0.00;
			ArrayList al =new ArrayList();
			if(receiptId!=null){
				if(receiptId.contains("AUPH")){
					 al =util.getTableDetailsOrderBy("PaymentDetailsTbl", "authorizeHeaderTbl.authorizeHeaderId",receiptId, "receiptId");
				}else{
					if(pshBean.getAuthorizeHeaderTbl()!=null && pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId()!=null){
						al =util.getTableDetailsOrderBy("PaymentDetailsTbl", "authorizeHeaderTbl.authorizeHeaderId",pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId(), "receiptId");
					}
				}
				if(!receiptId.contains("AUPH")){
					totalPaid 				= 	util.getPaidAmtByPatidEpidBillNo(patientid,episodeid,receiptId);
				}else{
					paidAmtShrt=true;
				}
				if(request.getParameter("receiptIdForRec")!=null && !request.getParameter("receiptIdForRec").equals("")){
					receiptId=request.getParameter("receiptIdForRec");
					if(!receiptId.contains("AUPH") && al!=null && al.size()>=2){
						pdtbl=(PaymentDetailsTbl)util.getObject("PaymentDetailsTbl", "receiptId", receiptId, 0, 0);
						if(pdtbl!=null && pdtbl.getPartialAuthAmt()!=null && !pdtbl.getPartialAuthAmt().equals("")){
							billOutTotalPartial=pdtbl.getPartialAuthAmt();
							paidAmtShrt=false;
						}	
					}
				}
				ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
				paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
				for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
					if(bean.getAmount()>0){
						amounts	=	amounts+bean.getAmount();
					}
				}
				netAmtVal=amounts.toString();
			}else{
				netAmtVal	=	"0.00";
			}
			if(paidAmtShrt){
				totalPaid 				= 	netAmtVal;
			}
			if(pshBean.getDiscountAmount()!=null){
				discValue = pshBean.getDiscountAmount();
			}
			if(pshBean.getTotalAmount()!=null){
			}
			if(pshBean.getGstFlag()!=null && !pshBean.getGstFlag().equalsIgnoreCase("")){
				gstFlag = pshBean.getGstFlag();
			}
			String AgeOrGender="";
			if(age.equals(""))
			{
				AgeOrGender=AgeOrGender+""+gender;
			}else{
			AgeOrGender=AgeOrGender+""+age+"/"+gender;
			}
			dao.updatePrintCount(stockId, printCount+1);
			Calendar	cal	 		=	 Calendar.getInstance();
			cal.getTime();
			Document document 		=	 new Document(PageSize.A4, 50, 50, 4, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+random4Digits+stockId+".pdf";
			
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			//Added for barcode by srikar
			 //barcode start here 
           float[] widthBar={1f};
                   PdfPTable tableBar = new PdfPTable(widthBar);
                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
                   tableBar.setWidthPercentage(100);
					EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientid);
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
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				tableBar.addCell(tableBar2);
   				 }
                  //for showing logo in pdf page kapil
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
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa20 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa20.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			n1M1.addElement(pa20);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
		    document.add(tableH);
		    Paragraph pa13 = new Paragraph("Tax Invoice",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
		    pa13.setAlignment(Element.ALIGN_CENTER);
		    document.add(pa13);
		    Paragraph pa14 = new Paragraph("Pharmacy Detailed Bill",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
		    pa14.setAlignment(Element.ALIGN_CENTER);
		    document.add(pa14);
		    document.add(tableBar);
			document.add(new Paragraph("\n"));
			
			float[] widths={0.20f,0.35f,0.20f,0.40f};
	        PdfPTable table = new PdfPTable(widths);
	        table.getDefaultCell().setBorder(PdfPCell.BOX);
	        table.setWidthPercentage(100);
	        
			Paragraph p1 = new  Paragraph("Patient ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p2 = new  Paragraph(" "+patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p3 = new  Paragraph("Bill No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p4 = new  Paragraph(" "+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			
			Paragraph n1 = 	new	 Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n2 =	new  Paragraph(" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n3 =	new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n4 =	new  Paragraph(" "+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(n1);
			table.addCell(n2);
			table.addCell(n3);
			table.addCell(n4);
			
			Paragraph a1 = new Paragraph("Prescribed By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a2 = new Paragraph(" "+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a3 = new Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a4 = new Paragraph(""+sdf1.format(pshBean.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);
			
			PdfPCell  c1 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 =	new PdfPCell(new  Paragraph("GSTIN",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 =	new PdfPCell(new  Paragraph("36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			
			document.add(table);
			document.add(new Paragraph("\n"));
				PdfPTable table5 ;	
				PdfPTable tableEmpty = null;
				if(gstFlag.equals("1")){
					
			 		  float[] widths5={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.06f,0.05f,0.06f,0.04f,0.05f,0.05f,0.06f};
			 		  table5 						=	new PdfPTable(widths5);
			 		  float[] emptyWidths={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.11f,0.10f,0.10f,0.06f};
			 		  tableEmpty = new PdfPTable(emptyWidths);
			 		  tableEmpty.setWidthPercentage(100);
				}else{
						float[] widths5							=	{0.1f,0.35f,0.2f,0.15f,0.15f,0.1f,0.1f,0.15f};	
						 table5 						=	new PdfPTable(widths5);
					}
				table5.getDefaultCell().setBorder(PdfCell.BOX);
				table5.setWidthPercentage(100);
				int i									=	1;
	            ArrayList itemList 	=	util.tableDetails("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId",stockId );
				Iterator itlist				=	itemList.iterator();
				while(itlist.hasNext()) {
					PharmacyStockIssueItemTbl item=(PharmacyStockIssueItemTbl)itlist.next();
	        		if(i==1) {
	        			PdfPCell cell31 = null;
	        			PdfPCell cell32 = null;
	        			PdfPCell cell33 = null;
	        			PdfPCell cell34 = null;
	        			PdfPCell cell35 = null;
	        			PdfPCell cell36 = null;
	        			PdfPCell cell37 = null;
	        			PdfPCell cell38 = null;
	        			PdfPCell cell380 = null;
	        			PdfPCell cell381 = null;
	        			PdfPCell cell382 = null;
	        			PdfPCell cell383 = null;
	        			PdfPCell cell384 = null;
	        			PdfPCell cell385 = null;
	        			
	        			cell31 =new PdfPCell(new Paragraph("SI No",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			cell32 =new PdfPCell(new Paragraph("Description",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			if(gstFlag.equals("1")){
	        				cell33 =new PdfPCell(new Paragraph("HSN Code",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
		           			cell33.setPaddingBottom(5);
		           			
	        			}
	        			cell34 =new PdfPCell(new Paragraph("SCH",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			cell35 =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			cell36 =new PdfPCell(new Paragraph("Exp.Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			cell37 =new PdfPCell(new Paragraph("Qty",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			cell38 =new PdfPCell(new Paragraph("MRP",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell31.setPaddingBottom(5);
	           			cell32.setPaddingBottom(5);
	           			cell34.setPaddingBottom(5);
	           			cell35.setPaddingBottom(5);
	           			cell36.setPaddingBottom(5);
	           			cell37.setPaddingBottom(5);
	           			cell38.setPaddingBottom(5);
	        			
	           			
	           			if(gstFlag.equals("1")){
	           			 cell380 =new PdfPCell(new Paragraph("(%)",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			 cell381 =new PdfPCell(new Paragraph("Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			 cell382 =new PdfPCell(new Paragraph("(%)",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			 cell383 =new PdfPCell(new Paragraph("Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			 cell384 =new PdfPCell(new Paragraph("(%)",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			 cell385 =new PdfPCell(new Paragraph("Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell380.setPaddingBottom(5);
	           			cell381.setPaddingBottom(5);
	           			cell382.setPaddingBottom(5);
	           			cell383.setPaddingBottom(5);
	           			cell384.setPaddingBottom(5);
	           			cell385.setPaddingBottom(5);
	           			
	           			
	           			}
	           			
	           			PdfPCell cell39 =new PdfPCell(new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell39.setPaddingBottom(5);
	           			
	           			if(gstFlag.equals("1")){
	           				cell31.disableBorderSide(Rectangle.TOP);
	        				cell32.disableBorderSide(Rectangle.TOP);
	        				cell33.disableBorderSide(Rectangle.TOP);
	        				cell34.disableBorderSide(Rectangle.TOP);
	        				cell35.disableBorderSide(Rectangle.TOP);
	        				cell36.disableBorderSide(Rectangle.TOP);
	        				cell37.disableBorderSide(Rectangle.TOP);
	        				cell38.disableBorderSide(Rectangle.TOP);
	        				cell39.disableBorderSide(Rectangle.TOP);
	           				table5.addCell(cell31);
		        			table5.addCell(cell32);
		        			table5.addCell(cell33);	
		        			table5.addCell(cell34);
		                    table5.addCell(cell35);
		         			table5.addCell(cell36);
		          			table5.addCell(cell37);
		           			table5.addCell(cell38);
	           				table5.addCell(cell380);
		           			table5.addCell(cell381);
		           			table5.addCell(cell382);
		           			table5.addCell(cell383);
		           			table5.addCell(cell384);
		           			table5.addCell(cell385);
	           				table5.addCell(cell39);
	           			}else{
	           				table5.addCell(cell31);
		        			table5.addCell(cell32);
		        			table5.addCell(cell34);
		                    table5.addCell(cell35);
		         			table5.addCell(cell36);
		          			table5.addCell(cell37);
		           			table5.addCell(cell38);
	           				table5.addCell(cell39);
	           			}
	           		//to add cgst,sgst and igst header cells
	           			if(gstFlag.equals("1")){
	           				PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
	        				PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        				PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        				PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        				d1.disableBorderSide(Rectangle.BOTTOM);
	        				
	        				cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
	        				sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
	        				ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(cg);
	        				tableEmpty.addCell(sg);
	        				tableEmpty.addCell(ig);
	        				tableEmpty.addCell(d1);
	        				document.add(tableEmpty);
	           			}
	           			
	        		}
	        			Paragraph d1 = new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                    Paragraph d11= new Paragraph(item.getMsMatServiceHeaderSpTbl().getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                    Paragraph d2= new Paragraph(item.getScheduled(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                    Paragraph d22 = new Paragraph(item.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                    Paragraph d3 = new Paragraph(sd.format(item.getExpDate()).toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                   PdfPCell cell5 =new PdfPCell(new Paragraph(item.getConfirmQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	                    cell5.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    Paragraph d5 = new Paragraph(df.format(item.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                   PdfPCell cell7 =new PdfPCell(new Paragraph(df.format(item.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	                   cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                   
	                 //rate
						if(item.getRateWiseAmt()!=null){
							rate = item.getRateWiseAmt();
						}
						rateTot = item.getConfirmQuantity() * rate;
						grandRateTot = grandRateTot+rateTot;
	                   //gst
	                   Double cgstId=0.0, sgstId=0.0,igstId=0.0,cgstAmt=0.0,sgstAmt=0.0,igstAmt=0.0;
	                   String hsnCode = "";
	                   if(item!=null && item.getCgstTaxId()!=null){
	                	   cgstId	= item.getCgstTaxId().getTaxRate();
	                   }
	                   if(item!=null && item.getSgstTaxId()!=null){
	                	   sgstId = item.getSgstTaxId().getTaxRate();
	                   }
	                   if(item!=null && item.getIgstTaxId()!=null){
	                	   igstId = item.getIgstTaxId().getTaxRate();
	                   }
	                   if(item!=null && item.getCgstItemAmt()!=null){
	                	   cgstAmt = item.getCgstItemAmt();
	                   }
	                   if(item!=null && item.getSgstItemAmt()!=null){
	                	   sgstAmt = item.getSgstItemAmt();
	                   }
	                   if(item!=null && item.getIgstItemAmt()!=null){
	                	   igstAmt = item.getIgstItemAmt();
	                   }
	                   if(item.getMsMatServiceHeaderSpTbl()!=null && item.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !item.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
							hsnCode = item.getMsMatServiceHeaderSpTbl().getHsnCode();
						}
	                   grandSgstFinal = grandSgstFinal+sgstAmt;
						grandCgstFinal = grandCgstFinal+cgstAmt;
						grandIgstFinal = grandIgstFinal+igstAmt;
	                   
						Paragraph d50 = null;
						Paragraph d51 = null;
						Paragraph d52 = null;
						Paragraph d53 = null;
						Paragraph d54 = null;
						Paragraph d55 = null;
						Paragraph d56 = null;
						if(gstFlag.equals("1")){
							
						
						 d50 = new Paragraph((cgstId.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d51 = new Paragraph((sgstId.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d52 = new Paragraph((igstId.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d53 = new Paragraph((cgstAmt.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d54 = new Paragraph((sgstAmt.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d55 = new Paragraph((igstAmt.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d56 = new Paragraph(new Paragraph(""+hsnCode ,FontFactory.getFont("Calibri",7,Font.NORMAL,Color.BLACK)));
						}
						
	                    table5.addCell(d1);
	                    table5.addCell(d11);
	                    if(gstFlag.equals("1")){
	                    	table5.addCell(d56);
	                    }
	                    table5.addCell(d2);
	                    table5.addCell(d22);
	                    table5.addCell(d3);
	                    table5.addCell(cell5);
	                    table5.addCell(d5);
	                    
	                    
	                    //gst
	                    if(gstFlag.equals("1")){
	                    table5.addCell(d50);
	                    table5.addCell(d53);
	                    table5.addCell(d51);
	                    table5.addCell(d54);
	                    table5.addCell(d52);
	                    table5.addCell(d55);
	                    }
	                    table5.addCell(cell7);
	                	grandTotal=grandTotal+item.getAmount();
	        	i++;	
	        	}
	        	document.add(table5);
	        	float[] widthsDR5 = {0.55f};
				PdfPTable table55 = new PdfPTable(widthsDR5);        
				table55.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table55.setWidthPercentage(100);
				
				PdfPCell  k111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				k111.disableBorderSide(Rectangle.RIGHT);
				k111.disableBorderSide(Rectangle.LEFT);
				k111.disableBorderSide(Rectangle.BOTTOM);
				table55.addCell(k111);
				
				document.add(table55);
	        	float[] widths2 = {0.55f,0.30f,0.15f};
				PdfPTable table2 = new PdfPTable(widths2);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				PdfPTable table220 = new PdfPTable(widths2);        
				table220.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table220.setWidthPercentage(100);
				if(gstFlag.equals("1")){
					//subtotal
					PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m31.disableBorderSide(Rectangle.BOX);
					m21.disableBorderSide(Rectangle.BOX);
					m11.disableBorderSide(Rectangle.BOX);
					table220.addCell(m11);
					table220.addCell(m21);
					table220.addCell(m31);
					
					//Discount
					PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discValue),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m311.disableBorderSide(Rectangle.BOX);
					m211.disableBorderSide(Rectangle.BOX);
					m111.disableBorderSide(Rectangle.BOX);
					table220.addCell(m111);
					table220.addCell(m211);
					table220.addCell(m311);
					
					//Total Bill Value
					PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m3111.disableBorderSide(Rectangle.BOX);
					m2111.disableBorderSide(Rectangle.BOX);
					m1111.disableBorderSide(Rectangle.BOX);
					table220.addCell(m1111);
					table220.addCell(m2111);
					table220.addCell(m3111);
					
					document.add(table220);
					document.add(new Paragraph("_________________________________________________________________________"));
					document.add(new Paragraph("\n"));
					
					
					PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m2  =new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m3  =new PdfPCell(new Paragraph(""+df.format(grandTotal-grandIgstFinal-grandCgstFinal-grandSgstFinal-discValue),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m3.disableBorderSide(Rectangle.BOX);
					m2.disableBorderSide(Rectangle.BOX);
					m1.disableBorderSide(Rectangle.BOX);
					table2.addCell(m1);
					table2.addCell(m2);
					table2.addCell(m3);
				}else{
					PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m2  =new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m3  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m3.disableBorderSide(Rectangle.BOX);
					m2.disableBorderSide(Rectangle.BOX);
					m1.disableBorderSide(Rectangle.BOX);
					table2.addCell(m1);
					table2.addCell(m2);
					table2.addCell(m3);
				}
				if(pshBean.getAuthorizeHeaderTbl()!=null && !pshBean.getAuthorizeHeaderTbl().equals("")){
					PdfPCell p11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell p12  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell p13  =new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					p13.disableBorderSide(Rectangle.BOX);
					p12.disableBorderSide(Rectangle.BOX);
					p11.disableBorderSide(Rectangle.BOX);
					table2.addCell(p11);
					table2.addCell(p12);
					table2.addCell(p13);
	
	
					PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  q3 =new PdfPCell();
					if(request.getParameter("receiptIdForRec")!=null && !request.getParameter("receiptIdForRec").equals("") && !paidAmtShrt){
						if(billOutTotalPartial!=null && !billOutTotalPartial.equals("")){
							q3=new PdfPCell(new Paragraph(""+df.format(Math.round(billOutTotalPartial)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}else{
							q3=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	(discValue)	-	Double.parseDouble(totalPaid))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}
					}else{
						q3=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	(discValue)	-Double.parseDouble(netAmtVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					}
					q3.disableBorderSide(Rectangle.BOX);
					q2.disableBorderSide(Rectangle.BOX);
					q1.disableBorderSide(Rectangle.BOX);
					table2.addCell(q1);
					table2.addCell(q2);
					table2.addCell(q3);
				}
				if(gstFlag.equals("1")){
				//sgsttot
				PdfPCell  f10  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				f30.disableBorderSide(Rectangle.BOX);
				f20.disableBorderSide(Rectangle.BOX);
				f10.disableBorderSide(Rectangle.BOX);
				table2.addCell(f10);
				table2.addCell(f20);
				table2.addCell(f30);
				//cgsttot
				PdfPCell  f11  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				f31.disableBorderSide(Rectangle.BOX);
				f21.disableBorderSide(Rectangle.BOX);
				f11.disableBorderSide(Rectangle.BOX);
				table2.addCell(f11);
				table2.addCell(f21);
				table2.addCell(f31);
				//igsttot
				PdfPCell  f12  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				f32.disableBorderSide(Rectangle.BOX);
				f22.disableBorderSide(Rectangle.BOX);
				f12.disableBorderSide(Rectangle.BOX);
				table2.addCell(f12);
				table2.addCell(f22);
				table2.addCell(f32);
				}
				if(receiptId.startsWith("PHCS")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}else if(receiptId.startsWith("PHCR")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Credit Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}
				
				document.add(table2);
				float[] widthsDR2 = {0.55f};
				PdfPTable table222 = new PdfPTable(widthsDR2);        
				table222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table222.setWidthPercentage(100);
				
				PdfPCell  k11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				k11.disableBorderSide(Rectangle.RIGHT);
				k11.disableBorderSide(Rectangle.LEFT);
				k11.disableBorderSide(Rectangle.BOTTOM);
				table222.addCell(k11);
				
				document.add(table222);
				
				float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
				PdfPTable table33 = new PdfPTable(widthsDR3);
				table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table33.setWidthPercentage(100);
				ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
				paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
				if(paymentModeAmt.size()>0){
					Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					table33.addCell(s01);
					table33.addCell(s02);
					table33.addCell(s03);
					table33.addCell(s04);
					table33.addCell(s07);
					table33.addCell(s08);
				}
				
				for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
					String	mode		=	"";
					Double	amt1			=	0.00;
					String holderName	=	"";
					String cardNo		=	"";
					String batchNo1  	=	"";
					String appNo		=	"";
					if(bean.getMasterPaymentModeTbl()!=null){
						mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
					}
					if(bean.getAmount()>0){
						amt1	=	bean.getAmount();
					}
					if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
						holderName	=	bean.getCardHolderName();
					}
					if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
						cardNo		=	bean.getCardNo();
					}
					
					if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
						batchNo1		=	bean.getBatchNo();
					}
					if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
						appNo		=	bean.getApprovalNo();
					}
					Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s12 =new  Paragraph(""+df.format(amt1),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					table33.addCell(s11);
					table33.addCell(s12);
					table33.addCell(s13);
					table33.addCell(s14);
					table33.addCell(s17);
					table33.addCell(s18);
				}
				
					document.add(table33);
				document.add(new Paragraph("\n"));
				float[] widths3={0.15f,0.25f,0.15f,0.30f};
		        PdfPTable table3 = new PdfPTable(widths3);
		        table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		        table3.setWidthPercentage(100);
				Paragraph p111 = new  Paragraph("Printed By   :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p112 = new  Paragraph(" "+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p113 = new  Paragraph("Generated By   :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p114 = new  Paragraph(" "+pshBean.getGeneratedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				p111.setAlignment(Paragraph.ALIGN_RIGHT);
				p112.setAlignment(Paragraph.ALIGN_LEFT);
				p113.setAlignment(Paragraph.ALIGN_RIGHT);
				p114.setAlignment(Paragraph.ALIGN_LEFT);
				table3.addCell(p111);
				table3.addCell(p112);
				table3.addCell(p113);
				table3.addCell(p114);
				Paragraph n111 = 	new	 Paragraph("Printed Date:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n12 =	new  Paragraph(" "+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n13 =	new  Paragraph("Generated Date:",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n14 =	new  Paragraph(" "+sdf1.format(pshBean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				n111.setAlignment(Paragraph.ALIGN_RIGHT);
				n12.setAlignment(Paragraph.ALIGN_LEFT);
				n13.setAlignment(Paragraph.ALIGN_RIGHT);
				n14.setAlignment(Paragraph.ALIGN_LEFT);
				table3.addCell(n111);
				table3.addCell(n12);
				table3.addCell(n13);
				table3.addCell(n14);
				document.add(table3);
				//document.add(new Paragraph("\n"));
				
				PdfPTable table22 = new PdfPTable(widths2);
				table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table22.setWidthPercentage(100);
				
				Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para1.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para1);
				Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para2.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para2);
				Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para3.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(para3);
	        	
				Paragraph e44 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				e44.setAlignment(Paragraph.ALIGN_RIGHT);
				document.add(e44);
			document.close();
			stockId		=	request.getParameter("printStockId");
		   request.setAttribute("printStockId",random4Digits+pshBean.getStockIssueId());
		   request.setAttribute("fromDate",request.getParameter("fromDate"));
		   request.setAttribute("toDate",request.getParameter("toDate"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	return mapping.findForward("success");
	}
	
	public ActionForward printBillWithOut(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{

		DecimalFormat df     	= 	new DecimalFormat("0.00");
		PharStockIssueHeaderTbl	pshBean			=	null;
		HttpSession userSession					=	request.getSession(false);
		long serverTime 						=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 				=	new java.util.Date(serverTime);
		
		String stockId		=	request.getParameter("printStockId");
		SimpleDateFormat sd		=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
		try{
			ArrayList arrayList 	=	util.tableDetails("PharStockIssueHeaderTbl", "stockIssueId",stockId);
			Iterator it				=	arrayList.iterator();
			while(it.hasNext()) {
				pshBean				=	(PharStockIssueHeaderTbl)it.next();
			}
			String patientid		=	"";
			String patientName		=	"";
			String gender			=	"";
			String episodeid		=	"";
			Double grandTotal       =0.0,rate=0.0,rateTot=0.0,grandRateTot=0.0,grandSgstFinal=0.0,grandCgstFinal=0.0,grandIgstFinal=0.0;
			String prescribedBy		=	"";
			Integer printCount		=	0;
		    String receiptId 		= 	"";
		    String  EmpCode          =   "";
			Date age2=null;
			String age="";
		    byte[] barcode1;
	        String barCodeConvert =null;
		    Double discValue = 0.00;
		    String gstFlag		= 	null;
			
			if(pshBean.getPatientDetailsTbl()!=null){
				patientName = util.getPatientFullName(pshBean.getPatientDetailsTbl());
			}
			if(pshBean.getPatientDetailsTbl()!=null){
				patientName = util.getPatientFullName(pshBean.getPatientDetailsTbl());
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null && pshBean.getPatientDetailsTbl().getDob()!=null){
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl().getDob()!=null){
				age2 = pshBean.getPatientDetailsTbl().getDob();
				
				age=new SimpleDateFormat(util.getDateFormat()).format(age2);
				age=util.convertDatetoAge(age);
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMasterGenderTbl()!=null){
					gender			=	pshBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				if(pshBean.getPatientDetailsTbl().getMobile()!=null){
				}
			}
			if(pshBean!=null && pshBean.getPatientDetailsTbl()!=null){
				patientid			=	pshBean.getPatientDetailsTbl().getPatientId();
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				episodeid			=	pshBean.getEpisodeDetailsTbl().getEpisodeId();
				if(episodeid!=null && !episodeid.equals("") && episodeid.startsWith("RTED")){
					
				}else if(pshBean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){
				}
			}
			if(pshBean!=null && pshBean.getEpisodeDetailsTbl()!=null){
				if(pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && pshBean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				}
			}
			if(pshBean.getPrescribedBy()!=null){
				prescribedBy		=	pshBean.getPrescribedBy().toString();
			}
			if(pshBean.getPrintCount()!=null){
				printCount	=	pshBean.getPrintCount();
			}
			if(userSession.getAttribute("LoginUser") != null) {
			}

			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			if(user!=null){
	        EmpCode=user.getEmpDetailsTbl().getEmpCode();
			}
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				//genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				genBy =	genBy+util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
				
			}
			if(pshBean.getPaymentDetailsTbl()!=null){
				receiptId = pshBean.getPaymentDetailsTbl().getReceiptId();
			}else{
				if(pshBean.getAuthorizeHeaderTbl()!=null && !pshBean.getAuthorizeHeaderTbl().equals("")){
					receiptId=pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId();
				}
			}
			if(pshBean.getDiscountAmount()!=null){
				discValue = pshBean.getDiscountAmount();
			}
			if(pshBean.getGstTotAmt()!=null){
			}
			if(pshBean.getGstFlag()!=null && !pshBean.getGstFlag().equals("")){
				gstFlag	= pshBean.getGstFlag();
			}
			String AgeOrGender="";
			if(age.equals(""))
			{
				AgeOrGender=AgeOrGender+""+gender;
			}else{
			AgeOrGender=AgeOrGender+""+age+"/"+gender;
			}
			dao.updatePrintCount(stockId, printCount+1);
			
			String	netAmtVal	=	"0.00";
			Double amounts=0.00;
			String totalPaid="0.00";
			boolean paidAmtShrt =false;
			PaymentDetailsTbl pdtbl =null;
			Double billOutTotalPartial=0.00;
			ArrayList al =new ArrayList();
			if(receiptId!=null){
				if(receiptId.contains("AUPH")){
					 al =util.getTableDetailsOrderBy("PaymentDetailsTbl", "authorizeHeaderTbl.authorizeHeaderId",receiptId, "receiptId");
				}else{
					if(pshBean.getAuthorizeHeaderTbl()!=null && pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId()!=null){
						al =util.getTableDetailsOrderBy("PaymentDetailsTbl", "authorizeHeaderTbl.authorizeHeaderId",pshBean.getAuthorizeHeaderTbl().getAuthorizeHeaderId(), "receiptId");
					}
				}
				if(!receiptId.contains("AUPH")){
					totalPaid 				= 	util.getPaidAmtByPatidEpidBillNo(patientid,episodeid,receiptId);
				}else{
					paidAmtShrt=true;
				}
				if(request.getParameter("receiptIdForRec")!=null && !request.getParameter("receiptIdForRec").equals("")){
					receiptId=request.getParameter("receiptIdForRec");
					if(!receiptId.contains("AUPH") && al!=null && al.size()>=2){
						pdtbl=(PaymentDetailsTbl)util.getObject("PaymentDetailsTbl", "receiptId", receiptId, 0, 0);
						if(pdtbl!=null && pdtbl.getPartialAuthAmt()!=null && !pdtbl.getPartialAuthAmt().equals("")){
							billOutTotalPartial=pdtbl.getPartialAuthAmt();
							paidAmtShrt=false;
						}	
					}
				}
				ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
				paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
				for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
					if(bean.getAmount()>0){
						amounts	=	amounts+bean.getAmount();
					}
				}
				netAmtVal=amounts.toString();
			}else{
				netAmtVal	=	"0.00";
			}
			if(paidAmtShrt){
				totalPaid 				= 	netAmtVal;
			}
			Calendar	cal	 		=	 Calendar.getInstance();
			cal.getTime();
			Document document 		=	 new Document(PageSize.A4, 50, 50, 4, 30);
			String str 				=	 request.getRealPath("/");
			str 					=	 str+"/Prints/"+stockId+".pdf";
			
			PdfWriter.getInstance(document,new FileOutputStream(str));
			document.open();
			EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeid, "patientDetailsTbl.patientId", patientid);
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
                   PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
                  tableBar2.disableBorderSide(Rectangle.BOX);
   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
   				tableBar2.setPaddingTop(0);
   				tableBar2.setPaddingRight(60);
   				
   				tableBar.addCell(tableBar2);
                   }
               //barcode end here
			String path 			=	request.getRealPath("/");
			//for showing logo in pdf page kapil
			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
       	    	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
			
			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);
			
			Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);
			
			PdfPCell n1M1 	= 	new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);	
			n1M1.addElement(pa11);	
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			Paragraph pa13 = new Paragraph("Tax Invoice",FontFactory.getFont(FontFactory.TIMES_ROMAN,14,Font.BOLD,Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);
			document.add(pa13);
			Paragraph pa14 = new Paragraph("Pharmacy Detailed Bill",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			pa14.setAlignment(Element.ALIGN_CENTER);
			document.add(tableBar);
			document.add(pa14);
			document.add(new Paragraph("\n"));
	     
			float[] widths={0.20f,0.35f,0.20f,0.40f};
	        PdfPTable table = new PdfPTable(widths);
	        table.getDefaultCell().setBorder(PdfPCell.BOX);
	        table.setWidthPercentage(100);
			Paragraph p1 = new  Paragraph("Patient ID" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p2 = new  Paragraph(" "+patientid,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p3 = new  Paragraph("Bill No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph p4 = new  Paragraph(" "+receiptId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(p1);
			table.addCell(p2);
			table.addCell(p3);
			table.addCell(p4);
			Paragraph n1 = 	new	 Paragraph("Patient Name" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n2 =	new  Paragraph(" "+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n3 =	new  Paragraph("Age/Gender :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph n4 =	new  Paragraph(" "+AgeOrGender,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(n1);
			table.addCell(n2);
			table.addCell(n3);
			table.addCell(n4);
			Paragraph a1 = new Paragraph("Prescribed By" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a2 = new Paragraph(" "+prescribedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a3 = new Paragraph("Date",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			Paragraph a4 = new Paragraph(" "+sdf1.format(pshBean.getGeneratedDate()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
			table.addCell(a1);
			table.addCell(a2);
			table.addCell(a3);
			table.addCell(a4);

			PdfPCell  c1 =	new PdfPCell(new  Paragraph("DL No ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c2 =	new PdfPCell(new  Paragraph("TS/HYD/2023-100214",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c3 =	new PdfPCell(new  Paragraph("GSTIN ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			PdfPCell  c4 =	new PdfPCell(new  Paragraph("36AAJCV1075C1ZG",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
			table.addCell(c1);
			table.addCell(c2);
			table.addCell(c3);
			table.addCell(c4);
			document.add(table);
			document.add(new Paragraph("\n"));
			PdfPTable table5;
			PdfPTable tableEmpty = null;
			 	
			if(gstFlag.equals("1")){
					float[] widths5={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.06f,0.05f,0.06f,0.04f,0.05f,0.05f,0.06f};
					table5 						=	new PdfPTable(widths5);
					float[] emptyWidths={0.03f,0.08f,0.04f,0.04f,0.06f,0.06f,0.03f,0.04f,0.11f,0.10f,0.10f,0.06f};
					tableEmpty = new PdfPTable(emptyWidths);
					tableEmpty.setWidthPercentage(100);
				}else{
					float[] widths5							=	{0.1f,0.35f,0.2f,0.15f,0.15f,0.1f,0.1f,0.15f};	
					 table5 						=	new PdfPTable(widths5);
				}
				table5.getDefaultCell().setBorder(PdfCell.BOX);
				table5.setWidthPercentage(100);
				int i									=	1;
	            ArrayList itemList 	=	util.tableDetails("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId",stockId );
				Iterator itlist				=	itemList.iterator();
				while(itlist.hasNext()) {
					PharmacyStockIssueItemTbl item=(PharmacyStockIssueItemTbl)itlist.next();
	        		if(i==1) {
	        			PdfPCell cell33 = null;
	        			PdfPCell cell380 = null;
	        			PdfPCell cell381 = null;
	        			PdfPCell cell382 = null;
	        			PdfPCell cell383 = null;
	        			PdfPCell cell384 = null;
	        			PdfPCell cell385 = null;
	        			PdfPCell cell31 =new PdfPCell(new Paragraph("SI No",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			PdfPCell cell32 =new PdfPCell(new Paragraph("Product",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			
	        			if(gstFlag.equals("1")){
	        				cell33 =new PdfPCell(new Paragraph("HSN Code",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        				cell33.setPaddingBottom(5);
	        			}
	        			PdfPCell cell34 =new PdfPCell(new Paragraph("Scheduled",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			PdfPCell cell35 =new PdfPCell(new Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			PdfPCell cell36 =new PdfPCell(new Paragraph("Expiry",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			PdfPCell cell37 =new PdfPCell(new Paragraph("QTY",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			PdfPCell cell38 =new PdfPCell(new Paragraph("MRP",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        			cell31.setPaddingBottom(5);
	        			cell32.setPaddingBottom(5);
	        			cell34.setPaddingBottom(5);
	        			cell35.setPaddingBottom(5);
	        			cell36.setPaddingBottom(5);
	        			cell37.setPaddingBottom(5);
	        			cell38.setPaddingBottom(5);
	        			
	        			
	           			
	        			if(gstFlag.equals("1")){
	           			//gst
	           			cell380 =new PdfPCell(new Paragraph("(%)",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell381 =new PdfPCell(new Paragraph("Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell382 =new PdfPCell(new Paragraph("(%)",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell383 =new PdfPCell(new Paragraph("Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell384 =new PdfPCell(new Paragraph("(%)",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell385 =new PdfPCell(new Paragraph("Amt",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell380.setPaddingBottom(5);
	           			cell381.setPaddingBottom(5);
	           			cell382.setPaddingBottom(5);
	           			cell383.setPaddingBottom(5);
	           			cell384.setPaddingBottom(5);
	           			cell385.setPaddingBottom(5);
	           			
	           			}
	           			PdfPCell cell39 =new PdfPCell(new Paragraph("AMOUNT",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	           			cell39.setPaddingBottom(5);
	           			
	           			if(gstFlag.equals("1")){
	           				cell31.disableBorderSide(Rectangle.TOP);
	        				cell32.disableBorderSide(Rectangle.TOP);
	        				cell33.disableBorderSide(Rectangle.TOP);
	        				cell34.disableBorderSide(Rectangle.TOP);
	        				cell35.disableBorderSide(Rectangle.TOP);
	        				cell36.disableBorderSide(Rectangle.TOP);
	        				cell37.disableBorderSide(Rectangle.TOP);
	        				cell38.disableBorderSide(Rectangle.TOP);
	        				cell39.disableBorderSide(Rectangle.TOP);
	           				table5.addCell(cell31);
		        			table5.addCell(cell32);
		        			table5.addCell(cell33);	
	           				table5.addCell(cell34);
		                    table5.addCell(cell35);
		         			table5.addCell(cell36);
		          			table5.addCell(cell37);
		           			table5.addCell(cell38);
	           				table5.addCell(cell380);
		           			table5.addCell(cell381);
		           			table5.addCell(cell382);
		           			table5.addCell(cell383);
		           			table5.addCell(cell384);
		           			table5.addCell(cell385);
	           				table5.addCell(cell39);
	           			}else{
	           				table5.addCell(cell31);
		        			table5.addCell(cell32);
		        			table5.addCell(cell34);
		                    table5.addCell(cell35);
		         			table5.addCell(cell36);
		          			table5.addCell(cell37);
		           			table5.addCell(cell38);
	           				
	           				table5.addCell(cell39);
	           			}
	           			//to add cgst,sgst and igst header cells
	           			if(gstFlag.equals("1")){
	           				PdfPCell  d1 = new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
	        				PdfPCell  cg = new PdfPCell(new Paragraph("CGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        				PdfPCell  sg = new PdfPCell(new Paragraph("SGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        				PdfPCell  ig = new PdfPCell(new Paragraph("IGST",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	        				d1.disableBorderSide(Rectangle.BOTTOM);
	        				
	        				cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
	        				sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
	        				ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(d1);
	        				tableEmpty.addCell(cg);
	        				tableEmpty.addCell(sg);
	        				tableEmpty.addCell(ig);
	        				tableEmpty.addCell(d1);
	        				document.add(tableEmpty);
	           			}
	           			
	        		}
	        			Paragraph d1 = new Paragraph(i+"",FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                    Paragraph d11= new Paragraph(item.getMsMatServiceHeaderSpTbl().getMaterialDesc(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                    Paragraph d2= new Paragraph(item.getScheduled(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                    Paragraph d22 = new Paragraph(item.getBatchNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                    Paragraph d3 = new Paragraph(sd.format(item.getExpDate()).toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                   PdfPCell cell5 =new PdfPCell(new Paragraph(item.getConfirmQuantity().toString(),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	                    cell5.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                    Paragraph d5 = new Paragraph(df.format(item.getMrp()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
	                   PdfPCell cell7 =new PdfPCell(new Paragraph(df.format(item.getAmount()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	                   cell7.setHorizontalAlignment(Element.ALIGN_RIGHT);
	                   
	                   
	                 //rate
						if(item.getRateWiseAmt()!=null){
							rate = item.getRateWiseAmt();
						}
						rateTot = item.getConfirmQuantity() * rate;
						grandRateTot = grandRateTot+rateTot;
	                   //gst
	                   Double cgstId=0.0, sgstId=0.0,igstId=0.0,cgstAmt=0.0,sgstAmt=0.0,igstAmt=0.0;
	                   String hsnCode = "";
	                   if(item!=null && item.getCgstTaxId()!=null){
	                	   cgstId	= item.getCgstTaxId().getTaxRate();
	                   }
	                   if(item!=null && item.getSgstTaxId()!=null){
	                	   sgstId = item.getSgstTaxId().getTaxRate();
	                   }
	                   if(item!=null && item.getIgstTaxId()!=null){
	                	   igstId = item.getIgstTaxId().getTaxRate();
	                   }
	                   if(item!=null && item.getCgstItemAmt()!=null){
	                	   cgstAmt = item.getCgstItemAmt();
	                   }
	                   if(item!=null && item.getSgstItemAmt()!=null){
	                	   sgstAmt = item.getSgstItemAmt();
	                   }
	                   if(item!=null && item.getIgstItemAmt()!=null){
	                	   igstAmt = item.getIgstItemAmt();
	                   }
	                   if(item.getMsMatServiceHeaderSpTbl()!=null && item.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !item.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
							hsnCode = item.getMsMatServiceHeaderSpTbl().getHsnCode();
						}
	                   	grandSgstFinal = grandSgstFinal+sgstAmt;
						grandCgstFinal = grandCgstFinal+cgstAmt;
						grandIgstFinal = grandIgstFinal+igstAmt;
	                   
						Paragraph d220 = null;
						Paragraph d221 = null;
						Paragraph d222 = null;
						Paragraph d223 = null;
						Paragraph d224 = null;
						Paragraph d225 = null;
						Paragraph d226 = null;
						if(gstFlag.equals("1")){
						 d220 = new Paragraph((cgstId.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d221 = new Paragraph((sgstId.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d222 = new Paragraph((igstId.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d223 = new Paragraph((cgstAmt.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d224 = new Paragraph((sgstAmt.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d225 = new Paragraph((igstAmt.toString()),FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK));
						 d226 = new Paragraph(new Paragraph(""+hsnCode ,FontFactory.getFont(FontFactory.TIMES_ROMAN,7,Font.NORMAL,Color.BLACK)));
	                    
	                  
						}
	                    table5.addCell(d1);
	                    table5.addCell(d11);
	                    if(gstFlag.equals("1")){
	                    	table5.addCell(d226);
	                    }
	                    table5.addCell(d2);
	                    table5.addCell(d22);
	                    
	                    table5.addCell(d3);
	                    table5.addCell(cell5);
	                    table5.addCell(d5);
	                    
	                    if(gstFlag.equals("1")){
	                    table5.addCell(d220);
	                    table5.addCell(d223);
	                    table5.addCell(d221);
	                    table5.addCell(d224);
	                    table5.addCell(d222);
	                    table5.addCell(d225);
	                    }
	                    table5.addCell(cell7);
	                     
	        		grandTotal=grandTotal+item.getAmount();
	        	i++;	
	        	}
	        	document.add(table5);
	        	float[] widthsDR5 = {0.55f};
				PdfPTable table55 = new PdfPTable(widthsDR5);        
				table55.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table55.setWidthPercentage(100);
				
				PdfPCell  k111  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				k111.disableBorderSide(Rectangle.RIGHT);
				k111.disableBorderSide(Rectangle.LEFT);
				k111.disableBorderSide(Rectangle.BOTTOM);
				table55.addCell(k111);
				
				document.add(table55);
	        	float[] widths2 = {0.55f,0.30f,0.15f};
				PdfPTable table2 = new PdfPTable(widths2);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				PdfPTable table525 = new PdfPTable(widths2);        
				table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table2.setWidthPercentage(100);
				if(gstFlag.equals("1")){
					
					//subtotal
					PdfPCell  m11  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m21  =new PdfPCell(new Paragraph("Sub Total",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m31  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m31.disableBorderSide(Rectangle.BOX);
					m21.disableBorderSide(Rectangle.BOX);
					m11.disableBorderSide(Rectangle.BOX);
					table525.addCell(m11);
					table525.addCell(m21);
					table525.addCell(m31);
					
					//Discount
					PdfPCell  m111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m211  =new PdfPCell(new Paragraph("Discount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m311  =new PdfPCell(new Paragraph(""+df.format(discValue),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m311.disableBorderSide(Rectangle.BOX);
					m211.disableBorderSide(Rectangle.BOX);
					m111.disableBorderSide(Rectangle.BOX);
					table525.addCell(m111);
					table525.addCell(m211);
					table525.addCell(m311);
					
					//Total Bill Value
					PdfPCell  m1111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m2111  =new PdfPCell(new Paragraph("Tot Bill Value",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m3111  =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m3111.disableBorderSide(Rectangle.BOX);
					m2111.disableBorderSide(Rectangle.BOX);
					m1111.disableBorderSide(Rectangle.BOX);
					table525.addCell(m1111);
					table525.addCell(m2111);
					table525.addCell(m3111);
					
					document.add(table525);
					document.add(new Paragraph("_________________________________________________________________________"));
					document.add(new Paragraph("\n"));
					
					PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m2  =new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m3  =new PdfPCell(new Paragraph(""+df.format(grandTotal-grandIgstFinal-grandCgstFinal-grandSgstFinal-discValue),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m3.disableBorderSide(Rectangle.BOX);
					m2.disableBorderSide(Rectangle.BOX);
					m1.disableBorderSide(Rectangle.BOX);
					table2.addCell(m1);
					table2.addCell(m2);
					table2.addCell(m3);
				}else{
					PdfPCell  m1  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  m2  =new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  m3  =new PdfPCell(new Paragraph(""+df.format(grandTotal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					m3.disableBorderSide(Rectangle.BOX);
					m2.disableBorderSide(Rectangle.BOX);
					m1.disableBorderSide(Rectangle.BOX);
					table2.addCell(m1);
					table2.addCell(m2);
					table2.addCell(m3);
				}
				if(pshBean.getAuthorizeHeaderTbl()!=null && !pshBean.getAuthorizeHeaderTbl().equals("")){
					PdfPCell p111  =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell p112  =new PdfPCell(new Paragraph("Receipt",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell p113  =new PdfPCell(new Paragraph(""+df.format(Double.parseDouble(netAmtVal)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					p113.disableBorderSide(Rectangle.BOX);
					p112.disableBorderSide(Rectangle.BOX);
					p111.disableBorderSide(Rectangle.BOX);
					table2.addCell(p111);
					table2.addCell(p112);
					table2.addCell(p113);
	
	
					PdfPCell  q1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  q2 =new PdfPCell(new Paragraph("Bill Outstanding",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  q3 =new PdfPCell();
					if(request.getParameter("receiptIdForRec")!=null && !request.getParameter("receiptIdForRec").equals("") && !paidAmtShrt){
						if(billOutTotalPartial!=null && !billOutTotalPartial.equals("")){
							q3=new PdfPCell(new Paragraph(""+df.format(Math.round(billOutTotalPartial)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}else{
							q3=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	(discValue)	-	Double.parseDouble(totalPaid))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						}
					}else{
						q3=new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal	-	(discValue)	-Double.parseDouble(netAmtVal))),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					}
					q3.disableBorderSide(Rectangle.BOX);
					q2.disableBorderSide(Rectangle.BOX);
					q1.disableBorderSide(Rectangle.BOX);
					table2.addCell(q1);
					table2.addCell(q2);
					table2.addCell(q3);
				}
				if(gstFlag.equals("1")){
				//sgsttot
				PdfPCell  f10  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  f20  = new PdfPCell(new Paragraph("CGST Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  f30  = new PdfPCell(new Paragraph(""+df.format(grandCgstFinal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				f30.disableBorderSide(Rectangle.BOX);
				f20.disableBorderSide(Rectangle.BOX);
				f10.disableBorderSide(Rectangle.BOX);
				table2.addCell(f10);
				table2.addCell(f20);
				table2.addCell(f30);
				//cgsttot
				PdfPCell  f11  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  f21  = new PdfPCell(new Paragraph("SGST Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  f31  = new PdfPCell(new Paragraph(""+df.format(grandSgstFinal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				f31.disableBorderSide(Rectangle.BOX);
				f21.disableBorderSide(Rectangle.BOX);
				f11.disableBorderSide(Rectangle.BOX);
				table2.addCell(f11);
				table2.addCell(f21);
				table2.addCell(f31);
				//igsttot
				PdfPCell  f12  = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
				PdfPCell  f22 = new PdfPCell(new Paragraph("IGST Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				PdfPCell  f32  = new PdfPCell(new Paragraph(""+df.format(grandIgstFinal),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
				f32.disableBorderSide(Rectangle.BOX);
				f22.disableBorderSide(Rectangle.BOX);
				f12.disableBorderSide(Rectangle.BOX);
				table2.addCell(f12);
				table2.addCell(f22);
				table2.addCell(f32);
				}
				if(receiptId.startsWith("PHCS")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Total Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}else if(receiptId.startsWith("PHCR")){
					PdfPCell  o1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
					PdfPCell  o2 =new PdfPCell(new Paragraph("Credit Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					PdfPCell  o3 =new PdfPCell(new Paragraph(""+df.format(Math.round(grandTotal-discValue)),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
					o3.disableBorderSide(Rectangle.BOX);
					o2.disableBorderSide(Rectangle.BOX);
					o1.disableBorderSide(Rectangle.BOX);
					table2.addCell(o1);
					table2.addCell(o2);
					table2.addCell(o3);
				}
				
				document.add(table2);
				float[] widthsDR2 = {0.55f};
				PdfPTable table222 = new PdfPTable(widthsDR2);        
				table222.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table222.setWidthPercentage(100);
				
				PdfPCell  k11  = new PdfPCell(new Paragraph("",FontFactory.getFont("Calibri",9,Font.NORMAL,Color.BLACK)));
				k11.disableBorderSide(Rectangle.RIGHT);
				k11.disableBorderSide(Rectangle.LEFT);
				k11.disableBorderSide(Rectangle.BOTTOM);
				table222.addCell(k11);
				
				document.add(table222);
				
				float[] widthsDR3={0.15f,0.15f,0.25f,0.15f,0.15f,0.15f};
				PdfPTable table33 = new PdfPTable(widthsDR3);
				table33.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table33.setWidthPercentage(100);
				ArrayList<MultiModePaymentDetailsTbl> paymentModeAmt	= 		new ArrayList();
				paymentModeAmt	=	dao.getPaymentModeObject(receiptId);
				if(paymentModeAmt.size()>0){
					Paragraph s01 =new  Paragraph("Mode",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s02 =new  Paragraph("Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s03 =new  Paragraph("Holder Name",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s04 =new  Paragraph("Card No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s07 =new  Paragraph("Batch No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					Paragraph s08 =new  Paragraph("Approval No",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
					table33.addCell(s01);
					table33.addCell(s02);
					table33.addCell(s03);
					table33.addCell(s04);
					table33.addCell(s07);
					table33.addCell(s08);
				}
				
				for(MultiModePaymentDetailsTbl bean:paymentModeAmt){
					String	mode		=	"";
					Double	amt1			=	0.00;
					String holderName	=	"";
					String cardNo		=	"";
					String batchNo1  	=	"";
					String appNo		=	"";
					if(bean.getMasterPaymentModeTbl()!=null){
						mode	=	bean.getMasterPaymentModeTbl().getPaymentModeDesc();
					}
					if(bean.getAmount()>0){
						amt1	=	bean.getAmount();
					}
					if(bean.getCardHolderName()!=null && !bean.getCardHolderName().equals("")){
						holderName	=	bean.getCardHolderName();
					}
					if(bean.getCardNo()!=null && !bean.getCardNo().equals("")){
						cardNo		=	bean.getCardNo();
					}
					
					if(bean.getBatchNo()!=null && !bean.getBatchNo().equals("")){
						batchNo1		=	bean.getBatchNo();
					}
					if(bean.getApprovalNo()!=null && !bean.getApprovalNo().equals("")){
						appNo		=	bean.getApprovalNo();
					}
					Paragraph s11 =new  Paragraph(""+mode,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s12 =new  Paragraph(""+df.format(amt1),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s13 =new  Paragraph(""+holderName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s14 =new  Paragraph(""+cardNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s17 =new  Paragraph(""+batchNo1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					Paragraph s18 =new  Paragraph(""+appNo,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
					table33.addCell(s11);
					table33.addCell(s12);
					table33.addCell(s13);
					table33.addCell(s14);
					table33.addCell(s17);
					table33.addCell(s18);
				}
				
					document.add(table33);
				document.add(new Paragraph("\n"));
				float[] widths3={0.15f,0.25f,0.15f,0.30f};
		        PdfPTable table3 = new PdfPTable(widths3);
		        table3.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		        table3.setWidthPercentage(100);
				Paragraph p11 = new  Paragraph("Printed By   :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p12 = new  Paragraph(" "+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p13 = new  Paragraph("Generated By   :",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph p14 = new  Paragraph(" "+pshBean.getGeneratedBy(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				p11.setAlignment(Paragraph.ALIGN_RIGHT);
				p12.setAlignment(Paragraph.ALIGN_LEFT);
				p13.setAlignment(Paragraph.ALIGN_RIGHT);
				p14.setAlignment(Paragraph.ALIGN_LEFT);
				table3.addCell(p11);
				table3.addCell(p12);
				table3.addCell(p13);
				table3.addCell(p14);
				Paragraph n111 = 	new	 Paragraph("Printed Date:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n12 =	new  Paragraph(" "+sdf1.format(resultdate),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n13 =	new  Paragraph("Generated Date:",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				Paragraph n14 =	new  Paragraph(" "+sdf1.format(pshBean.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				n111.setAlignment(Paragraph.ALIGN_RIGHT);
				n12.setAlignment(Paragraph.ALIGN_LEFT);
				n13.setAlignment(Paragraph.ALIGN_RIGHT);
				n14.setAlignment(Paragraph.ALIGN_LEFT);
				table3.addCell(n111);
				table3.addCell(n12);
				table3.addCell(n13);
				table3.addCell(n14);
				document.add(table3);
				
				PdfPTable table22 = new PdfPTable(widths2);
				table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table22.setWidthPercentage(100);
				
				Paragraph para1 =new  Paragraph("Price inclusive of Surcharge & Taxes. Goods once sold will not be taken back.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para1.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para1);
				Paragraph para2 =new  Paragraph("Please consult with Physician before use.",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para2.setAlignment(Paragraph.ALIGN_LEFT);
				document.add(para2);
				Paragraph para3 =new  Paragraph("Thank you for choosing "+util.getHospitals()+".",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
				para3.setAlignment(Paragraph.ALIGN_CENTER);
				document.add(para3);
	        	
				Paragraph e44 =	new  Paragraph("Duplicate Copy No."+printCount,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK));
				e44.setAlignment(Paragraph.ALIGN_RIGHT);
				document.add(e44);
			document.close();
			stockId		=	request.getParameter("printStockId");
		   request.setAttribute("printStockId",pshBean.getStockIssueId());
		   request.setAttribute("fromDate",request.getParameter("fromDate"));
		   request.setAttribute("toDate",request.getParameter("toDate"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	return mapping.findForward("success");
	}
	
	public ActionForward print(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try {
			ReturnedServiceDrugsHeaderTbl rsht		=	new ReturnedServiceDrugsHeaderTbl();
			String billingNo						=	null;
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy							=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(request.getParameter("billNo") != null && !request.getParameter("billNo").equals("")) {
				rsht.setInvoiceNo(request.getParameter("billNo"));
				billingNo			=	request.getParameter("billNo");
			}
			ArrayList<PharmacyStockIssueItemTbl> arrayList	= 	null;
			PharmacyStockIssueItemTbl psit					=	null;
			
			arrayList										=	dao.getPharDetails(billingNo);
			Iterator it										=	arrayList.iterator();
			while(it.hasNext()) {
				psit										=	(PharmacyStockIssueItemTbl)it.next();
				rsht.setEpisodeDetailsTbl(psit.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl());
				if(psit.getPharStockIssueHeaderTbl()!=null){
					rsht.setPharStockIssueHeaderTbl(psit.getPharStockIssueHeaderTbl());
				}
				if(rsht.getPharStockIssueHeaderTbl()!=null){
				}
				if(rsht.getInvoiceNo()!=null && !rsht.getInvoiceNo().equals("")){
				}
			}
			String pdfId = dao.printForPharmacyUnReturnedWithOut(rsht.getInvoiceNo(),genBy,request.getRealPath("/"));
			request.setAttribute("pdfUnReturnedId", pdfId);
			
	}catch(Exception e) {
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("success");	
	}
	public ActionForward searchReturnBillReprint(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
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
		EntityWithPageCount ep	=	dao.searchReturnBill(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//Receipt ID
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Id
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//patient Name
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Net amount
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Return amount
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//generated Date
					if(obj.length>=6 && obj[5]!=null){
						Date createdDate = (Date) obj[5];
						row.add(new JsonPrimitive(sdf.format(createdDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Return Date
					if(obj.length>=7 && obj[6]!=null){
						Date createdDate = (Date) obj[6];
						row.add(new JsonPrimitive(sdf.format(createdDate)));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Return ID
					if(obj.length>=8 && obj[7]!=null){
						row.add(new JsonPrimitive(obj[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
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
	
	
	/* Rahiman iPPharmacyBilling start here */
	@SuppressWarnings("unused")
	public ActionForward setiPPharmacyBilling(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		SimpleDateFormat sd								=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdfPayment						=	new SimpleDateFormat("yyyy");
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PharStockIssueHeaderTbl	head			=	null;
				PatientDetailsTbl pat					=	null;
				EpisodeDetailsTbl ed					=	null;
				PaymentDetailsTbl pdBean				=	new PaymentDetailsTbl();	
				MasterPaymentModeTbl payMode			=	null;
				MasterLocationTbl loc					=	null;
				MasterStoreTbl store					=	null;
				String patientId						=	"";
				String episodeId							=	"";
				String authId								=	"";
				Double authAmount							= 	0.00;
				String EmpCode   =   "";
				Calendar cal 							= 	Calendar.getInstance();
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				
				HttpSession session		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				if(user!=null){
				 EmpCode=user.getEmpDetailsTbl().getEmpCode();
			    }
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					//genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					genBy =	genBy+util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
					
				}
				if(request.getParameter("customerType").equals("retail")) {
					head	=	new PharStockIssueHeaderTbl();
					pat		=	new PatientDetailsTbl();
					ed		=	new EpisodeDetailsTbl();
					patientId						=	request.getParameter("patientId");
					episodeId						=	request.getParameter("episodeId");
					PatientDetailsTbl patId1			=	new PatientDetailsTbl();
					EpisodeDetailsTbl epdId			=	new EpisodeDetailsTbl();
					patId1.setPatientId(patientId);
					epdId.setEpisodeId(episodeId);
					//saving patient details
					pat.setGeneratedTime(cal.getTime());
					pat.setGeneratedDate(resultdate);
					if(request.getParameter("firstName")!=null && !request.getParameter("firstName").equals("")){
						pat.setFirstName(request.getParameter("firstName"));
					}
					if(request.getParameter("gender")!=null && !request.getParameter("gender").equals("")){
						MasterGenderTbl gender	=	new MasterGenderTbl();
						gender.setGenderId(Integer.parseInt(request.getParameter("gender")));
						pat.setMasterGenderTbl(gender);
						
						MasterTitleTbl title	=	new MasterTitleTbl();
						if(request.getParameter("gender").equals("1001")) {
							title.setTitleId(1001);
						} else {
							title.setTitleId(1002);
						}
						pat.setMasterTitleTbl(title);
					}
					
					if(request.getParameter("mobileNo")!=null && !request.getParameter("mobileNo").equals("")){
						pat.setMobile(request.getParameter("mobileNo"));
					}
					if(request.getParameter("emailId")!=null && !request.getParameter("emailId").equals("")){
						pat.setEmail(request.getParameter("emailId"));
					}
					if(request.getParameter("dateOfBirth")!= null && !request.getParameter("dateOfBirth").equals("")) {
						Date converteddate	=	util.convertStringToDateFormat(request.getParameter("dateOfBirth"));
						pat.setDob(converteddate);
					}
					
					String patId 		= 	"";
					if(request.getParameter("existingPatientId")!=null && !request.getParameter("existingPatientId").equals("")){
						synchronized (this) {
							pat.setPatientId(request.getParameter("existingPatientId"));
							patId 		= 	request.getParameter("existingPatientId");
							if(patId.startsWith("XT")){
								pat.setDueFlag((byte)1);
								util.update(pat);
							}
						}
					}else{
						synchronized (this) {
							if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
								patId 			= 	util.getCurrentRunningNumberAndUpdateForRetailPatient(2001,year,user.getMasterServiceEntityTbl().getServiceEntityId());
								
							}
							if(patId!=null && !patId.equals("")){
								pat.setPatientId(patId);
								pat.setDueFlag((byte)1);
								MasterPatientcategoryTbl masterPat = new MasterPatientcategoryTbl();
								masterPat.setPatientCategoryId(1001);
								pat.setMasterPatientcategoryTbl(masterPat);
								dao.save(pat);
								
							}
						}
					}
					
					ed.setEpisodeId(episodeId);
					ed.setGeneratedTime(cal.getTime());
					ed.setGeneratedDate(resultdate);
				
					if(pat!=null){
						head.setPatientDetailsTbl(pat);
						pdBean.setPatientDetailsTbl(pat);
					}
					if(ed!=null){
						head.setEpisodeDetailsTbl(ed);
						pdBean.setEpisodeDetailsTbl(ed);
					}
					head.setPatientClinicalRecordTbl(null);
					head.setGeneratedDate(resultdate);
					head.setGeneratedBy(genBy);
					head.setGeneratedTime(cal.getTime());
					
					if(request.getParameter("rPrescribedBy") != null && !request.getParameter("rPrescribedBy").equals("")) {
						head.setPrescribedBy(request.getParameter("rPrescribedBy"));
					}
					if(request.getParameter("customerType")!=null && !(request.getParameter("customerType").equals(""))){
						head.setCustomerType("ipd");
					}
					if(request.getParameter("totAmount")!=null && !(request.getParameter("totAmount").equals(""))){
						head.setTotalAmount(Double.parseDouble(request.getParameter("totAmount")));
					}
					if(request.getParameter("discAmt")!=null && !(request.getParameter("discAmt").equals(""))){
						head.setDiscountAmount(Double.parseDouble(request.getParameter("discAmt")));
					}else{
						head.setDiscountAmount(0.00);
					}
					if(request.getParameter("disc")!=null && !(request.getParameter("disc").equals(""))){
						head.setDiscountPer(Double.parseDouble(request.getParameter("disc")));
					}else{
						head.setDiscountPer(0.00);
					}
					if(request.getParameter("discAuthorisedBy")!=null && !request.getParameter("discAuthorisedBy").equals("")){
						head.setDiscAuthorisedBy(request.getParameter("discAuthorisedBy"));
					}
					if(request.getParameter("vat")!=null && !(request.getParameter("vat").equals(""))){
						head.setVatAmount(Double.parseDouble(request.getParameter("vat")));
					}else{
						head.setVatAmount(0.00);
					}
					//gst amt
					
					if(request.getParameter("GSTAmt")!=null && !(request.getParameter("GSTAmt").equals(""))){
						head.setGstTotAmt(Double.parseDouble(request.getParameter("GSTAmt")));
					}else{
						head.setVatAmount(0.00);
					}
					if(request.getParameter("netAmt")!=null && !request.getParameter("netAmt").equals("")){
						head.setNetAmt(Double.parseDouble(request.getParameter("netAmt")));
						pdBean.setAmount(Double.parseDouble(request.getParameter("netAmt")));
					}
					if(request.getParameter("recAmt")!=null && !(request.getParameter("recAmt").equals(""))){
						head.setReceivingAmount(Double.parseDouble(request.getParameter("recAmt")));
						pdBean.setTotalAmount(Double.parseDouble(request.getParameter("recAmt")));
					}
					
					if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
						loc	=	new MasterLocationTbl();
						loc.setLocationId(Integer.parseInt(request.getParameter("locationId1")));
						head.setMasterLocationTbl(loc);
					}
					if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
						store	=	new MasterStoreTbl();
						store.setStoreId(Integer.parseInt(request.getParameter("storeId1")));
						head.setMasterStoreTbl(store);
					}
					if(request.getParameter("time")!=null && !request.getParameter("time").equals("")){
						Date startTime=util.convertStringToDateAndTimeFormat(request.getParameter("time"));
						head.setStartTime(startTime);
					}
					
					//if patient is self
					String pharReceiptId		=	null;
					String receiptId 			= 	null;
					pdBean.setPaymentType("OPCS");
			 		boolean saveFlag			=	true;
					String stockIssueId 		= 	null;
			 		
		 			if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
		 				receiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2623,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					}
					if(receiptId!=null && !receiptId.equals("")){
						pdBean.setReceiptId(receiptId);
					}
						
					if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
						pharReceiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2296,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					}
					if(pharReceiptId!=null && !pharReceiptId.equals("")){
						pdBean.setInvoiceNo(pharReceiptId);
					}
			 		
					if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
						stockIssueId 			= 	util.getCurrentRunningNumberAndUpdateWithYear(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						if(stockIssueId!=null && !stockIssueId.equals("")){
							head.setStockIssueId(stockIssueId);
							head.setCancelFlag("0");
								head.setGstFlag("1");
						}
					}

					String invoiceRefNo	=	receiptId+"DR";
					String paymentRefNo	=	receiptId+"DZ";
					String ipAddress	=	util.getClientIpAddress(request);
					String matRefNo		=	receiptId+"SR";
					
					ArrayList listDZ							=	new ArrayList();
					if(saveFlag){
						PharmacyStockIssueItemTbl item=null;
						EpisodeServiceRenderedTbl ep = null;
						RefundServiceDetailsTbl rsd =null;
						ArrayList list							=	new ArrayList();
						DrugsVo bean							=	null; 
						MsMatServiceHeaderSpTbl matSp			=	null;
						MasterGstTaxTbl cgst					= 	null;
						MasterGstTaxTbl sgst					= 	null;
						MasterGstTaxTbl igst					=   null;
						ArrayList	itemList					=	new ArrayList();
						ArrayList	itemList1					=	new ArrayList();
						if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
							int length	=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
							Double totDisc	=	0.0;
							int temp = 1;
							for(int i =1;i<=length;i++){
								bean=new DrugsVo();
								item=new PharmacyStockIssueItemTbl();
								rsd = new RefundServiceDetailsTbl();
								ep				=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderedId")), 0);
								if(ep == null){
									ep=new EpisodeServiceRenderedTbl();
								}							
								
								if(request.getParameter("pharmacyCheck"+i)!=null && !request.getParameter("pharmacyCheck"+i).equals("") && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
									item.setLineItemNo(temp++);
									if(head!=null){
										item.setPharStockIssueHeaderTbl(head);
									}
									if(request.getParameter("scheduled"+i)!=null && !request.getParameter("scheduled"+i).equals("")){
										item.setScheduled(request.getParameter("scheduled"+i));
									}
									if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
										item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
										ep.setServicePrice(Double.parseDouble(request.getParameter("mrp"+i)));										
									}
									if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
										item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
									} 
									if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
										item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										bean.setItemAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
									}
									if(request.getParameter("movementType"+i)!=null && !request.getParameter("movementType"+i).equals("")){
										bean.setMovementType(request.getParameter("movementType"+i));
									}
									if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
										bean.setStorageLoc(request.getParameter("storeId1"));
									}
									if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
										bean.setPlant(request.getParameter("locationId1"));
									}
									
									if(request.getParameter("materialId"+i)!=null && !request.getParameter("materialId"+i).equals("")){
										matSp=new MsMatServiceHeaderSpTbl();
										matSp.setMaterialServiceSpId(request.getParameter("materialId"+i));
										item.setMsMatServiceHeaderSpTbl(matSp);
										bean.setMaterialNo(request.getParameter("materialId"+i));
										ep.setMsMatServiceHeaderSpTbl(matSp);
									}
									if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
										ep.setServiceAlias(request.getParameter("materialDesc"+i));
									}
									if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
										bean.setBatchNo(request.getParameter("batchNo"+i));
										item.setBatchNo(request.getParameter("batchNo"+i));
									}
									if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
										bean.setExpDate(request.getParameter("expDate"+i));
										item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
									}
									
									if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
										bean.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										item.setReqQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										ep.setQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										ep.setConfirmedQty(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
										item.setRemainingQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
									}
								item.setReturnQuantity(0);
									if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
										bean.setUom(request.getParameter("UOM"+i));
										item.setUomCode(request.getParameter("UOM"+i));
									}
									if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
										bean.setVatPer(request.getParameter("vat"+i));
										item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
									}
									if(request.getParameter("vatAmt"+i)!=null && !request.getParameter("vatAmt"+i).equals("")){
										bean.setVatAmt(request.getParameter("vatAmt"+i));
										item.setVatAmt(Double.parseDouble(request.getParameter("vatAmt"+i)));
									}else{
										bean.setVatAmt("0");
									}
									if(request.getParameter("discountPer"+i)!=null && !request.getParameter("discountPer"+i).equals("")){
										bean.setDiscPer(request.getParameter("discountPer"+i));
										item.setDiscPer(Double.parseDouble(request.getParameter("discountPer"+i)));
									}
									if(request.getParameter("discAmnt"+i)!=null && !request.getParameter("discAmnt"+i).equals("")){
										bean.setDiscAmt(request.getParameter("discAmnt"+i));
										item.setDiscAmt(Double.parseDouble(request.getParameter("discAmnt"+i)));
										Double disc=Double.parseDouble(request.getParameter("discAmnt"+i));
										totDisc	=	totDisc + disc;
									}else{
										item.setDiscAmt(0.00);
									}
									//cgstAmt
									if(request.getParameter("cgstAmt"+i)!=null && !request.getParameter("cgstAmt"+i).equals("")){
										bean.setCgstAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
										item.setCgstItemAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
										//Double d=Double.parseDouble(request.getParameter("cgstAmt"+i));
										//totDisc	=	totDisc + disc;
									}else{
										item.setCgstItemAmt(0.00);
									}
									
									//sgstitemAmt
									if(request.getParameter("sgstAmt"+i)!=null && !request.getParameter("sgstAmt"+i).equals("")){
										bean.setSgstAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
										item.setSgstItemAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
									}else{
										item.setSgstItemAmt(0.00);
									}
									//igst item Amt
									if(request.getParameter("igstAmt"+i)!=null && !request.getParameter("igstAmt"+i).equals("")){
										bean.setIgstAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
										item.setIgstItemAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
									}else{
										item.setIgstItemAmt(0.00);
									}
									//cgstId
									if(request.getParameter("cgstId"+i)!=null && !request.getParameter("cgstId"+i).equals("")){
										cgst	=	new MasterGstTaxTbl();
										cgst.setGstTaxId(Integer.parseInt(request.getParameter("cgstId"+i)));
										item.setCgstTaxId(cgst);
										bean.setCgstId(Integer.parseInt(request.getParameter("cgstId"+i)));
									}
									//sgstId
									if(request.getParameter("sgstId"+i)!=null && !request.getParameter("sgstId"+i).equals("")){
										sgst	=	new MasterGstTaxTbl();
										sgst.setGstTaxId(Integer.parseInt(request.getParameter("sgstId"+i)));
										item.setSgstTaxId(sgst);
										bean.setSgstId(Integer.parseInt(request.getParameter("sgstId"+i)));
									}
									//igstId
									if(request.getParameter("igstId"+i)!=null && !request.getParameter("igstId"+i).equals("")){
										igst	=	new MasterGstTaxTbl();
										igst.setGstTaxId(Integer.parseInt(request.getParameter("igstId"+i)));
										item.setIgstTaxId(igst);
										bean.setIgstId(Integer.parseInt(request.getParameter("igstId"+i)));
									}
									Double rate=0.0;
									if(request.getParameter("rate"+i)!=null && !request.getParameter("rate"+i).equals("")){
									rate	=	Double.parseDouble(request.getParameter("rate"+i));
									item.setRateWiseAmt(rate);
									}else{
										item.setRateWiseAmt(0.0);
									}
									
									if(head!=null && head.getPatientDetailsTbl()!=null && head.getPatientDetailsTbl().getPatientId()!=null && !head.getPatientDetailsTbl().getPatientId().equals("")){
										bean.setPatientId(head.getPatientDetailsTbl().getPatientId());
									}
									if(head.getGeneratedDate()!=null && !head.getGeneratedDate().equals("")){
										bean.setGeneratedDate(head.getGeneratedDate());
									}
									if(user!=null && user.getMasterServiceEntityTbl()!=null && user.getMasterServiceEntityTbl().getServiceEntityCode()!=null && !user.getMasterServiceEntityTbl().getServiceEntityCode().equals("")){
										bean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
									}
									if(bean.getMaterialNo()!=null && !bean.getMaterialNo().equals("")){
										String pcenter			=	dao.getProfitCenter(bean.getMaterialNo());
										if(pcenter!=null && !pcenter.equals("")){
											bean.setProfitCenter(pcenter);
										}
										String matDesc		=	dao.getMaterialDesc(bean.getMaterialNo());
										if(matDesc!=null && !matDesc.equals("")){
											bean.setMaterialDesc(matDesc);
										}
									}
									bean.setGeneratedBy(genBy);
									bean.setEpisodeId(episodeId);
									bean.setStockReductionRefNo(matRefNo);
									item.setTotalReturnFlag((byte) Integer.parseInt("0"));
									item.setReturnFlag((byte) Integer.parseInt("0"));
									//Rahiman start here 
									boolean esrtFlag = false;
									pat.setPatientId(patId);
									ep.setPatientDetailsTbl(pat);
									epdId.setEpisodeId(episodeId);
									ep.setEpisodeDetailsTbl(epdId);
									ep.setServiceAvail((byte) Integer.parseInt("1"));
									ep.setPriority((byte) Integer.parseInt("0"));
									
									ep.setDiscountFlag((byte) Integer.parseInt("0"));
									ep.setDeleteFlag((byte) Integer.parseInt("1"));
									ep.setBomId(0);
									
									ep.setPaymentFlag((byte) Integer.parseInt("0"));
									ep.setPharmacyConfirmQuantity(0);
									ep.setMarStartTime(resultdate);
									if(request.getParameter("genericName"+i)!=null && !request.getParameter("genericName"+i).equals("")){
										ep.setServiceAlias(request.getParameter("genericName"+i));										
									}
									
									ep.setStatus("IP Pharmacy");
									ep.setRefundFlag((byte) Integer.parseInt("0"));
									ep.setStillBirth("0");
									
									long grorpId=166;
									MasterMaterialGroupSpTbl grID=new MasterMaterialGroupSpTbl();
									grID.setMaterialGroupSpId(grorpId);
									ep.setMasterMaterialGroupSpTbl(grID);
									
									ep.setCaptureFrom("IP Pharmacy Billing");
									ep.setGeneratedTime(resultdate);
									ep.setGeneratedDate(resultdate);
									ep.setGeneratedBy(genBy);
									ep.setLabSampleTbls(null);
									ep.setRefundServiceDetailsTbls(new HashSet<>());
									ep.setPatientPaymentApportionmentTbls(new HashSet<>());
									ep.setRadiologyPatientAcknowledgementTbls(new HashSet<>());
									ep.setPaymentServiceDetailsTbls(new HashSet<>());
									//ep.setLabSampleTbls(new HashSet<>());
								
									esrtFlag	=	util.save(ep);
									if(esrtFlag == true){
										if(ep!=null && ep.getServiceRenderedId()!=null){
											ep.setServiceRenderedId(ep.getServiceRenderedId());
											item.setEpisodeServiceRenderedTbl(ep);
									
										}
									
									}
									//save code end here
									list.add(bean);// sending for drugs reduction
									listDZ.add(bean);//for sending to the dz
									itemList.add(item);
								// added for drugs.....


									}
								
							}
							if(list.size()>0){
								
								int payModeTblLength	=	0;
								ArrayList payModeList	=	new ArrayList();
								ArrayList payModeAmtList=	new ArrayList();
								String  approvalNo	=	"";
								Long    tidNo		=	0l;
								if(request.getParameter("multiPaymentTblLength")!=null && !request.getParameter("multiPaymentTblLength").equals("")){
									payModeTblLength			=	Integer.parseInt(request.getParameter("multiPaymentTblLength"));
								}
								if(payModeTblLength >= 2){
									for(int i=2; i<=payModeTblLength;i++){
										PaymentInvoiceVO	paymentVO2				=	new PaymentInvoiceVO();
										MultiModePaymentDetailsTbl multiModePay		=	new MultiModePaymentDetailsTbl();
										payMode										=	new  MasterPaymentModeTbl();
										Double amt									=	0.0;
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
											}
											else{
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
										payModeList.add(multiModePay);
										payModeAmtList.add(paymentVO2);
									}
								}
								
								head.setInvoiceRefNo(invoiceRefNo);
								head.setPaymentRefNo(paymentRefNo);
								head.setIpAddress(ipAddress);
								head.setStockReductionRefNo(matRefNo);
								
								pdBean.setGeneratedBy(genBy);
								pdBean.setGeneratedTime(resultdate);
								pdBean.setGeneratedDate(resultdate);
								
								boolean	stockHead		=	util.save(head);
								boolean stockItemFlag	=	false;
								boolean payItemFlag		=	false;
								boolean multiModeFlag	=	false;
								boolean allSaveFlag		=	false;
								boolean authSaveFlag=false;
								if(stockHead){
									Iterator it		=	itemList.iterator();
									PharmacyStockIssueItemTbl	itemBean		=	new PharmacyStockIssueItemTbl();
									while(it.hasNext()){
										itemBean		=	(PharmacyStockIssueItemTbl)it.next();
										stockItemFlag	=	util.save(itemBean);
									}
									
									if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
									}
								
									if(stockItemFlag){
										if(request.getParameter("bal")!= null && !request.getParameter("bal").equals("")){
											 authAmount							= 	Double.parseDouble(request.getParameter("bal"));
										}
										AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
										if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("") && authAmount>0 && Double.parseDouble(request.getParameter("netAmt"))!=Double.parseDouble(request.getParameter("recAmt"))){
												authId		=	pdao.insertIntoDb1(user);
												Long empId =util.getEmployeeId(request.getParameter("authenticatedBy"));
												String authBy = util.getEmpNameFromEmpId(empId);
											if(authId!=null && !authId.equals("")){
														authHeader.setAuthorizeHeaderId(authId);
														authHeader.setPatientDetailsTbl(pat);
														authHeader.setEpisodeDetailsTbl(ed);
														//authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
														authHeader.setAuthorizeBy(request.getParameter("authenticatedBy")+"-"+authBy);
														authHeader.setAuthorizeDate(resultdate);
														authHeader.setAuthorizeTime(cal.getTime());
														authHeader.setAuthorizeAmount(authAmount);
														if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
															authHeader.setOrderId(request.getParameter("orderId"));
														}
														util.update(authHeader);
														AuthorizeDetailsTbl authDet = new AuthorizeDetailsTbl();
														authDet.setAuthorizeHeaderTbl(authHeader);
														authDet.setAmount(authAmount);
														authSaveFlag	=	util.save(authDet);
														pdBean.setAuthorizeHeaderTbl(authHeader);
														head.setAuthorizeHeaderTbl(authHeader);
														util.update(head);
													}
										}
										if(Double.parseDouble(request.getParameter("recAmt"))>0){
											payItemFlag	=	util.save(pdBean);
											if(payItemFlag){
												head.setPaymentDetailsTbl(pdBean);
												stockHead	=	util.update(head);
												Iterator modeIt		=	payModeList.iterator();
												MultiModePaymentDetailsTbl	multiBean		=	null;
												while(modeIt.hasNext()){
													multiBean		=	(MultiModePaymentDetailsTbl)modeIt.next();
													multiBean.setPaymentDetailsTbl(pdBean);
													multiModeFlag	=	util.save(multiBean);
												}
												if(multiModeFlag && stockHead || authSaveFlag){
													allSaveFlag		=	true;
													
													request.setAttribute("status","Drugs Issued Successfully");
													request.setAttribute("buttonText", new String("bill"));
													request.setAttribute("printPatientId",pat.getPatientId());
													request.setAttribute("printStockId",stockIssueId);
													System.out.println(receiptId+"ReciptId and Auth Id"+authId);
													String pdfId = dao.printForPharmacyStockIssue(receiptId, genBy, request.getRealPath("/"),authId,EmpCode);
													request.setAttribute("pharmacyStockIssueId", pdfId);
												}else{//if multimode not saved and stock head is not updated
													request.setAttribute("status","Fail To Save Data");
												}
											}else{//if payment item not saved
												request.setAttribute("status","Fail To Save Data");
											}
										}else{//if payment header not saved
												System.out.println(receiptId+"ReceiptId and Auth Id"+authId);
												String pdfId = dao.printForPharmacyStockIssue(receiptId, genBy, request.getRealPath("/"),authId,EmpCode);
												request.setAttribute("pharmacyStockIssueId", pdfId);
										}
									}else{//if item table is not save
										request.setAttribute("status","Fail To Save Data");
									}
								}else{//If header is not saved
									request.setAttribute("status","Fail To Save Data");
								}
								
								if(allSaveFlag){
									String invBatchNo = dao.saveDrugsReduction(list);
									if(invBatchNo!=null && !invBatchNo.equals("")){
										head.setStockReductionNo(invBatchNo);
									}
									
									String InvNumber		=	null;
									String InvoiceNumber	=	null;
									String concatNo[]		=	null;
									String billNo			=	null;
									String clearanceNo		=	null;
									
									if(payModeAmtList.size()>0){
										if(InvoiceNumber!=null && !InvoiceNumber.equals("") && !InvoiceNumber.equals("$") && !InvoiceNumber.equals("$&")){
											concatNo		=	InvoiceNumber.split("&");
											if(concatNo.length > 0 && concatNo[0]!=null && !concatNo[0].equals("")){
												billNo			=	sdfPayment.format(resultdate)+"_"+concatNo[0];
											}
											if(concatNo.length > 1 && concatNo[1]!=null && !concatNo[1].equals("") ){
												clearanceNo		=	sdfPayment.format(resultdate)+"_"+concatNo[1];
											}
											if(billNo!=null && !billNo.equals("") && (clearanceNo==null || clearanceNo.equals(""))){
												patientId	=	"";
												if(patId.contains("CH") || patId.contains("XT")){
													patientId	=	"00"+patId.substring(2);
								        		}else{
								        			patientId	=	patId.substring(3);
								        		}
												String invoiceStr	= sdfPayment.format(resultdate)+"_"+InvNumber +"@"+ billNo;
											}
										}
										payModeAmtList.clear();
									}
									
									pdBean.setBillSpNo(billNo);
									pdBean.setReceiptNo(billNo);
									pdBean.setClearanceSpNo(clearanceNo);
									head.setPaymentNo(billNo);
									head.setClearanceNo(clearanceNo);
									util.update(head);
									util.update(pdBean);
								}else{
									if((authSaveFlag && Double.parseDouble(request.getParameter("recAmt"))<=0) || (request.getParameter("disc")!=null && request.getParameter("disc").equalsIgnoreCase("100.00"))){
										String invBatchNo = dao.saveDrugsReduction(list);
										if(invBatchNo!=null && !invBatchNo.equals("")){
											head.setStockReductionNo(invBatchNo);
											util.update(head);
										}
									}
								}
								list.clear();// sending for drugs reduction
								listDZ.clear();//for sending to the dz
								itemList.clear();	
								itemList1.clear();
							}
						}
					}
				}

			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	
	
	//added by varshini for out patient pharmacy
	public ActionForward savePharmacyStockIssueForOutPatient(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat sd								=	new SimpleDateFormat("dd/MM/yyyy");
	
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PatientPrescribeDrugsTbl patPrescBean	=	null;
				EpisodeServiceRenderedTbl  epsrv        =   null;
				PharStockIssueHeaderTbl	head			=	null;
				PatientPaymentHeaderTbl phBean			= 	null;
				PatientDetailsTbl pat					=	null;
				EpisodeDetailsTbl ed					=	null;
				PaymentDetailsTbl pdBean				=	new PaymentDetailsTbl();
				MasterPaymentModeTbl payMode			=	null;
				MasterLocationTbl loc					=	null;
				MasterStoreTbl store					=	null;
				String locationId 						=	null;	
				String storeId 	  						=	null;
				String patientId						=	"";
				String payerName 						= 	"";
				String episodeId							=	"";
				Double totAmt							= 	0.00;
				Double discAmount					    = 	0.00;
				Double gstAmount						= 	0.00;
				String patientname						=	request.getParameter("patientName");	
				pdBean.setPatientName(patientname);
				String prescribedBy         			= 	request.getParameter("prescribedBy");
				pdBean.setGeneratedBy(prescribedBy);
				
				
				Calendar cal 							= 	Calendar.getInstance();
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				String authId								=	"";
				Double authAmount							= 	0.00;
				String EmpCode                              =   "";
				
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
				if(user!=null){
			   	EmpCode=user.getEmpDetailsTbl().getEmpCode();
			    }
				if(request.getParameter("customerType").equals("opd")) {
					head						=	new PharStockIssueHeaderTbl();
					phBean 						= 	new PatientPaymentHeaderTbl(); 
					ed							=	new EpisodeDetailsTbl();
					patPrescBean 				=	new PatientPrescribeDrugsTbl();
					epsrv 						=   new EpisodeServiceRenderedTbl();
						patientId						=	request.getParameter("patientId");
						episodeId						=	request.getParameter("episodeId");
						PatientDetailsTbl patId			=	new PatientDetailsTbl();
						EpisodeDetailsTbl epdId			=	new EpisodeDetailsTbl();
						patId.setPatientId(patientId);
						epdId.setEpisodeId(episodeId);
						
					if(request.getParameter("pName")!=null && !request.getParameter("pName").equals("")){
						payerName = request.getParameter("pName");
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						pat	=	 (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", request.getParameter("patientId"), 0, 0l);
						head.setPatientDetailsTbl(pat);
						phBean.setPatientDetailsTbl(pat);
						pdBean.setPatientDetailsTbl(pat);
						patientId	=	request.getParameter("patientId");
					}
					if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
						ed	=	 (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", request.getParameter("episodeId"), 0, 0l);
						head.setEpisodeDetailsTbl(ed);
						phBean.setEpisodeDetailsTbl(ed);
						pdBean.setEpisodeDetailsTbl(ed);
					}
					if(request.getParameter("customerType")!=null && !request.getParameter("customerType").equals("")){
						head.setCustomerType(request.getParameter("customerType"));
					}
					
					if(request.getParameter("prescribedBy")!=null && !request.getParameter("prescribedBy").equals("")){
						head.setPrescribedBy(request.getParameter("prescribedBy"));
						
					}
			//		head.setInvoiceLinked("false");
					if(request.getParameter("doctorId")!=null && !request.getParameter("doctorId").equals("")){
						EmpDetailsTbl empDetailsTbl             =   new EmpDetailsTbl();
						empDetailsTbl.setEmployeeId(Long.parseLong(request.getParameter("doctorId")));
					  head.setEmpDetailsTbl(empDetailsTbl);
					}
					if(request.getParameter("totAmount")!=null && !(request.getParameter("totAmount").equals(""))){
						head.setTotalAmount(Double.parseDouble(request.getParameter("totAmount")));
					}
					if(request.getParameter("discAmt")!=null && !(request.getParameter("discAmt").equals(""))){
						head.setDiscountAmount(Double.parseDouble(request.getParameter("discAmt")));
					}
					if(request.getParameter("disc")!=null && !(request.getParameter("disc").equals(""))){
						head.setDiscountPer(Double.parseDouble(request.getParameter("disc")));
					}
					if(request.getParameter("discAuthorisedBy")!=null && !request.getParameter("discAuthorisedBy").equals("")){
						head.setDiscAuthorisedBy(request.getParameter("discAuthorisedBy"));
					}
					if(request.getParameter("vat")!=null && !(request.getParameter("vat").equals(""))){
						head.setVatAmount(Double.parseDouble(request.getParameter("vat")));
					}
					if(request.getParameter("netAmt")!=null && !request.getParameter("netAmt").equals("")){
						head.setNetAmt(Double.parseDouble(request.getParameter("netAmt")));
						pdBean.setTotalAmount(Double.parseDouble(request.getParameter("netAmt")));
						phBean.setTotalBillAmount(Double.parseDouble(request.getParameter("netAmt")));
					}
					if(request.getParameter("recAmt")!=null && !(request.getParameter("recAmt").equals(""))){
						head.setReceivingAmount(Double.parseDouble(request.getParameter("recAmt")));
						phBean.setAmountReceived(Double.parseDouble(request.getParameter("recAmt")));
					}
					//for credit
					if(!payerName.equals("CASH")){
						phBean.setTotalPayerAmount(Double.parseDouble(request.getParameter("recAmt")));
						phBean.setTotalPatientAmount(0.00);
					}
					head.setGeneratedDate(resultdate);
					head.setGeneratedBy(genBy);
					head.setGeneratedTime(cal.getTime());
					if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
						locationId =	util.getIDFromDesc("locationId", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
						if(locationId!=null && !locationId.equals("")){
							loc	=	new MasterLocationTbl();
							loc.setLocationId(Integer.parseInt(locationId));
							head.setMasterLocationTbl(loc);
						}
					}else{
						head.setMasterLocationTbl(user.getMasterLocationTbl());
					}
					if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
						storeId 	  =	util.getIDFromDesc("storeId", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
						if(storeId!=null && !storeId.equals("")){
							store	=	new MasterStoreTbl();
							store.setStoreId(Integer.parseInt(storeId));
							head.setMasterStoreTbl(store);
						}
					}else{
						head.setMasterStoreTbl(user.getMasterStoreTbl());
					}
					phBean.setGeneratedDate(resultdate);
					phBean.setGenerateTime(cal.getTime());
					phBean.setGeneratedBy(genBy);
					
					if(request.getParameter("time")!=null && !request.getParameter("time").equals("")){
						Date startTime=util.convertStringToDateAndTimeFormat(request.getParameter("time"));
						head.setStartTime(startTime);
					}
					//if patient is self
					String receiptId 			= 	null;
					String pharReceiptId		=	null;
						if(!payerName.equals("CASH")){
							pdBean.setPaymentType("PHCR");
						}else if(payerName.equals("CASH")){
							pdBean.setPaymentType("PHCS");
						}
						
						if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
							 if(payerName.equals("CASH")){ //for cash
								 receiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2440,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							 }else{ //for credit
								 receiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2441,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
							 }
						}
						
						if(receiptId!=null && !receiptId.equals("")){
							head.setReceiptId(receiptId);
							phBean.setBillNo(receiptId);
							pdBean.setReceiptId(receiptId);
							pdBean.setPatientPaymentHeaderTbl(phBean);
						}
						if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
							pharReceiptId		=	util.getCurrentRunningNumberAndUpdateWithYear(2295,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						}
						if(pharReceiptId!=null && !pharReceiptId.equals("")){
							pdBean.setInvoiceNo(pharReceiptId);
						}
				 		
					String invoiceRefNo	=	receiptId+"DR";
					String paymentRefNo	=	receiptId+"DZ";
					String ipAddress	=	util.getClientIpAddress(request);
					String matRefNo		=	receiptId+"SR";
					
					boolean saveFlag			=	true;
					String stockIssueId 		= 	null;
					
					if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
						stockIssueId 			= 	util.getCurrentRunningNumberAndUpdateWithYear(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
					}
					if(stockIssueId!=null && !stockIssueId.equals("")){
						head.setStockIssueId(stockIssueId);
						head.setCancelFlag("0");
					}
					
					ArrayList	itemList	=	null;
					ArrayList	drugsList	=	null;
					if(saveFlag){
						String orderId	=	"";
						if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
							orderId		=	request.getParameter("orderId");
						}
						PharmacyStockIssueItemTbl item=null;
						ArrayList list							=	new ArrayList();
						DrugsVo bean							=	null; 
						if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
							int length		=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
							itemList		=	new ArrayList();
							drugsList		=	new ArrayList();
							int temp 		= 	1;
							for(int i =1;i<=length;i++){
								MsMatServiceHeaderSpTbl matSp			=	null;
								MsMatServiceHeaderSpTbl	ChangMatSpTbl	=	null;
								bean=new DrugsVo();
								item=new PharmacyStockIssueItemTbl();
								
								item.setPharStockIssueHeaderTbl(head);

								if(request.getParameter("pharmacyCheck"+i)!=null && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
									if(request.getParameter("issueQty"+i)!=null){
										item.setLineItemNo(temp++);
										if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
											if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
												matSp	=	new MsMatServiceHeaderSpTbl();//original Drug Ordered
												matSp.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
												ChangMatSpTbl	=	new MsMatServiceHeaderSpTbl();
												ChangMatSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
												item.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
												bean.setProfitCenter(dao.getProfitCenter(ChangMatSpTbl.getMaterialServiceSpId()));
												bean.setMaterialNo(ChangMatSpTbl.getMaterialServiceSpId());
											}else{
												matSp	=	new MsMatServiceHeaderSpTbl();//original Drug Ordered
												matSp.setMaterialServiceSpId(request.getParameter("drugsId"+i));
												item.setMsMatServiceHeaderSpTbl(matSp);
												bean.setProfitCenter(dao.getProfitCenter(matSp.getMaterialServiceSpId()));
												bean.setMaterialNo(matSp.getMaterialServiceSpId());
											}
											bean.setMaterialDesc(request.getParameter("drugName"+i));
										}
										patPrescBean	=	(PatientPrescribeDrugsTbl)util.getObjectWithTwoConditions("PatientPrescribeDrugsTbl", "orderId", orderId, "msMatServiceHeaderSpTbl.materialServiceSpId", matSp.getMaterialServiceSpId());
										epsrv			=	(EpisodeServiceRenderedTbl)util.getObjectWithTwoConditions("EpisodeServiceRenderedTbl", "orderId", orderId, "msMatServiceHeaderSpTbl.materialServiceSpId", matSp.getMaterialServiceSpId());
										
										if(ChangMatSpTbl!=null){
											if(patPrescBean!=null) {
												patPrescBean.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(ChangMatSpTbl);
												if(request.getParameter("reasonForChange"+i)!=null && !request.getParameter("reasonForChange"+i).equals("")){
													patPrescBean.setReasonForChange(request.getParameter("reasonForChange"+i));
												}
											}
											if(epsrv!=null) {
												epsrv.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(ChangMatSpTbl);
												if(request.getParameter("reasonForChange"+i)!=null && !request.getParameter("reasonForChange"+i).equals("")){
													epsrv.setReasonForChange(request.getParameter("reasonForChange"+i));
												}
											}
											
											
										}
										if(patPrescBean!=null){  // added by Anil kumar for Delete conditions....
										patPrescBean.setPaymentFlag((byte)1);
										util.update(patPrescBean);
										item.setPatientPrescribeDrugsTbl(patPrescBean);
										}
										if(epsrv!=null){  // added by Anil kumar for Delete conditions....
											epsrv.setPaymentFlag((byte)1);
											util.update(epsrv);
											item.setEpisodeServiceRenderedTbl(epsrv);
											}
										if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
											bean.setBatchNo(request.getParameter("batchNo"+i));
											item.setBatchNo(request.getParameter("batchNo"+i));
										}
										if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
											item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
										}
										if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
											item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
										}
										if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
											bean.setExpDate(request.getParameter("expDate"+i));
											item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
										}
										if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											if(patPrescBean!=null) {
												patPrescBean.setQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											}
											if(epsrv!=null) {
												epsrv.setQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
											}
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											bean.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											
											if(request.getParameter("balQty"+i)!=null && !request.getParameter("balQty"+i).equals("")){
												Integer quantOrd	=	Integer.parseInt(request.getParameter("drugQty"+i))-Integer.parseInt(request.getParameter("balQty"+i));
												if(patPrescBean!=null) {
													patPrescBean.setChangeQuantity(quantOrd);
												}
												if(epsrv!=null) {
													epsrv.setChangeQuantity(quantOrd.toString());//added for partial consumable by varshini
													epsrv.setConfirmedQty(quantOrd);
												}
											}
											
										}
										if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
											item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
											bean.setItemAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										}
										if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
											item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
										}
										
										if(request.getParameter("vatAmt"+i)!=null && !request.getParameter("vatAmt"+i).equals("")){
											item.setVatAmt(Double.parseDouble(request.getParameter("vatAmt"+i)));
											bean.setVatAmt(request.getParameter("vatAmt"+i));
										}else{
											bean.setVatAmt("0");
										}
										
										if(request.getParameter("scheduled"+i)!=null && !request.getParameter("scheduled"+i).equals("")){
											item.setScheduled(request.getParameter("scheduled"+i));
										}
										if(request.getParameter("discountPer"+i)!=null && !request.getParameter("discountPer"+i).equals("")){
											item.setDiscPer(Double.parseDouble(request.getParameter("discountPer"+i)));
										}
										if(request.getParameter("discAmnt"+i)!=null && !request.getParameter("discAmnt"+i).equals("")){
											item.setDiscAmt(Double.parseDouble(request.getParameter("discAmnt"+i)));
											bean.setDiscAmt(request.getParameter("discAmnt"+i));
										}else{
											bean.setDiscAmt("0");
											item.setDiscAmt(0.0);
										}
										drugsList.add(patPrescBean);
										drugsList.add(epsrv);
										if(request.getParameter("movementType"+i)!=null && !request.getParameter("movementType"+i).equals("")){
											bean.setMovementType(request.getParameter("movementType"+i));
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											bean.setStorageLoc(request.getParameter("storeId1"));
										}
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											bean.setPlant(request.getParameter("locationId1"));
										}
										String costCenter	=	util.getCostCenter().trim();
										bean.setCostCenter(costCenter);
										
										
										if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
											locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
											item.setLocationId(locationId);
										}
										if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
											storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
											item.setStoreId(storeId);
										}
										if(storeId!=null && !storeId.equals("")){
											store	=	new MasterStoreTbl();
											store.setStoreId(Integer.parseInt(storeId));
										}
										if(locationId!=null && !locationId.equals("")){
											loc	=	new MasterLocationTbl();
											loc.setLocationId(Integer.parseInt(locationId));
										}
										bean.setPatientId(pat.getPatientId());
										bean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
										bean.setGeneratedDate(resultdate);
										bean.setGeneratedBy(genBy);
										bean.setEpisodeId(ed.getEpisodeId());
										bean.setStockReductionRefNo(matRefNo);
										list.add(bean);
										itemList.add(item);
									}
									
								}//end of pharmacy check
							}//end of for loop
							
							
							int payModeTblLength	=	0;
							ArrayList payModeList	=	new ArrayList();
							ArrayList payModeAmtList=	new ArrayList();
							
							if(list!=null && list.size()>0){
								String  approvalNo	=	"";
								Long    tidNo		=	0l;
								if(request.getParameter("multiPaymentTblLength")!=null && !request.getParameter("multiPaymentTblLength").equals("")){
									payModeTblLength			=	Integer.parseInt(request.getParameter("multiPaymentTblLength"));
								}
								if(payModeTblLength >= 2){
									for(int i=2; i<=payModeTblLength;i++){
										PaymentInvoiceVO	paymentVO2				=	new PaymentInvoiceVO();
										MultiModePaymentDetailsTbl multiModePay		=	new MultiModePaymentDetailsTbl();
										payMode										=	new  MasterPaymentModeTbl();
										Double amt									=	0.0;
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
											}
											else{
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
										payModeList.add(multiModePay);
										payModeAmtList.add(paymentVO2);
									}
								}
								
								head.setInvoiceRefNo(invoiceRefNo);
								head.setPaymentRefNo(paymentRefNo);
								head.setIpAddress(ipAddress);
								head.setStockReductionRefNo(matRefNo);
								
								pdBean.setGeneratedBy(genBy);
								pdBean.setGeneratedTime(resultdate);
								pdBean.setGeneratedDate(resultdate);
								
								boolean	stockHead	=	util.save(head);
								boolean authSaveFlag=false;
								if(stockHead){
									boolean	itemFlg	=	false;
									Iterator it		=	itemList.iterator();
									while(it.hasNext()){
										PharmacyStockIssueItemTbl	itemBean	=	(PharmacyStockIssueItemTbl)it.next();
										itemFlg		=	util.save(itemBean);
									}
									if(itemFlg){
										Iterator dit	=	drugsList.iterator();
										while(dit.hasNext()){
										
											Object next = dit.next();
											
											if(next instanceof PatientPrescribeDrugsTbl) {
												PatientPrescribeDrugsTbl presBean	=	(PatientPrescribeDrugsTbl)next;
												util.update(presBean);
											}
											if(next instanceof EpisodeServiceRenderedTbl) {
												EpisodeServiceRenderedTbl episerBean	=	(EpisodeServiceRenderedTbl)next;
												util.update(episerBean);
											}
											
										}
										if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
											phBean.setOrderId(request.getParameter("orderId"));
										}
										boolean phFlag	=	util.save(phBean);
										boolean pdFlag	=	false;
										boolean headUpdateFlag	=	false;
										boolean multimodeFlag	=	false;
										
										if(request.getParameter("bal")!= null && !request.getParameter("bal").equals("")){
											 authAmount							= 	Double.parseDouble(request.getParameter("bal"));
										}
										//added by varshini for 100% discount
									 	if(request.getParameter("totAmount")!=null && !(request.getParameter("totAmount").equals(""))){
											totAmt = Double.parseDouble(request.getParameter("totAmount"));
										}if(request.getParameter("discAmt")!=null && !(request.getParameter("discAmt").equals(""))){
											discAmount	= Double.parseDouble(request.getParameter("discAmt"));
										}if(request.getParameter("GSTAmt")!=null && !(request.getParameter("GSTAmt").equals(""))){
											gstAmount = Double.parseDouble(request.getParameter("GSTAmt"));
										}
										AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
										if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("") &&
												((authAmount>0 && Double.parseDouble(request.getParameter("netAmt"))!=Double.parseDouble(request.getParameter("recAmt")))
												||((totAmt+gstAmount)==discAmount)) ){
										authId		=	pdao.insertIntoDb1(user);
										if(authId!=null && !authId.equals("")){
											authHeader.setAuthorizeHeaderId(authId);
											authHeader.setPatientPaymentHeaderTbl(phBean);
											authHeader.setPatientDetailsTbl(pat);
											authHeader.setEpisodeDetailsTbl(ed);
											authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
											authHeader.setAuthorizeDate(resultdate);
											authHeader.setAuthorizeTime(cal.getTime());
											authHeader.setAuthorizeAmount(authAmount);
											if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
												authHeader.setOrderId(request.getParameter("orderId"));
											}
											util.update(authHeader);
											AuthorizeDetailsTbl authDet = new AuthorizeDetailsTbl();
											authDet.setAuthorizeHeaderTbl(authHeader);
											authDet.setAmount(authAmount);
											authSaveFlag	=	util.save(authDet);
											pdBean.setPatientPaymentHeaderTbl(phBean);
											pdBean.setAuthorizeHeaderTbl(authHeader);
											head.setAuthorizeHeaderTbl(authHeader);
											util.update(head);
										}
									} String printForOp="",mobile="",patFullName="";Date prescribedOn=null;
									if(item!=null && item.getEpisodeServiceRenderedTbl()!=null && item.getEpisodeServiceRenderedTbl().getGeneratedTime()!=null) {
										prescribedOn = item.getEpisodeServiceRenderedTbl().getGeneratedTime();
									}
									if(pat.getMobile()!=null){
										mobile			=	pat.getMobile();
									}
									if(pat!=null) {
										patFullName= util.getPatientName2(pat);
									}
										if(phFlag &&  Double.parseDouble(request.getParameter("recAmt"))>0){
											pdFlag		=	util.save(pdBean);
											if(pdFlag){
												head.setPaymentDetailsTbl(pdBean);
												headUpdateFlag		=	util.update(head);
												Iterator modeIt		=	payModeList.iterator();
												while(modeIt.hasNext()){
													MultiModePaymentDetailsTbl	multiBean	=	(MultiModePaymentDetailsTbl)modeIt.next();
													multiBean.setPaymentDetailsTbl(pdBean);
													multimodeFlag	=	util.save(multiBean);
												}
												if(multimodeFlag && headUpdateFlag || authSaveFlag){
													printForOp ="printForOP";
													request.setAttribute("status","Drugs Issued Successfully");
													String msg="Dear "+patFullName+", your medicine prescribed on "+sdf2.format(head.getGeneratedTime())+" by Dr. "+prescribedBy+" is ready to collect from the pharmacy - Institute Hospital IITM. -IITMWF";
													util.smsMethod(mobile, msg);
													printBillOPD(pdBean,list,itemList,0.0,receiptId,request,"",EmpCode,resultdate,printForOp);
													printBillOPDwithoutLogo(pdBean,list,itemList,0.0,receiptId,request,"",EmpCode,resultdate,printForOp);
													request.setAttribute("printPatientId",head.getStockIssueId());
													request.setAttribute("printPatientId1",head.getStockIssueId());
												}else{//multimode save
														request.setAttribute("status","Fail To Save Data");
												}
											}else{//Payment Item save
												request.setAttribute("status","Fail To Save Data");
											}
										}else{//Payment header save
											if(phFlag){
												printForOp ="printForOP";
												printBillOPD(pdBean,list,itemList,0.0,receiptId,request,authId,EmpCode,resultdate,printForOp);
												printBillOPDwithoutLogo(pdBean,list,itemList,0.0,receiptId,request,authId,EmpCode,resultdate,printForOp);
												request.setAttribute("printPatientId",head.getStockIssueId());
												request.setAttribute("printPatientId1",head.getStockIssueId());
												request.setAttribute("status","Drugs Issued Successfully");
												String msg="Dear "+patFullName+", your medicine prescribed on "+sdf2.format(head.getGeneratedTime())+" by Dr. "+prescribedBy+" is ready to collect from the pharmacy - Crane Global Solutions Limited. -CGSL";
												util.smsMethod(mobile, msg);
											}else{
												request.setAttribute("status","Fail To Save Data");
											}
										}
									}else{//Phar item save
										request.setAttribute("status","Fail To Save Data");
									}
								}else{//Phar head save
									request.setAttribute("status","Fail To Save Data");
								}
								
								
							}
						}//end of length if
					}//End of save flag
					return mapping.findForward("successOutPatient");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("successOutPatient");
	}
	//added by varshini
	public ActionForward savePharmacyStockIssueForExternalIPD(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat sd								=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean medicalDischargeFlag = false;
				String episodeId						=	"";
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episodeId = request.getParameter("episodeId");
					medicalDischargeFlag = dao.checkMedicalDischargeStatus(episodeId);
				}
				if(medicalDischargeFlag){
					request.setAttribute("status","Medical Discharge has been done for this patient, so you cannot issue the Drug(s).");
				}else{
					PharStockIssueHeaderTbl	head			=	null;
					PharmacyStockIssueItemTbl item			=	null;
					PatientDetailsTbl pat					=	null;
					EpisodeDetailsTbl ed					=	null;
					MasterLocationTbl loc					=	null;
					MasterStoreTbl store					=	null;
					MsMatServiceHeaderSpTbl matSp			=	null;
					MsMatServiceHeaderSpTbl	ChangMatSpTbl	=	null;
					ArrayList	itemList					=	null;
					PharmacySaleGstTbl psg					=	null;
					PharmacySaleGstTbl psgt					=	null;
					boolean extraQuantFlag					=	false;
					int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
					String patientId						=	"";
					long serverTime 						=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 				=	new java.util.Date(serverTime);
					HttpSession session		=	request.getSession(false);
					UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy				=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					if(user!=null){
				     }
					int locationId = 0;
					int storeId = 0;
					Double totalAmt = 0d;
					if(request.getParameter("customerType").equals("ipd")) {
						if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
							if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
								int length		=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
								itemList		=	new ArrayList();
								EpisodeServiceRenderedTbl	eps	=	null;
								DrugsVo	drugsVo					=	null;
								ArrayList drugList				=	null;
								int totIssuedQty				=	0;
								Integer reqQuant				=	0;
								for(int i =1;i<=length;i++){
									if(request.getParameter("pharmacyCheck"+i)!=null && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
										eps				=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderId"+i)), 0);
										drugsVo			=	new DrugsVo();
										drugList		=	new ArrayList();
										totIssuedQty	=	0;
										reqQuant		=	0;
										item			=	new PharmacyStockIssueItemTbl();
										
										item.setLineItemNo(i);
										if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
											eps.setServicePrice(Double.parseDouble(request.getParameter("mrp"+i)));
											item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
										}
										if(eps.getConfirmedQty()!=null){
											totIssuedQty	=	eps.getConfirmedQty();
										}
										if(eps.getQuantity()!=null){
											reqQuant	=	eps.getQuantity();
										}
										if(request.getParameter("drugName"+i)!=null && !request.getParameter("drugName"+i).equals("")){
											eps.setServiceAlias(request.getParameter("drugName"+i));
										}
										if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
											if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
												matSp	=	new MsMatServiceHeaderSpTbl();//original Drug Ordered
												matSp.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
												ChangMatSpTbl	=	new MsMatServiceHeaderSpTbl();
												ChangMatSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
												eps.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
												eps.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(matSp);
												item.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
											}else{
												matSp	=	new MsMatServiceHeaderSpTbl();
												matSp.setMaterialServiceSpId(request.getParameter("drugsId"+i));
												item.setMsMatServiceHeaderSpTbl(matSp);
											}
											drugsVo.setMaterialNo(request.getParameter("drugsId"+i));
										}
										if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
											item.setBatchNo(request.getParameter("batchNo"+i));
											drugsVo.setBatchNo(request.getParameter("batchNo"+i));
										}
										if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
											item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
										}
										if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
											item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
											drugsVo.setExpDate(request.getParameter("expDate"+i));
										}
										if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
											item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
										}
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											item.setRemainingQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											if(request.getParameter("balQty"+i)!=null && !request.getParameter("balQty"+i).equals("")){
												Integer quantOrd	=	Integer.parseInt(request.getParameter("drugQty"+i))-Integer.parseInt(request.getParameter("balQty"+i));
												eps.setChangeQuantity(quantOrd.toString());
											}
										}
										if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
											totalAmt = totalAmt+Double.parseDouble(request.getParameter("drugAmount"+i));
											item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
										}
										if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
											item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
										}
										if(request.getParameter("vatAmt"+i)!=null && !request.getParameter("vatAmt"+i).equals("")){
											item.setVatAmt(Double.parseDouble(request.getParameter("vatAmt"+i)));
										}
										if(request.getParameter("locationId"+i)!=null && !request.getParameter("locationId"+i).equals("")){
											locationId = Integer.parseInt(request.getParameter("locationId"+i));
											drugsVo.setPlant(request.getParameter("locationId"+i));
										}
										if(request.getParameter("storeId"+i)!=null && !request.getParameter("storeId"+i).equals("")){
											storeId = Integer.parseInt(request.getParameter("storeId"+i).toString());
											store	=	new MasterStoreTbl();
											store.setStoreId(storeId);
											eps.setMasterStoreTbl(store);
											//eps.setBillDisplay(storeId);
											drugsVo.setStorageLoc(request.getParameter("storeId"+i));				
											}
										drugsVo.setPatientId(eps.getPatientDetailsTbl().getPatientId());
										String costCenter	=	util.getCostCenter().trim();
										drugsVo.setCostCenter(costCenter);
										drugsVo.setMovementType("");
										
										item.setReturnQuantity(0);
										item.setReturnFlag((byte)0);
										item.setTotalReturnFlag((byte)0);
										item.setEpisodeServiceRenderedTbl(eps); // anil
										 
										item.setDiscAmt(0.00);
										psg= new PharmacySaleGstTbl();
										if(request.getParameter("unitPriceWithoutGst"+i)!=null && !request.getParameter("unitPriceWithoutGst"+i).equals("")){
											item.setRateWiseAmt(Double.parseDouble(request.getParameter("unitPriceWithoutGst"+i)));
											psg.setRateWithOutGst(Double.parseDouble(request.getParameter("unitPriceWithoutGst"+i)));
										}
										
										if(request.getParameter("cgId"+i)!=null && !request.getParameter("cgId"+i).equals("")){
											MasterGstTaxTbl cgst= new MasterGstTaxTbl();
											cgst.setGstTaxId(Integer.parseInt(request.getParameter("cgId"+i)));
											item.setCgstTaxId(cgst);
											psg.setCgstTaxId(cgst);
										}
										if(request.getParameter("sgId"+i)!=null && !request.getParameter("sgId"+i).equals("")){
											MasterGstTaxTbl sgst= new MasterGstTaxTbl();
											sgst.setGstTaxId(Integer.parseInt(request.getParameter("sgId"+i)));
											item.setSgstTaxId(sgst);
											psg.setSgstTaxId(sgst);
										}
										if(request.getParameter("igId"+i)!=null && !request.getParameter("igId"+i).equals("")){
											MasterGstTaxTbl igst= new MasterGstTaxTbl();
											igst.setGstTaxId(Integer.parseInt(request.getParameter("igId"+i)));
											item.setIgstTaxId(igst);
											psg.setIgstTaxId(igst);
										}
										if(request.getParameter("cgAmt"+i)!=null && !request.getParameter("cgAmt"+i).equals("")){
											item.setCgstItemAmt(Double.parseDouble(request.getParameter("cgAmt"+i)));
											psg.setCgstItemAmt(Double.parseDouble(request.getParameter("cgAmt"+i)));
										}
										if(request.getParameter("sgAmt"+i)!=null && !request.getParameter("sgAmt"+i).equals("")){
											item.setSgstItemAmt(Double.parseDouble(request.getParameter("sgAmt"+i)));
											psg.setSgstItemAmt(Double.parseDouble(request.getParameter("sgAmt"+i)));											
										}
										if(request.getParameter("igAmt"+i)!=null && !request.getParameter("igAmt"+i).equals("")){
											item.setIgstItemAmt(Double.parseDouble(request.getParameter("igAmt"+i)));
											psg.setIgstItemAmt(Double.parseDouble(request.getParameter("igAmt"+i)));
										}
										if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
											pat	=	new PatientDetailsTbl();
											patientId = request.getParameter("patientId");
											pat.setPatientId(patientId);
											psg.setPatientDetailsTbl(pat);
										}
										if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
											ed	=	new EpisodeDetailsTbl();
											episodeId = request.getParameter("episodeId");
											ed.setEpisodeId(episodeId);
											psg.setEpisodeDetailsTbl(ed);
										}
										psg.setCaptureFrom("IP Phamacy Issue");
										Integer id = util.saveForID(psg);
										synchronized (this) {
											String dispatchedQuant	=	util.getIDFromDesc("serviceRenderedId", "confirmedQty", "EpisodeServiceRenderedTbl", request.getParameter("serviceRenderId"+i));	
											if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
												totIssuedQty	=	Integer.parseInt(dispatchedQuant)+Integer.parseInt(request.getParameter("drugCfrmQty"+i));
												eps.setConfirmedQty(totIssuedQty);
												drugsVo.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
												eps.setServiceAvail((byte)1);
												if(id!=null && !id.equals("")){
													psgt = new PharmacySaleGstTbl();
													psgt.setPharSaleGstId(id);
													eps.setPharmacySaleGstTbl(psgt);
												}
											}
											if(reqQuant.intValue()>=totIssuedQty){
												drugList.add(drugsVo);//for stock Reduction
												//String materialNo	= 	dao.saveDrugsReduction(drugList);
												//if(materialNo!=null && !materialNo.equals("")){
													util.update(eps);
													itemList.add(item);
												//}
												
											}else{
												extraQuantFlag		=	true;
											}
											drugList.clear();
										}
									}//end of checkbox cond
								}//end of for loop
							}	
							if(itemList!=null && itemList.size()>0){
								boolean saveFlag	=	false;
								head				=	new PharStockIssueHeaderTbl();
								if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
									pat	=	new PatientDetailsTbl();
									patientId = request.getParameter("patientId");
									pat.setPatientId(patientId);
									head.setPatientDetailsTbl(pat);
									psg.setPatientDetailsTbl(pat);
								}
								if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
									ed	=	new EpisodeDetailsTbl();
									episodeId = request.getParameter("episodeId");
									ed.setEpisodeId(episodeId);
									head.setEpisodeDetailsTbl(ed);
									psg.setEpisodeDetailsTbl(ed);
								}
								if(request.getParameter("customerType")!=null && !request.getParameter("customerType").equals("")){
									head.setCustomerType(request.getParameter("customerType"));
								}
								if(request.getParameter("prescribedBy")!=null && !request.getParameter("prescribedBy").equals("")){
									head.setPrescribedBy(request.getParameter("prescribedBy"));
								}
								head.setGeneratedDate(resultdate);
								head.setGeneratedBy(genBy);
								head.setGeneratedTime(resultdate);
								head.setCancelFlag("0");
								head.setIpAddress(util.getClientIpAddress(request));
								head.setTotalAmount(totalAmt);
								
								if(locationId>0){
									loc	=	new MasterLocationTbl();
									loc.setLocationId(locationId);
									head.setMasterLocationTbl(loc);
								}else{
									head.setMasterLocationTbl(user.getMasterLocationTbl());
								}
								if(storeId>0){
									store	=	new MasterStoreTbl();
									store.setStoreId(storeId);
									head.setMasterStoreTbl(store);
								}else{
									head.setMasterStoreTbl(user.getMasterStoreTbl());
								}
								if(request.getParameter("gstTot")!=null && !request.getParameter("gstTot").equals("")){
									head.setGstTotAmt(Double.parseDouble(request.getParameter("gstTot")));
								}
								head.setGstFlag("1");
								
								synchronized (this) {
									String stockIssueId 		= 	null;
									if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
										stockIssueId 			= 	util.getCurrentRunningNumberAndUpdateWithYear(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
									}
									if(stockIssueId!=null && !stockIssueId.equals("")){
										head.setStockIssueId(stockIssueId);
										saveFlag				=	util.save(head);
										if(saveFlag){
											Iterator itemIt		=	itemList.iterator();
											PharmacyStockIssueItemTbl	itemBean		=	null;
											while(itemIt.hasNext()){
												itemBean	=	(PharmacyStockIssueItemTbl)itemIt.next();
												itemBean.setPharStockIssueHeaderTbl(head);
												util.save(itemBean);
											}
											
											ArrayList itemPrintList	=	util.tableDetailsList("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId", stockIssueId, "", "", "", "");
											request.setAttribute("itemList", itemPrintList);
											String pdfId = dao.printForIPDPharmacyStockIssue(patientId,stockIssueId, episodeId,itemPrintList,resultdate, request);
											request.setAttribute("pdfId", pdfId);
											//added by varshini
											String pdfId1 = dao.printBillForIPD(stockIssueId, genBy,episodeId , request.getRealPath("/"),request);
											String pdfId2 = dao.printBillForIPDwithoutLogo(stockIssueId, genBy,episodeId , request.getRealPath("/"));
											request.setAttribute("pdfId1", pdfId1);
											request.setAttribute("pdfId2", pdfId2);
											if(extraQuantFlag){
												request.setAttribute("status","Drugs Issued Successfully But Still Someone was also issuing.");
											}else{
												request.setAttribute("status","Drugs Issued Successfully");
											}
										}else{
											request.setAttribute("status","Failure To Issue Data");
										}
									}
								}
							}else{
								request.setAttribute("status","No Drugs To Issue");
							}
							return mapping.findForward("successIPD");
						}else{
							request.setAttribute("status","Failure in Processing Request");
						}
					}//IPD FLAG
				}//Medical Discharge Flag
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("successIPD");
	}
	//varshini
	public ActionForward savePharmacyStockIssueForExternalEMG(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat sd								=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			TokenProcessor tp							=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PharStockIssueHeaderTbl	head			=	null;
				PharmacyStockIssueItemTbl item			=	null;
				PatientDetailsTbl pat					=	null;
				EpisodeDetailsTbl ed					=	null;
				MasterLocationTbl loc					=	null;
				MasterStoreTbl store					=	null;
				String locationId 						=	null;	
				String storeId 	  						=	null;
				MsMatServiceHeaderSpTbl matSp			=	null;
				MsMatServiceHeaderSpTbl	ChangMatSpTbl	=	null;
				ArrayList	itemList					=	null;
				boolean extraQuantFlag					=	false;
				
				Calendar cal 							= 	Calendar.getInstance();
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 						=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 				=	new java.util.Date(serverTime);
				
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
				
				if(request.getParameter("customerType").equals("emg")) {
					if(request.getParameter("orderId")!=null && !request.getParameter("orderId").equals("")){
						if(request.getParameter("pharmacyTblLength")!=null && !request.getParameter("pharmacyTblLength").equals("")){
							int length		=	Integer.parseInt(request.getParameter("pharmacyTblLength"));
							itemList		=	new ArrayList();
							EpisodeServiceRenderedTbl	eps	=	null;
							DrugsVo	drugsVo					=	null;
							ArrayList drugList				=	null;
							int totIssuedQty				=	0;
							Integer reqQuant				=	0;
							for(int i =1;i<=length;i++){
								if(request.getParameter("pharmacyCheck"+i)!=null && request.getParameter("pharmacyCheck"+i).equalsIgnoreCase("on")){
									eps					=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderId"+i)), 0);
									drugsVo				=	new DrugsVo();
									drugList			=	new ArrayList();
									totIssuedQty		=	0;
									reqQuant			=	0;
									item				=	new PharmacyStockIssueItemTbl();
									
									item.setLineItemNo(i);
									if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
										eps.setServicePrice(Double.parseDouble(request.getParameter("mrp"+i)));
										item.setMrp(Double.parseDouble(request.getParameter("mrp"+i)));
									}
									if(eps.getConfirmedQty()!=null){
										totIssuedQty	=	eps.getConfirmedQty();
									}
									if(eps.getQuantity()!=null){
										reqQuant	=	eps.getQuantity();
									}
									if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
										totIssuedQty	=	totIssuedQty+Integer.parseInt(request.getParameter("drugCfrmQty"+i));
										eps.setConfirmedQty(totIssuedQty);
									}
									if(request.getParameter("drugsId"+i)!=null && !request.getParameter("drugsId"+i).equals("")){
										if(request.getParameter("changedDrugId"+i)!=null && !request.getParameter("changedDrugId"+i).equals("")){
											matSp	=	new MsMatServiceHeaderSpTbl();//original Drug Ordered
											matSp.setMaterialServiceSpId(request.getParameter("changedDrugId"+i));
											ChangMatSpTbl	=	new MsMatServiceHeaderSpTbl();
											ChangMatSpTbl.setMaterialServiceSpId(request.getParameter("drugsId"+i));
											eps.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
											eps.setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(matSp);
											item.setMsMatServiceHeaderSpTbl(ChangMatSpTbl);
										}else{
											matSp	=	new MsMatServiceHeaderSpTbl();
											matSp.setMaterialServiceSpId(request.getParameter("drugsId"+i));
											item.setMsMatServiceHeaderSpTbl(matSp);
										}
										drugsVo.setMaterialNo(request.getParameter("drugsId"+i));
									}
									if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
										item.setBatchNo(request.getParameter("batchNo"+i));
										drugsVo.setBatchNo(request.getParameter("batchNo"+i));
									}
									if(request.getParameter("drugStock"+i)!=null && !request.getParameter("drugStock"+i).equals("")){
										item.setTotalStock(Integer.parseInt(request.getParameter("drugStock"+i)));
									}
									if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
										item.setExpDate(sd.parse(request.getParameter("expDate"+i)));
										drugsVo.setExpDate(request.getParameter("expDate"+i));
									}
									if(request.getParameter("drugQty"+i)!=null && !request.getParameter("drugQty"+i).equals("")){
										item.setReqQuantity(Integer.parseInt(request.getParameter("drugQty"+i)));
									}
									if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
										item.setConfirmQuantity(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
									}
									if(request.getParameter("drugAmount"+i)!=null && !request.getParameter("drugAmount"+i).equals("")){
										item.setAmount(Double.parseDouble(request.getParameter("drugAmount"+i)));
									}
									if(request.getParameter("vat"+i)!=null && !request.getParameter("vat"+i).equals("")){
										item.setVatPer(Double.parseDouble(request.getParameter("vat"+i)));
									}
									if(request.getParameter("vatAmt"+i)!=null && !request.getParameter("vatAmt"+i).equals("")){
										item.setVatAmt(Double.parseDouble(request.getParameter("vatAmt"+i)));
									}
									if(request.getParameter("locationId"+i)!=null && !request.getParameter("locationId"+i).equals("")){
										drugsVo.setPlant(request.getParameter("locationId"+i));
									}
									if(request.getParameter("storeId"+i)!=null && !request.getParameter("storeId"+i).equals("")){
										drugsVo.setStorageLoc(request.getParameter("storeId"+i));
									}
									drugsVo.setPatientId(eps.getPatientDetailsTbl().getPatientId());
									String costCenter	=	util.getCostCenter().trim();
									drugsVo.setCostCenter(costCenter);
									drugsVo.setMovementType("");
									
									item.setReturnQuantity(0);
									item.setReturnFlag((byte)0);
									item.setEpisodeServiceRenderedTbl(eps);
									item.setDiscAmt(0.00);
									synchronized (this) {
										String dispatchedQuant	=	util.getIDFromDesc("serviceRenderedId", "confirmedQty", "EpisodeServiceRenderedTbl", request.getParameter("serviceRenderId"+i));	
										if(request.getParameter("drugCfrmQty"+i)!=null && !request.getParameter("drugCfrmQty"+i).equals("")){
											totIssuedQty	=	Integer.parseInt(dispatchedQuant)+Integer.parseInt(request.getParameter("drugCfrmQty"+i));
											eps.setConfirmedQty(totIssuedQty);
											drugsVo.setQuantityOrdered(Integer.parseInt(request.getParameter("drugCfrmQty"+i)));
											eps.setServiceAvail((byte)1);
										}
										if(reqQuant.intValue()>=totIssuedQty){
											drugList.add(drugsVo);//for stock Reduction
											//String materialNo	= 	dao.saveDrugsReduction(drugList);
											//if(materialNo!=null && !materialNo.equals("")){
												util.update(eps);
												itemList.add(item);
											//}
										}else{
											extraQuantFlag		=	true;
										}
										drugList.clear();
									}
								}//end of checkbox cond
							}//end of for loop
						}	
						if(itemList!=null && itemList.size()>0){
							boolean saveFlag	=	false;
							head				=	new PharStockIssueHeaderTbl();
							if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								pat	=	new PatientDetailsTbl();
								pat.setPatientId(request.getParameter("patientId"));
								head.setPatientDetailsTbl(pat);
							}
							if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
								ed	=	new EpisodeDetailsTbl();
								ed.setEpisodeId(request.getParameter("episodeId"));
								head.setEpisodeDetailsTbl(ed);
							}
							if(request.getParameter("customerType")!=null && !request.getParameter("customerType").equals("")){
								head.setCustomerType(request.getParameter("customerType"));
							}
							
							if(request.getParameter("prescribedBy")!=null && !request.getParameter("prescribedBy").equals("")){
								head.setPrescribedBy(request.getParameter("prescribedBy"));
							}
							head.setGeneratedDate(resultdate);
							head.setGeneratedBy(genBy);
							head.setGeneratedTime(cal.getTime());
							if(request.getParameter("locationId1")!=null && !request.getParameter("locationId1").equals("")){
								locationId =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl",request.getParameter("locationId1"));
								if(locationId!=null && !locationId.equals("")){
									loc	=	new MasterLocationTbl();
									loc.setLocationId(Integer.parseInt(locationId));
									head.setMasterLocationTbl(loc);
								}
							}else{
								head.setMasterLocationTbl(user.getMasterLocationTbl());
							}
							if(request.getParameter("storeId1")!=null && !request.getParameter("storeId1").equals("")){
								storeId 	  =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl",request.getParameter("storeId1"));
								if(storeId!=null && !storeId.equals("")){
									store	=	new MasterStoreTbl();
									store.setStoreId(Integer.parseInt(storeId));
									head.setMasterStoreTbl(store);
								}
							}else{
								head.setMasterStoreTbl(user.getMasterStoreTbl());
							}
							
							synchronized (this) {
								String stockIssueId 		= 	null;
								if(user.getMasterServiceEntityTbl().getServiceEntityId()!=null && !user.getMasterServiceEntityTbl().getServiceEntityId().equals("")){
									stockIssueId 			= 	util.getCurrentRunningNumberAndUpdateWithYear(1071,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
								}
								if(stockIssueId!=null && !stockIssueId.equals("")){
									head.setStockIssueId(stockIssueId);
									saveFlag				=	dao.save(head);
									if(saveFlag){
										Iterator itemIt		=	itemList.iterator();
										PharmacyStockIssueItemTbl	itemBean		=	null;
										while(itemIt.hasNext()){
											itemBean	=	(PharmacyStockIssueItemTbl)itemIt.next();
											itemBean.setPharStockIssueHeaderTbl(head);
											util.save(itemBean);
										}
										
										ArrayList itemPrintList	=	util.tableDetailsList("PharmacyStockIssueItemTbl", "pharStockIssueHeaderTbl.stockIssueId", stockIssueId, "", "", "", "");
										String pdfId = dao.printForIPDPharmacyStockIssue(request.getParameter("patientId"),stockIssueId, request.getParameter("episodeId"),itemPrintList,resultdate, request);
										request.setAttribute("pdfId", pdfId);
										itemPrintList.clear();
										if(extraQuantFlag){
											request.setAttribute("status","Drugs Issued Successfully But Still Someone was also issuing.");
										}else{
											request.setAttribute("status","Drugs Issued Successfully");
										}
									}else{
										request.setAttribute("status","Failure To Issue Data");
									}
								}
							}
						}else{
							request.setAttribute("status","No Drugs To Issue");
						}
						return mapping.findForward("successEMG");
					}else{
						request.setAttribute("status","Failure in Processing Request");
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("successEMG");
	}
	//added by saipriya
	public ActionForward printUnReturnBill(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		System.out.println("-----: printReturnBill Method :-----");
		String patId	=	null;
		HttpSession session2						=	request.getSession(false);
		UserProfilesTbl user					    =	(UserProfilesTbl)session2.getAttribute("LoginDetails");     
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null ){
			//genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			genBy =	genBy+util.getDoctorFullNameWithoutQualification(user.getEmpDetailsTbl());
			
		}
		if(request.getParameter("printPatientId")!=null && !request.getParameter("printPatientId").equals("")){//this will be invoice number from pharStockIssueHeaderTbl
			patId = request.getParameter("printPatientId");
		}
		try{
			String pdfId = dao.printForPharmacyUnReturned(patId,genBy,request.getRealPath("/"));
			String pdfId1 = dao.printForPharmacyUnReturnedwithoutLogo(patId,genBy,request.getRealPath("/"));
			request.setAttribute("pdfUnReturnedId", pdfId);
			request.setAttribute("pdfUnReturnedId1", pdfId1);
			request.setAttribute("fromDate",request.getParameter("fromDate"));
			request.setAttribute("toDate",request.getParameter("toDate"));
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
}