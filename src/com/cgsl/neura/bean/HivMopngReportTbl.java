package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class HivMopngReportTbl extends ActionForm{
	private Integer hivReportId;
	private String reportingYear;
	private String rq1;
	private String cn1;
	private String rq2;
	private String cn2;
	private String rq3;
	private String cn3;
	private String rq4;
	private String cn4;
	private String rq5;
	private String cn5;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Integer locationId;
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public String getRq1() {
		return rq1;
	}
	public void setRq1(String rq1) {
		this.rq1 = rq1;
	}
	public String getCn1() {
		return cn1;
	}
	public void setCn1(String cn1) {
		this.cn1 = cn1;
	}
	public String getRq2() {
		return rq2;
	}
	public void setRq2(String rq2) {
		this.rq2 = rq2;
	}
	public String getCn2() {
		return cn2;
	}
	public void setCn2(String cn2) {
		this.cn2 = cn2;
	}
	public String getRq3() {
		return rq3;
	}
	public void setRq3(String rq3) {
		this.rq3 = rq3;
	}
	public String getCn3() {
		return cn3;
	}
	public void setCn3(String cn3) {
		this.cn3 = cn3;
	}
	public String getRq4() {
		return rq4;
	}
	public void setRq4(String rq4) {
		this.rq4 = rq4;
	}
	public String getCn4() {
		return cn4;
	}
	public void setCn4(String cn4) {
		this.cn4 = cn4;
	}
	public String getRq5() {
		return rq5;
	}
	public void setRq5(String rq5) {
		this.rq5 = rq5;
	}
	public String getCn5() {
		return cn5;
	}
	public void setCn5(String cn5) {
		this.cn5 = cn5;
	}
	public Integer getHivReportId() {
		return hivReportId;
	}
	public void setHivReportId(Integer hivReportId) {
		this.hivReportId = hivReportId;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getReportingYear() {
		return reportingYear;
	}
	public void setReportingYear(String reportingYear) {
		this.reportingYear = reportingYear;
	}

}
