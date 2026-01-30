package com.cgsl.neura.bean;

/**
 * MasterDistrictTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDistrictTbl implements java.io.Serializable {

	// Fields

	private Integer districtId;
	private MasterStateTbl masterStateTbl;
	private String districtDesc;

	// Constructors

	/** default constructor */
	public MasterDistrictTbl() {
	}

	/** minimal constructor */
	public MasterDistrictTbl(Integer districtId) {
		this.districtId = districtId;
	}

	/** full constructor */
	public MasterDistrictTbl(Integer districtId, MasterStateTbl masterStateTbl,
			String districtDesc) {
		this.districtId = districtId;
		this.masterStateTbl = masterStateTbl;
		this.districtDesc = districtDesc;
	}

	// Property accessors

	public Integer getDistrictId() {
		return this.districtId;
	}

	public void setDistrictId(Integer districtId) {
		this.districtId = districtId;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public String getDistrictDesc() {
		return this.districtDesc;
	}

	public void setDistrictDesc(String districtDesc) {
		this.districtDesc = districtDesc;
	}

}