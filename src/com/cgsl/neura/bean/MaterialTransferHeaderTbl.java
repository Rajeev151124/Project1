package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MaterialTransferHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MaterialTransferHeaderTbl extends ActionForm{

	// Fields

	private Long transferHeaderId;
	private MasterStoreTbl masterFromStoreTblByToSubStoreId;
	private MasterStoreTbl masterFromStoreTblByFromSubStoreId;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String approvedBy;
	private String loginBy;
	private String cancelledBy;
	private String cancelledFlag;
	private String cancelReason;
	private String remarks;
	private String status;
	private String tostoreStatus;
	private Set materialTransferItemTbls = new HashSet(0);
	
	// Property accessors

	public Long getTransferHeaderId() {
		return this.transferHeaderId;
	}

	public void setTransferHeaderId(Long transferHeaderId) {
		this.transferHeaderId = transferHeaderId;
	}

	public MasterStoreTbl getMasterFromStoreTblByToSubStoreId() {
		return masterFromStoreTblByToSubStoreId;
	}

	public void setMasterFromStoreTblByToSubStoreId(
			MasterStoreTbl masterFromStoreTblByToSubStoreId) {
		this.masterFromStoreTblByToSubStoreId = masterFromStoreTblByToSubStoreId;
	}

	public MasterStoreTbl getMasterFromStoreTblByFromSubStoreId() {
		return masterFromStoreTblByFromSubStoreId;
	}

	public void setMasterFromStoreTblByFromSubStoreId(
			MasterStoreTbl masterFromStoreTblByFromSubStoreId) {
		this.masterFromStoreTblByFromSubStoreId = masterFromStoreTblByFromSubStoreId;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getApprovedBy() {
		return this.approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getLoginBy() {
		return this.loginBy;
	}

	public void setLoginBy(String loginBy) {
		this.loginBy = loginBy;
	}

	public String getCancelledBy() {
		return this.cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public String getCancelledFlag() {
		return this.cancelledFlag;
	}

	public void setCancelledFlag(String cancelledFlag) {
		this.cancelledFlag = cancelledFlag;
	}

	public String getCancelReason() {
		return this.cancelReason;
	}

	public void setCancelReason(String cancelReason) {
		this.cancelReason = cancelReason;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getTostoreStatus() {
		return tostoreStatus;
	}

	public void setTostoreStatus(String tostoreStatus) {
		this.tostoreStatus = tostoreStatus;
	}

	public Set getMaterialTransferItemTbls() {
		return this.materialTransferItemTbls;
	}

	public void setMaterialTransferItemTbls(Set materialTransferItemTbls) {
		this.materialTransferItemTbls = materialTransferItemTbls;
	}

}