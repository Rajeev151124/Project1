package com.cgsl.neura.bean;

import java.util.Date;

/**
 * IndentIssueItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IndentIssueItemTbl implements java.io.Serializable {

	// Fields

	private Long indentIssueItemId;
	private IndentIssueHeaderTbl indentIssueHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private IndentItemTbl indentItemTbl;
	private String description;
	private String uom;
	private Long requestQty;
	private String batchNum;
	private Long issueQty;
	private Double mrp;
	private String remarks;
	private String plant;
	private String store;
	private Long quantityOnHand;
	private Double stock;
	private String indentClearenceNo;
	private Date mfgDate;
	private Date expiryDate;

	private Long pendingQty;
	private Long totalissueQty;
	private String approvestatus;
	private String apprdisappby;
	private Date apprdispptime;
	private String disapprreason;
	private String indentSubStrClearenceNo;
	

	// Constructors

	

	// Property accessors

	
	public Long getIndentIssueItemId() {
		return this.indentIssueItemId;
	}

	public void setIndentIssueItemId(Long indentIssueItemId) {
		this.indentIssueItemId = indentIssueItemId;
	}

	public IndentIssueHeaderTbl getIndentIssueHeaderTbl() {
		return this.indentIssueHeaderTbl;
	}

	public void setIndentIssueHeaderTbl(
			IndentIssueHeaderTbl indentIssueHeaderTbl) {
		this.indentIssueHeaderTbl = indentIssueHeaderTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUom() {
		return this.uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public Long getRequestQty() {
		return this.requestQty;
	}

	public void setRequestQty(Long requestQty) {
		this.requestQty = requestQty;
	}

	public String getBatchNum() {
		return this.batchNum;
	}

	public void setBatchNum(String batchNum) {
		this.batchNum = batchNum;
	}

	public Long getIssueQty() {
		return this.issueQty;
	}

	public void setIssueQty(Long issueQty) {
		this.issueQty = issueQty;
	}

	public Double getMrp() {
		return this.mrp;
	}

	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getPlant() {
		return this.plant;
	}

	public void setPlant(String plant) {
		this.plant = plant;
	}

	public String getStore() {
		return this.store;
	}

	public void setStore(String store) {
		this.store = store;
	}
	public Long getQuantityOnHand() {
		return quantityOnHand;
	}

	public void setQuantityOnHand(Long quantityOnHand) {
		this.quantityOnHand = quantityOnHand;
	}

	public Double getStock() {
		return stock;
	}

	public void setStock(Double stock) {
		this.stock = stock;
	}

	public String getIndentClearenceNo() {
		return indentClearenceNo;
	}

	public void setIndentClearenceNo(String indentClearenceNo) {
		this.indentClearenceNo = indentClearenceNo;
	}

	public Date getMfgDate() {
		return mfgDate;
	}

	public void setMfgDate(Date mfgDate) {
		this.mfgDate = mfgDate;
	}

	public Long getPendingQty() {
		return pendingQty;
	}

	public void setPendingQty(Long pendingQty) {
		this.pendingQty = pendingQty;
	}

	public Long getTotalissueQty() {
		return totalissueQty;
	}

	public void setTotalissueQty(Long totalissueQty) {
		this.totalissueQty = totalissueQty;
	}

	public IndentItemTbl getIndentItemTbl() {
		return indentItemTbl;
	}

	public void setIndentItemTbl(IndentItemTbl indentItemTbl) {
		this.indentItemTbl = indentItemTbl;
	}

	public String getApprovestatus() {
		return approvestatus;
	}

	public void setApprovestatus(String approvestatus) {
		this.approvestatus = approvestatus;
	}

	public String getApprdisappby() {
		return apprdisappby;
	}

	public void setApprdisappby(String apprdisappby) {
		this.apprdisappby = apprdisappby;
	}

	public Date getApprdispptime() {
		return apprdispptime;
	}

	public void setApprdispptime(Date apprdispptime) {
		this.apprdispptime = apprdispptime;
	}

	public String getDisapprreason() {
		return disapprreason;
	}

	public void setDisapprreason(String disapprreason) {
		this.disapprreason = disapprreason;
	}

	public String getIndentSubStrClearenceNo() {
		return indentSubStrClearenceNo;
	}

	public void setIndentSubStrClearenceNo(String indentSubStrClearenceNo) {
		this.indentSubStrClearenceNo = indentSubStrClearenceNo;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	
	

}