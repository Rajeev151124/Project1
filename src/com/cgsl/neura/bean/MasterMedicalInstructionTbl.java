package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;


public class MasterMedicalInstructionTbl extends ActionForm implements java.io.Serializable {

	private Integer medicalInstructionId;
	private String medicalInstructionCode;
	private String medicalInstructionDesc;
	private Date   generatedDate;
	private String generatedBy;
	private Date   updatedDate;
	private String updatedBy;
	private MasterLocationTbl masterLocationTbl;
	private String ipAddress;
	
	public Integer getMedicalInstructionId() {
		return medicalInstructionId;
	}
	public void setMedicalInstructionId(Integer medicalInstructionId) {
		this.medicalInstructionId = medicalInstructionId;
	}
	public String getMedicalInstructionCode() {
		return medicalInstructionCode;
	}
	public void setMedicalInstructionCode(String medicalInstructionCode) {
		this.medicalInstructionCode = medicalInstructionCode;
	}
	public String getMedicalInstructionDesc() {
		return medicalInstructionDesc;
	}
	public void setMedicalInstructionDesc(String medicalInstructionDesc) {
		this.medicalInstructionDesc = medicalInstructionDesc;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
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
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	
	
}