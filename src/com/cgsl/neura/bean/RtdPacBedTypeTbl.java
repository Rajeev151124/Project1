package com.cgsl.neura.bean;

/**
 * RtdPacBedTypeTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacBedTypeTbl implements java.io.Serializable {

	// Fields

	private Long rtdPacBedTypeId;
	private RtdPackageHdrTbl rtdPackageHdrTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private Double quantity;

	// Constructors

	/** default constructor */
	public RtdPacBedTypeTbl() {
	}

	/** full constructor */
	public RtdPacBedTypeTbl(RtdPackageHdrTbl rtdPackageHdrTbl,
			MasterRateTypeTbl masterRateTypeTbl, Double quantity) {
		this.rtdPackageHdrTbl = rtdPackageHdrTbl;
		this.masterRateTypeTbl = masterRateTypeTbl;
		this.quantity = quantity;
	}

	// Property accessors

	public Long getRtdPacBedTypeId() {
		return this.rtdPacBedTypeId;
	}

	public void setRtdPacBedTypeId(Long rtdPacBedTypeId) {
		this.rtdPacBedTypeId = rtdPacBedTypeId;
	}

	public RtdPackageHdrTbl getRtdPackageHdrTbl() {
		return this.rtdPackageHdrTbl;
	}

	public void setRtdPackageHdrTbl(RtdPackageHdrTbl rtdPackageHdrTbl) {
		this.rtdPackageHdrTbl = rtdPackageHdrTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return this.masterRateTypeTbl;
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