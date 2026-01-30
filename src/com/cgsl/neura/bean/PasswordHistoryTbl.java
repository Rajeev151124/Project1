package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PasswordHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PasswordHistoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer historyId;
	private UserProfilesTbl userProfilesTblByUserId;
	private UserProfilesTbl userProfilesTblByUpdatedBy;
	private String password;
	private Date updatedDate;

	// Constructors

	/** default constructor */
	public PasswordHistoryTbl() {
	}

	/** full constructor */
	public PasswordHistoryTbl(UserProfilesTbl userProfilesTblByUserId,
			UserProfilesTbl userProfilesTblByUpdatedBy, String password,
			Date updatedDate) {
		this.userProfilesTblByUserId = userProfilesTblByUserId;
		this.userProfilesTblByUpdatedBy = userProfilesTblByUpdatedBy;
		this.password = password;
		this.updatedDate = updatedDate;
	}

	// Property accessors

	public Integer getHistoryId() {
		return this.historyId;
	}

	public void setHistoryId(Integer historyId) {
		this.historyId = historyId;
	}

	public UserProfilesTbl getUserProfilesTblByUserId() {
		return this.userProfilesTblByUserId;
	}

	public void setUserProfilesTblByUserId(
			UserProfilesTbl userProfilesTblByUserId) {
		this.userProfilesTblByUserId = userProfilesTblByUserId;
	}

	public UserProfilesTbl getUserProfilesTblByUpdatedBy() {
		return this.userProfilesTblByUpdatedBy;
	}

	public void setUserProfilesTblByUpdatedBy(
			UserProfilesTbl userProfilesTblByUpdatedBy) {
		this.userProfilesTblByUpdatedBy = userProfilesTblByUpdatedBy;
	}

	public String getPassword() {
		return this.password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

}