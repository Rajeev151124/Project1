package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class StoreRolLocationTbl extends ActionForm implements java.io.Serializable  {
	
	
	private Integer storeRolLocationId;
	private String stores;
	private String rol;
	private String location;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	public Integer getStoreRolLocationId() {
		return storeRolLocationId;
	}
	public void setStoreRolLocationId(Integer storeRolLocationId) {
		this.storeRolLocationId = storeRolLocationId;
	}
	public String getStores() {
		return stores;
	}
	public void setStores(String stores) {
		this.stores = stores;
	}
	public String getRol() {
		return rol;
	}
	public void setRol(String rol) {
		this.rol = rol;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	
	

}
