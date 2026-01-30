package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterTitleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTitleTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer titleId;
	private String titleDesc;
	private String titleCode;
	private Byte isForStore;
	private Set empDetailsTbls = new HashSet(0);
	private Set masterStoreTbls = new HashSet(0);
	private Set donorDetailsTbls = new HashSet(0);
	private Set patientDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterTitleTbl() {
	}

	/** minimal constructor */
	public MasterTitleTbl(Byte isForStore) {
		this.isForStore = isForStore;
	}

	/** full constructor */
	public MasterTitleTbl(String titleDesc, Byte isForStore,
			Set empDetailsTbls, Set masterStoreTbls, Set donorDetailsTbls,
			Set patientDetailsTbls) {
		this.titleDesc = titleDesc;
		this.isForStore = isForStore;
		this.empDetailsTbls = empDetailsTbls;
		this.masterStoreTbls = masterStoreTbls;
		this.donorDetailsTbls = donorDetailsTbls;
		this.patientDetailsTbls = patientDetailsTbls;
	}

	// Property accessors

	public Integer getTitleId() {
		return this.titleId;
	}

	public void setTitleId(Integer titleId) {
		this.titleId = titleId;
	}

	public String getTitleDesc() {
		return this.titleDesc;
	}

	public void setTitleDesc(String titleDesc) {
		this.titleDesc = titleDesc;
	}

	public Byte getIsForStore() {
		return this.isForStore;
	}

	public void setIsForStore(Byte isForStore) {
		this.isForStore = isForStore;
	}

	public Set getEmpDetailsTbls() {
		return this.empDetailsTbls;
	}

	public void setEmpDetailsTbls(Set empDetailsTbls) {
		this.empDetailsTbls = empDetailsTbls;
	}

	public Set getMasterStoreTbls() {
		return this.masterStoreTbls;
	}

	public void setMasterStoreTbls(Set masterStoreTbls) {
		this.masterStoreTbls = masterStoreTbls;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

	public Set getPatientDetailsTbls() {
		return this.patientDetailsTbls;
	}

	public void setPatientDetailsTbls(Set patientDetailsTbls) {
		this.patientDetailsTbls = patientDetailsTbls;
	}

	public String getTitleCode() {
		return titleCode;
	}

	public void setTitleCode(String titleCode) {
		this.titleCode = titleCode;
	}

}