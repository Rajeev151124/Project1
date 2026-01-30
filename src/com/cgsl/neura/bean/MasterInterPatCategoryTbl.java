package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterInterPatCategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterInterPatCategoryTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer interPatCategoryId;
	private String interPatCategoryDesc;
	private Double interPatCategoryPer;

	// Property accessors

	public Integer getInterPatCategoryId() {
		return this.interPatCategoryId;
	}

	public void setInterPatCategoryId(Integer interPatCategoryId) {
		this.interPatCategoryId = interPatCategoryId;
	}

	public String getInterPatCategoryDesc() {
		return this.interPatCategoryDesc;
	}

	public void setInterPatCategoryDesc(String interPatCategoryDesc) {
		this.interPatCategoryDesc = interPatCategoryDesc;
	}

	public Double getInterPatCategoryPer() {
		return this.interPatCategoryPer;
	}

	public void setInterPatCategoryPer(Double interPatCategoryPer) {
		this.interPatCategoryPer = interPatCategoryPer;
	}

}