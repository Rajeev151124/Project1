package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterRosExaminationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterRosExaminationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer examinationId;
	private MasterReviewSystemsTbl masterReviewSystemsTbl;
	private String examinationDesc;

	// Constructors

	/** default constructor */
	public MasterRosExaminationTbl() {
	}

	/** full constructor */
	public MasterRosExaminationTbl(
			MasterReviewSystemsTbl masterReviewSystemsTbl,
			String examinationDesc) {
		this.masterReviewSystemsTbl = masterReviewSystemsTbl;
		this.examinationDesc = examinationDesc;
	}

	// Property accessors

	public Integer getExaminationId() {
		return this.examinationId;
	}

	public void setExaminationId(Integer examinationId) {
		this.examinationId = examinationId;
	}

	public MasterReviewSystemsTbl getMasterReviewSystemsTbl() {
		return this.masterReviewSystemsTbl;
	}

	public void setMasterReviewSystemsTbl(
			MasterReviewSystemsTbl masterReviewSystemsTbl) {
		this.masterReviewSystemsTbl = masterReviewSystemsTbl;
	}

	public String getExaminationDesc() {
		return this.examinationDesc;
	}

	public void setExaminationDesc(String examinationDesc) {
		this.examinationDesc = examinationDesc;
	}

}