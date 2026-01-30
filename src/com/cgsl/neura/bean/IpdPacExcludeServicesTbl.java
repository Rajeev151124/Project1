package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * IpdPacServicePackageTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacExcludeServicesTbl extends ActionForm {

	// Fields

	private Integer ipdPacExcludeServiceId;
	private IpdPackageHdrTbl ipdPackageHdrTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	
	// Property accessors
	public Integer getIpdPacExcludeServiceId() {
		return ipdPacExcludeServiceId;
	}

	public void setIpdPacExcludeServiceId(Integer ipdPacExcludeServiceId) {
		this.ipdPacExcludeServiceId = ipdPacExcludeServiceId;
	}
	public IpdPackageHdrTbl getIpdPackageHdrTbl() {
		return this.ipdPackageHdrTbl;
	}

	public void setIpdPackageHdrTbl(IpdPackageHdrTbl ipdPackageHdrTbl) {
		this.ipdPackageHdrTbl = ipdPackageHdrTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

}