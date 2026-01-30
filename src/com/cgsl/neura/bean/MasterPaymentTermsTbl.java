package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterPaymentTermsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPaymentTermsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer paymentTermsId;
	private String paymentTermsCode;
	private Integer lineItemNo;
	private String paymentTermsDesc;
	private Integer paymentDayes;
	private Double paymentPercentage;

	// Constructors

	/** default constructor */
	public MasterPaymentTermsTbl() {
	}

	/** minimal constructor */
	public MasterPaymentTermsTbl(String paymentTermsCode, Integer lineItemNo) {
		this.paymentTermsCode = paymentTermsCode;
		this.lineItemNo = lineItemNo;
	}

	/** full constructor */
	public MasterPaymentTermsTbl(String paymentTermsCode, Integer lineItemNo,
			String paymentTermsDesc, Integer paymentDayes,
			Double paymentPercentage) {
		this.paymentTermsCode = paymentTermsCode;
		this.lineItemNo = lineItemNo;
		this.paymentTermsDesc = paymentTermsDesc;
		this.paymentDayes = paymentDayes;
		this.paymentPercentage = paymentPercentage;
	}

	// Property accessors

	public Integer getPaymentTermsId() {
		return this.paymentTermsId;
	}

	public void setPaymentTermsId(Integer paymentTermsId) {
		this.paymentTermsId = paymentTermsId;
	}

	public String getPaymentTermsCode() {
		return this.paymentTermsCode;
	}

	public void setPaymentTermsCode(String paymentTermsCode) {
		this.paymentTermsCode = paymentTermsCode;
	}

	public Integer getLineItemNo() {
		return this.lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public String getPaymentTermsDesc() {
		return this.paymentTermsDesc;
	}

	public void setPaymentTermsDesc(String paymentTermsDesc) {
		this.paymentTermsDesc = paymentTermsDesc;
	}

	public Integer getPaymentDayes() {
		return this.paymentDayes;
	}

	public void setPaymentDayes(Integer paymentDayes) {
		this.paymentDayes = paymentDayes;
	}

	public Double getPaymentPercentage() {
		return this.paymentPercentage;
	}

	public void setPaymentPercentage(Double paymentPercentage) {
		this.paymentPercentage = paymentPercentage;
	}

}