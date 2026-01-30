package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PurchaseRequistionItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PurchaseRequistionItemTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private PurchaseRequistionTbl purchaseRequistionTbl;
	private Integer lineItemNo;
	private MasterAccountAssignmentTbl masterAccountAssignmentTbl;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterBuyingGroupTbl masterBuyingGroupTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterUomTbl masterUomTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterStoreTbl masterStoreTbl;
	/*private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;*/
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterPurchaseUnitTbl masterPurchaseUnitTbl;
	private MasterItemCategoryTbl masterItemCategoryTbl;
	private String serviceMaterialDesc;
	private Double quantity;
	private Double freeQuantity;
	private Double price;
	private Date deliveryDate;
	private String status;
	private Byte approval;
	private Byte itemStatus;
	private Long quantityL;
     // EXTRA fields 
	private String totvalue;
	private Integer pack;
	private Double totQty;
	// Constructors
	private Double mrp;
	private Integer stock;
	private String vendorDesc;
	private Double rcApprovedPrice;
	private Integer soldQty;
	
	
	
	public Double getRcApprovedPrice() {
		return rcApprovedPrice;
	}

	public void setRcApprovedPrice(Double rcApprovedPrice) {
		this.rcApprovedPrice = rcApprovedPrice;
	}

	public Integer getSoldQty() {
		return soldQty;
	}

	public void setSoldQty(Integer soldQty) {
		this.soldQty = soldQty;
	}

	public String getTotvalue() {
		return totvalue;
	}

	public void setTotvalue(String totvalue) {
		this.totvalue = totvalue;
	}

	/** default constructor */
	public PurchaseRequistionItemTbl() {
	}

	/** minimal constructor */
	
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
	}
*/
	public MasterBuyingGroupTbl getMasterBuyingGroupTbl() {
		return this.masterBuyingGroupTbl;
	}

	public void setMasterBuyingGroupTbl(
			MasterBuyingGroupTbl masterBuyingGroupTbl) {
		this.masterBuyingGroupTbl = masterBuyingGroupTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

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

	public MasterVendorTbl getMasterVendorTbl() {
		return this.masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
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

	public MasterPurchaseUnitTbl getMasterPurchaseUnitTbl() {
		return this.masterPurchaseUnitTbl;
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

	public void setMasterPurchaseUnitTbl(
			MasterPurchaseUnitTbl masterPurchaseUnitTbl) {
		this.masterPurchaseUnitTbl = masterPurchaseUnitTbl;
	}

	public MasterItemCategoryTbl getMasterItemCategoryTbl() {
		return this.masterItemCategoryTbl;
	}

	public void setMasterItemCategoryTbl(
			MasterItemCategoryTbl masterItemCategoryTbl) {
		this.masterItemCategoryTbl = masterItemCategoryTbl;
	}

	public String getServiceMaterialDesc() {
		return this.serviceMaterialDesc;
	}

	public void setServiceMaterialDesc(String serviceMaterialDesc) {
		this.serviceMaterialDesc = serviceMaterialDesc;
	}

	public Double getQuantity() {
		return this.quantity;
	}

	public Double getPrice() {
		return this.price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Date getDeliveryDate() {
		return this.deliveryDate;
	}

	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Byte getApproval() {
		return this.approval;
	}

	public void setApproval(Byte approval) {
		this.approval = approval;
	}

	public Byte getItemStatus() {
		return this.itemStatus;
	}

	public void setItemStatus(Byte itemStatus) {
		this.itemStatus = itemStatus;
	}
	public Integer getLineItemNo() {
		return lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public PurchaseRequistionTbl getPurchaseRequistionTbl() {
		return purchaseRequistionTbl;
	}

	public void setPurchaseRequistionTbl(PurchaseRequistionTbl purchaseRequistionTbl) {
		this.purchaseRequistionTbl = purchaseRequistionTbl;
	}

	public Long getQuantityL() {
		return quantityL;
	}

	public void setQuantityL(Long quantityL) {
		this.quantityL = quantityL;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

	public Double getFreeQuantity() {
		return freeQuantity;
	}

	public void setFreeQuantity(Double freeQuantity) {
		this.freeQuantity = freeQuantity;
	}

	public Integer getPack() {
		return pack;
	}

	public void setPack(Integer pack) {
		this.pack = pack;
	}

	public Double getTotQty() {
		return totQty;
	}

	public void setTotQty(Double totQty) {
		this.totQty = totQty;
	}

	public Double getMrp() {
		return mrp;
	}

	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public String getVendorDesc() {
		return vendorDesc;
	}

	public void setVendorDesc(String vendorDesc) {
		this.vendorDesc = vendorDesc;
	}
	
	

}