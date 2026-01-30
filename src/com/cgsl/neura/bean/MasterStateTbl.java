package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterStateTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterStateTbl extends ActionForm implements java.io.Serializable {

	// Fields  

	private Integer stateId;
	private MasterCountryTbl masterCountryTbl;
	private String stateDesc;
	private String stateCode;
	private String stateFlag;
	private Set donorDetailsTbls = new HashSet(0);
	private Set masterBankTbls = new HashSet(0);
	private Set masterVendorTbls = new HashSet(0);
	private Set permanentAddressTbls = new HashSet(0);
	private Set temporaryAddressTbls = new HashSet(0);
	private Set masterGroupTbls = new HashSet(0);
	private Set masterServiceEntityTbls = new HashSet(0);
	private Set empDetailsTblsForPerStateId = new HashSet(0);
	private Set masterLocationTbls = new HashSet(0);
	private Set patientDetailsTbls = new HashSet(0);
	private Set empDetailsTblsForRelStateId = new HashSet(0);
	private Set empDetailsTblsForTempStateId = new HashSet(0);
	private Set kinAddressTbls = new HashSet(0);
	private Set masterCustomerFinTbls = new HashSet(0);
	private Set masterStoreTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterStateTbl() {
	}

	/** full constructor */
	public MasterStateTbl(MasterCountryTbl masterCountryTbl, String stateDesc,
			String stateFlag, Set donorDetailsTbls, Set masterBankTbls,
			Set masterVendorTbls, Set permanentAddressTbls,
			Set temporaryAddressTbls, Set masterGroupTbls,
			Set masterServiceEntityTbls, Set empDetailsTblsForPerStateId,
			Set masterLocationTbls, Set patientDetailsTbls,
			Set empDetailsTblsForRelStateId, Set empDetailsTblsForTempStateId,
			Set kinAddressTbls, Set masterCustomerFinTbls, Set masterStoreTbls) {
		this.masterCountryTbl = masterCountryTbl;
		this.stateDesc = stateDesc;
		this.stateFlag = stateFlag;
		this.donorDetailsTbls = donorDetailsTbls;
		this.masterBankTbls = masterBankTbls;
		this.masterVendorTbls = masterVendorTbls;
		this.permanentAddressTbls = permanentAddressTbls;
		this.temporaryAddressTbls = temporaryAddressTbls;
		this.masterGroupTbls = masterGroupTbls;
		this.masterServiceEntityTbls = masterServiceEntityTbls;
		this.empDetailsTblsForPerStateId = empDetailsTblsForPerStateId;
		this.masterLocationTbls = masterLocationTbls;
		this.patientDetailsTbls = patientDetailsTbls;
		this.empDetailsTblsForRelStateId = empDetailsTblsForRelStateId;
		this.empDetailsTblsForTempStateId = empDetailsTblsForTempStateId;
		this.kinAddressTbls = kinAddressTbls;
		this.masterCustomerFinTbls = masterCustomerFinTbls;
		this.masterStoreTbls = masterStoreTbls;
	}

	// Property accessors

	public Integer getStateId() {
		return this.stateId;
	}

	public void setStateId(Integer stateId) {
		this.stateId = stateId;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getStateDesc() {
		return this.stateDesc;
	}

	public void setStateDesc(String stateDesc) {
		this.stateDesc = stateDesc;
	}

	public String getStateFlag() {
		return this.stateFlag;
	}

	public void setStateFlag(String stateFlag) {
		this.stateFlag = stateFlag;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

	public Set getMasterBankTbls() {
		return this.masterBankTbls;
	}

	public void setMasterBankTbls(Set masterBankTbls) {
		this.masterBankTbls = masterBankTbls;
	}

	public Set getMasterVendorTbls() {
		return this.masterVendorTbls;
	}

	public void setMasterVendorTbls(Set masterVendorTbls) {
		this.masterVendorTbls = masterVendorTbls;
	}

	public Set getPermanentAddressTbls() {
		return this.permanentAddressTbls;
	}

	public void setPermanentAddressTbls(Set permanentAddressTbls) {
		this.permanentAddressTbls = permanentAddressTbls;
	}

	public Set getTemporaryAddressTbls() {
		return this.temporaryAddressTbls;
	}

	public void setTemporaryAddressTbls(Set temporaryAddressTbls) {
		this.temporaryAddressTbls = temporaryAddressTbls;
	}

	public Set getMasterGroupTbls() {
		return this.masterGroupTbls;
	}

	public void setMasterGroupTbls(Set masterGroupTbls) {
		this.masterGroupTbls = masterGroupTbls;
	}

	public Set getMasterServiceEntityTbls() {
		return this.masterServiceEntityTbls;
	}

	public void setMasterServiceEntityTbls(Set masterServiceEntityTbls) {
		this.masterServiceEntityTbls = masterServiceEntityTbls;
	}

	public Set getEmpDetailsTblsForPerStateId() {
		return this.empDetailsTblsForPerStateId;
	}

	public void setEmpDetailsTblsForPerStateId(Set empDetailsTblsForPerStateId) {
		this.empDetailsTblsForPerStateId = empDetailsTblsForPerStateId;
	}

	public Set getMasterLocationTbls() {
		return this.masterLocationTbls;
	}

	public void setMasterLocationTbls(Set masterLocationTbls) {
		this.masterLocationTbls = masterLocationTbls;
	}

	public Set getPatientDetailsTbls() {
		return this.patientDetailsTbls;
	}

	public void setPatientDetailsTbls(Set patientDetailsTbls) {
		this.patientDetailsTbls = patientDetailsTbls;
	}

	public Set getEmpDetailsTblsForRelStateId() {
		return this.empDetailsTblsForRelStateId;
	}

	public void setEmpDetailsTblsForRelStateId(Set empDetailsTblsForRelStateId) {
		this.empDetailsTblsForRelStateId = empDetailsTblsForRelStateId;
	}

	public Set getEmpDetailsTblsForTempStateId() {
		return this.empDetailsTblsForTempStateId;
	}

	public void setEmpDetailsTblsForTempStateId(Set empDetailsTblsForTempStateId) {
		this.empDetailsTblsForTempStateId = empDetailsTblsForTempStateId;
	}

	public Set getKinAddressTbls() {
		return this.kinAddressTbls;
	}

	public void setKinAddressTbls(Set kinAddressTbls) {
		this.kinAddressTbls = kinAddressTbls;
	}

	public Set getMasterCustomerFinTbls() {
		return this.masterCustomerFinTbls;
	}

	public void setMasterCustomerFinTbls(Set masterCustomerFinTbls) {
		this.masterCustomerFinTbls = masterCustomerFinTbls;
	}

	public Set getMasterStoreTbls() {
		return this.masterStoreTbls;
	}

	public void setMasterStoreTbls(Set masterStoreTbls) {
		this.masterStoreTbls = masterStoreTbls;
	}

}