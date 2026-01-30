package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * EpisodePayerPlanTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EpisodePayerPlanTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer episodePayerPlanId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	//private MasterPayerPlanTbl masterPayerPlanTbl;
	private MasterBedTbl masterBedTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private MasterPayerInsuranceTbl masterPayerInsuranceTbl;
	private MasterEligibilityPlanTbl masterEligibilityPlanTbl;
	private MsCustomerSpTbl msCustomerSpTblByTariff;
	private String  policyNo;
	private Date validUpto;
	private Double creditLimit;
	private String rank;
	private String primaryInsurer;
	private String payerPlanName;
    private String customerGroup="";
    private String activePayer;
    private MasterRateTypeTbl masterRateTypeTbl;
    private MasterRelationTbl masterRelationTbl;
    private String alNo;
    private MasterBedTbl bedId;
    //Added for opd registration screen
    private String claimIdNo;
    private String referredBy;
    private String employeeName;
	// Property accessors

	public String getAlNo() {
		return alNo;
	}

	public void setAlNo(String alNo) {
		this.alNo = alNo;
	}

	public Integer getEpisodePayerPlanId() {
		return this.episodePayerPlanId;
	}

	public void setEpisodePayerPlanId(Integer episodePayerPlanId) {
		this.episodePayerPlanId = episodePayerPlanId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterEligibilityPlanTbl getMasterEligibilityPlanTbl() {
		return this.masterEligibilityPlanTbl;
	}

	public void setMasterEligibilityPlanTbl(
			MasterEligibilityPlanTbl masterEligibilityPlanTbl) {
		this.masterEligibilityPlanTbl = masterEligibilityPlanTbl;
	}

	public String  getPolicyNo() {
		return this.policyNo;
	}

	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}

	public Date getValidUpto() {
		return this.validUpto;
	}

	public void setValidUpto(Date validUpto) {
		this.validUpto = validUpto;
	}

	public Double getCreditLimit() {
		return this.creditLimit;
	}

	public void setCreditLimit(Double creditLimit) {
		this.creditLimit = creditLimit;
	}

	public String getRank() {
		return this.rank;
	}

	public void setRank(String rank) {
		this.rank = rank;
	}

	public String getPrimaryInsurer() {
		return this.primaryInsurer;
	}

	public void setPrimaryInsurer(String primaryInsurer) {
		this.primaryInsurer = primaryInsurer;
	}

	public String getPayerPlanName() {
		return payerPlanName;
	}

	public void setPayerPlanName(String payerPlanName) {
		this.payerPlanName = payerPlanName;
	}

	public String getCustomerGroup() {
		return customerGroup;
	}

	public void setCustomerGroup(String customerGroup) {
		this.customerGroup = customerGroup;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public MasterPayerInsuranceTbl getMasterPayerInsuranceTbl() {
		return masterPayerInsuranceTbl;
	}

	public void setMasterPayerInsuranceTbl(
			MasterPayerInsuranceTbl masterPayerInsuranceTbl) {
		this.masterPayerInsuranceTbl = masterPayerInsuranceTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTblByTariff() {
		return msCustomerSpTblByTariff;
	}

	public void setMsCustomerSpTblByTariff(MsCustomerSpTbl msCustomerSpTblByTariff) {
		this.msCustomerSpTblByTariff = msCustomerSpTblByTariff;
	}

	public String getActivePayer() {
		return activePayer;
	}

	public void setActivePayer(String activePayer) {
		this.activePayer = activePayer;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public MasterRelationTbl getMasterRelationTbl() {
		return masterRelationTbl;
	}

	public void setMasterRelationTbl(MasterRelationTbl masterRelationTbl) {
		this.masterRelationTbl = masterRelationTbl;
	}

	public String getClaimIdNo() {
		return claimIdNo;
	}

	public void setClaimIdNo(String claimIdNo) {
		this.claimIdNo = claimIdNo;
	}

	public String getReferredBy() {
		return referredBy;
	}

	public void setReferredBy(String referredBy) {
		this.referredBy = referredBy;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	
	public MasterBedTbl getBedId() {
		return bedId;
	}
	public void setBedId(MasterBedTbl bedId) {
		this.bedId = bedId;
	}
    
}