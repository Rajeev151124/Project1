package com.cgsl.neura.finance;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterRouteTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientServiceWiseGstTbl;
import com.cgsl.neura.bean.ProfessionalChargesTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked"})

public class ChangeServicePriceDBAction extends DispatchAction {
	org.apache.log4j.Logger		log	=	Logger.getLogger(ChangeServicePriceDBAction.class);
	ChangeServicePriceDAO		dao	=	new ChangeServicePriceDAO();
	Utility util=Utility.getInstance();
	public  ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		ArrayList<EpisodeServiceRenderedTbl>	list	=	null;
		
		try{
			String patientId	=	request.getParameter("patientId");
			String episodeId	=	request.getParameter("episodeId");
			String episodeType	=	request.getParameter("episodeType");
			list				=	dao.getServiceList(patientId,episodeId,episodeType);
			if(list!=null && list.size()>0){
				request.setAttribute("list", list);
			}else{
				request.setAttribute("status", "There is No Record With This Search Criteria");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public  ActionForward updatePrice(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		try{
			Integer	noServices	=	0;
			String	patientId	=	"";
			String	episodeId	=	"";
			HttpSession session =	request.getSession(false);
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			PatientDetailsTbl pat			=	null;
			EpisodeDetailsTbl epd			=	null;
			EmpDetailsTbl conEmp				=	null;
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat				=	new PatientDetailsTbl();
				patientId		=	request.getParameter("patientId");
				pat.setPatientId(request.getParameter("patientId"));
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				epd             = 	new EpisodeDetailsTbl();
				epd.setEpisodeId(request.getParameter("episodeId"));
				episodeId		=	request.getParameter("episodeId");
			}
			if(request.getParameter("noofServices")!=null && !request.getParameter("noofServices").equals("")){
				noServices	=	Integer.parseInt(request.getParameter("noofServices"));
			}
			boolean	flag	=	false;
			String episodeType="";
			String deletedServIds = "";
			boolean serviceAliasFlag=false;
			boolean serviceCodeFlag=false;
			boolean servicePriceFlag=false;
			double modifySerP = 0.0;
			int servRenderedId = 0;
			boolean apportinmentFlag = false;
			EpisodePayerPlanTbl epPlan=util.getActivePayerPlanForPatient(request.getParameter("patientId"),request.getParameter("episodeId"));
			if(epPlan!=null && epPlan.getMsCustomerSpTbl()!=null && !epPlan.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006")){
				apportinmentFlag = dao.checkIsApportionmentDone(patientId,episodeId);
			}
			ArrayList<EpisodeServiceRenderedTbl> discList	=	new ArrayList<EpisodeServiceRenderedTbl>();
			EpisodeServiceRenderedTbl bean = null;
			PatientServiceWiseGstTbl  beanGst=null;
			String serviceAlias = null;
			for(int i=1;i<=noServices;i++){
				if(request.getParameter("serviceRenderId"+i)!=null && !request.getParameter("serviceRenderId"+i).equals("")){
					servRenderedId = Integer.parseInt(request.getParameter("serviceRenderId"+i));
					bean = null;
					serviceAlias = null;
					
					bean		=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderId"+i)), 0);
					beanGst		=	(PatientServiceWiseGstTbl)util.getObject("PatientServiceWiseGstTbl", "episodeServiceRenderedTbl.serviceRenderedId", "", Integer.parseInt(request.getParameter("serviceRenderId"+i)), 0);
					if(beanGst==null){
						beanGst	=	new PatientServiceWiseGstTbl();
					}
					if(bean.getEpisodeDetailsTbl().getEpisodeType()!=null){
						episodeType=bean.getEpisodeDetailsTbl().getEpisodeType();
					}
					if(request.getParameter("serviceRenderId"+i)!=null && !request.getParameter("serviceRenderId"+i).equals("")){
						bean.setServiceRenderedId(Integer.parseInt(request.getParameter("serviceRenderId"+i)));
					}
					if(conEmp==null){
						conEmp=bean.getEpisodeDetailsTbl().getEmpDetailsTbl();
					}
					serviceAliasFlag=false;
					serviceCodeFlag=false;
					servicePriceFlag=false;
					if(bean.getServiceAlias()!=null && !bean.getServiceAlias().equalsIgnoreCase(request.getParameter("modifySerAlias"+i))){
						serviceAliasFlag=true;
					}
					if(bean.getServiceCode()!=null && !bean.getServiceCode().equalsIgnoreCase(request.getParameter("modifySerCode"+i))){
						serviceCodeFlag=true;
					}
					modifySerP = 0.0;
					if(request.getParameter("modifySerPrice"+i)!=null && !request.getParameter("modifySerPrice"+i).equals("")){
						modifySerP = Double.parseDouble(request.getParameter("modifySerPrice"+i));
					}
					if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && modifySerP>4999 && !bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("ICU")
							&& !bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
							!bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
						beanGst.setCgstPercentage(modifySerP*0.025);
						beanGst.setSgstPercentage(modifySerP*0.025);
					}else{
						beanGst.setCgstPercentage(0);
						beanGst.setSgstPercentage(0);
					}
					
					if(bean.getServicePrice()!=modifySerP){ //prince not entered means 0 price
						servicePriceFlag=true;
						dao.updateAndAssignPriceToPayerInApportioment(episodeId,servRenderedId,modifySerP);
					}
					if(servicePriceFlag && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
						bean.setRoomCharges(0.00);
						bean.setMedicalSupportFacility(0.00);
						bean.setAddnlMedicalSupportFacility(0.00);
						bean.setNursingCare(0.00);
						bean.setAddnlNursingCare(0.00);
						bean.setLuxuryTaxAmount(0.00);
					}
					if(serviceAliasFlag || serviceCodeFlag || servicePriceFlag){
						bean.setUpdatedBy(genBy);
						bean.setUpdatedDate(new Date(System.currentTimeMillis()));
						beanGst.setUpdatedBy(genBy);
						beanGst.setUpdatedDatetime(new Date(System.currentTimeMillis()));
					}
					if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116")){
						beanGst.setEpisodeServiceRenderedTbl(bean);
						util.update(beanGst);
					}
					if(request.getParameter("modifySerCode"+i)!=null && !request.getParameter("modifySerCode"+i).equals("")){
						bean.setServiceCode(request.getParameter("modifySerCode"+i));
					}
					if(request.getParameter("modifySerAlias"+i)!=null && !request.getParameter("modifySerAlias"+i).equals("")){
						serviceAlias = request.getParameter("modifySerAlias"+i);
					}
					bean.setServiceAlias(serviceAlias);
					bean.setServicePrice(modifySerP);
					if(request.getParameter("deleteService"+i)!=null && !request.getParameter("deleteService"+i).equals("")){
						bean.setDeleteFlag((byte)0);
						//sohaib
						bean.setUpdatedBy(genBy);
						bean.setUpdatedDate(new Date(System.currentTimeMillis()));
						beanGst.setUpdatedBy(genBy);
						beanGst.setUpdatedDatetime(new Date(System.currentTimeMillis()));
						if(deletedServIds.equals("")){
							deletedServIds = bean.getServiceRenderedId().toString();
						}else{
							deletedServIds = deletedServIds+","+bean.getServiceRenderedId().toString();
						}
					}
					bean.setDiscountHeaderTbl(null);
					bean.setDiscountFlag((byte)0);
					flag=util.update(bean);
					
					if(episodeType.equalsIgnoreCase("emg") && (bean.getDeleteFlag()==0 ||  servicePriceFlag)){
						discList.add(bean);
					}
				}
			}
			if(!episodeType.equalsIgnoreCase("emg")){
				dao.deleteDiscountAntPaymentApportionmentItems(patientId,episodeId);
				if(!deletedServIds.equals("") && apportinmentFlag){
					dao.deleteApportionmentForDeletedItems(deletedServIds,episodeId);
				}
			}else{
				dao.updateDiscountForEmergency(patientId,episodeId);
			}
			int serRows			=	0 ;
			if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
				serRows		=	Integer.parseInt(request.getParameter("serviceTblLength"));
			}
			MsMatServiceHeaderSpTbl matSer=null;
			MasterMaterialGroupSpTbl matSergrp=null;
			MasterDepartmentTbl dept=null;
			String orderId	=	"";
			int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
			if(serRows>0){
				orderId	=	util.getCurrentRunningOrderNumberAndUpdate(2248,year,user.getMasterServiceEntityTbl().getServiceEntityId(),"");
			}
			int duration =1;
			Double servicePrice = 0d;
			for(int i=1;i<=serRows;i++){
				
				duration =1;
				if(request.getParameter("frequency"+i)!=null && !request.getParameter("frequency"+i).equals("")){
				}
				if(request.getParameter("durationS"+i)!=null && !request.getParameter("durationS"+i).equals("")){
					duration = Integer.parseInt(request.getParameter("durationS"+i));
				}
				/*for(int j=1;j<=noOfRows;j++){*/
						EpisodeServiceRenderedTbl  esr  = new EpisodeServiceRenderedTbl();
						PatientServiceWiseGstTbl  esrGst  = new PatientServiceWiseGstTbl();
						ProfessionalChargesTbl pc	= new ProfessionalChargesTbl();
						esr.setPatientDetailsTbl(pat);
						esr.setEpisodeDetailsTbl(epd);
						esr.setEmpDetailsTblOnBehalfOrderBy(user.getEmpDetailsTbl());
						esr.setQuantity(duration);
						if(request.getParameter("serviceGroup"+i)!=null && !request.getParameter("serviceGroup"+i).equals("")){
							matSergrp=new MasterMaterialGroupSpTbl();
							matSergrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("serviceGroup"+i)));
						}
						esr.setMasterMaterialGroupSpTbl(matSergrp);
						esr.setServiceAvail((byte)1);
						esr.setConfirmedQty(duration);
						if(request.getParameter("department"+i)!=null && !request.getParameter("department"+i).equals("")
								 && Integer.parseInt(request.getParameter("department"+i)) != 0){
							dept=new MasterDepartmentTbl();
							dept.setDeptId(Integer.parseInt(request.getParameter("department"+i)));
							esr.setMasterDepartmentTbl(dept);
						}
						
						if(request.getParameter("service"+i)!=null && !request.getParameter("service"+i).equals("")){
							matSer=new MsMatServiceHeaderSpTbl();
							matSer.setMaterialServiceSpId(request.getParameter("service"+i));
						}
						esr.setMsMatServiceHeaderSpTbl(matSer);
						MsServicePackRateTbl serPack=null;
						MsServicePackRateTbl msSerPackObj =null;
						if(request.getParameter("serPackId"+i) != null && !request.getParameter("serPackId"+i).equals("")) {
							serPack=new MsServicePackRateTbl();
							serPack.setServicePackRateId(Integer.parseInt(request.getParameter("serPackId"+i)));
							msSerPackObj=(MsServicePackRateTbl)util.getObject("MsServicePackRateTbl", "servicePackRateId", "", Integer.parseInt(request.getParameter("serPackId"+i)), 0);
						}
						esr.setMsServicePackRateTbl(serPack);
						servicePrice = 0d;
						if(request.getParameter("servicePrice"+i)!=null && !request.getParameter("servicePrice"+i).equals("")){
							servicePrice = Double.parseDouble(request.getParameter("servicePrice"+i));
							esr.setServicePrice(servicePrice);
							if(esr.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && servicePrice>4999 &&  msSerPackObj.getMasterRateTypeTbl()!=null && msSerPackObj.getMasterRateTypeTbl().getRateTypeCode()!=null && !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
									&& !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
									!msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
								esrGst.setCgstPercentage(servicePrice*0.025);
								esrGst.setSgstPercentage(servicePrice*0.025);
							}else{
								esrGst.setCgstPercentage(0d);
								esrGst.setSgstPercentage(0d);
							}
						} else {
							esr.setServicePrice(0d);
							esrGst.setCgstPercentage(0d);
							esrGst.setSgstPercentage(0d);
						}
						esr.setDeleteFlag((byte)1);
						if(orderId!=null && !orderId.equals("")){
							esr.setOrderId(orderId);
						}
						if(request.getParameter("frequency"+i)!=null && !request.getParameter("frequency"+i).equals("")){
							esr.setDosage(request.getParameter("frequency"+i));  
						}
						if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
							esr.setDurationUom(request.getParameter("uom"+i));
						}
						if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equals("")){
							esr.setPharmacyDuration(request.getParameter("duration"+i)); 
						}
						if(request.getParameter("serReasons"+i)!=null && !request.getParameter("serReasons"+i).equals("")){
							esr.setReasonForProcedures(request.getParameter("serReasons"+i)); 
						}
						if(request.getParameter("serComments"+i)!=null && !request.getParameter("serComments"+i).equals("")){
							esr.setRemarks(request.getParameter("serComments"+i)); 
						}
						if(request.getParameter("serPriority"+i)!=null && !request.getParameter("serPriority"+i).equals("")){
							esr.setPriority((byte)1); 
						}else{
							esr.setPriority((byte)0); 
						}
						if(request.getParameter("serviceAlias"+i)!=null && !request.getParameter("serviceAlias"+i).equals("")){
							 esr.setServiceAlias(request.getParameter("serviceAlias"+i));
						}
						if(request.getParameter("serviceCode"+i)!=null && !request.getParameter("serviceCode"+i).equals("")){
							 esr.setServiceCode(request.getParameter("serviceCode"+i));
						}
						esr.setMsCustomerSpTbl(epPlan.getMsCustomerSpTbl());
						esr.setGeneratedTime(new Date(System.currentTimeMillis()));
						esr.setPharmacyConfirmQuantity(0);
						esr.setDiscountFlag((byte)0);
						esr.setPaymentFlag((byte)0);
						esr.setDeleteFlag((byte)1);
						esr.setBomId(0);
						esr.setServiceStatus((byte)0);
						esr.setCaptureFrom("Change Service Price");
						esr.setUpdatedBy(genBy);
						esr.setUpdatedDate(new Date(System.currentTimeMillis()));
						esr.setGeneratedBy(genBy);
						
						esrGst.setUpdatedBy(genBy);
						esrGst.setUpdatedDatetime(new Date(System.currentTimeMillis()));
						esrGst.setGeneratedBy(genBy);
						esrGst.setGeneratedDate(new Date(System.currentTimeMillis()));
						//saving bed components
						if(request.getParameter("roomCharge"+i) != null && !request.getParameter("roomCharge"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
							esr.setRoomCharges(Double.parseDouble(request.getParameter("roomCharge"+i)));
						}
						if(request.getParameter("nursingCare"+i) != null && !request.getParameter("nursingCare"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
							esr.setNursingCare(Double.parseDouble(request.getParameter("nursingCare"+i)));
						}
						if(request.getParameter("medicalSupportFacility"+i) != null && !request.getParameter("medicalSupportFacility"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
							esr.setMedicalSupportFacility(Double.parseDouble(request.getParameter("medicalSupportFacility"+i)));
						}
						if(request.getParameter("addnlNursingCare"+i) != null && !request.getParameter("addnlNursingCare"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
							esr.setAddnlNursingCare(Double.parseDouble(request.getParameter("addnlNursingCare"+i)));
						}
						if(request.getParameter("addnlMedicalSupportFacility"+i) != null && !request.getParameter("addnlMedicalSupportFacility"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
							esr.setAddnlMedicalSupportFacility(Double.parseDouble(request.getParameter("addnlMedicalSupportFacility"+i)));
						}
						if(request.getParameter("luxuryTaxAmt"+i) != null && !request.getParameter("luxuryTaxAmt"+i).equals("") && !request.getParameter("luxuryTaxAmt"+i).equals("undefined")) {
							esr.setLuxuryTaxAmount(Double.parseDouble(request.getParameter("luxuryTaxAmt"+i)));
						}
						if(request.getParameter("bedId"+i) != null && !request.getParameter("bedId"+i).equals("") && !request.getParameter("bedId"+i).equals("undefined")) {
							MasterBedTbl bed = new MasterBedTbl();
							bed.setBedId(Integer.parseInt(request.getParameter("bedId"+i)));
							esr.setMasterBedTbl(bed);
						}
						if(request.getParameter("orderDate"+i)!=null && !request.getParameter("orderDate"+i).equalsIgnoreCase("")){
							esr.setGeneratedDate(sdf.parse(request.getParameter("orderDate"+i)));
						}else{
							esr.setGeneratedDate(new Date(System.currentTimeMillis()));
						}
						EmpDetailsTbl emp=null;
						if(request.getParameter("serdoctor"+i)!=null && !request.getParameter("serdoctor"+i).equalsIgnoreCase("")){
							emp=new EmpDetailsTbl();
							emp.setEmployeeId(Long.parseLong(request.getParameter("serdoctor"+i)));
							esr.setEmpDetailsTblOnBehalfOrderBy(emp);
						}else if(conEmp!=null){
							esr.setEmpDetailsTblOnBehalfOrderBy(conEmp);
						}else{
							esr.setEmpDetailsTblOnBehalfOrderBy(user.getEmpDetailsTbl());
						}
						esr.setIsCompletelyPaid((byte)0);
						esr.setProcessId(request.getParameter("episodeId"));
						esr.setAuthorizeFlag((byte)0);
						//added field for refund
						esr.setRefundFlag((byte)0);
						
						flag=util.save(esr);
						if(flag){
							esrGst.setEpisodeServiceRenderedTbl(esr);
							if(esr.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString().equals("116") && servicePrice>4999 &&  msSerPackObj.getMasterRateTypeTbl()!=null && msSerPackObj.getMasterRateTypeTbl().getRateTypeCode()!=null && !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equalsIgnoreCase("ICU")
									&& !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("NICU") && !msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("SUTE") &&
									!msSerPackObj.getMasterRateTypeTbl().getRateTypeCode().equals("MBWO")){
								util.save(esrGst);
							}
							
						}
						pc.setPatientDetailsTbl(pat);
						pc.setEpisodeDetailsTbl(epd);
						pc.setEpisodeServiceRenderedTbl(esr);
						EmpDetailsTbl emp1	= null;
						if(request.getParameter("doctorName"+i)!=null && !request.getParameter("doctorName"+i).equalsIgnoreCase("")){
							emp1=new EmpDetailsTbl();
							emp1.setEmployeeId(Long.parseLong(request.getParameter("doctorName"+i)));
						}
						pc.setEmpDetailsTbl(emp1);
						 flag = util.save(pc);
						if(request.getParameter("empId"+i)!=null && !request.getParameter("empId"+i).equalsIgnoreCase("")){
							dao.updateOtShedule(patientId,episodeId,request.getParameter("empId"+i));	
						}	
			}
			EpisodeServiceRenderedTbl espd = null;
			MasterDepartmentTbl mdtd 		= null;
			EmpDetailsTbl emp				=	new EmpDetailsTbl();
			MasterMaterialGroupSpTbl matGrp	=	null;
			MasterRouteTbl route = null;
			int drugTblLen = 0;
			if(request.getParameter("drugstablelength")!=null && !request.getParameter("drugstablelength").equalsIgnoreCase("")){
				drugTblLen = Integer.parseInt(request.getParameter("drugstablelength"));
			}
			java.util.Date resultdate =	new java.util.Date(System.currentTimeMillis());
			int quant = 0;
			for(int i = 1; i<=drugTblLen; i++){
				espd = new EpisodeServiceRenderedTbl();
				mdtd 		= new MasterDepartmentTbl();
				espd.setPatientDetailsTbl(pat);
				espd.setEpisodeDetailsTbl(epd);
				espd.setEmpDetailsTblOnBehalfOrderBy(emp);
				if(request.getParameter("hdrugss"+i)!=null && !request.getParameter("hdrugss"+i).equals("")){
					matSer	=	new MsMatServiceHeaderSpTbl();
					matSer.setMaterialServiceSpId(request.getParameter("hdrugss"+i));
					espd.setMsMatServiceHeaderSpTbl(matSer);
				}
				if(request.getParameter("hDeptId"+i)!=null && !request.getParameter("hDeptId"+i).equals("")){
					mdtd=new MasterDepartmentTbl();
					mdtd.setDeptId(Integer.parseInt(request.getParameter("hDeptId"+i)));
					espd.setMasterDepartmentTbl(mdtd);
				}
				if(request.getParameter("hSerGrpId"+i)!=null && !request.getParameter("hSerGrpId"+i).equals("")){
					matGrp=new MasterMaterialGroupSpTbl();
					matGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("hSerGrpId"+i)));
					espd.setMasterMaterialGroupSpTbl(matGrp);
				}
				if(request.getParameter("route"+i)!=null && !request.getParameter("route"+i).equals("")){
					route	=	new MasterRouteTbl();
					route.setRouteCode(request.getParameter("route"+i));
				}
				if(request.getParameter("startTime"+i)!=null && !request.getParameter("startTime"+i).equalsIgnoreCase("")){
					String tim[]=request.getParameter("startTime"+i).split(":");
					Calendar cal = Calendar.getInstance();
					cal.set(Calendar.HOUR_OF_DAY,Integer.parseInt(tim[0]));
					cal.set(Calendar.MINUTE,Integer.parseInt(tim[1]));
					cal.set(Calendar.SECOND,0);
					cal.set(Calendar.MILLISECOND,0);
					espd.setMarStartTime(cal.getTime());
				}
				quant 		=	0;
				if(request.getParameter("hQuantity"+i)!=null && !request.getParameter("hQuantity"+i).equals("")){
					quant = Integer.parseInt(request.getParameter("hQuantity"+i));
				}
				espd.setQuantity(quant);
				espd.setConfirmedQty(quant);
				servicePrice = 0d;
				if(request.getParameter("price"+i)!=null && !request.getParameter("price"+i).equals("")){					
					servicePrice = Double.parseDouble(request.getParameter("price"+i));
					espd.setServicePrice(servicePrice);
				}else{
					espd.setServicePrice(0.00);
				}
				
				espd.setServiceAvail((byte )1);
				if(epPlan!=null){
					espd.setMsCustomerSpTbl(epPlan.getMsCustomerSpTbl());
				}
				String dosages	=	"";
				double dosageQty=0.00;
				if(request.getParameter("dosages"+i)!=null && !request.getParameter("dosages"+i).equalsIgnoreCase("")){
					espd.setDosage(request.getParameter("dosages"+i));
					dosages     = request.getParameter("dosages"+i);
				}
				String durationUom    = "";
				if(request.getParameter("durationUom"+i)!=null && !request.getParameter("durationUom"+i).equalsIgnoreCase("")){
					espd.setDurationUom(request.getParameter("durationUom"+i));
					durationUom        = request.getParameter("durationUom"+i);
				}
				if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equalsIgnoreCase("")){
					espd.setPharmacyDuration(request.getParameter("duration"+i));
				}
				if(request.getParameter("dosageQty"+i)!=null && !request.getParameter("dosageQty"+i).equalsIgnoreCase("")){
					espd.setDosageQuantity(request.getParameter("dosageQty"+i));
					dosageQty=Double.parseDouble(request.getParameter("dosageQty"+i));
				}
				if(request.getParameter("date"+i)!=null && !request.getParameter("date"+i).equalsIgnoreCase("")){
					espd.setGeneratedDate(sdf.parse(request.getParameter("date"+i)));
				}
				
				if(request.getParameter("buildMar"+i)!=null && !request.getParameter("buildMar"+i).equals("")){
					espd.setMarFlag((byte)1); 
				}else{
					espd.setMarFlag((byte)0); 
				}
				if(request.getParameter("predescription"+i)!=null && !request.getParameter("predescription"+i).equalsIgnoreCase("")){
					espd.setRemarks(request.getParameter("predescription"+i));
				}
				if(request.getParameter("doctor"+i)!=null && !request.getParameter("doctor"+i).equals("")){
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("doctor"+i)));
					espd.setEmpDetailsTblOnBehalfOrderBy(emp);
				}else if(conEmp!=null){
					espd.setEmpDetailsTblOnBehalfOrderBy(conEmp);
				}else{
					espd.setEmpDetailsTblOnBehalfOrderBy(user.getEmpDetailsTbl());
				}
				if(espd.getGeneratedDate()!=null){
					if(request.getParameter("date"+i)!=null && !request.getParameter("date"+i).equalsIgnoreCase("")){
						espd.setGeneratedDate(sdf.parse(request.getParameter("date"+i)));
					}
				}
				espd.setPharmacyConfirmQuantity(0);
				espd.setPriority((byte)0);
				espd.setBomId(0);
				espd.setDiscountFlag((byte)0);
				espd.setPaymentFlag((byte)0);
				espd.setDeleteFlag((byte)1);
				espd.setAuthorizeFlag((byte)0);
				espd.setDosage(dosages);
				espd.setDurationUom(durationUom);
				espd.setDosageQuantity(""+dosageQty);
				espd.setGeneratedBy(genBy);				
				espd.setGeneratedTime(resultdate);
				espd.setUpdatedBy(genBy);
				espd.setUpdatedDate(resultdate);
				espd.setCaptureFrom("Change Service Price");				
				espd.setServiceStatus((byte)0);
				espd.setIsCompletelyPaid((byte)0);
				espd.setProcessId(espd.getEpisodeDetailsTbl().getEpisodeId());
				if(orderId!=null && !orderId.equals("")){
					espd.setOrderId(orderId);
				}
				espd.setDsNoteFlag("0");
				synchronized (this) {
					flag = dao.save(espd);
				}
			}
			
			int consumableTblLen = 0;
			if(request.getParameter("consumablestablelength")!=null && !request.getParameter("consumablestablelength").equalsIgnoreCase("")){
				consumableTblLen = Integer.parseInt(request.getParameter("consumablestablelength"));
			}
			resultdate = new java.util.Date(System.currentTimeMillis());
			for(int i = 1; i<=consumableTblLen; i++){
				espd = new EpisodeServiceRenderedTbl();
				mdtd 		= new MasterDepartmentTbl();
				espd.setPatientDetailsTbl(pat);
				espd.setEpisodeDetailsTbl(epd);
				espd.setEmpDetailsTblOnBehalfOrderBy(emp);
				if(request.getParameter("hconsumables"+i)!=null && !request.getParameter("hconsumables"+i).equals("")){
					matSer	=	new MsMatServiceHeaderSpTbl();
					matSer.setMaterialServiceSpId(request.getParameter("hconsumables"+i));
					espd.setMsMatServiceHeaderSpTbl(matSer);
				}
				if(request.getParameter("hcDeptId"+i)!=null && !request.getParameter("hcDeptId"+i).equals("")){
					mdtd=new MasterDepartmentTbl();
					mdtd.setDeptId(Integer.parseInt(request.getParameter("hcDeptId"+i)));
					espd.setMasterDepartmentTbl(mdtd);
				}
				if(request.getParameter("hcSerGrpId"+i)!=null && !request.getParameter("hcSerGrpId"+i).equals("")){
					matGrp=new MasterMaterialGroupSpTbl();
					matGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("hcSerGrpId"+i)));
					espd.setMasterMaterialGroupSpTbl(matGrp);
				}
				int quant1 		=	0;
				if(request.getParameter("hCQuantity"+i)!=null && !request.getParameter("hCQuantity"+i).equals("")){
					quant1 = Integer.parseInt(request.getParameter("hCQuantity"+i));
				}
				servicePrice = 0d;
				if(request.getParameter("cprice"+i)!=null && !request.getParameter("cprice"+i).equals("")){					
					servicePrice = Double.parseDouble(request.getParameter("cprice"+i));
					espd.setServicePrice(servicePrice);
				}else{
					espd.setServicePrice(0.00);
				}
				if(request.getParameter("cdate"+i)!=null && !request.getParameter("cdate"+i).equalsIgnoreCase("")){
					espd.setGeneratedDate(sdf.parse(request.getParameter("cdate"+i)));
				}else{
					espd.setGeneratedDate(new Date(System.currentTimeMillis()));
				}
				if(request.getParameter("cdoctor"+i)!=null && !request.getParameter("cdoctor"+i).equals("")){
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("cdoctor"+i)));
					espd.setEmpDetailsTblOnBehalfOrderBy(emp);
				}else if(conEmp!=null){
					espd.setEmpDetailsTblOnBehalfOrderBy(conEmp);
				}else{
					espd.setEmpDetailsTblOnBehalfOrderBy(user.getEmpDetailsTbl());
				}
				espd.setServiceAvail((byte )1);
				espd.setQuantity(quant1);
				espd.setConfirmedQty(quant1);
				espd.setPharmacyConfirmQuantity(0);
				espd.setPriority((byte)0);
				espd.setBomId(0);
				espd.setDiscountFlag((byte)0);
				espd.setPaymentFlag((byte)0);
				espd.setDeleteFlag((byte)1);
				espd.setAuthorizeFlag((byte)0);
				espd.setDosage("");
				espd.setDurationUom("");
				espd.setDosageQuantity("");
				espd.setGeneratedBy(genBy);				
				espd.setGeneratedTime(resultdate);
				espd.setUpdatedBy(genBy);
				espd.setUpdatedDate(resultdate);
				espd.setCaptureFrom("Change Service Price");				
				espd.setServiceStatus((byte)0);
				espd.setIsCompletelyPaid((byte)0);
				espd.setDsNoteFlag("0");
				espd.setProcessId(espd.getEpisodeDetailsTbl().getEpisodeId());
				if(orderId!=null && !orderId.equals("")){
					espd.setOrderId(orderId);
				}
				espd.setRemarks("");
				synchronized (this) {
					flag = dao.save(espd);
				}
			}
			if(flag){
				request.setAttribute("status", "Services Updated Successfully");
			}else{
				request.setAttribute("status", "Failed to Modify Services");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
}
