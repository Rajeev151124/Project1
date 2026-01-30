package com.cgsl.neura.bean;

/**
 * MasterContrastTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterContrastTypeTbl implements java.io.Serializable {

	// Fields

	private Integer contrastId;
	private String contrastDesc;

	// Constructors

	/** default constructor */
	public MasterContrastTypeTbl() {
	}

	/** full constructor */
	public MasterContrastTypeTbl(String contrastDesc) {
		this.contrastDesc = contrastDesc;
	}

	// Property accessors

	public Integer getContrastId() {
		return this.contrastId;
	}

	public void setContrastId(Integer contrastId) {
		this.contrastId = contrastId;
	}

	public String getContrastDesc() {
		return this.contrastDesc;
	}

	public void setContrastDesc(String contrastDesc) {
		this.contrastDesc = contrastDesc;
	}

}