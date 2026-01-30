package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * IpdPacBillHeadsPatTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacBillHeadsPatTbl  extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer ipdPacBillHeadsPatId;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private IpdPackageHdrPatientTbl ipdPackageHdrPatientTbl;
	private Double limit;

	// Property accessors

	public Integer getIpdPacBillHeadsPatId() {
		return this.ipdPacBillHeadsPatId;
	}

	public void setIpdPacBillHeadsPatId(Integer ipdPacBillHeadsPatId) {
		this.ipdPacBillHeadsPatId = ipdPacBillHeadsPatId;
	}

	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return this.masterBillHeadsTbl;
	}

	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}

	public IpdPackageHdrPatientTbl getIpdPackageHdrPatientTbl() {
		return this.ipdPackageHdrPatientTbl;
	}

	public void setIpdPackageHdrPatientTbl(
			IpdPackageHdrPatientTbl ipdPackageHdrPatientTbl) {
		this.ipdPackageHdrPatientTbl = ipdPackageHdrPatientTbl;
	}

	public Double getLimit() {
		return this.limit;
	}

	public void setLimit(Double limit) {
		this.limit = limit;
	}

}