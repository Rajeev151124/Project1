package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterPastMedicalSurgicalHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPastMedicalSurgicalHistoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer pastMedicalSurgicalHistoryId;
	private String pastMedicalSurgicalHistoryDesc;

	// Constructors

	/** default constructor */
	public MasterPastMedicalSurgicalHistoryTbl() {
	}

	/** full constructor */
	public MasterPastMedicalSurgicalHistoryTbl(
			String pastMedicalSurgicalHistoryDesc) {
		this.pastMedicalSurgicalHistoryDesc = pastMedicalSurgicalHistoryDesc;
	}

	// Property accessors

	public Integer getPastMedicalSurgicalHistoryId() {
		return this.pastMedicalSurgicalHistoryId;
	}

	public void setPastMedicalSurgicalHistoryId(
			Integer pastMedicalSurgicalHistoryId) {
		this.pastMedicalSurgicalHistoryId = pastMedicalSurgicalHistoryId;
	}

	public String getPastMedicalSurgicalHistoryDesc() {
		return this.pastMedicalSurgicalHistoryDesc;
	}

	public void setPastMedicalSurgicalHistoryDesc(
			String pastMedicalSurgicalHistoryDesc) {
		this.pastMedicalSurgicalHistoryDesc = pastMedicalSurgicalHistoryDesc;
	}

}