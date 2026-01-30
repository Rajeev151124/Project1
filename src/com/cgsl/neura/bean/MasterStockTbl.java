package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterStockTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterStockTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer stockId;
	private String stockTypeDesc;
	private Set physicalInventoryLineItemsTbls = new HashSet(0);

	// Constructors
	
	// Property accessors

	public Integer getStockId() {
		return this.stockId;
	}

	public void setStockId(Integer stockId) {
		this.stockId = stockId;
	}	

	public String getStockTypeDesc() {
		return stockTypeDesc;
	}

	public void setStockTypeDesc(String stockTypeDesc) {
		this.stockTypeDesc = stockTypeDesc;
	}

	public Set getPhysicalInventoryLineItemsTbls() {
		return this.physicalInventoryLineItemsTbls;
	}

	public void setPhysicalInventoryLineItemsTbls(
			Set physicalInventoryLineItemsTbls) {
		this.physicalInventoryLineItemsTbls = physicalInventoryLineItemsTbls;
	}

}