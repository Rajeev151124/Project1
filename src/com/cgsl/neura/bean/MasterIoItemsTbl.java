package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterIoItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterIoItemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ioItemId;
	private String ioProductType;
	private String ioItemDesc;

	// Constructors

	/** default constructor */
	public MasterIoItemsTbl() {
	}

	/** full constructor */
	public MasterIoItemsTbl(String ioProductType, String ioItemDesc) {
		this.ioProductType = ioProductType;
		this.ioItemDesc = ioItemDesc;
	}

	// Property accessors

	public Integer getIoItemId() {
		return this.ioItemId;
	}

	public void setIoItemId(Integer ioItemId) {
		this.ioItemId = ioItemId;
	}

	public String getIoProductType() {
		return this.ioProductType;
	}

	public void setIoProductType(String ioProductType) {
		this.ioProductType = ioProductType;
	}

	public String getIoItemDesc() {
		return this.ioItemDesc;
	}

	public void setIoItemDesc(String ioItemDesc) {
		this.ioItemDesc = ioItemDesc;
	}

}