package com.cgsl.neura.bean;

public class NuclearMedRejReasonTble implements java.io.Serializable {

	private Integer rejectionId;
	private String rejectionCode;
	private String rejectionReason;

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
