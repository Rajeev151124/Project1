package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterLocationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class FABLocationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String fabNo;
    private String fabLocation;
    private Date generatedDate;
    private MasterLocationTbl masterLocationTbl;
    private String generatedBy;
    private Date updatedDate;
    private String updatedBy;
	
    
	public String getFabNo() {
		return fabNo;
	}
	public void setFabNo(String fabNo) {
		this.fabNo = fabNo;
	}
	public String getFabLocation() {
		return fabLocation;
	}
	public void setFabLocation(String fabLocation) {
		this.fabLocation = fabLocation;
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
    
    
}