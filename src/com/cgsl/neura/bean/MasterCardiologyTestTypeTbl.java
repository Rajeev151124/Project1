package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterRadiologyLabTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCardiologyTestTypeTbl extends ActionForm implements java.io.Serializable {

	private Integer testTypeId;
	private String testTypeDesc;

	public Integer getTestTypeId() {
		return this.testTypeId;
	}

	public void setTestTypeId(Integer testTypeId) {
		this.testTypeId = testTypeId;
	}

	public String getTestTypeDesc() {
		return this.testTypeDesc;
	}

	public void setTestTypeDesc(String testTypeDesc) {
		this.testTypeDesc = testTypeDesc;
	}

}