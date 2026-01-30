package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterAccountTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAccountTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer accountTypeId;
	private String accountTypeCode;
	private String accountTypeDesc;
	private Set openClosePostingPeriodsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAccountTypeTbl() {
	}

	/** full constructor */
	public MasterAccountTypeTbl(String accountTypeCode, String accountTypeDesc,
			Set openClosePostingPeriodsTbls) {
		this.accountTypeCode = accountTypeCode;
		this.accountTypeDesc = accountTypeDesc;
		this.openClosePostingPeriodsTbls = openClosePostingPeriodsTbls;
	}

	// Property accessors

	public Integer getAccountTypeId() {
		return this.accountTypeId;
	}

	public void setAccountTypeId(Integer accountTypeId) {
		this.accountTypeId = accountTypeId;
	}

	public String getAccountTypeCode() {
		return this.accountTypeCode;
	}

	public void setAccountTypeCode(String accountTypeCode) {
		this.accountTypeCode = accountTypeCode;
	}

	public String getAccountTypeDesc() {
		return this.accountTypeDesc;
	}

	public void setAccountTypeDesc(String accountTypeDesc) {
		this.accountTypeDesc = accountTypeDesc;
	}

	public Set getOpenClosePostingPeriodsTbls() {
		return this.openClosePostingPeriodsTbls;
	}

	public void setOpenClosePostingPeriodsTbls(Set openClosePostingPeriodsTbls) {
		this.openClosePostingPeriodsTbls = openClosePostingPeriodsTbls;
	}

}