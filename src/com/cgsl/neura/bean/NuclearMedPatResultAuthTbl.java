package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * NuclearMedPatResultAuthTbl entity. @author MyEclipse Persistence Tools
 */

public class NuclearMedPatResultAuthTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String id;
	private NuclearMedPatientResultTbl nuclearMedPatientResultTbl;
	private boolean authorised;
	private String reasonDeAuthorised;
	private String finalComment;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private UserProfilesTbl userProfilesTbl;

	// Constructors

	/** default constructor */
	public NuclearMedPatResultAuthTbl() {
	}

	/** minimal constructor */
	public NuclearMedPatResultAuthTbl(String id) {
		this.id = id;
	}

	/** full constructor */
	public NuclearMedPatResultAuthTbl(String id,
			NuclearMedPatientResultTbl nuclearMedPatientResultTbl,
			boolean isAuthorised, String reasonDeAuthorised, String finalComment,
			String generatedBy, Date generatedDate, Date generatedTime) {
		this.id = id;
		this.nuclearMedPatientResultTbl = nuclearMedPatientResultTbl;
		this.authorised = isAuthorised;
		this.reasonDeAuthorised = reasonDeAuthorised;
		this.finalComment = finalComment;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public NuclearMedPatientResultTbl getNuclearMedPatientResultTbl() {
		return this.nuclearMedPatientResultTbl;
	}

	public void setNuclearMedPatientResultTbl(
			NuclearMedPatientResultTbl nuclearMedPatientResultTbl) {
		this.nuclearMedPatientResultTbl = nuclearMedPatientResultTbl;
	}

	
	public boolean isAuthorised() {
		return authorised;
	}

	public void setAuthorised(boolean authorised) {
		this.authorised = authorised;
	}

	public String getReasonDeAuthorised() {
		return this.reasonDeAuthorised;
	}

	public void setReasonDeAuthorised(String reasonDeAuthorised) {
		this.reasonDeAuthorised = reasonDeAuthorised;
	}

	public String getFinalComment() {
		return this.finalComment;
	}

	public void setFinalComment(String finalComment) {
		this.finalComment = finalComment;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	
}