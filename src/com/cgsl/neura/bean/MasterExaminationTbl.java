package com.cgsl.neura.bean;


import org.apache.struts.action.ActionForm;

/**
 * MasterExaminationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterExaminationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer examinationId;
	private String examinationDesc;
	private String examinationFlag;
	
	public Integer getExaminationId() {
		return examinationId;
	}
	public void setExaminationId(Integer examinationId) {
		this.examinationId = examinationId;
	}
	
	public String getExaminationDesc() {
		return examinationDesc;
	}
	public void setExaminationDesc(String examinationDesc) {
		this.examinationDesc = examinationDesc;
	}
	
	public String getExaminationFlag() {
		return examinationFlag;
	}
	public void setExaminationFlag(String examinationFlag) {
		this.examinationFlag = examinationFlag;
	}

}