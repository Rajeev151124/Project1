package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterUomLabTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterUomLabTbl  extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer uomId;
	private String uomDesc;

	// Constructors

	/** default constructor */
	public MasterUomLabTbl() {
	}

	/** full constructor */
	public MasterUomLabTbl(String uomDesc) {
		this.uomDesc = uomDesc;
	}

	// Property accessors

	public Integer getUomId() {
		return this.uomId;
	}

	public void setUomId(Integer uomId) {
		this.uomId = uomId;
	}

	public String getUomDesc() {
		return this.uomDesc;
	}

	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}

}