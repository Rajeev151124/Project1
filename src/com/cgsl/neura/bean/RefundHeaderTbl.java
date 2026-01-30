package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * RefundHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RefundHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private static final long serialVersionUID = 6321105377890293034L;
	private String refundId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientPaymentHeaderTbl patientPaymentHeaderTbl;
	private Double totalRefundAmount;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Byte isMultipleRefund;
	private String receivedBy;
	private String contactNo;
	private String authorisedBy;
	private String remarks;
	//Extra Fields
	private String billSpNo;
	private String creditMemoNo;
	private String clearanceNo;
	private Byte completeFlag;
	private String billRefNo;
	private String creditMemoRefNo;
	private String completeClearanceRefNo;
	
	//Use for reports
	private String payerName="";
	
	//Added for RefundPrint
	private Double discountAmount=null;
	private Double paidAmount=null;
	private Double totalAmount=null;
	private String consultantDr="";
	
	private Set refundServiceDetailsTbls = new HashSet(0);
	private Set paymentDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public RefundHeaderTbl() {
	}

	/** full constructor */
	public RefundHeaderTbl(EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl,
			PatientPaymentHeaderTbl patientPaymentHeaderTbl,
			Double totalRefundAmount, String generatedBy, Date generatedDate,
			Date generatedTime, Byte isMultipleRefund, String receivedBy,
			String contactNo, Set refundServiceDetailsTbls,
			Set paymentDetailsTbls) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
		this.totalRefundAmount = totalRefundAmount;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.isMultipleRefund = isMultipleRefund;
		this.receivedBy = receivedBy;
		this.contactNo = contactNo;
		this.refundServiceDetailsTbls = refundServiceDetailsTbls;
		this.paymentDetailsTbls = paymentDetailsTbls;
	}

	// Property accessors

	public String getRefundId() {
		return this.refundId;
	}

	public void setRefundId(String refundId) {
		this.refundId = refundId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public PatientPaymentHeaderTbl getPatientPaymentHeaderTbl() {
		return this.patientPaymentHeaderTbl;
	}

	public void setPatientPaymentHeaderTbl(
			PatientPaymentHeaderTbl patientPaymentHeaderTbl) {
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
	}

	public Double getTotalRefundAmount() {
		return this.totalRefundAmount;
	}

	public void setTotalRefundAmount(Double totalRefundAmount) {
		this.totalRefundAmount = totalRefundAmount;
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

	public Byte getIsMultipleRefund() {
		return this.isMultipleRefund;
	}

	public void setIsMultipleRefund(Byte isMultipleRefund) {
		this.isMultipleRefund = isMultipleRefund;
	}

	public String getReceivedBy() {
		return this.receivedBy;
	}

	public void setReceivedBy(String receivedBy) {
		this.receivedBy = receivedBy;
	}

	public String getContactNo() {
		return this.contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	public Set getRefundServiceDetailsTbls() {
		return this.refundServiceDetailsTbls;
	}

	public void setRefundServiceDetailsTbls(Set refundServiceDetailsTbls) {
		this.refundServiceDetailsTbls = refundServiceDetailsTbls;
	}

	public Set getPaymentDetailsTbls() {
		return this.paymentDetailsTbls;
	}

	public void setPaymentDetailsTbls(Set paymentDetailsTbls) {
		this.paymentDetailsTbls = paymentDetailsTbls;
	}
	public String getAuthorisedBy() {
		return authorisedBy;
	}

	public void setAuthorisedBy(String authorisedBy) {
		this.authorisedBy = authorisedBy;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getBillSpNo() {
		return billSpNo;
	}

	public void setBillSpNo(String billSpNo) {
		this.billSpNo = billSpNo;
	}

	public String getCreditMemoNo() {
		return creditMemoNo;
	}

	public void setCreditMemoNo(String creditMemoNo) {
		this.creditMemoNo = creditMemoNo;
	}

	public String getClearanceNo() {
		return clearanceNo;
	}

	public void setClearanceNo(String clearanceNo) {
		this.clearanceNo = clearanceNo;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getBillRefNo() {
		return billRefNo;
	}

	public void setBillRefNo(String billRefNo) {
		this.billRefNo = billRefNo;
	}

	public String getCreditMemoRefNo() {
		return creditMemoRefNo;
	}

	public void setCreditMemoRefNo(String creditMemoRefNo) {
		this.creditMemoRefNo = creditMemoRefNo;
	}

	public String getCompleteClearanceRefNo() {
		return completeClearanceRefNo;
	}

	public void setCompleteClearanceRefNo(String completeClearanceRefNo) {
		this.completeClearanceRefNo = completeClearanceRefNo;
	}

	public Byte getCompleteFlag() {
		return completeFlag;
	}

	public void setCompleteFlag(Byte completeFlag) {
		this.completeFlag = completeFlag;
	}

	public Double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public Double getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getConsultantDr() {
		return consultantDr;
	}

	public void setConsultantDr(String consultantDr) {
		this.consultantDr = consultantDr;
	}
	
}