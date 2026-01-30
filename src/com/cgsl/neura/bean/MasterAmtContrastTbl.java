package com.cgsl.neura.bean;

/**
 * MasterAmtContrastTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAmtContrastTbl implements java.io.Serializable {

	// Fields

	private Integer id;
	private Double amount;

	// Constructors

	/** default constructor */
	public MasterAmtContrastTbl() {
	}

	/** full constructor */
	public MasterAmtContrastTbl(Double amount) {
		this.amount = amount;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

}