package com.cgsl.neura.bean;

import java.util.Date;

/**
 * CounsellingProceduresTbl entity. @author MyEclipse Persistence Tools
 */

public class CounsellingProceduresTbl implements java.io.Serializable {

	// Fields

	private Integer counsellingProceduresId;
	private MedicalCounsellingTbl medicalCounsellingTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private SurgicalPackageTbl surgicalPackageTbl;
	private SurgicalNonPackageTbl surgicalNonPackageTbl;
	private Double price;
	private String generatedBy;
	private Date generatedDate;
	private String captureFrom;

	// Constructors

	/** default constructor */
	public CounsellingProceduresTbl() {
	}


	// Property accessors

	public Integer getCounsellingProceduresId() {
		return this.counsellingProceduresId;
	}

	public void setCounsellingProceduresId(Integer counsellingProceduresId) {
		this.counsellingProceduresId = counsellingProceduresId;
	}

	public MedicalCounsellingTbl getMedicalCounsellingTbl() {
		return this.medicalCounsellingTbl;
	}

	public void setMedicalCounsellingTbl(
			MedicalCounsellingTbl medicalCounsellingTbl) {
		this.medicalCounsellingTbl = medicalCounsellingTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public SurgicalPackageTbl getSurgicalPackageTbl() {
		return this.surgicalPackageTbl;
	}

	public void setSurgicalPackageTbl(SurgicalPackageTbl surgicalPackageTbl) {
		this.surgicalPackageTbl = surgicalPackageTbl;
	}

	public SurgicalNonPackageTbl getSurgicalNonPackageTbl() {
		return this.surgicalNonPackageTbl;
	}

	public void setSurgicalNonPackageTbl(
			SurgicalNonPackageTbl surgicalNonPackageTbl) {
		this.surgicalNonPackageTbl = surgicalNonPackageTbl;
	}

	public Double getPrice() {
		return this.price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

}