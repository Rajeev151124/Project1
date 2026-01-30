package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * RosterHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RosterHeaderTbl extends ActionForm implements java.io.Serializable {

	private static final long serialVersionUID = -6920997608656677632L;
	private String rosterId;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterActivityAreaTbl masterActivityAreaTbl;
	private MasterEmpTypeTbl masterEmpTypeTbl;
	private MasterWardTbl masterWardTbl;
	private Date fromDate;
	private EmpDetailsTbl empDetailsTbl;
	private Date toDate;
	private Date fromTime;
	private Date toTime;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private Integer maxPatients;
	private Set rosterDetailedTbls = new HashSet(0);
	Date date;
	private String date1;	
	private Date updatedDate;
	private String updatedBy;

	// Constructors

	public Date getDate() {
		return date;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getDate1() {
		return date1;
	}

	public void setDate1(String date1) {
		this.date1 = date1;
	}

	/** default constructor */
	public RosterHeaderTbl() {
	}

	/** full constructor */
	public RosterHeaderTbl(MasterDepartmentTbl masterDepartmentTbl,
			MasterActivityAreaTbl masterActivityAreaTbl,
			MasterEmpTypeTbl masterEmpTypeTbl, MasterWardTbl masterWardTbl,
			EmpDetailsTbl empDetailsTbl, Date fromDate, Date toDate,
			Date fromTime, Date toTime, Date generatedDate, Date generatedTime,
			String generatedBy, Integer maxPatients, Set rosterDetailedTbls) {
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterActivityAreaTbl = masterActivityAreaTbl;
		this.masterEmpTypeTbl = masterEmpTypeTbl;
		this.masterWardTbl = masterWardTbl;
		this.empDetailsTbl = empDetailsTbl;
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.fromTime = fromTime;
		this.toTime = toTime;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.generatedBy = generatedBy;
		this.maxPatients = maxPatients;
		this.rosterDetailedTbls = rosterDetailedTbls;
	}

	// Property accessors

	public String getRosterId() {
		return this.rosterId;
	}

	public void setRosterId(String rosterId) {
		this.rosterId = rosterId;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterActivityAreaTbl getMasterActivityAreaTbl() {
		return this.masterActivityAreaTbl;
	}

	public void setMasterActivityAreaTbl(
			MasterActivityAreaTbl masterActivityAreaTbl) {
		this.masterActivityAreaTbl = masterActivityAreaTbl;
	}

	public MasterEmpTypeTbl getMasterEmpTypeTbl() {
		return this.masterEmpTypeTbl;
	}

	public void setMasterEmpTypeTbl(MasterEmpTypeTbl masterEmpTypeTbl) {
		this.masterEmpTypeTbl = masterEmpTypeTbl;
	}

	public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public Date getFromDate() {
		return this.fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return this.toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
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

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Integer getMaxPatients() {
		return this.maxPatients;
	}

	public void setMaxPatients(Integer maxPatients) {
		this.maxPatients = maxPatients;
	}

	public Set getRosterDetailedTbls() {
		return this.rosterDetailedTbls;
	}

	public void setRosterDetailedTbls(Set rosterDetailedTbls) {
		this.rosterDetailedTbls = rosterDetailedTbls;
	}

}