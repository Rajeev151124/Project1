package com.cgsl.neura.hrBean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * HrEmpRoasterDetailTbl entity. @author MyEclipse Persistence Tools
 */

public class HrEmpRoasterDetailTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer rosterDetailId;
	private HrEmpRoasterHeaderTbl hrEmpRoasterHeaderTbl;
	private MasterShiftTimingTbl masterShiftTimingTbl;
	private Integer dayId;
	private Date rosterDate;
	private String status;
	private Integer maxPatients;
	private String fTime;
	private String tTime;
	private Date rosterFromTime;
	private Date rosterToTime;
	private String availabilityStatus;
	private Date breakFromTime;
	private Date breakToTime;
	private String fullLeave;
	private String plToTime;
	private String plFromTime;
	private String rsnCancelSchEmp;
	private String empId;
	private Date generatedTime;
	private Date updatedDate;
	private String updatedBy;
	private Date updatedTime;
	private Date generatedDate;
	private String generatedBy;

	// Constructors

	/** default constructor */
	public HrEmpRoasterDetailTbl() {
	}

	/** minimal constructor */
	public HrEmpRoasterDetailTbl(Integer rosterDetailId, Integer dayId) {
		this.rosterDetailId = rosterDetailId;
		this.dayId = dayId;
	}

	// Property accessors

	public Integer getRosterDetailId() {
		return this.rosterDetailId;
	}

	public void setRosterDetailId(Integer rosterDetailId) {
		this.rosterDetailId = rosterDetailId;
	}

	public HrEmpRoasterHeaderTbl getHrEmpRoasterHeaderTbl() {
		return this.hrEmpRoasterHeaderTbl;
	}

	public void setHrEmpRoasterHeaderTbl(
			HrEmpRoasterHeaderTbl hrEmpRoasterHeaderTbl) {
		this.hrEmpRoasterHeaderTbl = hrEmpRoasterHeaderTbl;
	}
	
	public MasterShiftTimingTbl getMasterShiftTimingTbl() {
		return masterShiftTimingTbl;
	}

	public void setMasterShiftTimingTbl(MasterShiftTimingTbl masterShiftTimingTbl) {
		this.masterShiftTimingTbl = masterShiftTimingTbl;
	}
	
	public Integer getDayId() {
		return this.dayId;
	}

	public void setDayId(Integer dayId) {
		this.dayId = dayId;
	}

	public Date getRosterDate() {
		return this.rosterDate;
	}

	public void setRosterDate(Date rosterDate) {
		this.rosterDate = rosterDate;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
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
	
	public Date getRosterFromTime() {
		return this.rosterFromTime;
	}

	public void setRosterFromTime(Date rosterFromTime) {
		this.rosterFromTime = rosterFromTime;
	}

	public Date getRosterToTime() {
		return this.rosterToTime;
	}

	public void setRosterToTime(Date rosterToTime) {
		this.rosterToTime = rosterToTime;
	}

	public String getAvailabilityStatus() {
		return this.availabilityStatus;
	}

	public void setAvailabilityStatus(String availabilityStatus) {
		this.availabilityStatus = availabilityStatus;
	}

	public Date getBreakFromTime() {
		return this.breakFromTime;
	}

	public void setBreakFromTime(Date breakFromTime) {
		this.breakFromTime = breakFromTime;
	}

	public Date getBreakToTime() {
		return this.breakToTime;
	}

	public void setBreakToTime(Date breakToTime) {
		this.breakToTime = breakToTime;
	}

	public String getFullLeave() {
		return this.fullLeave;
	}

	public void setFullLeave(String fullLeave) {
		this.fullLeave = fullLeave;
	}

	public String getPlToTime() {
		return this.plToTime;
	}

	public void setPlToTime(String plToTime) {
		this.plToTime = plToTime;
	}

	public String getPlFromTime() {
		return this.plFromTime;
	}

	public void setPlFromTime(String plFromTime) {
		this.plFromTime = plFromTime;
	}

	public String getRsnCancelSchEmp() {
		return this.rsnCancelSchEmp;
	}

	public void setRsnCancelSchEmp(String rsnCancelSchEmp) {
		this.rsnCancelSchEmp = rsnCancelSchEmp;
	}

	
	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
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

}