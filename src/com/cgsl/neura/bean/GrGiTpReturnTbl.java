package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * GrGiTpReturnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class GrGiTpReturnTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String grGiTpReturnId;
	private MasterMovementTypeTbl masterMovementTypeTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterStoreTbl masterStoreTbl;
	private String grnId;
	private String poId;
	private String reasonForReturn;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private MasterCostCenterTbl masterCostCenterTbl;
	private Double amount;
	private Double returnQty;
	


	/** default constructor */
	public GrGiTpReturnTbl() {
	}


	// Property accessors
	
	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}


	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}


	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getGrGiTpReturnId() {
		return this.grGiTpReturnId;
	}

	public void setGrGiTpReturnId(String grGiTpReturnId) {
		this.grGiTpReturnId = grGiTpReturnId;
	}

	public MasterMovementTypeTbl getMasterMovementTypeTbl() {
		return this.masterMovementTypeTbl;
	}

	public void setMasterMovementTypeTbl(
			MasterMovementTypeTbl masterMovementTypeTbl) {
		this.masterMovementTypeTbl = masterMovementTypeTbl;
	}

	public String getReasonForReturn() {
		return this.reasonForReturn;
	}

	public void setReasonForReturn(String reasonForReturn) {
		this.reasonForReturn = reasonForReturn;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getGrnId() {
		return grnId;
	}

	public void setGrnId(String grnId) {
		this.grnId = grnId;
	}

	public String getPoId() {
		return poId;
	}

	public void setPoId(String poId) {
		this.poId = poId;
	}


	public Double getReturnQty() {
		return returnQty;
	}


	public void setReturnQty(Double returnQty) {
		this.returnQty = returnQty;
	}


	public MasterVendorTbl getMasterVendorTbl() {
		return masterVendorTbl;
	}


	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}


	public MasterStoreTbl getMasterStoreTbl() {
		return masterStoreTbl;
	}


	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}
	
	
}