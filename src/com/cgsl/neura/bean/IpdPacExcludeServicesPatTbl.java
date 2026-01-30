package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;


/**
 * IpdPacServicePackPatTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */
public class IpdPacExcludeServicesPatTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ipdPacExcludeServicePatId;
	private IpdPackageHdrPatientTbl ipdPackageHdrPatientTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;

	// Property accessors

	public Integer getIpdPacExcludeServicePatId() {
		return ipdPacExcludeServicePatId;
	}

	public void setIpdPacExcludeServicePatId(Integer ipdPacExcludeServicePatId) {
		this.ipdPacExcludeServicePatId = ipdPacExcludeServicePatId;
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

}