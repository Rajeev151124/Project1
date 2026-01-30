package com.cgsl.neura.bean;

import java.util.Date;

/**
 * LoginScrollTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LoginScrollTbl implements java.io.Serializable {

	// Fields

	private Long loginScrollId;
	private UserProfilesTbl userProfilesTbl;
	private Date checkIn;
	private Date checkOut;
	private String generatedBy;
	private Date generatedDate;
	private String ipUsername;
	private String ipAddress;

	// Constructors

	/** default constructor */
	public LoginScrollTbl() {
	}

	/** full constructor */
	public LoginScrollTbl(UserProfilesTbl userProfilesTbl, Date checkIn,
			Date checkOut, String generatedBy, Date generatedDate) {
		this.userProfilesTbl = userProfilesTbl;
		this.checkIn = checkIn;
		this.checkOut = checkOut;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Long getLoginScrollId() {
		return this.loginScrollId;
	}

	public void setLoginScrollId(Long loginScrollId) {
		this.loginScrollId = loginScrollId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public Date getCheckIn() {
		return this.checkIn;
	}

	public void setCheckIn(Date checkIn) {
		this.checkIn = checkIn;
	}

	public Date getCheckOut() {
		return this.checkOut;
	}

	public void setCheckOut(Date checkOut) {
		this.checkOut = checkOut;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getIpUsername() {
		return ipUsername;
	}

	public void setIpUsername(String ipUsername) {
		this.ipUsername = ipUsername;
	}
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
}