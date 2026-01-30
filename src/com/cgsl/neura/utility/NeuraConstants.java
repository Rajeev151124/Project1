package com.cgsl.neura.utility;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class NeuraConstants {
	
	public static final String STORE_ID = " STORE_ID";
	public static final String UPDATED_QTY = "UPDATED_QTY";
	
	public static final String S_NO = "SNO";
	public static final String MATERIAL_ID = "MATERIAL_ID*";
	public static final String QTY_RECEIVED = "QTY_RECEIVED*";
	public static final String FREE_QTY = "FREE_QTY";
	public static final String PACK = "PACK*";
	public static final String PURCHASE_RATE = "PURCHASE_RATE*";
	public static final String SALE_RATE = "SALE_RATE*";
	public static final String EXPIRY_DATE = "EXPIRY_DATE*";
	public static final String BATCH_NO = "BATCH_NO*";
	public static final String DATE_OF_PRODUCTION = "DATE_OF_PRODUCTION*";
	public static final String DISCOUNT_PERCENTAGE = "DISCOUNT_PERCENTAGE";
	public static final String DISCOUNT_AMOUNT = "DISCOUNT_AMOUNT";
	public static final String CGST = "CGST_PERCENTAGE";
	public static final String SGST = "SGST_PERCENTAGE";
	public static final String IGST = "IGST_PERCENTAGE";
	public static final String PATIENT_ID = "PATIENT_ID";
	public static final String PATIENT_NAME = "PATIENT_NAME";
	public static final String REFERENCE_NAME = "REFERRAL_NO";
	public static final String REFERRAL_DATE = "REFERRAL_DATE";
	public static final String ENTITLE = "ENTITLE";
	public static final String STAY_STATUS = "STAY_STATUS";
	public static final String CLIAMED_AMOUNT = "CLIAMED_AMOUNT";
	public static final String SANCTIONED_AMOUNT = "SANCTIONED_AMOUNT";
	public static final String EMP_DEDUCTIONS = "EMP_DEDUCTIONS";
	public static final String PANEL_DOCTOR_DEDUCTIONS = "PANEL_DOCTOR_DEDUCTIONS";
	public static final String REMARKS = "REMARKS";
	public static final String SERVICE_NAME = "SERVICE_NAME";
	public static final String INVESTIGATION_DEPT = "INVESTIGATION_DEPT";
	public static final String DATE = "DATE";

	
	public static final List<String> grnOtherColumnnHeaders = Collections.unmodifiableList(Arrays
			.asList("SNO", "MATERIAL_ID*", "QTY_RECEIVED*",
					"FREE_QTY", "PACK*", "PURCHASE_RATE*", "SALE_RATE*",
					"EXPIRY_DATE*", "BATCH_NO*", "DATE_OF_PRODUCTION*",
					"DISCOUNT_PERCENTAGE", "DISCOUNT_AMOUNT",
					"CGST_PERCENTAGE", "SGST_PERCENTAGE", "IGST_PERCENTAGE"));
	public static final List<String> employeeAttendanceColumnnHeaders28 = Collections.unmodifiableList(Arrays
			.asList("id*", "name*", "description*",
					"1*", "2*", "3*", "4*", "5*", "6*", "7*", "8*", "9*", "10*", "11*", "12*", "13*", "14*", "15*" , "16*", "17*", "18*",
					"19*", "20*", "21*", "22*", "23*", "24*", "25*", "26*", "27*", "28*"));
	public static final List<String> employeeAttendanceColumnnHeaders29 = Collections.unmodifiableList(Arrays
			.asList("id*", "name*", "description*",
					"1*", "2*", "3*", "4*", "5*", "6*", "7*", "8*", "9*", "10*", "11*", "12*", "13*", "14*", "15*" , "16*", "17*", "18*",
					"19*", "20*", "21*", "22*", "23*", "24*", "25*", "26*", "27*", "28*", "29*"));
	public static final List<String> employeeAttendanceColumnnHeaders30 = Collections.unmodifiableList(Arrays
			.asList("id*", "name*", "description*",
					"1*", "2*", "3*", "4*", "5*", "6*", "7*", "8*", "9*", "10*", "11*", "12*", "13*", "14*", "15*" , "16*", "17*", "18*",
					"19*", "20*", "21*", "22*", "23*", "24*", "25*", "26*", "27*", "28*", "29*", "30*"));
	public static final List<String> employeeAttendanceColumnnHeaders31 = Collections.unmodifiableList(Arrays
			.asList("id*", "name*", "description*",
					"1*", "2*", "3*", "4*", "5*", "6*", "7*", "8*", "9*", "10*", "11*", "12*", "13*", "14*", "15*" , "16*", "17*", "18*",
					"19*", "20*", "21*", "22*", "23*", "24*", "25*", "26*", "27*", "28*", "29*", "30*", "31*"));
	public static final List<String> panelDocBillingOPd = Collections.unmodifiableList(Arrays
			.asList("PATIENT_ID","REFERRAL_NO","REFERRAL_DATE","CLIAMED_AMOUNT","SANCTIONED_AMOUNT","EMP_DEDUCTIONS"));
	public static final List<String> Chemist_Billing_OPD_Template = Collections.unmodifiableList(Arrays
			.asList("PANEL_DOCTOR_ID","PATIENT_ID","DATE","CLIAMED_AMOUNT","SANCTIONED_AMOUNT","EMP_DEDUCTIONS","PANEL_DOCTOR_DEDUCTIONS","REMARKS"));
	public static final List<String> Ext_Inv_Billing_Template = Collections.unmodifiableList(Arrays
			.asList("PATIENT_ID","REFERRAL_NO","REFERRAL_DATE","SERVICE_NAME","INVESTIGATION_DEPT","CLIAMED_AMOUNT","SANCTIONED_AMOUNT"));
	public static final List<String> Out_Doctor_Billing_OPD_Template = Collections.unmodifiableList(Arrays
			.asList("PATIENT_ID","REFERRAL_NO","REFERRAL_DATE","CLIAMED_AMOUNT","SANCTIONED_AMOUNT","EMP_DEDUCTIONS"));
	public static final List<String> OutHospitalBillingOpdTemplate = Collections.unmodifiableList(Arrays
			.asList("PATIENT_ID","REFERRAL_NO","REFERRAL_DATE","CLIAMED_AMOUNT","SANCTIONED_AMOUNT","EMP_DEDUCTIONS"));
	public static final List<String> OutHospitalBillingIpdTemplate = Collections.unmodifiableList(Arrays
			.asList("PATIENT_ID","REFERRAL_NO","REFERRAL_DATE","CLIAMED_AMOUNT","SANCTIONED_AMOUNT","EMP_DEDUCTIONS"));
	public static final List<String> PanelHospitalIpdTemplate = Collections.unmodifiableList(Arrays
			.asList("PATIENT_ID","REFERRAL_NO","REFERRAL_DATE","CLIAMED_AMOUNT","SANCTIONED_AMOUNT","EMP_DEDUCTIONS"));
	public static final List<String> PanelHospitalOpdTemplate = Collections.unmodifiableList(Arrays
			.asList("PATIENT_ID","REFERRAL_NO","REFERRAL_DATE","CLIAMED_AMOUNT","SANCTIONED_AMOUNT","EMP_DEDUCTIONS"));
	
    //varshini
	public static final List<String> Stock_Reconciliation_Template = Collections.unmodifiableList(Arrays
			.asList("S_NO","MATERIAL_ID","BATCH_NO","STORE_ID","UPDATED_QTY","EXPIRY_DATE"));
	public static final List<String> FileUploadSheetTemplate = Collections.unmodifiableList(Arrays
			.asList("PATIENT_ID","PATIENT_NAME","CASESHEET_ID"));

}
