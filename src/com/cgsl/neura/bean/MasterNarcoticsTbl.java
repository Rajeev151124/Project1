package com.cgsl.neura.bean;

/**
 * MasterNarcoticsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterNarcoticsTbl implements java.io.Serializable {

	// Fields

	private String narcoticsId;
	private String narcoticsDesc;

	// Constructors

	/** default constructor */
	public MasterNarcoticsTbl() {
	}

	/** full constructor */
	public MasterNarcoticsTbl(String narcoticsDesc) {
		this.narcoticsDesc = narcoticsDesc;
	}

	// Property accessors

	public String getNarcoticsId() {
		return this.narcoticsId;
	}

	public void setNarcoticsId(String narcoticsId) {
		this.narcoticsId = narcoticsId;
	}

	public String getNarcoticsDesc() {
		return this.narcoticsDesc;
	}

	public void setNarcoticsDesc(String narcoticsDesc) {
		this.narcoticsDesc = narcoticsDesc;
	}

}