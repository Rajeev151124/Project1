package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * IpdPacBillHeadsCustTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacBillHeadsCustTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ipdPacBillHeadsCustId;
	private IpdPackageHdrCustTbl ipdPackageHdrCustTbl;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private Double limit;

	// Property accessors

	public Integer getIpdPacBillHeadsCustId() {
		return this.ipdPacBillHeadsCustId;
	}

	public void setIpdPacBillHeadsCustId(Integer ipdPacBillHeadsCustId) {
		this.ipdPacBillHeadsCustId = ipdPacBillHeadsCustId;
	}

	public IpdPackageHdrCustTbl getIpdPackageHdrCustTbl() {
		return this.ipdPackageHdrCustTbl;
	}

	public void setIpdPackageHdrCustTbl(
			IpdPackageHdrCustTbl ipdPackageHdrCustTbl) {
		this.ipdPackageHdrCustTbl = ipdPackageHdrCustTbl;
	}

	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return this.masterBillHeadsTbl;
	}

	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}

	public Double getLimit() {
		return this.limit;
	}

	public void setLimit(Double limit) {
		this.limit = limit;
	}

}