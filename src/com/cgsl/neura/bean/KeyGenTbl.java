package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * KeyGenTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class KeyGenTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer keyGenId;
	private String keyId;
	private String expiryDate;

	// Constructors

	/** default constructor */
	public KeyGenTbl() {
	}

	/** minimal constructor */
	public KeyGenTbl(String keyId) {
		this.keyId = keyId;
	}

	/** full constructor */
	public KeyGenTbl(String keyId, String expiryDate) {
		this.keyId = keyId;
		this.expiryDate = expiryDate;
	}

	// Property accessors

	public Integer getKeyGenId() {
		return this.keyGenId;
	}

	public void setKeyGenId(Integer keyGenId) {
		this.keyGenId = keyGenId;
	}

	public String getKeyId() {
		return this.keyId;
	}

	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}

	public String getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

}