package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * ReturnedServiceDrugsHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ReturnedServiceDrugsHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String returnedId;
	private PharStockIssueHeaderTbl pharStockIssueHeaderTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
//	private String patientId;
//	private String episodeId;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private String invoiceNo;
	private String cancellationId;
	private Double netAmt;
	private Double returnedAmount;
	private String clearanceSpNo;
	private String billSpNo;
	private String ipAddress;
    private String invoiceRefNo;
    private String paymentRefNo;
    private String stockCancelNo;
    private String stockCancelRefNo;
    private Double totalAmount;
    private Double totalDiscountAmount;
    private Double totalVatAmount;
	private Double totalGstAmount;		
	private String gstFlag;
	private String cardHolderName;
	private String cardNo;
	private String cardType;
	private Long tidNo;
	private String chequeNeftRno;
	public String getCardHolderName() {
		return cardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}

	public String getCardNo() {
		return cardNo;
	}

	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public Long getTidNo() {
		return tidNo;
	}

	public void setTidNo(Long tidNo) {
		this.tidNo = tidNo;
	}

	public String getChequeNeftRno() {
		return chequeNeftRno;
	}

	public void setChequeNeftRno(String chequeNeftRno) {
		this.chequeNeftRno = chequeNeftRno;
	}

	public Date getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	private Date chequeDate;
	private MasterPaymentModeTbl  masterPaymentModeTbl;
	private MasterBankTbl masterBankTbl;
	
	
	private Set retServiceDrugsItemTbls = new HashSet(0);

	// Constructors
	
	// Property accessors

	public String getReturnedId() {
		return this.returnedId;
	}

	public void setReturnedId(String returnedId) {
		this.returnedId = returnedId;
	}

	public PharStockIssueHeaderTbl getPharStockIssueHeaderTbl() {
		return this.pharStockIssueHeaderTbl;
	}

	public void setPharStockIssueHeaderTbl(
			PharStockIssueHeaderTbl pharStockIssueHeaderTbl) {
		this.pharStockIssueHeaderTbl = pharStockIssueHeaderTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}
	
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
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

	public String getInvoiceNo() {
		return this.invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public Set getRetServiceDrugsItemTbls() {
		return this.retServiceDrugsItemTbls;
	}

	public void setRetServiceDrugsItemTbls(Set retServiceDrugsItemTbls) {
		this.retServiceDrugsItemTbls = retServiceDrugsItemTbls;
	}

	public String getCancellationId() {
		return cancellationId;
	}

	public void setCancellationId(String cancellationId) {
		this.cancellationId = cancellationId;
	}

	public Double getNetAmt() {
		return netAmt;
	}

	public void setNetAmt(Double netAmt) {
		this.netAmt = netAmt;
	}

	public Double getReturnedAmount() {
		return returnedAmount;
	}

	public void setReturnedAmount(Double returnedAmount) {
		this.returnedAmount = returnedAmount;
	}

	public String getClearanceSpNo() {
		return clearanceSpNo;
	}

	public void setClearanceSpNo(String clearanceSpNo) {
		this.clearanceSpNo = clearanceSpNo;
	}

	public String getBillSpNo() {
		return billSpNo;
	}

	public void setBillSpNo(String billSpNo) {
		this.billSpNo = billSpNo;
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

	public String getStockCancelNo() {
		return stockCancelNo;
	}

	public void setStockCancelNo(String stockCancelNo) {
		this.stockCancelNo = stockCancelNo;
	}

	public String getStockCancelRefNo() {
		return stockCancelRefNo;
	}

	public void setStockCancelRefNo(String stockCancelRefNo) {
		this.stockCancelRefNo = stockCancelRefNo;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Double getTotalDiscountAmount() {
		return totalDiscountAmount;
	}

	public void setTotalDiscountAmount(Double totalDiscountAmount) {
		this.totalDiscountAmount = totalDiscountAmount;
	}

	public Double getTotalVatAmount() {
		return totalVatAmount;
	}

	public void setTotalVatAmount(Double totalVatAmount) {
		this.totalVatAmount = totalVatAmount;
	}
	
	public Double getTotalGstAmount() {		
			return totalGstAmount;		
	}		
		
	public void setTotalGstAmount(Double totalGstAmount) {		
		this.totalGstAmount = totalGstAmount;		
	}		
		
	public String getGstFlag() {		
		return gstFlag;		
	}		
		
	public void setGstFlag(String gstFlag) {		
		this.gstFlag = gstFlag;		
	}

}