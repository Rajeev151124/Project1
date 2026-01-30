package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterPayerRtDtlsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPayerRtDtlsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer payerRtDtlsId;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private MasterPayerRtStrucTbl masterPayerRtStrucTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private Double incrementPer;
	private Double discountPer;
	private Double bhServiceChargePer;
	public Integer getPayerRtDtlsId() {
		return payerRtDtlsId;
	}
	public void setPayerRtDtlsId(Integer payerRtDtlsId) {
		this.payerRtDtlsId = payerRtDtlsId;
	}
	public MasterPayerRtStrucTbl getMasterPayerRtStrucTbl() {
		return masterPayerRtStrucTbl;
	}
	public void setMasterPayerRtStrucTbl(MasterPayerRtStrucTbl masterPayerRtStrucTbl) {
		this.masterPayerRtStrucTbl = masterPayerRtStrucTbl;
	}
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}
	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}
	public Double getIncrementPer() {
		return incrementPer;
	}
	public void setIncrementPer(Double incrementPer) {
		this.incrementPer = incrementPer;
	}

	public Double getDiscountPer() {
		return discountPer;
	}
	public void setDiscountPer(Double discountPer) {
		this.discountPer = discountPer;
	}
	
	public Double getBhServiceChargePer() {
		return bhServiceChargePer;
	}
	public void setBhServiceChargePer(Double bhServiceChargePer) {
		this.bhServiceChargePer = bhServiceChargePer;
	}
	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return masterBillHeadsTbl;
	}
	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}
	
	
}