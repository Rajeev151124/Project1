package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ReservationItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class ReservationItemTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private ReservationHeaderTbl reservationHeaderTbl;
	private Integer lineItemId;
	//private ReservationItemTblId id;
	private MasterCostCenterTbl masterCostCenterTbl;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterUomTbl masterUomTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private MasterItemCategoryTbl masterItemCategoryTbl;
	MasterStoreTbl masterStoreTblByItem;
	private Integer qantity;
	private Integer batchId;

	// Constructors

	/** default constructor */
	public ReservationItemTbl() {
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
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

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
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

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public MasterItemCategoryTbl getMasterItemCategoryTbl() {
		return this.masterItemCategoryTbl;
	}

	public void setMasterItemCategoryTbl(
			MasterItemCategoryTbl masterItemCategoryTbl) {
		this.masterItemCategoryTbl = masterItemCategoryTbl;
	}

	public Integer getQantity() {
		return this.qantity;
	}

	public void setQantity(Integer qantity) {
		this.qantity = qantity;
	}

	public Integer getBatchId() {
		return this.batchId;
	}

	public void setBatchId(Integer batchId) {
		this.batchId = batchId;
	}
	
	public ReservationHeaderTbl getReservationHeaderTbl() {
		return reservationHeaderTbl;
	}

	public void setReservationHeaderTbl(ReservationHeaderTbl reservationHeaderTbl) {
		this.reservationHeaderTbl = reservationHeaderTbl;
	}

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public MasterStoreTbl getMasterStoreTblByItem() {
		return masterStoreTblByItem;
	}

	public void setMasterStoreTblByItem(MasterStoreTbl masterStoreTblByItem) {
		this.masterStoreTblByItem = masterStoreTblByItem;
	}

}