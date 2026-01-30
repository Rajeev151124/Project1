package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * RfqQuotationConditionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */


public class RfqQuotationConditionTbl   extends ActionForm implements java.io.Serializable {
	// Fields

	private Integer rfqCondId;
	private MasterUomTbl masterUomTblByUomId1;
	private MasterUomTbl masterUomTblByUomId;
	private RequestForQuotationTbl requestForQuotationTbl;
	private Integer lineItemNo;
	private Integer quantity;
	private Double amount;
	private String unit;
	private String per;
	private Date validFromDate;
	private Date validToDate;
	private boolean isUpdate;
	private String generatedBy;
	// Constructors

	/** default constructor */
	public RfqQuotationConditionTbl() {
	}

	/** full constructor */
	public RfqQuotationConditionTbl(MasterUomTbl masterUomTblByUomId1,
			MasterUomTbl masterUomTblByUomId,
			RequestForQuotationTbl requestForQuotationTbl, Integer lineItemNo,
			Integer quantity, Double amount, String unit, String per,
			Date validFromDate, Date validToDate) {
		this.masterUomTblByUomId1 = masterUomTblByUomId1;
		this.masterUomTblByUomId = masterUomTblByUomId;
		this.requestForQuotationTbl = requestForQuotationTbl;
		this.lineItemNo = lineItemNo;
		this.quantity = quantity;
		this.amount = amount;
		this.unit = unit;
		this.per = per;
		this.validFromDate = validFromDate;
		this.validToDate = validToDate;
		
	}

	// Property accessors

	public Integer getRfqCondId() {
		return this.rfqCondId;
	}

	public void setRfqCondId(Integer rfqCondId) {
		this.rfqCondId = rfqCondId;
	}

	public MasterUomTbl getMasterUomTblByUomId1() {
		return this.masterUomTblByUomId1;
	}

	public void setMasterUomTblByUomId1(MasterUomTbl masterUomTblByUomId1) {
		this.masterUomTblByUomId1 = masterUomTblByUomId1;
	}

	public MasterUomTbl getMasterUomTblByUomId() {
		return this.masterUomTblByUomId;
	}

	public void setMasterUomTblByUomId(MasterUomTbl masterUomTblByUomId) {
		this.masterUomTblByUomId = masterUomTblByUomId;
	}

	public RequestForQuotationTbl getRequestForQuotationTbl() {
		return this.requestForQuotationTbl;
	}

	public void setRequestForQuotationTbl(
			RequestForQuotationTbl requestForQuotationTbl) {
		this.requestForQuotationTbl = requestForQuotationTbl;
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

	public String getUnit() {
		return this.unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getPer() {
		return this.per;
	}

	public void setPer(String per) {
		this.per = per;
	}

	public Date getValidFromDate() {
		return this.validFromDate;
	}

	public void setValidFromDate(Date validFromDate) {
		this.validFromDate = validFromDate;
	}

	public Date getValidToDate() {
		return this.validToDate;
	}

	public void setValidToDate(Date validToDate) {
		this.validToDate = validToDate;
	}

	public boolean getIsUpdate() {
		return isUpdate;
	}

	public void setIsUpdate(boolean isUpdate) {
		this.isUpdate = isUpdate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
}