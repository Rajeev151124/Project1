package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * SurgicalNonPackageTbl entity. @author MyEclipse Persistence Tools
 */

public class SurgicalNonPackageTbl implements java.io.Serializable {

	// Fields

	private Integer surgicalNonPkgId;
	private MsCustAcctGrpSpTbl msCustAcctGrpSpTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterRateTypeTbl masterRateTypeTblByRateTypeIdUpgrade;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterPayerInsuranceTbl masterPayerInsuranceTbl;
	private MasterCptCodeTbl masterCptCodeTbl;
	private MasterRateTypeTbl masterRateTypeTblByRateTypeIdEligible;
	private MasterIcdCodesTbl masterIcdCodesTbl;
	private MsServicePackRateTbl msServicePackRateTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private MasterRateTypeTbl masterRateTypeTblByRateTypeId;
	private String payerSubCategory;
	private String admittingDoctor;
	private Long estimatedDays;
	private String roomEligibilty;
	private String roomOpted;
	private String roomUpgradation;
	private String surProcedure;
	private String surgery;
	private Double totalInsured;
	private Double roomRent;
	private Double icuCharges;
	private String consumables;
	private String investigations;
	private Double doctorFee;
	private Double dmoCharge;
	private Double feeChargeTotal;
	private Double crossConsult;
	private String implants;
	private String bedProcedures;
	private Double otCharges;
	private Double powCharges;
	private String surgeon1;
	private String surgeon2;
	private String surgeon3;
	private Double risk;
	private Double seroPositiveCases;
	private Double emergencyCases;
	private Date counsellingDate;
	private String counselledBy;
	private String rateType;
	private Date admissionDate;
	private String patientName;
	private Double anesthetistCharge;
	private Double asstSurgeonCharges;
	private Double procedureCharge;
	private Double totalEstimation;
	private Double consultationFee;
	private Double addAdminCharge;
	private Set counsellingProceduresTbls = new HashSet(0);
	private Set counsellingDiagnosisTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public SurgicalNonPackageTbl() {
	}

	// Property accessors

	public Integer getSurgicalNonPkgId() {
		return this.surgicalNonPkgId;
	}

	public void setSurgicalNonPkgId(Integer surgicalNonPkgId) {
		this.surgicalNonPkgId = surgicalNonPkgId;
	}

	public MsCustAcctGrpSpTbl getMsCustAcctGrpSpTbl() {
		return this.msCustAcctGrpSpTbl;
	}

