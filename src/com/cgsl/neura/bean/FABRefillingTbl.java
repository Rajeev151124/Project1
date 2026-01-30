package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterLocationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */


public class FABRefillingTbl extends ActionForm implements java.io.Serializable {

	// Fields
    private Integer fabRefillingId;
	private FABLocationTbl fabNo;
	private MasterStoreTbl fromStore;
    private String fabLocation;
    private MsMatServiceHeaderSpTbl materialId;
    private String materialDesc;
    private String batchNo;
    private Date expiryDate;
    private Integer requiredQty;
    private String genBy;
    private String updateBy;
    private Date genDate;
    private Date updatedDate;
	private String approveFlag;
	private String disApproveFlag;
	private MasterLocationTbl masterLocationTbl;

	public Integer getFabRefillingId() {
		return fabRefillingId;
	}
	public void setFabRefillingId(Integer fabRefillingId) {
		this.fabRefillingId = fabRefillingId;
	}
	public FABLocationTbl getFabNo() {
		return fabNo;
	}
	public void setFabNo(FABLocationTbl fabNo) {
		this.fabNo = fabNo;
	}
	
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public MasterStoreTbl getFromStore() {
		return fromStore;
	}
	public void setFromStore(MasterStoreTbl fromStore) {
		this.fromStore = fromStore;
	}
	public String getFabLocation() {
		return fabLocation;
	}
	public void setFabLocation(String fabLocation) {
		this.fabLocation = fabLocation;
	}
	public MsMatServiceHeaderSpTbl getMaterialId() {
		return materialId;
	}
	public void setMaterialId(MsMatServiceHeaderSpTbl materialId) {
		this.materialId = materialId;
	}
	
	public String getMaterialDesc() {
		return materialDesc;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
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
	public Integer getRequiredQty() {
		return requiredQty;
	}
	public void setRequiredQty(Integer requiredQty) {
		this.requiredQty = requiredQty;
	}
	public String getGenBy() {
		return genBy;
	}
	public void setGenBy(String genBy) {
		this.genBy = genBy;
	}
	public String getUpdateBy() {
		return updateBy;
	}
	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}
	public Date getGenDate() {
		return genDate;
	}
	public void setGenDate(Date genDate) {
		this.genDate = genDate;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public String getApproveFlag() {
		return approveFlag;
	}
	public void setApproveFlag(String approveFlag) {
		this.approveFlag = approveFlag;
	}
	public String getDisApproveFlag() {
		return disApproveFlag;
	}
	public void setDisApproveFlag(String disApproveFlag) {
		this.disApproveFlag = disApproveFlag;
	}
	
    
    
    
}