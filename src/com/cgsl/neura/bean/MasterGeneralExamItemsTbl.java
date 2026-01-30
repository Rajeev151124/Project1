package com.cgsl.neura.bean;

/**
 * MasterGeneralExamItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterGeneralExamItemsTbl implements java.io.Serializable {

	// Fields

	private Integer generalExamItemsId;
	private MasterGeneralExaminationTbl masterGeneralExaminationTbl;
	private String generalExamItemsDesc;

	// Constructors

	/** default constructor */
	public MasterGeneralExamItemsTbl() {
	}

	/** minimal constructor */
	public MasterGeneralExamItemsTbl(Integer generalExamItemsId) {
		this.generalExamItemsId = generalExamItemsId;
	}

	/** full constructor */
	public MasterGeneralExamItemsTbl(Integer generalExamItemsId,
			MasterGeneralExaminationTbl masterGeneralExaminationTbl,
			String generalExamItemsDesc) {
		this.generalExamItemsId = generalExamItemsId;
		this.masterGeneralExaminationTbl = masterGeneralExaminationTbl;
		this.generalExamItemsDesc = generalExamItemsDesc;
	}

	// Property accessors

	public Integer getGeneralExamItemsId() {
		return this.generalExamItemsId;
	}

	public void setGeneralExamItemsId(Integer generalExamItemsId) {
		this.generalExamItemsId = generalExamItemsId;
	}

	public MasterGeneralExaminationTbl getMasterGeneralExaminationTbl() {
		return this.masterGeneralExaminationTbl;
	}

	public void setMasterGeneralExaminationTbl(
			MasterGeneralExaminationTbl masterGeneralExaminationTbl) {
		this.masterGeneralExaminationTbl = masterGeneralExaminationTbl;
	}

	public String getGeneralExamItemsDesc() {
		return this.generalExamItemsDesc;
	}

	public void setGeneralExamItemsDesc(String generalExamItemsDesc) {
		this.generalExamItemsDesc = generalExamItemsDesc;
	}

}