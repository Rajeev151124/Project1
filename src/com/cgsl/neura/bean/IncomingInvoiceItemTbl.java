package com.cgsl.neura.bean;

/**
 * IncomingInvoiceItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IncomingInvoiceItemTbl implements java.io.Serializable {

	// Fields
	IncomingInvoiceHeaderTbl incomingInvoiceHeaderTbl;
	private String documentId;
	private Integer lineItemNo;
	private Integer quantity;
	private Double amount;
	private boolean creditNoteStatus;
	public String materialDocID="";

	// Constructors

	public String getMaterialDocID() {
		return materialDocID;
	}



	public void setMaterialDocID(String materialDocID) {
		this.materialDocID = materialDocID;
	}



	/** default constructor */
	public IncomingInvoiceItemTbl() {
	}

	

	/** full constructor */
	public IncomingInvoiceItemTbl(
			Integer quantity, Double amount, boolean creditNoteStatus) {
		this.quantity = quantity;
		this.amount = amount;
		this.creditNoteStatus = creditNoteStatus;
	}

	// Property accessors

	
	

	public IncomingInvoiceHeaderTbl getIncomingInvoiceHeaderTbl() {
		return incomingInvoiceHeaderTbl;
	}

	public void setIncomingInvoiceHeaderTbl(
			IncomingInvoiceHeaderTbl incomingInvoiceHeaderTbl) {
		this.incomingInvoiceHeaderTbl = incomingInvoiceHeaderTbl;
	}

	public String getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public Integer getLineItemNo() {
		return this.lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}
	
	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public boolean isCreditNoteStatus() {
		return creditNoteStatus;
	}

	public void setCreditNoteStatus(boolean creditNoteStatus) {
		this.creditNoteStatus = creditNoteStatus;
	}
}