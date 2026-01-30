package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterContainerTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterContainerTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer containerTypeId;
	private String containerSpCode;
	private String containerTypeDesc;
	/*New Code adding*/
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;
	//private Set masterTestgroupTbls = new HashSet(0);
	//private Set masterTestTbls = new HashSet(0);
	public Integer getContainerTypeId() {
		return containerTypeId;
	}
	public void setContainerTypeId(Integer containerTypeId) {
		this.containerTypeId = containerTypeId;
	}
	public String getContainerSpCode() {
		return containerSpCode;
	}
	public void setContainerSpCode(String containerSpCode) {
		this.containerSpCode = containerSpCode;
	}
	public String getContainerTypeDesc() {
		return containerTypeDesc;
	}
	public void setContainerTypeDesc(String containerTypeDesc) {
		this.containerTypeDesc = containerTypeDesc;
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
	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	
	
}