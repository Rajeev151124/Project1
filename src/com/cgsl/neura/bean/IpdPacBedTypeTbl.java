package com.cgsl.neura.bean;

/**
 * IpdPacBedTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacBedTypeTbl implements java.io.Serializable {

	// Fields

	private Integer ipdPacBedTypeId;
	private MasterRateTypeTbl masterRateTypeTbl;
	private IpdPackageHdrTbl ipdPackageHdrTbl;
	private Integer quantity;

	
	// Property accessors


	public Integer getIpdPacBedTypeId() {
		return ipdPacBedTypeId;
	}

	public void setIpdPacBedTypeId(Integer ipdPacBedTypeId) {
		this.ipdPacBedTypeId = ipdPacBedTypeId;
	}

	public IpdPackageHdrTbl getIpdPackageHdrTbl() {
		return this.ipdPackageHdrTbl;
	}

	public void setIpdPackageHdrTbl(IpdPackageHdrTbl ipdPackageHdrTbl) {
		this.ipdPackageHdrTbl = ipdPackageHdrTbl;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

}