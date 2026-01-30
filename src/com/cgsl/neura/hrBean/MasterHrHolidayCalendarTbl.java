package com.cgsl.neura.hrBean;


import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterHrHolidayCalendarTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterHrHolidayCalendarTbl extends ActionForm {

	// Fields

	private Long holidayId;
	private Date holidayDt;
	private String holidayDesc;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedTime;
	private String holidayCode;
	private String holidayDay;
	

	public Long getHolidayId() {
		return this.holidayId;
	}

	public void setHolidayId(Long holidayId) {
		this.holidayId = holidayId;
	}

	public Date getHolidayDt() {
		return this.holidayDt;
	}

	public void setHolidayDt(Date holidayDt) {
		this.holidayDt = holidayDt;
	}

	public String getHolidayDesc() {
		return this.holidayDesc;
	}

	public void setHolidayDesc(String holidayDesc) {
		this.holidayDesc = holidayDesc;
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

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public String getHolidayCode() {
		return this.holidayCode;
	}

	public void setHolidayCode(String holidayCode) {
		this.holidayCode = holidayCode;
	}

	public String getHolidayDay() {
		return holidayDay;
	}

	public void setHolidayDay(String holidayDay) {
		this.holidayDay = holidayDay;
	}

}