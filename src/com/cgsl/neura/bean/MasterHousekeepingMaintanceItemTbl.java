package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;


import org.apache.struts.action.ActionForm;

/**
 * MasterHousekeepingMaintanceItemTbl entity. @author MyEclipse Persistence
 * Tools
 */

public class MasterHousekeepingMaintanceItemTbl extends ActionForm  {

	// Fields

	private Long masterTransactionItemId;
	private MasterBedTbl masterBedTbl;
	private String itemCode;
	private String itemDesc;
	private Long quantity;
	private Set housekeepingProcessTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterHousekeepingMaintanceItemTbl() {
	}

	/** full constructor */
	public MasterHousekeepingMaintanceItemTbl(MasterBedTbl masterBedTbl,
			String itemCode, String itemDesc, Long quantity,
			Set housekeepingProcessTbls) {
		this.masterBedTbl = masterBedTbl;
		this.itemCode = itemCode;
		this.itemDesc = itemDesc;
		this.quantity = quantity;
		this.housekeepingProcessTbls = housekeepingProcessTbls;
	}

	// Property accessors

	public Long getMasterTransactionItemId() {
		return this.masterTransactionItemId;
	}

	public void setMasterTransactionItemId(Long masterTransactionItemId) {
		this.masterTransactionItemId = masterTransactionItemId;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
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

	public Set getHousekeepingProcessTbls() {
		return this.housekeepingProcessTbls;
	}

	public void setHousekeepingProcessTbls(Set housekeepingProcessTbls) {
		this.housekeepingProcessTbls = housekeepingProcessTbls;
	}

}