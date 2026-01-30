package com.cgsl.neura.bean;

/**
 * MasterSubPanelTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSubPanelTbl implements java.io.Serializable {

	// Fields

	private Integer subPanelId;
	private String subPanelCode;
	private String description;

	// Constructors

	/** default constructor */
	public MasterSubPanelTbl() {
	}

	/** full constructor */
	public MasterSubPanelTbl(String subPanelCode, String description) {
		this.subPanelCode = subPanelCode;
		this.description = description;
	}

	// Property accessors

	public Integer getSubPanelId() {
		return this.subPanelId;
	}

	public void setSubPanelId(Integer subPanelId) {
		this.subPanelId = subPanelId;
	}

	public String getSubPanelCode() {
		return this.subPanelCode;
	}

	public void setSubPanelCode(String subPanelCode) {
		this.subPanelCode = subPanelCode;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}