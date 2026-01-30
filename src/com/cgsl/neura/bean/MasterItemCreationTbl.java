package com.cgsl.neura.bean;
import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class MasterItemCreationTbl extends ActionForm {
	
	private Integer itemId;
	private Integer itemCode;
	private String itemDesc;
	private String hsnCode;
	private MasterProductCategoryTbl masterProductCategoryTbl;
	private MasterUnitTbl masterUnitTbl;
	private Double price;
	private Double cgstAmt;
	private Double sgstAmt;
	private Byte isActive;
	private Byte isFavorite;
	private String generatedBy;
	private Date generatedDateTime;
	private String updatedBy;
	private Date updatedDateTime;
	
	
	public Integer getItemId() {
		return itemId;
	}
	public void setItemId(Integer itemId) {
		this.itemId = itemId;
	}
	public Integer getItemCode() {
		return itemCode;
	}
	public void setItemCode(Integer itemCode) {
		this.itemCode = itemCode;
	}
	public String getItemDesc() {
		return itemDesc;
	}
	public void setItemDesc(String itemDesc) {
		this.itemDesc = itemDesc;
	}
	public String getHsnCode() {
		return hsnCode;
	}
	public void setHsnCode(String hsnCode) {
		this.hsnCode = hsnCode;
	}
	public MasterProductCategoryTbl getMasterProductCategoryTbl() {
		return masterProductCategoryTbl;
	}
	public void setMasterProductCategoryTbl(MasterProductCategoryTbl masterProductCategoryTbl) {
		this.masterProductCategoryTbl = masterProductCategoryTbl;
	}
	public MasterUnitTbl getMasterUnitTbl() {
		return masterUnitTbl;
	}
	public void setMasterUnitTbl(MasterUnitTbl masterUnitTbl) {
		this.masterUnitTbl = masterUnitTbl;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Double getCgstAmt() {
		return cgstAmt;
	}
	public void setCgstAmt(Double cgstAmt) {
		this.cgstAmt = cgstAmt;
	}
	public Double getSgstAmt() {
		return sgstAmt;
	}
	public void setSgstAmt(Double sgstAmt) {
		this.sgstAmt = sgstAmt;
	}
	public Byte getIsActive() {
		return isActive;
	}
	public void setIsActive(Byte isActive) {
		this.isActive = isActive;
	}
	public Byte getIsFavorite() {
		return isFavorite;
	}
	public void setIsFavorite(Byte isFavorite) {
		this.isFavorite = isFavorite;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}
	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	
	
}
