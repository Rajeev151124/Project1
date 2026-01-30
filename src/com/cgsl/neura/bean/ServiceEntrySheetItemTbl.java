package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ServiceEntrySheetItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ServiceEntrySheetItemTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private ServiceEntrySheetHeaderTbl serviceEntrySheetHeaderTbl;
	private Integer lineItemNo;
	private PurchaseOrderTbl purchaseOrderTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private Integer poQuantity;

	// Constructors

	/** default constructor */
	public ServiceEntrySheetItemTbl() {
	}


	/** full constructor */
	public ServiceEntrySheetItemTbl(ServiceEntrySheetHeaderTbl serviceEntrySheetHeaderTbl,
			Integer lineItemNo, PurchaseOrderTbl purchaseOrderTbl,
			MasterCostCenterTbl masterCostCenterTbl,
			MasterGlAccountTbl masterGlAccountTbl, Integer poQuantity) {
		this.serviceEntrySheetHeaderTbl = serviceEntrySheetHeaderTbl;
		this.lineItemNo=lineItemNo;
		this.purchaseOrderTbl=purchaseOrderTbl;
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterGlAccountTbl = masterGlAccountTbl;
		this.poQuantity = poQuantity;
	}

	// Property accessors

	public ServiceEntrySheetHeaderTbl getServiceEntrySheetHeaderTbl() {
		return this.serviceEntrySheetHeaderTbl;
	}

	public void setServiceEntrySheetHeaderTbl(
			ServiceEntrySheetHeaderTbl serviceEntrySheetHeaderTbl) {
		this.serviceEntrySheetHeaderTbl = serviceEntrySheetHeaderTbl;
	}

	public Integer getLineItemNo() {
		return this.lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public PurchaseOrderTbl getPurchaseOrderTbl() {
		return this.purchaseOrderTbl;
	}

	public void setPurchaseOrderTbl(PurchaseOrderTbl purchaseOrderTbl) {
		this.purchaseOrderTbl = purchaseOrderTbl;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public Integer getPoQuantity() {
		return this.poQuantity;
	}

	public void setPoQuantity(Integer poQuantity) {
		this.poQuantity = poQuantity;
	}

}