
package com.cgsl.neura.bean;

import java.io.Serializable;

import org.apache.struts.action.ActionForm;

public class DailyCollectionVO implements Serializable,Cloneable{
	private String patientId="";
	private String episodeId="";
	private String patName="";
	private String fatherOrSpouseName="";
	private String speciality="";
	private String billNO="";
	private String receiptNo="";
	private Double deposit;//currentDeposit
	private Double previousDeposit;
	private Double inComingPay;
	private Double billPayAmt;
	private Double creditPay;
	private String PaymentMode;
	private String userName;
	private Double cash;
	private Double debitCard;
	private Double creditCard;
	private Double cheque;
	private Double dpst;
	private Double neft;
	private String billDate;
	private Double grossAmt;
	private Double totAmt;
	private	Double discount;
	private Double netAmt;
	private Double authAmt;
	private Double refundAmt;
	private String refundRef;
	private Double paidAmount;
	private String invoiceBillNo;
	private String remarks;
	private Double depositAmt;
	private String medicalDisciplineDesc;
	//for total sales report
	private Double patientContribution;
	private Double payerContribution;
	private String payerType;
	private String billType;
	private Double billAmount;
	private Double cancelAmount;
	private Double paidAmt;
	private Double outStandAmt;
	private String episodeType;
	private String building;
	private String floor ;
	private Double bharatPay;
	private Double qrCode;
	public Double getBharatPay() {
		return bharatPay;
	}
	public void setBharatPay(Double bharatPay) {
		this.bharatPay = bharatPay;
	}
	public Double getQrCode() {
		return qrCode;
	}
	public void setQrCode(Double qrCode) {
		this.qrCode = qrCode;
	}
	public String getBuilding() {
		return building;
	}
	public void setBuilding(String building) {
		this.building = building;
	}
	public String getFloor() {
		return floor;
	}
	public void setFloor(String floor) {
		this.floor = floor;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getPatName() {
		return patName;
	}
	public void setPatName(String patName) {
		this.patName = patName;
	}
	
	public String getFatherOrSpouseName() {
		return fatherOrSpouseName;
	}
	public void setFatherOrSpouseName(String fatherOrSpouseName) {
		this.fatherOrSpouseName = fatherOrSpouseName;
	}
	public String getSpeciality() {
		return speciality;
	}
	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}
	public String getBillNO() {
		return billNO;
	}
	public void setBillNO(String billNO) {
		this.billNO = billNO;
	}
	public Double getDeposit() {
		return deposit;
	}
	public void setDeposit(Double deposit) {
		this.deposit = deposit;
	}
	public Double getInComingPay() {
		return inComingPay;
	}
	public void setInComingPay(Double inComingPay) {
		this.inComingPay = inComingPay;
	}
	public Double getCreditPay() {
		return creditPay;
	}
	public void setCreditPay(Double creditPay) {
		this.creditPay = creditPay;
	}
	public String getPaymentMode() {
		return PaymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		PaymentMode = paymentMode;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public Double getCash() {
		return cash;
	}
	public void setCash(Double cash) {
		this.cash = cash;
	}
	public Double getDebitCard() {
		return debitCard;
	}
	public void setDebitCard(Double debitCard) {
		this.debitCard = debitCard;
	}
	public Double getCreditCard() {
		return creditCard;
	}
	public void setCreditCard(Double creditCard) {
		this.creditCard = creditCard;
	}
	public Double getCheque() {
		return cheque;
	}
	public void setCheque(Double cheque) {
		this.cheque = cheque;
	}
	public Double getNeft() {
		return neft;
	}
	public void setNeft(Double neft) {
		this.neft = neft;
	}
	public String getBillDate() {
		return billDate;
	}
	public void setBillDate(String billDate) {
		this.billDate = billDate;
	}
	public Double getGrossAmt() {
		return grossAmt;
	}
	public void setGrossAmt(Double grossAmt) {
		this.grossAmt = grossAmt;
	}
	public Double getNetAmt() {
		return netAmt;
	}
	public void setNetAmt(Double netAmt) {
		this.netAmt = netAmt;
	}
	public Double getRefundAmt() {
		return refundAmt;
	}
	public void setRefundAmt(Double refundAmt) {
		this.refundAmt = refundAmt;
	}
	public String getRefundRef() {
		return refundRef;
	}
	public void setRefundRef(String refundRef) {
		this.refundRef = refundRef;
	}
	public Double getDiscount() {
		return discount;
	}
	public void setDiscount(Double discount) {
		this.discount = discount;
	}
	public Double getAuthAmt() {
		return authAmt;
	}
	public void setAuthAmt(Double authAmt) {
		this.authAmt = authAmt;
	}
	public Double getPreviousDeposit() {
		return previousDeposit;
	}
	public void setPreviousDeposit(Double previousDeposit) {
		this.previousDeposit = previousDeposit;
	}
	public Double getBillPayAmt() {
		return billPayAmt;
	}
	public void setBillPayAmt(Double billPayAmt) {
		this.billPayAmt = billPayAmt;
	}
	public Double getPaidAmount() {
		return paidAmount;
	}
	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}
	public Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
	public String getInvoiceBillNo() {
		return invoiceBillNo;
	}
	public void setInvoiceBillNo(String invoiceBillNo) {
		this.invoiceBillNo = invoiceBillNo;
	}
	public Double getPatientContribution() {
		return patientContribution;
	}
	public void setPatientContribution(Double patientContribution) {
		this.patientContribution = patientContribution;
	}
	public Double getPayerContribution() {
		return payerContribution;
	}
	public void setPayerContribution(Double payerContribution) {
		this.payerContribution = payerContribution;
	}
	public String getPayerType() {
		return payerType;
	}
	public void setPayerType(String payerType) {
		this.payerType = payerType;
	}
	public String getBillType() {
		return billType;
	}
	public void setBillType(String billType) {
		this.billType = billType;
	}
	public Double getBillAmount() {
		return billAmount;
	}
	public void setBillAmount(Double billAmount) {
		this.billAmount = billAmount;
	}
	public Double getCancelAmount() {
		return cancelAmount;
	}
	public void setCancelAmount(Double cancelAmount) {
		this.cancelAmount = cancelAmount;
	}
	public Double getPaidAmt() {
		return paidAmt;
	}
	public void setPaidAmt(Double paidAmt) {
		this.paidAmt = paidAmt;
	}
	public Double getOutStandAmt() {
		return outStandAmt;
	}
	public void setOutStandAmt(Double outStandAmt) {
		this.outStandAmt = outStandAmt;
	}
	public String getEpisodeType() {
		return episodeType;
	}
	public void setEpisodeType(String episodeType) {
		this.episodeType = episodeType;
	}
	public String getReceiptNo() {
		return receiptNo;
	}
	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}
	public Double getTotAmt() {
		return totAmt;
	}
	public void setTotAmt(Double totAmt) {
		this.totAmt = totAmt;
	}
	public Double getDpst() {
		return dpst;
	}
	public void setDpst(Double dpst) {
		this.dpst = dpst;
	}
	public Double getDepositAmt() {
		return depositAmt;
	}
	public void setDepositAmt(Double depositAmt) {
		this.depositAmt = depositAmt;
	}
	public String getMedicalDisciplineDesc() {
		return medicalDisciplineDesc;
	}
	public void setMedicalDisciplineDesc(String medicalDisciplineDesc) {
		this.medicalDisciplineDesc = medicalDisciplineDesc;
	}
	
}
