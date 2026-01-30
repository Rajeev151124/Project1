package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.AuthorizeDetailsTbl;
import com.cgsl.neura.bean.AuthorizeHeaderTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeDocumentsUploadTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDistrictTbl;
import com.cgsl.neura.bean.MasterErAccompanyTbl;
import com.cgsl.neura.bean.MasterErDisasterTypeTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterPayerInsuranceTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MasterReasonForVisitTbl;
import com.cgsl.neura.bean.MasterReferralSourceTbl;
import com.cgsl.neura.bean.MasterRelationTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterVisitTypeTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.MsUnitTbl;
import com.cgsl.neura.bean.MultiModePaymentDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.PaymentServiceDetailsTbl;
import com.cgsl.neura.bean.PermanentAddressTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.TurnAroundNurseTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.utility.EntityWithPageCount;
//import com.cgsl.neura.utility.JCOUtility;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes","static-access"})
public class OPAdmissionDBAction extends DispatchAction {
	
	EpisodeDAO dao     			=   new EpisodeDAO();
	OPAdmissionDAO opdao        =   new OPAdmissionDAO();
	PaymentDAO pdao									=	new PaymentDAO();
	
	Utility	util				=	new Utility();
	UtilityDAO utilDao 			= 	UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(OPAdmissionDBAction.class);
	DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
	DateFormat timeFormatter	=	new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfdate	=	new SimpleDateFormat("dd/MM/yyyy");
	LabRadiologyXmlCreator labRad	=	new LabRadiologyXmlCreator();
	/**
	 * To Create Episode
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward createEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		try{
			if(tp.isTokenValid(request,true)) {
				EpisodeDetailsTbl bean				=  	(EpisodeDetailsTbl) form;
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				MasterDepartmentTbl deptAttending	= 	null;
				MasterDepartmentTbl deptPrimary		= 	null;
				EmpDetailsTbl empAttending 			=	null;
				EmpDetailsTbl empPrimary 			=	null;
				MasterReferralSourceTbl refSource	=	null; 
				EmpDetailsTbl empReferralSource		=	null;
				String patientFullName				=	"";
				MasterRateTypeTbl rateType			=	null;
				ShedulingDetailsTbl schedule		=	null;
				MasterGenderTbl genddec             =   null;
				MsUnitTbl mut=null;
				String procedureId = "";
				String procDocId = ""; 
				String patientId = "";
				double payingAmt=0.00;
				String patientType="CASH";
				double opDiscountAmt=0.00;
				String opAuthorizedBy="";
				String opDiscountRemarks="";
				String opDiscount="";
				PaymentDetailsTbl pbean						=	new PaymentDetailsTbl();
				double amount								=	0.00;
				double outamt								=	0.00;
				String authId								=	"";
				EpisodeDetailsTbl edt=null;
				ArrayList list								=	new ArrayList();
				ArrayList payList 							= 	new ArrayList();
				ArrayList paySerList 						= 	new ArrayList();
				ArrayList serList1 							= 	new ArrayList();
				ArrayList serviceRenList 					=  	new ArrayList();
				ArrayList<Integer>   renderIdList			=	new ArrayList<Integer>();
				if(request.getParameter("opEpisodeId") != null && !request.getParameter("opEpisodeId").equals("")) {
					bean.setOpId(request.getParameter("opEpisodeId"));
				}else{
					bean.setOpId(null);
				}
				bean.setPatienGroup("rural");
				if(request.getParameter("schedulingId") != null && !request.getParameter("schedulingId").equals("")) {
					schedule 	=	new ShedulingDetailsTbl();
					schedule.setShedulingId(request.getParameter("schedulingId") );
				}
				bean.setShedulingDetailsTbl(schedule);
				if(request.getParameter("remarks") != null && !request.getParameter("remarks").equals("")) {
					bean.setRemarks(request.getParameter("remarks"));
				}
				if(request.getParameter("opDiscount") != null && !request.getParameter("opDiscount").equals("")) {
					opDiscount="1";
				}else{
					opDiscount="0";
				}
				if(request.getParameter("opPatdob")!=null && !request.getParameter("opPatdob").equals("")){
					Date converteddate=util.convertStringToDateFormat(request.getParameter("opPatdob"));
					pat.setDob(converteddate);
				}else{
					pat.setDob(null);
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("genderId")!=null && !request.getParameter("genderId").equals("")){
					genddec = new MasterGenderTbl();
					genddec.setGenderId(Integer.parseInt(request.getParameter("genderId")));
					pat.setMasterGenderTbl(genddec);
				}
				pat.setMasterGenderTbl(genddec);
				bean.setPatientDetailsTbl(pat);
				//permenant address
				boolean perFlag=false;
				PermanentAddressTbl paddress=new PermanentAddressTbl();
				MasterCountryTbl pcountry=null;
				MasterStateTbl pstate=null;
				MasterDistrictTbl pdistrict=null;
				//permanent address fields
				if(request.getParameter("permanentHouseNo")!=null && !request.getParameter("permanentHouseNo").equals("")){
					paddress.setPerHsno(request.getParameter("permanentHouseNo"));
					perFlag=true;
				}
				if(request.getParameter("permanentStreet")!=null && !request.getParameter("permanentStreet").equals("")){
					paddress.setPerStreet(request.getParameter("permanentStreet"));
					perFlag=true;
				}
				if(request.getParameter("permanentCity")!=null && !request.getParameter("permanentCity").equals("")){
					paddress.setPerCity(request.getParameter("permanentCity"));
					perFlag=true;
				}
				if(request.getParameter("permanentCountry")!=null && !request.getParameter("permanentCountry").equals("")){
					pcountry=new MasterCountryTbl();
					pcountry.setCountryId(Integer.parseInt(request.getParameter("permanentCountry")));
					perFlag=true;
				}
				paddress.setMasterCountryTbl(pcountry);
				if(request.getParameter("permanentState")!=null && !request.getParameter("permanentState").equals("")){
					pstate=new MasterStateTbl();
					pstate.setStateId(Integer.parseInt(request.getParameter("permanentState")));
					perFlag=true;
				}
				paddress.setMasterStateTbl(pstate);
				if(request.getParameter("permanentDistrict")!=null && !request.getParameter("permanentDistrict").equals("")){
					pdistrict=new MasterDistrictTbl();
					pdistrict.setDistrictId(Integer.parseInt(request.getParameter("permanentDistrict")));
					perFlag=true;
				}
				paddress.setMasterDistrictTbl(pdistrict);
				if(request.getParameter("permanentPinCode")!=null && !request.getParameter("permanentPinCode").equals("")){
					paddress.setPerPincode(request.getParameter("permanentPinCode"));
					perFlag=true;
				}
				if(request.getParameter("permanentPhoneNum")!=null && !request.getParameter("permanentPhoneNum").equals("")){
					paddress.setPerPhone(request.getParameter("permanentPhoneNum"));
					perFlag=true;
				}
				bean.setPatientDetailsTbl(pat);
				if(perFlag==true){
					pat.setIsPermanentAddress((byte)1);
				}else{
					pat.setIsPermanentAddress((byte)0);
				}				//Attending Doctor
				if(request.getParameter("deptIdAttending") != null && !request.getParameter("deptIdAttending").equals("")) {
					deptAttending 	=	new MasterDepartmentTbl();
					deptAttending.setDeptId(Integer.parseInt(request.getParameter("deptIdAttending") ));	
					
				}
				if(request.getParameter("consultingDoctorAttending") != null && !request.getParameter("consultingDoctorAttending").equals("")) {
					empAttending 		=	 new EmpDetailsTbl();
					empAttending.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
					String consultingDr="";
				   EmpDetailsTbl e=(EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", "", 0, Long.parseLong(request.getParameter("consultingDoctorAttending")));
				   if(e!=null){
					   consultingDr=  e.getFirstName()+" "+e.getLastName();
				      }
					pbean.setConsultingDr(consultingDr);
				}
				if(request.getParameter("units") != null && !request.getParameter("units").equals("")) {
					mut 		=	 new MsUnitTbl();
					mut.setUnitId(Integer.parseInt(request.getParameter("units")));
					bean.setMsUnitTbl(mut);
				}
				if(request.getParameter("departmentCat") != null && !request.getParameter("departmentCat").equals("")) {
					bean.setDeptCategory(request.getParameter("departmentCat"));
				}
				bean.setEmpDetailsTbl(empAttending);
				bean.setMasterDepartmentTbl(deptAttending);
				bean.setDeleteFlag((byte)0);
				//Primary Doctor
				if(request.getParameter("deptIdAttending") != null && !request.getParameter("deptIdAttending").equals("")) {
					deptPrimary 	=	new MasterDepartmentTbl();
					deptPrimary.setDeptId(Integer.parseInt(request.getParameter("deptIdAttending") ));
				}
				bean.setMasterDepartmentTblForPrimaryDoctor(deptPrimary);
				if(request.getParameter("consultingDoctorAttending") != null && !request.getParameter("consultingDoctorAttending").equals("")) {
					empPrimary 		=	 new EmpDetailsTbl();
					empPrimary.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
				}
				bean.setPrimaryEmpDetailsTbl(empPrimary);
				if(request.getParameter("patientName") != null && !request.getParameter("patientName").equals("")) {
					patientFullName	=	request.getParameter("patientName");
					
				}
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId=request.getParameter("patientId");
					pat.setPatientId(request.getParameter("patientId"));
					String patName="";
					PatientDetailsTbl p=(PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId",patientId,0,0l);
					if(p!=null){
						patName=p.getFirstName()+" "+p.getLastName();
					}
					pbean.setPatientName(patName);
					pbean.setPatientDetailsTbl(pat);
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("referrelSourceId") != null && !request.getParameter("referrelSourceId").equals("")) {
					refSource 	=	new MasterReferralSourceTbl();
					refSource.setReferralSourceId(Integer.parseInt(request.getParameter("referrelSourceId") ));
				}
				bean.setMasterReferralSourceTbl(refSource);
				if(request.getParameter("referrelSourceDocId") != null && !request.getParameter("referrelSourceDocId").equals("") && !request.getParameter("referrelSourceDocId").equals("1")) {
					empReferralSource 	=	new EmpDetailsTbl();
					empReferralSource.setEmployeeId(Long.parseLong(request.getParameter("referrelSourceDocId") ));
				}
				bean.setEmpDetailsTblReferralSourceDoctor(empReferralSource);
				pbean.setIpAddress(util.getClientIpAddress(request));
				if(request.getParameter("payingAmount")!=null && !request.getParameter("payingAmount").equals("")){
					payingAmt=Double.parseDouble(request.getParameter("payingAmount"));
					pbean.setTotalAmount(payingAmt);
				}
				if(request.getParameter("opDiscountAmt")!=null && !request.getParameter("opDiscountAmt").equals("")){
					opDiscountAmt=Double.parseDouble(request.getParameter("opDiscountAmt"));
				}
				if(request.getParameter("opAuthorizedBy")!=null && !request.getParameter("opAuthorizedBy").equals("")){
					opAuthorizedBy=request.getParameter("opAuthorizedBy");
				}
				if(request.getParameter("opDiscountRemarks")!=null && !request.getParameter("opDiscountRemarks").equals("")){
					opDiscountRemarks=request.getParameter("opDiscountRemarks");
				}
				if(request.getParameter("amount")!=null && !request.getParameter("amount").equals("")){
					amount=Double.parseDouble(request.getParameter("amount"));
				}
				if(request.getParameter("outamt")!=null && !request.getParameter("outamt").equals("")){
					outamt=Double.parseDouble(request.getParameter("outamt"));
				}
				if(request.getParameter("rateTypeIdEpisode") != null && !request.getParameter("rateTypeIdEpisode").equals("")) {
					rateType 	=	new MasterRateTypeTbl();
					rateType.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeIdEpisode") ));
				}
				MasterVisitTypeTbl visit	=	null;
				if(request.getParameter("visitId") != null && !request.getParameter("visitId").equals("")) {
					visit 		=	 new MasterVisitTypeTbl();
					visit.setVisitTypeId(Integer.parseInt(request.getParameter("visitId")));
				}
				bean.setMasterVisitTypeTbl(visit);
				
				MasterReasonForVisitTbl reason	=	null;
				if(request.getParameter("reasonForVisitId") != null && !request.getParameter("reasonForVisitId").equals("")) {
					reason 		=	 new MasterReasonForVisitTbl();
					reason.setReasonForVisitId(Integer.parseInt(request.getParameter("reasonForVisitId")));
				}
				bean.setMasterReasonForVisitTbl(reason);
				//bean.setPatientGroup("OPD-Rural");
				if(request.getParameter("visitDate") != null && !request.getParameter("visitDate").equals("")){
					bean.setErVisitDateTime(sdf.parse(request.getParameter("visitDate")));
				}
				bean.setIsVip((byte)0);
				HttpSession userSession	=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setGeneratedBy(genBy);
				Date date				=	new Date();
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				Calendar cal 			= 	Calendar.getInstance();
		    	bean.setGeneratedDate(date);
		    	bean.setGeneratedTime(cal.getTime());
		    	if(request.getParameter("tag") != null && request.getParameter("tag").equalsIgnoreCase("on")) {
		    		bean.setTag(true);
				} else {
					bean.setTag(false);
				}
				String epType			=	"opd";
				if(epType!=null && !epType.equals("")){
					bean.setEpisodeType("opd");
				}
				List previousPaymentList= new ArrayList();
				
				if(previousPaymentList.size()==0){
					//String id				=	"";
					String id				=	null;
					String orderId			=	"";	
					boolean epiCheckFlag	=   false; 
					boolean saveFlag		=	false;
					synchronized (this) {
						epiCheckFlag	=  	dao.checkAvailableEpisodeLatest(bean);
						if(epiCheckFlag) {
							
							if(epType.equals("opd")) {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(1004,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("ipd"))  {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(1005,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("hlck")) {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2222,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("emg"))  {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(1007,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("diag")) {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2223,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							} if(epType.equals("proc")) {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2224,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							}if(epType.equals("dac"))   {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2217,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							}
							if(epType.equals("rtd"))   {
								id 					= 	util.getCurrentRunningNumberForEpisodeCreation(2395,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							}
							bean.setEpisodeId(id);
							bean.setStatus("open");
							if(epType.equals("diag")){
								
							}
							if(id!=null && !id.equals("")){
								saveFlag		=	dao.save(bean);
								
								if(saveFlag) {
									if(!epType.equals("emg"))  {
										orderId 			= 	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
									}
									 
									if(epType.equals("opd")) {
										util.updateCurrentRunningNumberForEpisode(1004,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("ipd")) {
										util.updateCurrentRunningNumberForEpisode(1005,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("hlck")) {
										util.updateCurrentRunningNumberForEpisode(2222,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("emg")) {
										util.updateCurrentRunningNumberForEpisode(1007,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("diag")) {
										util.updateCurrentRunningNumberForEpisode(2223,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("proc")) {
										util.updateCurrentRunningNumberForEpisode(2224,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									} if(epType.equals("dac")) {
										util.updateCurrentRunningNumberForEpisode(2217,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									}
									if(epType.equals("rtd")) {
										util.updateCurrentRunningNumberForEpisode(2395,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									}
								}
							}else{
								request.setAttribute("status","Failed To Generate EncounterID");
								return mapping.findForward("success");	
							}
						}else{
							if(epType.equals("opd")) {
								request.setAttribute("status","Encounter is Already Open with the same doctor for this patient");
							}else{
								
								request.setAttribute("status","OP Encounter is Already Open for this patient");
							}
							return mapping.findForward("success");	
						}
					}
					int totRows			=	0;
					int qtyRows			=	0;
					if(saveFlag) {
						// Saving Payer Details			
						if(request.getParameter("payerTblLength")!=null && !request.getParameter("payerTblLength").equals("")) {
							totRows					=	Integer.parseInt(request.getParameter("payerTblLength"));
						}
						for(int i=1;i<=totRows;i++) {
							if(bean!=null && bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){
								EpisodePayerPlanTbl payerVO 			= 	new EpisodePayerPlanTbl();
								MasterRelationTbl mtlb					=   new MasterRelationTbl();
								MsCustomerSpTbl mpp 					= 	new MsCustomerSpTbl();
								mpp.setCustomerSpCode(request.getParameter("payerPlan"+i));
								payerVO.setMsCustomerSpTbl(mpp);
								
								MsCustomerSpTbl mpt 				= 	new MsCustomerSpTbl();
								mpt.setCustomerSpCode(request.getParameter("payerTarrif"+i));
								payerVO.setMsCustomerSpTblByTariff(mpt);
								
								MasterPayerInsuranceTbl ins		=	null;
								if(request.getParameter("insuranceComp"+i)!=null && !request.getParameter("insuranceComp"+i).equals("")){
									ins	=	new MasterPayerInsuranceTbl();
									ins.setPayerInsuranceCode(request.getParameter("insuranceComp"+i));
								}
								payerVO.setMasterPayerInsuranceTbl(ins);
								if(request.getParameter("customerGroup"+i)!=null && !request.getParameter("customerGroup"+i).equals("")){
									payerVO.setCustomerGroup(request.getParameter("customerGroup"+i));
								}else{
									payerVO.setCustomerGroup(null);
								}
								if(request.getParameter("policyNo"+i)!=null && !request.getParameter("policyNo"+i).equals("")){
									payerVO.setPolicyNo(request.getParameter("policyNo"+i));
								}else{
									payerVO.setPolicyNo("   ");
								}
								if(request.getParameter("rank"+i)!=null && !request.getParameter("rank"+i).equals("")){
									payerVO.setRank(request.getParameter("rank"+i));
								}
								if(request.getParameter("alNo"+i)!=null && !request.getParameter("alNo"+i).equals("")){
									payerVO.setAlNo(request.getParameter("alNo"+i));
								}
								//Added by varshini
								if(request.getParameter("claimIdNo"+i)!=null && !request.getParameter("claimIdNo"+i).equals("")){
									payerVO.setClaimIdNo(request.getParameter("claimIdNo"+i));
								}
								if(request.getParameter("referredBy"+i)!=null && !request.getParameter("referredBy"+i).equals("")){
									payerVO.setReferredBy(request.getParameter("referredBy"+i));
								}
								if(request.getParameter("employeeName"+i)!=null && !request.getParameter("employeeName"+i).equals("")){
									payerVO.setEmployeeName(request.getParameter("employeeName"+i));
								}
								if(request.getParameter("creditLimit"+i)!=null && !request.getParameter("creditLimit"+i).equals("")){
									payerVO.setCreditLimit(Double.parseDouble(request.getParameter("creditLimit"+i)));
								}else{
									payerVO.setCreditLimit(0.00);
								}
								if(request.getParameter("validUpto"+i)!=null && !request.getParameter("validUpto"+i).equals("")){
									Date validUpto	=	util.convertStringToDateFormat(request.getParameter("validUpto"+i));
									payerVO.setValidUpto(validUpto);
								}else{
									payerVO.setValidUpto(null);
								}
								if(request.getParameter("primaryInsurer"+i)!=null && !request.getParameter("primaryInsurer"+i).equals("")){
									payerVO.setPrimaryInsurer(request.getParameter("primaryInsurer"+i));
								}else{
									payerVO.setPrimaryInsurer("-");
								}
								//Added for insurer Relationship
								if(request.getParameter("insurancerela"+i)!=null && !request.getParameter("insurancerela"+i).equals("")){
									mtlb.setRelationId(Integer.parseInt(request.getParameter("insurancerela"+i)));
									payerVO.setMasterRelationTbl(mtlb);	
								}else{
									payerVO.setPrimaryInsurer("-");
								}
								payerVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
								payerVO.setEpisodeDetailsTbl(bean);
								if(request.getParameter("payerCheck"+i) != null && request.getParameter("payerCheck"+i).equalsIgnoreCase("on")) {
									payerVO.setActivePayer("1");
								}else{
									payerVO.setActivePayer("0");
								}
								payerVO.setMasterRateTypeTbl(rateType);
								synchronized (payerVO) {
									dao.save(payerVO);
								}
								
							}
						}
						if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")) {
							totRows					=	Integer.parseInt(request.getParameter("serviceTblLength"));
						}
						Double servicePrice=0.0;
						for(int i=1;i<=totRows;i++) {
							if(bean!=null && bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){
								EpisodeServiceRenderedTbl orderVO 			= 	null;
								
								if(request.getParameter("txtRow1"+i) != null && request.getParameter("txtRow1"+i).equalsIgnoreCase("on")) {
									orderVO 			= 	new EpisodeServiceRenderedTbl();
									if(request.getParameter("serviceQuantity"+i) != null && !request.getParameter("serviceQuantity"+i).equals("")) {
										qtyRows	=	Integer.parseInt(request.getParameter("serviceQuantity"+i));
									}
									for(int j=1;j<=qtyRows;j++) {
										MasterMaterialGroupSpTbl msm 	= 	new MasterMaterialGroupSpTbl();
										MsServicePackRateTbl serPack	=	new MsServicePackRateTbl();
										if(request.getParameter("serviceGroupID"+i) != null && !request.getParameter("serviceGroupID"+i).equals("")) {
											 msm.setMaterialGroupSpId(Long.parseLong(request.getParameter("serviceGroupID"+i)));
											orderVO.setMasterMaterialGroupSpTbl(msm);
										}
										orderVO.setBomId(0);
										MasterDepartmentTbl dept 			= 	new MasterDepartmentTbl();
										if(request.getParameter("serviceDepartmentID"+i) != null && !request.getParameter("serviceDepartmentID"+i).equals("")) {
											dept.setDeptId(Integer.parseInt(request.getParameter("serviceDepartmentID"+i)));
											orderVO.setMasterDepartmentTbl(dept);
										}
										MsMatServiceHeaderSpTbl service 	= 	new MsMatServiceHeaderSpTbl();
										if(request.getParameter("serviceItemID"+i) != null && !request.getParameter("serviceItemID"+i).equals("")) {
											service.setMaterialServiceSpId(request.getParameter("serviceItemID"+i));
											orderVO.setMsMatServiceHeaderSpTbl(service);
										}
										if(epType.equals("rtd")){
											orderVO.setServicePrice(0d);
										}
										else{
											if(request.getParameter("servicePrice"+i) != null && !request.getParameter("servicePrice"+i).equals("")) {
												servicePrice=Double.parseDouble(request.getParameter("servicePrice"+i));
												orderVO.setServicePrice(Double.parseDouble(request.getParameter("servicePrice"+i)));
											} else {
												orderVO.setServicePrice(0d);
											}
										}
										if(request.getParameter("serviceAlias"+i) != null && !request.getParameter("serviceAlias"+i).equals("")) {
											orderVO.setServiceAlias(request.getParameter("serviceAlias"+i));
										}
										if(request.getParameter("serviceCode"+i) != null && !request.getParameter("serviceCode"+i).equals("")) {
											orderVO.setServiceCode(request.getParameter("serviceCode"+i));
										}
										if(request.getParameter("serPackId"+i) != null && !request.getParameter("serPackId"+i).equals("")) {
											serPack.setServicePackRateId(Integer.parseInt(request.getParameter("serPackId"+i)));
										}
										orderVO.setMsServicePackRateTbl(serPack);
										orderVO.setQuantity(1);
										orderVO.setDeleteFlag((byte)1);
										orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
										orderVO.setEpisodeDetailsTbl(bean);
										MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
										if(request.getParameter("payerLineID"+i) != null && !request.getParameter("payerLineID"+i).equals("")) {
											mpp.setCustomerSpCode(request.getParameter("payerLineID"+i));
											orderVO.setMsCustomerSpTbl(mpp);
										}
										if(epType.equals("rtd")){
											orderVO.setServiceAvail((byte)1);
											orderVO.setConfirmedQty(1);
										}
										else{
											orderVO.setServiceAvail((byte)0);
											orderVO.setConfirmedQty(0);
										}
										orderVO.setCaptureFrom("Episode");
										orderVO.setProcessId(bean.getEpisodeId());
										orderVO.setGeneratedBy(bean.getGeneratedBy());
										orderVO.setGeneratedDate(bean.getGeneratedDate());
										orderVO.setGeneratedTime(bean.getGeneratedTime());
										orderVO.setServiceStatus((byte)0);
										orderVO.setIsCompletelyPaid((byte)0);
										orderVO.setRefundFlag((byte)0);
										
										if(request.getParameter("servicePriority"+i) != null && request.getParameter("servicePriority"+i).equalsIgnoreCase("on")) {
											orderVO.setPriority((byte)1);
										} else {
											orderVO.setPriority((byte)0);
										}
										if(orderId!=null && !orderId.equals("")){
											orderVO.setOrderId(orderId);
										}
										orderVO.setDiscountFlag((byte)0);
										if(request.getParameter("servicePrice"+i) != null && !request.getParameter("servicePrice"+i).equals("") && Double.parseDouble(request.getParameter("servicePrice"+i))==0.0 && request.getParameter("serviceItemID"+i).equals("DROP000021")) {
											orderVO.setPaymentFlag((byte)1);
										}else{
											orderVO.setPaymentFlag((byte)0);
										}
										orderVO.setAuthorizeFlag((byte)0);
										orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTbl());
										
										if(request.getParameter("roomCharge"+i) != null && !request.getParameter("roomCharge"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setRoomCharges(Double.parseDouble(request.getParameter("roomCharge"+i)));
										}
										if(request.getParameter("nursingCare"+i) != null && !request.getParameter("nursingCare"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setNursingCare(Double.parseDouble(request.getParameter("nursingCare"+i)));
										}
										if(request.getParameter("medicalSupportFacility"+i) != null && !request.getParameter("medicalSupportFacility"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setMedicalSupportFacility(Double.parseDouble(request.getParameter("medicalSupportFacility"+i)));
										}
										if(request.getParameter("addnlNursingCare"+i) != null && !request.getParameter("addnlNursingCare"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setAddnlNursingCare(Double.parseDouble(request.getParameter("addnlNursingCare"+i)));
										}
										if(request.getParameter("addnlMedicalSupportFacility"+i) != null && !request.getParameter("addnlMedicalSupportFacility"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setAddnlMedicalSupportFacility(Double.parseDouble(request.getParameter("addnlMedicalSupportFacility"+i)));
										}
										if(request.getParameter("luxuryTaxAmt"+i) != null && !request.getParameter("luxuryTaxAmt"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
											orderVO.setLuxuryTaxAmount(Double.parseDouble(request.getParameter("luxuryTaxAmt"+i)));
										}
										if(orderVO.getMasterMaterialGroupSpTbl()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && orderVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
											orderVO.setPageId("Request");
										}
										boolean serreneredFlag	=	false;
										synchronized (orderVO) {
											serreneredFlag	=	dao.save(orderVO);
										}
										
										String discountId="";
										if(serreneredFlag && opDiscount.equals("1")){
											discountId =	opdao.saveDiscount(patientId,id,request,response,mapping,payingAmt,opDiscountAmt,opAuthorizedBy,opDiscountRemarks,totRows,orderVO);
										}
										if(epType.equals("opd") || epType.equals("rtd")  ){
											if(request.getParameter("doctorIdForSer"+i) != null && !request.getParameter("doctorIdForSer"+i).equals("")) {
												TurnAroundConsTbl tac	=	new TurnAroundConsTbl();
												EmpDetailsTbl serDoc	=	new EmpDetailsTbl();
												serDoc.setEmployeeId(Long.parseLong(request.getParameter("doctorIdForSer"+i)));
												tac.setEmpDetailsTbl(serDoc);
												tac.setEpisodeServiceRenderedTbl(orderVO);
												tac.setPatientDetailsTbl(pat);
												tac.setEpisodeDetailsTbl(bean);
												if(request.getParameter("fullDoctorFee"+i) != null && !request.getParameter("fullDoctorFee"+i).equals("")){
													tac.setFullDoctorFee(request.getParameter("fullDoctorFee"+i));
												}
												tac.setDeptCategory(request.getParameter("departmentCat"));
												tac.setAction("Pending");
												tac.setStatus("Pending");
												long number = dao.getCurrentDayRunningNumberForConDoc(Long.parseLong(request.getParameter("doctorIdForSer"+i)),util.getCurrentServerDate(),epType)+1;
												tac.setTokenNo(number);
												tac.setGeneratedDate(date);
												dao.save(tac);
											}
										}
										double dueAmount							=	0.00;
										Double authAmount							= 	0.00;
										ArrayList	authFinalList = new ArrayList();
										Double authDisAmt  = 0.0;
										edt = new EpisodeDetailsTbl();
										if(id!=null && !id.equals("")){
											edt.setEpisodeId(id);
											pbean.setEpisodeDetailsTbl(edt);
										}
										if(serreneredFlag && servicePrice!=0.0){
											boolean appStatus 							=	false;
											boolean multimodeflag 						= 	false;
											
										
											String paymentType							=	"OPCS";
											String receiptStatus 						= 	"";
											String userBy								=	"";
											String id1									=	"";
											String opid 								=	"";
											String discountHeaderId						=	"";
											int fullPayment								=	1;
											long serverTime 							=	System.currentTimeMillis(); // Get current server time.
											java.util.Date resultdate 					=	new java.util.Date(serverTime);
											
											String payerName="";
											if(patientId!=null && !patientId.equals("") && id!=null && !id.equals("")){
												EpisodePayerPlanTbl eppt=(EpisodePayerPlanTbl)util.getObjectWithThreeConditions("EpisodePayerPlanTbl","episodeDetailsTbl.episodeId", id, "patientDetailsTbl.patientId", patientId, "activePayer", "1");
												if(eppt!=null){
													payerName=eppt.getMsCustomerSpTbl().getName1();
													pbean.setPayerName(payerName);
												}
											}
											pbean.setGeneratedDate(resultdate);
											pbean.setGeneratedTime(resultdate);
											pbean.setDiscountID(discountId);
											pbean.setPaymentType(paymentType);
											pbean.setEpisodeType(bean.getEpisodeType());
											genBy					=	user.getUserName()+"-";
										
											if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
												userBy				=	user.getEmpDetailsTbl().getFirstName();
											}
											if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
												userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
											}
											pbean.setGeneratedBy(genBy);
											list									= 	pdao.selectFromDbForPrint(pbean,patientId,id,patientType,appStatus);
											Iterator iterator 						= 	list.iterator();
											PaymentDetailsTbl outpatientbean 		=	null;
											String matId="";
											while(iterator.hasNext()){	
												outpatientbean 						= 	(PaymentDetailsTbl)iterator.next();
												if(outpatientbean.getMaterialServiceId()!=null){
													matId=outpatientbean.getMaterialServiceId();
												}
												request.setAttribute("FormBean", outpatientbean);
												request.setAttribute("MaterialServiceId",matId);
												break;
											}
											serviceRenList 			 				= 	pdao.selectFromDbForEpisodeRender(patientId,id,patientType,appStatus);
											request.setAttribute("finallist",serviceRenList);
											request.setAttribute("payingAmount",payingAmt);
											request.setAttribute("patientType",patientType);
											request.setAttribute("outamt",outamt);
											Iterator itList 				= serviceRenList.iterator();
											ArrayList<Integer> serIdList	= new ArrayList<Integer>();
											while(itList.hasNext()){
												EpisodeServiceRenderedTbl epTbl = (EpisodeServiceRenderedTbl)itList.next();
												serIdList.add(epTbl.getServiceRenderedId());
											}
											opid 					= 	pdao.getInvoiceNo(user);
											discountHeaderId 		=	pdao.getDiscountHeaderId(patientId,id);
											Iterator serList 		= 	serviceRenList.iterator();
											id1		=	pdao.insertIntoDbOp(pbean,user,matId);
											if(outamt>0 && id!=null && !id.equals("")){
												authId		=	pdao.insertIntoDb1(user);
											}
												PatientPaymentHeaderTbl pheader =	null;
												if(opid!=null && !opid.equals("")){
													pheader = new PatientPaymentHeaderTbl();
													pheader.setBillNo(opid);
													pheader.setPatientDetailsTbl(pat);
													pheader.setEpisodeDetailsTbl(edt);
													pheader.setTotalBillAmount(amount);
													pheader.setAmountReceived(payingAmt);
													pheader.setGeneratedBy(genBy);
													pheader.setGeneratedDate(resultdate);
													pheader.setGenerateTime(cal.getTime());
													pheader.setBillstatus("closed");
													util.save(pheader);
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
											  //Added for Authorization payments by srikar
												if(authId!=null && !authId.equals("")){
													
													AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
													authHeader.setAuthorizeHeaderId(authId);
													PatientPaymentHeaderTbl pphtbl= new PatientPaymentHeaderTbl();
													pphtbl.setBillNo(opid);
													authHeader.setPatientPaymentHeaderTbl(pphtbl);
													PatientDetailsTbl patId			=	new PatientDetailsTbl();
													EpisodeDetailsTbl epdId			=	new EpisodeDetailsTbl();
													patId.setPatientId(patientId);
													authHeader.setPatientDetailsTbl(patId);	
													epdId.setEpisodeId(id);
													authHeader.setEpisodeDetailsTbl(bean);
													if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
														authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
													}
													authHeader.setAuthorizeDate(resultdate);
													authHeader.setAuthorizeTime(cal.getTime());
													authHeader.setAuthorizeAmount(outamt);
													util.update(authHeader);
													AuthorizeDetailsTbl authDet = new AuthorizeDetailsTbl();
													authDet.setAuthorizeHeaderTbl(authHeader);
													authDet.setAmount(outamt);
													util.save(authDet);
													//End here
													
												}
												// authid ending
												if(id1!=null && !id1.equals("")){
													request.setAttribute("form",pbean);		
													pbean.setFullPayment((byte)fullPayment);	
													pbean.setReceiptId(id1);
													PatientPaymentHeaderTbl payHead=new PatientPaymentHeaderTbl();
													if(opid!=null && !opid.equals("")){ 
														payHead.setBillNo(opid);
													}
													else{ // need to implement the failure status
														payHead.setBillNo("0");
													}
													pbean.setPatientPaymentHeaderTbl(payHead);
													if(request.getParameter("refactor")!=null && !request.getParameter("refactor").equals("")){
														pbean.setRefactor(Double.parseDouble(request.getParameter("refactor")));
													}
													util.update(pbean);
													ArrayList<PaymentInvoiceVO>	dzUnAuthList				=	new		ArrayList<PaymentInvoiceVO>();
													ArrayList<MultiModePaymentDetailsTbl>	payModeList		=	new		ArrayList<MultiModePaymentDetailsTbl>();
													Integer payModeTblLength		=	0;
													if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
															payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
													}
													String  approvalNo	=	"";
													Long    tidNo		=	0l;
													if(payModeTblLength >= 2  && !paymentType.equalsIgnoreCase("OPCR")){
														PaymentInvoiceVO			paymentVO2		=	null;
														MultiModePaymentDetailsTbl	multiModePay	=	null;
														MasterPaymentModeTbl		payMode			=	null;
														for(int i1=2; i1<=payModeTblLength;i1++){
															paymentVO2			=	new PaymentInvoiceVO();
															multiModePay		=	new MultiModePaymentDetailsTbl();
															Double	amt			=	0.0;
															paymentVO2.setPatientId(patientId);
															paymentVO2.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
															paymentVO2.setGenerateDate(resultdate);
															paymentVO2.setPayingAmount(payingAmt);
															paymentVO2.setDisAmount(0.0);//discount is zero in dz
															paymentVO2.setDisByService(0.0);
															if(outpatientbean.getPatientDetailsTbl()!=null && outpatientbean.getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null && outpatientbean.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId()!=null){
															paymentVO2.setPatientCategoryCode(outpatientbean.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryId());
															}
															paymentVO2.setEpisodeId(id);
															paymentVO2.setUserName(userBy);
															paymentVO2.setIpNumber(util.getClientIpAddress(request));
															if(request.getParameter("paymentMode"+i1)!=null &&  !request.getParameter("paymentMode"+i1).equals("")){
																if(request.getParameter("paymentMode"+i1).equalsIgnoreCase("1001") || request.getParameter("paymentMode"+i1).equalsIgnoreCase("1007") ){//cash
																	int patPayGlAccCode				=	pdao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i1))); 
																	paymentVO2.setGlAccount(patPayGlAccCode);
																	amt				=	Double.parseDouble(request.getParameter("amt"+i1));
																	paymentVO2.setAmountByPayMode(amt);
																	if(request.getParameter("chequeDate"+i1)!=null && !request.getParameter("chequeDate"+i1).equals("")){
																		
																		Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i1));
																		
																		multiModePay.setChequeDate(converteddate);
																	}else{
																		multiModePay.setChequeDate(null);
																	}
																	multiModePay.setRemarks(request.getParameter("remarks"+i1));
																}else if(request.getParameter("paymentMode"+i1).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i1).equalsIgnoreCase("1003")){
																	int patPayGlAccCode				=	pdao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i1))); 
																	paymentVO2.setGlAccount(patPayGlAccCode);
																	amt				=	Double.parseDouble(request.getParameter("amt"+i1));
																	paymentVO2.setAmountByPayMode(amt);
																	
																	if(request.getParameter("approvalNo"+i1)!=null && !request.getParameter("approvalNo"+i1).equals("")){
																		approvalNo		=	request.getParameter("approvalNo"+i1);
																	}
																	if(request.getParameter("tid"+i1)!=null && !request.getParameter("tid"+i1).equals("")){
																		tidNo			=	Long.parseLong(request.getParameter("tid"+i1));
																		multiModePay.setTidNo(tidNo);
																	}
																	else{
																		multiModePay.setTidNo(null);
																	}
																	if(request.getParameter("chequeDate"+i1)!=null && !request.getParameter("chequeDate"+i1).equals("")){
																		
																		Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i1));
																		
																		multiModePay.setChequeDate(converteddate);
																	}else{
																		multiModePay.setChequeDate(null);
																	}
																	if(request.getParameter("chequeNeftRno"+i1)!=null && !request.getParameter("chequeNeftRno"+i1).equals("")){
																		multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i1));	
																	}
																	else{
																		multiModePay.setChequeNeftRno(null);
																	}
																	if(request.getParameter("holderName"+i1)!= null && ! request.getParameter("holderName"+i1).equals("")){
																		multiModePay.setCardHolderName(request.getParameter("holderName"+i1));
																	}
																	else{
																		multiModePay.setCardHolderName(null);
																	}
																	if(request.getParameter("cardNumber"+i1)!=null && !request.getParameter("cardNumber"+i1).equals("")){
																		multiModePay.setCardNo(request.getParameter("cardNumber"+i1));	
																	}
																	else{
																		multiModePay.setCardNo(null);
																	}
																	if(request.getParameter("cardType"+i1)!=null && !request.getParameter("cardType"+i1).equals("")){
																		multiModePay.setCardType(request.getParameter("cardType"+i1));
																	}
																	else{
																		multiModePay.setCardType(null);
																	}
																	if(request.getParameter("batchNo"+i1)!=null && !request.getParameter("batchNo"+i1).equals("")){
																		multiModePay.setBatchNo(request.getParameter("batchNo"+i1));
																	}
																	else{
																		multiModePay.setBatchNo(null);
																	}
																	if(request.getParameter("approvalNo"+i1)!=null && !request.getParameter("approvalNo"+i1).equals("")){
																		approvalNo		=	request.getParameter("approvalNo"+i1);
																		multiModePay.setApprovalNo(approvalNo);
																	}
																	else{
																		multiModePay.setApprovalNo(null);
																	}
																	if(request.getParameter("remarks"+i1)!=null && !request.getParameter("remarks"+i1).equals("")){
																		multiModePay.setRemarks(request.getParameter("remarks"+i1));	
																	}
																	else{
																		multiModePay.setRemarks(null);
																	}
																	MasterBankTbl bank1	= new MasterBankTbl();
																	if(request.getParameter("bank"+i1)!=null && !request.getParameter("bank"+i1).equals("")){
																		bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i1)));
																		multiModePay.setMasterBankTbl(bank1);
																	}
																	else{
																		multiModePay.setMasterBankTbl(null);
																	}
																}else{
																	int patPayGlAccCode				=	pdao.getGlAccountFromPaymentMode(Integer.parseInt(request.getParameter("paymentMode"+i1))); 
																	paymentVO2.setGlAccount(patPayGlAccCode);
																	amt				=	Double.parseDouble(request.getParameter("amt"+i1));
																	paymentVO2.setAmountByPayMode(amt);
													
																	
																	if(request.getParameter("approvalNo"+i1)!=null && !request.getParameter("approvalNo"+i1).equals("")){
																		approvalNo		=	request.getParameter("approvalNo"+i1);
																	}
																	if(request.getParameter("tid"+i1)!=null && !request.getParameter("tid"+i1).equals("")){
																		tidNo			=	Long.parseLong(request.getParameter("tid"+i1));
																		multiModePay.setTidNo(tidNo);
																	}
																	else{
																		multiModePay.setTidNo(null);
																	}
																	if(request.getParameter("chequeDate"+i1)!=null && !request.getParameter("chequeDate"+i1).equals("")){
																		
																		Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i1));
																		
																		multiModePay.setChequeDate(converteddate);
																	}else{
																		multiModePay.setChequeDate(null);
																	}
																	if(request.getParameter("chequeNeftRno"+i1)!=null && !request.getParameter("chequeNeftRno"+i1).equals("")){
																		multiModePay.setChequeNeftRno(request.getParameter("chequeNeftRno"+i1));	
																	}
																	else{
																		multiModePay.setChequeNeftRno(null);
																	}
																	if(request.getParameter("holderName"+i1)!= null && ! request.getParameter("holderName"+i1).equals("")){
																		multiModePay.setCardHolderName(request.getParameter("holderName"+i1));
																	}
																	else{
																		multiModePay.setCardHolderName(null);
																	}
																	if(request.getParameter("cardNumber"+i1)!=null && !request.getParameter("cardNumber"+i1).equals("")){
																		multiModePay.setCardNo(request.getParameter("cardNumber"+i1));	
																	}
																	else{
																		multiModePay.setCardNo(null);
																	}
																	if(request.getParameter("cardType"+i1)!=null && !request.getParameter("cardType"+i1).equals("")){
																		multiModePay.setCardType(request.getParameter("cardType"+i1));
																	}
																	else{
																		multiModePay.setCardType(null);
																	}
																	if(request.getParameter("batchNo"+i1)!=null && !request.getParameter("batchNo"+i1).equals("")){
																		multiModePay.setBatchNo(request.getParameter("batchNo"+i1));
																	}
																	else{
																		multiModePay.setBatchNo(null);
																	}
																	if(request.getParameter("approvalNo"+i1)!=null && !request.getParameter("approvalNo"+i1).equals("")){
																		approvalNo		=	request.getParameter("approvalNo"+i1);
																		multiModePay.setApprovalNo(approvalNo);
																	}
																	else{
																		multiModePay.setApprovalNo(null);
																	}
																	if(request.getParameter("remarks"+i1)!=null && !request.getParameter("remarks"+i1).equals("")){
																		multiModePay.setRemarks(request.getParameter("remarks"+i1));	
																	}
																	else{
																		multiModePay.setRemarks(null);
																	}
																	MasterBankTbl bank1	= null;
																	if(request.getParameter("bank"+i1)!=null && !request.getParameter("bank"+i1).equals("")){
																		bank1	= new MasterBankTbl();
																		bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i1)));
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
																payMode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i1)));
																multiModePay.setMasterPaymentModeTbl(payMode);
															}
															dzUnAuthList.add(paymentVO2);
															payModeList.add(multiModePay);
														}
													}
													if(payModeList.size()>0){
														MultiModePaymentDetailsTbl	bean1	=	new MultiModePaymentDetailsTbl();
														Iterator<MultiModePaymentDetailsTbl> payModeIt	=	payModeList.iterator();
														while(payModeIt.hasNext()){
															bean1	=	payModeIt.next();
															bean1.setPaymentDetailsTbl(pbean);
															multimodeflag=util.save(bean1);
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
															 labRad.createRadiologyXMLFile(psdVO);//commemted by ramu
															}
															if(psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && psdVO.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==29){
																labRad.getLabFilteredParamList(psdVO);
															}
													}
												}
												if(multimodeflag){
													DiscountHeaderTbl discHeader	=	null;
													if(discountHeaderId!=null){
														discHeader = new DiscountHeaderTbl();
														discHeader = pdao.selectDiscountBean(discountHeaderId);
														if(discHeader!=null){
															PaymentDetailsTbl pdtls = new PaymentDetailsTbl();
															pdtls.setReceiptId(id1);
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
												}
											
												request.setAttribute("status","Payment Done Successfully");
												receiptStatus = pdao.checkWithReceipt(id1);
												request.setAttribute("receiptId", id1);
												request.setAttribute("receiptStatus", receiptStatus);
												pdao.printOutPatientReceipt(pbean,list,authFinalList,payingAmt,dueAmount,authAmount,authDisAmt,request);
												pdao.printOutPatientReceiptWithoutLogo(pbean,list,authFinalList,payingAmt,dueAmount,authAmount,authDisAmt,request);
												if(list!=null && list.size()>0){
													Iterator it1=list.iterator();
													while(it1.hasNext()){
														PaymentDetailsTbl payBean1=(PaymentDetailsTbl)it1.next();
														if(payBean1.getMaterialServiceId().equalsIgnoreCase("DROP000021") || payBean1.getSerName().equalsIgnoreCase("DOCTOR FEES")){
															pdao.printDoctorPrescription(pbean,list,authFinalList,payingAmt,dueAmount,authAmount,authDisAmt,request);
														}
													}	
												}
											list.clear();
											payList.clear();
											paySerList.clear();
											serList1.clear();
											renderIdList.clear();
										}// need check the 0.0 prescription here.
										if(servicePrice==0.0){
											pdao.printDoctorPrescription(pbean,list,authFinalList,payingAmt,dueAmount,authAmount,authDisAmt,request);
										}
										
										
									}
								}
							}//Checking weather episodeId is exist or empty
						}
						EpisodeDocumentsUploadTbl upload=null;
						List myFiles 			=	(List) bean.getUploads();
						
						for(int i=0;i<myFiles.size();i++){
							upload=new EpisodeDocumentsUploadTbl();
							upload.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							upload.setEpisodeDetailsTbl(bean);
							if(request.getParameter("documentName"+i)!=null && !request.getParameter("documentName"+i).equalsIgnoreCase("")){
								upload.setDocumentName(request.getParameter("documentName"+i));
							}
							upload.setGeneratedBy(user.getUserName());
							upload.setGeneratedDate(date);
							if(myFiles.get(i)!= null) {
								FormFile myImgFile =	(FormFile)myFiles.get(i);
								upload.setImage(myImgFile.getFileData());
							}
							dao.save(upload);
							
						}
						bean.getUploads().clear();	
						
						String age = "";
						String gender = "";
						
						request.setAttribute("status","OPD Registration Done Successfully with OP NO: "+id);
						request.setAttribute("PayDivPatientId",bean.getPatientDetailsTbl().getPatientId());
						request.setAttribute("PateintFullName",patientFullName);
						request.setAttribute("episodeId",id);
						request.setAttribute("PayDivEpisodeId",id);
						request.setAttribute("procedureId",procedureId);
						request.setAttribute("procDocId",procDocId);
						request.setAttribute("patAge", age);
						request.setAttribute("patGender",gender);
						if(bean.getMasterVisitTypeTbl()!=null){
							request.setAttribute("visitType",bean.getMasterVisitTypeTbl().getVisitTypeId());
						}
						return mapping.findForward("success");
					}else{
						request.setAttribute("status","Failed To Create Episode");
					}
				}else{
					request.setAttribute("epEpisode", "epEpisode");	
					request.setAttribute("status","Emergency Encounter payment is pending.Please create IP encounter from Emergency to IP conversion worklist");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("failure");
	}


	public ActionForward updateEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		try{
			if(tp.isTokenValid(request,true)) {
				EpisodeDetailsTbl bean				=  	(EpisodeDetailsTbl) form;
				PatientDetailsTbl pat				=	new PatientDetailsTbl();
				MasterDepartmentTbl deptAdmiting	= 	null;
				MasterDepartmentTbl deptAttending	= 	null;
				MasterDepartmentTbl deptPrimary		= 	null;
				EmpDetailsTbl empAdmiting 			=	null;
				EmpDetailsTbl empAttending 			=	null;
				EmpDetailsTbl empPrimary 			=	null;
				MasterReferralSourceTbl refSource	=	null; 
				EmpDetailsTbl empReferralSource		=	null;
				String patientFullName				=	"";
				String procedureId                  =   "";
				String procDocId                    =   "";
				MasterRateTypeTbl rateType			=	null;
				ShedulingDetailsTbl schedule		=	null;
				MsUnitTbl mut=null;
				HttpSession session			        =	request.getSession(false);
				UserProfilesTbl user		        =	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				        =	user.getUserName()+"-";
				String userBy				        =	"";
				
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
					userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				if(request.getParameter("episodeId") != null && !request.getParameter("episodeId").equals("")) {
					bean.setEpisodeId(request.getParameter("episodeId"));
					
				}else{
					bean.setEpisodeId(null);
					
				}
				if(request.getParameter("opEpisodeId")!=null && !request.getParameter("opEpisodeId").equals("")){
					bean.setOpId(request.getParameter("opEpisodeId"));
				}else{
					bean.setOpId("");
				}
				bean.setPatienGroup("rural");
				if(bean.getEpisodeId()!=null && !bean.getEpisodeId().equals("")){
					if(request.getParameter("schedulingId") != null && !request.getParameter("schedulingId").equals("")) {
						schedule 	=	new ShedulingDetailsTbl();
						schedule.setShedulingId(request.getParameter("schedulingId") );
					}
					bean.setShedulingDetailsTbl(schedule);
					if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
						bean.setGeneratedDate(sdfdate.parse(request.getParameter("genDate")));
					}
					if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
						bean.setGeneratedTime(sdf.parse(request.getParameter("genTime")));
					}
					
					//Attending Doctor
					if(request.getParameter("deptIdAttending") != null && !request.getParameter("deptIdAttending").equals("")) {
						deptAttending 	=	new MasterDepartmentTbl();
						deptAttending.setDeptId(Integer.parseInt(request.getParameter("deptIdAttending") ));
					}else if(request.getParameter("deptIdAtdHC") != null && !request.getParameter("deptIdAtdHC").equals("")) {
						deptAttending 	=	new MasterDepartmentTbl();
						deptAttending.setDeptId(Integer.parseInt(request.getParameter("deptIdAtdHC") ));
					}
					if(request.getParameter("consultingDoctorAttending") != null && !request.getParameter("consultingDoctorAttending").equals("")) {
						empAttending 		=	 new EmpDetailsTbl();
						empAttending.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
					}else if(request.getParameter("doctorAtdHC") != null && !request.getParameter("doctorAtdHC").equals("")) {
						empAttending 		=	 new EmpDetailsTbl();
						empAttending.setEmployeeId(Long.parseLong(request.getParameter("doctorAtdHC")));
					}
					if(request.getParameter("units") != null && !request.getParameter("units").equals("")) {
						mut 		=	 new MsUnitTbl();
						mut.setUnitId(Integer.parseInt(request.getParameter("units")));
						bean.setMsUnitTbl(mut);
					}
					if(request.getParameter("departmentCat") != null && !request.getParameter("departmentCat").equals("")) {
						bean.setDeptCategory(request.getParameter("departmentCat"));
					}
					bean.setEmpDetailsTbl(empAttending);
					bean.setMasterDepartmentTbl(deptAttending);
					
					//Admiting Doctor
					if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("")) {
						deptAdmiting 	=	new MasterDepartmentTbl();
						deptAdmiting.setDeptId(Integer.parseInt(request.getParameter("deptId") ));
					}
					bean.setMasterDepartmentTblAdmitingDoctor(deptAdmiting);
					if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
						empAdmiting 		=	 new EmpDetailsTbl();
						empAdmiting.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
					}
					bean.setEmpDetailsTblAdmitingDoctor(empAdmiting);
					
					//if condition i need to write for doctor checking
					//Primary Doctor
					if(request.getParameter("deptIdAttending") != null && !request.getParameter("deptIdAttending").equals("")) {
						deptPrimary 	=	new MasterDepartmentTbl();
						deptPrimary.setDeptId(Integer.parseInt(request.getParameter("deptIdAttending") ));
					}
					bean.setMasterDepartmentTblForPrimaryDoctor(deptPrimary);
					if(request.getParameter("consultingDoctorAttending") != null && !request.getParameter("consultingDoctorAttending").equals("")) {
						empPrimary 		=	 new EmpDetailsTbl();
						empPrimary.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctorAttending")));
					}
					bean.setPrimaryEmpDetailsTbl(empPrimary);
					
					
					if(request.getParameter("patientName") != null && !request.getParameter("patientName").equals("")) {
						patientFullName	=	request.getParameter("patientName");
					}
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						pat.setPatientId(request.getParameter("patientId"));
					}
					bean.setPatientDetailsTbl(pat);
					if(request.getParameter("referrelSourceId") != null && !request.getParameter("referrelSourceId").equals("")) {
						refSource 	=	new MasterReferralSourceTbl();
						refSource.setReferralSourceId(Integer.parseInt(request.getParameter("referrelSourceId") ));
					}
					bean.setMasterReferralSourceTbl(refSource);
					if(request.getParameter("referrelSourceDocId") != null && !request.getParameter("referrelSourceDocId").equals("") && !request.getParameter("referrelSourceDocId").equals("1")) {
						empReferralSource 	=	new EmpDetailsTbl();
						empReferralSource.setEmployeeId(Long.parseLong(request.getParameter("referrelSourceDocId") ));
					}
					bean.setEmpDetailsTblReferralSourceDoctor(empReferralSource);
					
					if(request.getParameter("rateTypeIdEpisode") != null && !request.getParameter("rateTypeIdEpisode").equals("")) {
						rateType 	=	new MasterRateTypeTbl();
						rateType.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeIdEpisode") ));
					}
					MasterVisitTypeTbl visit	=	null;
					if(request.getParameter("visitId") != null && !request.getParameter("visitId").equals("")) {
						visit 		=	 new MasterVisitTypeTbl();
						visit.setVisitTypeId(Integer.parseInt(request.getParameter("visitId")));
					}
					bean.setMasterVisitTypeTbl(visit);
					MasterReasonForVisitTbl reason	=	null;
					if(request.getParameter("reasonForVisitId") != null && !request.getParameter("reasonForVisitId").equals("")) {
						reason 		=	 new MasterReasonForVisitTbl();
						reason.setReasonForVisitId(Integer.parseInt(request.getParameter("reasonForVisitId")));
					}
					bean.setMasterReasonForVisitTbl(reason);
					if(request.getParameter("vegNonType") != null && request.getParameter("vegNonType").equalsIgnoreCase("Vegetarian")) {
						bean.setIsVegetarian("1");
					}else{
						bean.setIsVegetarian("0");
					}
					
					if(request.getParameter("unassignedPrctitioner") != null && !request.getParameter("unassignedPrctitioner").equals("")) {
						bean.setUnassignedPractitioner((byte)1);
					}else{
						bean.setUnassignedPractitioner((byte)0);
					}
					if(request.getParameter("remarks") != null && !request.getParameter("remarks").equals("")) {
						bean.setRemarks(request.getParameter("remarks"));
			     	}
					
					//visitDate 
					if(request.getParameter("visitDate") != null && !request.getParameter("visitDate").equals("")){
						bean.setErVisitDateTime(sdf.parse(request.getParameter("visitDate")));
					}
					MasterCountryTbl country	=	null;
					if(request.getParameter("permanentCountry") != null && !request.getParameter("permanentCountry").equals("")) {
						country 		=	 new MasterCountryTbl();
						country.setCountryId(Integer.parseInt(request.getParameter("permanentCountry")));
					}
					bean.setErmasterCountryTbl(country);
					MasterStateTbl state	=	null;
					if(request.getParameter("permanentState") != null && !request.getParameter("permanentState").equals("")) {
						state 		=	 new MasterStateTbl();
						state.setStateId(Integer.parseInt(request.getParameter("permanentState")));
					}
					bean.setMasterStateTbl(state);
					MasterDistrictTbl dist	=	null;
					if(request.getParameter("cityId") != null && !request.getParameter("cityId").equals("")) {
						dist 		=	 new MasterDistrictTbl();
						dist.setDistrictId(Integer.parseInt(request.getParameter("cityId")));
					}
					bean.setErmasterDistrictTbl(dist);
					MasterRelationTbl relation	=	null;
					if(request.getParameter("relationId") != null && !request.getParameter("relationId").equals("")) {
						relation 		=	 new MasterRelationTbl();
						relation.setRelationId(Integer.parseInt(request.getParameter("relationId")));
					}
					bean.setMasterRelationTbl(relation);
					MasterErAccompanyTbl accCmpy	=	null;
					if(request.getParameter("accompaniedId") != null && !request.getParameter("accompaniedId").equals("")) {
						accCmpy 		=	 new MasterErAccompanyTbl();
						accCmpy.setErAccompanyId(Integer.parseInt(request.getParameter("accompaniedId")));
					}
					bean.setMasterErAccompanyTbl(accCmpy);
					if(request.getParameter("erIsDisaster") != null && !request.getParameter("erIsDisaster").equals("")) {
						bean.setErIsDisaster((byte)1);
					}else{
						bean.setErIsDisaster((byte)0);
					}
					MasterErDisasterTypeTbl disaster	=	null;
					if(request.getParameter("erIsDisaster") != null && !request.getParameter("erIsDisaster").equals("")) {
						bean.setErIsDisaster((byte)1);
					}else{
						bean.setErIsDisaster((byte)0);
					}
					if(request.getParameter("disasterTypeId") != null && !request.getParameter("disasterTypeId").equals("")) {
						disaster 		=	 new MasterErDisasterTypeTbl();
						disaster.setErDisasterTypeId(Integer.parseInt(request.getParameter("disasterTypeId")));
					}
					bean.setMasterErDisasterTypeTbl(disaster);
					if(request.getParameter("vip") != null && request.getParameter("vip").equalsIgnoreCase("Yes")) {
						bean.setIsVip((byte)1);
					}else{
						bean.setIsVip((byte)0);
					}

					String username			=	"";
					HttpSession userSession	=	request.getSession(false);
					if(userSession.getAttribute("LoginUser") != null) {
						username			=	userSession.getAttribute("LoginUser").toString();
					}
					bean.setGeneratedBy(username);
					Date date				=	new Date();
					int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
			    	if(request.getParameter("tag") != null && request.getParameter("tag").equalsIgnoreCase("on")) {
			    		bean.setTag(true);
					} else {
						bean.setTag(false);
					}
					String epType			=	bean.getEpisodeType();
					bean.setStatus("open");
					EpisodePayerPlanTbl payer=util.getActivePayerPlanForPatient(bean.getPatientDetailsTbl().getPatientId(), bean.getEpisodeId());
					boolean updateFlag		=	util.update(bean);
					int totRows			=	0;
					int qtyRows			=	0;
					String orderId		=	"";
					if(updateFlag) {
						if(!epType.equals("emg"))  {
							orderId 			= 	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
						}
						if(request.getParameter("payerTblLength")!=null && !request.getParameter("payerTblLength").equals("")) {
							totRows					=	Integer.parseInt(request.getParameter("payerTblLength"));
						}
						for(int i=1;i<=totRows;i++) {
							EpisodePayerPlanTbl payerVO 			= 	new EpisodePayerPlanTbl();
							MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
							mpp.setCustomerSpCode(request.getParameter("payerPlan"+i));
							payerVO.setMsCustomerSpTbl(mpp);
							
							MsCustomerSpTbl mpt 				= 	new MsCustomerSpTbl();
							mpt.setCustomerSpCode(request.getParameter("payerTarrif"+i));
							payerVO.setMsCustomerSpTblByTariff(mpt);
							
							MasterPayerInsuranceTbl ins		=	null;
							if(request.getParameter("insuranceComp"+i)!=null && !request.getParameter("insuranceComp"+i).equals("")){
								ins	=	new MasterPayerInsuranceTbl();
								ins.setPayerInsuranceCode(request.getParameter("insuranceComp"+i));
							}
							payerVO.setMasterPayerInsuranceTbl(ins);
							
							if(request.getParameter("customerGroup"+i)!=null && !request.getParameter("customerGroup"+i).equals("")){
								payerVO.setCustomerGroup(request.getParameter("customerGroup"+i));
							}else{
								payerVO.setCustomerGroup(null);
							}
							if(request.getParameter("policyNo"+i)!=null && !request.getParameter("policyNo"+i).equals("")){
								payerVO.setPolicyNo(request.getParameter("policyNo"+i));
							}else{
								payerVO.setPolicyNo("   ");
							}
							if(request.getParameter("rank"+i)!=null && !request.getParameter("rank"+i).equals("")){
								payerVO.setRank(request.getParameter("rank"+i));
							}
							if(request.getParameter("alNo"+i)!=null && !request.getParameter("alNo"+i).equals("")){
								payerVO.setAlNo(request.getParameter("alNo"+i));
							}
							//Added by varshini
							if(request.getParameter("claimIdNo"+i)!=null && !request.getParameter("claimIdNo"+i).equals("")){
								payerVO.setClaimIdNo(request.getParameter("claimIdNo"+i));
							}
							if(request.getParameter("referredBy"+i)!=null && !request.getParameter("referredBy"+i).equals("")){
								payerVO.setReferredBy(request.getParameter("referredBy"+i));
							}
							if(request.getParameter("employeeName"+i)!=null && !request.getParameter("employeeName"+i).equals("")){
								payerVO.setEmployeeName(request.getParameter("employeeName"+i));
							}
							if(request.getParameter("creditLimit"+i)!=null && !request.getParameter("creditLimit"+i).equals("")){
								payerVO.setCreditLimit(Double.parseDouble(request.getParameter("creditLimit"+i)));
							}else{
								payerVO.setCreditLimit(0.00);
							}
							if(request.getParameter("validUpto"+i)!=null && !request.getParameter("validUpto"+i).equals("")){
								Date validUpto	=	util.convertStringToDateFormat(request.getParameter("validUpto"+i));
								payerVO.setValidUpto(validUpto);
							}else{
								payerVO.setValidUpto(null);
							}
							if(request.getParameter("primaryInsurer"+i)!=null && !request.getParameter("primaryInsurer"+i).equals("")){
								payerVO.setPrimaryInsurer(request.getParameter("primaryInsurer"+i));
							}else{
								payerVO.setPrimaryInsurer("-");
							}
							payerVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							payerVO.setEpisodeDetailsTbl(bean);
							if(request.getParameter("payerCheck"+i) != null && request.getParameter("payerCheck"+i).equalsIgnoreCase("on")) {
								payerVO.setActivePayer("1");
							}else{
								payerVO.setActivePayer("0");
							}
							if(epType.equals("emg") || epType.equals("ipd") || epType.equals("dac")){
								if(request.getParameter("rateTypeForBookBeds")!=null && !request.getParameter("rateTypeForBookBeds").equals("")){
									rateType	=	new MasterRateTypeTbl();
									rateType.setRateTypeId(Integer.parseInt(request.getParameter("rateTypeForBookBeds")));
								}
							}
							payerVO.setMasterRateTypeTbl(rateType);
							if(request.getParameter("episodePayerPlan"+i)!=null && !request.getParameter("episodePayerPlan"+i).equals("")){
								payerVO.setEpisodePayerPlanId(Integer.parseInt(request.getParameter("episodePayerPlan"+i)));
								util.update(payerVO);
							}else{
								dao.save(payerVO);
							}
							
							
						}
						//Sandeep Code starts--adding this for Emg because of episode id not updated in BookBed and TurnAroungNursetbl sometimes
						if(request.getParameter("bedBookingId") != null && !request.getParameter("bedBookingId").equals("")) {
							String bedBookingId 	=	request.getParameter("bedBookingId");
							dao.updateBedDetails(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeId(),bedBookingId);
							TurnAroundNurseTbl turn = (TurnAroundNurseTbl)util.getObjectWithTwoConditions("TurnAroundNurseTbl", "patientDetailsTbl.patientId", bean.getPatientDetailsTbl().getPatientId(), "status", "Bed Assigned");
							if(turn!=null){
								turn.setEpisodeDetailsTbl(bean);
								util.update(turn);
							}
						}
						//End Sandeep code
						if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")) {
							totRows					=	Integer.parseInt(request.getParameter("serviceTblLength"));
						}
						for(int i=1;i<=totRows;i++) {
							EpisodeServiceRenderedTbl orderVO 			= 	new EpisodeServiceRenderedTbl();
							if(request.getParameter("txtRow1"+i) != null && request.getParameter("txtRow1"+i).equalsIgnoreCase("on")) {
								if(request.getParameter("serviceQuantity"+i) != null && !request.getParameter("serviceQuantity"+i).equals("")) {
									qtyRows	=	Integer.parseInt(request.getParameter("serviceQuantity"+i));
								}
								for(int j=1;j<=qtyRows;j++) {
									MasterMaterialGroupSpTbl msm 	= 	new MasterMaterialGroupSpTbl();
									if(request.getParameter("serviceGroupID"+i) != null && !request.getParameter("serviceGroupID"+i).equals("")) {
										String serviceGrp 	= 	request.getParameter("serviceGroupID"+i);
										msm.setMaterialGroupSpId(Long.parseLong(serviceGrp.trim()));
										orderVO.setMasterMaterialGroupSpTbl(msm);
										
									}
									orderVO.setBomId(0);
									MasterDepartmentTbl dept 			= 	new MasterDepartmentTbl();
									if(request.getParameter("serviceDepartmentID"+i) != null && !request.getParameter("serviceDepartmentID"+i).equals("") && !request.getParameter("serviceDepartmentID"+i).equalsIgnoreCase("undefined")) {
										dept.setDeptId(Integer.parseInt(request.getParameter("serviceDepartmentID"+i)));
										orderVO.setMasterDepartmentTbl(dept);
									}
									MsMatServiceHeaderSpTbl service 	= 	new MsMatServiceHeaderSpTbl();
									if(request.getParameter("serviceItemID"+i) != null && !request.getParameter("serviceItemID"+i).equals("")) {
										service.setMaterialServiceSpId(request.getParameter("serviceItemID"+i));
										orderVO.setMsMatServiceHeaderSpTbl(service);
									}
									if(request.getParameter("servicePrice"+i) != null && !request.getParameter("servicePrice"+i).equals("")) {
										orderVO.setServicePrice(Double.parseDouble(request.getParameter("servicePrice"+i)));
									} else {
										orderVO.setServicePrice(0d);
									}
									if(request.getParameter("serviceAlias"+i) != null && !request.getParameter("serviceAlias"+i).equals("")) {
										orderVO.setServiceAlias(request.getParameter("serviceAlias"+i));
									}
									if(request.getParameter("serviceCode"+i) != null && !request.getParameter("serviceCode"+i).equals("")) {
										orderVO.setServiceCode(request.getParameter("serviceCode"+i));
									}
									orderVO.setQuantity(1);
									orderVO.setDeleteFlag((byte)1);
									orderVO.setPatientDetailsTbl(bean.getPatientDetailsTbl());
									orderVO.setEpisodeDetailsTbl(bean);
									MsCustomerSpTbl mpp 				= 	new MsCustomerSpTbl();
									if(request.getParameter("payerLineID"+i) != null && !request.getParameter("payerLineID"+i).equals("")) {
										mpp.setCustomerSpCode(request.getParameter("payerLineID"+i));
										orderVO.setMsCustomerSpTbl(mpp);
									}
									orderVO.setServiceAvail((byte)0);
									orderVO.setCaptureFrom("Episode");
									orderVO.setProcessId(bean.getEpisodeId());
									orderVO.setGeneratedBy(bean.getGeneratedBy());
									orderVO.setGeneratedDate(bean.getGeneratedDate());
									orderVO.setGeneratedTime(bean.getGeneratedTime());
									orderVO.setServiceStatus((byte)0);
									orderVO.setIsCompletelyPaid((byte)0);
									
									if(request.getParameter("servicePriority"+i) != null && request.getParameter("servicePriority"+i).equalsIgnoreCase("on")) {
										orderVO.setPriority((byte)1);
									} else {
										orderVO.setPriority((byte)0);
									}
									orderVO.setConfirmedQty(0);
									orderVO.setDiscountFlag((byte)0);
									orderVO.setPaymentFlag((byte)0);
									orderVO.setAuthorizeFlag((byte)0);
									//added code for refundFlag
									orderVO.setRefundFlag((byte)0);
									orderVO.setEmpDetailsTblOnBehalfOrderBy(bean.getEmpDetailsTbl());
									if(request.getParameter("serviceRenderedIdOpd"+i) != null && !request.getParameter("serviceRenderedIdOpd"+i).equals("")){
										dao.updateStatWhileUpdate(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)),orderVO.getPriority());
									}else{
										if(orderId!=null && !orderId.equals("")){
											orderVO.setOrderId(orderId);
										}
										orderVO.setGeneratedDate(new Date(System.currentTimeMillis()));
										orderVO.setGeneratedTime(new Date(System.currentTimeMillis()));
										dao.save(orderVO);
										
									}
								}
							}else{
								String cancelReason	=	"";
								if(request.getParameter("reasonForCancelSer"+i) != null && !request.getParameter("reasonForCancelSer"+i).equals("")) {
									cancelReason 	=	request.getParameter("reasonForCancelSer"+i);
								}
								if(!"ipd,dac".contains(bean.getEpisodeType()) && request.getParameter("serviceRenderedIdOpd"+i) != null && !request.getParameter("serviceRenderedIdOpd"+i).equals("")){
									ArrayList authList = dao.getAuthorisedDetails(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)));
									PaymentDAO paymentDao = new PaymentDAO();
									if(payer!=null && payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
								 	}else{
								 	}
									ArrayList dgList = new ArrayList();
									int patPayGlAccCode = paymentDao.getGlAccountFromPaymentMode(1001);//cash
									Integer patCategoryId = paymentDao.getPatientCategory(request.getParameter("patientId"));
									Double discAmt = dao.getDiscountAmt(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)));
									if(authList!=null && authList.size()>0){
										Iterator it = authList.iterator();
										while (it.hasNext()) {
											PaymentInvoiceVO paymentBean = new PaymentInvoiceVO();
											EpisodeServiceRenderedTbl epBean = (EpisodeServiceRenderedTbl) it.next();
											if(epBean.getInvoiceSpNo()!=null){
											}
											String materialId = "";
											paymentBean.setPatientId(epBean.getPatientDetailsTbl().getPatientId());
											paymentBean.setCompanyCode(user.getMasterServiceEntityTbl().getServiceEntityCode());
											paymentBean.setGenerateDate(resultdate);
											if(discAmt!=null){
												paymentBean.setUnAuthAmount(epBean.getServicePrice()*epBean.getQuantity()-discAmt);
												paymentBean.setItemAmount(epBean.getServicePrice()*epBean.getQuantity());
												paymentBean.setDisAmount(discAmt);
												paymentBean.setDisByService(discAmt);
											}else{
												paymentBean.setUnAuthAmount(epBean.getServicePrice()*epBean.getQuantity());
												paymentBean.setItemAmount(epBean.getServicePrice()*epBean.getQuantity());
												paymentBean.setDisAmount(0.00);
												paymentBean.setDisByService(0.00);
											}
											materialId	=	epBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
											String pcenter				=	paymentDao.getProfitCenter(materialId);
											String deptDesc				=	paymentDao.getDepartmentDesc(materialId);
											paymentBean.setProfitCenterByItem(pcenter);
											paymentBean.setDeptDesc(deptDesc);
											paymentBean.setGlAccount(patPayGlAccCode);
											paymentBean.setPatientCategoryCode(patCategoryId);
											paymentBean.setUserName(userBy);
											paymentBean.setMaterialId(materialId);
											paymentBean.setEpisodeId(bean.getEpisodeId());
											dgList.add(paymentBean);
											
											dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)),cancelReason,genBy,resultdate);
											EpisodeServiceRenderedTbl eps	=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)), 0);
											if(eps.getPaymentFlag()==(byte)1 && eps.getMasterMaterialGroupSpTbl()!=null && eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
												labRad.createRadiologyXMLFileFORCancellation(eps);
											}
										}
									}else{
										dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)),cancelReason,genBy,resultdate);
										EpisodeServiceRenderedTbl eps	=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)), 0);
										if(eps.getPaymentFlag()==(byte)1 && eps.getMasterMaterialGroupSpTbl()!=null && eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
											labRad.createRadiologyXMLFileFORCancellation(eps);
										}
										
									}
								}else{
									if(request.getParameter("serviceRenderedIdOpd"+i) != null && !request.getParameter("serviceRenderedIdOpd"+i).equals("")){
										dao.updateServiceAsCancelled(Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)),cancelReason,genBy,resultdate);
										EpisodeServiceRenderedTbl eps	=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderedIdOpd"+i)), 0);
										if( eps.getMasterMaterialGroupSpTbl()!=null && eps.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==38){
											labRad.createRadiologyXMLFileFORCancellation(eps);
										}
										
									}	
								}
							}
						}
						
						//Upload Files
						EpisodeDocumentsUploadTbl upload=null;
						List myFiles 			=	(List) bean.getUploads();
						
						for(int i=0;i<myFiles.size();i++){
							upload=new EpisodeDocumentsUploadTbl();
							upload.setPatientDetailsTbl(bean.getPatientDetailsTbl());
							upload.setEpisodeDetailsTbl(bean);
							if(request.getParameter("documentName"+i)!=null && !request.getParameter("documentName"+i).equalsIgnoreCase("")){
								upload.setDocumentName(request.getParameter("documentName"+i));
							}
							upload.setGeneratedBy(user.getUserName());
							upload.setGeneratedDate(date);
							if(myFiles.get(i)!= null) {
								FormFile myImgFile =	(FormFile)myFiles.get(i);
								upload.setImage(myImgFile.getFileData());
							}
							dao.save(upload);
							
						}
						bean.getUploads().clear();
						String age = "";
						String gender = "";
						if(epType.equalsIgnoreCase("ipd")){
							PatientDetailsTbl patBean = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", bean.getPatientDetailsTbl().getPatientId(),0,0);
							if(patBean!=null){
								SimpleDateFormat sd = new SimpleDateFormat(util.getDateFormat());
								String str = util.convertDatetoAge(sd.format(patBean.getDob()));
								String[] splited = str.split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									age = (splited[0]+" "+splited[1]);
								}
								gender = patBean.getMasterGenderTbl().getGenderDesc();
							}
						}
						request.setAttribute("status","Episode Updated successfully with EpisodeId : "+bean.getEpisodeId());
						request.setAttribute("PayDivPatientId",bean.getPatientDetailsTbl().getPatientId());
						request.setAttribute("PateintFullName",patientFullName);
						request.setAttribute("episodeId",bean.getEpisodeId());
						request.setAttribute("PayDivEpisodeId",bean.getEpisodeId());
						request.setAttribute("procedureId",procedureId);
						request.setAttribute("procDocId",procDocId);
						request.setAttribute("patAge", age);
						request.setAttribute("patGender",gender);
						request.setAttribute("update","update");
						dao.printDoctorPrescription(bean,request);
						return mapping.findForward("success");
					}else{
						request.setAttribute("status","Failed To Create Episode");
					}
				}else{
					request.setAttribute("status","Failed To Update Episode");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
		}
		return mapping.findForward("failure");
	}

	
	public ActionForward searchEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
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
		EntityWithPageCount ep	=	opdao.searchEpisode(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(sdf.format((Date)ed[0])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// Episode Type
				if(ed.length>4 && ed[4]!=null && !ed[4].toString().equals("")){
					row.add(new JsonPrimitive(util.getIDFromDesc("episodeDesc", "divisionDesc", "MasterDivisionTbl", ed[4].toString())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if(ed.length>5 && ed[5]!=null){
					row.add(new JsonPrimitive(sdf.format((Date) ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if(ed.length>6 && ed[6]!=null && !ed[6].toString().equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed.length>8 && ed[8]!=null){
					row.add(new JsonPrimitive(ed[8].toString()));
				} else {
					row.add(new JsonPrimitive("Urban"));
				}
				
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
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward displayEpisode(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		EpisodeDetailsTbl bean	=	(EpisodeDetailsTbl)form;
		ArrayList<EpisodeServiceRenderedTbl> episodOpdSerList 		= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodIpdList			= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodEmgList			= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodDacList			= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodeProcList 		= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodeHealthCheckList	= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodeInvgList		= 	null;
		ArrayList<EpisodeDocumentsUploadTbl> episodeImg		= 	null;
		
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") && request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			bean					=	dao.getEpisodeDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			request.setAttribute("formBean",bean);
			BookBedTbl 	bed		=	new	BookBedTbl();
			bed					=	dao.getBedDetailsWithPatIdEpId(request.getParameter("patientId"), request.getParameter("episodeId"),"");
			if(bed!=null){
				request.setAttribute("bookBed",bed);
			}
			ArrayList<EpisodePayerPlanTbl> payerList				=	null;
			payerList				=	dao.getEpisodePayerDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			if(payerList !=null &&  payerList.size() > 0) {
				request.setAttribute("payerList",payerList);
			}
			
			episodOpdSerList 		= 	dao.getEpisodeTypeOpdDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodIpdList			=	dao.getEpisodeTypeIpdDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodEmgList			=   dao.getEpisodeTypeEmgDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodDacList			=	dao.getEpisodeTypeDacDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodeProcList			=	dao.getEpisodeTypeProcedureOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId")); 
			episodeHealthCheckList	=	dao.getEpisodeTypeHealthCheckOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodeInvgList			=	dao.getEpisodeTypeInvestigationsOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodeImg				=	dao.getEpisodeUploadsFile(request.getParameter("patientId"), request.getParameter("episodeId"));
		}
		if(episodOpdSerList !=null && episodOpdSerList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodOpdSerList);
			
		}
		if(episodIpdList !=null && episodIpdList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodIpdList);
			
		}
		if(episodEmgList !=null && episodEmgList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodEmgList);
			
		}
		if(episodDacList !=null &&  episodDacList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodDacList);
			
		}
		if(episodeHealthCheckList !=null && episodeHealthCheckList.size() > 0) {
			request.setAttribute("episodeHealthCheckList",episodeHealthCheckList);
			
		}
		if(episodeProcList !=null && episodeProcList.size() > 0) {
			request.setAttribute("episodeProcList",episodeProcList);
			
		}
		if(episodeInvgList !=null && episodeInvgList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodeInvgList);
			
		}
		if(episodeImg !=null && episodeImg.size() > 0) {
			request.setAttribute("episodeImageList",episodeImg);
			
		}
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	public ActionForward getLastEpisodeDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			SimpleDateFormat sdff=new SimpleDateFormat(util.getDateFormat());
			String patientId			=	request.getParameter("patientId");
			PatientDetailsTbl patient	=	 null;
			if(patientId!=null && !patientId.equalsIgnoreCase("")){
				patient	=	(PatientDetailsTbl)util.getObject("PatientDetailsTbl", "patientId", patientId, 0, 0);
				if(patient!=null){
					request.setAttribute("patientDetails", patient);
				}
				request.setAttribute("epsiodeTypeAtReload","IPD");
				String age="";
				if(patient!=null && patient.getDob()!=null){
					age=util.convertDatetoAge(sdff.format((Date)patient.getDob()));
					request.setAttribute("age", age);
				}
			}
			if(request.getParameter("onlyForDefaultOPD")!=null && !request.getParameter("onlyForDefaultOPD").equalsIgnoreCase("")){
				request.setAttribute("onlyForDefaultOPD",request.getParameter("onlyForDefaultOPD"));
			}else{
				request.setAttribute("onlyForDefaultOPD",null);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		return mapping.findForward("success");
	}	
	public ActionForward displayEpisode1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		EpisodeDetailsTbl bean	=	(EpisodeDetailsTbl)form;
		ArrayList<EpisodeServiceRenderedTbl> episodOpdSerList 		= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodIpdList			= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodEmgList			= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodDacList			= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodeProcList 		= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodeHealthCheckList	= 	null;
		ArrayList<EpisodeServiceRenderedTbl> episodeInvgList		= 	null;
		ArrayList<EpisodeDocumentsUploadTbl> episodeImg		= 	null;
		
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("") && request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
			bean					=	dao.getEpisodeDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			request.setAttribute("formBean",bean);
			BookBedTbl 	bed		=	new	BookBedTbl();
			bed					=	dao.getBedDetailsWithPatIdEpId(request.getParameter("patientId"), request.getParameter("episodeId"),"");
			if(bed!=null){
				request.setAttribute("bookBed",bed);
			}
			ArrayList<EpisodePayerPlanTbl> payerList				=	null;
			payerList				=	dao.getEpisodePayerDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			if(payerList !=null &&  payerList.size() > 0) {
				request.setAttribute("payerList",payerList);
			}
			
			episodOpdSerList 		= 	dao.getEpisodeTypeOpdDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodIpdList			=	dao.getEpisodeTypeIpdDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodEmgList			=   dao.getEpisodeTypeEmgDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodDacList			=	dao.getEpisodeTypeDacDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodeProcList			=	dao.getEpisodeTypeProcedureOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId")); 
			episodeHealthCheckList	=	dao.getEpisodeTypeHealthCheckOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodeInvgList			=	dao.getEpisodeTypeInvestigationsOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			episodeImg				=	dao.getEpisodeUploadsFile(request.getParameter("patientId"), request.getParameter("episodeId"));
		}
		if(episodOpdSerList !=null && episodOpdSerList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodOpdSerList);
			
		}
		if(episodIpdList !=null && episodIpdList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodIpdList);
			
		}
		if(episodEmgList !=null && episodEmgList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodEmgList);
			
		}
		if(episodDacList !=null &&  episodDacList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodDacList);
			
		}
		if(episodeHealthCheckList !=null && episodeHealthCheckList.size() > 0) {
			request.setAttribute("episodeHealthCheckList",episodeHealthCheckList);
			
		}
		if(episodeProcList !=null && episodeProcList.size() > 0) {
			request.setAttribute("episodeProcList",episodeProcList);
			
		}
		if(episodeInvgList !=null && episodeInvgList.size() > 0) {
			request.setAttribute("episodIpdEmgDacList",episodeInvgList);
			
		}
		if(episodeImg !=null && episodeImg.size() > 0) {
			request.setAttribute("episodeImageList",episodeImg);
			
		}
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
		
}