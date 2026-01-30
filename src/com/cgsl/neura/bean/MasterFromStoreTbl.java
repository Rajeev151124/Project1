package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterFromStoreTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterFromStoreTbl extends ActionForm {

	// Fields

	private String fromStoreId;
	private String storeDesc;
	private String storeCode;

	

	// Property accessors

	public String getFromStoreId() {
		return this.fromStoreId;
	}

	public void setFromStoreId(String fromStoreId) {
		this.fromStoreId = fromStoreId;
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