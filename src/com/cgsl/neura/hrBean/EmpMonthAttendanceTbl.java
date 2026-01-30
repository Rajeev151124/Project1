package com.cgsl.neura.hrBean;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * EmpMonthAttendanceTbl entity. @author MyEclipse Persistence Tools
 */

public class EmpMonthAttendanceTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private Integer empAttendanceId;
	private String firstName;
	private String middleName;
	private String lastName;
	private Double presentDays;
	private Double weekOff;
	private Double ph;
	private Double cl;
	private Double el;
	private Double sl;
	private Double ml;
	private Double lop;
	private Double absent;
	private Double totalWorkedDays;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private FormFile file;
	private String uploadDate;

	// Constructors
	/** default constructor */
	public EmpMonthAttendanceTbl() {
	}


	/** full constructor */
	public EmpMonthAttendanceTbl(String employeeId, String firstName,
			String middleName, String lastName, Double presentDays,
			Double weekOff, Double ph, Double cl, Double el, Double sl,Double ml,
			Double lop, Double absent, Double totalWorkedDays,
			Date generatedDate, Date generatedTime, String generatedBy,String uploadDate) {
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.presentDays = presentDays;
		this.weekOff = weekOff;
		this.ph = ph;
		this.cl = cl;
		this.el = el;
		this.sl = sl;
		this.ml = ml;
		this.lop = lop;
		this.absent = absent;
		this.totalWorkedDays = totalWorkedDays;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.generatedBy = generatedBy;
		this.uploadDate  = uploadDate;
	}

	// Property accessors
	public String getUploadDate() {
		return uploadDate;
	}
	public void setUploadDate(String uploadDate) {
		this.uploadDate = uploadDate;
	}
	public FormFile getFile() {
		return file;
	}
	public void setFile(FormFile file) {
		this.file = file;
	}
	public EmployeeProfDetailsTbl getEmployeeProfDetailsTbl() {
		return employeeProfDetailsTbl;
	}
	public void setEmployeeProfDetailsTbl(
			EmployeeProfDetailsTbl employeeProfDetailsTbl) {
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
	}
	public Integer getEmpAttendanceId() {
		return empAttendanceId;
	}
	public void setEmpAttendanceId(Integer empAttendanceId) {
		this.empAttendanceId = empAttendanceId;
	}
	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return this.middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Double getPresentDays() {
		return this.presentDays;
	}

	public void setPresentDays(Double presentDays) {
		this.presentDays = presentDays;
	}

	public Double getWeekOff() {
		return this.weekOff;
	}

	public void setWeekOff(Double weekOff) {
		this.weekOff = weekOff;
	}

	public Double getPh() {
		return this.ph;
	}

	public void setPh(Double ph) {
		this.ph = ph;
	}

	public Double getCl() {
		return this.cl;
	}

	public void setCl(Double cl) {
		this.cl = cl;
	}

	public Double getEl() {
		return this.el;
	}
	
	public void setMl(Double ml) {
		this.ml = ml;
	}

	public Double getMl() {
		return this.ml;
	}

	public void setEl(Double el) {
		this.el = el;
	}

	public Double getSl() {
		return this.sl;
	}

	public void setSl(Double sl) {
		this.sl = sl;
	}

	public Double getLop() {
		return this.lop;
	}

	public void setLop(Double lop) {
		this.lop = lop;
	}

	public Double getAbsent() {
		return this.absent;
	}

	public void setAbsent(Double absent) {
		this.absent = absent;
	}

	public Double getTotalWorkedDays() {
		return this.totalWorkedDays;
	}

	public void setTotalWorkedDays(Double totalWorkedDays) {
		this.totalWorkedDays = totalWorkedDays;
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

}