package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterSetTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterItemDietTbl extends ActionForm {

	// Fields

	private Long itemDietId;
	private String itemCode;
	private String itemDesc;
	private MasterDietGrpTbl masterDietGroupTbl;
	private DietitemAssignmentTbl dietitemAssignmentTbl;
	private Date generatedDate;
	private String generatedBy;
	private String updatedBy;
	private Date updatedDate;
	
	public Long getItemDietId() {
		return itemDietId;
	}
	public void setItemDietId(Long itemDietId) {
		this.itemDietId = itemDietId;
	}
	public String getItemCode() {
		return itemCode;
	}
	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}
	public String getItemDesc() {
		return itemDesc;
	}
	public void setItemDesc(String itemDesc) {
		this.itemDesc = itemDesc;
	}
	
	public MasterDietGrpTbl getMasterDietGroupTbl() {
		return masterDietGroupTbl;
	}
	public void setMasterDietGroupTbl(MasterDietGrpTbl masterDietGroupTbl) {
		this.masterDietGroupTbl = masterDietGroupTbl;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public DietitemAssignmentTbl getDietitemAssignmentTbl() {
		return dietitemAssignmentTbl;
	}
	public void setDietitemAssignmentTbl(DietitemAssignmentTbl dietitemAssignmentTbl) {
		this.dietitemAssignmentTbl = dietitemAssignmentTbl;
	}
}