package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AtidhiDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class OrganPatHrtHistoryTbl extends ActionForm{

	// Fields

	private Integer patienthrthistoryid;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String hormone;
	private Date from;
	private Date to;
	private String routeofadmin;
	private String forindexcancer;
	private String others;
	
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	public Integer getPatienthrthistoryid() {
		return patienthrthistoryid;
	}
	public void setPatienthrthistoryid(Integer patienthrthistoryid) {
		this.patienthrthistoryid = patienthrthistoryid;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	public String getHormone() {
		return hormone;
	}
	public void setHormone(String hormone) {
		this.hormone = hormone;
	}
	public Date getFrom() {
		return from;
	}
	public void setFrom(Date from) {
		this.from = from;
	}
	public Date getTo() {
		return to;
	}
	public void setTo(Date to) {
		this.to = to;
	}
	public String getRouteofadmin() {
		return routeofadmin;
	}
	public void setRouteofadmin(String routeofadmin) {
		this.routeofadmin = routeofadmin;
	}
	public String getForindexcancer() {
		return forindexcancer;
	}
	public void setForindexcancer(String forindexcancer) {
		this.forindexcancer = forindexcancer;
	}
	public String getOthers() {
		return others;
	}
	public void setOthers(String others) {
		this.others = others;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	
	
	
	
	
}