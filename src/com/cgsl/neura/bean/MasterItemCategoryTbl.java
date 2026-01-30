package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterItemCategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterItemCategoryTbl extends ActionForm implements java.io.Serializable  {

	// Fields

	private Integer itemCategoryId;
	private String itemCategoryDesc;
	private Set purchaseOrderItemTbls = new HashSet(0);
	private Set vendorContractItemTbls = new HashSet(0);
	private Set requestForQuotationItemTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterItemCategoryTbl() {
	}

	/** full constructor */
	public MasterItemCategoryTbl(String itemCategoryDesc,
			Set purchaseOrderItemTbls, Set vendorContractItemTbls,
			Set reservationItemTbls, Set requestForQuotationItemTbls) {
		this.itemCategoryDesc = itemCategoryDesc;
		this.purchaseOrderItemTbls = purchaseOrderItemTbls;
		this.vendorContractItemTbls = vendorContractItemTbls;
	
		this.requestForQuotationItemTbls = requestForQuotationItemTbls;
	}

	// Property accessors

	public Integer getItemCategoryId() {
		return this.itemCategoryId;
	}

	public void setItemCategoryId(Integer itemCategoryId) {
		this.itemCategoryId = itemCategoryId;
	}

	public String getItemCategoryDesc() {
		return this.itemCategoryDesc;
	}

	public void setItemCategoryDesc(String itemCategoryDesc) {
		this.itemCategoryDesc = itemCategoryDesc;
	}

	public Set getPurchaseOrderItemTbls() {
		return this.purchaseOrderItemTbls;
	}

	public void setPurchaseOrderItemTbls(Set purchaseOrderItemTbls) {
		this.purchaseOrderItemTbls = purchaseOrderItemTbls;
	}

	public Set getVendorContractItemTbls() {
		return this.vendorContractItemTbls;
	}

	public void setVendorContractItemTbls(Set vendorContractItemTbls) {
		this.vendorContractItemTbls = vendorContractItemTbls;
	}



	public Set getRequestForQuotationItemTbls() {
		return this.requestForQuotationItemTbls;
	}

	public void setRequestForQuotationItemTbls(Set requestForQuotationItemTbls) {
		this.requestForQuotationItemTbls = requestForQuotationItemTbls;
	}

}