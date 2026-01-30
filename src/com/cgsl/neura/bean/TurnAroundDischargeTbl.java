package com.cgsl.neura.bean;

import java.util.Date;

/**
 * TurnAroundDischargeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TurnAroundDischargeTbl implements java.io.Serializable {

	// Fields

	private Long turnAroundDischargeId;
	private UserProfilesTbl userProfilesTbl;
	private MedicalDischargeDetailsTbl medicalDischargeDetailsTbl;
	private String status;
	private Date generatedDate;
	private Date generatedTime;
	private DischargeSummaryNewTbl dischargeSummaryNewTbl;

	// Constructors

	/** default constructor */
	public TurnAroundDischargeTbl() {
	}

	public DischargeSummaryNewTbl getDischargeSummaryNewTbl() {
		return dischargeSummaryNewTbl;
	}

	public void setDischargeSummaryNewTbl(
			DischargeSummaryNewTbl dischargeSummaryNewTbl) {
		this.dischargeSummaryNewTbl = dischargeSummaryNewTbl;
	}

	/** full constructor */
	public TurnAroundDischargeTbl(UserProfilesTbl userProfilesTbl,
			DischargeSummaryNewTbl dischargeSummaryNewTbl,
			String status, Date generatedDate, Date generatedTime) {
		this.userProfilesTbl = userProfilesTbl;
		this.dischargeSummaryNewTbl=dischargeSummaryNewTbl;
		this.status = status;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}
	
	/** full constructor */
	public TurnAroundDischargeTbl(UserProfilesTbl userProfilesTbl,
			MedicalDischargeDetailsTbl medicalDischargeDetailsTbl,
			String status, Date generatedDate, Date generatedTime) {
		this.userProfilesTbl = userProfilesTbl;
		this.medicalDischargeDetailsTbl = medicalDischargeDetailsTbl;
		this.status = status;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public Long getTurnAroundDischargeId() {
		return this.turnAroundDischargeId;
	}

	public void setTurnAroundDischargeId(Long turnAroundDischargeId) {
		this.turnAroundDischargeId = turnAroundDischargeId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public MedicalDischargeDetailsTbl getMedicalDischargeDetailsTbl() {
		return this.medicalDischargeDetailsTbl;
	}

	public void setMedicalDischargeDetailsTbl(
			MedicalDischargeDetailsTbl medicalDischargeDetailsTbl) {
		this.medicalDischargeDetailsTbl = medicalDischargeDetailsTbl;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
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

}