package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

/**
 * RtdPacBillHeadsPatTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPacBillHeadsPatTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPacBillHeadsPatId;
	private RtdPackageHdrPatientTbl rtdPackageHdrPatientTbl;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private Double limit;

	// Constructors

	/** default constructor */
	public RtdPacBillHeadsPatTbl() {
	}

	/** full constructor */
	public RtdPacBillHeadsPatTbl(
			RtdPackageHdrPatientTbl rtdPackageHdrPatientTbl,
			String billHeadsCode, Double limit) {
		this.rtdPackageHdrPatientTbl = rtdPackageHdrPatientTbl;
		this.limit = limit;
	}

	// Property accessors

	public Long getRtdPacBillHeadsPatId() {
		return this.rtdPacBillHeadsPatId;
	}

	public void setRtdPacBillHeadsPatId(Long rtdPacBillHeadsPatId) {
		this.rtdPacBillHeadsPatId = rtdPacBillHeadsPatId;
	}

	public RtdPackageHdrPatientTbl getRtdPackageHdrPatientTbl() {
		return this.rtdPackageHdrPatientTbl;
	}

	public void setRtdPackageHdrPatientTbl(
			RtdPackageHdrPatientTbl rtdPackageHdrPatientTbl) {
		this.rtdPackageHdrPatientTbl = rtdPackageHdrPatientTbl;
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