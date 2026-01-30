package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatientAccessTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientAccessTbl implements java.io.Serializable {

	// Fields

	private Long patientAccessId;
	private UserProfilesTbl userProfilesTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private BookBedTbl bookBedTbl;
	private Date generatedTime;
	

	// Constructors

	/** default constructor */
	public PatientAccessTbl() {
	}

	/** full constructor */
	public PatientAccessTbl(UserProfilesTbl userProfilesTbl,
			TurnAroundConsTbl turnAroundConsTbl, Date generatedTime) {
		this.userProfilesTbl = userProfilesTbl;
		this.turnAroundConsTbl = turnAroundConsTbl;
		this.generatedTime = generatedTime;
	}


	// Property accessors

	public Long getPatientAccessId() {
		return this.patientAccessId;
	}

	public void setPatientAccessId(Long patientAccessId) {
		this.patientAccessId = patientAccessId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return this.turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public BookBedTbl getBookBedTbl() {
		return bookBedTbl;
	}

	public void setBookBedTbl(BookBedTbl bookBedTbl) {
		this.bookBedTbl = bookBedTbl;
	}

}