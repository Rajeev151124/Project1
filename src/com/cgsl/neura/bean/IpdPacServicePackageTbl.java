package com.cgsl.neura.bean;

/**
 * IpdPacServicePackageTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacServicePackageTbl implements java.io.Serializable {

	// Fields

	private Integer ipdPacServicePackId;
	private IpdPackageHdrTbl ipdPackageHdrTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Integer quantity;

	// Constructors

	/** default constructor */
	public IpdPacServicePackageTbl() {
	}

	/** minimal constructor */
	public IpdPacServicePackageTbl(Integer ipdPacServicePackId) {
		this.ipdPacServicePackId = ipdPacServicePackId;
	}

	/** full constructor */
	public IpdPacServicePackageTbl(Integer ipdPacServicePackId,
			IpdPackageHdrTbl ipdPackageHdrTbl,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl, Integer quantity) {
		this.ipdPacServicePackId = ipdPacServicePackId;
		this.ipdPackageHdrTbl = ipdPackageHdrTbl;
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
		this.quantity = quantity;
	}

	// Property accessors

	public Integer getIpdPacServicePackId() {
		return this.ipdPacServicePackId;
	}

	public void setIpdPacServicePackId(Integer ipdPacServicePackId) {
		this.ipdPacServicePackId = ipdPacServicePackId;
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

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}