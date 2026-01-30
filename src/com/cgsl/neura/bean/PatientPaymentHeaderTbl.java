package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * PatientPaymentHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientPaymentHeaderTbl extends ActionForm implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	private String billNo;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Double totalBillAmount;
	private Double amountReceived;
	private Double totalPayerAmount;
	private String generatedBy;
	private Date generatedDate;
	private Date generateTime;
	private String billstatus;
	private String pbillNo;
	private Double totalPatientAmount;
	private Set paymentDetailsTbls = new HashSet(0);
	private Set refundHeaderTbls = new HashSet(0);
	private String orderId;
	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	// Constructors

	/** default constructor */
	public PatientPaymentHeaderTbl() {
	}

	/** minimal constructor */
	public PatientPaymentHeaderTbl(Date generateTime) {
		this.generateTime = generateTime;
	}

	/** full constructor */
	public PatientPaymentHeaderTbl(EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, Double totalBillAmount,String billstatus,Double totalPatientAmount,
			Double amountReceived, String generatedBy, Date generatedDate,String pbillNo,
			Date generateTime, Set paymentDetailsTbls, Set refundHeaderTbls) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.totalBillAmount = totalBillAmount;
		this.amountReceived = amountReceived;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generateTime = generateTime;
		this.paymentDetailsTbls = paymentDetailsTbls;
		this.refundHeaderTbls = refundHeaderTbls;
		this.billstatus=billstatus;
		this.pbillNo=pbillNo;
		this.totalPatientAmount=totalPatientAmount;
	}

	// Property accessors

	public Double getTotalPayerAmount() {
		return totalPayerAmount;
	}

	public void setTotalPayerAmount(Double totalPayerAmount) {
		this.totalPayerAmount = totalPayerAmount;
	}

	public String getBillNo() {
		return this.billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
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

	public Double getTotalBillAmount() {
		return this.totalBillAmount;
	}

	public void setTotalBillAmount(Double totalBillAmount) {
		this.totalBillAmount = totalBillAmount;
	}

	public Double getAmountReceived() {
		return this.amountReceived;
	}

	public void setAmountReceived(Double amountReceived) {
		this.amountReceived = amountReceived;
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

	public Date getGenerateTime() {
		return this.generateTime;
	}

	public void setGenerateTime(Date generateTime) {
		this.generateTime = generateTime;
	}

	public Set getPaymentDetailsTbls() {
		return this.paymentDetailsTbls;
	}

	public void setPaymentDetailsTbls(Set paymentDetailsTbls) {
		this.paymentDetailsTbls = paymentDetailsTbls;
	}

	public Set getRefundHeaderTbls() {
		return this.refundHeaderTbls;
	}

	public void setRefundHeaderTbls(Set refundHeaderTbls) {
		this.refundHeaderTbls = refundHeaderTbls;
	}

	public String getBillstatus() {
		return billstatus;
	}

	public void setBillstatus(String billstatus) {
		this.billstatus = billstatus;
	}

	public String getPbillNo() {
		return pbillNo;
	}

	public void setPbillNo(String pbillNo) {
		this.pbillNo = pbillNo;
	}

	public Double getTotalPatientAmount() {
		return totalPatientAmount;
	}

	public void setTotalPatientAmount(Double totalPatientAmount) {
		this.totalPatientAmount = totalPatientAmount;
	}

}