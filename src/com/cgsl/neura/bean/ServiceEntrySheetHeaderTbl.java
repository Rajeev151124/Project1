package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * ServiceEntrySheetHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class ServiceEntrySheetHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String entrySheetNo;
	private PurchaseOrderTbl purchaseOrderTbl;
	private Byte approval;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public ServiceEntrySheetHeaderTbl() {
	}

	/** full constructor */
	public ServiceEntrySheetHeaderTbl(PurchaseOrderTbl purchaseOrderTbl,
			Byte approval, String generatedBy, Date generatedDate,
			Date generatedTime) {
		this.purchaseOrderTbl = purchaseOrderTbl;
		this.approval = approval;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public String getEntrySheetNo() {
		return this.entrySheetNo;
	}

	public void setEntrySheetNo(String entrySheetNo) {
		this.entrySheetNo = entrySheetNo;
	}

	public PurchaseOrderTbl getPurchaseOrderTbl() {
		return this.purchaseOrderTbl;
	}

	public void setPurchaseOrderTbl(PurchaseOrderTbl purchaseOrderTbl) {
		this.purchaseOrderTbl = purchaseOrderTbl;
	}

	public Byte getApproval() {
		return this.approval;
	}

	public void setApproval(Byte approval) {
		this.approval = approval;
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