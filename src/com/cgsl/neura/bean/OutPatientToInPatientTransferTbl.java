package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;


/**
 * OutPatientToInPatientTransferTbl entity. @author MyEclipse Persistence Tools
 */

public class OutPatientToInPatientTransferTbl extends ActionForm {

	// Fields
	private static final long serialVersionUID = 1L;
	private Long transferId;
	private String patientId;
	private String patientFullName;
	private String opVisitId;
	private String ipVisitId;
	private MasterLocationTbl masterLocationTbl;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private MasterGenderTbl masterGenderTbl;
	private Date dob;
	private MasterDepartmentTbl masterDepartmentTbl;// Attending Doctor dept
	private byte opVitalFlag ;
	
	
	
	
	public MasterGenderTbl getMasterGenderTbl() {
		return masterGenderTbl;
	}
	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}
	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}
	public String getPatientFullName() {
		return patientFullName;
	}
	public void setPatientFullName(String patientFullName) {
		this.patientFullName = patientFullName;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public Long getTransferId() {
		return transferId;
	}
	public void setTransferId(Long transferId) {
		this.transferId = transferId;
	}
	public String getOpVisitId() {
		return opVisitId;
	}
	public void setOpVisitId(String opVisitId) {
		this.opVisitId = opVisitId;
	}
	public String getIpVisitId() {
		return ipVisitId;
	}
	public void setIpVisitId(String ipVisitId) {
		this.ipVisitId = ipVisitId;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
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
	public byte getOpVitalFlag() {
		return opVitalFlag;
	}
	public void setOpVitalFlag(byte opVitalFlag) {
		this.opVitalFlag = opVitalFlag;
	}
	

}