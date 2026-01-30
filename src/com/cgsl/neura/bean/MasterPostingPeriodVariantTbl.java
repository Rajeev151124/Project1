package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPostingPeriodVariantTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPostingPeriodVariantTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer postingPeriodVariantId;
	private String postingPeriodVariantCode;
	private String postingPeriodVariantCodeDesc;
	private Set openClosePostingPeriodsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterPostingPeriodVariantTbl() {
	}

	/** minimal constructor */
	public MasterPostingPeriodVariantTbl(String postingPeriodVariantCode) {
		this.postingPeriodVariantCode = postingPeriodVariantCode;
	}

	/** full constructor */
	public MasterPostingPeriodVariantTbl(String postingPeriodVariantCode,
			String postingPeriodVariantCodeDesc,
			Set openClosePostingPeriodsTbls) {
		this.postingPeriodVariantCode = postingPeriodVariantCode;
		this.postingPeriodVariantCodeDesc = postingPeriodVariantCodeDesc;
		this.openClosePostingPeriodsTbls = openClosePostingPeriodsTbls;
	}

	// Property accessors

	public Integer getPostingPeriodVariantId() {
		return this.postingPeriodVariantId;
	}

	public void setPostingPeriodVariantId(Integer postingPeriodVariantId) {
		this.postingPeriodVariantId = postingPeriodVariantId;
	}

	public String getPostingPeriodVariantCode() {
		return this.postingPeriodVariantCode;
	}

	public void setPostingPeriodVariantCode(String postingPeriodVariantCode) {
		this.postingPeriodVariantCode = postingPeriodVariantCode;
	}

	public String getPostingPeriodVariantCodeDesc() {
		return this.postingPeriodVariantCodeDesc;
	}

	public void setPostingPeriodVariantCodeDesc(
			String postingPeriodVariantCodeDesc) {
		this.postingPeriodVariantCodeDesc = postingPeriodVariantCodeDesc;
	}

	public Set getOpenClosePostingPeriodsTbls() {
		return this.openClosePostingPeriodsTbls;
	}

	public void setOpenClosePostingPeriodsTbls(Set openClosePostingPeriodsTbls) {
		this.openClosePostingPeriodsTbls = openClosePostingPeriodsTbls;
	}

}