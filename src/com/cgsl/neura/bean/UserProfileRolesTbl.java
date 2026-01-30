package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * UserProfileRolesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class UserProfileRolesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer userProfileRolesId;
	private UserProfilesTbl userProfilesTbl;
	private MasterRoleTbl masterRoleTbl;
	private Integer itemNo;
	private Date validFrom;
	private Date validTo;
	private String name;

	// Constructors

	/** default constructor */
	public UserProfileRolesTbl() {
	}

	/** minimal constructor */
	public UserProfileRolesTbl(UserProfilesTbl userProfilesTbl,
			MasterRoleTbl masterRoleTbl, Integer itemNo) {
		this.userProfilesTbl = userProfilesTbl;
		this.masterRoleTbl = masterRoleTbl;
		this.itemNo = itemNo;
	}

	/** full constructor */
	public UserProfileRolesTbl(UserProfilesTbl userProfilesTbl,
			MasterRoleTbl masterRoleTbl, Integer itemNo, Date validFrom,
			Date validTo, String name) {
		this.userProfilesTbl = userProfilesTbl;
		this.masterRoleTbl = masterRoleTbl;
		this.itemNo = itemNo;
		this.validFrom = validFrom;
		this.validTo = validTo;
		this.name = name;
	}

	// Property accessors

	public Integer getUserProfileRolesId() {
		return this.userProfileRolesId;
	}

	public void setUserProfileRolesId(Integer userProfileRolesId) {
		this.userProfileRolesId = userProfileRolesId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public MasterRoleTbl getMasterRoleTbl() {
		return this.masterRoleTbl;
	}

	public void setMasterRoleTbl(MasterRoleTbl masterRoleTbl) {
		this.masterRoleTbl = masterRoleTbl;
	}

	public Integer getItemNo() {
		return this.itemNo;
	}

	public void setItemNo(Integer itemNo) {
		this.itemNo = itemNo;
	}

	public Date getValidFrom() {
		return this.validFrom;
	}

	public void setValidFrom(Date validFrom) {
		this.validFrom = validFrom;
	}

	public Date getValidTo() {
		return this.validTo;
	}

	public void setValidTo(Date validTo) {
		this.validTo = validTo;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

}