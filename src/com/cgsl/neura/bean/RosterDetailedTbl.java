package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * RosterDetailedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RosterDetailedTbl extends ActionForm implements java.io.Serializable {
	// Fields
	private Integer rosterDetailedId;
	private RosterHeaderTbl rosterHeaderTbl;
	private Integer dayId;
	private Date date;
	private Date fromTime;
	private Date toTime;
	private String status;
	private Integer maxPatients;
	private String fTime;
	private String tTime;
	private String availabilityStauts;
	private String isForceBookAllowed;
	private Date break1FromTime;
	private Date break2FromTime;
	private Date break3FromTime;
	private Date break1ToTime;
	private Date break2ToTime;
	private Date break3ToTime;
	private Long empId;
	private String fullLeave;
	private String plFromTime;
	private String plToTime;
	private RsnCancelSchDocTbl rsnCancelSchDocTbl;
	
	// Property accessors

	public Integer getRosterDetailedId() {
		return this.rosterDetailedId;
	}

	public void setRosterDetailedId(Integer rosterDetailedId) {
		this.rosterDetailedId = rosterDetailedId;
	}

	public RosterHeaderTbl getRosterHeaderTbl() {
		return this.rosterHeaderTbl;
	}

	public void setRosterHeaderTbl(RosterHeaderTbl rosterHeaderTbl) {
		this.rosterHeaderTbl = rosterHeaderTbl;
	}

	public Integer getDayId() {
		return this.dayId;
	}

	public void setDayId(Integer dayId) {
		this.dayId = dayId;
	}

	public Date getDate() {
		return this.date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public Date getFromTime() {
		return this.fromTime;
	}

	public void setFromTime(Date fromTime) {
		this.fromTime = fromTime;
	}

	public Date getToTime() {
		return this.toTime;
	}

	public void setToTime(Date toTime) {
		this.toTime = toTime;
	}	
	public Integer getMaxPatients() {
		return this.maxPatients;
	}

	public void setMaxPatients(Integer maxPatients) {
		this.maxPatients = maxPatients;
	}

	public String getFTime() {
		return fTime;
	}

	public void setFTime(String time) {
		fTime = time;
	}

	public String getTTime() {
		return tTime;
	}

	public void setTTime(String time) {
		tTime = time;
	}
	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAvailabilityStauts() {
		return availabilityStauts;
	}

	public void setAvailabilityStauts(String availabilityStauts) {
		this.availabilityStauts = availabilityStauts;
	}

	public String getIsForceBookAllowed() {
		return isForceBookAllowed;
	}

	public void setIsForceBookAllowed(String isForceBookAllowed) {
		this.isForceBookAllowed = isForceBookAllowed;
	}

	public Date getBreak1FromTime() {
		return break1FromTime;
	}

	public void setBreak1FromTime(Date break1FromTime) {
		this.break1FromTime = break1FromTime;
	}

	public Date getBreak2FromTime() {
		return break2FromTime;
	}

	public void setBreak2FromTime(Date break2FromTime) {
		this.break2FromTime = break2FromTime;
	}

	public Date getBreak3FromTime() {
		return break3FromTime;
	}

	public void setBreak3FromTime(Date break3FromTime) {
		this.break3FromTime = break3FromTime;
	}

	public Date getBreak1ToTime() {
		return break1ToTime;
	}

	public void setBreak1ToTime(Date break1ToTime) {
		this.break1ToTime = break1ToTime;
	}

	public Date getBreak2ToTime() {
		return break2ToTime;
	}

	public void setBreak2ToTime(Date break2ToTime) {
		this.break2ToTime = break2ToTime;
	}

	public Date getBreak3ToTime() {
		return break3ToTime;
	}

	public void setBreak3ToTime(Date break3ToTime) {
		this.break3ToTime = break3ToTime;
	}

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public String getFullLeave() {
		return fullLeave;
	}

	public void setFullLeave(String fullLeave) {
		this.fullLeave = fullLeave;
	}

	public String getPlFromTime() {
		return plFromTime;
	}

	public void setPlFromTime(String plFromTime) {
		this.plFromTime = plFromTime;
	}

	public String getPlToTime() {
		return plToTime;
	}

	public void setPlToTime(String plToTime) {
		this.plToTime = plToTime;
	}

	public RsnCancelSchDocTbl getRsnCancelSchDocTbl() {
		return rsnCancelSchDocTbl;
	}

	public void setRsnCancelSchDocTbl(RsnCancelSchDocTbl rsnCancelSchDocTbl) {
		this.rsnCancelSchDocTbl = rsnCancelSchDocTbl;
	}
	
	
}