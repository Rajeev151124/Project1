package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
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
import org.apache.struts.util.TokenProcessor;
import com.cgsl.neura.bean.AuthorizeHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.FinancialDischargeOutputVO;
import com.cgsl.neura.bean.FinancialDischargeTbl;
import com.cgsl.neura.bean.FinancialDischargeWorkListVO;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.MedicalDischargeDetailsTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.TurnArndPayrBillSubmitTbl;
import com.cgsl.neura.bean.TurnAroundDischargeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.utility.EntityWithPageCount;
//import com.cgsl.neura.utility.JCOUtility;
import com.cgsl.neura.utility.TimeDiff;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class FinancialDischargeDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(FinancialDischargeDBAction.class);
	FinancialDischargeDAO dao 	= new FinancialDischargeDAO();
	PaymentDAO			payDao	=	new PaymentDAO();
	Utility util = Utility.getInstance();
	// To fetch services details
	public ActionForward fetchServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			FinancialDischargeOutputVO vo = (FinancialDischargeOutputVO)form;
			String patientId	=	"";
			String medPatientId =	"";
			String episodeId	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("") && request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				patientId = dao.getFinancialDischargedPatientId(request.getParameter("patientID"),request.getParameter("episodeID"));
			}if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				episodeId		=	request.getParameter("episodeID");
			}
			if(patientId!=null && !patientId.equals("")){
				request.setAttribute("status","Financial Discharge Already Done");
			}else{
				if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
					medPatientId = util.getMedicalDischargedPatientId(request.getParameter("patientID"),request.getParameter("episodeID"));
				}
				if(medPatientId!=null && !medPatientId.equals("")){
					ArrayList servicesList =	null;
					ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(episodeId);
					ArrayList<EpisodeServiceRenderedTbl> ipdPackServiceList=new ArrayList<EpisodeServiceRenderedTbl>();
					if(ipPackHdrList!=null){
						ipdPackServiceList	=	util.getTotalIpdPackageService(ipPackHdrList);
						request.setAttribute("ipPack", ipPackHdrList);
					}
					servicesList = dao.search(vo,ipdPackServiceList);
					request.setAttribute("servicesList",servicesList);
					ArrayList list = new ArrayList();
					ArrayList serList = new ArrayList();
					serList		=	dao.selectFromDbForEpisodeRender(medPatientId,episodeId,ipdPackServiceList);
					list 		= 	dao.materialGroupAmount(medPatientId, episodeId,ipdPackServiceList);
					if(list != null && list.size()> 0) {
						request.setAttribute("totalAmount", list);
					}
					if(serList!=null && serList.size()>0){
						request.setAttribute("serList", serList);
					}
				}else{
					request.setAttribute("status","Medical Discharge Not Performed");
				}
			}
			request.setAttribute("servicesListBean",vo);
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}

	// To save financial discharge details
	public ActionForward confirmDischarge(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		ArrayList<EpisodeServiceRenderedTbl> ipdPackServiceList=new ArrayList<EpisodeServiceRenderedTbl>();
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				FinancialDischargeOutputVO vo = (FinancialDischargeOutputVO)form;
				FinancialDischargeTbl bean = new FinancialDischargeTbl();
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl episode 	=	new EpisodeDetailsTbl();
				String patientId			=	"";
				String episodeId			=	"";
				int bedId = 0;
				if(vo.getPatientID()!=null && !vo.getPatientID().equals("")){
					pat.setPatientId(vo.getPatientID());
					bean.setPatientDetailsTbl(pat);
					patientId	=	vo.getPatientID();
				}
				if(vo.getEpisodeID()!=null && !vo.getEpisodeID().equals("")){
					episode.setEpisodeId(vo.getEpisodeID());
					bean.setEpisodeDetailsTbl(episode);
					episodeId	=	vo.getEpisodeID();
				}
				bean.setIsFinancialDischarge(true);
				bedId = Integer.parseInt(util.getSingleColumnFromTblWithTwoConditions("masterBedTbl.bedId", "BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId));
				
				HttpSession session			=	request.getSession(false);
			 	int year = Calendar.getInstance().get(Calendar.YEAR);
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
			 	Date date=new Date();
			 	Calendar cal = Calendar.getInstance();
			 	cal.getTime();
			 	bean.setGeneratedBy(genBy);
			 	bean.setGeneratedDate(date);
			 	bean.setGeneratedTime(cal.getTime());
			 	Integer patCategoryId				=	dao.getPatientCategory(patientId);
			 	//sudhakar
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultDate 			=	new java.util.Date(serverTime);
				
				ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(episodeId);
				EpisodePayerPlanTbl payer		=	util.getActivePayerPlanForPatient(patientId, episodeId);
				ArrayList<PatientPaymentApportionmentTbl> paylist		=	dao.getTPAWiseAmount(vo);
				Double dueAmt = 0.00;
				if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
					dueAmt	=	Double.parseDouble(request.getParameter("totalDueAmt"));
				}
				boolean flag	=	false;
				String id		=	"";
				synchronized (this) {
					String patId= dao.getFinancialDischargedPatientId(request.getParameter("patientID"),request.getParameter("episodeID"));
					if(patId==null || patId.equals("")){
						id = util.getCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					 	if(id!=null && id!="") {
					 		bean.setFinancialDischargeId(id);
					 	}
					 	flag = dao.save(bean);
					 	if(flag){
					 		dao.closeEpisode(vo.getPatientID(),vo.getEpisodeID());
						 	dao.updateBedStatus(bedId);
					 	}
					}
				}
				//if patient is self
				if(payer!=null && payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006") || (paylist.size()==0)){
					String invoiceNo	=	"";
					Double totalAmount	=	0.00;
					Double totalDisAmt	=	0.00;
					if(ipPackHdrList!=null && ipPackHdrList.size()>0){
						ipdPackServiceList		=	util.getTotalIpdPackageService(ipPackHdrList);
					}
					ArrayList<EpisodeServiceRenderedTbl> serviceList 	= 	dao.selectFromDbForEpisodeRender(patientId,episodeId,ipdPackServiceList);
				 	
					if(flag){
						util.updateCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(EpisodeServiceRenderedTbl ep:serviceList){
							ep.setPaymentDrRefNo(id+"DR");
							totalAmount	=	totalAmount	+ (ep.getServicePrice()*ep.getConfirmedQty());
							totalDisAmt	=	totalDisAmt	+ ep.getDisByService();
							if(dueAmt>0){
								ep.setAuthorizeFlag((byte)1);
								ep.setAuthorizeDate(resultDate);
								ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
							}
							util.update(ep);
						}
						if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
							if(dueAmt>0){
								PaymentDAO	dao	=	 new PaymentDAO();
								String authId		=	dao.insertIntoDb1(user);
								if(authId!=null && !authId.equals("")){
									AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
									authHeader.setAuthorizeHeaderId(authId);
									authHeader.setPatientDetailsTbl(pat);
									authHeader.setEpisodeDetailsTbl(episode);
									authHeader.setAuthorizeAmount(dueAmt);
									authHeader.setAuthorizeDate(resultDate);
									authHeader.setAuthorizeTime(resultDate);
									if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
										authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
									}
									if(request.getParameter("dueRemark")!=null && !request.getParameter("dueRemark").equals("")){
										authHeader.setRemark(request.getParameter("dueRemark"));
									}
									util.update(authHeader);
								}
							}
						}
						request.setAttribute("status","Financial Discharge Done Successfully");
						
						ArrayList<PaymentInvoiceVO>	drList	=	new ArrayList();
						for(EpisodeServiceRenderedTbl ep:serviceList){
							PaymentInvoiceVO	paymentVO1	=	new PaymentInvoiceVO();
							PaymentInvoiceVO	paymentVO2	=	new PaymentInvoiceVO();
							double serviceprice	=	ep.getServicePrice();
							double quantity		=	ep.getConfirmedQty();
							double netprice		=	serviceprice*quantity;
							
							if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){//for bed charges
								paymentVO1.setPatientId(patientId);
								paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO1.setGenerateDate(resultDate);
								paymentVO1.setUnAuthAmount(totalAmount);//sum all unauthorized line items
								paymentVO1.setDisAmount(totalDisAmt);
								paymentVO1.setPatientCategoryCode(patCategoryId);
								paymentVO1.setUniqueId(id+"DR");
								paymentVO1.setEpisodeId(episodeId);
								paymentVO1.setUserName(genBy);
								//table items
								String materialServiceId	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
								String pcenter		=	payDao.getProfitCenter(materialServiceId);
								String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
								paymentVO1.setProfitCenterByItem(pcenter);
								paymentVO1.setDeptDesc(deptDesc);
								if(ep.getLuxuryTaxAmount()!=null){
									paymentVO1.setItemAmount(netprice-ep.getLuxuryTaxAmount());//bed charges without luxury amount
								}else{
									paymentVO1.setItemAmount(netprice);//luxury tax zero
								}
								paymentVO1.setDisByService(ep.getDisByService());
								paymentVO1.setMaterialId(materialServiceId);
								drList.add(paymentVO1);
								
								//luxury tax
								if(ep.getLuxuryTaxAmount()!=null && ep.getLuxuryTaxAmount() > 0){
									paymentVO2.setPatientId(patientId);
									paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
									paymentVO2.setGenerateDate(resultDate);
									paymentVO2.setUnAuthAmount(totalAmount);//sum all unauthorized line items
									paymentVO2.setDisAmount(totalDisAmt);
									paymentVO2.setPatientCategoryCode(patCategoryId);
									paymentVO2.setUniqueId(id+"DR");
									paymentVO2.setEpisodeId(episodeId);
									paymentVO2.setUserName(genBy);
									String pcenter1		=	payDao.getProfitCenter(materialServiceId);
									String deptDesc1		=	payDao.getDepartmentDesc(materialServiceId);
									paymentVO2.setProfitCenterByItem(pcenter1);
									paymentVO2.setDeptDesc(deptDesc1);
									paymentVO2.setItemAmount(ep.getLuxuryTaxAmount());//luxury tax amount
									paymentVO2.setDisByService(0.00);//discount zero for luxury tax
									paymentVO2.setLuxuryTaxGlAccount(util.getLuxuryGlAccount());//luxury tax glAccount
									paymentVO2.setMaterialId(materialServiceId);
									drList.add(paymentVO2);
								}
							}else{
								paymentVO1.setPatientId(patientId);
								paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO1.setGenerateDate(resultDate);
								paymentVO1.setUnAuthAmount(totalAmount);//sum all unauthorized line items
								paymentVO1.setDisAmount(totalDisAmt);
								paymentVO1.setPatientCategoryCode(patCategoryId);
								paymentVO1.setUniqueId(id+"DR");
								paymentVO1.setEpisodeId(episodeId);
								paymentVO1.setUserName(genBy);
								//table items
								String materialServiceId	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
								String pcenter		=	payDao.getProfitCenter(materialServiceId);
								String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
								paymentVO1.setProfitCenterByItem(pcenter);
								paymentVO1.setDeptDesc(deptDesc);
								paymentVO1.setItemAmount(netprice);
								paymentVO1.setDisByService(ep.getDisByService());
								paymentVO1.setMaterialId(materialServiceId);
								if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DMOC000001")){//DMO charges
									paymentVO1.setLuxuryTaxGlAccount(util.getDmoChargesGlAccount());//DMO charges glAccount 
								}
								if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("ADMC000001")){//Admission  charges
									paymentVO1.setLuxuryTaxGlAccount(util.getAdmissionChargesGlAccount());//Admission Charges glAccount 
								}
								if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("EMRC000001")){//Electronic medical record  charges
									paymentVO1.setLuxuryTaxGlAccount(util.getEmrChargesGlAccount());//Electronic medical record glAccount 
								}
								if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals("166")){//Pharmacy  charges
									paymentVO1.setLuxuryTaxGlAccount(util.getIpdPharmacyGlAccount());////Pharmacy glAccount 
								}
								drList.add(paymentVO1);
							}
						}
						for(EpisodeServiceRenderedTbl ep:serviceList){
							if(invoiceNo!=null && !invoiceNo.equals("") && invoiceNo.length()>=10){
								ep.setPaymentDrRefNo(id+"DR");
								ep.setInvoiceSpNo(year+"_"+id);
								if(dueAmt>0){
									ep.setAuthorizeFlag((byte)1);
									ep.setAuthorizeDate(resultDate);
									ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								util.update(ep);
							}
						}

						String patientPdf =dao.getFinDischrgeBill(patientId,episodeId,request);
						session.setAttribute("patientPdf",patientPdf);
				        request.setAttribute("patId",patientId); 
                        request.setAttribute("epId", episodeId);
                        
                       if(flag){
                        	return mapping.findForward("inPatBilling");
                       }
						
				
					}else{
						request.setAttribute("status","Financial Discharge Failed");
					}
				}else{//tpa patients
					
					if(flag){
						util.updateCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(PatientPaymentApportionmentTbl pay:paylist){
							if(pay.getEpisodeServiceRenderedTbl()!=null){
								EpisodeServiceRenderedTbl ep	=	 pay.getEpisodeServiceRenderedTbl();
								ep.setPaymentDrRefNo(id+"DR");
								ep.setPayerPaymentDrRefNo(id+"PayerDR");
								if(dueAmt>0){
									ep.setAuthorizeFlag((byte)1);
									ep.setAuthorizeDate(resultDate);
									ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								util.update(ep);
							}
						}
						if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
							dueAmt	=	Double.parseDouble(request.getParameter("totalDueAmt"));
							if(dueAmt>0){
								PaymentDAO	dao	=	 new PaymentDAO();
								String authId		=	dao.insertIntoDb1(user);
								if(authId!=null && !authId.equals("")){
									AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
									authHeader.setAuthorizeHeaderId(authId);
									authHeader.setPatientDetailsTbl(pat);
									authHeader.setEpisodeDetailsTbl(episode);
									authHeader.setAuthorizeAmount(dueAmt);
									authHeader.setAuthorizeDate(resultDate);
									authHeader.setAuthorizeTime(resultDate);
									if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
										authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
									}
									util.update(authHeader);
								}
							}
						}
						request.setAttribute("status","Financial Discharge Done Successfully");
						
						ArrayList patientList	=	new ArrayList();
						ArrayList payerList	=	new ArrayList();
						PaymentInvoiceVO patientVO=null;
						PaymentInvoiceVO patientVO1=null;
						PaymentInvoiceVO payerVO=null;
						PaymentInvoiceVO payerVO1=null;
						Double payerContribution	=	0.00;
						for(PatientPaymentApportionmentTbl pay:paylist){
							payerContribution		=	pay.getTotalPayerAmount();
							String materialServiceId=	pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							String pcenter		=	payDao.getProfitCenter(materialServiceId);
							String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
							//added for patient
							patientVO 	=	new PaymentInvoiceVO();
							patientVO1	=	new PaymentInvoiceVO();
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
								Double netAmount	=	pay.getEpisodeServiceRenderedTbl().getServicePrice()*pay.getEpisodeServiceRenderedTbl().getConfirmedQty();
								Double percentage	=	(pay.getPatientContribution()/netAmount);
								Double patLuxuryAmt	=	0.00;
								if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null){
									 patLuxuryAmt	=	pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()*percentage;
								}
								patientVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								patientVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								patientVO.setGenerateDate(resultDate);
								patientVO.setUnAuthAmount(pay.getTotalPatientAmount());//sum all unauthorized line items
								patientVO.setDisAmount(pay.getTotalDiscountAmount());
								patientVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								patientVO.setUniqueId(id+"DR");
								patientVO.setEpisodeId(episodeId);
								patientVO.setUserName(genBy);
								//table items
								patientVO.setProfitCenterByItem(pcenter);
								patientVO.setDeptDesc(deptDesc);
								patientVO.setItemAmount(pay.getPatientContribution() - patLuxuryAmt);//bed charges without luxury amount
								patientVO.setDisByService(pay.getDiscountAmount());
								patientVO.setMaterialId(materialServiceId);
								patientList.add(patientVO);
								//luxury tax
								if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null && pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount() > 0){
									patientVO1.setPatientId(pay.getPatientDetailsTbl().getPatientId());
									patientVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
									patientVO1.setGenerateDate(resultDate);
									patientVO1.setUnAuthAmount(pay.getTotalPatientAmount());//sum all unauthorized line items
									patientVO1.setDisAmount(pay.getTotalDiscountAmount());
									patientVO1.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
									patientVO1.setUniqueId(id+"DR");
									patientVO1.setEpisodeId(episodeId);
									patientVO1.setUserName(genBy);
									//table items
									patientVO1.setProfitCenterByItem(pcenter);
									patientVO1.setDeptDesc(deptDesc);
									patientVO1.setDisByService(0.00);//discount zero for luxury tax
									patientVO1.setLuxuryTaxGlAccount(util.getLuxuryGlAccount());//luxury tax glAccount
									patientVO1.setItemAmount(patLuxuryAmt);//luxury tax amount for patient contribution
									patientVO1.setMaterialId(materialServiceId);
									patientList.add(patientVO1);
								}
							}else{
								patientVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								patientVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								patientVO.setGenerateDate(resultDate);
								patientVO.setUnAuthAmount(pay.getTotalPatientAmount());//sum all unauthorized line items
								patientVO.setDisAmount(pay.getTotalDiscountAmount());
								patientVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								patientVO.setUniqueId(id+"DR");
								patientVO.setEpisodeId(episodeId);
								patientVO.setUserName(genBy);
								//table items
								patientVO.setProfitCenterByItem(pcenter);
								patientVO.setDeptDesc(deptDesc);
								patientVO.setItemAmount(pay.getPatientContribution());
								patientVO.setDisByService(pay.getDiscountAmount());
								patientVO.setMaterialId(materialServiceId);
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DMOC000001")){//DMO charges
									patientVO.setLuxuryTaxGlAccount(util.getDmoChargesGlAccount());//DMO charges glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("ADMC000001")){//Admission  charges
									patientVO.setLuxuryTaxGlAccount(util.getAdmissionChargesGlAccount());//Admission Charges glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("EMRC000001")){//Electronic medical record  charges
									patientVO.setLuxuryTaxGlAccount(util.getEmrChargesGlAccount());//Electronic medical record glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals("166")){//Pharmacy  charges
									patientVO.setLuxuryTaxGlAccount(util.getIpdPharmacyGlAccount());////Pharmacy glAccount 
								}
								patientList.add(patientVO);
							}
							//for payer
							payerVO=new PaymentInvoiceVO();
							payerVO1=new PaymentInvoiceVO();
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
								Double netAmount1		=	pay.getEpisodeServiceRenderedTbl().getServicePrice()*pay.getEpisodeServiceRenderedTbl().getQuantity();
								Double percentage1		=	(pay.getTpa1Contribution()/netAmount1);
								Double payerLuxuryAmt	=	0.00;
								if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null){
									payerLuxuryAmt	=	pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()*percentage1;
								}
								payerVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								payerVO.setCorporateId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
								payerVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								payerVO.setGenerateDate(resultDate);
								payerVO.setUnAuthAmount(pay.getTotalPayerAmount());//sum all unauthorized line items
								payerVO.setDisAmount(0.00);
								payerVO.setPaymentType("IPCR");
								payerVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								payerVO.setUniqueId(id+"PayerDR");
								payerVO.setEpisodeId(episodeId);
								payerVO.setUserName(genBy);
								//table items
								payerVO.setProfitCenterByItem(pcenter);
								payerVO.setDeptDesc(deptDesc);
								payerVO.setItemAmount(pay.getTpa1Contribution() - payerLuxuryAmt);//bed charges without luxury amount
								payerVO.setDisByService(0.00);
								payerVO.setMaterialId(materialServiceId);
								payerList.add(payerVO);
								//luxury tax
								if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null && pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount() > 0){
									payerVO1.setPatientId(pay.getPatientDetailsTbl().getPatientId());
									payerVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
									payerVO1.setCorporateId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
									payerVO1.setGenerateDate(resultDate);
									payerVO1.setUnAuthAmount(pay.getTotalPayerAmount());
									payerVO1.setDisAmount(0.00);
									payerVO1.setPaymentType("IPCR");
									payerVO1.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
									payerVO1.setUniqueId(id+"PayerDR");
									payerVO1.setEpisodeId(episodeId);
									payerVO1.setUserName(genBy);
									//table items
									payerVO1.setProfitCenterByItem(pcenter);
									payerVO1.setDeptDesc(deptDesc);
									payerVO1.setItemAmount(payerLuxuryAmt);//luxury tax amount
									payerVO1.setDisByService(0.00);//discount zero for luxury tax
									payerVO1.setLuxuryTaxGlAccount(util.getLuxuryGlAccount());//luxury tax glAccount
									payerVO1.setMaterialId(materialServiceId);
									payerList.add(payerVO1);
								}
							}else{
								payerVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								payerVO.setCorporateId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
								payerVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								payerVO.setGenerateDate(resultDate);
								payerVO.setUnAuthAmount(pay.getTotalPayerAmount());//sum all unauthorized line items
								payerVO.setDisAmount(0.00);
								payerVO.setPaymentType("IPCR");
								payerVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								payerVO.setUniqueId(id+"PayerDR");
								payerVO.setEpisodeId(episodeId);
								payerVO.setUserName(genBy);
								//table items
								payerVO.setProfitCenterByItem(pcenter);
								payerVO.setDeptDesc(deptDesc);
								payerVO.setItemAmount(pay.getTpa1Contribution());
								payerVO.setDisByService(0.00);
								payerVO.setMaterialId(materialServiceId);
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DMOC000001")){//DMO charges
									payerVO.setLuxuryTaxGlAccount(util.getDmoChargesGlAccount());//DMO charges glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("ADMC000001")){//Admission  charges
									payerVO.setLuxuryTaxGlAccount(util.getAdmissionChargesGlAccount());//Admission Charges glAccount 
								}
								if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("EMRC000001")){//Electronic medical record  charges
									payerVO.setLuxuryTaxGlAccount(util.getEmrChargesGlAccount());//Electronic medical record glAccount 
								}
								payerList.add(payerVO);
							}
						}
						if(flag){
							TurnArndPayrBillSubmitTbl turnSubmission	=	new TurnArndPayrBillSubmitTbl();
					 		MsCustomerSpTbl	msCustSp	=	null;
					 		if(payer.getMsCustomerSpTbl()!=null){
					 			msCustSp	=	new MsCustomerSpTbl();
					 			msCustSp.setCustomerSpCode(payer.getMsCustomerSpTbl().getCustomerSpCode());
					 			turnSubmission.setMsCustomerSpTbl(msCustSp);
					 		}
					 		turnSubmission.setEpisodeDetailsTbl(episode);
					 		turnSubmission.setPatientDetailsTbl(pat);
					 		turnSubmission.setFinancialDischargeTbl(bean);
					 		turnSubmission.setStatus("not submitted");
					 		turnSubmission.setAmount(payerContribution);
						}
						
						String patienInvoiceNo="";
						String payerInvoiceNo="";
						
						for(PatientPaymentApportionmentTbl pay:paylist){
							if(pay.getEpisodeServiceRenderedTbl()!=null){
								EpisodeServiceRenderedTbl ep	=	pay.getEpisodeServiceRenderedTbl();
								ep.setPaymentDrRefNo(id+"DR");
								ep.setPayerPaymentDrRefNo(id+"PayerDR");
								if(patienInvoiceNo!=null && patienInvoiceNo.length()>=10){
									ep.setInvoiceSpNo(year+"_"+id);
								}
								if(payerInvoiceNo!=null && payerInvoiceNo.length()>=10){
									ep.setPayerInvoiceSpNo(year+"_"+id);
								}
								if(dueAmt>0){
									ep.setAuthorizeFlag((byte)1);
									ep.setAuthorizeDate(resultDate);
									ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								util.update(ep);
							}
						}
						request.setAttribute("patId",patientId); 
                        request.setAttribute("epId", episodeId);
						
                        if(flag){
                        	return mapping.findForward("inPatBilling");
                        }
						
					}else{
						request.setAttribute("status","Financial Discharge Failed");
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	//confirmDischargeNew for BIACH
	//author: Uday Shankar
	//Date  : 30-11-2015
	public ActionForward confirmDischargeNew(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		ArrayList<EpisodeServiceRenderedTbl> ipdPackServiceList=new ArrayList<EpisodeServiceRenderedTbl>();
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				FinancialDischargeOutputVO vo 	= 	(FinancialDischargeOutputVO)form;
				FinancialDischargeTbl bean 		= 	new FinancialDischargeTbl();
				PatientPaymentHeaderTbl payBean =  	null;
				PatientDetailsTbl pat			=	new PatientDetailsTbl();
				EpisodeDetailsTbl episode 		=	new EpisodeDetailsTbl();
				String patientId				=	"";
				String episodeId				=	"";
				Double payerContribution 		= 	0.00;
				int paymentfull 				= 	0;
				ArrayList patientPayerList 		= 	null;
				int bedId = 0;
				String payerType				= 	"";
				String invoice					= 	"";
				if(vo.getPatientID()!=null && !vo.getPatientID().equals("")){
					pat.setPatientId(vo.getPatientID());
					bean.setPatientDetailsTbl(pat);
					patientId	=	vo.getPatientID();
				}
				if(vo.getEpisodeID()!=null && !vo.getEpisodeID().equals("")){
					episode.setEpisodeId(vo.getEpisodeID());
					bean.setEpisodeDetailsTbl(episode);
					episodeId	=	vo.getEpisodeID();
				}
				bean.setIsFinancialDischarge(true);
				bedId = Integer.parseInt(util.getSingleColumnFromTblWithTwoConditions("masterBedTbl.bedId", "BookBedTbl", "patientDetailsTbl.patientId", patientId, "episodeDetailsTbl.episodeId", episodeId));
				HttpSession session			=	request.getSession(false);
			 	int year = Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				
				if(user.getEmpDetailsTbl()!=null){
					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				java.util.Date resultDate =	new java.util.Date(System.currentTimeMillis());
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDate(resultDate);
				bean.setGeneratedTime(resultDate);
			 	
			 	ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(episodeId);
				EpisodePayerPlanTbl payer		=	util.getActivePayerPlanForPatient(patientId, episodeId);
				ArrayList<PatientPaymentApportionmentTbl> paylist		=	dao.getTPAWiseAmount(vo);
				Double dueAmt	=	0.00;
				if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
					dueAmt	=	Double.parseDouble(request.getParameter("totalDueAmt"));
				}
				
				boolean flag	=	false;
				String id		=	"";
				synchronized (this) {
					String patId= dao.getFinancialDischargedPatientId(request.getParameter("patientID"),request.getParameter("episodeID"));
					if(patId==null || patId.equals("")){ //for Financial Discharge Id
						id = util.getCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					 	if(id!=null && id!="") {//FD id
					 		bean.setFinancialDischargeId(id);
					 	}
					 	flag = dao.save(bean);
					 	if(flag){
					 		dao.closeEpisode(vo.getPatientID(),vo.getEpisodeID());
						 	dao.updateBedStatus(bedId);
					 	}
					}
				}
				
				//if patient is self
				if(payer!=null && payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006") || (paylist.size()==0)){
					Double totalAmount	=	0.00;
					Double totalDisAmt	=	0.00;
					
					if(ipPackHdrList!=null){
						ipdPackServiceList		=	util.getTotalIpdPackageService(ipPackHdrList);
					}
					ArrayList<EpisodeServiceRenderedTbl> serviceList 	= 	dao.selectFromDbForEpisodeRender(patientId,episodeId,ipdPackServiceList);
					if(flag){
						util.updateCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(EpisodeServiceRenderedTbl ep:serviceList){
							ep.setPaymentDrRefNo(id+"DR");
							totalAmount	=	totalAmount	+ (ep.getServicePrice()*ep.getConfirmedQty());
							totalDisAmt	=	totalDisAmt	+ ep.getDisByService();
							if(dueAmt>0){
								ep.setAuthorizeFlag((byte)1);
								ep.setAuthorizeDate(resultDate);
								ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
							}
							util.update(ep);
						}
						
						if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
							if(dueAmt>0){
								PaymentDAO	dao	=	 new PaymentDAO();
								String authId		=	dao.insertIntoDb1(user);
								if(authId!=null && !authId.equals("")){
									AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
									authHeader.setAuthorizeHeaderId(authId);
									authHeader.setPatientDetailsTbl(pat);
									authHeader.setEpisodeDetailsTbl(episode);
									authHeader.setAuthorizeAmount(dueAmt);
									authHeader.setAuthorizeDate(resultDate);
									authHeader.setAuthorizeTime(resultDate);
									if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
										authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
									}
									if(request.getParameter("dueRemark")!=null && !request.getParameter("dueRemark").equals("")){
										authHeader.setRemark(request.getParameter("dueRemark"));
									}
									util.update(authHeader);
								}
							}
						}
						
						request.setAttribute("status","Financial Discharge Done Successfully");
						request.setAttribute("patId",patientId); 
                        request.setAttribute("epId", episodeId);
                      //for bill generation code
                        
        				if(flag){
        					paymentfull		=	dao.checkfullpayment(bean);
        					if(paymentfull == 0)
        					{
        						payBean = new PatientPaymentHeaderTbl();
        						payBean.setPatientDetailsTbl(pat);
        						payBean.setEpisodeDetailsTbl(episode);
        						if(request.getParameter("billAmount")!= null && !request.getParameter("billAmount").equals("")){
        							payBean.setTotalBillAmount(Double.parseDouble(request.getParameter("billAmount")));
        						}else{
        							payBean.setTotalBillAmount(0.00);
        						}
        						payBean.setAmountReceived(0.00);
        						payBean.setGeneratedBy(genBy);
        						payBean.setGeneratedDate(resultDate);
        						payBean.setGenerateTime(resultDate);
        						
        						if(request.getParameter("patPaidAmt")!= null && !request.getParameter("patPaidAmt").equals("")){
        							payBean.setAmountReceived(Double.parseDouble(request.getParameter("patPaidAmt")));
        						}else{
        							payBean.setAmountReceived(0.00);
        						}
        						
        						if(request.getParameter("tpa1uAmt1")!= null && !request.getParameter("tpa1uAmt1").equals("")){
        							payBean.setTotalPatientAmount(Double.parseDouble(request.getParameter("tpa1uAmt1")));
        						}else{
        							payBean.setTotalPatientAmount(0.00);
        						}
        						
        						if(request.getParameter("tpa1uAmt2")!= null && !request.getParameter("tpa1uAmt2").equals("")){
        							payBean.setTotalPayerAmount(Double.parseDouble(request.getParameter("tpa1uAmt2")));
        						}else{
        							payBean.setTotalPayerAmount(0.00);
        						}
        						
        						
        						if(payer!=null){
        							if(payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
        								payerType = "CASH";
        							}else if(payer.getMasterPayerInsuranceTbl()!= null && !payer.getMasterPayerInsuranceTbl().equals("")){
        								payerType = payer.getMasterPayerInsuranceTbl().getPayerInsuranceDesc();
        							}else{
        								payerType = payer.getMsCustomerSpTbl().getName1();
        							}
        						}
        						invoice = dao.insertBill( payBean, user, payerType);
        					}
        				}
        				
                        if(flag){
                        	return mapping.findForward("inPatBilling");
                        }
					}else{
						request.setAttribute("status","Financial Discharge Failed");
					}
					
				}else{//tpa patients
					if(flag){
						util.updateCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(PatientPaymentApportionmentTbl pay:paylist){
							if(pay.getEpisodeServiceRenderedTbl()!=null){
								EpisodeServiceRenderedTbl ep	=	 pay.getEpisodeServiceRenderedTbl();
								ep.setPaymentDrRefNo(id+"DR");
								ep.setPayerPaymentDrRefNo(id+"PayerDR");
								if(dueAmt>0){
									ep.setAuthorizeFlag((byte)1);
									ep.setAuthorizeDate(resultDate);
									ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								util.update(ep);
							}
						}
						
						//for Authorized Amount
							if(dueAmt>0){
								AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
									//authHeader.setAuthorizeHeaderId(authId);
									authHeader.setPatientDetailsTbl(pat);
									authHeader.setEpisodeDetailsTbl(episode);
									authHeader.setAuthorizeAmount(dueAmt);
									authHeader.setAuthorizeDate(resultDate);
									authHeader.setAuthorizeTime(resultDate);
									if(request.getParameter("isAddPayerAmtToDueAmt")!=null && !request.getParameter("isAddPayerAmtToDueAmt").equals("")){
										authHeader.setIsAddedPayerAmtToDueAmt((byte)1);
										}else{
										authHeader.setIsAddedPayerAmtToDueAmt((byte)0);
									}
									if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
										authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
									}
									
									String authId =util.getCurrentRunningNumberForEpisodeCreation(2294,year,user.getMasterServiceEntityTbl().getServiceEntityId());
									if(authId!=null && !authId.equals("")){ 
										 authHeader.setAuthorizeHeaderId(authId);
										 util.save(authHeader); 
										 util.updateCurrentRunningNumberForEpisode(2294,year,user.getMasterServiceEntityTbl().getServiceEntityId(),authId); 
									}
								}
						
						
						
						request.setAttribute("status","Financial Discharge Done Successfully");
						
						patientPayerList =  dao.getPatientAndPayerAmount(patientId,episodeId);
						if(patientPayerList != null && patientPayerList.size()>0){
							Iterator itr = patientPayerList.iterator();
							while(itr.hasNext()){
								Object[] obj = (Object[])itr.next();
								payerContribution = Double.parseDouble(obj[1].toString());
							}
						}
						
						if(flag){
					 		TurnArndPayrBillSubmitTbl turnSubmission	=	new TurnArndPayrBillSubmitTbl();
					 		MsCustomerSpTbl	msCustSp	=	null;
					 		if(payer.getMsCustomerSpTbl()!=null){
					 			msCustSp	=	new MsCustomerSpTbl();
					 			msCustSp.setCustomerSpCode(payer.getMsCustomerSpTbl().getCustomerSpCode());
					 			turnSubmission.setMsCustomerSpTbl(msCustSp);
					 		}
					 		turnSubmission.setEpisodeDetailsTbl(episode);
					 		turnSubmission.setPatientDetailsTbl(pat);
					 		turnSubmission.setFinancialDischargeTbl(bean);
					 		turnSubmission.setStatus("not submitted");
					 		turnSubmission.setAmount(payerContribution);
					 		util.save(turnSubmission);
						}
						
						request.setAttribute("patId",patientId); 
                        request.setAttribute("epId", episodeId);
                        
                        //for bill generation code
                        if(flag){
        					paymentfull		=	dao.checkfullpayment(bean);
        					if(paymentfull == 0)
        					{
        						payBean = new PatientPaymentHeaderTbl();
        						payBean.setPatientDetailsTbl(pat);
        						payBean.setEpisodeDetailsTbl(episode);
        						if(request.getParameter("billAmount")!= null && !request.getParameter("billAmount").equals("")){
        							payBean.setTotalBillAmount(Double.parseDouble(request.getParameter("billAmount")));
        						}else{
        							payBean.setTotalBillAmount(0.00);
        						}
        						payBean.setAmountReceived(0.00);
        						payBean.setGeneratedBy(genBy);
        						payBean.setGeneratedDate(resultDate);
        						payBean.setGenerateTime(resultDate);
        						
        						if(request.getParameter("patPaidAmt")!= null && !request.getParameter("patPaidAmt").equals("")){
        							payBean.setAmountReceived(Double.parseDouble(request.getParameter("patPaidAmt")));
        						}else{
        							payBean.setAmountReceived(0.00);
        						}
        						
        						if(request.getParameter("tpa1uAmt1")!= null && !request.getParameter("tpa1uAmt1").equals("")){
        							payBean.setTotalPatientAmount(Double.parseDouble(request.getParameter("tpa1uAmt1")));
        						}else{
        							payBean.setTotalPatientAmount(0.00);
        						}
        						
        						if(request.getParameter("tpa1uAmt2")!= null && !request.getParameter("tpa1uAmt2").equals("")){
        							payBean.setTotalPayerAmount(Double.parseDouble(request.getParameter("tpa1uAmt2")));
        						}else{
        							payBean.setTotalPayerAmount(0.00);
        						}
        						
        						if(payer!=null){
        							if(payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
        								payerType = "CASH";
        							}else if(payer.getMasterPayerInsuranceTbl()!= null && !payer.getMasterPayerInsuranceTbl().equals("")){
        								payerType = payer.getMasterPayerInsuranceTbl().getPayerInsuranceDesc();
        							}else{
        								payerType = payer.getMsCustomerSpTbl().getName1();
        							}
        						}
        						invoice = dao.insertBill( payBean, user, payerType);
        					}
        					
        				}
						
                        if(flag){
                        	return mapping.findForward("inPatBilling");
                        }
					}else{
						request.setAttribute("status","Financial Discharge Failed");
					}
				}
				
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward confirmDischarge1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		ArrayList<EpisodeServiceRenderedTbl> ipdPackServiceList=new ArrayList<EpisodeServiceRenderedTbl>();
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				FinancialDischargeOutputVO vo = (FinancialDischargeOutputVO)form;
				FinancialDischargeTbl bean = new FinancialDischargeTbl();
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl episode 	=	new EpisodeDetailsTbl();
				String patientId			=	"";
				String episodeId			=	"";
				if(vo.getPatientID()!=null && !vo.getPatientID().equals("")){
					pat.setPatientId(vo.getPatientID());
					bean.setPatientDetailsTbl(pat);
					patientId	=	vo.getPatientID();
				}
				if(vo.getEpisodeID()!=null && !vo.getEpisodeID().equals("")){
					episode.setEpisodeId(vo.getEpisodeID());
					bean.setEpisodeDetailsTbl(episode);
					
					episodeId	=	vo.getEpisodeID();
				}
				bean.setIsFinancialDischarge(true);
				
				HttpSession session			=	request.getSession(false);
			 	int year = Calendar.getInstance().get(Calendar.YEAR);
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
			 	Date date=new Date();
			 	Calendar cal = Calendar.getInstance();
			 	cal.getTime();
			 	bean.setGeneratedBy(genBy);
			 	bean.setGeneratedDate(date);
			 	bean.setGeneratedTime(cal.getTime());
			 	Integer patCategoryId				=	dao.getPatientCategory(patientId);
			 	//sudhakar
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultDate 			=	new java.util.Date(serverTime);
				
				ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList = dao.getIpdPackageHdrList(episodeId);
				EpisodePayerPlanTbl payer		=	util.getActivePayerPlanForPatient(patientId, episodeId);
				ArrayList<PatientPaymentApportionmentTbl> paylist		=	dao.getTPAWiseAmount(vo);
				Double dueAmt = 0.00;
				if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
					dueAmt	=	Double.parseDouble(request.getParameter("totalDueAmt"));
				}
				//if patient is self
				if(payer!=null && payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006") || (paylist.size()==0)){
					String invoiceNo	=	"";
					Double totalAmount	=	0.00;
					Double totalDisAmt	=	0.00;
					
					if(ipPackHdrList!=null){
						ipdPackServiceList		=	util.getTotalIpdPackageService(ipPackHdrList);
					}
					ArrayList<EpisodeServiceRenderedTbl> serviceList 	= 	dao.selectFromDbForEpisodeRender(patientId,episodeId,ipdPackServiceList);
				 	String id = util.getCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				 	if(id!=null && id!="") {
				 		bean.setFinancialDischargeId(id);
				 	}
					boolean flag = util.save(bean);
					if(flag){
						util.updateCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(EpisodeServiceRenderedTbl ep:serviceList){
							ep.setPaymentDrRefNo(id+"DR");
							totalAmount	=	totalAmount	+ (ep.getServicePrice()*ep.getConfirmedQty());
							totalDisAmt	=	totalDisAmt	+ ep.getDisByService();
							if(dueAmt>0){
								ep.setAuthorizeFlag((byte)1);
								ep.setAuthorizeDate(resultDate);
								ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
							}
							util.update(ep);
						}
						dao.closeEpisode(vo.getPatientID(),vo.getEpisodeID());
						if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
							if(dueAmt>0){
								PaymentDAO	dao	=	 new PaymentDAO();
								String authId		=	dao.insertIntoDb1(user);
								if(authId!=null && !authId.equals("")){
									AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
									authHeader.setAuthorizeHeaderId(authId);
									authHeader.setPatientDetailsTbl(pat);
									authHeader.setEpisodeDetailsTbl(episode);
									authHeader.setAuthorizeAmount(dueAmt);
									authHeader.setAuthorizeDate(resultDate);
									authHeader.setAuthorizeTime(resultDate);
									if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
										authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
									}
									util.update(authHeader);
								}
							}
						}
						request.setAttribute("status","Financial Discharge Done Successfully");
					}else{
						request.setAttribute("status","Financial Discharge Failed");
					}
					ArrayList<PaymentInvoiceVO>	drList	=	new ArrayList();
					for(EpisodeServiceRenderedTbl ep:serviceList){
						PaymentInvoiceVO	paymentVO1	=	new PaymentInvoiceVO();
						PaymentInvoiceVO	paymentVO2	=	new PaymentInvoiceVO();
						double serviceprice	=	ep.getServicePrice();
						double quantity		=	ep.getConfirmedQty();
						double netprice		=	serviceprice*quantity;
					
						if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){//for bed charges
							paymentVO1.setPatientId(patientId);
							paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							paymentVO1.setGenerateDate(resultDate);
							paymentVO1.setUnAuthAmount(totalAmount);//sum all unauthorized line items
							paymentVO1.setDisAmount(totalDisAmt);
							paymentVO1.setPatientCategoryCode(patCategoryId);
							paymentVO1.setUniqueId(id+"DR");
							paymentVO1.setEpisodeId(episodeId);
							paymentVO1.setUserName(genBy);
							//table items
							String materialServiceId	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							String pcenter		=	payDao.getProfitCenter(materialServiceId);
							String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
							paymentVO1.setProfitCenterByItem(pcenter);
							paymentVO1.setDeptDesc(deptDesc);
							if(ep.getLuxuryTaxAmount()!=null){
								paymentVO1.setItemAmount(netprice-ep.getLuxuryTaxAmount());//bed charges without luxury amount
							}else{
								paymentVO1.setItemAmount(netprice);//luxury tax zero
							}
							paymentVO1.setDisByService(ep.getDisByService());
							paymentVO1.setMaterialId(materialServiceId);
							drList.add(paymentVO1);
							
							//luxury tax
							if(ep.getLuxuryTaxAmount()!=null && ep.getLuxuryTaxAmount() > 0){
								paymentVO2.setPatientId(patientId);
								paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								paymentVO2.setGenerateDate(resultDate);
								paymentVO2.setUnAuthAmount(totalAmount);//sum all unauthorized line items
								paymentVO2.setDisAmount(totalDisAmt);
								paymentVO2.setPatientCategoryCode(patCategoryId);
								paymentVO2.setUniqueId(id+"DR");
								paymentVO2.setEpisodeId(episodeId);
								paymentVO2.setUserName(genBy);
								String pcenter1		=	payDao.getProfitCenter(materialServiceId);
								String deptDesc1		=	payDao.getDepartmentDesc(materialServiceId);
								paymentVO2.setProfitCenterByItem(pcenter1);
								paymentVO2.setDeptDesc(deptDesc1);
								paymentVO2.setItemAmount(ep.getLuxuryTaxAmount());//luxury tax amount
								paymentVO2.setDisByService(0.00);//discount zero for luxury tax
								paymentVO2.setLuxuryTaxGlAccount(util.getLuxuryGlAccount());//luxury tax glAccount
								paymentVO2.setMaterialId(materialServiceId);
								drList.add(paymentVO2);
							}
						}else{
							paymentVO1.setPatientId(patientId);
							paymentVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							paymentVO1.setGenerateDate(resultDate);
							paymentVO1.setUnAuthAmount(totalAmount);//sum all unauthorized line items
							paymentVO1.setDisAmount(totalDisAmt);
							paymentVO1.setPatientCategoryCode(patCategoryId);
							paymentVO1.setUniqueId(id+"DR");
							paymentVO1.setEpisodeId(episodeId);
							paymentVO1.setUserName(genBy);
							//table items
							String materialServiceId	=	ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
							String pcenter		=	payDao.getProfitCenter(materialServiceId);
							String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
							paymentVO1.setProfitCenterByItem(pcenter);
							paymentVO1.setDeptDesc(deptDesc);
							paymentVO1.setItemAmount(netprice);
							paymentVO1.setDisByService(ep.getDisByService());
							paymentVO1.setMaterialId(materialServiceId);
							if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DMOC000001")){//DMO charges
								paymentVO1.setLuxuryTaxGlAccount(util.getDmoChargesGlAccount());//DMO charges glAccount 
							}
							if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("ADMC000001")){//Admission  charges
								paymentVO1.setLuxuryTaxGlAccount(util.getAdmissionChargesGlAccount());//Admission Charges glAccount 
							}
							if(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("EMRC000001")){//Electronic medical record  charges
								paymentVO1.setLuxuryTaxGlAccount(util.getEmrChargesGlAccount());//Electronic medical record glAccount 
							}
							if(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals("166")){//Pharmacy  charges
								paymentVO1.setLuxuryTaxGlAccount(util.getIpdPharmacyGlAccount());////Pharmacy glAccount 
							}
							drList.add(paymentVO1);
						}
					}
					for(EpisodeServiceRenderedTbl ep:serviceList){
						if(invoiceNo!=null && !invoiceNo.equals("") && invoiceNo.length()>=10){
							ep.setPaymentDrRefNo(id+"DR");
							ep.setInvoiceSpNo(year+"_"+id);
							if(dueAmt>0){
								ep.setAuthorizeFlag((byte)1);
								ep.setAuthorizeDate(resultDate);
								ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
							}
							util.update(ep);
						}
					}
				}else{//tpa patients
					String id = util.getCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				 	if(id!=null && id!="") {
				 			bean.setFinancialDischargeId(id);
				 	}
					boolean flag = util.save(bean);
					if(flag){
						util.updateCurrentRunningNumber(1061,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(PatientPaymentApportionmentTbl pay:paylist){
							if(pay.getEpisodeServiceRenderedTbl()!=null){
								EpisodeServiceRenderedTbl ep	=	 pay.getEpisodeServiceRenderedTbl();
								ep.setPaymentDrRefNo(id+"DR");
								ep.setPayerPaymentDrRefNo(id+"PayerDR");
								if(dueAmt>0){
									ep.setAuthorizeFlag((byte)1);
									ep.setAuthorizeDate(resultDate);
									ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								util.update(ep);
							}
						}
						if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
							dueAmt	=	Double.parseDouble(request.getParameter("totalDueAmt"));
							if(dueAmt>0){
								PaymentDAO	dao	=	 new PaymentDAO();
								String authId		=	dao.insertIntoDb1(user);
								if(authId!=null && !authId.equals("")){
									AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
									authHeader.setAuthorizeHeaderId(authId);
									authHeader.setPatientDetailsTbl(pat);
									authHeader.setEpisodeDetailsTbl(episode);
									authHeader.setAuthorizeAmount(dueAmt);
									authHeader.setAuthorizeDate(resultDate);
									authHeader.setAuthorizeTime(resultDate);
									if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
										authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
									}
									util.update(authHeader);
								}
							}
						}
						dao.closeEpisode(vo.getPatientID(),vo.getEpisodeID());
						request.setAttribute("status","Financial Discharge Done Successfully");
					}else{
						request.setAttribute("status","Financial Discharge Failed");
					}
					ArrayList patientList	=	new ArrayList();
					ArrayList payerList	=	new ArrayList();
					PaymentInvoiceVO patientVO=null;
					PaymentInvoiceVO patientVO1=null;
					PaymentInvoiceVO payerVO=null;
					PaymentInvoiceVO payerVO1=null;
					for(PatientPaymentApportionmentTbl pay:paylist){
						String materialServiceId=	pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
						String pcenter		=	payDao.getProfitCenter(materialServiceId);
						String deptDesc		=	payDao.getDepartmentDesc(materialServiceId);
						//added for patient
						patientVO 	=	new PaymentInvoiceVO();
						patientVO1	=	new PaymentInvoiceVO();
						if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
							Double netAmount	=	pay.getEpisodeServiceRenderedTbl().getServicePrice()*pay.getEpisodeServiceRenderedTbl().getConfirmedQty();
							Double percentage	=	(pay.getPatientContribution()/netAmount);
							Double patLuxuryAmt	=	0.00;
							if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null){
								 patLuxuryAmt	=	pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()*percentage;
							}
							patientVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
							patientVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							patientVO.setGenerateDate(resultDate);
							patientVO.setUnAuthAmount(pay.getTotalPatientAmount());//sum all unauthorized line items
							patientVO.setDisAmount(pay.getTotalDiscountAmount());
							patientVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
							patientVO.setUniqueId(id+"DR");
							patientVO.setEpisodeId(episodeId);
							patientVO.setUserName(genBy);
							//table items
							patientVO.setProfitCenterByItem(pcenter);
							patientVO.setDeptDesc(deptDesc);
							patientVO.setItemAmount(pay.getPatientContribution() - patLuxuryAmt);//bed charges without luxury amount
							patientVO.setDisByService(pay.getDiscountAmount());
							patientVO.setMaterialId(materialServiceId);
							patientList.add(patientVO);
							//luxury tax
							if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null && pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount() > 0){
								patientVO1.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								patientVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								patientVO1.setGenerateDate(resultDate);
								patientVO1.setUnAuthAmount(pay.getTotalPatientAmount());//sum all unauthorized line items
								patientVO1.setDisAmount(pay.getTotalDiscountAmount());
								patientVO1.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								patientVO1.setUniqueId(id+"DR");
								patientVO1.setEpisodeId(episodeId);
								patientVO1.setUserName(genBy);
								//table items
								patientVO1.setProfitCenterByItem(pcenter);
								patientVO1.setDeptDesc(deptDesc);
								patientVO1.setDisByService(0.00);//discount zero for luxury tax
								patientVO1.setLuxuryTaxGlAccount(util.getLuxuryGlAccount());//luxury tax glAccount
								patientVO1.setItemAmount(patLuxuryAmt);//luxury tax amount for patient contribution
								patientVO1.setMaterialId(materialServiceId);
								patientList.add(patientVO1);
							}
						}else{
							patientVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
							patientVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							patientVO.setGenerateDate(resultDate);
							patientVO.setUnAuthAmount(pay.getTotalPatientAmount());//sum all unauthorized line items
							patientVO.setDisAmount(pay.getTotalDiscountAmount());
							patientVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
							patientVO.setUniqueId(id+"DR");
							patientVO.setEpisodeId(episodeId);
							patientVO.setUserName(genBy);
							//table items
							patientVO.setProfitCenterByItem(pcenter);
							patientVO.setDeptDesc(deptDesc);
							patientVO.setItemAmount(pay.getPatientContribution());
							patientVO.setDisByService(pay.getDiscountAmount());
							patientVO.setMaterialId(materialServiceId);
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DMOC000001")){//DMO charges
								patientVO.setLuxuryTaxGlAccount(util.getDmoChargesGlAccount());//DMO charges glAccount 
							}
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("ADMC000001")){//Admission  charges
								patientVO.setLuxuryTaxGlAccount(util.getAdmissionChargesGlAccount());//Admission Charges glAccount 
							}
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("EMRC000001")){//Electronic medical record  charges
								patientVO.setLuxuryTaxGlAccount(util.getEmrChargesGlAccount());//Electronic medical record glAccount 
							}
							if(pay.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals("166")){//Pharmacy  charges
								patientVO.setLuxuryTaxGlAccount(util.getIpdPharmacyGlAccount());////Pharmacy glAccount 
							}
							patientList.add(patientVO);
						}
						//for payer
						payerVO=new PaymentInvoiceVO();
						payerVO1=new PaymentInvoiceVO();
						if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
							Double netAmount1		=	pay.getEpisodeServiceRenderedTbl().getServicePrice()*pay.getEpisodeServiceRenderedTbl().getQuantity();
							Double percentage1		=	(pay.getTpa1Contribution()/netAmount1);
							Double payerLuxuryAmt	=	0.00;
							if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null){
								payerLuxuryAmt	=	pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()*percentage1;
							}
							payerVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
							payerVO.setCorporateId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
							payerVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							payerVO.setGenerateDate(resultDate);
							payerVO.setUnAuthAmount(pay.getTotalPayerAmount());//sum all unauthorized line items
							payerVO.setDisAmount(0.00);
							payerVO.setPaymentType("IPCR");
							payerVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
							payerVO.setUniqueId(id+"PayerDR");
							payerVO.setEpisodeId(episodeId);
							payerVO.setUserName(genBy);
							//table items
							payerVO.setProfitCenterByItem(pcenter);
							payerVO.setDeptDesc(deptDesc);
							payerVO.setItemAmount(pay.getTpa1Contribution() - payerLuxuryAmt);//bed charges without luxury amount
							payerVO.setDisByService(0.00);
							payerVO.setMaterialId(materialServiceId);
							payerList.add(payerVO);
							//luxury tax
							if(pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null && pay.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount() > 0){
								payerVO1.setPatientId(pay.getPatientDetailsTbl().getPatientId());
								payerVO1.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
								payerVO1.setCorporateId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
								payerVO1.setGenerateDate(resultDate);
								payerVO1.setUnAuthAmount(pay.getTotalPayerAmount());
								payerVO1.setDisAmount(0.00);
								payerVO1.setPaymentType("IPCR");
								payerVO1.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
								payerVO1.setUniqueId(id+"PayerDR");
								payerVO1.setEpisodeId(episodeId);
								payerVO1.setUserName(genBy);
								//table items
								payerVO1.setProfitCenterByItem(pcenter);
								payerVO1.setDeptDesc(deptDesc);
								payerVO1.setItemAmount(payerLuxuryAmt);//luxury tax amount
								payerVO1.setDisByService(0.00);//discount zero for luxury tax
								payerVO1.setLuxuryTaxGlAccount(util.getLuxuryGlAccount());//luxury tax glAccount
								payerVO1.setMaterialId(materialServiceId);
								payerList.add(payerVO1);
							}
						}else{
							payerVO.setPatientId(pay.getPatientDetailsTbl().getPatientId());
							payerVO.setCorporateId(pay.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode());
							payerVO.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
							payerVO.setGenerateDate(resultDate);
							payerVO.setUnAuthAmount(pay.getTotalPayerAmount());//sum all unauthorized line items
							payerVO.setDisAmount(0.00);
							payerVO.setPaymentType("IPCR");
							payerVO.setPatientCategoryCode(pay.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
							payerVO.setUniqueId(id+"PayerDR");
							payerVO.setEpisodeId(episodeId);
							payerVO.setUserName(genBy);
							//table items
							payerVO.setProfitCenterByItem(pcenter);
							payerVO.setDeptDesc(deptDesc);
							payerVO.setItemAmount(pay.getTpa1Contribution());
							payerVO.setDisByService(0.00);
							payerVO.setMaterialId(materialServiceId);
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("DMOC000001")){//DMO charges
								payerVO.setLuxuryTaxGlAccount(util.getDmoChargesGlAccount());//DMO charges glAccount 
							}
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("ADMC000001")){//Admission  charges
								payerVO.setLuxuryTaxGlAccount(util.getAdmissionChargesGlAccount());//Admission Charges glAccount 
							}
							if(pay.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("EMRC000001")){//Electronic medical record  charges
								payerVO.setLuxuryTaxGlAccount(util.getEmrChargesGlAccount());//Electronic medical record glAccount 
							}
							payerList.add(payerVO);
						}
					}
					
					String patienInvoiceNo="";
					String payerInvoiceNo="";
					for(PatientPaymentApportionmentTbl pay:paylist){
						if(pay.getEpisodeServiceRenderedTbl()!=null){
							EpisodeServiceRenderedTbl ep	=	pay.getEpisodeServiceRenderedTbl();
							ep.setPaymentDrRefNo(id+"DR");
							ep.setPayerPaymentDrRefNo(id+"PayerDR");
							if(patienInvoiceNo!=null && patienInvoiceNo.length()>=10){
								ep.setInvoiceSpNo(year+"_"+id);
							}
							if(payerInvoiceNo!=null && payerInvoiceNo.length()>=10){
								ep.setPayerInvoiceSpNo(year+"_"+id);
							}
							if(dueAmt>0){
								ep.setAuthorizeFlag((byte)1);
								ep.setAuthorizeDate(resultDate);
								ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
							}
							util.update(ep);
						}
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}

	// Financial Discharge WorkList
	
	/**
	 * Search Financial Discharge WorkList Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward searchFinancialDischargeWorkList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String fromDate1="";
		String toDate1="";
		Date fromDate	=	 null;
		Date toDate		=	null;
		
		if(request.getParameter("fromDate")!=null){
			fromDate1	=	request.getParameter("fromDate");
		}
		if(request.getParameter("toDate")!=null){
			toDate1	=	request.getParameter("toDate");
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
    		fromDate			=	util.convertStringToDateFormat(fromDate1);
    	}
    	if(toDate1 != null && !toDate1.equals("")) {
    		toDate				=	util.convertStringToDateFormat(toDate1);
    	}
		Collection<FinancialDischargeWorkListVO> list	=	new ArrayList<FinancialDischargeWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFinancialDischargeWorkList(fromDate,toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(FinancialDischargeWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getMedicalDischargeId()));	
				row.add(new JsonPrimitive(ed.getPatientId()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				row.add(new JsonPrimitive(ed.getEpisodeType()));
				row.add(new JsonPrimitive(ed.getPatientName()));
				row.add(new JsonPrimitive(sdf.format(ed.getAdmissionDate())));
				row.add(new JsonPrimitive(sdf.format(ed.getDischargeDate())));
				row.add(new JsonPrimitive(ed.getNursingStation()+"/"+ed.getRateType()+"/"+ed.getBedNumber()));
				row.add(new JsonPrimitive(ed.getPayerName()));
				row.add(new JsonPrimitive(ed.getGeneratedBy()));
				row.add(new JsonPrimitive(TimeDiff.getTime(new Date(System.currentTimeMillis()), ed.getDischargeDate())));
				row.add(new JsonPrimitive(ed.getStatus()));
				
				data.add(row);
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
	
	/**
	 * Search Financial Discharge WorkList Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward searchFinancialDischargeWorkListForCashier(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String fromDate1="";
		String toDate1="";
		Date fromDate	=	 null;
		Date toDate		=	null;
		
		if(request.getParameter("fromDate")!=null){
			fromDate1	=	request.getParameter("fromDate");
		}
		if(request.getParameter("toDate")!=null){
			toDate1	=	request.getParameter("toDate");
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
    		fromDate			=	util.convertStringToDateFormat(fromDate1);
    	}
    	if(toDate1 != null && !toDate1.equals("")) {
    		toDate				=	util.convertStringToDateFormat(toDate1);
    	}
		Collection<FinancialDischargeWorkListVO> list	=	new ArrayList<FinancialDischargeWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFinancialDischargeWorkListForCashier(fromDate,toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(FinancialDischargeWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getMedicalDischargeId()));	
				row.add(new JsonPrimitive(ed.getPatientId()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				row.add(new JsonPrimitive(ed.getEpisodeType()));
				row.add(new JsonPrimitive(ed.getPatientName()));
				row.add(new JsonPrimitive(sdf.format(ed.getAdmissionDate())));
				row.add(new JsonPrimitive(sdf.format(ed.getDischargeDate())));
				row.add(new JsonPrimitive(ed.getNursingStation()+"/"+ed.getRateType()+"/"+ed.getBedNumber()));
				row.add(new JsonPrimitive(ed.getPayerName()));
				row.add(new JsonPrimitive(ed.getGeneratedBy()));
				row.add(new JsonPrimitive(TimeDiff.getTime(new Date(System.currentTimeMillis()), ed.getDischargeDate())));
				row.add(new JsonPrimitive(ed.getStatus()));
				
				data.add(row);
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
	
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		request.setAttribute("servicesListBean",null);
		request.setAttribute("servicesList",null);
		return mapping.findForward("success");
	}
	
	public ActionForward financeRedirect(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String success								=	"success";
		try{
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				String patientId					=	request.getParameter("patientId");
				request.setAttribute("patientId",patientId);
				request.setAttribute("episodeId",request.getParameter("episodeId"));
				success								= 	"finRedirect";
			}else{
				request.setAttribute("Message","Please select patientId for Financial discharge");
				success								=	"success";
			}
		}catch(Exception e){
			log.error(e);
		}	
		return mapping.findForward(success);
	}
	
	public ActionForward updateStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String id = request.getParameter("id");
			String value = request.getParameter("value");
			HttpSession session=request.getSession(false);
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			MedicalDischargeDetailsTbl med=new MedicalDischargeDetailsTbl();
			med.setDischargeId(id);
			TurnAroundDischargeTbl turn				=	new TurnAroundDischargeTbl();
			turn.setStatus(value);
			turn.setGeneratedDate(new Date(System.currentTimeMillis()));
			turn.setMedicalDischargeDetailsTbl(med);
			turn.setGeneratedTime(new Date(System.currentTimeMillis()));
			turn.setUserProfilesTbl(user);
			util.save(turn);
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
			dao.updateStatus(id,value,genBy);
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(value);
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
	
}