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

import com.cgsl.neura.bean.CounsellingDiagnosisTbl;
import com.cgsl.neura.bean.CounsellingProceduresTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterCptCodeTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterIcdCodesTbl;
import com.cgsl.neura.bean.MasterPayerInsuranceTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MedicalCounsellingTbl;
import com.cgsl.neura.bean.MsCustAcctGrpSpTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.SurgicalNonPackageTbl;
import com.cgsl.neura.bean.SurgicalPackageTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.ExcelFileCreation;
//import com.cgsl.neura.utility.JCOUtility;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * June 28, 2016
 * @author shravani
 * @version
 */
@SuppressWarnings({"unchecked"})
public class FinancialCounsellingDBAction extends DispatchAction {
	
	org.apache.log4j.Logger log			=	Logger.getLogger(FinancialCounsellingDBAction.class);
	Utility util=Utility.getInstance();
	//JCOUtility jcoUtil=JCOUtility.getInstance();
	ExcelFileCreation file=ExcelFileCreation.getInstance();
	FinancialCounsellingDAO dao=new FinancialCounsellingDAO();
	SimpleDateFormat sdf1					=	new SimpleDateFormat("dd/MM/yyyy");
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward saveMedicalCounsel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: medsave Method :-----");
		try{
			MedicalCounsellingTbl medCoun				=	new MedicalCounsellingTbl() ;
			PatientDetailsTbl patDe = null;
			MsCustAcctGrpSpTbl custAccnt = null;
			MasterPayerInsuranceTbl payer =null;
			MsCustomerSpTbl cust =null;
			EmpDetailsTbl emp = null;
			MasterIcdCodesTbl icd =null;
			MasterRateTypeTbl opted = null;
			MasterRateTypeTbl eligible = null;
			MasterRateTypeTbl upgrade = null;
			MasterDepartmentTbl dept = null;
			MsServicePackRateTbl servicerate = null;
			CounsellingDiagnosisTbl diagitem = null;
			int year = 	Calendar.getInstance().get(Calendar.YEAR);
			java.util.Date genDate = new java.util.Date(System.currentTimeMillis());
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy =	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patDe = new PatientDetailsTbl();
				patDe.setPatientId(request.getParameter("patientId"));	
			}
			medCoun.setPatientDetailsTbl(patDe);
			if(request.getParameter("category")!=null && !request.getParameter("category").equals("")){
				cust = new MsCustomerSpTbl();
				cust.setCustomerSpCode(request.getParameter("category"));
			}
			medCoun.setMsCustomerSpTbl(cust);
			if(request.getParameter("rateType")!=null && !request.getParameter("rateType").equals("")){
				custAccnt = new MsCustAcctGrpSpTbl();
				custAccnt.setCustAcctGrpSpCode(request.getParameter("rateType"));
			}
			medCoun.setMsCustAcctGrpSpTbl(custAccnt);
			if(request.getParameter("subCategory")!=null && !request.getParameter("subCategory").equals("")){
				payer =new MasterPayerInsuranceTbl();
				payer.setPayerInsuranceCode(request.getParameter("subCategory"));
			}
			medCoun.setMasterPayerInsuranceTbl(payer);
			
