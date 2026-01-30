package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

import java.util.Date;

/**
 * StoreAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class StoreUserAssignTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer storeUserAssignmentId;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	private UserProfilesTbl userProfilesTbl;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date updatedDate;
	private String ipAddress;

	// Property accessors
	
	public Integer getStoreUserAssignmentId() {
		return storeUserAssignmentId;
	}
	public void setStoreUserAssignmentId(Integer storeUserAssignmentId) {
		this.storeUserAssignmentId = storeUserAssignmentId;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public MasterStoreTbl getMasterStoreTbl() {
		return masterStoreTbl;
	}
	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}
	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}
	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}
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
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
    

}