package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

/**
 * RtdPacBillHeadsTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacBillHeadsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPacBillHeadsId;
	private RtdPackageHdrTbl rtdPackageHdrTbl;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private Double limit;
	

	

	// Property accessors

	public Long getRtdPacBillHeadsId() {
		return this.rtdPacBillHeadsId;
	}

	public void setRtdPacBillHeadsId(Long rtdPacBillHeadsId) {
		this.rtdPacBillHeadsId = rtdPacBillHeadsId;
	}

	public RtdPackageHdrTbl getRtdPackageHdrTbl() {
		return this.rtdPackageHdrTbl;
	}

	public void setRtdPackageHdrTbl(RtdPackageHdrTbl rtdPackageHdrTbl) {
		this.rtdPackageHdrTbl = rtdPackageHdrTbl;
	}

	public Double getLimit() {
		return this.limit;
	}

	public void setLimit(Double limit) {
		this.limit = limit;
	}

	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return masterBillHeadsTbl;
	}

	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}
	
	

}