package com.cgsl.neura.hrBean;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.HashMap;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * EmployeeExpDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class EmployeeExpDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long employeeExpId;
	private EmployeeProfDetailsTbl masterEmpProfDtsTbl;
	private String employeeName;
	private String industry;
	private String employer;
	private Date fromDate;
	private Date toDate;
	private String industryName;
	private String jobPost;
	private String tempPermanent;
	private byte[] expUploadFiles;
	private String imagePath;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	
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
	public EmployeeExpDetailsTbl() {
	}

	/** minimal constructor */
	public EmployeeExpDetailsTbl(Long employeeExpId) {
		this.employeeExpId = employeeExpId;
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

	public Long getEmployeeExpId() {
		return this.employeeExpId;
	}

	public void setEmployeeExpId(Long employeeExpId) {
		this.employeeExpId = employeeExpId;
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

	public String getIndustry() {
		return this.industry;
	}

	public void setIndustry(String industry) {
		this.industry = industry;
	}

	public String getEmployer() {
		return this.employer;
	}

	public void setEmployer(String employer) {
		this.employer = employer;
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

	public String getIndustryName() {
		return this.industryName;
	}

	public void setIndustryName(String industryName) {
		this.industryName = industryName;
	}

	public String getJobPost() {
		return this.jobPost;
	}

	public void setJobPost(String jobPost) {
		this.jobPost = jobPost;
	}

	public String getTempPermanent() {
		return this.tempPermanent;
	}

	public void setTempPermanent(String tempPermanent) {
		this.tempPermanent = tempPermanent;
	}

	public byte[] getExpUploadFiles() {
		return this.expUploadFiles;
	}

	public void setExpUploadFiles(byte[] expUploadFiles) {
		this.expUploadFiles = expUploadFiles;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

}