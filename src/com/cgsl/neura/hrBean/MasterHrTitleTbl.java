package com.cgsl.neura.hrBean;

/**
 * MasterHrTitleTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterHrTitleTbl implements java.io.Serializable {

	// Fields

	private Integer titleId;
	private String titleDesc;
	private Short isForStore;
	private String titleCode;

	// Constructors

	/** default constructor */
	public MasterHrTitleTbl() {
	}

	/** minimal constructor */
	public MasterHrTitleTbl(Integer titleId, Short isForStore) {
		this.titleId = titleId;
		this.isForStore = isForStore;
	}

	/** full constructor */
	public MasterHrTitleTbl(Integer titleId, String titleDesc, Short isForStore,
			String titleCode) {
		this.titleId = titleId;
		this.titleDesc = titleDesc;
		this.isForStore = isForStore;
		this.titleCode = titleCode;
	}

	// Property accessors

	public Integer getTitleId() {
		return this.titleId;
	}

	public void setTitleId(Integer titleId) {
		this.titleId = titleId;
	}

	public String getTitleDesc() {
		return this.titleDesc;
	}

	public void setTitleDesc(String titleDesc) {
		this.titleDesc = titleDesc;
	}

	public Short getIsForStore() {
		return this.isForStore;
	}

	public void setIsForStore(Short isForStore) {
		this.isForStore = isForStore;
	}

	public String getTitleCode() {
		return this.titleCode;
	}

	public void setTitleCode(String titleCode) {
		this.titleCode = titleCode;
	}

}