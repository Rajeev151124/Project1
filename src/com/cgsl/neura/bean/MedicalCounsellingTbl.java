package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MedicalCounsellingTbl entity. @author MyEclipse Persistence Tools
 */

public class MedicalCounsellingTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer counsellingId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterPayerInsuranceTbl masterPayerInsuranceTbl;
	private MsCustAcctGrpSpTbl msCustAcctGrpSpTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterIcdCodesTbl masterIcdCodesTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private MasterRateTypeTbl masterRateTypeTblEligible;
	private MasterRateTypeTbl masterRateTypeTblUpgrade;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MsServicePackRateTbl msServicePackRateTbl;
	private String payerSubCategory;
	private String admittingDoctor;
	private String diagnosis;
	private String roomEligibilty;
	private String roomOpted;
	private String roomUpgradation;
	private Double roomRent;
	private String otherServices;
	private Long icuDays;
	private Long icuRate;
	private Long icuTotal;
	private Integer investigationDays;
	private Long investigationRate;
	private Long investigationTotal;
	private Integer docDays;
	private Double docFee;
	private Double docFeeTotal;
	private String drugs;
	private String bedProcedures;
	private String bloodProduct;
	private String estimationProvided;
	private String depositRequested;
	private Date admissionDate;
	private Date counsellingDate;
	private String counselledBy;
	private String remarks;
	private Integer totalInsured;
	private Double estimatedAmount;
	private String icuactuals;
	private String investigationsactuals;
	private String doctoractuals;
	private String estimationamount;
	private String ratetype;
	private String rateType;
	private Double consultFee;
	private Integer dmoDays;
	private Double dmoFee;
	private Double dmoFeeTotal;
	private Double addAdminCharge;
	// Constructors

	/** default constructor */
	public MedicalCounsellingTbl() {
	}
	// Property accessors

	public Integer getCounsellingId() {
		return this.counsellingId;
	}

	public void setCounsellingId(Integer counsellingId) {
		this.counsellingId = counsellingId;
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

	public String getDiagnosis() {
		return this.diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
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

	public Double getRoomRent() {
		return this.roomRent;
	}

	public void setRoomRent(Double roomRent) {
		this.roomRent = roomRent;
	}

	public String getOtherServices() {
		return this.otherServices;
	}

	public void setOtherServices(String otherServices) {
		this.otherServices = otherServices;
	}

	public Long getIcuDays() {
		return this.icuDays;
	}

	public void setIcuDays(Long icuDays) {
		this.icuDays = icuDays;
	}

	public Long getIcuRate() {
		return this.icuRate;
	}

	public void setIcuRate(Long icuRate) {
		this.icuRate = icuRate;
	}

	public Long getIcuTotal() {
		return this.icuTotal;
	}

	public void setIcuTotal(Long icuTotal) {
		this.icuTotal = icuTotal;
	}

	public Integer getInvestigationDays() {
		return this.investigationDays;
	}

	public void setInvestigationDays(Integer investigationDays) {
		this.investigationDays = investigationDays;
	}

	public Long getInvestigationRate() {
		return this.investigationRate;
	}

	public void setInvestigationRate(Long investigationRate) {
		this.investigationRate = investigationRate;
	}

	public Long getInvestigationTotal() {
		return this.investigationTotal;
	}

	public void setInvestigationTotal(Long investigationTotal) {
		this.investigationTotal = investigationTotal;
	}

	public Integer getDocDays() {
		return this.docDays;
	}

	public void setDocDays(Integer docDays) {
		this.docDays = docDays;
	}

	public Double getDocFee() {
		return this.docFee;
	}

	public void setDocFee(Double docFee) {
		this.docFee = docFee;
	}

	public Double getDocFeeTotal() {
		return this.docFeeTotal;
	}

	public void setDocFeeTotal(Double docFeeTotal) {
		this.docFeeTotal = docFeeTotal;
	}

	public String getDrugs() {
		return this.drugs;
	}

	public void setDrugs(String drugs) {
		this.drugs = drugs;
	}

	public String getBedProcedures() {
		return this.bedProcedures;
	}

	public void setBedProcedures(String bedProcedures) {
		this.bedProcedures = bedProcedures;
	}

	public String getBloodProduct() {
		return this.bloodProduct;
	}

	public void setBloodProduct(String bloodProduct) {
		this.bloodProduct = bloodProduct;
	}

	public String getEstimationProvided() {
		return this.estimationProvided;
	}

	public void setEstimationProvided(String estimationProvided) {
		this.estimationProvided = estimationProvided;
	}

	public String getDepositRequested() {
		return this.depositRequested;
	}

	public void setDepositRequested(String depositRequested) {
		this.depositRequested = depositRequested;
	}

	public Date getAdmissionDate() {
		return this.admissionDate;
	}

	public void setAdmissionDate(Date admissionDate) {
		this.admissionDate = admissionDate;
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

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Integer getTotalInsured() {
		return this.totalInsured;
	}

	public void setTotalInsured(Integer totalInsured) {
		this.totalInsured = totalInsured;
	}

	public Double getEstimatedAmount() {
		return this.estimatedAmount;
	}

	public void setEstimatedAmount(Double estimatedAmount) {
		this.estimatedAmount = estimatedAmount;
	}

	public String getIcuactuals() {
		return this.icuactuals;
	}

	public void setIcuactuals(String icuactuals) {
		this.icuactuals = icuactuals;
	}

	public String getInvestigationsactuals() {
		return this.investigationsactuals;
	}

	public void setInvestigationsactuals(String investigationsactuals) {
		this.investigationsactuals = investigationsactuals;
	}

	public String getDoctoractuals() {
		return this.doctoractuals;
	}

	public void setDoctoractuals(String doctoractuals) {
		this.doctoractuals = doctoractuals;
	}

	public String getEstimationamount() {
		return this.estimationamount;
	}

	public void setEstimationamount(String estimationamount) {
		this.estimationamount = estimationamount;
	}

	public String getRatetype() {
		return this.ratetype;
	}

	public void setRatetype(String ratetype) {
		this.ratetype = ratetype;
	}

	public String getRateType() {
		return this.rateType;
	}

	public void setRateType(String rateType) {
		this.rateType = rateType;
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

	public MasterIcdCodesTbl getMasterIcdCodesTbl() {
		return masterIcdCodesTbl;
	}

	public void setMasterIcdCodesTbl(MasterIcdCodesTbl masterIcdCodesTbl) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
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

	public Double getConsultFee() {
		return consultFee;
	}

	public void setConsultFee(Double consultFee) {
		this.consultFee = consultFee;
	}

	public Integer getDmoDays() {
		return dmoDays;
	}

	public void setDmoDays(Integer dmoDays) {
		this.dmoDays = dmoDays;
	}

	public Double getDmoFee() {
		return dmoFee;
	}

	public void setDmoFee(Double dmoFee) {
		this.dmoFee = dmoFee;
	}

	public Double getDmoFeeTotal() {
		return dmoFeeTotal;
	}

	public void setDmoFeeTotal(Double dmoFeeTotal) {
		this.dmoFeeTotal = dmoFeeTotal;
	}

	public Double getAddAdminCharge() {
		return addAdminCharge;
	}

	public void setAddAdminCharge(Double addAdminCharge) {
		this.addAdminCharge = addAdminCharge;
	}

	

}