package com.cgsl.neura.hrBean;

import org.apache.struts.action.ActionForm;

/**
 * MasterLeavePolicyTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterLeavePolicyTbl extends ActionForm {

	// Fields

	private Long policyId;
	private MasterPositionTbl masterPositionTbl;
	private MasterHrEmpTypeTbl masterHrEmpTypeTbl;
	private Double annualLeave;
	private Double casualLeave;
	private Double sickLeave;
	private Double maternityLeave;
	private Double paternityLeave;
	private String compOff;
	private String annualLeaveCarry;
	private String casualLeaveCarry;
	private String sickLeaveCarry;
	private Double causalCarryForward;
	private Double annualCarryForward;
	private Double sickCarryForward;
	private Double OptionalLeave;
	private Double GeneralLeave;
	private Double CompOffCarryForward;



	// Property accessors

	public Long getPolicyId() {
		return this.policyId;
	}

	public void setPolicyId(Long policyId) {
		this.policyId = policyId;
	}

	public MasterPositionTbl getMasterPositionTbl() {
		return this.masterPositionTbl;
	}

	public void setMasterPositionTbl(MasterPositionTbl masterPositionTbl) {
		this.masterPositionTbl = masterPositionTbl;
	}

	public MasterHrEmpTypeTbl getMasterHrEmpTypeTbl() {
		return this.masterHrEmpTypeTbl;
	}

	public void setMasterHrEmpTypeTbl(MasterHrEmpTypeTbl masterHrEmpTypeTbl) {
		this.masterHrEmpTypeTbl = masterHrEmpTypeTbl;
	}

	public Double getAnnualLeave() {
		return this.annualLeave;
	}

	public void setAnnualLeave(Double annualLeave) {
		this.annualLeave = annualLeave;
	}

	public Double getCasualLeave() {
		return this.casualLeave;
	}

	public void setCasualLeave(Double casualLeave) {
		this.casualLeave = casualLeave;
	}

	public Double getSickLeave() {
		return this.sickLeave;
	}

	public void setSickLeave(Double sickLeave) {
		this.sickLeave = sickLeave;
	}

	public Double getMaternityLeave() {
		return this.maternityLeave;
	}

	public void setMaternityLeave(Double maternityLeave) {
		this.maternityLeave = maternityLeave;
	}

	public Double getPaternityLeave() {
		return this.paternityLeave;
	}

	public void setPaternityLeave(Double paternityLeave) {
		this.paternityLeave = paternityLeave;
	}

	public String getCompOff() {
		return this.compOff;
	}

	public void setCompOff(String compOff) {
		this.compOff = compOff;
	}

	public String getAnnualLeaveCarry() {
		return this.annualLeaveCarry;
	}

	public void setAnnualLeaveCarry(String annualLeaveCarry) {
		this.annualLeaveCarry = annualLeaveCarry;
	}

	public String getCasualLeaveCarry() {
		return this.casualLeaveCarry;
	}

	public void setCasualLeaveCarry(String casualLeaveCarry) {
		this.casualLeaveCarry = casualLeaveCarry;
	}

	public String getSickLeaveCarry() {
		return this.sickLeaveCarry;
	}

	public void setSickLeaveCarry(String sickLeaveCarry) {
		this.sickLeaveCarry = sickLeaveCarry;
	}

	public Double getCausalCarryForward() {
		return causalCarryForward;
	}

	public void setCausalCarryForward(Double causalCarryForward) {
		this.causalCarryForward = causalCarryForward;
	}

	public Double getAnnualCarryForward() {
		return annualCarryForward;
	}

	public void setAnnualCarryForward(Double annualCarryForward) {
		this.annualCarryForward = annualCarryForward;
	}

	public Double getSickCarryForward() {
		return sickCarryForward;
	}

	public void setSickCarryForward(Double sickCarryForward) {
		this.sickCarryForward = sickCarryForward;
	}

	public Double getOptionalLeave() {
		return OptionalLeave;
	}

	public void setOptionalLeave(Double optionalLeave) {
		OptionalLeave = optionalLeave;
	}

	public Double getGeneralLeave() {
		return GeneralLeave;
	}

	public void setGeneralLeave(Double generalLeave) {
		GeneralLeave = generalLeave;
	}

	public Double getCompOffCarryForward() {
		return CompOffCarryForward;
	}

	public void setCompOffCarryForward(Double compOffCarryForward) {
		CompOffCarryForward = compOffCarryForward;
	}
	
}