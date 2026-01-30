package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterMethodologySpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMethodologySpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer methodologySpId;
	private String methodologySpCode;
	private String methodologySpDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDatetime;
	
	public Integer getMethodologySpId() {
		return methodologySpId;
	}
	public void setMethodologySpId(Integer methodologySpId) {
		this.methodologySpId = methodologySpId;
	}
	public String getMethodologySpCode() {
		return methodologySpCode;
	}
	public void setMethodologySpCode(String methodologySpCode) {
		this.methodologySpCode = methodologySpCode;
	}
	public String getMethodologySpDesc() {
		return methodologySpDesc;
	}
	public void setMethodologySpDesc(String methodologySpDesc) {
		this.methodologySpDesc = methodologySpDesc;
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
	public Date getUpdatedDatetime() {
		return updatedDatetime;
	}
	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}
	
	

}