package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class MedicalCertificateTbl extends ActionForm{
	//student medical certificate fields
	private Integer mcId;
	private String stdName;
	private MasterLocationTbl masterLocationTbl;
	private String rel;
	public String getRel() {
		return rel;
	}
	public void setRel(String rel) {
		this.rel = rel;
	}
	private String relName;
	private Date dob;
	private String idMark;
	private String reMark1;
	private String reMark2;
	private String reMark3;
	private String reMark4;
	private String bloodGroup;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	
	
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
	
	public Integer getMcId() {
		return mcId;
	}
	public void setMcId(Integer mcId) {
		this.mcId = mcId;
	}
	public String getStdName() {
		return stdName;
	}
	public void setStdName(String stdName) {
		this.stdName = stdName;
	}
	public String getRelName() {
		return relName;
	}
	public void setRelName(String relName) {
		this.relName = relName;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getIdMark() {
		return idMark;
	}
	public void setIdMark(String idMark) {
		this.idMark = idMark;
	}
	public String getReMark1() {
		return reMark1;
	}
	public void setReMark1(String reMark1) {
		this.reMark1 = reMark1;
	}
	public String getReMark2() {
		return reMark2;
	}
	public void setReMark2(String reMark2) {
		this.reMark2 = reMark2;
	}
	public String getReMark3() {
		return reMark3;
	}
	public void setReMark3(String reMark3) {
		this.reMark3 = reMark3;
	}
	public String getReMark4() {
		return reMark4;
	}
	public void setReMark4(String reMark4) {
		this.reMark4 = reMark4;
	}
	public String getBloodGroup() {
		return bloodGroup;
	}
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	
	
}
