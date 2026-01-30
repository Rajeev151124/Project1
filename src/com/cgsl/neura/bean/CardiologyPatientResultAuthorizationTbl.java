package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * RadiologyPatientResultAuthorizationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CardiologyPatientResultAuthorizationTbl  extends ActionForm implements java.io.Serializable  {

	// Fields

	private String id;
	private CardiologyPatientResultTbl radiologyPatientResultTbl;
	private boolean isAuthorised;
	private String reasonDeAuthorised;
	private String finalComment;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	
	//added by venky for signature
	private UserProfilesTbl userProfilesTbl;

	// Constructors

	/** default constructor */
	public CardiologyPatientResultAuthorizationTbl() {
	}

	/** full constructor */
	public CardiologyPatientResultAuthorizationTbl(
			CardiologyPatientResultTbl radiologyPatientResultTbl,
			boolean isAuthorised, String reasonDeAuthorised, String finalComment,
			String generatedBy, Date generatedDate, Date generatedTime) {
		this.radiologyPatientResultTbl = radiologyPatientResultTbl;
		this.isAuthorised = isAuthorised;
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

	public CardiologyPatientResultTbl getRadiologyPatientResultTbl() {
		return this.radiologyPatientResultTbl;
	}

	public void setRadiologyPatientResultTbl(
			CardiologyPatientResultTbl radiologyPatientResultTbl) {
		this.radiologyPatientResultTbl = radiologyPatientResultTbl;
	}

	public boolean getIsAuthorised() {
		return this.isAuthorised;
	}

	public void setIsAuthorised(boolean isAuthorised) {
		this.isAuthorised = isAuthorised;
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

	public void setAuthorised(boolean isAuthorised) {
		this.isAuthorised = isAuthorised;
	}
	
	

}