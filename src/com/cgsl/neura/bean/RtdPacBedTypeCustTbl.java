package com.cgsl.neura.bean;

/**
 * RtdPacBedTypeCustTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacBedTypeCustTbl implements java.io.Serializable {

	// Fields

	private Long rtdPacBedTypeCustId;
	private RtdPackageHdrCustTbl rtdPackageHdrCustTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private Double quantity;

	

	// Property accessors

	public Long getRtdPacBedTypeCustId() {
		return this.rtdPacBedTypeCustId;
	}

	public void setRtdPacBedTypeCustId(Long rtdPacBedTypeCustId) {
		this.rtdPacBedTypeCustId = rtdPacBedTypeCustId;
	}

	

	public RtdPackageHdrCustTbl getRtdPackageHdrCustTbl() {
		return rtdPackageHdrCustTbl;
	}

	public void setRtdPackageHdrCustTbl(RtdPackageHdrCustTbl rtdPackageHdrCustTbl) {
		this.rtdPackageHdrCustTbl = rtdPackageHdrCustTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public Double getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

}