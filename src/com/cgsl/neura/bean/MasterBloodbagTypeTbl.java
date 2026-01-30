package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;
/**
 * MasterBloodBagTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBloodbagTypeTbl extends ActionForm {

	// Fields

	private Long bagTypeId;
	private String bagTypeCode;
	private String bagTypeDesc;
	private Set donationDetailsTbls = new HashSet(0);

	// Property accessors

	public Long getBagTypeId() {
		return this.bagTypeId;
	}

	public void setBagTypeId(Long bagTypeId) {
		this.bagTypeId = bagTypeId;
	}

	public String getBagTypeCode() {
		return this.bagTypeCode;
	}

	public void setBagTypeCode(String bagTypeCode) {
		this.bagTypeCode = bagTypeCode;
	}

	public String getBagTypeDesc() {
		return this.bagTypeDesc;
	}

	public void setBagTypeDesc(String bagTypeDesc) {
		this.bagTypeDesc = bagTypeDesc;
	}

	public Set getDonationDetailsTbls() {
		return this.donationDetailsTbls;
	}

	public void setDonationDetailsTbls(Set donationDetailsTbls) {
		this.donationDetailsTbls = donationDetailsTbls;
	}

}