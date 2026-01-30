package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCountryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCountryTbl extends ActionForm implements java.io.Serializable {

	// Fields  

	private Integer countryId;
	private String countryCode;
	private String countryDesc;
	private Byte countryFlag;
	private Set masterLocationTbls = new HashSet(0);
	private Set masterStoreTbls = new HashSet(0);
	private Set masterCustomerFinTbls = new HashSet(0);
	private Set empDetailsTblsForRelCountryId = new HashSet(0);
	private Set empDetailsTblsForPerCountryId = new HashSet(0);
	private Set masterStateTbls = new HashSet(0);
	private Set masterServiceEntityTbls = new HashSet(0);
	private Set masterVendorTbls = new HashSet(0);
	private Set temporaryAddressTbls = new HashSet(0);
	private Set empDetailsTblsForTempCountryId = new HashSet(0);
	private Set kinAddressTbls = new HashSet(0);
	private Set permanentAddressTbls = new HashSet(0);
	private Set patientDetailsTbls = new HashSet(0);
	private Set masterBankTbls = new HashSet(0);
	private Set masterGroupTbls = new HashSet(0);
	private Set donorDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCountryTbl() {
	}

	/** full constructor */
	public MasterCountryTbl(String countryDesc, Byte countryFlag,
			Set masterLocationTbls, Set masterStoreTbls,
			Set masterCustomerFinTbls, Set empDetailsTblsForRelCountryId,
			Set empDetailsTblsForPerCountryId, Set masterStateTbls,
			Set masterServiceEntityTbls, Set masterVendorTbls,
			Set temporaryAddressTbls, Set empDetailsTblsForTempCountryId,
			Set kinAddressTbls, Set permanentAddressTbls,
			Set patientDetailsTbls, Set masterBankTbls, Set masterGroupTbls,
			Set donorDetailsTbls) {
		this.countryDesc = countryDesc;
		this.countryFlag = countryFlag;
		this.masterLocationTbls = masterLocationTbls;
		this.masterStoreTbls = masterStoreTbls;
		this.masterCustomerFinTbls = masterCustomerFinTbls;
		this.empDetailsTblsForRelCountryId = empDetailsTblsForRelCountryId;
		this.empDetailsTblsForPerCountryId = empDetailsTblsForPerCountryId;
		this.masterStateTbls = masterStateTbls;
		this.masterServiceEntityTbls = masterServiceEntityTbls;
		this.masterVendorTbls = masterVendorTbls;
		this.temporaryAddressTbls = temporaryAddressTbls;
		this.empDetailsTblsForTempCountryId = empDetailsTblsForTempCountryId;
		this.kinAddressTbls = kinAddressTbls;
		this.permanentAddressTbls = permanentAddressTbls;
		this.patientDetailsTbls = patientDetailsTbls;
		this.masterBankTbls = masterBankTbls;
		this.masterGroupTbls = masterGroupTbls;
		this.donorDetailsTbls = donorDetailsTbls;
	}

	// Property accessors

	public Integer getCountryId() {
		return this.countryId;
	}

	public void setCountryId(Integer countryId) {
		this.countryId = countryId;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getCountryDesc() {
		return this.countryDesc;
	}

	public void setCountryDesc(String countryDesc) {
		this.countryDesc = countryDesc;
	}

	public Byte getCountryFlag() {
		return this.countryFlag;
	}

	public void setCountryFlag(Byte countryFlag) {
		this.countryFlag = countryFlag;
	}

	public Set getMasterLocationTbls() {
		return this.masterLocationTbls;
	}

	public void setMasterLocationTbls(Set masterLocationTbls) {
		this.masterLocationTbls = masterLocationTbls;
	}

	public Set getMasterStoreTbls() {
		return this.masterStoreTbls;
	}

	public void setMasterStoreTbls(Set masterStoreTbls) {
		this.masterStoreTbls = masterStoreTbls;
	}

	public Set getMasterCustomerFinTbls() {
		return this.masterCustomerFinTbls;
	}

	public void setMasterCustomerFinTbls(Set masterCustomerFinTbls) {
		this.masterCustomerFinTbls = masterCustomerFinTbls;
	}

	public Set getEmpDetailsTblsForRelCountryId() {
		return this.empDetailsTblsForRelCountryId;
	}

	public void setEmpDetailsTblsForRelCountryId(
			Set empDetailsTblsForRelCountryId) {
		this.empDetailsTblsForRelCountryId = empDetailsTblsForRelCountryId;
	}

	public Set getEmpDetailsTblsForPerCountryId() {
		return this.empDetailsTblsForPerCountryId;
	}

	public void setEmpDetailsTblsForPerCountryId(
			Set empDetailsTblsForPerCountryId) {
		this.empDetailsTblsForPerCountryId = empDetailsTblsForPerCountryId;
	}

	public Set getMasterStateTbls() {
		return this.masterStateTbls;
	}

	public void setMasterStateTbls(Set masterStateTbls) {
		this.masterStateTbls = masterStateTbls;
	}

	public Set getMasterServiceEntityTbls() {
		return this.masterServiceEntityTbls;
	}

	public void setMasterServiceEntityTbls(Set masterServiceEntityTbls) {
		this.masterServiceEntityTbls = masterServiceEntityTbls;
	}

	public Set getMasterVendorTbls() {
		return this.masterVendorTbls;
	}

	public void setMasterVendorTbls(Set masterVendorTbls) {
		this.masterVendorTbls = masterVendorTbls;
	}

	public Set getTemporaryAddressTbls() {
		return this.temporaryAddressTbls;
	}

	public void setTemporaryAddressTbls(Set temporaryAddressTbls) {
		this.temporaryAddressTbls = temporaryAddressTbls;
	}

	public Set getEmpDetailsTblsForTempCountryId() {
		return this.empDetailsTblsForTempCountryId;
	}

	public void setEmpDetailsTblsForTempCountryId(
			Set empDetailsTblsForTempCountryId) {
		this.empDetailsTblsForTempCountryId = empDetailsTblsForTempCountryId;
	}

	public Set getKinAddressTbls() {
		return this.kinAddressTbls;
	}

	public void setKinAddressTbls(Set kinAddressTbls) {
		this.kinAddressTbls = kinAddressTbls;
	}

	public Set getPermanentAddressTbls() {
		return this.permanentAddressTbls;
	}

	public void setPermanentAddressTbls(Set permanentAddressTbls) {
		this.permanentAddressTbls = permanentAddressTbls;
	}

	public Set getPatientDetailsTbls() {
		return this.patientDetailsTbls;
	}

	public void setPatientDetailsTbls(Set patientDetailsTbls) {
		this.patientDetailsTbls = patientDetailsTbls;
	}

	public Set getMasterBankTbls() {
		return this.masterBankTbls;
	}

	public void setMasterBankTbls(Set masterBankTbls) {
		this.masterBankTbls = masterBankTbls;
	}

	public Set getMasterGroupTbls() {
		return this.masterGroupTbls;
	}

	public void setMasterGroupTbls(Set masterGroupTbls) {
		this.masterGroupTbls = masterGroupTbls;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

}