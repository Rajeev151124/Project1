package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterDiscountTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDiscountTypeTbl implements java.io.Serializable {

	// Fields

	private Integer discountTypeId;
	private String discountTypeDesc;
	private Set discountServiceDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDiscountTypeTbl() {
	}

	/** full constructor */
	public MasterDiscountTypeTbl(String discountTypeDesc,
			Set discountServiceDetailsTbls) {
		this.discountTypeDesc = discountTypeDesc;
		this.discountServiceDetailsTbls = discountServiceDetailsTbls;
	}

	// Property accessors

	public Integer getDiscountTypeId() {
		return this.discountTypeId;
	}

	public void setDiscountTypeId(Integer discountTypeId) {
		this.discountTypeId = discountTypeId;
	}

	public String getDiscountTypeDesc() {
		return this.discountTypeDesc;
	}

	public void setDiscountTypeDesc(String discountTypeDesc) {
		this.discountTypeDesc = discountTypeDesc;
	}

	public Set getDiscountServiceDetailsTbls() {
		return this.discountServiceDetailsTbls;
	}

	public void setDiscountServiceDetailsTbls(Set discountServiceDetailsTbls) {
		this.discountServiceDetailsTbls = discountServiceDetailsTbls;
	}

}