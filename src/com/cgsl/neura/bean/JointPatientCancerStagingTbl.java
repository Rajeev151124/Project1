package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class JointPatientCancerStagingTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer jointCancerStagingId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private PatientJointClinicTbl patientJointClinicTbl;
	private String ct;	
	private String cn;	
	private String cm;	
	private String yt;	
	private String yn;	
	private String ym;	
	private String pt;	
	private String pn;	
	private String pm;
	private String ypt;	
	private String ypn;	
	private String ypm;
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	private Integer clinicalStaging;	
	private Integer postTreatmentStaging;	
	private Integer pathologyStaging;	
	
	public Integer getJointCancerStagingId() {
		return jointCancerStagingId;
	}
	public void setJointCancerStagingId(Integer jointCancerStagingId) {
		this.jointCancerStagingId = jointCancerStagingId;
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
	public String getCt() {
		return ct;
	}
	public void setCt(String ct) {
		this.ct = ct;
	}
	public String getCn() {
		return cn;
	}
	public void setCn(String cn) {
		this.cn = cn;
	}
	public String getCm() {
		return cm;
	}
	public void setCm(String cm) {
		this.cm = cm;
	}
	public String getYt() {
		return yt;
	}
	public void setYt(String yt) {
		this.yt = yt;
	}
	public String getYn() {
		return yn;
	}
	public void setYn(String yn) {
		this.yn = yn;
	}
	public String getYm() {
		return ym;
	}
	public void setYm(String ym) {
		this.ym = ym;
	}
	public String getPt() {
		return pt;
	}
	public void setPt(String pt) {
		this.pt = pt;
	}
	public String getPn() {
		return pn;
	}
	public void setPn(String pn) {
		this.pn = pn;
	}
	public String getPm() {
		return pm;
	}
	public void setPm(String pm) {
		this.pm = pm;
	}
	public String getYpt() {
		return ypt;
	}
	public void setYpt(String ypt) {
		this.ypt = ypt;
	}
	public String getYpn() {
		return ypn;
	}
	public void setYpn(String ypn) {
		this.ypn = ypn;
	}
	public String getYpm() {
		return ypm;
	}
	public void setYpm(String ypm) {
		this.ypm = ypm;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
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
	public PatientJointClinicTbl getPatientJointClinicTbl() {
		return patientJointClinicTbl;
	}
	public void setPatientJointClinicTbl(PatientJointClinicTbl patientJointClinicTbl) {
		this.patientJointClinicTbl = patientJointClinicTbl;
	}
	public Integer getClinicalStaging() {
		return clinicalStaging;
	}
	public void setClinicalStaging(Integer clinicalStaging) {
		this.clinicalStaging = clinicalStaging;
	}
	public Integer getPostTreatmentStaging() {
		return postTreatmentStaging;
	}
	public void setPostTreatmentStaging(Integer postTreatmentStaging) {
		this.postTreatmentStaging = postTreatmentStaging;
	}
	public Integer getPathologyStaging() {
		return pathologyStaging;
	}
	public void setPathologyStaging(Integer pathologyStaging) {
		this.pathologyStaging = pathologyStaging;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}