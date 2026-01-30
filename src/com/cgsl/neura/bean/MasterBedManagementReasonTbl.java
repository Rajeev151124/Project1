package com.cgsl.neura.bean;

/**
 * MasterBedManagementReasonTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBedManagementReasonTbl implements java.io.Serializable {

	// Fields

	private Integer reasonId;
	private String reasonDesc;
	private String process;

	// Constructors

	/** default constructor */
	public MasterBedManagementReasonTbl() {
	}

	/** full constructor */
	public MasterBedManagementReasonTbl(String reasonDesc, String process) {
		this.reasonDesc = reasonDesc;
		this.process = process;
	}

	// Property accessors

	public Integer getReasonId() {
		return this.reasonId;
	}

	public void setReasonId(Integer reasonId) {
		this.reasonId = reasonId;
	}

	public String getReasonDesc() {
		return this.reasonDesc;
	}

	public void setReasonDesc(String reasonDesc) {
		this.reasonDesc = reasonDesc;
	}

	public String getProcess() {
		return this.process;
	}

	public void setProcess(String process) {
		this.process = process;
	}

}