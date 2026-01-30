package com.cgsl.neura.bean;

public class FinancialReportVO {
	
	private Double amount;
	private Integer receiptCount;
	private String paymentModeDesc;
	private Integer paymentModeId;
	private Double refunsAmount;
	
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public Integer getReceiptCount() {
		return receiptCount;
	}
	public void setReceiptCount(Integer receiptCount) {
		this.receiptCount = receiptCount;
	}
	public Integer getPaymentModeId() {
		return paymentModeId;
	}
	public void setPaymentModeId(Integer paymentModeId) {
		this.paymentModeId = paymentModeId;
	}
	public String getPaymentModeDesc() {
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(String paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	
	
	public Double getRefunsAmount() {
		return refunsAmount;
	}
	public void setRefunsAmount(Double refunsAmount) {
		this.refunsAmount = refunsAmount;
	}
	public FinancialReportVO(Double amount, Integer receiptCount,
			 String paymentModeDesc,Integer paymentModeId,Double refunsAmount) {
		super();
		this.amount = amount;
		this.receiptCount = receiptCount;
		this.paymentModeDesc = paymentModeDesc;
		this.paymentModeId = paymentModeId;
		this.refunsAmount	=	refunsAmount;
	}
	/*public FinancialReportVO(Double amount, Integer receiptCount,
			 String paymentModeDesc,Integer paymentModeId) {
		super();
		this.amount = amount;
		this.receiptCount = receiptCount;
		this.paymentModeDesc = paymentModeDesc;
		this.paymentModeId = paymentModeId;
		
	}*/
	
	
	
}
