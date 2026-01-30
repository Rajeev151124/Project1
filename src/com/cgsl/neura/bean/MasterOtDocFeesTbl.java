package com.cgsl.neura.bean;

/**
 * MasterOtDocFeesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterOtDocFeesTbl implements java.io.Serializable {

	// Fields

	private Integer otDocFeesId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialAnesthetistSpId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialSurgeonSpId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialProcedureSpId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialAsstsurgeonSpId;
	private Double surgeonPer;
	private Double asstsurgeonPer;
	private Double anesthetistPer;

	// Constructors

	/** default constructor */
	public MasterOtDocFeesTbl() {
	}

	/** full constructor */
	public MasterOtDocFeesTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialAnesthetistSpId,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialSurgeonSpId,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialProcedureSpId,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialAsstsurgeonSpId,
			Double surgeonPer, Double asstsurgeonPer, Double anesthetistPer) {
		this.msMatServiceHeaderSpTblByMaterialAnesthetistSpId = msMatServiceHeaderSpTblByMaterialAnesthetistSpId;
		this.msMatServiceHeaderSpTblByMaterialSurgeonSpId = msMatServiceHeaderSpTblByMaterialSurgeonSpId;
		this.msMatServiceHeaderSpTblByMaterialProcedureSpId = msMatServiceHeaderSpTblByMaterialProcedureSpId;
		this.msMatServiceHeaderSpTblByMaterialAsstsurgeonSpId = msMatServiceHeaderSpTblByMaterialAsstsurgeonSpId;
		this.surgeonPer = surgeonPer;
		this.asstsurgeonPer = asstsurgeonPer;
		this.anesthetistPer = anesthetistPer;
	}

	// Property accessors

	public Integer getOtDocFeesId() {
		return this.otDocFeesId;
	}

	public void setOtDocFeesId(Integer otDocFeesId) {
		this.otDocFeesId = otDocFeesId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialAnesthetistSpId() {
		return this.msMatServiceHeaderSpTblByMaterialAnesthetistSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialAnesthetistSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialAnesthetistSpId) {
		this.msMatServiceHeaderSpTblByMaterialAnesthetistSpId = msMatServiceHeaderSpTblByMaterialAnesthetistSpId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialSurgeonSpId() {
		return this.msMatServiceHeaderSpTblByMaterialSurgeonSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialSurgeonSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialSurgeonSpId) {
		this.msMatServiceHeaderSpTblByMaterialSurgeonSpId = msMatServiceHeaderSpTblByMaterialSurgeonSpId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialProcedureSpId() {
		return this.msMatServiceHeaderSpTblByMaterialProcedureSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialProcedureSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialProcedureSpId) {
		this.msMatServiceHeaderSpTblByMaterialProcedureSpId = msMatServiceHeaderSpTblByMaterialProcedureSpId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialAsstsurgeonSpId() {
		return this.msMatServiceHeaderSpTblByMaterialAsstsurgeonSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialAsstsurgeonSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialAsstsurgeonSpId) {
		this.msMatServiceHeaderSpTblByMaterialAsstsurgeonSpId = msMatServiceHeaderSpTblByMaterialAsstsurgeonSpId;
	}

	public Double getSurgeonPer() {
		return this.surgeonPer;
	}

	public void setSurgeonPer(Double surgeonPer) {
		this.surgeonPer = surgeonPer;
	}

	public Double getAsstsurgeonPer() {
		return this.asstsurgeonPer;
	}

	public void setAsstsurgeonPer(Double asstsurgeonPer) {
		this.asstsurgeonPer = asstsurgeonPer;
	}

	public Double getAnesthetistPer() {
		return this.anesthetistPer;
	}

	public void setAnesthetistPer(Double anesthetistPer) {
		this.anesthetistPer = anesthetistPer;
	}

}