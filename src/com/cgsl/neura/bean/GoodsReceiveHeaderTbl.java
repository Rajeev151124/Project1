package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * GoodsReceiveHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class GoodsReceiveHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String materialDocumentId;
	private MasterMovementTypeTbl masterMovementTypeTbl;
	private MasterVendorTbl masterVendorTbl;
	private String documentId;
	private String transactionId;
	private Date documentDate;
	private Date postingDate;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private String challanNo;
	private Byte invoiceStatus;
	private String remarks;
	private String paymentMode;
	
	private Double grossAmount;
	private Double totdisAmt;
	private Double totVatAmt;
	private Double totServiceAmt;
	private Double netAmt;
	private Double freight;
	private Double grnGrossAmount;
	private Double	handlingCharges;
	private String updatedBy;
	private Date updatedTime;
	
	private Double totalIgstAmt; 
	private Double totalCgstAmt;
    private Double totalSgstAmt;
    private Date disApprovedDate;
    
    public Double getTotalIgstAmt() {
        return totalIgstAmt;
    }
 
    public void setTotalIgstAmt(Double totalIgstAmt) {
        this.totalIgstAmt = totalIgstAmt;
    }
 
    public Double getTotalCgstAmt() {
        return totalCgstAmt;
    }
 
    public void setTotalCgstAmt(Double totalCgstAmt) {
        this.totalCgstAmt = totalCgstAmt;
    }
 
    public Double getTotalSgstAmt() {
        return totalSgstAmt;
    }
 
    public void setTotalSgstAmt(Double totalSgstAmt) {
        this.totalSgstAmt = totalSgstAmt;
    }
	//kapil
	private String ipAddress;
	//for Reports
	private String storeDesc;
	private String vendorDesc;
	private String refDocType;
	private Date approvedDate;
	private String approvedBy;
	private Date approvedTime;
	private Byte approvalFlag;
	private Byte disApprovalFlag;
	private Date invoiceDate; //added by saipriya
	// Constructors

	/** default constructor */
	public GoodsReceiveHeaderTbl() {
	}
	// Property accessors

	public String getMaterialDocumentId() {
		return this.materialDocumentId;
	}

	public void setMaterialDocumentId(String materialDocumentId) {
		this.materialDocumentId = materialDocumentId;
	}

	public MasterMovementTypeTbl getMasterMovementTypeTbl() {
		return this.masterMovementTypeTbl;
	}

	public void setMasterMovementTypeTbl(
			MasterMovementTypeTbl masterMovementTypeTbl) {
		this.masterMovementTypeTbl = masterMovementTypeTbl;
	}

	public MasterVendorTbl getMasterVendorTbl() {
		return masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}

	public String getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getTransactionId() {
		return this.transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public Date getDocumentDate() {
		return this.documentDate;
	}

	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}

	public Date getPostingDate() {
		return this.postingDate;
	}

	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public String getChallanNo() {
		return this.challanNo;
	}

	public void setChallanNo(String challanNo) {
		this.challanNo = challanNo;
	}

	public Byte getInvoiceStatus() {
		return this.invoiceStatus;
	}

	public void setInvoiceStatus(Byte invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Double getGrossAmount() {
		return grossAmount;
	}

	public void setGrossAmount(Double grossAmount) {
		this.grossAmount = grossAmount;
	}

	public Double getTotdisAmt() {
		return totdisAmt;
	}

	public void setTotdisAmt(Double totdisAmt) {
		this.totdisAmt = totdisAmt;
	}

	public Double getTotVatAmt() {
		return totVatAmt;
	}

	public void setTotVatAmt(Double totVatAmt) {
		this.totVatAmt = totVatAmt;
	}

	public Double getTotServiceAmt() {
		return totServiceAmt;
	}

	public void setTotServiceAmt(Double totServiceAmt) {
		this.totServiceAmt = totServiceAmt;
	}

	public Double getNetAmt() {
		return netAmt;
	}

	public void setNetAmt(Double netAmt) {
		this.netAmt = netAmt;
	}

	public Double getFreight() {
		return freight;
	}

	public void setFreight(Double freight) {
		this.freight = freight;
	}

	public Double getGrnGrossAmount() {
		return grnGrossAmount;
	}

	public void setGrnGrossAmount(Double grnGrossAmount) {
		this.grnGrossAmount = grnGrossAmount;
	}

	public Double getHandlingCharges() {
		return handlingCharges;
	}

	public void setHandlingCharges(Double handlingCharges) {
		this.handlingCharges = handlingCharges;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getStoreDesc() {
		return storeDesc;
	}

	public void setStoreDesc(String storeDesc) {
		this.storeDesc = storeDesc;
	}

	public String getVendorDesc() {
		return vendorDesc;
	}

	public void setVendorDesc(String vendorDesc) {
		this.vendorDesc = vendorDesc;
	}

	public String getRefDocType() {
		return refDocType;
	}

	public void setRefDocType(String refDocType) {
		this.refDocType = refDocType;
	}

	public Date getApprovedDate() {
		return approvedDate;
	}

	public void setApprovedDate(Date approvedDate) {
		this.approvedDate = approvedDate;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public Date getApprovedTime() {
		return approvedTime;
	}

	public void setApprovedTime(Date approvedTime) {
		this.approvedTime = approvedTime;
	}

	public Byte getApprovalFlag() {
		return approvalFlag;
	}

	public void setApprovalFlag(Byte approvalFlag) {
		this.approvalFlag = approvalFlag;
	}

	public Byte getDisApprovalFlag() {
		return disApprovalFlag;
	}

	public void setDisApprovalFlag(Byte disApprovalFlag) { 
		this.disApprovalFlag = disApprovalFlag;
	}

	public Date getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public Date getDisApprovedDate() {
		return disApprovedDate;
	}

	public void setDisApprovedDate(Date disApprovedDate) {
		this.disApprovedDate = disApprovedDate;
	}
    
	
	
}