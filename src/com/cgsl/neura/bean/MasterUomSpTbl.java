package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterUomSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterUomSpTbl extends ActionForm  {

	// Fields
	private Integer uomSpId;
	private String uomSpCode;
	private String uomSpDesc;
	//private Set msMatServiceHeaderSpTbls = new HashSet(0);
	
	//new code
	
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	//private Set masterTestTbls = new HashSet(0);
	//private Set msMatServiceHeaderSpTbls = new HashSet(0);

	// Property accessors

	public String getUomSpCode() {
		return this.uomSpCode;
	}

	public void setUomSpCode(String uomSpCode) {
		this.uomSpCode = uomSpCode;
	}

	public String getUomSpDesc() {
		return this.uomSpDesc;
	}

	public void setUomSpDesc(String uomSpDesc) {
		this.uomSpDesc = uomSpDesc;
	}
	
	//new code
	
	public Integer getUomSpId() {
		return uomSpId;
	}

	public void setUomSpId(Integer uomSpId) {
		this.uomSpId = uomSpId;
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

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
}