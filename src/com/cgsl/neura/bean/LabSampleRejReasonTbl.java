package com.cgsl.neura.bean;

/**
 * LabSampleRejReasonTbl entity. @author MyEclipse Persistence Tools
 */

public class LabSampleRejReasonTbl implements java.io.Serializable {

	// Fields

	private Integer rejectionId;
	private String rejectionCode;
	private String rejectionReason;



	// Property accessors

	public Integer getRejectionId() {
		return this.rejectionId;
	}

	public void setRejectionId(Integer rejectionId) {
		this.rejectionId = rejectionId;
	}

	public String getRejectionCode() {
		return this.rejectionCode;
	}

	public void setRejectionCode(String rejectionCode) {
		this.rejectionCode = rejectionCode;
	}

	public String getRejectionReason() {
		return this.rejectionReason;
	}

	public void setRejectionReason(String rejectionReason) {
		this.rejectionReason = rejectionReason;
	}

}