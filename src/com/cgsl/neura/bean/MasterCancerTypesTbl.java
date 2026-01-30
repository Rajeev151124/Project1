package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * MasterCancerTypesTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterCancerTypesTbl implements java.io.Serializable {

	// Fields

	private Long snoCanId;
	private String codeDesc;
	private String displayDesc;
	private Short activeFlag;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date updatedDate;
	private Set cancerDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCancerTypesTbl() {
	}

	/** minimal constructor */
	public MasterCancerTypesTbl(Long snoCanId) {
		this.snoCanId = snoCanId;
	}

	/** full constructor */
	public MasterCancerTypesTbl(Long snoCanId, String codeDesc,
			String displayDesc, Short activeFlag, String generatedBy,
			Date generatedDate, String updatedBy, Date updatedDate,
			Set cancerDetailsTbls) {
		this.snoCanId = snoCanId;
		this.codeDesc = codeDesc;
		this.displayDesc = displayDesc;
		this.activeFlag = activeFlag;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.updatedBy = updatedBy;
		this.updatedDate = updatedDate;
		this.cancerDetailsTbls = cancerDetailsTbls;
	}

	// Property accessors

	public Long getSnoCanId() {
		return this.snoCanId;
	}

	public void setSnoCanId(Long snoCanId) {
		this.snoCanId = snoCanId;
	}

	public String getCodeDesc() {
		return this.codeDesc;
	}

	public void setCodeDesc(String codeDesc) {
		this.codeDesc = codeDesc;
	}

	public String getDisplayDesc() {
		return this.displayDesc;
	}

	public void setDisplayDesc(String displayDesc) {
		this.displayDesc = displayDesc;
	}

	public Short getActiveFlag() {
		return this.activeFlag;
	}

	public void setActiveFlag(Short activeFlag) {
		this.activeFlag = activeFlag;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Set getCancerDetailsTbls() {
		return this.cancerDetailsTbls;
	}

	public void setCancerDetailsTbls(Set cancerDetailsTbls) {
		this.cancerDetailsTbls = cancerDetailsTbls;
	}

}