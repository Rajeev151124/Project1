package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;


@SuppressWarnings({"rawtypes","unchecked", "serial"})
public class AssignClinicalIconsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer assignIconId;
	private MasterDivisionTbl masterDivisionTbl;
	private MasterRoleTbl masterRoleTbl;
	private Byte opConsultantNoteId;
	private Byte internalAppointmentId;
	public Byte getInternalAppointmentId() {
		return internalAppointmentId;
	}
	public void setInternalAppointmentId(Byte internalAppointmentId) {
		this.internalAppointmentId = internalAppointmentId;
	}
	public Integer getAssignIconId() {
		return assignIconId;
	}
	public void setAssignIconId(Integer assignIconId) {
		this.assignIconId = assignIconId;
	}
	
	
	public MasterDivisionTbl getMasterDivisionTbl() {
		return masterDivisionTbl;
	}
	public void setMasterDivisionTbl(MasterDivisionTbl masterDivisionTbl) {
		this.masterDivisionTbl = masterDivisionTbl;
	}
	public MasterRoleTbl getMasterRoleTbl() {
		return masterRoleTbl;
	}
	public void setMasterRoleTbl(MasterRoleTbl masterRoleTbl) {
		this.masterRoleTbl = masterRoleTbl;
	}
	public Byte getOpConsultantNoteId() {
		return opConsultantNoteId;
	}
	public void setOpConsultantNoteId(Byte opConsultantNoteId) {
		this.opConsultantNoteId = opConsultantNoteId;
	}
	public Byte getClinicalNotesId() {
		return clinicalNotesId;
	}
	public void setClinicalNotesId(Byte clinicalNotesId) {
		this.clinicalNotesId = clinicalNotesId;
	}
	public Byte getClinicalCalculatorsId() {
		return clinicalCalculatorsId;
	}
	public void setClinicalCalculatorsId(Byte clinicalCalculatorsId) {
		this.clinicalCalculatorsId = clinicalCalculatorsId;
	}
	public Byte getChartsId() {
		return chartsId;
	}
	public void setChartsId(Byte chartsId) {
		this.chartsId = chartsId;
	}
	public Byte getMedAdminChartId() {
		return medAdminChartId;
	}
	public void setMedAdminChartId(Byte medAdminChartId) {
		this.medAdminChartId = medAdminChartId;
	}
	public Byte getOrderId() {
		return orderId;
	}
	public void setOrderId(Byte orderId) {
		this.orderId = orderId;
	}
	public Byte getGeneralInstructionId() {
		return generalInstructionId;
	}
	public void setGeneralInstructionId(Byte generalInstructionId) {
		this.generalInstructionId = generalInstructionId;
	}
	public Byte getRecordDiagnosisId() {
		return recordDiagnosisId;
	}
	public void setRecordDiagnosisId(Byte recordDiagnosisId) {
		this.recordDiagnosisId = recordDiagnosisId;
	}
	public Byte getRecordProcedureId() {
		return recordProcedureId;
	}
	public void setRecordProcedureId(Byte recordProcedureId) {
		this.recordProcedureId = recordProcedureId;
	}
	public Byte getReferralSummaryId() {
		return referralSummaryId;
	}
	public void setReferralSummaryId(Byte referralSummaryId) {
		this.referralSummaryId = referralSummaryId;
	}
	public Byte getUploadImagesId() {
		return uploadImagesId;
	}
	public void setUploadImagesId(Byte uploadImagesId) {
		this.uploadImagesId = uploadImagesId;
	}
	public Byte getBedManagementId() {
		return bedManagementId;
	}
	public void setBedManagementId(Byte bedManagementId) {
		this.bedManagementId = bedManagementId;
	}
	public Byte getAllergiesId() {
		return allergiesId;
	}
	public void setAllergiesId(Byte allergiesId) {
		this.allergiesId = allergiesId;
	}
	public Byte getTransferPractitionerId() {
		return transferPractitionerId;
	}
	public void setTransferPractitionerId(Byte transferPractitionerId) {
		this.transferPractitionerId = transferPractitionerId;
	}
	public Byte getRadiotheraphyId() {
		return radiotheraphyId;
	}
	public void setRadiotheraphyId(Byte radiotheraphyId) {
		this.radiotheraphyId = radiotheraphyId;
	}
	public Byte getConsentFormId() {
		return consentFormId;
	}
	public void setConsentFormId(Byte consentFormId) {
		this.consentFormId = consentFormId;
	}
	public Byte getTnmId() {
		return TnmId;
	}
	public void setTnmId(Byte tnmId) {
		TnmId = tnmId;
	}
	public Byte getDietNotesId() {
		return DietNotesId;
	}
	public void setDietNotesId(Byte dietNotesId) {
		DietNotesId = dietNotesId;
	}
	public Byte getTentativeId() {
		return tentativeId;
	}
	public void setTentativeId(Byte tentativeId) {
		this.tentativeId = tentativeId;
	}
	public Byte getAttributeId() {
		return attributeId;
	}
	public void setAttributeId(Byte attributeId) {
		this.attributeId = attributeId;
	}
	public Byte getDischargeSummaryId() {
		return DischargeSummaryId;
	}
	public void setDischargeSummaryId(Byte dischargeSummaryId) {
		DischargeSummaryId = dischargeSummaryId;
	}
	public Byte getHCNotesId() {
		return HCNotesId;
	}
	public void setHCNotesId(Byte hCNotesId) {
		HCNotesId = hCNotesId;
	}
	public Byte getPUReportsId() {
		return PUReportsId;
	}
	public void setPUReportsId(Byte pUReportsId) {
		PUReportsId = pUReportsId;
	}
	public Byte getExternalPrescriptionId() {
		return externalPrescriptionId;
	}
	public void setExternalPrescriptionId(Byte externalPrescriptionId) {
		this.externalPrescriptionId = externalPrescriptionId;
	}
	public Byte getOpToIpTransferId() {
		return opToIpTransferId;
	}
	public void setOpToIpTransferId(Byte opToIpTransferId) {
		this.opToIpTransferId = opToIpTransferId;
	}
	public Byte getVitalsNoteId() {
		return vitalsNoteId;
	}
	public void setVitalsNoteId(Byte vitalsNoteId) {
		this.vitalsNoteId = vitalsNoteId;
	}
	private Byte clinicalNotesId;
	private Byte clinicalCalculatorsId;
	private Byte chartsId;
	private Byte medAdminChartId;
	private Byte orderId;
	private Byte generalInstructionId;
	private Byte recordDiagnosisId;
	private Byte recordProcedureId;
	private Byte referralSummaryId;
	private Byte uploadImagesId;
	private Byte bedManagementId;
	private Byte allergiesId;
	private Byte transferPractitionerId;
	private Byte radiotheraphyId;
	private Byte consentFormId;
	private Byte TnmId;
	private Byte DietNotesId;
	private Byte tentativeId;
	private Byte attributeId;
	private Byte DischargeSummaryId;
	private Byte HCNotesId;
	private Byte PUReportsId;
	private Byte externalPrescriptionId;
	private Byte opToIpTransferId;
	private Byte vitalsNoteId;
	private Byte vaccineId;
	private Byte growthChartId;
	private Byte extRefToDocId;
	private Byte investigationFormId;
	private Byte vitalABDM;
	private Byte ptNo;
	
	
	
	public Byte getPtNo() {
		return ptNo;
	}
	public void setPtNo(Byte ptNo) {
		this.ptNo = ptNo;
	}
	public Byte getExtRefToDocId() {
		return extRefToDocId;
	}
	public void setExtRefToDocId(Byte extRefToDocId) {
		this.extRefToDocId = extRefToDocId;
	}
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Byte getVaccineId() {
		return vaccineId;
	}
	public void setVaccineId(Byte vaccineId) {
		this.vaccineId = vaccineId;
	}
	public Byte getGrowthChartId() {
		return growthChartId;
	}
	public void setGrowthChartId(Byte growthChartId) {
		this.growthChartId = growthChartId;
	}
	public Byte getInvestigationFormId() {
		return investigationFormId;
	}
	public void setInvestigationFormId(Byte investigationFormId) {
		this.investigationFormId = investigationFormId;
	}
	public Byte getVitalABDM() {
		return vitalABDM;
	}
	public void setVitalABDM(Byte vitalABDM) {
		this.vitalABDM = vitalABDM;
	}
	
	
}