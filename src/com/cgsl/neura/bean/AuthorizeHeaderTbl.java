package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * AuthorizeHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AuthorizeHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String authorizeHeaderId;
	private PaymentDetailsTbl paymentDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientPaymentHeaderTbl patientPaymentHeaderTbl;
	private String authorizeBy;
	private Date authorizeDate;
	private Date authorizeTime;
	private Double authorizeAmount;
	private String authorizeRefNo;
	private String invoiceNo;
	private String remark;
	private String orderId;
	//Added By Sandeep for IP Patients only
	private Byte isAddedPayerAmtToDueAmt;
	//private Double currentAuthorizeAmount;//this is updated everytime when patient is paying outstanding amount.(authorizeAmount-paidAmount)
	private Double paidAmount;//updating this everytime when patient is paying amt
	private Double returnAmount;
	public Double getReturnAmount() {
		return returnAmount;
	}

	public void setReturnAmount(Double returnAmount) {
		this.returnAmount = returnAmount;
	}

	private Set authorizeDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public AuthorizeHeaderTbl() {
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	/** full constructor */
	public AuthorizeHeaderTbl(PaymentDetailsTbl paymentDetailsTbl,
			EpisodeDetailsTbl episodeDetailsTbl,PatientPaymentHeaderTbl patientPaymentHeaderTbl,
			PatientDetailsTbl patientDetailsTbl, String authorizeBy,
			Date authorizeDate, Date authorizeTime, Double authorizeAmount,
			String authorizeRefNo, String invoiceNo, Set authorizeDetailsTbls) {
		this.paymentDetailsTbl = paymentDetailsTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
		this.authorizeBy = authorizeBy;
		this.authorizeDate = authorizeDate;
		this.authorizeTime = authorizeTime;
		this.authorizeAmount = authorizeAmount;
		this.authorizeRefNo = authorizeRefNo;
		this.invoiceNo = invoiceNo;
		this.authorizeDetailsTbls = authorizeDetailsTbls;
	}

	// Property accessors

	public String getAuthorizeHeaderId() {
		return this.authorizeHeaderId;
	}

	public void setAuthorizeHeaderId(String authorizeHeaderId) {
		this.authorizeHeaderId = authorizeHeaderId;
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

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getAuthorizeBy() {
		return this.authorizeBy;
	}

	public void setAuthorizeBy(String authorizeBy) {
		this.authorizeBy = authorizeBy;
	}

	public Date getAuthorizeDate() {
		return this.authorizeDate;
	}

	public void setAuthorizeDate(Date authorizeDate) {
		this.authorizeDate = authorizeDate;
	}

	public Date getAuthorizeTime() {
		return this.authorizeTime;
	}

	public void setAuthorizeTime(Date authorizeTime) {
		this.authorizeTime = authorizeTime;
	}

	public Double getAuthorizeAmount() {
		return this.authorizeAmount;
	}

	public void setAuthorizeAmount(Double authorizeAmount) {
		this.authorizeAmount = authorizeAmount;
	}

	public String getAuthorizeRefNo() {
		return this.authorizeRefNo;
	}

	public void setAuthorizeRefNo(String authorizeRefNo) {
		this.authorizeRefNo = authorizeRefNo;
	}

	public String getInvoiceNo() {
		return this.invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public Set getAuthorizeDetailsTbls() {
		return this.authorizeDetailsTbls;
	}

	public void setAuthorizeDetailsTbls(Set authorizeDetailsTbls) {
		this.authorizeDetailsTbls = authorizeDetailsTbls;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public PatientPaymentHeaderTbl getPatientPaymentHeaderTbl() {
		return patientPaymentHeaderTbl;
	}

	public void setPatientPaymentHeaderTbl(
			PatientPaymentHeaderTbl patientPaymentHeaderTbl) {
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
	}

	public Byte getIsAddedPayerAmtToDueAmt() {
		return isAddedPayerAmtToDueAmt;
	}

	public Double getPaidAmount() {
		return paidAmount;
	}

	public void setIsAddedPayerAmtToDueAmt(Byte isAddedPayerAmtToDueAmt) {
		this.isAddedPayerAmtToDueAmt = isAddedPayerAmtToDueAmt;
	}

	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}

	

}