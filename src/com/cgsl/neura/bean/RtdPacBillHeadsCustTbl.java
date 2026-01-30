package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

/**
 * RtdPacBillHeadsCustTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacBillHeadsCustTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPacBillHeadsCustId;
	private RtdPackageHdrCustTbl rtdPackageHdrCustTbl;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private Double limit;

	

	// Property accessors

	public Long getRtdPacBillHeadsCustId() {
		return this.rtdPacBillHeadsCustId;
	}

	public void setRtdPacBillHeadsCustId(Long rtdPacBillHeadsCustId) {
		this.rtdPacBillHeadsCustId = rtdPacBillHeadsCustId;
	}

	public RtdPackageHdrCustTbl getRtdPackageHdrCustTbl() {
		return this.rtdPackageHdrCustTbl;
	}

	public void setRtdPackageHdrCustTbl(
			RtdPackageHdrCustTbl rtdPackageHdrCustTbl) {
		this.rtdPackageHdrCustTbl = rtdPackageHdrCustTbl;
	}


	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return masterBillHeadsTbl;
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