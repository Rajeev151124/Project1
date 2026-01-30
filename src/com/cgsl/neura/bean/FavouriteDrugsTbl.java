package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * FavouriteDrugsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class FavouriteDrugsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long favouriteDrugsId;
	private UserProfilesTbl userProfilesTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	
	// Constructors

	/** default constructor */
	public FavouriteDrugsTbl() {
	}

	/** full constructor */
	public FavouriteDrugsTbl(UserProfilesTbl userProfilesTbl,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.userProfilesTbl = userProfilesTbl;
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	
	// Property accessors

	public Long getFavouriteDrugsId() {
		return favouriteDrugsId;
	}

	public void setFavouriteDrugsId(Long favouriteDrugsId) {
		this.favouriteDrugsId = favouriteDrugsId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
}