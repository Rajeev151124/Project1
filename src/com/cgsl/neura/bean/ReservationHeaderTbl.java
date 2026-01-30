package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * ReservationHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class ReservationHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String reservationId;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterMovementTypeTbl masterMovementTypeTbl;
	private MasterStoreTbl masterStoreTbl;
	private MasterLocationTbl masterLocationTblByLocationId;
	private MasterGlAccountTbl masterGlAccountTbl;
	private MasterLocationTbl masterLocationTblByReceivingLocationId;
	private Date baseLineDate;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public ReservationHeaderTbl() {
	}

	// Property accessors

	public String getReservationId() {
		return this.reservationId;
	}

	public void setReservationId(String reservationId) {
		this.reservationId = reservationId;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public MasterMovementTypeTbl getMasterMovementTypeTbl() {
		return this.masterMovementTypeTbl;
	}

	public void setMasterMovementTypeTbl(
			MasterMovementTypeTbl masterMovementTypeTbl) {
		this.masterMovementTypeTbl = masterMovementTypeTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public MasterLocationTbl getMasterLocationTblByLocationId() {
		return this.masterLocationTblByLocationId;
	}

	public void setMasterLocationTblByLocationId(
			MasterLocationTbl masterLocationTblByLocationId) {
		this.masterLocationTblByLocationId = masterLocationTblByLocationId;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public MasterLocationTbl getMasterLocationTblByReceivingLocationId() {
		return this.masterLocationTblByReceivingLocationId;
	}

	public void setMasterLocationTblByReceivingLocationId(
			MasterLocationTbl masterLocationTblByReceivingLocationId) {
		this.masterLocationTblByReceivingLocationId = masterLocationTblByReceivingLocationId;
	}

	public Date getBaseLineDate() {
		return this.baseLineDate;
	}

	public void setBaseLineDate(Date baseLineDate) {
		this.baseLineDate = baseLineDate;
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

}