package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterTpaCorporateTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTpaCorporateTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer tpaCorporateId;
	private String tpaCorporateCode;
	private String tpaCorporateDesc;
	public Integer getTpaCorporateId() {
		return tpaCorporateId;
	}
	public void setTpaCorporateId(Integer tpaCorporateId) {
		this.tpaCorporateId = tpaCorporateId;
	}
	public String getTpaCorporateCode() {
		return tpaCorporateCode;
	}
	public void setTpaCorporateCode(String tpaCorporateCode) {
		this.tpaCorporateCode = tpaCorporateCode;
	}
	public String getTpaCorporateDesc() {
		return tpaCorporateDesc;
	}
	public void setTpaCorporateDesc(String tpaCorporateDesc) {
		this.tpaCorporateDesc = tpaCorporateDesc;
	}

}