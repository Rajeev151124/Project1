package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterToStoreTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterToStoreTbl extends ActionForm {

	// Fields

	private String toStoreId;
	private String storeDesc;
	private String storeCode;

	

	// Property accessors

	public String getToStoreId() {
		return this.toStoreId;
	}

	public void setToStoreId(String toStoreId) {
		this.toStoreId = toStoreId;
	}

	public String getStoreDesc() {
		return this.storeDesc;
	}

	public void setStoreDesc(String storeDesc) {
		this.storeDesc = storeDesc;
	}

	public String getStoreCode() {
		return this.storeCode;
	}

	public void setStoreCode(String storeCode) {
		this.storeCode = storeCode;
	}

}