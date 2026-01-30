package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;


/**
 * IpdPacServicePackPatTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */
public class IpdPacServicePackPatTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ipdPacServicePackPatId;
	private IpdPackageHdrPatientTbl ipdPackageHdrPatientTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Integer quantity;

	

	// Property accessors

	public Integer getIpdPacServicePackPatId() {
		return this.ipdPacServicePackPatId;
	}

	public void setIpdPacServicePackPatId(Integer ipdPacServicePackPatId) {
		this.ipdPacServicePackPatId = ipdPacServicePackPatId;
	}

	public IpdPackageHdrPatientTbl getIpdPackageHdrPatientTbl() {
		return this.ipdPackageHdrPatientTbl;
	}

	public void setIpdPackageHdrPatientTbl(
			IpdPackageHdrPatientTbl ipdPackageHdrPatientTbl) {
		this.ipdPackageHdrPatientTbl = ipdPackageHdrPatientTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}