package com.cgsl.neura.bean;

import java.util.Date;

/**
 * InvoicePaymentDetailTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class InvoicePaymentDetailTbl implements java.io.Serializable {

	// Fields

	private InvoicePaymentHeaderTbl invoicePaymentHeaderTbl;
	private IncomingInvoiceHeaderTbl incomingInvoiceHeaderTbl;
	private Double amount;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public InvoicePaymentDetailTbl() {
	}

	

	/** full constructor */
	public InvoicePaymentDetailTbl( Double amount,
			String generatedBy, Date generatedDate, Date generatedTime) {
		
		this.amount = amount;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public InvoicePaymentHeaderTbl getInvoicePaymentHeaderTbl() {
		return this.invoicePaymentHeaderTbl;
	}

	public void setInvoicePaymentHeaderTbl(
			InvoicePaymentHeaderTbl invoicePaymentHeaderTbl) {
		this.invoicePaymentHeaderTbl = invoicePaymentHeaderTbl;
	}

	public IncomingInvoiceHeaderTbl getIncomingInvoiceHeaderTbl() {
		return this.incomingInvoiceHeaderTbl;
	}

	public void setIncomingInvoiceHeaderTbl(
			IncomingInvoiceHeaderTbl incomingInvoiceHeaderTbl) {
		this.incomingInvoiceHeaderTbl = incomingInvoiceHeaderTbl;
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