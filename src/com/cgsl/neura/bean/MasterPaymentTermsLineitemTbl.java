package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterPaymentTermsLineitemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPaymentTermsLineitemTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer termsLineitemId;
	private MasterPaymentTermsHeaderTbl masterPaymentTermsHeaderTbl;
	private String paymentTermsDesc;
	private Double paymentDiscountPercentage;
	private Integer paymentDays;

	// Constructors

	/** default constructor */
	public MasterPaymentTermsLineitemTbl() {
	}

	/** minimal constructor */
	public MasterPaymentTermsLineitemTbl(
			MasterPaymentTermsHeaderTbl masterPaymentTermsHeaderTbl) {
		this.masterPaymentTermsHeaderTbl = masterPaymentTermsHeaderTbl;
	}

	/** full constructor */
	public MasterPaymentTermsLineitemTbl(
			MasterPaymentTermsHeaderTbl masterPaymentTermsHeaderTbl,
			String paymentTermsDesc, Double paymentDiscountPercentage,
			Integer paymentDays) {
		this.masterPaymentTermsHeaderTbl = masterPaymentTermsHeaderTbl;
		this.paymentTermsDesc = paymentTermsDesc;
		this.paymentDiscountPercentage = paymentDiscountPercentage;
		this.paymentDays = paymentDays;
	}

	// Property accessors

	public Integer getTermsLineitemId() {
		return this.termsLineitemId;
	}

	public void setTermsLineitemId(Integer termsLineitemId) {
		this.termsLineitemId = termsLineitemId;
	}

	public MasterPaymentTermsHeaderTbl getMasterPaymentTermsHeaderTbl() {
		return this.masterPaymentTermsHeaderTbl;
	}

	public void setMasterPaymentTermsHeaderTbl(
			MasterPaymentTermsHeaderTbl masterPaymentTermsHeaderTbl) {
		this.masterPaymentTermsHeaderTbl = masterPaymentTermsHeaderTbl;
	}

	public String getPaymentTermsDesc() {
		return this.paymentTermsDesc;
	}

	public void setPaymentTermsDesc(String paymentTermsDesc) {
		this.paymentTermsDesc = paymentTermsDesc;
	}

	public Double getPaymentDiscountPercentage() {
		return this.paymentDiscountPercentage;
	}

	public void setPaymentDiscountPercentage(Double paymentDiscountPercentage) {
		this.paymentDiscountPercentage = paymentDiscountPercentage;
	}

	public Integer getPaymentDays() {
		return this.paymentDays;
	}

	public void setPaymentDays(Integer paymentDays) {
		this.paymentDays = paymentDays;
	}

}