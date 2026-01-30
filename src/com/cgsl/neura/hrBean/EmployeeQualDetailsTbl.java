package com.cgsl.neura.hrBean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TreeSet;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * EmployeeQualDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class EmployeeQualDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long employeeQualId;
	private EmployeeProfDetailsTbl masterEmpProfDtsTbl;
	private MasterHrEducationTypeTbl masterHrEduTypeTbl;
	private String employeeName;
	private Date fromDate;
	private Date toDate;
	private String collegeName;
	private String certificate;
	private String percentageGrade;
	private byte[] qualUploadFiles;
	private String imagePath;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private FormFile file;
	//For documents upload
	private HashMap formFiles1 = new HashMap();
	
	public HashMap getUploads(){
		return this.formFiles1;
	}
	public void setUploads(int iIndex, FormFile formFile){
		this.formFiles1.put(String.valueOf(iIndex),formFile);
	}

	// Constructors

	/** default constructor */
	public EmployeeQualDetailsTbl() {
	}

	/** minimal constructor */
	public EmployeeQualDetailsTbl(Long employeeQualId) {
		this.employeeQualId = employeeQualId;
	}

	// Property accessors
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

	public Long getEmployeeQualId() {
		return this.employeeQualId;
	}

	public void setEmployeeQualId(Long employeeQualId) {
		this.employeeQualId = employeeQualId;
	}

	public EmployeeProfDetailsTbl getMasterEmpProfDtsTbl() {
		return masterEmpProfDtsTbl;
	}

	public void setMasterEmpProfDtsTbl(EmployeeProfDetailsTbl masterEmpProfDtsTbl) {
		this.masterEmpProfDtsTbl = masterEmpProfDtsTbl;
	}

	public String getEmployeeName() {
		return this.employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public MasterHrEducationTypeTbl getMasterHrEduTypeTbl() {
		return masterHrEduTypeTbl;
	}
	public void setMasterHrEduTypeTbl(MasterHrEducationTypeTbl masterHrEduTypeTbl) {
		this.masterHrEduTypeTbl = masterHrEduTypeTbl;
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

	public String getCollegeName() {
		return this.collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public String getCertificate() {
		return this.certificate;
	}

	public void setCertificate(String certificate) {
		this.certificate = certificate;
	}

	public String getPercentageGrade() {
		return this.percentageGrade;
	}

	public void setPercentageGrade(String percentageGrade) {
		this.percentageGrade = percentageGrade;
	}

	public byte[] getQualUploadFiles() {
		return this.qualUploadFiles;
	}

	public void setQualUploadFiles(byte[] qualUploadFiles) {
		this.qualUploadFiles = qualUploadFiles;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}

}