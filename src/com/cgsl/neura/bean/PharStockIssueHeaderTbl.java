package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * PharStockIssueHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PharStockIssueHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String stockIssueId;
	private PaymentDetailsTbl paymentDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	private PatientClinicalRecordTbl patientClinicalRecordTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private AuthorizeHeaderTbl authorizeHeaderTbl;
	private String customerType;
	private String prescribedBy;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private Double totalAmount;
	private Double discountAmount;
	private Double discountPer;
	private Double vatAmount;
	private Double receivingAmount;
	private String receiptId;
	private String invoiceNo;
	private String paymentNo;
	private String clearanceNo;
	private Double netAmt;
	private String discAuthorisedBy;
    private String cancelFlag;
    private Date startTime;
    private String ipAddress;
    private String patientRefNo;
    private String invoiceRefNo;
    private String paymentRefNo;
    private String stockReductionNo;
    private String stockReductionRefNo;
    private Integer printCount;
    // added new column 
    private EmpDetailsTbl empDetailsTbl;
    
    
	//gsttotAmt
    private Double gstTotAmt;
    private String gstFlag;
    

	public AuthorizeHeaderTbl getAuthorizeHeaderTbl() {
		return authorizeHeaderTbl;
	}

	public void setAuthorizeHeaderTbl(AuthorizeHeaderTbl authorizeHeaderTbl) {
		this.authorizeHeaderTbl = authorizeHeaderTbl;
	}

	private Set pharmacyStockIssueItemTbls = new HashSet(0);

	
	public String getStockIssueId() {
		return this.stockIssueId;
	}

	public void setStockIssueId(String stockIssueId) {
		this.stockIssueId = stockIssueId;
	}

	public PaymentDetailsTbl getPaymentDetailsTbl() {
		return this.paymentDetailsTbl;
	}

	public void setPaymentDetailsTbl(PaymentDetailsTbl paymentDetailsTbl) {
		this.paymentDetailsTbl = paymentDetailsTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return this.masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(
			MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public PatientClinicalRecordTbl getPatientClinicalRecordTbl() {
		return this.patientClinicalRecordTbl;
	}

	public void setPatientClinicalRecordTbl(
			PatientClinicalRecordTbl patientClinicalRecordTbl) {
		this.patientClinicalRecordTbl = patientClinicalRecordTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getCustomerType() {
		return this.customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public String getPrescribedBy() {
		return this.prescribedBy;
	}

	public void setPrescribedBy(String prescribedBy) {
		this.prescribedBy = prescribedBy;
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

	public Double getTotalAmount() {
		return this.totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Double getDiscountAmount() {
		return this.discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public Double getDiscountPer() {
		return this.discountPer;
	}

	public void setDiscountPer(Double discountPer) {
		this.discountPer = discountPer;
	}

	public Double getVatAmount() {
		return this.vatAmount;
	}

	public void setVatAmount(Double vatAmount) {
		this.vatAmount = vatAmount;
	}

	public Double getReceivingAmount() {
		return this.receivingAmount;
	}

	public void setReceivingAmount(Double receivingAmount) {
		this.receivingAmount = receivingAmount;
	}

	public Set getPharmacyStockIssueItemTbls() {
		return this.pharmacyStockIssueItemTbls;
	}

	public void setPharmacyStockIssueItemTbls(Set pharmacyStockIssueItemTbls) {
		this.pharmacyStockIssueItemTbls = pharmacyStockIssueItemTbls;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getPaymentNo() {
		return paymentNo;
	}

	public void setPaymentNo(String paymentNo) {
		this.paymentNo = paymentNo;
	}

	public String getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(String receiptId) {
		this.receiptId = receiptId;
	}

	public Double getNetAmt() {
		return netAmt;
	}

	public void setNetAmt(Double netAmt) {
		this.netAmt = netAmt;
	}

	public String getDiscAuthorisedBy() {
		return discAuthorisedBy;
	}

	public void setDiscAuthorisedBy(String discAuthorisedBy) {
		this.discAuthorisedBy = discAuthorisedBy;
	}

	public String getClearanceNo() {
		return clearanceNo;
	}

	public void setClearanceNo(String clearanceNo) {
		this.clearanceNo = clearanceNo;
	}

	public String getCancelFlag() {
		return cancelFlag;
	}

	public void setCancelFlag(String cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getInvoiceRefNo() {
		return invoiceRefNo;
	}

	public void setInvoiceRefNo(String invoiceRefNo) {
		this.invoiceRefNo = invoiceRefNo;
	}

	public String getPaymentRefNo() {
		return paymentRefNo;
	}

	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
	}

	public String getStockReductionRefNo() {
		return stockReductionRefNo;
	}

	public void setStockReductionRefNo(String stockReductionRefNo) {
		this.stockReductionRefNo = stockReductionRefNo;
	}

	public String getPatientRefNo() {
		return patientRefNo;
	}

	public void setPatientRefNo(String patientRefNo) {
		this.patientRefNo = patientRefNo;
	}

	public String getStockReductionNo() {
		return stockReductionNo;
	}

	public void setStockReductionNo(String stockReductionNo) {
		this.stockReductionNo = stockReductionNo;
	}

	public Integer getPrintCount() {
		return printCount;
	}

	public void setPrintCount(Integer printCount) {
		this.printCount = printCount;
	}
	public Double getGstTotAmt() {
		return gstTotAmt;
	}

	public void setGstTotAmt(Double gstTotAmt) {
		this.gstTotAmt = gstTotAmt;
	}

	public String getGstFlag() {
		return gstFlag;
	}

	public void setGstFlag(String gstFlag) {
		this.gstFlag = gstFlag;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	
}