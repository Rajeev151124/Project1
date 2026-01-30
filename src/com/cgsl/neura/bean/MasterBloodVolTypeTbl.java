package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;

/**
 * MasterBloodVolTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBloodVolTypeTbl extends ActionForm {

	// Fields

	private Long volTypeId;
	private String volTypeCode;
	private String volTypeDesc;
	private Set donationDetailsTbls = new HashSet(0);

	// Property accessors

	public Long getVolTypeId() {
		return this.volTypeId;
	}

	public void setVolTypeId(Long volTypeId) {
		this.volTypeId = volTypeId;
	}

	public String getVolTypeCode() {
		return this.volTypeCode;
	}

	public void setVolTypeCode(String volTypeCode) {
		this.volTypeCode = volTypeCode;
	}

	public String getVolTypeDesc() {
		return this.volTypeDesc;
	}

	public void setVolTypeDesc(String volTypeDesc) {
		this.volTypeDesc = volTypeDesc;
	}

	public Set getDonationDetailsTbls() {
		return this.donationDetailsTbls;
	}

	public void setDonationDetailsTbls(Set donationDetailsTbls) {
		this.donationDetailsTbls = donationDetailsTbls;
	}

}