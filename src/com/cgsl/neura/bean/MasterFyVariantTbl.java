package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterFyVariantTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterFyVariantTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer fyVariantId;
	private String fyVariantCode;
	private String fyVariantDesc;
	private Integer noOfPostingPeriods;
	private Integer noOfSpecialPeriods;
	private Set masterControlAreaTbls = new HashSet(0);
	private Set masterCompanyFyAssgnmtTbls = new HashSet(0);
	private Set postingPeriodTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterFyVariantTbl() {
	}

	/** full constructor */
	public MasterFyVariantTbl(String fyVariantCode, String fyVariantDesc,
			Integer noOfPostingPeriods, Integer noOfSpecialPeriods,
			Set masterControlAreaTbls, Set masterCompanyFyAssgnmtTbls,
			Set postingPeriodTbls) {
		this.fyVariantCode = fyVariantCode;
		this.fyVariantDesc = fyVariantDesc;
		this.noOfPostingPeriods = noOfPostingPeriods;
		this.noOfSpecialPeriods = noOfSpecialPeriods;
		this.masterControlAreaTbls = masterControlAreaTbls;
		this.masterCompanyFyAssgnmtTbls = masterCompanyFyAssgnmtTbls;
		this.postingPeriodTbls = postingPeriodTbls;
	}

	// Property accessors

	public Integer getFyVariantId() {
		return this.fyVariantId;
	}

	public void setFyVariantId(Integer fyVariantId) {
		this.fyVariantId = fyVariantId;
	}

	public String getFyVariantCode() {
		return this.fyVariantCode;
	}

	public void setFyVariantCode(String fyVariantCode) {
		this.fyVariantCode = fyVariantCode;
	}

	public String getFyVariantDesc() {
		return this.fyVariantDesc;
	}

	public void setFyVariantDesc(String fyVariantDesc) {
		this.fyVariantDesc = fyVariantDesc;
	}

	public Integer getNoOfPostingPeriods() {
		return this.noOfPostingPeriods;
	}

	public void setNoOfPostingPeriods(Integer noOfPostingPeriods) {
		this.noOfPostingPeriods = noOfPostingPeriods;
	}

	public Integer getNoOfSpecialPeriods() {
		return this.noOfSpecialPeriods;
	}

	public void setNoOfSpecialPeriods(Integer noOfSpecialPeriods) {
		this.noOfSpecialPeriods = noOfSpecialPeriods;
	}

	public Set getMasterControlAreaTbls() {
		return this.masterControlAreaTbls;
	}

	public void setMasterControlAreaTbls(Set masterControlAreaTbls) {
		this.masterControlAreaTbls = masterControlAreaTbls;
	}

	public Set getMasterCompanyFyAssgnmtTbls() {
		return this.masterCompanyFyAssgnmtTbls;
	}

	public void setMasterCompanyFyAssgnmtTbls(Set masterCompanyFyAssgnmtTbls) {
		this.masterCompanyFyAssgnmtTbls = masterCompanyFyAssgnmtTbls;
	}

	public Set getPostingPeriodTbls() {
		return this.postingPeriodTbls;
	}

	public void setPostingPeriodTbls(Set postingPeriodTbls) {
		this.postingPeriodTbls = postingPeriodTbls;
	}

}