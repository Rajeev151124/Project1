package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterLaundryItemTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterLaundryItemTbl extends ActionForm {

	// Fields

	private Long itemId;
	private String itemCode;
	private String itemDesc;
	private Long quantity;
	private MasterLaundrySetTbl masterLaundrySetTbl; 

	// Constructors

	/** default constructor */
	public MasterLaundryItemTbl() {
	}

	/** full constructor */
	public MasterLaundryItemTbl(String itemCode, String itemDesc, Long quantity) {
		this.itemCode = itemCode;
		this.itemDesc = itemDesc;
		this.quantity = quantity;
	}

	// Property accessors

	public Long getItemId() {
		return this.itemId;
	}

	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}

	public String getItemCode() {
		return this.itemCode;
	}

	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getItemDesc() {
		return this.itemDesc;
	}

	public void setItemDesc(String itemDesc) {
		this.itemDesc = itemDesc;
	}

	public Long getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	public MasterLaundrySetTbl getMasterLaundrySetTbl() {
		return masterLaundrySetTbl;
	}

	public void setMasterLaundrySetTbl(MasterLaundrySetTbl masterLaundrySetTbl) {
		this.masterLaundrySetTbl = masterLaundrySetTbl;
	}
	
}