			if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equals("")){
				dept = new MasterDepartmentTbl();
				dept.setDeptId(Integer.parseInt(request.getParameter("deptId")));
			}
			medCoun.setMasterDepartmentTbl(dept);
			
			if(request.getParameter("consultingDoctor")!=null && !request.getParameter("consultingDoctor").equals("")){
				emp = new EmpDetailsTbl();
				emp.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
			}
			medCoun.setEmpDetailsTbl(emp);
			if(request.getParameter("sumInsured")!=null && !request.getParameter("sumInsured").equals("")){
				medCoun.setTotalInsured(Integer.parseInt(request.getParameter("sumInsured")));
			}
			
			if(request.getParameter("diagnosis")!=null && !request.getParameter("diagnosis").equals("")){
				icd = new MasterIcdCodesTbl();
				icd.setIcdCodeId(Integer.parseInt(request.getParameter("diagnosis")));
			}
			medCoun.setMasterIcdCodesTbl(icd);
			if(request.getParameter("admDate")!=null && !request.getParameter("admDate").equals("")){
				medCoun.setAdmissionDate(sdf1.parse(request.getParameter("admDate")));
			}
			if(request.getParameter("DepositReq")!=null && !request.getParameter("DepositReq").equals("")){
				medCoun.setDepositRequested(request.getParameter("DepositReq"));
			}
			if(request.getParameter("estimateDays")!=null && !request.getParameter("estimateDays").equals("")){
				medCoun.setEstimationProvided(request.getParameter("estimateDays"));
			}
			if(request.getParameter("counselDate")!=null && !request.getParameter("counselDate").equals("")){
				medCoun.setCounsellingDate(sdf1.parse(request.getParameter("counselDate")));
			}
			if(request.getParameter("roomEligble")!=null && !request.getParameter("roomEligble").equals("")){
				eligible = new MasterRateTypeTbl();
				eligible.setRateTypeId(Integer.parseInt(request.getParameter("roomEligble")));
			}
			medCoun.setMasterRateTypeTblEligible(eligible);
			
			if(request.getParameter("roomOpted")!=null && !request.getParameter("roomOpted").equals("")){
				String optedArray[] = request.getParameter("roomOpted").split("---");
				servicerate = new MsServicePackRateTbl(); 
				servicerate.setServicePackRateId(Integer.parseInt(optedArray[0].toString()));
			}
			medCoun.setMsServicePackRateTbl(servicerate);
			if(request.getParameter("roomUpgrade")!=null && !request.getParameter("roomUpgrade").equals("")){
				upgrade = new MasterRateTypeTbl();
				upgrade.setRateTypeId(Integer.parseInt(request.getParameter("roomUpgrade")));
			}
			medCoun.setMasterRateTypeTblUpgrade(upgrade);
			if(request.getParameter("counselBy")!=null && !request.getParameter("counselBy").equals("")){
				medCoun.setCounselledBy(request.getParameter("counselBy"));
			}
			if(request.getParameter("roomRent")!=null && !request.getParameter("roomRent").equals("")){
				medCoun.setRoomRent(Double.parseDouble(request.getParameter("roomRent")));
			}
			if(request.getParameter("consumCharge")!=null && !request.getParameter("consumCharge").equals("")){
				medCoun.setDrugs(request.getParameter("consumCharge"));
			}
			if(request.getParameter("bedProc")!=null && !request.getParameter("bedProc").equals("")){
				medCoun.setBedProcedures(request.getParameter("bedProc"));
			}
			if(request.getParameter("bloodProduct")!=null && !request.getParameter("bloodProduct").equals("")){
				medCoun.setBloodProduct(request.getParameter("bloodProduct"));
			}
			if(request.getParameter("charge")!=null && request.getParameter("charge").equalsIgnoreCase("actuals")){
				if(request.getParameter("icuActuals")!=null && !request.getParameter("icuActuals").equals("")){
					medCoun.setIcuactuals(request.getParameter("icuActuals"));
				}
				if(request.getParameter("investigationsActuals")!=null && !request.getParameter("investigationsActuals").equals("")){
					medCoun.setInvestigationsactuals(request.getParameter("investigationsActuals"));
				}
				if(request.getParameter("doctorActuals")!=null && !request.getParameter("doctorActuals").equals("")){
					medCoun.setDoctoractuals(request.getParameter("doctorActuals"));
				}
			}else{
				if(request.getParameter("icuDays")!=null && !request.getParameter("icuDays").equals("")){
					medCoun.setIcuDays(Long.parseLong(request.getParameter("icuDays")));
				}
				if(request.getParameter("icuCharge")!=null && !request.getParameter("icuCharge").equals("")){
					medCoun.setIcuRate(Long.parseLong(request.getParameter("icuCharge")));
				}
				if(request.getParameter("icuEstimate")!=null && !request.getParameter("icuEstimate").equals("")){
					medCoun.setIcuTotal(Long.parseLong(request.getParameter("icuEstimate")));
				}
				if(request.getParameter("investDays")!=null && !request.getParameter("investDays").equals("")){
					medCoun.setInvestigationDays(Integer.parseInt(request.getParameter("investDays")));
				}
				if(request.getParameter("investCharge")!=null && !request.getParameter("investCharge").equals("")){
					medCoun.setInvestigationRate(Long.parseLong(request.getParameter("investCharge")));
				}
				if(request.getParameter("investEstimate")!=null && !request.getParameter("investEstimate").equals("")){
					medCoun.setInvestigationTotal(Long.parseLong(request.getParameter("investEstimate")));
				}
				if(request.getParameter("docFeeDays")!=null && !request.getParameter("docFeeDays").equals("")){
					medCoun.setDocDays(Integer.parseInt(request.getParameter("docFeeDays")));
				}
				if(request.getParameter("docFeeCharge")!=null && !request.getParameter("docFeeCharge").equals("")){
					medCoun.setDocFee(Double.parseDouble(request.getParameter("docFeeCharge")));
				}
				if(request.getParameter("docFeeEstimate")!=null && !request.getParameter("docFeeEstimate").equals("")){
					medCoun.setDocFeeTotal(Double.parseDouble(request.getParameter("docFeeEstimate")));
				}
				if(request.getParameter("dmoFeeDays")!=null && !request.getParameter("dmoFeeDays").equals("")){
					medCoun.setDmoDays(Integer.parseInt(request.getParameter("dmoFeeDays")));
				}
				if(request.getParameter("dmoFeeCharge")!=null && !request.getParameter("dmoFeeCharge").equals("")){
					medCoun.setDmoFee(Double.parseDouble(request.getParameter("dmoFeeCharge")));
				}
				if(request.getParameter("dmoFeeEstimate")!=null && !request.getParameter("dmoFeeEstimate").equals("")){
					medCoun.setDmoFeeTotal(Double.parseDouble(request.getParameter("dmoFeeEstimate")));
				}
			}
			 if(request.getParameter("doctorFee")!=null && !request.getParameter("doctorFee").equals("")){
					medCoun.setConsultFee(Double.parseDouble(request.getParameter("doctorFee")));
			}
			if(request.getParameter("addAdmFee")!=null && !request.getParameter("addAdmFee").equals("")){
				medCoun.setAddAdminCharge(Double.parseDouble(request.getParameter("addAdmFee")));
			}
			if(request.getParameter("estimateAmount")!=null && !request.getParameter("estimateAmount").equals("")){
				medCoun.setEstimatedAmount(Double.parseDouble(request.getParameter("estimateAmount")));
			}
			 boolean saveFlag = util.save(medCoun);
			if(saveFlag) {
				diagitem = new CounsellingDiagnosisTbl();
				int totRows			=	0;
				
				if(request.getParameter("diagTblLength")!=null && !request.getParameter("diagTblLength").equals("")) {
					totRows					=	Integer.parseInt(request.getParameter("diagTblLength"));
				}		
				
				for(int i=1;i<=totRows;i++) {
					
					if(request.getParameter("descId"+i)!=null && !request.getParameter("descId"+i).equals("")){
						icd = new MasterIcdCodesTbl();
						icd.setIcdCodeId(Integer.parseInt(request.getParameter("descId"+i)));
					}
					diagitem.setMasterIcdCodesTbl(icd);
					if(request.getParameter("cost"+i)!=null && !request.getParameter("cost"+i).equals("")){
						diagitem.setPrice(Double.parseDouble(request.getParameter("cost"+i)));
					}
					
					diagitem.setGeneratedBy(genBy);
					diagitem.setGeneratedDate(genDate);
					
					diagitem.setMedicalCounsellingTbl(medCoun);
					boolean serreneredFlag	=	false;
					serreneredFlag	=	util.save(diagitem);
					
				}
				
				 	request.setAttribute("status","Successfully Saved ");
					Integer medicalPrint=dao.printMedicalConselling(medCoun,request);
				 	request.setAttribute("medicalPrint", medicalPrint);
			}else {
				request.setAttribute("status"," Failed to save");
			}
			return mapping.findForward("success");
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("success");
		}
		}
	
	public ActionForward saveSurgicalCounsel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: saveSurgicalCounsel Method :-----");
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy =	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			int year = 	Calendar.getInstance().get(Calendar.YEAR);
			java.util.Date genDate = new java.util.Date(System.currentTimeMillis());
			SurgicalPackageTbl surCon = new SurgicalPackageTbl();
			PatientDetailsTbl patDe = null;
			MasterPayerInsuranceTbl payer =null;
			MsCustAcctGrpSpTbl custAccnt = null;
			MsCustomerSpTbl cust =null;
			EmpDetailsTbl emp = null;
			MasterCptCodeTbl cpt =null;
			MasterRateTypeTbl opted = null;
			MasterRateTypeTbl eligible = null;
			MasterRateTypeTbl upgrade = null;
			MasterDepartmentTbl dept =null;
			MsServicePackRateTbl servicerate = null;
			MasterIcdCodesTbl  icd = null;
			CounsellingDiagnosisTbl diagitem       =  null;
			MsMatServiceHeaderSpTbl servicetbl = null;
			CounsellingProceduresTbl counproc = null;
			if(request.getParameter("surpatientId")!=null && !request.getParameter("surpatientId").equals("")){
				patDe = new PatientDetailsTbl();
				patDe.setPatientId(request.getParameter("surpatientId"));
			}
			surCon.setPatientDetailsTbl(patDe);
			if(request.getParameter("surpatientName")!=null && !request.getParameter("surpatientName").equals("")){
				surCon.setPatientName(request.getParameter("surpatientName"));
			}
			if(request.getParameter("deptIdsur")!=null && !request.getParameter("deptIdsur").equals("")){
				dept = new MasterDepartmentTbl();
				dept.setDeptId(Integer.parseInt(request.getParameter("deptIdsur")));
			}
			surCon.setMasterDepartmentTbl(dept);
			
			if(request.getParameter("surdoctor")!=null && !request.getParameter("surdoctor").equals("")){
				emp = new EmpDetailsTbl();
				emp.setEmployeeId(Long.parseLong(request.getParameter("surdoctor")));
			}
			surCon.setEmpDetailsTbl(emp);
			if(request.getParameter("consultationfee")!=null && !request.getParameter("consultationfee").equals("")){
				surCon.setConsultationFee(Double.parseDouble(request.getParameter("consultationfee")));
			}
			if(request.getParameter("suradmDate")!=null && !request.getParameter("suradmDate").equals("")){
				surCon.setAdmissionDate(sdf1.parse(request.getParameter("suradmDate")));
			}
			if(request.getParameter("surestimateDays")!=null && !request.getParameter("surestimateDays").equals("")){
				surCon.setEstimatedDays(Long.parseLong(request.getParameter("surestimateDays")));
			}
			if(request.getParameter("surroomEligble")!=null && !request.getParameter("surroomEligble").equals("")){
				eligible = new MasterRateTypeTbl();
				eligible.setRateTypeId(Integer.parseInt(request.getParameter("surroomEligble")));
			}
			surCon.setMasterRateTypeTblEligible(eligible);
			if(request.getParameter("surroomOpted")!=null && !request.getParameter("surroomOpted").equals("")){
				String optedArray[] = request.getParameter("surroomOpted").split("---");
				servicerate = new MsServicePackRateTbl(); 
				servicerate.setServicePackRateId(Integer.parseInt(optedArray[0].toString()));
			}
			
			surCon.setMsServicePackRateTbl(servicerate);
			System.out.println("----------surroomOpted--------"+request.getParameter("surroomOpted"));
			if(request.getParameter("surroomUpgrade")!=null && !request.getParameter("surroomUpgrade").equals("")){
				upgrade = new MasterRateTypeTbl();
				upgrade.setRateTypeId(Integer.parseInt(request.getParameter("surroomUpgrade")));
			}
			surCon.setMasterRateTypeTblUpgrade(upgrade);
			
			
			if(request.getParameter("surroomRent")!=null && !request.getParameter("surroomRent").equals("")){
				surCon.setRoomRent(Double.parseDouble(request.getParameter("surroomRent")));
			}
			
			if(request.getParameter("surcategory")!=null && !request.getParameter("surcategory").equals("")){
				cust = new MsCustomerSpTbl();
				cust.setCustomerSpCode(request.getParameter("surcategory"));
			}
			surCon.setMsCustomerSpTbl(cust);
			if(request.getParameter("surrateType")!=null && !request.getParameter("surrateType").equals("")){
				custAccnt = new MsCustAcctGrpSpTbl();
				custAccnt.setCustAcctGrpSpCode(request.getParameter("surrateType"));
			}
			surCon.setMsCustAcctGrpSpTbl(custAccnt);
			
			if(request.getParameter("sursubCategory")!=null && !request.getParameter("sursubCategory").equals("")){
				payer =new MasterPayerInsuranceTbl();
				payer.setPayerInsuranceCode(request.getParameter("sursubCategory"));
			}
			surCon.setMasterPayerInsuranceTbl(payer);
			
			if(request.getParameter("sursumInsured")!=null && !request.getParameter("sursumInsured").equals("")){
				surCon.setTotalInsured(Long.parseLong(request.getParameter("sursumInsured")));
			}
			if(request.getParameter("surprocedureCharge")!=null && !request.getParameter("surprocedureCharge").equals("")){
				surCon.setPackageCharges(Long.parseLong(request.getParameter("surprocedureCharge")));
			}
			if(request.getParameter("surexclusionsDetails")!=null && !request.getParameter("surexclusionsDetails").equals("")){
				surCon.setOtherDetails(request.getParameter("surexclusionsDetails"));
			}
			if(request.getParameter("checkedIncusions")!=null && !request.getParameter("checkedIncusions").equals("")){
				surCon.setPackageInclusions(request.getParameter("checkedIncusions"));
			}
			
			if(request.getParameter("checkedExcusions")!=null && !request.getParameter("checkedExcusions").equals("")){
				surCon.setPackageExclusions(request.getParameter("checkedExcusions"));
			}
			
			if(request.getParameter("surinclsionImplants")!=null && !request.getParameter("surinclsionImplants").equals("")){
				surCon.setImplants(request.getParameter("surinclsionImplants"));
			}
			if(request.getParameter("totalSurAmount")!=null && !request.getParameter("totalSurAmount").equals("")){
				surCon.setTotalEstimation(Double.parseDouble(request.getParameter("totalSurAmount")));
			}
			if(request.getParameter("suraddAdmFee")!=null && !request.getParameter("suraddAdmFee").equals("")){
				surCon.setAddAdminCharge(Double.parseDouble(request.getParameter("suraddAdmFee")));
			}
			surCon.setCounselledBy(genBy);
			surCon.setCounsellingDate(genDate);
			
			
			 boolean saveFlag = util.save(surCon);
			if(saveFlag) {
				diagitem = new CounsellingDiagnosisTbl();
				int totRows			=	0;
				if(request.getParameter("diagTblLengthsur")!=null && !request.getParameter("diagTblLengthsur").equals("")) {
					totRows					=	Integer.parseInt(request.getParameter("diagTblLengthsur"));
				}		
				for(int i=1;i<=totRows;i++) {
					if(request.getParameter("descIdsur"+i)!=null && !request.getParameter("descIdsur"+i).equals("")){
						icd = new MasterIcdCodesTbl();
						icd.setIcdCodeId(Integer.parseInt(request.getParameter("descIdsur"+i)));
					}
					diagitem.setMasterIcdCodesTbl(icd);
					if(request.getParameter("costsur"+i)!=null && !request.getParameter("costsur"+i).equals("")){
						diagitem.setPrice(Double.parseDouble(request.getParameter("costsur"+i)));
					}
					diagitem.setGeneratedBy(genBy);
					diagitem.setGeneratedDate(genDate);
					diagitem.setSurgicalPackageTbl(surCon);
					boolean serreneredFlag	=	false;
					serreneredFlag	=	util.save(diagitem);
				}
				
				counproc = new CounsellingProceduresTbl();
				int totRowsproc			=	0;
				if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")) {
					totRowsproc					=	Integer.parseInt(request.getParameter("serviceTblLength"));
				}		
				for(int i=1;i<=totRowsproc;i++) {
					if(request.getParameter("materialid"+i)!=null && !request.getParameter("materialid"+i).equals("")){
						servicetbl = new MsMatServiceHeaderSpTbl();
						servicetbl.setMaterialServiceSpId(request.getParameter("materialid"+i));
					}
					counproc.setMsMatServiceHeaderSpTbl(servicetbl);
					if(request.getParameter("costproc"+i)!=null && !request.getParameter("costproc"+i).equals("")){
						counproc.setPrice(Double.parseDouble(request.getParameter("costproc"+i)));
					}
					counproc.setGeneratedBy(genBy);
					counproc.setGeneratedDate(genDate);
					counproc.setSurgicalPackageTbl(surCon);
					boolean serreneredFlag1	=	false;
					serreneredFlag1	=	util.save(counproc);
				}
				
				
				 	request.setAttribute("status","Successfully Saved ");
				 	Integer surPrint=dao.printSurgicalConselling(surCon,request);
				 	request.setAttribute("suRPdf", surPrint);
			}else {
				request.setAttribute("status","Failed to save");
			}
			return mapping.findForward("success");
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("success");
		}
		}
	public ActionForward saveNonSurCounsel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			log.info("-----: saveNonSurCounsel Method :-----");
			try{
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				HttpSession session = request.getSession(false);
				UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy =	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				int year = 	Calendar.getInstance().get(Calendar.YEAR);
				java.util.Date genDate = new java.util.Date(System.currentTimeMillis());
				SurgicalNonPackageTbl surNonCon = new SurgicalNonPackageTbl();
				PatientDetailsTbl patDe = null;
				MasterPayerInsuranceTbl payer =null;
				MsCustAcctGrpSpTbl custAccnt = null;
				MsCustomerSpTbl cust =null;
				EmpDetailsTbl emp = null;
				MasterCptCodeTbl cpt = null;
				MasterRateTypeTbl opted = null;
				MasterRateTypeTbl eligible = null;
				MasterRateTypeTbl upgrade = null;
				MasterDepartmentTbl dept = null;
				MsServicePackRateTbl servicerate = null;
				CounsellingDiagnosisTbl diagitem =null;
				MasterIcdCodesTbl icd = null;
				CounsellingProceduresTbl counproc =null;
				MsMatServiceHeaderSpTbl service = null;
				if(request.getParameter("surNonpatientId")!=null && !request.getParameter("surNonpatientId").equals("")){
					patDe = new PatientDetailsTbl ();
					patDe.setPatientId(request.getParameter("surNonpatientId"));
				}
				surNonCon.setPatientDetailsTbl(patDe);
				if(request.getParameter("surNonpatientName")!=null && !request.getParameter("surNonpatientName").equals("")){
					surNonCon.setPatientName(request.getParameter("surNonpatientName"));
				}
				
				if(request.getParameter("deptIdNonsur")!=null && !request.getParameter("deptIdNonsur").equals("")){
					dept = new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(request.getParameter("deptIdNonsur")));
				}
				surNonCon.setMasterDepartmentTbl(dept);
				
				if(request.getParameter("surNondoctor")!=null && !request.getParameter("surNondoctor").equals("")){
					emp = new EmpDetailsTbl();
					emp.setEmployeeId(Long.parseLong(request.getParameter("surNondoctor")));
				}
				surNonCon.setEmpDetailsTbl(emp);
				if(request.getParameter("consultationCharges")!=null && !request.getParameter("consultationCharges").equals("")){
					surNonCon.setConsultationFee(Double.parseDouble(request.getParameter("consultationCharges")));
				}
				if(request.getParameter("surNonadmDate")!=null && !request.getParameter("surNonadmDate").equals("")){
					surNonCon.setAdmissionDate(sdf1.parse(request.getParameter("surNonadmDate")));
				}
				if(request.getParameter("surNonestimateDays")!=null && !request.getParameter("surNonestimateDays").equals("")){
					surNonCon.setEstimatedDays(Long.parseLong(request.getParameter("surNonestimateDays")));
				}
				if(request.getParameter("surNonroomEligble")!=null && !request.getParameter("surNonroomEligble").equals("")){
					eligible = new MasterRateTypeTbl();
					eligible.setRateTypeId(Integer.parseInt(request.getParameter("surNonroomEligble")));
				}
				surNonCon.setMasterRateTypeTblByRateTypeIdEligible(eligible);
				
				if(request.getParameter("surNonroomOpted")!=null && !request.getParameter("surNonroomOpted").equals("")){
					String optedArray[] = request.getParameter("surNonroomOpted").split("---");
					servicerate = new MsServicePackRateTbl(); 
					servicerate.setServicePackRateId(Integer.parseInt(optedArray[0].toString()));
				}
				
				surNonCon.setMsServicePackRateTbl(servicerate);
				if(request.getParameter("surNonroomUpgrade")!=null && !request.getParameter("surNonroomUpgrade").equals("")){
					upgrade = new MasterRateTypeTbl();
					upgrade.setRateTypeId(Integer.parseInt(request.getParameter("surNonroomUpgrade")));
				}
				surNonCon.setMasterRateTypeTblByRateTypeIdUpgrade(upgrade);
				if(request.getParameter("surNonroomRent")!=null && !request.getParameter("surNonroomRent").equals("")){
					surNonCon.setRoomRent(Double.parseDouble(request.getParameter("surNonroomRent")));
				}
				if(request.getParameter("surNonCharge")!=null && !request.getParameter("surNonCharge").equals("")){
					surNonCon.setProcedureCharge(Double.parseDouble(request.getParameter("surNonCharge")));
				}
				if(request.getParameter("surNondiagnosis")!=null && !request.getParameter("surNondiagnosis").equals("")){
					cpt = new MasterCptCodeTbl();
					cpt.setCptCodeId(request.getParameter("surNondiagnosis"));
				}
				surNonCon.setMasterCptCodeTbl(cpt);
				
				if(request.getParameter("surnoncategory")!=null && !request.getParameter("surnoncategory").equals("")){
					cust = new MsCustomerSpTbl();
					cust.setCustomerSpCode(request.getParameter("surnoncategory"));
				}
				surNonCon.setMsCustomerSpTbl(cust);
				if(request.getParameter("surnonrateType")!=null && !request.getParameter("surnonrateType").equals("")){
					custAccnt = new MsCustAcctGrpSpTbl();
					custAccnt.setCustAcctGrpSpCode(request.getParameter("surnonrateType"));
				}
				surNonCon.setMsCustAcctGrpSpTbl(custAccnt);
				
				if(request.getParameter("surnonsubCategory")!=null && !request.getParameter("surnonsubCategory").equals("")){
					payer =new MasterPayerInsuranceTbl();
					payer.setPayerInsuranceCode(request.getParameter("surnonsubCategory"));
				}
				surNonCon.setMasterPayerInsuranceTbl(payer);
				
				
				if(request.getParameter("surNonsumInsured")!=null && !request.getParameter("surNonsumInsured").equals("")){
					surNonCon.setTotalInsured(Double.parseDouble(request.getParameter("surNonsumInsured")));
				}
				if(request.getParameter("surNonicuCharges")!=null && !request.getParameter("surNonicuCharges").equals("")){
					surNonCon.setIcuCharges(Double.parseDouble(request.getParameter("surNonicuCharges")));
				}
				if(request.getParameter("consumableCharge")!=null && !request.getParameter("consumableCharge").equals("")){
					surNonCon.setConsumables(request.getParameter("consumableCharge"));
				}
				if(request.getParameter("invest")!=null && !request.getParameter("invest").equals("")){
					surNonCon.setInvestigations(request.getParameter("invest"));
				}
				if(request.getParameter("dmoCharges")!=null && !request.getParameter("dmoCharges").equals("")){
					surNonCon.setDmoCharge(Double.parseDouble(request.getParameter("dmoCharges")));
				}
				if(request.getParameter("cross")!=null && !request.getParameter("cross").equals("")){
					surNonCon.setCrossConsult(Double.parseDouble(request.getParameter("cross")));
				}
				if(request.getParameter("implantsApprox")!=null && !request.getParameter("implantsApprox").equals("")){
					surNonCon.setImplants(request.getParameter("implantsApprox"));
				}
				if(request.getParameter("bloodProducts")!=null && !request.getParameter("bloodProducts").equals("")){
					surNonCon.setBedProcedures(request.getParameter("bloodProducts"));
				}
				if(request.getParameter("otCharges")!=null && !request.getParameter("otCharges").equals("")){
					surNonCon.setOtCharges(Double.parseDouble(request.getParameter("otCharges")));
				}
				if(request.getParameter("powCharges")!=null && !request.getParameter("powCharges").equals("")){
					surNonCon.setPowCharges(Double.parseDouble(request.getParameter("powCharges")));
				}
				if(request.getParameter("surgeon1")!=null && !request.getParameter("surgeon1").equals("")){
					surNonCon.setSurgeon1(request.getParameter("surgeon1"));
				}
				if(request.getParameter("surgeonFee")!=null && !request.getParameter("surgeonFee").equals("")){
					surNonCon.setSurgeon2(request.getParameter("surgeonFee"));
				}
				if(request.getParameter("anesthetistCharges")!=null && !request.getParameter("anesthetistCharges").equals("")){
					surNonCon.setAnesthetistCharge(Double.parseDouble(request.getParameter("anesthetistCharges")));
					
				}if(request.getParameter("asstsurgeonCharge")!=null && !request.getParameter("asstsurgeonCharge").equals("")){
					surNonCon.setAsstSurgeonCharges(Double.parseDouble(request.getParameter("asstsurgeonCharge")));
				}
				if(request.getParameter("risk")!=null && !request.getParameter("risk").equals("")){
					surNonCon.setRisk(Double.parseDouble(request.getParameter("risk")));
				}
				if(request.getParameter("seroPstv")!=null && !request.getParameter("seroPstv").equals("")){
					surNonCon.setSeroPositiveCases(Double.parseDouble(request.getParameter("seroPstv")));
				}
				if(request.getParameter("emgCases")!=null && !request.getParameter("emgCases").equals("")){
					surNonCon.setEmergencyCases(Double.parseDouble(request.getParameter("emgCases")));
				}
				if(request.getParameter("totalNonSurAmount")!=null && !request.getParameter("totalNonSurAmount").equals("")){
					surNonCon.setTotalEstimation(Double.parseDouble(request.getParameter("totalNonSurAmount")));
				}
				if(request.getParameter("surNonaddAdmFee")!=null && !request.getParameter("surNonaddAdmFee").equals("")){
					surNonCon.setAddAdminCharge(Double.parseDouble(request.getParameter("surNonaddAdmFee")));
				}
				surNonCon.setCounselledBy(genBy);
				surNonCon.setCounsellingDate(genDate);
				 boolean saveFlag = util.save(surNonCon);
				if(saveFlag) {
					diagitem = new CounsellingDiagnosisTbl();
					int totRows			=	0;
					
					if(request.getParameter("diagTblLengthNonsur")!=null && !request.getParameter("diagTblLengthNonsur").equals("")) {
						totRows					=	Integer.parseInt(request.getParameter("diagTblLengthNonsur"));
					}		
					
					for(int i=1;i<=totRows;i++) {
						
						if(request.getParameter("descIdNonsur"+i)!=null && !request.getParameter("descIdNonsur"+i).equals("")){
							icd = new MasterIcdCodesTbl();
							icd.setIcdCodeId(Integer.parseInt(request.getParameter("descIdNonsur"+i)));
						}
						diagitem.setMasterIcdCodesTbl(icd);
						if(request.getParameter("costNonsur"+i)!=null && !request.getParameter("costNonsur"+i).equals("")){
							diagitem.setPrice(Double.parseDouble(request.getParameter("costNonsur"+i)));
						}
						
						diagitem.setGeneratedBy(genBy);
						diagitem.setGeneratedDate(genDate);
						
						diagitem.setSurgicalNonPackageTbl(surNonCon);
						boolean serreneredFlag	=	false;
						serreneredFlag	=	util.save(diagitem);
					
						
					}
					
					counproc = new CounsellingProceduresTbl();
					int totRowsproc			=	0;
					if(request.getParameter("procTblLengthNonsur")!=null && !request.getParameter("procTblLengthNonsur").equals("")) {
						totRowsproc					=	Integer.parseInt(request.getParameter("procTblLengthNonsur"));
					}		
					for(int i=1;i<=totRowsproc;i++) {
						if(request.getParameter("materialidnon"+i)!=null && !request.getParameter("materialidnon"+i).equals("")){
							service = new MsMatServiceHeaderSpTbl();
							service.setMaterialServiceSpId(request.getParameter("materialidnon"+i));
						}
						counproc.setMsMatServiceHeaderSpTbl(service);
						if(request.getParameter("costnon"+i)!=null && !request.getParameter("costnon"+i).equals("")){
							counproc.setPrice(Double.parseDouble(request.getParameter("costnon"+i)));
						}
						counproc.setGeneratedBy(genBy);
						counproc.setGeneratedDate(genDate);
						counproc.setSurgicalNonPackageTbl(surNonCon);
						boolean serreneredFlag2	=	false;
						serreneredFlag2	=	util.save(counproc);
					}
					
					
					 	request.setAttribute("status","Successfully Saved ");
					 	Integer nonSurPrint=dao.printNonSurgicalConselling(surNonCon,request);
					 	request.setAttribute("nonSurPdf", nonSurPrint);
				}else {
					request.setAttribute("status"," Failed to save");
				}
				return mapping.findForward("success");
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				return mapping.findForward("success");
			}
			}
	public ActionForward searchPatientByFinancialCounsel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchPatientByFinancialCounsel Method :-----"+LoginUserInfo.getUserInfo(request));
		String patientId	=	"";
		String CounselType	=	"";
		SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat dateAndTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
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
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
			patientId = request.getParameter("patientId").toUpperCase();
		}
		if(request.getParameter("fcType")!=null && !request.getParameter("fcType").equals("")){
			CounselType = request.getParameter("fcType");
		}
		
		EntityWithPageCount ep = null;
		//String patientType							=	request.getParameter("patientType");
		Collection<MedicalCounsellingTbl> list1	=	new ArrayList<MedicalCounsellingTbl>();
		Collection<SurgicalPackageTbl> list2	=	new ArrayList<SurgicalPackageTbl>();
		Collection<SurgicalNonPackageTbl> list3	=	new ArrayList<SurgicalNonPackageTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		if(CounselType.equalsIgnoreCase("medCouncel")){
		ep	=	dao.searchForMedicalCounsel(patientId,CounselType,fromDate,toDate, pageNo,param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
			list1					=	ep.getObjects();
		}else if(CounselType.equalsIgnoreCase("SurCouncel")){
			ep	=	dao.searchForSurgicalpkgCounsel(patientId,CounselType,fromDate,toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
			list2					=	ep.getObjects();
		}else {
			ep	=	dao.searchForSurgicalNonpkgCounsel(patientId,CounselType,fromDate,toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
			list3					=	ep.getObjects();
		}
		
		int iTotalRecords; 
		int iTotalDisplayRecords;
		JsonArray data 			= 	new JsonArray();
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse = 	new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			//medical Counselling
			if(list1!=null && list1.size()>0){
				Iterator it = list1.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//patient Id
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Patient  name
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gender
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//id
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//amunt
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gendate
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)obj[5])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//generated by
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
				list1.clear();
			}
			//surgicalPackage Counselling
			if(list2!=null && list2.size()>0){
				Iterator it = list2.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//patient Id
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Patient  name
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gender
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//id
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//amunt
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gendate
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)obj[5])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//generated by
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
				list2.clear();
			}
			//surgical Non-package
			if(list3!=null && list3.size()>0){
				Iterator it = list3.iterator();
				while(it.hasNext()){
					Object obj[] = (Object[])it.next();
					JsonArray row 	= 	new JsonArray();
					//patient Id
					if(obj.length>=1 && obj[0]!=null){
						row.add(new JsonPrimitive(obj[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Patient  name
					if(obj.length>=2 && obj[1]!=null){
						row.add(new JsonPrimitive(obj[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gender
					if(obj.length>=3 && obj[2]!=null){
						row.add(new JsonPrimitive(obj[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//id
					if(obj.length>=4 && obj[3]!=null){
						row.add(new JsonPrimitive(obj[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//amunt
					if(obj.length>=5 && obj[4]!=null){
						row.add(new JsonPrimitive(obj[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//gendate
					if(obj.length>=6 && obj[5]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)obj[5])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//generated by
					if(obj.length>=7 && obj[6]!=null){
						row.add(new JsonPrimitive(obj[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
				list3.clear();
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
	public ActionForward fcReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("----------------------billReprint method--------------------------");
		try{
			String patientId	=	"";
			String finanCounclId	=	"";
			String fcID		=	"";
			String fctype ="";
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId		=	request.getParameter("patientId");
			}
			if(request.getParameter("fcId")!=null && !request.getParameter("fcId").equals("")){
				finanCounclId		=	request.getParameter("fcId");
			}
			if(request.getParameter("fcType")!=null && !request.getParameter("fcType").equals("")){
				fctype		=	request.getParameter("fcType");
			}
			
			//System.out.println("-------episodeType--------"+episodeType);
			if(finanCounclId!=null && !finanCounclId.equals("")){
				if(fctype.equalsIgnoreCase("medCouncel")){
					fcID	=	dao.medicalCouncelReprint(finanCounclId,request);
					if(fcID!=null && !fcID.equals("")){
						request.setAttribute("receiptIdMed", fcID);
						request.setAttribute("patientId",patientId);
						request.setAttribute("medCouncel","medCouncel");
					}
				}else if(fctype.equalsIgnoreCase("SurCouncel")){
					fcID	=	dao.surgicalPkgCouncelReprint(finanCounclId,request);
					if(fcID!=null && !fcID.equals("")){
						request.setAttribute("receiptIdSur", fcID);
						request.setAttribute("patientId",patientId);
						request.setAttribute("SurCouncel","SurCouncel");
					}
						
				}else {
					fcID	=	dao.surgicalNonpkgCouncelReprint(finanCounclId,request);
					if(fcID!=null && !fcID.equals("")){
						request.setAttribute("receiptIdNonSur", fcID);
						request.setAttribute("patientId",patientId);
						request.setAttribute("SurNonCouncel","SurNonCouncel");
					}
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
}