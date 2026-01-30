package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * EpisodeDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EpisodeDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String episodeId; 
	private MasterErAccompanyTbl masterErAccompanyTbl;
	private MasterRelationTbl masterRelationTbl;
	private MasterStateTbl masterStateTbl;
	private	MasterGenderTbl masterGenderTbl;
	private MasterReasonForVisitTbl masterReasonForVisitTbl;
	private MasterBedTbl masterBedTbl;
	private MasterVisitTypeTbl masterVisitTypeTbl;
	private MasterErDisasterTypeTbl masterErDisasterTypeTbl;
	private PatientDetailsTbl patientDetailsTbl;
	
	private MasterReferralSourceTbl masterReferralSourceTbl;
	private EmpDetailsTbl empDetailsTblReferralSourceDoctor;//referralSourceDoctor added extra for neelima
	
	private MasterDepartmentTbl masterDepartmentTbl;// Attending Doctor dept
	private EmpDetailsTbl empDetailsTbl;//Attending Doctor
	
	private MasterDepartmentTbl masterDepartmentTblForPrimaryDoctor;// primary Docotr dept
	private EmpDetailsTbl primaryEmpDetailsTbl;//primary Docotr dept
	
	private MasterDepartmentTbl masterDepartmentTblAdmitingDoctor;//Admiting Doctor dept
	private EmpDetailsTbl empDetailsTblAdmitingDoctor;//Admiting Doctor
	private MasterDistrictTbl ermasterDistrictTbl;
	private MasterCountryTbl ermasterCountryTbl;
	private UserProfilesTbl userProfilesTbl;
	private UserProfilesTbl userProfilesTbl1;
	// added by Anilkumar For OP to IP transfer 
	private OutPatientToInPatientTransferTbl outPatientToInPatientTransferTbl;
	private MasterMedicalDisciplineTbl masterMedicalDisciplineTbl;
	private MasterCampLocationTbl masterCampLocationTbl;
	 private Long tokenNo;
	private boolean clinicalFlag;
	private String referenceMedium;
	private String episodeType;
	private String visitComments;
	private String disciplineComments;
	private boolean tag;
	private String generatedBy;
	private Date generatedDate;
	private String refDoctor;
	private String refHospital;
	private String status;
	private String orderBy;
	private Date generatedTime;
	private String referenceMediumOthers;
	private String isVegetarian;
	private String reasonForVisitOthers;
	private Date erVisitDateTime;
	private String erLocation;
	private String erModeOfArrival;
	private String erAddress;
	private Long erMobileNo;
	private String erEmailId;
	private String erRemarks;
	private String erEscortAmbulanceServ;
	private String erEscortAmbulanceContact;
	private String erVehicleRegnNo;
	private String erPriorityZone;
	private String erPriorityDesc;
	private Byte erIsDisaster;
	private String erDisasterArea;
	private String unAssRemarks;
	private Byte unassignedPractitioner;
	private String isUnknownAllergy;
	private String erEpisode;
	private Date signOfTime;
	private String identificationMark;
	private String updatedBy;
	private Date updatedDate;
	private String wardName;
	private String bedNumber;
	
	//Added for opd registration scrren
	private String opId;
	private String patienGroup;
	private String deptCategory;
	private Byte deleteFlag;
	private String mlcNumber;
	private byte[] barcode;
	private String imageLinked;
	private String wellnessLinked;
	private String opConsultLinked;
	private String dischargeSummaryLinked;
	private String prescriptionLinked;
	private String invoiceLinked;
	
	public byte[] getBarcode() {
		return barcode;
	}
	public void setBarcode(byte[] barcode) {
		this.barcode = barcode;
	}
	public String getMlcNumber() {
		return mlcNumber;
	}
	public void setMlcNumber(String mlcNumber) {
		this.mlcNumber = mlcNumber;
	}
	public Byte getDeleteFlag() {
		return deleteFlag;
	}
	public void setDeleteFlag(Byte deleteFlag) {
		this.deleteFlag = deleteFlag;
	}
	public String getDeptCategory() {
		return deptCategory;
	}
	public String getPatienGroup() {
		return patienGroup;
	}
	public void setPatienGroup(String patienGroup) {
		this.patienGroup = patienGroup;
	}
	public String getOpId() {
		return opId;
	}
	public void setOpId(String opId) {
		this.opId = opId;
	}
	public void setDeptCategory(String deptCategory) {
		this.deptCategory = deptCategory;
	}
	private MasterNursingStationTbl masterNursingStationTbl;
	
	public MasterNursingStationTbl getMasterNursingStationTbl() {
		return masterNursingStationTbl;
	}
	public void setMasterNursingStationTbl(
			MasterNursingStationTbl masterNursingStationTbl) {
		this.masterNursingStationTbl = masterNursingStationTbl;
	}
	private MasterBedTbl bedId;
	public MasterBedTbl getBedId() {
		return bedId;
	}
	public void setBedId(MasterBedTbl bedId) {
		this.bedId = bedId;
	}
	private MsUnitTbl msUnitTbl;
	public MsUnitTbl getMsUnitTbl() {
		return msUnitTbl;
	}
	public void setMsUnitTbl(MsUnitTbl msUnitTbl) {
		this.msUnitTbl = msUnitTbl;
	}
	//end here
	//private String erTreatmentArea;
	//private MasterRateTypeTbl erMasterRateTypeTbl;
	//private String erDistrictId;
	private FormFile file;
	private byte[] photoIdCard;
	private ShedulingDetailsTbl shedulingDetailsTbl;
	private Set diabeticChartTbls = new HashSet(0);
	private Set patientVitalsTbls = new HashSet(0);
	private Set patientSurgicalHistoryTbls = new HashSet(0);
	private Set patientPharmacyReceivedTbls = new HashSet(0);
	//private Set bloodbagReceivedDetailsTbls = new HashSet(0);
	private Set nursingPreOpTbls = new HashSet(0);
	private Set donorDetailsTbls = new HashSet(0);
	private Set dischargeCheckListTbls = new HashSet(0);
	private Set pharmacyStockIssueTbls = new HashSet(0);
	private Set otPoaTbls = new HashSet(0);
	private Set paymentDetailsTbls = new HashSet(0);
	private Set creditNoteTbls = new HashSet(0);
	//private Set retServiceDrugsHeaderTbls = new HashSet(0);
	private Set otShedulingTbls = new HashSet(0);
	private Set patientBannerNotesTbls = new HashSet(0);
	private Set patientReviewOfSystemsTbls = new HashSet(0);
	private Set labResultTbls = new HashSet(0);
	private Set pmrTbls = new HashSet(0);
	private Set dieticianWorklistTbls = new HashSet(0);
	private Set labSampleTbls = new HashSet(0);
	private Set preAnesthesiaCheckupTbls = new HashSet(0);
	//private Set bloodCollectionTbls = new HashSet(0);
	//private Set payerAuthorisationTbls = new HashSet(0);
	private Set patientMedicationHistoryTbls = new HashSet(0);
	private Set otProcedurePerformedTbls = new HashSet(0);
	private Set patientSocialHistoryTbls = new HashSet(0);
	private Set anesthesiaIntraOpTbls = new HashSet(0);
	private Set pharStockIssueHeaderTbls = new HashSet(0);
	private Set nurseIpInstructionTbls = new HashSet(0);
	private Set nursingPostOpTbls = new HashSet(0);
	private Set discountHeaderTbls = new HashSet(0);
	private Set patientPaymentHeaderTbls = new HashSet(0);
	private Set nursingIntraOpTbls = new HashSet(0);
	private Set paymentServiceDetailsTbls = new HashSet(0);
	private Set episodePayerPlanTbls = new HashSet(0);
	//private Set medDisProcPerformedTbls = new HashSet(0);
	private Set bookBedTbls = new HashSet(0);
	private Set nurseAssessmentFormTbls = new HashSet(0);
	private Set medicalDischargeDetailsTbls = new HashSet(0);
	private Set costComponentTransactionTbls = new HashSet(0);
	private Set docCrossReferralTbls = new HashSet(0);
	private Set intraOpCheckListTbls = new HashSet(0);
	private Set dieticianWorklistOpdTbls = new HashSet(0);
	private Set patientProceduresTbls = new HashSet(0);
	//private Set bloodArrangementFormTbls = new HashSet(0);
	private Set admissionCheckListTbls = new HashSet(0);
	private Set antiCoagulantChartTbls = new HashSet(0);
	private Set patientPrescribeDrugsTbls = new HashSet(0);
	private Set dietPlanTbls = new HashSet(0);
	private Set labUploadImagesTbls = new HashSet(0);
	private Set birthRegistrationTbls = new HashSet(0);
	private Set patientScreeningTbls = new HashSet(0);
	private Set financialDischargeTbls = new HashSet(0);
	private Set episodeTagTbls = new HashSet(0);
	private Set patientPersonalHistoryTbls = new HashSet(0);
	private Set masterDataTbls = new HashSet(0);
	private Set nursingNotesTbls = new HashSet(0);
	private Set episodeServiceRenderedTbls = new HashSet(0);
	private Set cancelBedTbls = new HashSet(0);
	//private Set preOpCheckListTbls = new HashSet(0);
    private String previousEpisodeType;
    private String remarks;     // added by suresh --if patient needs they can holding the bed
    private Byte isVip;			//	Added by Dharani
    private String otherReferral;   //Added By Aswini
    private String gpReferral;   //Added By Aswini
    private String buddyName;  //Added By Aswini
    private String dayCareType;//added by sage 

    private MasterEpisodePatientTypeTbl masterEpisodePatientTypeTbl;//added by sagar
    private String paymentMode;
    public MasterEpisodePatientTypeTbl getMasterEpisodePatientTypeTbl() {
		return masterEpisodePatientTypeTbl;
	}
	public void setMasterEpisodePatientTypeTbl(
			MasterEpisodePatientTypeTbl masterEpisodePatientTypeTbl) {
		this.masterEpisodePatientTypeTbl = masterEpisodePatientTypeTbl;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	private UserProfilesTbl tatSignOffUser;
    private Date tatSignOffTime;
	String roomName="";
	String bedName="";
	String nursingStationName="";
	Date medDischargeDate;
	Date financeDischargeDate;
	//extra columns for reports
	private String payerPlan;
	// extra columns for online reg fee 
	private String onlineRegCheck;
	
	public String getOnlineRegCheck() {
		return onlineRegCheck;
	}
	public void setOnlineRegCheck(String onlineRegCheck) {
		this.onlineRegCheck = onlineRegCheck;
	}
	//For documents upload
	private List formFiles = new ArrayList();
	public List getUploads() {
		return this.formFiles; 
	}
	public void setUploads(int iIndex, FormFile formFile){
		this.formFiles.add(formFile);
	}
	//Extra Property for clinicalRecord
	private Integer tatId;
	// Property accessors

	public String getEpisodeId() {
		return this.episodeId;
	}

	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterErAccompanyTbl getMasterErAccompanyTbl() {
		return this.masterErAccompanyTbl;
	}

	public void setMasterErAccompanyTbl(
			MasterErAccompanyTbl masterErAccompanyTbl) {
		this.masterErAccompanyTbl = masterErAccompanyTbl;
	}

	public MasterRelationTbl getMasterRelationTbl() {
		return this.masterRelationTbl;
	}

	public void setMasterRelationTbl(MasterRelationTbl masterRelationTbl) {
		this.masterRelationTbl = masterRelationTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterReasonForVisitTbl getMasterReasonForVisitTbl() {
		return this.masterReasonForVisitTbl;
	}

	public void setMasterReasonForVisitTbl(
			MasterReasonForVisitTbl masterReasonForVisitTbl) {
		this.masterReasonForVisitTbl = masterReasonForVisitTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public MasterVisitTypeTbl getMasterVisitTypeTbl() {
		return this.masterVisitTypeTbl;
	}

	public void setMasterVisitTypeTbl(MasterVisitTypeTbl masterVisitTypeTbl) {
		this.masterVisitTypeTbl = masterVisitTypeTbl;
	}

	public MasterErDisasterTypeTbl getMasterErDisasterTypeTbl() {
		return this.masterErDisasterTypeTbl;
	}

	public void setMasterErDisasterTypeTbl(
			MasterErDisasterTypeTbl masterErDisasterTypeTbl) {
		this.masterErDisasterTypeTbl = masterErDisasterTypeTbl;
	}

	public EmpDetailsTbl getPrimaryEmpDetailsTbl() {
		return primaryEmpDetailsTbl;
	}

	public void setPrimaryEmpDetailsTbl(EmpDetailsTbl primaryEmpDetailsTbl) {
		this.primaryEmpDetailsTbl = primaryEmpDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterReferralSourceTbl getMasterReferralSourceTbl() {
		return this.masterReferralSourceTbl;
	}

	public void setMasterReferralSourceTbl(
			MasterReferralSourceTbl masterReferralSourceTbl) {
		this.masterReferralSourceTbl = masterReferralSourceTbl;
	}

	public boolean isClinicalFlag() {
		return clinicalFlag;
	}

	public void setClinicalFlag(boolean clinicalFlag) {
		this.clinicalFlag = clinicalFlag;
	}

	public String getReferenceMedium() {
		return this.referenceMedium;
	}

	public void setReferenceMedium(String referenceMedium) {
		this.referenceMedium = referenceMedium;
	}

	public String getEpisodeType() {
		return this.episodeType;
	}

	public void setEpisodeType(String episodeType) {
		this.episodeType = episodeType;
	}

	public String getVisitComments() {
		return this.visitComments;
	}

	public void setVisitComments(String visitComments) {
		this.visitComments = visitComments;
	}

	public String getDisciplineComments() {
		return this.disciplineComments;
	}

	public void setDisciplineComments(String disciplineComments) {
		this.disciplineComments = disciplineComments;
	}

	

	public boolean isTag() {
		return tag;
	}

	public void setTag(boolean tag) {
		this.tag = tag;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getRefDoctor() {
		return this.refDoctor;
	}

	public void setRefDoctor(String refDoctor) {
		this.refDoctor = refDoctor;
	}

	public String getRefHospital() {
		return this.refHospital;
	}

	public void setRefHospital(String refHospital) {
		this.refHospital = refHospital;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getOrderBy() {
		return this.orderBy;
	}

	public void setOrderBy(String orderBy) {
		this.orderBy = orderBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getReferenceMediumOthers() {
		return this.referenceMediumOthers;
	}

	public void setReferenceMediumOthers(String referenceMediumOthers) {
		this.referenceMediumOthers = referenceMediumOthers;
	}

	public String getIsVegetarian() {
		return this.isVegetarian;
	}

	public void setIsVegetarian(String isVegetarian) {
		this.isVegetarian = isVegetarian;
	}

	public String getReasonForVisitOthers() {
		return this.reasonForVisitOthers;
	}

	public void setReasonForVisitOthers(String reasonForVisitOthers) {
		this.reasonForVisitOthers = reasonForVisitOthers;
	}


	public Date getErVisitDateTime() {
		return this.erVisitDateTime;
	}

	public void setErVisitDateTime(Date erVisitDateTime) {
		this.erVisitDateTime = erVisitDateTime;
	}

	public String getErLocation() {
		return this.erLocation;
	}

	public void setErLocation(String erLocation) {
		this.erLocation = erLocation;
	}

	public String getErModeOfArrival() {
		return this.erModeOfArrival;
	}

	public void setErModeOfArrival(String erModeOfArrival) {
		this.erModeOfArrival = erModeOfArrival;
	}

	public String getErAddress() {
		return this.erAddress;
	}

	public void setErAddress(String erAddress) {
		this.erAddress = erAddress;
	}

	public Long getErMobileNo() {
		return this.erMobileNo;
	}

	public void setErMobileNo(Long erMobileNo) {
		this.erMobileNo = erMobileNo;
	}

	public String getErEmailId() {
		return this.erEmailId;
	}

	public void setErEmailId(String erEmailId) {
		this.erEmailId = erEmailId;
	}

	public String getErRemarks() {
		return this.erRemarks;
	}

	public void setErRemarks(String erRemarks) {
		this.erRemarks = erRemarks;
	}

	public String getErEscortAmbulanceServ() {
		return this.erEscortAmbulanceServ;
	}

	public void setErEscortAmbulanceServ(String erEscortAmbulanceServ) {
		this.erEscortAmbulanceServ = erEscortAmbulanceServ;
	}

	public String getErEscortAmbulanceContact() {
		return this.erEscortAmbulanceContact;
	}

	public void setErEscortAmbulanceContact(String erEscortAmbulanceContact) {
		this.erEscortAmbulanceContact = erEscortAmbulanceContact;
	}

	public String getErVehicleRegnNo() {
		return this.erVehicleRegnNo;
	}

	public void setErVehicleRegnNo(String erVehicleRegnNo) {
		this.erVehicleRegnNo = erVehicleRegnNo;
	}

	public String getErPriorityZone() {
		return this.erPriorityZone;
	}

	public void setErPriorityZone(String erPriorityZone) {
		this.erPriorityZone = erPriorityZone;
	}

	public String getErPriorityDesc() {
		return this.erPriorityDesc;
	}

	public void setErPriorityDesc(String erPriorityDesc) {
		this.erPriorityDesc = erPriorityDesc;
	}

	public String getErDisasterArea() {
		return this.erDisasterArea;
	}

	public void setErDisasterArea(String erDisasterArea) {
		this.erDisasterArea = erDisasterArea;
	}

	public Set getDiabeticChartTbls() {
		return this.diabeticChartTbls;
	}

	public void setDiabeticChartTbls(Set diabeticChartTbls) {
		this.diabeticChartTbls = diabeticChartTbls;
	}

	public Set getPatientVitalsTbls() {
		return this.patientVitalsTbls;
	}

	public void setPatientVitalsTbls(Set patientVitalsTbls) {
		this.patientVitalsTbls = patientVitalsTbls;
	}

	public Set getPatientSurgicalHistoryTbls() {
		return this.patientSurgicalHistoryTbls;
	}

	public void setPatientSurgicalHistoryTbls(Set patientSurgicalHistoryTbls) {
		this.patientSurgicalHistoryTbls = patientSurgicalHistoryTbls;
	}

	public Set getPatientPharmacyReceivedTbls() {
		return this.patientPharmacyReceivedTbls;
	}

	public void setPatientPharmacyReceivedTbls(Set patientPharmacyReceivedTbls) {
		this.patientPharmacyReceivedTbls = patientPharmacyReceivedTbls;
	}

	/*public Set getBloodbagReceivedDetailsTbls() {
		return this.bloodbagReceivedDetailsTbls;
	}

	public void setBloodbagReceivedDetailsTbls(Set bloodbagReceivedDetailsTbls) {
		this.bloodbagReceivedDetailsTbls = bloodbagReceivedDetailsTbls;
	}*/

	public Set getNursingPreOpTbls() {
		return this.nursingPreOpTbls;
	}

	public void setNursingPreOpTbls(Set nursingPreOpTbls) {
		this.nursingPreOpTbls = nursingPreOpTbls;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

	public Set getDischargeCheckListTbls() {
		return this.dischargeCheckListTbls;
	}

	public void setDischargeCheckListTbls(Set dischargeCheckListTbls) {
		this.dischargeCheckListTbls = dischargeCheckListTbls;
	}

	public Set getPharmacyStockIssueTbls() {
		return this.pharmacyStockIssueTbls;
	}

	public void setPharmacyStockIssueTbls(Set pharmacyStockIssueTbls) {
		this.pharmacyStockIssueTbls = pharmacyStockIssueTbls;
	}

	public Set getOtPoaTbls() {
		return this.otPoaTbls;
	}

	public void setOtPoaTbls(Set otPoaTbls) {
		this.otPoaTbls = otPoaTbls;
	}

	public Set getPaymentDetailsTbls() {
		return this.paymentDetailsTbls;
	}

	public void setPaymentDetailsTbls(Set paymentDetailsTbls) {
		this.paymentDetailsTbls = paymentDetailsTbls;
	}

	public Set getCreditNoteTbls() {
		return this.creditNoteTbls;
	}

	public void setCreditNoteTbls(Set creditNoteTbls) {
		this.creditNoteTbls = creditNoteTbls;
	}

	/*public Set getRetServiceDrugsHeaderTbls() {
		return this.retServiceDrugsHeaderTbls;
	}

	public void setRetServiceDrugsHeaderTbls(Set retServiceDrugsHeaderTbls) {
		this.retServiceDrugsHeaderTbls = retServiceDrugsHeaderTbls;
	}*/

	public Set getOtShedulingTbls() {
		return this.otShedulingTbls;
	}

	public void setOtShedulingTbls(Set otShedulingTbls) {
		this.otShedulingTbls = otShedulingTbls;
	}

	public Set getPatientBannerNotesTbls() {
		return this.patientBannerNotesTbls;
	}

	public void setPatientBannerNotesTbls(Set patientBannerNotesTbls) {
		this.patientBannerNotesTbls = patientBannerNotesTbls;
	}

	public Set getPatientReviewOfSystemsTbls() {
		return this.patientReviewOfSystemsTbls;
	}

	public void setPatientReviewOfSystemsTbls(Set patientReviewOfSystemsTbls) {
		this.patientReviewOfSystemsTbls = patientReviewOfSystemsTbls;
	}

	public Set getLabResultTbls() {
		return this.labResultTbls;
	}

	public void setLabResultTbls(Set labResultTbls) {
		this.labResultTbls = labResultTbls;
	}

	public Set getPmrTbls() {
		return this.pmrTbls;
	}

	public void setPmrTbls(Set pmrTbls) {
		this.pmrTbls = pmrTbls;
	}

	public Set getDieticianWorklistTbls() {
		return this.dieticianWorklistTbls;
	}

	public void setDieticianWorklistTbls(Set dieticianWorklistTbls) {
		this.dieticianWorklistTbls = dieticianWorklistTbls;
	}

	public Set getLabSampleTbls() {
		return this.labSampleTbls;
	}

	public void setLabSampleTbls(Set labSampleTbls) {
		this.labSampleTbls = labSampleTbls;
	}

	public Set getPreAnesthesiaCheckupTbls() {
		return this.preAnesthesiaCheckupTbls;
	}

	public void setPreAnesthesiaCheckupTbls(Set preAnesthesiaCheckupTbls) {
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

	/*public Set getBloodCollectionTbls() {
		return this.bloodCollectionTbls;
	}

	public void setBloodCollectionTbls(Set bloodCollectionTbls) {
		this.bloodCollectionTbls = bloodCollectionTbls;
	}

	public Set getPayerAuthorisationTbls() {
		return this.payerAuthorisationTbls;
	}

	public void setPayerAuthorisationTbls(Set payerAuthorisationTbls) {
		this.payerAuthorisationTbls = payerAuthorisationTbls;
	}*/

	public Set getPatientMedicationHistoryTbls() {
		return this.patientMedicationHistoryTbls;
	}

	public void setPatientMedicationHistoryTbls(Set patientMedicationHistoryTbls) {
		this.patientMedicationHistoryTbls = patientMedicationHistoryTbls;
	}

	public Set getOtProcedurePerformedTbls() {
		return this.otProcedurePerformedTbls;
	}

	public void setOtProcedurePerformedTbls(Set otProcedurePerformedTbls) {
		this.otProcedurePerformedTbls = otProcedurePerformedTbls;
	}

	public Set getPatientSocialHistoryTbls() {
		return this.patientSocialHistoryTbls;
	}

	public void setPatientSocialHistoryTbls(Set patientSocialHistoryTbls) {
		this.patientSocialHistoryTbls = patientSocialHistoryTbls;
	}

	public Set getAnesthesiaIntraOpTbls() {
		return this.anesthesiaIntraOpTbls;
	}

	public void setAnesthesiaIntraOpTbls(Set anesthesiaIntraOpTbls) {
		this.anesthesiaIntraOpTbls = anesthesiaIntraOpTbls;
	}

	public Set getPharStockIssueHeaderTbls() {
		return this.pharStockIssueHeaderTbls;
	}

	public void setPharStockIssueHeaderTbls(Set pharStockIssueHeaderTbls) {
		this.pharStockIssueHeaderTbls = pharStockIssueHeaderTbls;
	}

	public Set getNurseIpInstructionTbls() {
		return this.nurseIpInstructionTbls;
	}

	public void setNurseIpInstructionTbls(Set nurseIpInstructionTbls) {
		this.nurseIpInstructionTbls = nurseIpInstructionTbls;
	}

	public Set getNursingPostOpTbls() {
		return this.nursingPostOpTbls;
	}

	public void setNursingPostOpTbls(Set nursingPostOpTbls) {
		this.nursingPostOpTbls = nursingPostOpTbls;
	}

	public Set getDiscountHeaderTbls() {
		return this.discountHeaderTbls;
	}

	public void setDiscountHeaderTbls(Set discountHeaderTbls) {
		this.discountHeaderTbls = discountHeaderTbls;
	}

	public Set getPatientPaymentHeaderTbls() {
		return this.patientPaymentHeaderTbls;
	}

	public void setPatientPaymentHeaderTbls(Set patientPaymentHeaderTbls) {
		this.patientPaymentHeaderTbls = patientPaymentHeaderTbls;
	}

	public Set getNursingIntraOpTbls() {
		return this.nursingIntraOpTbls;
	}

	public void setNursingIntraOpTbls(Set nursingIntraOpTbls) {
		this.nursingIntraOpTbls = nursingIntraOpTbls;
	}

	public Set getPaymentServiceDetailsTbls() {
		return this.paymentServiceDetailsTbls;
	}

	public void setPaymentServiceDetailsTbls(Set paymentServiceDetailsTbls) {
		this.paymentServiceDetailsTbls = paymentServiceDetailsTbls;
	}

	public Set getEpisodePayerPlanTbls() {
		return this.episodePayerPlanTbls;
	}

	public void setEpisodePayerPlanTbls(Set episodePayerPlanTbls) {
		this.episodePayerPlanTbls = episodePayerPlanTbls;
	}

	/*public Set getMedDisProcPerformedTbls() {
		return this.medDisProcPerformedTbls;
	}

	public void setMedDisProcPerformedTbls(Set medDisProcPerformedTbls) {
		this.medDisProcPerformedTbls = medDisProcPerformedTbls;
	}*/

	public Set getBookBedTbls() {
		return this.bookBedTbls;
	}

	public void setBookBedTbls(Set bookBedTbls) {
		this.bookBedTbls = bookBedTbls;
	}

	public Set getNurseAssessmentFormTbls() {
		return this.nurseAssessmentFormTbls;
	}

	public void setNurseAssessmentFormTbls(Set nurseAssessmentFormTbls) {
		this.nurseAssessmentFormTbls = nurseAssessmentFormTbls;
	}

	public Set getMedicalDischargeDetailsTbls() {
		return this.medicalDischargeDetailsTbls;
	}

	public void setMedicalDischargeDetailsTbls(Set medicalDischargeDetailsTbls) {
		this.medicalDischargeDetailsTbls = medicalDischargeDetailsTbls;
	}

	public Set getCostComponentTransactionTbls() {
		return this.costComponentTransactionTbls;
	}

	public void setCostComponentTransactionTbls(Set costComponentTransactionTbls) {
		this.costComponentTransactionTbls = costComponentTransactionTbls;
	}

	public Set getDocCrossReferralTbls() {
		return this.docCrossReferralTbls;
	}

	public void setDocCrossReferralTbls(Set docCrossReferralTbls) {
		this.docCrossReferralTbls = docCrossReferralTbls;
	}

	public Set getIntraOpCheckListTbls() {
		return this.intraOpCheckListTbls;
	}

	public void setIntraOpCheckListTbls(Set intraOpCheckListTbls) {
		this.intraOpCheckListTbls = intraOpCheckListTbls;
	}

	public Set getDieticianWorklistOpdTbls() {
		return this.dieticianWorklistOpdTbls;
	}

	public void setDieticianWorklistOpdTbls(Set dieticianWorklistOpdTbls) {
		this.dieticianWorklistOpdTbls = dieticianWorklistOpdTbls;
	}

	public Set getPatientProceduresTbls() {
		return this.patientProceduresTbls;
	}

	public void setPatientProceduresTbls(Set patientProceduresTbls) {
		this.patientProceduresTbls = patientProceduresTbls;
	}

	/*public Set getBloodArrangementFormTbls() {
		return this.bloodArrangementFormTbls;
	}

	public void setBloodArrangementFormTbls(Set bloodArrangementFormTbls) {
		this.bloodArrangementFormTbls = bloodArrangementFormTbls;
	}*/

	public Set getAdmissionCheckListTbls() {
		return this.admissionCheckListTbls;
	}

	public void setAdmissionCheckListTbls(Set admissionCheckListTbls) {
		this.admissionCheckListTbls = admissionCheckListTbls;
	}

	public Set getAntiCoagulantChartTbls() {
		return this.antiCoagulantChartTbls;
	}

	public void setAntiCoagulantChartTbls(Set antiCoagulantChartTbls) {
		this.antiCoagulantChartTbls = antiCoagulantChartTbls;
	}

	public Set getPatientPrescribeDrugsTbls() {
		return this.patientPrescribeDrugsTbls;
	}

	public void setPatientPrescribeDrugsTbls(Set patientPrescribeDrugsTbls) {
		this.patientPrescribeDrugsTbls = patientPrescribeDrugsTbls;
	}

	public Set getDietPlanTbls() {
		return this.dietPlanTbls;
	}

	public void setDietPlanTbls(Set dietPlanTbls) {
		this.dietPlanTbls = dietPlanTbls;
	}

	public Set getLabUploadImagesTbls() {
		return this.labUploadImagesTbls;
	}

	public void setLabUploadImagesTbls(Set labUploadImagesTbls) {
		this.labUploadImagesTbls = labUploadImagesTbls;
	}

	public Set getBirthRegistrationTbls() {
		return this.birthRegistrationTbls;
	}

	public void setBirthRegistrationTbls(Set birthRegistrationTbls) {
		this.birthRegistrationTbls = birthRegistrationTbls;
	}

	public Set getPatientScreeningTbls() {
		return this.patientScreeningTbls;
	}

	public void setPatientScreeningTbls(Set patientScreeningTbls) {
		this.patientScreeningTbls = patientScreeningTbls;
	}

	public Set getFinancialDischargeTbls() {
		return this.financialDischargeTbls;
	}

	public void setFinancialDischargeTbls(Set financialDischargeTbls) {
		this.financialDischargeTbls = financialDischargeTbls;
	}

	public Set getEpisodeTagTbls() {
		return this.episodeTagTbls;
	}

	public void setEpisodeTagTbls(Set episodeTagTbls) {
		this.episodeTagTbls = episodeTagTbls;
	}

	public Set getPatientPersonalHistoryTbls() {
		return this.patientPersonalHistoryTbls;
	}

	public void setPatientPersonalHistoryTbls(Set patientPersonalHistoryTbls) {
		this.patientPersonalHistoryTbls = patientPersonalHistoryTbls;
	}

	public Set getMasterDataTbls() {
		return this.masterDataTbls;
	}

	public void setMasterDataTbls(Set masterDataTbls) {
		this.masterDataTbls = masterDataTbls;
	}

	public Set getNursingNotesTbls() {
		return this.nursingNotesTbls;
	}

	public void setNursingNotesTbls(Set nursingNotesTbls) {
		this.nursingNotesTbls = nursingNotesTbls;
	}

	public Set getEpisodeServiceRenderedTbls() {
		return this.episodeServiceRenderedTbls;
	}

	public void setEpisodeServiceRenderedTbls(Set episodeServiceRenderedTbls) {
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
	}

	public Set getCancelBedTbls() {
		return this.cancelBedTbls;
	}

	public void setCancelBedTbls(Set cancelBedTbls) {
		this.cancelBedTbls = cancelBedTbls;
	}

	/*public Set getPreOpCheckListTbls() {
		return this.preOpCheckListTbls;
	}

	public void setPreOpCheckListTbls(Set preOpCheckListTbls) {
		this.preOpCheckListTbls = preOpCheckListTbls;
	}*/

	public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}

	public byte[] getPhotoIdCard() {
		return photoIdCard;
	}

	public void setPhotoIdCard(byte[] photoIdCard) {
		this.photoIdCard = photoIdCard;
	}

	public MasterDepartmentTbl getMasterDepartmentTblForPrimaryDoctor() {
		return masterDepartmentTblForPrimaryDoctor;
	}

	public void setMasterDepartmentTblForPrimaryDoctor(
			MasterDepartmentTbl masterDepartmentTblForPrimaryDoctor) {
		this.masterDepartmentTblForPrimaryDoctor = masterDepartmentTblForPrimaryDoctor;
	}

	public MasterDepartmentTbl getMasterDepartmentTblAdmitingDoctor() {
		return masterDepartmentTblAdmitingDoctor;
	}

	public void setMasterDepartmentTblAdmitingDoctor(
			MasterDepartmentTbl masterDepartmentTblAdmitingDoctor) {
		this.masterDepartmentTblAdmitingDoctor = masterDepartmentTblAdmitingDoctor;
	}

	public EmpDetailsTbl getEmpDetailsTblAdmitingDoctor() {
		return empDetailsTblAdmitingDoctor;
	}

	public void setEmpDetailsTblAdmitingDoctor(
			EmpDetailsTbl empDetailsTblAdmitingDoctor) {
		this.empDetailsTblAdmitingDoctor = empDetailsTblAdmitingDoctor;
	}

	public MasterDistrictTbl getErmasterDistrictTbl() {
		return ermasterDistrictTbl;
	}

	public void setErmasterDistrictTbl(MasterDistrictTbl ermasterDistrictTbl) {
		this.ermasterDistrictTbl = ermasterDistrictTbl;
	}

	public MasterCountryTbl getErmasterCountryTbl() {
		return ermasterCountryTbl;
	}

	public void setErmasterCountryTbl(MasterCountryTbl ermasterCountryTbl) {
		this.ermasterCountryTbl = ermasterCountryTbl;
	}

	public Byte getErIsDisaster() {
		return erIsDisaster;
	}

	public void setErIsDisaster(Byte erIsDisaster) {
		this.erIsDisaster = erIsDisaster;
	}

	public String getRoomName() {
		return roomName;
	}

	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}

	public String getBedName() {
		return bedName;
	}

	public void setBedName(String bedName) {
		this.bedName = bedName;
	}

	public String getNursingStationName() {
		return nursingStationName;
	}

	public void setNursingStationName(String nursingStationName) {
		this.nursingStationName = nursingStationName;
	}

	public ShedulingDetailsTbl getShedulingDetailsTbl() {
		return shedulingDetailsTbl;
	}

	public void setShedulingDetailsTbl(ShedulingDetailsTbl shedulingDetailsTbl) {
		this.shedulingDetailsTbl = shedulingDetailsTbl;
	}

	public Byte getUnassignedPractitioner() {
		return unassignedPractitioner;
	}

	public void setUnassignedPractitioner(Byte unassignedPractitioner) {
		this.unassignedPractitioner = unassignedPractitioner;
	}

	public String getIsUnknownAllergy() {
		return isUnknownAllergy;
	}
	
	public void setIsUnknownAllergy(String isUnknownAllergy) {
		this.isUnknownAllergy = isUnknownAllergy;
	}
	
	public String getUnAssRemarks() {
		return unAssRemarks;
	}

	public void setUnAssRemarks(String unAssRemarks) {
		this.unAssRemarks = unAssRemarks;
	}
	public Date getMedDischargeDate() {
		return medDischargeDate;
	}
	public void setMedDischargeDate(Date medDischargeDate) {
		this.medDischargeDate = medDischargeDate;
	}
	
	public Date getFinanceDischargeDate() {
		return financeDischargeDate;
	}
	public void setFinanceDischargeDate(Date financeDischargeDate) {
		this.financeDischargeDate = financeDischargeDate;
	}
	public Integer getTatId() {
		return tatId;
	}
	public void setTatId(Integer tatId) {
		this.tatId = tatId;
	}
	public String getErEpisode() {
		return erEpisode;
	}
	public void setErEpisode(String erEpisode) {
		this.erEpisode = erEpisode;
	}
	
	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}
	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}
	
	public Date getSignOfTime() {
		return signOfTime;
	}
	public void setSignOfTime(Date signOfTime) {
		this.signOfTime = signOfTime;
	}
	/*public MasterRateTypeTbl getErMasterRateTypeTbl() {
		return erMasterRateTypeTbl;
	}

	public void setErMasterRateTypeTbl(MasterRateTypeTbl erMasterRateTypeTbl) {
		this.erMasterRateTypeTbl = erMasterRateTypeTbl;
	}*/
	public String getPreviousEpisodeType() {
		return previousEpisodeType;
	}
	public void setPreviousEpisodeType(String previousEpisodeType) {
		this.previousEpisodeType = previousEpisodeType;
	}
	public UserProfilesTbl getTatSignOffUser() {
		return tatSignOffUser;
	}
	public void setTatSignOffUser(UserProfilesTbl tatSignOffUser) {
		this.tatSignOffUser = tatSignOffUser;
	}
	public Date getTatSignOffTime() {
		return tatSignOffTime;
	}
	public void setTatSignOffTime(Date tatSignOffTime) {
		this.tatSignOffTime = tatSignOffTime;
	}
	public String getPayerPlan() {
		return payerPlan;
	}
	public void setPayerPlan(String payerPlan) {
		this.payerPlan = payerPlan;
	}
	public EmpDetailsTbl getEmpDetailsTblReferralSourceDoctor() {
		return empDetailsTblReferralSourceDoctor;
	}
	public void setEmpDetailsTblReferralSourceDoctor(
			EmpDetailsTbl empDetailsTblReferralSourceDoctor) {
		this.empDetailsTblReferralSourceDoctor = empDetailsTblReferralSourceDoctor;
	}
	public String getIdentificationMark() {
		return identificationMark;
	}
	public void setIdentificationMark(String identificationMark) {
		this.identificationMark = identificationMark;
	}
	public Byte getIsVip() {
		return isVip;
	}
	public void setIsVip(Byte isVip) {
		this.isVip = isVip;
	}
	
	public String getOtherReferral() {
		return otherReferral;
	}
	
	public void setOtherReferral(String otherReferral) {
		this.otherReferral = otherReferral;
	}
	
	public String getGpReferral() {
		return gpReferral;
	}
	
	public void setGpReferral(String gpReferral) {
		this.gpReferral = gpReferral;
	}
	public String getDayCareType() {
		return dayCareType;
	}
	public void setDayCareType(String dayCareType) {
		this.dayCareType = dayCareType;
	}
	
	public String getBuddyName() {
		return buddyName;
	}
	
	public void setBuddyName(String buddyName) {
		this.buddyName = buddyName;
	}
	
	public String getPaymentMode() {
		return paymentMode;
	}
	
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	
	public String getWardName() {
		return wardName;
	}
	public void setWardName(String wardName) {
		this.wardName = wardName;
	}
	
	public String getBedNumber() {
		return bedNumber;
	}
	public void setBedNumber(String bedNumber) {
		this.bedNumber = bedNumber;
	}
	public String getImageLinked() {
		return imageLinked;
	}
	public void setImageLinked(String imageLinked) {
		this.imageLinked = imageLinked;
	}
	public OutPatientToInPatientTransferTbl getOutPatientToInPatientTransferTbl() {
		return outPatientToInPatientTransferTbl;
	}
	public void setOutPatientToInPatientTransferTbl(OutPatientToInPatientTransferTbl outPatientToInPatientTransferTbl) {
		this.outPatientToInPatientTransferTbl = outPatientToInPatientTransferTbl;
	}
	public String getWellnessLinked() {
		return wellnessLinked;
	}
	public void setWellnessLinked(String wellnessLinked) {
		this.wellnessLinked = wellnessLinked;
	}
	public String getOpConsultLinked() {
		return opConsultLinked;
	}
	public void setOpConsultLinked(String opConsultLinked) {
		this.opConsultLinked = opConsultLinked;
	}
	public String getDischargeSummaryLinked() {
		return dischargeSummaryLinked;
	}
	public void setDischargeSummaryLinked(String dischargeSummaryLinked) {
		this.dischargeSummaryLinked = dischargeSummaryLinked;
	}
	public String getPrescriptionLinked() {
		return prescriptionLinked;
	}
	public void setPrescriptionLinked(String prescriptionLinked) {
		this.prescriptionLinked = prescriptionLinked;
	}
	public String getInvoiceLinked() {
		return invoiceLinked;
	}
	public void setInvoiceLinked(String invoiceLinked) {
		this.invoiceLinked = invoiceLinked;
	}
	 public MasterMedicalDisciplineTbl getMasterMedicalDisciplineTbl() {
	        return this.masterMedicalDisciplineTbl;
	    }
	    
	    public void setMasterMedicalDisciplineTbl(final MasterMedicalDisciplineTbl masterMedicalDisciplineTbl) {
	        this.masterMedicalDisciplineTbl = masterMedicalDisciplineTbl;
	    }
	    public Long getTokenNo() {
			return tokenNo;
		}
		public void setTokenNo(Long tokenNo) {
			this.tokenNo = tokenNo;
		}
		public MasterCampLocationTbl getMasterCampLocationTbl() {
			return masterCampLocationTbl;
		}
		public void setMasterCampLocationTbl(MasterCampLocationTbl masterCampLocationTbl) {
			this.masterCampLocationTbl = masterCampLocationTbl;
		}
		public UserProfilesTbl getUserProfilesTbl1() {
			return userProfilesTbl1;
		}
		public void setUserProfilesTbl1(UserProfilesTbl userProfilesTbl1) {
			this.userProfilesTbl1 = userProfilesTbl1;
		}
	    
}