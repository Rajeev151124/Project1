package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * LaundryInventoryTbl entity. @author MyEclipse Persistence Tools
 */

public class LaundryInventoryTbl extends ActionForm{

	// Fields

	private Long launInvenId;
	private MasterLaundryItemTbl masterLaundryItemTbl;
	private MasterLaundrySetTbl masterLaundrySetTbl;
	private MasterStoreTbl masterStoreTbl;
	private String itemCode;
	private String itemDesc;
	private Long quantity;

	// Constructors

	/** default constructor */
	public LaundryInventoryTbl() {
	}

	/** minimal constructor */
	public LaundryInventoryTbl(Long launInvenId) {
		this.launInvenId = launInvenId;
	}

	/** full constructor */
	public LaundryInventoryTbl(Long launInvenId,
			MasterLaundryItemTbl masterLaundryItemTbl,
			MasterLaundrySetTbl masterLaundrySetTbl, String itemCode,
			String itemDesc, Long quantity, Long storeId) {
		this.launInvenId = launInvenId;
		this.masterLaundryItemTbl = masterLaundryItemTbl;
		this.masterLaundrySetTbl = masterLaundrySetTbl;
		this.itemCode = itemCode;
		this.itemDesc = itemDesc;
		this.quantity = quantity;
	//	this.storeId = storeId;
	}

	// Property accessors

	public Long getLaunInvenId() {
		return this.launInvenId;
	}

	public void setLaunInvenId(Long launInvenId) {
		this.launInvenId = launInvenId;
	}

	public MasterLaundryItemTbl getMasterLaundryItemTbl() {
		return this.masterLaundryItemTbl;
	}

	public void setMasterLaundryItemTbl(
			MasterLaundryItemTbl masterLaundryItemTbl) {
		this.masterLaundryItemTbl = masterLaundryItemTbl;
	}

	public MasterLaundrySetTbl getMasterLaundrySetTbl() {
		return this.masterLaundrySetTbl;
	}

	public void setMasterLaundrySetTbl(MasterLaundrySetTbl masterLaundrySetTbl) {
		this.masterLaundrySetTbl = masterLaundrySetTbl;
	}

	public String getItemCode() {
		return this.itemCode;
	}
    
	public MasterStoreTbl getMasterStoreTbl() {
		return masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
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

	

}