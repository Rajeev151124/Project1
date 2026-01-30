package com.cgsl.neura.hrBean;

/**
 * MasterHrGenderTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterHrGenderTbl implements java.io.Serializable {

	// Fields

	private Long genderHrId;
	private String genderHrDesc;

	// Constructors

	/** default constructor */
	public MasterHrGenderTbl() {
	}

	/** minimal constructor */
	public MasterHrGenderTbl(Long genderHrId) {
		this.genderHrId = genderHrId;
	}

	/** full constructor */
	public MasterHrGenderTbl(Long genderHrId, String genderHrDesc) {
		this.genderHrId = genderHrId;
		this.genderHrDesc = genderHrDesc;
	}

	// Property accessors

	public Long getGenderHrId() {
		return this.genderHrId;
	}

	public void setGenderHrId(Long genderHrId) {
		this.genderHrId = genderHrId;
	}

	public String getGenderHrDesc() {
		return this.genderHrDesc;
	}

	public void setGenderHrDesc(String genderHrDesc) {
		this.genderHrDesc = genderHrDesc;
	}

}