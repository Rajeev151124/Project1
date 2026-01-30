package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * IpdPacServicePackCustTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacServicePackCustTbl  extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer ipdPacServicePackCustId;
	private IpdPackageHdrCustTbl ipdPackageHdrCustTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Integer quantity;

	// Property accessors

	public Integer getIpdPacServicePackCustId() {
		return this.ipdPacServicePackCustId;
	}

	public void setIpdPacServicePackCustId(Integer ipdPacServicePackCustId) {
		this.ipdPacServicePackCustId = ipdPacServicePackCustId;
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

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}