package com.cgsl.neura.bean;

/**
 * VendorContractItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VendorContractItemTbl implements java.io.Serializable {

	// Fields

	private VendorContractHeaderTbl vendorContractHeaderTbl;
	private Integer lineItemNo;
	private MasterAccountAssignmentTbl masterAccountAssignmentTbl;
	private MasterUomTbl masterUomTblByQuantityUomId;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterUomTbl masterUomTblByPerUomId;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	/*private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;*/
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterItemCategoryTbl masterItemCategoryTbl;
	private String materialServiceDesc;
	private Integer quantity;
	private Double price;
	private Integer per;

	// Constructors

	/** default constructor */
	public VendorContractItemTbl() {
	}

	
	/** full constructor */
	public VendorContractItemTbl(
			MasterAccountAssignmentTbl masterAccountAssignmentTbl,
			MasterUomTbl masterUomTblByQuantityUomId,
			/*MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,*/
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl,
			MasterUomTbl masterUomTblByPerUomId,
			MasterLocationTbl masterLocationTbl, MasterStoreTbl masterStoreTbl,
			/*MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl,*/
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl,
			MasterItemCategoryTbl masterItemCategoryTbl,
			String materialServiceDesc, Integer quantity, Double price,
			Integer per) {
		this.masterAccountAssignmentTbl = masterAccountAssignmentTbl;
		this.masterUomTblByQuantityUomId = masterUomTblByQuantityUomId;
		/*this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;*/
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
		this.masterUomTblByPerUomId = masterUomTblByPerUomId;
		this.masterLocationTbl = masterLocationTbl;
		this.masterStoreTbl = masterStoreTbl;
		/*this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;*/
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
		this.masterItemCategoryTbl = masterItemCategoryTbl;
		this.materialServiceDesc = materialServiceDesc;
		this.quantity = quantity;
		this.price = price;
		this.per = per;
	}

	// Property accessors

	public VendorContractHeaderTbl getVendorContractHeaderTbl() {
		return this.vendorContractHeaderTbl;
	}

	public void setVendorContractHeaderTbl(
			VendorContractHeaderTbl vendorContractHeaderTbl) {
		this.vendorContractHeaderTbl = vendorContractHeaderTbl;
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

	public MasterUomTbl getMasterUomTblByQuantityUomId() {
		return this.masterUomTblByQuantityUomId;
	}

	public void setMasterUomTblByQuantityUomId(
			MasterUomTbl masterUomTblByQuantityUomId) {
		this.masterUomTblByQuantityUomId = masterUomTblByQuantityUomId;
	}

	/*public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}
	*/

	public MasterUomTbl getMasterUomTblByPerUomId() {
		return this.masterUomTblByPerUomId;
	}

	public void setMasterUomTblByPerUomId(MasterUomTbl masterUomTblByPerUomId) {
		this.masterUomTblByPerUomId = masterUomTblByPerUomId;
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

	public Double getPrice() {
		return this.price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getPer() {
		return this.per;
	}

	public void setPer(Integer per) {
		this.per = per;
	}

}