	public void setMsCustAcctGrpSpTbl(MsCustAcctGrpSpTbl msCustAcctGrpSpTbl) {
		this.msCustAcctGrpSpTbl = msCustAcctGrpSpTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTblByRateTypeIdUpgrade() {
		return this.masterRateTypeTblByRateTypeIdUpgrade;
	}

	public void setMasterRateTypeTblByRateTypeIdUpgrade(
			MasterRateTypeTbl masterRateTypeTblByRateTypeIdUpgrade) {
		this.masterRateTypeTblByRateTypeIdUpgrade = masterRateTypeTblByRateTypeIdUpgrade;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterPayerInsuranceTbl getMasterPayerInsuranceTbl() {
		return this.masterPayerInsuranceTbl;
	}

	public void setMasterPayerInsuranceTbl(
			MasterPayerInsuranceTbl masterPayerInsuranceTbl) {
		this.masterPayerInsuranceTbl = masterPayerInsuranceTbl;
	}

	public MasterCptCodeTbl getMasterCptCodeTbl() {
		return this.masterCptCodeTbl;
	}

	public void setMasterCptCodeTbl(MasterCptCodeTbl masterCptCodeTbl) {
		this.masterCptCodeTbl = masterCptCodeTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTblByRateTypeIdEligible() {
		return this.masterRateTypeTblByRateTypeIdEligible;
	}

	public void setMasterRateTypeTblByRateTypeIdEligible(
			MasterRateTypeTbl masterRateTypeTblByRateTypeIdEligible) {
		this.masterRateTypeTblByRateTypeIdEligible = masterRateTypeTblByRateTypeIdEligible;
	}

	public MasterIcdCodesTbl getMasterIcdCodesTbl() {
		return this.masterIcdCodesTbl;
	}

	public void setMasterIcdCodesTbl(MasterIcdCodesTbl masterIcdCodesTbl) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
	}

	public MsServicePackRateTbl getMsServicePackRateTbl() {
		return this.msServicePackRateTbl;
	}

	public void setMsServicePackRateTbl(
			MsServicePackRateTbl msServicePackRateTbl) {
		this.msServicePackRateTbl = msServicePackRateTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return this.msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTblByRateTypeId() {
		return this.masterRateTypeTblByRateTypeId;
	}

	public void setMasterRateTypeTblByRateTypeId(
			MasterRateTypeTbl masterRateTypeTblByRateTypeId) {
		this.masterRateTypeTblByRateTypeId = masterRateTypeTblByRateTypeId;
	}

	public String getPayerSubCategory() {
		return this.payerSubCategory;
	}

	public void setPayerSubCategory(String payerSubCategory) {
		this.payerSubCategory = payerSubCategory;
	}

	public String getAdmittingDoctor() {
		return this.admittingDoctor;
	}

	public void setAdmittingDoctor(String admittingDoctor) {
		this.admittingDoctor = admittingDoctor;
	}

	public Long getEstimatedDays() {
		return this.estimatedDays;
	}

	public void setEstimatedDays(Long estimatedDays) {
		this.estimatedDays = estimatedDays;
	}

	public String getRoomEligibilty() {
		return this.roomEligibilty;
	}

	public void setRoomEligibilty(String roomEligibilty) {
		this.roomEligibilty = roomEligibilty;
	}

	public String getRoomOpted() {
		return this.roomOpted;
	}

	public void setRoomOpted(String roomOpted) {
		this.roomOpted = roomOpted;
	}

	public String getRoomUpgradation() {
		return this.roomUpgradation;
	}

	public void setRoomUpgradation(String roomUpgradation) {
		this.roomUpgradation = roomUpgradation;
	}

	public String getSurProcedure() {
		return this.surProcedure;
	}

	public void setSurProcedure(String surProcedure) {
		this.surProcedure = surProcedure;
	}

	public String getSurgery() {
		return this.surgery;
	}

	public void setSurgery(String surgery) {
		this.surgery = surgery;
	}

	public Double getTotalInsured() {
		return this.totalInsured;
	}

	public void setTotalInsured(Double totalInsured) {
		this.totalInsured = totalInsured;
	}

	public Double getRoomRent() {
		return this.roomRent;
	}

	public void setRoomRent(Double roomRent) {
		this.roomRent = roomRent;
	}

	public Double getIcuCharges() {
		return this.icuCharges;
	}

	public void setIcuCharges(Double icuCharges) {
		this.icuCharges = icuCharges;
	}

	public String getConsumables() {
		return this.consumables;
	}

	public void setConsumables(String consumables) {
		this.consumables = consumables;
	}

	public String getInvestigations() {
		return this.investigations;
	}

	public void setInvestigations(String investigations) {
		this.investigations = investigations;
	}

	public Double getDoctorFee() {
		return this.doctorFee;
	}

	public void setDoctorFee(Double doctorFee) {
		this.doctorFee = doctorFee;
	}

	public Double getDmoCharge() {
		return this.dmoCharge;
	}

	public void setDmoCharge(Double dmoCharge) {
		this.dmoCharge = dmoCharge;
	}

	public Double getFeeChargeTotal() {
		return this.feeChargeTotal;
	}

	public void setFeeChargeTotal(Double feeChargeTotal) {
		this.feeChargeTotal = feeChargeTotal;
	}

	public Double getCrossConsult() {
		return this.crossConsult;
	}

	public void setCrossConsult(Double crossConsult) {
		this.crossConsult = crossConsult;
	}

	public String getImplants() {
		return this.implants;
	}

	public void setImplants(String implants) {
		this.implants = implants;
	}

	public String getBedProcedures() {
		return this.bedProcedures;
	}

	public void setBedProcedures(String bedProcedures) {
		this.bedProcedures = bedProcedures;
	}

	public Double getOtCharges() {
		return this.otCharges;
	}

	public void setOtCharges(Double otCharges) {
		this.otCharges = otCharges;
	}

	public Double getPowCharges() {
		return this.powCharges;
	}

	public void setPowCharges(Double powCharges) {
		this.powCharges = powCharges;
	}

	public String getSurgeon1() {
		return this.surgeon1;
	}

	public void setSurgeon1(String surgeon1) {
		this.surgeon1 = surgeon1;
	}

	public String getSurgeon2() {
		return this.surgeon2;
	}

	public void setSurgeon2(String surgeon2) {
		this.surgeon2 = surgeon2;
	}

	public String getSurgeon3() {
		return this.surgeon3;
	}

	public void setSurgeon3(String surgeon3) {
		this.surgeon3 = surgeon3;
	}

	public Double getRisk() {
		return this.risk;
	}

	public void setRisk(Double risk) {
		this.risk = risk;
	}

	public Double getSeroPositiveCases() {
		return this.seroPositiveCases;
	}

	public void setSeroPositiveCases(Double seroPositiveCases) {
		this.seroPositiveCases = seroPositiveCases;
	}

	public Double getEmergencyCases() {
		return this.emergencyCases;
	}

	public void setEmergencyCases(Double emergencyCases) {
		this.emergencyCases = emergencyCases;
	}

	public Date getCounsellingDate() {
		return this.counsellingDate;
	}

	public void setCounsellingDate(Date counsellingDate) {
		this.counsellingDate = counsellingDate;
	}

	public String getCounselledBy() {
		return this.counselledBy;
	}

	public void setCounselledBy(String counselledBy) {
		this.counselledBy = counselledBy;
	}

	public String getRateType() {
		return this.rateType;
	}

	public void setRateType(String rateType) {
		this.rateType = rateType;
	}

	public Date getAdmissionDate() {
		return this.admissionDate;
	}

	public void setAdmissionDate(Date admissionDate) {
		this.admissionDate = admissionDate;
	}

	public Double getAnesthetistCharge() {
		return this.anesthetistCharge;
	}

	public void setAnesthetistCharge(Double anesthetistCharge) {
		this.anesthetistCharge = anesthetistCharge;
	}

	public Double getAsstSurgeonCharges() {
		return this.asstSurgeonCharges;
	}

	public void setAsstSurgeonCharges(Double asstSurgeonCharges) {
		this.asstSurgeonCharges = asstSurgeonCharges;
	}

	public Double getProcedureCharge() {
		return this.procedureCharge;
	}

	public void setProcedureCharge(Double procedureCharge) {
		this.procedureCharge = procedureCharge;
	}

	public Double getTotalEstimation() {
		return this.totalEstimation;
	}

	public void setTotalEstimation(Double totalEstimation) {
		this.totalEstimation = totalEstimation;
	}

	public Double getConsultationFee() {
		return this.consultationFee;
	}

	public void setConsultationFee(Double consultationFee) {
		this.consultationFee = consultationFee;
	}

	public Set getCounsellingProceduresTbls() {
		return this.counsellingProceduresTbls;
	}

	public void setCounsellingProceduresTbls(Set counsellingProceduresTbls) {
		this.counsellingProceduresTbls = counsellingProceduresTbls;
	}

	public Set getCounsellingDiagnosisTbls() {
		return this.counsellingDiagnosisTbls;
	}

	public void setCounsellingDiagnosisTbls(Set counsellingDiagnosisTbls) {
		this.counsellingDiagnosisTbls = counsellingDiagnosisTbls;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public Double getAddAdminCharge() {
		return addAdminCharge;
	}

	public void setAddAdminCharge(Double addAdminCharge) {
		this.addAdminCharge = addAdminCharge;
	}

}