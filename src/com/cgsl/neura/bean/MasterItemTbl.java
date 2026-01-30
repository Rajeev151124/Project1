package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
/**
 * MasterItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterItemTbl extends ActionForm {

	// Fields

	private Long itemId;
	private MasterSetTbl masterSetTbl;
	private String itemCode;
	private String itemDesc;
	private String referenceNo;
	private Long quantity;

	// Constructors

	/** default constructor */
	/* public MasterItemTbl() {
	} */

	/** full constructor */
	/* public MasterItemTbl(MasterSetTbl masterSetTbl, String itemCode,
			String itemDesc, String referenceNo, Long quantity) {
		this.masterSetTbl = masterSetTbl;
		this.itemCode = itemCode;
		this.itemDesc = itemDesc;
		this.referenceNo = referenceNo;
		this.quantity = quantity;
	} */

	// Property accessors

	public Long getItemId() {
		return this.itemId;
	}

	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}

	public MasterSetTbl getMasterSetTbl() {
		return this.masterSetTbl;
	}

	public void setMasterSetTbl(MasterSetTbl masterSetTbl) {
		this.masterSetTbl = masterSetTbl;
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

	public String getReferenceNo() {
		return this.referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public Long getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

}