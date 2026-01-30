package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterFloorTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EntitleCatServiceMapTbl  extends ActionForm implements java.io.Serializable {
	

	private Integer entitleCatServiceMapId;
	private String entitleCatServiceMapCode;
	private String entitleCatServiceMapStatus;
	private String entCatPrimaryId;
	private String ipAddress;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDate;
	private Date updatedTime;
	private MasterLocationTbl masterLoctionTbl;
	private EntitleCatDefHeaderTbl entitleCatDefHeaderTbl;
	private MOServiceMapCodeMasterTbl moServiceMapCodeMasterTbl;
	private String rcfLocationDesc;
	
	public Integer getEntitleCatServiceMapId() {
		return entitleCatServiceMapId;
	}
	public void setEntitleCatServiceMapId(Integer entitleCatServiceMapId) {
		this.entitleCatServiceMapId = entitleCatServiceMapId;
	}
	public String getEntitleCatServiceMapCode() {
		return entitleCatServiceMapCode;
	}
	public void setEntitleCatServiceMapCode(String entitleCatServiceMapCode) {
		this.entitleCatServiceMapCode = entitleCatServiceMapCode;
	}
	public String getEntitleCatServiceMapStatus() {
		return entitleCatServiceMapStatus;
	}
	public void setEntitleCatServiceMapStatus(String entitleCatServiceMapStatus) {
		this.entitleCatServiceMapStatus = entitleCatServiceMapStatus;
	}
	public String getEntCatPrimaryId() {
		return entCatPrimaryId;
	}
	public void setEntCatPrimaryId(String entCatPrimaryId) {
		this.entCatPrimaryId = entCatPrimaryId;
	}
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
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
	public MasterLocationTbl getMasterLoctionTbl() {
		return masterLoctionTbl;
	}
	public void setMasterLoctionTbl(MasterLocationTbl masterLoctionTbl) {
		this.masterLoctionTbl = masterLoctionTbl;
	}
	public EntitleCatDefHeaderTbl getEntitleCatDefHeaderTbl() {
		return entitleCatDefHeaderTbl;
	}
	public void setEntitleCatDefHeaderTbl(
			EntitleCatDefHeaderTbl entitleCatDefHeaderTbl) {
		this.entitleCatDefHeaderTbl = entitleCatDefHeaderTbl;
	}
	public String getRcfLocationDesc() {
		return rcfLocationDesc;
	}
	public void setRcfLocationDesc(String rcfLocationDesc) {
		this.rcfLocationDesc = rcfLocationDesc;
	}
	public MOServiceMapCodeMasterTbl getMoServiceMapCodeMasterTbl() {
		return moServiceMapCodeMasterTbl;
	}
	public void setMoServiceMapCodeMasterTbl(
			MOServiceMapCodeMasterTbl moServiceMapCodeMasterTbl) {
		this.moServiceMapCodeMasterTbl = moServiceMapCodeMasterTbl;
	}
	
	
	
}