package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * StockReturnHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class StockReturnHeaderTbl  extends ActionForm {

	// Fields

	private Long returnHeaderId;
	private MasterStoreTbl masterStoreTblforfromstore;
	private MasterStoreTbl masterStoreTblfortostore;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String approvedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String remarks;
	private Long returnQuantity;
	private String rejectedReason;
	private String status;
	private String loginBy;
	private String returnReason;
	private String returnBy;
	private String remarksByMainStore;
	private String cancelFlag;
	private String cancelledReason;
	private String cancelledBy;
	private String mainstoreStatus;
	private Set stockReturnItemTbls = new HashSet(0);

	

	// Property accessors

	public Long getReturnHeaderId() {
		return this.returnHeaderId;
	}

	public void setReturnHeaderId(Long returnHeaderId) {
		this.returnHeaderId = returnHeaderId;
	}

	public MasterStoreTbl getMasterStoreTblforfromstore() {
		return masterStoreTblforfromstore;
	}

	public void setMasterStoreTblforfromstore(
			MasterStoreTbl masterStoreTblforfromstore) {
		this.masterStoreTblforfromstore = masterStoreTblforfromstore;
	}

	public MasterStoreTbl getMasterStoreTblfortostore() {
		return masterStoreTblfortostore;
	}

	public void setMasterStoreTblfortostore(MasterStoreTbl masterStoreTblfortostore) {
		this.masterStoreTblfortostore = masterStoreTblfortostore;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public String getApprovedBy() {
		return this.approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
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

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Long getReturnQuantity() {
		return this.returnQuantity;
	}

	public void setReturnQuantity(Long returnQuantity) {
		this.returnQuantity = returnQuantity;
	}

	public String getRejectedReason() {
		return this.rejectedReason;
	}

	public void setRejectedReason(String rejectedReason) {
		this.rejectedReason = rejectedReason;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getLoginBy() {
		return this.loginBy;
	}

	public void setLoginBy(String loginBy) {
		this.loginBy = loginBy;
	}

	public String getReturnReason() {
		return this.returnReason;
	}

	public void setReturnReason(String returnReason) {
		this.returnReason = returnReason;
	}

	public String getReturnBy() {
		return this.returnBy;
	}

	public void setReturnBy(String returnBy) {
		this.returnBy = returnBy;
	}

	public String getRemarksByMainStore() {
		return this.remarksByMainStore;
	}

	public void setRemarksByMainStore(String remarksByMainStore) {
		this.remarksByMainStore = remarksByMainStore;
	}

	public String getCancelFlag() {
		return this.cancelFlag;
	}

	public void setCancelFlag(String cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	public String getCancelledReason() {
		return this.cancelledReason;
	}

	public void setCancelledReason(String cancelledReason) {
		this.cancelledReason = cancelledReason;
	}

	public String getCancelledBy() {
		return this.cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public String getMainstoreStatus() {
		return mainstoreStatus;
	}

	public void setMainstoreStatus(String mainstoreStatus) {
		this.mainstoreStatus = mainstoreStatus;
	}

	public Set getStockReturnItemTbls() {
		return this.stockReturnItemTbls;
	}

	public void setStockReturnItemTbls(Set stockReturnItemTbls) {
		this.stockReturnItemTbls = stockReturnItemTbls;
	}

}