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
public class StockReconciliation  extends ActionForm implements java.io.Serializable {
	private Integer stockid;
	public Integer getStockid() {
		return stockid;
	}


	
	private Date generatedTime;
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public void setStockid(Integer stockid) {
		this.stockid = stockid;
	}
	private String materialdocid;
	private String batchNo;
	private String generatedBy;
	private Date generatedDate;
	private Integer quantity;
	private FormFile file;
	private MasterLocationTbl masterLocationTbl;
	
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}
	public String getMaterialdocid() {
		return materialdocid;
	}
	public void setMaterialdocid(String materialdocid) {
		this.materialdocid = materialdocid;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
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
	public  Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer a3) {
		this.quantity = a3;
	}
	public Date getProductionDate() {
		return productionDate;
	}
	public void setProductionDate(Date productionDate) {
		this.productionDate = productionDate;
	}
	public Integer getIssueQuantity() {
		return issueQuantity;
	}
	public void setIssueQuantity(Integer issueQuantity) {
		this.issueQuantity = issueQuantity;
	}
	public Integer getStoreId() {
		return storeId;
	}
	public void setStoreId(Integer storeId) {
		this.storeId = storeId;
	}
	public String getMaterialServiceSpId() {
		return materialServiceSpId;
	}
	public void setMaterialServiceSpId(String materialServiceSpId) {
		this.materialServiceSpId = materialServiceSpId;
	}
	private Date productionDate;
	private Integer issueQuantity;	
	private Integer storeId;
	private String materialServiceSpId;
	private Integer reconciliationId;
	private String	approvalFlag;
	private String materialDesc;
	private Integer locationId;
	
	public String getMaterialDesc() {
		return materialDesc;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}
	public Integer getReconciliationId() {
		return reconciliationId;
	}
	public void setReconciliationId(Integer reconciliationId) {
		this.reconciliationId = reconciliationId;
	}
	public String getApprovalFlag() {
		return approvalFlag;
	}
	public void setApprovalFlag(String approvalFlag) {
		this.approvalFlag = approvalFlag;
	}
	public Integer getLocationId() {
		return this.locationId;
	}

	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	
	
	
	
}
