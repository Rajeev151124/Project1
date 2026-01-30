package com.cgsl.neura.bean;

/**
 * IpdPacBillHeadsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacBillHeadsTbl implements java.io.Serializable {

	// Fields

	private Integer ipdPacBillHeadsId;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private IpdPackageHdrTbl ipdPackageHdrTbl;
	private Double limit;

	// Constructors

	/** default constructor */
	public IpdPacBillHeadsTbl() {
	}

	/** minimal constructor */
	public IpdPacBillHeadsTbl(Integer ipdPacBillHeadsId) {
		this.ipdPacBillHeadsId = ipdPacBillHeadsId;
	}

	/** full constructor */
	public IpdPacBillHeadsTbl(Integer ipdPacBillHeadsId,
			MasterBillHeadsTbl masterBillHeadsTbl,
			IpdPackageHdrTbl ipdPackageHdrTbl, Double limit) {
		this.ipdPacBillHeadsId = ipdPacBillHeadsId;
		this.masterBillHeadsTbl = masterBillHeadsTbl;
		this.ipdPackageHdrTbl = ipdPackageHdrTbl;
		this.limit = limit;
	}

	// Property accessors

	public Integer getIpdPacBillHeadsId() {
		return this.ipdPacBillHeadsId;
	}

	public void setIpdPacBillHeadsId(Integer ipdPacBillHeadsId) {
		this.ipdPacBillHeadsId = ipdPacBillHeadsId;
	}

	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return this.masterBillHeadsTbl;
	}

	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}

	public IpdPackageHdrTbl getIpdPackageHdrTbl() {
		return this.ipdPackageHdrTbl;
	}

	public void setIpdPackageHdrTbl(IpdPackageHdrTbl ipdPackageHdrTbl) {
		this.ipdPackageHdrTbl = ipdPackageHdrTbl;
	}

	public Double getLimit() {
		return this.limit;
	}

	public void setLimit(Double limit) {
		this.limit = limit;
	}

}