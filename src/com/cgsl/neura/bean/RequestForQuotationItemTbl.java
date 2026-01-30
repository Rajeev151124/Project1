package com.cgsl.neura.bean;

import java.util.Date;

/**
 * RequestForQuotationItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RequestForQuotationItemTbl implements java.io.Serializable {

	// Fields

	private RequestForQuotationTbl requestForQuotationTbl;
	private Integer lineItemNo;
	private MasterAccountAssignmentTbl masterAccountAssignmentTbl;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private RequestForQuotationItemTbl requestForQuotationItemTbl;
	private MasterUomTbl masterUomTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	/*private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;*/
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterItemCategoryTbl masterItemCategoryTbl;
	private String materialServiceDesc;
	private Integer quantity;
	private Date deliveryDate;
	private Double price;
	private boolean isUpdate;
	
	// Constructors

	/** default constructor */
	public RequestForQuotationItemTbl() {
	}

	

	/** full constructor */
	public RequestForQuotationItemTbl(
			MasterAccountAssignmentTbl masterAccountAssignmentTbl,
			/*MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,*/
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl,
			MasterUomTbl masterUomTbl, MasterLocationTbl masterLocationTbl,
			MasterStoreTbl masterStoreTbl,
			/*MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl,*/
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl,
			MasterItemCategoryTbl masterItemCategoryTbl,
			RequestForQuotationItemTbl requestForQuotationItemTbl,
			String materialServiceDesc, Integer quantity, Date deliveryDate,
			Double price, boolean isUpdate) {
		this.masterAccountAssignmentTbl = masterAccountAssignmentTbl;
		/*this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;*/
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
		this.masterUomTbl = masterUomTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterStoreTbl = masterStoreTbl;
		/*this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;*/
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
		this.masterItemCategoryTbl = masterItemCategoryTbl;
		this.materialServiceDesc = materialServiceDesc;
		this.requestForQuotationItemTbl=requestForQuotationItemTbl;
		this.quantity = quantity;
		this.deliveryDate = deliveryDate;
		this.price = price;
		this.isUpdate = isUpdate;
	}

	



	// Property accessors
	public RequestForQuotationTbl getRequestForQuotationTbl() {
		return this.requestForQuotationTbl;
	}

	public void setRequestForQuotationTbl(
			RequestForQuotationTbl requestForQuotationTbl) {
		this.requestForQuotationTbl = requestForQuotationTbl;
	}

	public Integer getLineItemNo() {
		return this.lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}
	
	public MasterAccountAssignmentTbl getMasterAccountAssignmentTbl() {
		return this.masterAccountAssignmentTbl;
	}

	public void setMasterAccountAssignmentTbl(
			MasterAccountAssignmentTbl masterAccountAssignmentTbl) {
		this.masterAccountAssignmentTbl = masterAccountAssignmentTbl;
	}

	/*public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}*/

	public MasterUomTbl getMasterUomTbl() {
		return this.masterUomTbl;
	}

	public void setMasterUomTbl(MasterUomTbl masterUomTbl) {
		this.masterUomTbl = masterUomTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	/*public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
	}*/

	public MasterItemCategoryTbl getMasterItemCategoryTbl() {
		return this.masterItemCategoryTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}



	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}



	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}



	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}



	public void setMasterItemCategoryTbl(
			MasterItemCategoryTbl masterItemCategoryTbl) {
		this.masterItemCategoryTbl = masterItemCategoryTbl;
	}

	public String getMaterialServiceDesc() {
		return this.materialServiceDesc;
	}

	public void setMaterialServiceDesc(String materialServiceDesc) {
		this.materialServiceDesc = materialServiceDesc;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Date getDeliveryDate() {
		return this.deliveryDate;
	}

	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	public Double getPrice() {
		return this.price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public boolean isIsUpdate() {
		return isUpdate;
	}

	public void setIsUpdate(boolean isUpdate) {
		this.isUpdate = isUpdate;
	}
	
	public RequestForQuotationItemTbl getRequestForQuotationItemTbl() {
		return requestForQuotationItemTbl;
	}



	public void setRequestForQuotationItemTbl(
			RequestForQuotationItemTbl requestForQuotationItemTbl) {
		this.requestForQuotationItemTbl = requestForQuotationItemTbl;
	}
}