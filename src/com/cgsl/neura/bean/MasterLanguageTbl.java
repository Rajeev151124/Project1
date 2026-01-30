package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterLanguageTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterLanguageTbl extends ActionForm implements java.io.Serializable {

	// Fields  

	private Integer languageId;
	private String languageCode;
	private String languageDesc;
	private Byte languageFlag;
	private Set empDetailsTbls = new HashSet(0);
	private Set masterServiceEntityTbls = new HashSet(0);
	private Set masterStoreTbls = new HashSet(0);
	private Set postingPeriodTbls = new HashSet(0);
	private Set patientDetailsTbls = new HashSet(0);
	private Set masterLocationTbls = new HashSet(0);
	private Set chartOfAccountsTbls = new HashSet(0);
	private Set donorDetailsTbls = new HashSet(0);
	private Set masterGroupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterLanguageTbl() {
	}

	/** full constructor */
	public MasterLanguageTbl(String languageDesc, Byte languageFlag,
			Set empDetailsTbls, Set masterServiceEntityTbls,
			Set masterStoreTbls, Set postingPeriodTbls, Set patientDetailsTbls,
			Set masterLocationTbls, Set chartOfAccountsTbls,
			Set donorDetailsTbls, Set masterGroupTbls) {
		this.languageDesc = languageDesc;
		this.languageFlag = languageFlag;
		this.empDetailsTbls = empDetailsTbls;
		this.masterServiceEntityTbls = masterServiceEntityTbls;
		this.masterStoreTbls = masterStoreTbls;
		this.postingPeriodTbls = postingPeriodTbls;
		this.patientDetailsTbls = patientDetailsTbls;
		this.masterLocationTbls = masterLocationTbls;
		this.chartOfAccountsTbls = chartOfAccountsTbls;
		this.donorDetailsTbls = donorDetailsTbls;
		this.masterGroupTbls = masterGroupTbls;
	}

	// Property accessors

	public Integer getLanguageId() {
		return this.languageId;
	}

	public void setLanguageId(Integer languageId) {
		this.languageId = languageId;
	}

	public String getLanguageCode() {
		return languageCode;
	}

	public void setLanguageCode(String languageCode) {
		this.languageCode = languageCode;
	}

	public String getLanguageDesc() {
		return this.languageDesc;
	}

	public void setLanguageDesc(String languageDesc) {
		this.languageDesc = languageDesc;
	}

	public Byte getLanguageFlag() {
		return this.languageFlag;
	}

	public void setLanguageFlag(Byte languageFlag) {
		this.languageFlag = languageFlag;
	}

	public Set getEmpDetailsTbls() {
		return this.empDetailsTbls;
	}

	public void setEmpDetailsTbls(Set empDetailsTbls) {
		this.empDetailsTbls = empDetailsTbls;
	}

	public Set getMasterServiceEntityTbls() {
		return this.masterServiceEntityTbls;
	}

	public void setMasterServiceEntityTbls(Set masterServiceEntityTbls) {
		this.masterServiceEntityTbls = masterServiceEntityTbls;
	}

	public Set getMasterStoreTbls() {
		return this.masterStoreTbls;
	}

	public void setMasterStoreTbls(Set masterStoreTbls) {
		this.masterStoreTbls = masterStoreTbls;
	}

	public Set getPostingPeriodTbls() {
		return this.postingPeriodTbls;
	}

	public void setPostingPeriodTbls(Set postingPeriodTbls) {
		this.postingPeriodTbls = postingPeriodTbls;
	}

	public Set getPatientDetailsTbls() {
		return this.patientDetailsTbls;
	}

	public void setPatientDetailsTbls(Set patientDetailsTbls) {
		this.patientDetailsTbls = patientDetailsTbls;
	}

	public Set getMasterLocationTbls() {
		return this.masterLocationTbls;
	}

	public void setMasterLocationTbls(Set masterLocationTbls) {
		this.masterLocationTbls = masterLocationTbls;
	}

	public Set getChartOfAccountsTbls() {
		return this.chartOfAccountsTbls;
	}

	public void setChartOfAccountsTbls(Set chartOfAccountsTbls) {
		this.chartOfAccountsTbls = chartOfAccountsTbls;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

	public Set getMasterGroupTbls() {
		return this.masterGroupTbls;
	}

	public void setMasterGroupTbls(Set masterGroupTbls) {
		this.masterGroupTbls = masterGroupTbls;
	}

}