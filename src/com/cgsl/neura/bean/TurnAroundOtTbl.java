package com.cgsl.neura.bean;

import java.util.Date;

/**
 * TurnAroundOtTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TurnAroundOtTbl implements java.io.Serializable {

	// Fields

	private Integer tatOtId;
	private OtWorklistTbl otWorklistTbl;
	private Date otInitiatedTat;
	private Date patArrivedTat;
	private Date nursingDocTat;
	private Date checkInOrTat;
	private Date checkOutOrTat;
	private Date checkOutRecoveryTat;
	private Date generatedDate;
	//For Report only
	private String bedName="";
	private String roomName="";

	// Constructors

	/** default constructor */
	public TurnAroundOtTbl() {
	}

	// Property accessors

	public Integer getTatOtId() {
		return this.tatOtId;
	}

	public void setTatOtId(Integer tatOtId) {
		this.tatOtId = tatOtId;
	}

	public OtWorklistTbl getOtWorklistTbl() {
		return otWorklistTbl;
	}

	public void setOtWorklistTbl(OtWorklistTbl otWorklistTbl) {
		this.otWorklistTbl = otWorklistTbl;
	}

	public Date getOtInitiatedTat() {
		return this.otInitiatedTat;
	}

	public void setOtInitiatedTat(Date otInitiatedTat) {
		this.otInitiatedTat = otInitiatedTat;
	}

	public Date getPatArrivedTat() {
		return this.patArrivedTat;
	}

	public void setPatArrivedTat(Date patArrivedTat) {
		this.patArrivedTat = patArrivedTat;
	}

	public Date getNursingDocTat() {
		return this.nursingDocTat;
	}

	public void setNursingDocTat(Date nursingDocTat) {
		this.nursingDocTat = nursingDocTat;
	}

	public Date getCheckInOrTat() {
		return this.checkInOrTat;
	}

	public void setCheckInOrTat(Date checkInOrTat) {
		this.checkInOrTat = checkInOrTat;
	}

	public Date getCheckOutOrTat() {
		return this.checkOutOrTat;
	}

	public void setCheckOutOrTat(Date checkOutOrTat) {
		this.checkOutOrTat = checkOutOrTat;
	}

	public Date getCheckOutRecoveryTat() {
		return this.checkOutRecoveryTat;
	}

	public void setCheckOutRecoveryTat(Date checkOutRecoveryTat) {
		this.checkOutRecoveryTat = checkOutRecoveryTat;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getBedName() {
		return bedName;
	}

	public void setBedName(String bedName) {
		this.bedName = bedName;
	}

	public String getRoomName() {
		return roomName;
	}

	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}
	
	
}