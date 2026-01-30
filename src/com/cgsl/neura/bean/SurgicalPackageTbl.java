package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * SurgicalPackageTbl entity. @author MyEclipse Persistence Tools
 */

public class SurgicalPackageTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer surgicalPkgId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterPayerInsuranceTbl masterPayerInsuranceTbl;
	private MsCustAcctGrpSpTbl msCustAcctGrpSpTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterCptCodeTbl masterCptCodeTbl;
	private MasterIcdCodesTbl masterIcdCodesTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private MasterRateTypeTbl masterRateTypeTblEligible;
	private MasterRateTypeTbl masterRateTypeTblUpgrade;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MsServicePackRateTbl msServicePackRateTbl;
	private String payerSubCategory;
	private String admittingDoctor;
	private Long estimatedDays;
	private String roomEligibilty;
	private String roomOpted;
	private String roomUpgradation;
	private String surProcedure;
	private String surgery;
	private Long totalInsured;
	private Long packageCharges;
	private String packageInclusions;
	private String otherDetails;
	private String packageExclusions;
	private String implants;
	private Double roomRent;
	private Date counsellingDate;
	private String counselledBy;
	private String rateType;
	private Date admissionDate;
	private String payerInsurance;
	private Double totalEstimation;
	private Double consultationFee;
	private String patientName;
	private Double addAdminCharge;
	// Constructors

	/** default constructor */
	public SurgicalPackageTbl() {
	}


	// Property accessors

	public Integer getSurgicalPkgId() {
		return this.surgicalPkgId;
	}

	public void setSurgicalPkgId(Integer surgicalPkgId) {
		this.surgicalPkgId = surgicalPkgId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterPayerInsuranceTbl getMasterPayerInsuranceTbl() {
		return this.masterPayerInsuranceTbl;
	}

	public void setMasterPayerInsuranceTbl(
			MasterPayerInsuranceTbl masterPayerInsuranceTbl) {
		this.masterPayerInsuranceTbl = masterPayerInsuranceTbl;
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

	public Long getTotalInsured() {
		return this.totalInsured;
	}

	public void setTotalInsured(Long totalInsured) {
		this.totalInsured = totalInsured;
	}

	public Long getPackageCharges() {
		return this.packageCharges;
	}

	public void setPackageCharges(Long packageCharges) {
		this.packageCharges = packageCharges;
	}

	public String getPackageInclusions() {
		return this.packageInclusions;
	}

	public void setPackageInclusions(String packageInclusions) {
		this.packageInclusions = packageInclusions;
	}

	public String getOtherDetails() {
		return this.otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public String getPackageExclusions() {
		return this.packageExclusions;
	}

	public void setPackageExclusions(String packageExclusions) {
		this.packageExclusions = packageExclusions;
	}

	public String getImplants() {
		return this.implants;
	}

	public void setImplants(String implants) {
		this.implants = implants;
	}

	public Double getRoomRent() {
		return this.roomRent;
	}

	public void setRoomRent(Double roomRent) {
		this.roomRent = roomRent;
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

	public String getPayerInsurance() {
		return payerInsurance;
	}

	public void setPayerInsurance(String payerInsurance) {
		this.payerInsurance = payerInsurance;
	}

	public MsCustAcctGrpSpTbl getMsCustAcctGrpSpTbl() {
		return msCustAcctGrpSpTbl;
	}

	public void setMsCustAcctGrpSpTbl(MsCustAcctGrpSpTbl msCustAcctGrpSpTbl) {
		this.msCustAcctGrpSpTbl = msCustAcctGrpSpTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	public MasterCptCodeTbl getMasterCptCodeTbl() {
		return masterCptCodeTbl;
	}


	public void setMasterCptCodeTbl(MasterCptCodeTbl masterCptCodeTbl) {
		this.masterCptCodeTbl = masterCptCodeTbl;
	}


	public MasterIcdCodesTbl getMasterIcdCodesTbl() {
		return masterIcdCodesTbl;
	}

	public void setMasterIcdCodesTbl(MasterIcdCodesTbl masterIcdCodesTbl) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
	}


	public Double getTotalEstimation() {
		return totalEstimation;
	}


	public void setTotalEstimation(Double totalEstimation) {
		this.totalEstimation = totalEstimation;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTblEligible() {
		return masterRateTypeTblEligible;
	}

	public void setMasterRateTypeTblEligible(
			MasterRateTypeTbl masterRateTypeTblEligible) {
		this.masterRateTypeTblEligible = masterRateTypeTblEligible;
	}

	public MasterRateTypeTbl getMasterRateTypeTblUpgrade() {
		return masterRateTypeTblUpgrade;
	}

	public void setMasterRateTypeTblUpgrade(
			MasterRateTypeTbl masterRateTypeTblUpgrade) {
		this.masterRateTypeTblUpgrade = masterRateTypeTblUpgrade;
	}


	public Double getConsultationFee() {
		return consultationFee;
	}


	public void setConsultationFee(Double consultationFee) {
		this.consultationFee = consultationFee;
	}


	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}


	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}


	public MsServicePackRateTbl getMsServicePackRateTbl() {
		return msServicePackRateTbl;
	}


	public void setMsServicePackRateTbl(MsServicePackRateTbl msServicePackRateTbl) {
		this.msServicePackRateTbl = msServicePackRateTbl;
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