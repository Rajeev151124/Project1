package com.cgsl.neura.bean;

import java.util.Date;

/**
 * IcdFavoritesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IcdFavoritesTbl implements java.io.Serializable {

	// Fields

	private Integer icdFavoritesId;
	//private MasterIcdCodesTbl masterIcdCodesTbl;
	private UserProfilesTbl userProfilesTbl;
	private String isFavourite;
	private String generatedBy;
	private Date generatedDate;
	private masterIcdCodesDllTbl masterIcdCodesDllTbl;

	// Constructors

	/** default constructor */
	public IcdFavoritesTbl() {
	}

	/** full constructor */
	public IcdFavoritesTbl(masterIcdCodesDllTbl masterIcdCodesDllTbl,
			UserProfilesTbl userProfilesTbl, String isFavourite,
			String generatedBy, Date generatedDate) {
		//this.masterIcdCodesTbl = masterIcdCodesTbl;
		this.masterIcdCodesDllTbl = masterIcdCodesDllTbl;
		this.userProfilesTbl = userProfilesTbl;
		this.isFavourite = isFavourite;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Integer getIcdFavoritesId() {
		return this.icdFavoritesId;
	}

	public void setIcdFavoritesId(Integer icdFavoritesId) {
		this.icdFavoritesId = icdFavoritesId;
	}

	/*public MasterIcdCodesTbl getMasterIcdCodesTbl() {
		return this.masterIcdCodesTbl;
	}

	public void setMasterIcdCodesTbl(MasterIcdCodesTbl masterIcdCodesTbl) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
	}*/

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public String getIsFavourite() {
		return this.isFavourite;
	}

	public void setIsFavourite(String isFavourite) {
		this.isFavourite = isFavourite;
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

	public masterIcdCodesDllTbl getMasterIcdCodesDllTbl() {
		return masterIcdCodesDllTbl;
	}

	public void setMasterIcdCodesDllTbl(masterIcdCodesDllTbl masterIcdCodesDllTbl) {
		this.masterIcdCodesDllTbl = masterIcdCodesDllTbl;
	}	
}