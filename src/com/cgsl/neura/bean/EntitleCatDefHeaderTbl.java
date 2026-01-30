package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterLocationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EntitleCatDefHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer entCatDefHeaderId;
	private String entCatPrimayId;
    private String catDesc;
    private String catStatus;
    private String categoryFor;
    private String catEntitle;
    private String rcfLocationDesc;
    private Date generatedDate;
    private Date generatedTime;
    private String generatedBy;
    private Date updatedDate;
    private Date updatedTime;
    private String updatedBy;
    private Byte categoryFlag;
    
    private MasterLocationTbl masterLocationTbl;
	private String ipAddress;
	
	public Integer getEntCatDefHeaderId() {
		return entCatDefHeaderId;
	}
	public void setEntCatDefHeaderId(Integer entCatDefHeaderId) {
		this.entCatDefHeaderId = entCatDefHeaderId;
	}
	public String getCatDesc() {
		return catDesc;
	}
	public void setCatDesc(String catDesc) {
		this.catDesc = catDesc;
	}
	public String getCatStatus() {
		return catStatus;
	}
	public void setCatStatus(String catStatus) {
		this.catStatus = catStatus;
	}
	public String getCategoryFor() {
		return categoryFor;
	}
	public void setCategoryFor(String categoryFor) {
		this.categoryFor = categoryFor;
	}
	public String getCatEntitle() {
		return catEntitle;
	}
	public void setCatEntitle(String catEntitle) {
		this.catEntitle = catEntitle;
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
	public Date getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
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
	public String getEntCatPrimayId() {
		return entCatPrimayId;
	}
	public void setEntCatPrimayId(String entCatPrimayId) {
		this.entCatPrimayId = entCatPrimayId;
	}
	public String getRcfLocationDesc() {
		return rcfLocationDesc;
	}
	public void setRcfLocationDesc(String rcfLocationDesc) {
		this.rcfLocationDesc = rcfLocationDesc;
	}
	public Byte getCategoryFlag() {
		return categoryFlag;
	}
	public void setCategoryFlag(Byte categoryFlag) {
		this.categoryFlag = categoryFlag;
	}
	
}