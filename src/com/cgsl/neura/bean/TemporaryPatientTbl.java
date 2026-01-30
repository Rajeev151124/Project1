package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

import com.sun.enterprise.util.StringUtils;

/**
 * TemporaryPatientTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TemporaryPatientTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String tempPatientId;
	private MasterGenderTbl masterGenderTbl;
	private String tempPatientName;
	private String estimatedAge;
	private Date tempDob;
	private String tempMobileNo;
	private String tempContactNo;
	private String tempGeneratedBy;
	private Date tempGeneratedDate;
	private Byte convertedFlag;

	// Constructors

	/** default constructor */
	public TemporaryPatientTbl() {
	}

	/** minimal constructor */
	public TemporaryPatientTbl(String tempPatientId) {
		this.tempPatientId = tempPatientId;
	}


	// Property accessors
	
	

	public String getTempPatientId() {
		return this.tempPatientId;
	}

	public String getEstimatedAge() {
		return estimatedAge;
	}

	public void setEstimatedAge(String estimatedAge) {
		this.estimatedAge = estimatedAge;
	}

	public void setTempPatientId(String tempPatientId) {
		this.tempPatientId = tempPatientId;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return this.masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public String getTempPatientName() {
		return this.tempPatientName;
	}

	public void setTempPatientName(String tempPatientName) {
		this.tempPatientName =	StringUtils.UpperCaseFirstLetter(tempPatientName);
	}

	public Date getTempDob() {
		return this.tempDob;
	}

	public void setTempDob(Date tempDob) {
		this.tempDob = tempDob;
	}

	public String getTempGeneratedBy() {
		return tempGeneratedBy;
	}

	public void setTempGeneratedBy(String tempGeneratedBy) {
		this.tempGeneratedBy = tempGeneratedBy;
	}

	public Date getTempGeneratedDate() {
		return this.tempGeneratedDate;
	}

	public void setTempGeneratedDate(Date tempGeneratedDate) {
		this.tempGeneratedDate = tempGeneratedDate;
	}

	public String getTempMobileNo() {
		return tempMobileNo;
	}

	public void setTempMobileNo(String tempMobileNo) {
		this.tempMobileNo = tempMobileNo;
	}

	public String getTempContactNo() {
		return tempContactNo;
	}

	public void setTempContactNo(String tempContactNo) {
		this.tempContactNo = tempContactNo;
	}

	public Byte getConvertedFlag() {
		return convertedFlag;
	}

	public void setConvertedFlag(Byte convertedFlag) {
		this.convertedFlag = convertedFlag;
	}

}