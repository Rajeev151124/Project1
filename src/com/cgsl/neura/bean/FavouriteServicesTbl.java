package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
public class FavouriteServicesTbl  extends ActionForm implements java.io.Serializable {
	
	private Long favouriteServicesId;
	private UserProfilesTbl userProfilesTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	
	
	public Long getFavouriteServicesId() {
		return favouriteServicesId;
	}
	public void setFavouriteServicesId(Long favouriteServicesId) {
		this.favouriteServicesId = favouriteServicesId;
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
