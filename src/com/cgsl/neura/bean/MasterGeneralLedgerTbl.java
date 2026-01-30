package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterGeneralLedgerTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterGeneralLedgerTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer glId;
	private MasterLanguageTbl masterLanguageTbl;
	private String glCode;
	private String glDesc;
	private boolean glBlocked;
	private Set masterControlAreaTbls = new HashSet(0);
	private Set masterGeneralledgerSeAssignmentTbls = new HashSet(0);
	private Set masterAccountGroupAssignmentTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterGeneralLedgerTbl() {
	}

	/** minimal constructor */
	public MasterGeneralLedgerTbl(String glCode) {
		this.glCode = glCode;
	}

	/** full constructor */
	public MasterGeneralLedgerTbl(MasterLanguageTbl masterLanguageTbl,
			String glCode, String glDesc, boolean glBlocked,
			Set masterControlAreaTbls, Set masterGeneralledgerSeAssignmentTbls,
			Set masterAccountGroupAssignmentTbls) {
		this.masterLanguageTbl = masterLanguageTbl;
		this.glCode = glCode;
		this.glDesc = glDesc;
		this.glBlocked = glBlocked;
		this.masterControlAreaTbls = masterControlAreaTbls;
		this.masterGeneralledgerSeAssignmentTbls = masterGeneralledgerSeAssignmentTbls;
		this.masterAccountGroupAssignmentTbls = masterAccountGroupAssignmentTbls;
	}

	// Property accessors

	public Integer getGlId() {
		return this.glId;
	}

	public void setGlId(Integer glId) {
		this.glId = glId;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
	}

	public String getGlCode() {
		return this.glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public String getGlDesc() {
		return this.glDesc;
	}

	public void setGlDesc(String glDesc) {
		this.glDesc = glDesc;
	}

	public boolean isGlBlocked() {
		return this.glBlocked;
	}

	public void setGlBlocked(boolean glBlocked) {
		this.glBlocked = glBlocked;
	}

	public Set getMasterControlAreaTbls() {
		return this.masterControlAreaTbls;
	}

	public void setMasterControlAreaTbls(Set masterControlAreaTbls) {
		this.masterControlAreaTbls = masterControlAreaTbls;
	}

	public Set getMasterGeneralledgerSeAssignmentTbls() {
		return this.masterGeneralledgerSeAssignmentTbls;
	}

	public void setMasterGeneralledgerSeAssignmentTbls(
			Set masterGeneralledgerSeAssignmentTbls) {
		this.masterGeneralledgerSeAssignmentTbls = masterGeneralledgerSeAssignmentTbls;
	}

	public Set getMasterAccountGroupAssignmentTbls() {
		return this.masterAccountGroupAssignmentTbls;
	}

	public void setMasterAccountGroupAssignmentTbls(
			Set masterAccountGroupAssignmentTbls) {
		this.masterAccountGroupAssignmentTbls = masterAccountGroupAssignmentTbls;
	}

}