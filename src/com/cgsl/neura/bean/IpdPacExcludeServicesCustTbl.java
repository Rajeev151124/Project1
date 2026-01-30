package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * IpdPacServicePackCustTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacExcludeServicesCustTbl  extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer ipdPacExcludeServiceCustId;
	private IpdPackageHdrCustTbl ipdPackageHdrCustTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;

	// Property accessors
	
	public Integer getIpdPacExcludeServiceCustId() {
		return ipdPacExcludeServiceCustId;
	}

	public void setIpdPacExcludeServiceCustId(Integer ipdPacExcludeServiceCustId) {
		this.ipdPacExcludeServiceCustId = ipdPacExcludeServiceCustId;
	}
	public IpdPackageHdrCustTbl getIpdPackageHdrCustTbl() {
		return this.ipdPackageHdrCustTbl;
	}

	public void setIpdPackageHdrCustTbl(
			IpdPackageHdrCustTbl ipdPackageHdrCustTbl) {
		this.ipdPackageHdrCustTbl = ipdPackageHdrCustTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}


}