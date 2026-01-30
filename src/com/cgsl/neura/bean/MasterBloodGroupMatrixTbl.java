package com.cgsl.neura.bean;

/**
 * MasterBloodGroupMatrixTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterBloodGroupMatrixTbl implements java.io.Serializable {

	// Fields

	private Long matrixId;
	private MasterBloodGroupTbl masterBloodGroupTblByBgMatrixId;
	private MasterBloodGroupTbl masterBloodGroupTblByBgId;

	// Constructors

	/** default constructor */
	public MasterBloodGroupMatrixTbl() {
	}

	/** full constructor */
	public MasterBloodGroupMatrixTbl(
			MasterBloodGroupTbl masterBloodGroupTblByBgMatrixId,
			MasterBloodGroupTbl masterBloodGroupTblByBgId) {
		this.masterBloodGroupTblByBgMatrixId = masterBloodGroupTblByBgMatrixId;
		this.masterBloodGroupTblByBgId = masterBloodGroupTblByBgId;
	}

	// Property accessors

	public Long getMatrixId() {
		return this.matrixId;
	}

	public void setMatrixId(Long matrixId) {
		this.matrixId = matrixId;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTblByBgMatrixId() {
		return this.masterBloodGroupTblByBgMatrixId;
	}

	public void setMasterBloodGroupTblByBgMatrixId(
			MasterBloodGroupTbl masterBloodGroupTblByBgMatrixId) {
		this.masterBloodGroupTblByBgMatrixId = masterBloodGroupTblByBgMatrixId;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTblByBgId() {
		return this.masterBloodGroupTblByBgId;
	}

	public void setMasterBloodGroupTblByBgId(
			MasterBloodGroupTbl masterBloodGroupTblByBgId) {
		this.masterBloodGroupTblByBgId = masterBloodGroupTblByBgId;
	}

}