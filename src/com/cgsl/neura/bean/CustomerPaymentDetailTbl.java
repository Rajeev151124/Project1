package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;
/**
 * CustomerPaymentDetailTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CustomerPaymentDetailTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private Integer customerPaymentDetailId;
	//private String customerPaymentId;
	private CustomerPaymentHeaderTbl customerPaymentHeaderTbl;
	private String documentId;
	private Double amount;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public CustomerPaymentDetailTbl() {
	}

	/** minimal constructor */
	public CustomerPaymentDetailTbl(
			CustomerPaymentHeaderTbl customerPaymentHeaderTbl,
			Date generatedTime) {
		this.customerPaymentHeaderTbl = customerPaymentHeaderTbl;
		this.generatedTime = generatedTime;
	}

	/** full constructor */
	public CustomerPaymentDetailTbl(
			CustomerPaymentHeaderTbl customerPaymentHeaderTbl,
			String documentId, Double amount, String generatedBy,
			Date generatedDate, Date generatedTime) {
		this.customerPaymentHeaderTbl = customerPaymentHeaderTbl;
		this.documentId = documentId;
		this.amount = amount;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	/*public String getCustomerPaymentId() {
		return this.customerPaymentId;
	}

	public void setCustomerPaymentId(String customerPaymentId) {
		this.customerPaymentId = customerPaymentId;
	}*/
	
	public Integer getCustomerPaymentDetailId() {
		return customerPaymentDetailId;
	}

	public void setCustomerPaymentDetailId(Integer customerPaymentDetailId) {
		this.customerPaymentDetailId = customerPaymentDetailId;
	}

	public CustomerPaymentHeaderTbl getCustomerPaymentHeaderTbl() {
		return this.customerPaymentHeaderTbl;
	}

	public void setCustomerPaymentHeaderTbl(
			CustomerPaymentHeaderTbl customerPaymentHeaderTbl) {
		this.customerPaymentHeaderTbl = customerPaymentHeaderTbl;
	}

	public String getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}