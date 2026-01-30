package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * StockReconciliation entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings({"serial"})
public class DiscardItemsTbl  extends ActionForm implements java.io.Serializable {
	
	private Integer discardItemsId;
	private Integer discardId;
	private String materialServiceSpId;
	private String materialDesc;
	private String materialDocId;
	private String batchNo;
	private Date expiryDate;
	private Integer existingQty;
	private Integer discardedQty;	
	private Integer storeId;
	private MasterLocationTbl masterLocationTbl;
	private String discardMethod;
	private String comments;
	private Integer aprrovalFlag;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	
	public Integer getAprrovalFlag() {
		return aprrovalFlag;
	}
	public void setAprrovalFlag(Integer aprrovalFlag) {
		this.aprrovalFlag = aprrovalFlag;
	}
	public Integer getDiscardItemsId() {
		return discardItemsId;
	}
	public void setDiscardItemsId(Integer discardItemsId) {
		this.discardItemsId = discardItemsId;
	}
	public Integer getDiscardId() {
		return discardId;
	}
	public void setDiscardId(Integer discardId) {
		this.discardId = discardId;
	}
	public String getMaterialServiceSpId() {
		return materialServiceSpId;
	}
	public void setMaterialServiceSpId(String materialServiceSpId) {
		this.materialServiceSpId = materialServiceSpId;
	}
	public String getMaterialDesc() {
		return materialDesc;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}
	public String getMaterialDocId() {
		return materialDocId;
	}
	public void setMaterialDocId(String materialDocId) {
		this.materialDocId = materialDocId;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public Integer getExistingQty() {
		return existingQty;
	}
	public void setExistingQty(Integer existingQty) {
		this.existingQty = existingQty;
	}
	public Integer getDiscardedQty() {
		return discardedQty;
	}
	public void setDiscardedQty(Integer discardedQty) {
		this.discardedQty = discardedQty;
	}
	public Integer getStoreId() {
		return storeId;
	}
	public void setStoreId(Integer storeId) {
		this.storeId = storeId;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public String getDiscardMethod() {
		return discardMethod;
	}
	public void setDiscardMethod(String discardMethod) {
		this.discardMethod = discardMethod;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
}
