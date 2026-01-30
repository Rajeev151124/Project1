package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterCategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCategoryTbl implements java.io.Serializable {

	// Fields

	private Integer categoryId;
	private String categoryCode;
	private String categoryDesc;
	private String categoryFlag;
	private Set masterBedTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCategoryTbl() {
	}

	/** full constructor */
	public MasterCategoryTbl(String categoryCode, String categoryDesc,
			String categoryFlag, Set masterBedTbls) {
		this.categoryCode = categoryCode;
		this.categoryDesc = categoryDesc;
		this.categoryFlag = categoryFlag;
		this.masterBedTbls = masterBedTbls;
	}

	// Property accessors

	public Integer getCategoryId() {
		return this.categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryCode() {
		return this.categoryCode;
	}

	public void setCategoryCode(String categoryCode) {
		this.categoryCode = categoryCode;
	}

	public String getCategoryDesc() {
		return this.categoryDesc;
	}

	public void setCategoryDesc(String categoryDesc) {
		this.categoryDesc = categoryDesc;
	}

	public String getCategoryFlag() {
		return this.categoryFlag;
	}

	public void setCategoryFlag(String categoryFlag) {
		this.categoryFlag = categoryFlag;
	}

	public Set getMasterBedTbls() {
		return this.masterBedTbls;
	}

	public void setMasterBedTbls(Set masterBedTbls) {
		this.masterBedTbls = masterBedTbls;
	}

}