package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;


public class MasterCounsellorTypeTbl extends ActionForm implements java.io.Serializable {
	
	// Fields
	private Integer counsellorTypeId;
	private String counsellorTypeDesc;
	private String counsellorTypeCode;
	
	public Integer getCounsellorTypeId() {
		return counsellorTypeId;
	}
	public void setCounsellorTypeId(Integer counsellorTypeId) {
		this.counsellorTypeId = counsellorTypeId;
	}
	public String getCounsellorTypeDesc() {
		return counsellorTypeDesc;
	}
	public void setCounsellorTypeDesc(String counsellorTypeDesc) {
		this.counsellorTypeDesc = counsellorTypeDesc;
	}
	public String getCounsellorTypeCode() {
		return counsellorTypeCode;
	}
	public void setCounsellorTypeCode(String counsellorTypeCode) {
		this.counsellorTypeCode = counsellorTypeCode;
	}
	
	
	
}