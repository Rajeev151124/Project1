package com.cgsl.neura.hrBean;

/**
 * MasterHrBloodGroupTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterHrBloodGroupTbl implements java.io.Serializable {

	// Fields

	private Long bloodGroupHrId;
	private String bloodGroupHrDesc;

	// Constructors

	/** default constructor */
	public MasterHrBloodGroupTbl() {
	}

	/** minimal constructor */
	public MasterHrBloodGroupTbl(Long bloodGroupHrId) {
		this.bloodGroupHrId = bloodGroupHrId;
	}

	/** full constructor */
	public MasterHrBloodGroupTbl(Long bloodGroupHrId, String bloodGroupHrDesc) {
		this.bloodGroupHrId = bloodGroupHrId;
		this.bloodGroupHrDesc = bloodGroupHrDesc;
	}

	// Property accessors

	public Long getBloodGroupHrId() {
		return this.bloodGroupHrId;
	}

	public void setBloodGroupHrId(Long bloodGroupHrId) {
		this.bloodGroupHrId = bloodGroupHrId;
	}

	public String getBloodGroupHrDesc() {
		return this.bloodGroupHrDesc;
	}

	public void setBloodGroupHrDesc(String bloodGroupHrDesc) {
		this.bloodGroupHrDesc = bloodGroupHrDesc;
	}

}