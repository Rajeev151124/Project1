package com.cgsl.neura.bean;

/**
 * RtdPacBedTypePatTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacBedTypePatTbl implements java.io.Serializable {

	// Fields

	private Long rtdPacBedTypePatId;
	private RtdPackageHdrPatientTbl rtdPackageHdrPatientTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private Double quantity;

	// Constructors

	/** default constructor */
	public RtdPacBedTypePatTbl() {
	}

	/** full constructor */
	public RtdPacBedTypePatTbl(RtdPackageHdrPatientTbl rtdPackageHdrPatientTbl,
			MasterRateTypeTbl masterRateTypeTbl, Double quantity) {
		this.rtdPackageHdrPatientTbl = rtdPackageHdrPatientTbl;
		this.masterRateTypeTbl = masterRateTypeTbl;
		this.quantity = quantity;
	}

	// Property accessors

	public Long getRtdPacBedTypePatId() {
		return this.rtdPacBedTypePatId;
	}

	public void setRtdPacBedTypePatId(Long rtdPacBedTypePatId) {
		this.rtdPacBedTypePatId = rtdPacBedTypePatId;
	}

	public RtdPackageHdrPatientTbl getRtdPackageHdrPatientTbl() {
		return this.rtdPackageHdrPatientTbl;
	}

	public void setRtdPackageHdrPatientTbl(
			RtdPackageHdrPatientTbl rtdPackageHdrPatientTbl) {
		this.rtdPackageHdrPatientTbl = rtdPackageHdrPatientTbl;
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