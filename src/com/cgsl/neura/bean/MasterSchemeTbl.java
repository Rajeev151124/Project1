package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;


public class MasterSchemeTbl extends ActionForm implements java.io.Serializable {
	
	// Fields
	private Integer schemeId;
	private String schemeDesc;
	private String schemeCode;
	
	public Integer getSchemeId() {
		return schemeId;
	}
	public void setSchemeId(Integer schemeId) {
		this.schemeId = schemeId;
	}
	public String getSchemeDesc() {
		return schemeDesc;
	}
	public void setSchemeDesc(String schemeDesc) {
		this.schemeDesc = schemeDesc;
	}
	public String getSchemeCode() {
		return schemeCode;
	}
	public void setSchemeCode(String schemeCode) {
		this.schemeCode = schemeCode;
	}
	
	
}