package com.cgsl.neura.bean;

/**
 * IpdPacServiceAssgnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacServiceAssgnTbl implements java.io.Serializable {

	// Fields

	private Long ipdPacServiceAssgnId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServiceSpId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialPackageSpId;

	// Constructors

	/** default constructor */
	public IpdPacServiceAssgnTbl() {
	}

	/** full constructor */
	public IpdPacServiceAssgnTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServiceSpId,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialPackageSpId) {
		this.msMatServiceHeaderSpTblByMaterialServiceSpId = msMatServiceHeaderSpTblByMaterialServiceSpId;
		this.msMatServiceHeaderSpTblByMaterialPackageSpId = msMatServiceHeaderSpTblByMaterialPackageSpId;
	}

	// Property accessors

	public Long getIpdPacServiceAssgnId() {
		return this.ipdPacServiceAssgnId;
	}

	public void setIpdPacServiceAssgnId(Long ipdPacServiceAssgnId) {
		this.ipdPacServiceAssgnId = ipdPacServiceAssgnId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialServiceSpId() {
		return this.msMatServiceHeaderSpTblByMaterialServiceSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialServiceSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServiceSpId) {
		this.msMatServiceHeaderSpTblByMaterialServiceSpId = msMatServiceHeaderSpTblByMaterialServiceSpId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialPackageSpId() {
		return this.msMatServiceHeaderSpTblByMaterialPackageSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialPackageSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialPackageSpId) {
		this.msMatServiceHeaderSpTblByMaterialPackageSpId = msMatServiceHeaderSpTblByMaterialPackageSpId;
	}

}