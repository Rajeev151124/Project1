package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * IpdPacBedTypePatTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacBedTypePatTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ipdPacBedTypePatId;
	private MasterRateTypeTbl masterRateTypeTbl;
	private IpdPackageHdrPatientTbl ipdPackageHdrPatientTbl;
	private Integer quantity;

	
	// Property accessors

	public Integer getIpdPacBedTypePatId() {
		return this.ipdPacBedTypePatId;
	}

	public void setIpdPacBedTypePatId(Integer ipdPacBedTypePatId) {
		this.ipdPacBedTypePatId = ipdPacBedTypePatId;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return this.masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public IpdPackageHdrPatientTbl getIpdPackageHdrPatientTbl() {
		return this.ipdPackageHdrPatientTbl;
	}

	public void setIpdPackageHdrPatientTbl(
			IpdPackageHdrPatientTbl ipdPackageHdrPatientTbl) {
		this.ipdPackageHdrPatientTbl = ipdPackageHdrPatientTbl;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}