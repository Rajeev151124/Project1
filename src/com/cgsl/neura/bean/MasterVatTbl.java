package com.cgsl.neura.bean;

/**
 * MasterVatTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterVatTbl implements java.io.Serializable {

	// Fields

	private Integer vatId;
	private String vatCode;
	private String vatDesc;

	// Constructors

	/** default constructor */
	public MasterVatTbl() {
	}

	/** full constructor */
	public MasterVatTbl(String vatCode, String vatDesc) {
		this.vatCode = vatCode;
		this.vatDesc = vatDesc;
	}

	// Property accessors
	
	public Integer getVatId() {
		return vatId;
	}

	public void setVatId(Integer vatId) {
		this.vatId = vatId;
	}
	
	public String getVatCode() {
		return this.vatCode;
	}

	
	public void setVatCode(String vatCode) {
		this.vatCode = vatCode;
	}

	public String getVatDesc() {
		return this.vatDesc;
	}

	public void setVatDesc(String vatDesc) {
		this.vatDesc = vatDesc;
	}

}