package com.cgsl.neura.bean;

import java.util.Date;

/**
 * GrGiTpCancellationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class GrGiTpCancellationTbl implements java.io.Serializable {

	// Fields

	private String grGiTpCancellationId;
	private String documentId;
	private String reasonForCancellation;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public GrGiTpCancellationTbl() {
	}

	/** full constructor */
	public GrGiTpCancellationTbl(
			String reasonForCancellation, Date generatedDate,
			String generatedBy, Date generatedTime) {
		this.reasonForCancellation = reasonForCancellation;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public String getGrGiTpCancellationId() {
		return this.grGiTpCancellationId;
	}

	public void setGrGiTpCancellationId(String grGiTpCancellationId) {
		this.grGiTpCancellationId = grGiTpCancellationId;
	}

	public String getDocumentId() {
		return documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getReasonForCancellation() {
		return this.reasonForCancellation;
	}

	public void setReasonForCancellation(String reasonForCancellation) {
		this.reasonForCancellation = reasonForCancellation;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}