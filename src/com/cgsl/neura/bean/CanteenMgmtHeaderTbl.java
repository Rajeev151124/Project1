package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class CanteenMgmtHeaderTbl extends ActionForm {	
	
	// Fields
	private String canteenMgmtHdrId;
	private MasterCanteenCustomerTbl masterCanteencustomerTbl;
    private String payMode;
	private Double totalAmt;
	private Double totalCgstAmt;
	private Double totalSgstAmt;
	private Double cgstPercentage;
	private Double sgstPercentage;
	private Double grandTotalAmt;
	private Double disPerc;
	private Double disAmt;
	private Double refundAmt;
	private Double totalAfterDisc;
	private Byte isHold;
	private Byte isReturn;
	private Byte isCancel;
	private Byte isDiscount;
	private Byte paymentFlag;
	private Integer cardNo;
	
	private String generatedBy;
	private Date generatedDateTime;
	private String cancelledBy;
	private Date cancelledDateTime;
	private String holdBy;
	private Date holdDateTime;
	private String discountBy;
	private Date discountDateTime;
	private String returnedBy;
	private Date returnedDateTime;
	
	//token
	private Integer tokenNo;
	private String tokenStatus;
	private String tokenClosedBy;
	
	//customer
	private String payStatus;
	private Byte custPayFlag;
	private String custPayGeneratedBy;
	private Date custPayGeneratedDateTime;
	
	public String getCanteenMgmtHdrId() {
		return canteenMgmtHdrId;
	}
	public void setCanteenMgmtHdrId(String canteenMgmtHdrId) {
		this.canteenMgmtHdrId = canteenMgmtHdrId;
	}
	public MasterCanteenCustomerTbl getMasterCanteencustomerTbl() {
		return masterCanteencustomerTbl;
	}
	public void setMasterCanteencustomerTbl(
			MasterCanteenCustomerTbl masterCanteencustomerTbl) {
		this.masterCanteencustomerTbl = masterCanteencustomerTbl;
	}
	public String getPayMode() {
		return payMode;
	}
	public void setPayMode(String payMode) {
		this.payMode = payMode;
	}
	public Double getTotalAmt() {
		return totalAmt;
	}
	public void setTotalAmt(Double totalAmt) {
		this.totalAmt = totalAmt;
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
	public Double getGrandTotalAmt() {
		return grandTotalAmt;
	}
	public void setGrandTotalAmt(Double grandTotalAmt) {
		this.grandTotalAmt = grandTotalAmt;
	}
	public Double getDisPerc() {
		return disPerc;
	}
	public void setDisPerc(Double disPerc) {
		this.disPerc = disPerc;
	}
	public Double getDisAmt() {
		return disAmt;
	}
	public void setDisAmt(Double disAmt) {
		this.disAmt = disAmt;
	}
	public Double getTotalAfterDisc() {
		return totalAfterDisc;
	}
	public void setTotalAfterDisc(Double totalAfterDisc) {
		this.totalAfterDisc = totalAfterDisc;
	}
	public Byte getIsHold() {
		return isHold;
	}
	public void setIsHold(Byte isHold) {
		this.isHold = isHold;
	}
	public Byte getIsReturn() {
		return isReturn;
	}
	public void setIsReturn(Byte isReturn) {
		this.isReturn = isReturn;
	}
	public Byte getIsCancel() {
		return isCancel;
	}
	public void setIsCancel(Byte isCancel) {
		this.isCancel = isCancel;
	}
	public Byte getIsDiscount() {
		return isDiscount;
	}
	public void setIsDiscount(Byte isDiscount) {
		this.isDiscount = isDiscount;
	}
	public Byte getPaymentFlag() {
		return paymentFlag;
	}
	public void setPaymentFlag(Byte paymentFlag) {
		this.paymentFlag = paymentFlag;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}
	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}
	public String getCancelledBy() {
		return cancelledBy;
	}
	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}
	public Date getCancelledDateTime() {
		return cancelledDateTime;
	}
	public void setCancelledDateTime(Date cancelledDateTime) {
		this.cancelledDateTime = cancelledDateTime;
	}
	public String getHoldBy() {
		return holdBy;
	}
	public void setHoldBy(String holdBy) {
		this.holdBy = holdBy;
	}
	public Date getHoldDateTime() {
		return holdDateTime;
	}
	public void setHoldDateTime(Date holdDateTime) {
		this.holdDateTime = holdDateTime;
	}
	public String getDiscountBy() {
		return discountBy;
	}
	public void setDiscountBy(String discountBy) {
		this.discountBy = discountBy;
	}
	public Date getDiscountDateTime() {
		return discountDateTime;
	}
	public void setDiscountDateTime(Date discountDateTime) {
		this.discountDateTime = discountDateTime;
	}
	public String getReturnedBy() {
		return returnedBy;
	}
	public void setReturnedBy(String returnedBy) {
		this.returnedBy = returnedBy;
	}
	public Date getReturnedDateTime() {
		return returnedDateTime;
	}
	public void setReturnedDateTime(Date returnedDateTime) {
		this.returnedDateTime = returnedDateTime;
	}
	public Integer getCardNo() {
		return cardNo;
	}
	public void setCardNo(Integer cardNo) {
		this.cardNo = cardNo;
	}
	public Integer getTokenNo() {
		return tokenNo;
	}
	public void setTokenNo(Integer tokenNo) {
		this.tokenNo = tokenNo;
	}
	public String getTokenStatus() {
		return tokenStatus;
	}
	public void setTokenStatus(String tokenStatus) {
		this.tokenStatus = tokenStatus;
	}
	public String getTokenClosedBy() {
		return tokenClosedBy;
	}
	public void setTokenClosedBy(String tokenClosedBy) {
		this.tokenClosedBy = tokenClosedBy;
	}
	public Double getRefundAmt() {
		return refundAmt;
	}
	public void setRefundAmt(Double refundAmt) {
		this.refundAmt = refundAmt;
	}
	public Double getCgstPercentage() {
		return cgstPercentage;
	}
	public void setCgstPercentage(Double cgstPercentage) {
		this.cgstPercentage = cgstPercentage;
	}
	public Double getSgstPercentage() {
		return sgstPercentage;
	}
	public void setSgstPercentage(Double sgstPercentage) {
		this.sgstPercentage = sgstPercentage;
	}
	public String getPayStatus() {
		return payStatus;
	}
	public void setPayStatus(String payStatus) {
		this.payStatus = payStatus;
	}
	public Byte getCustPayFlag() {
		return custPayFlag;
	}
	public void setCustPayFlag(Byte custPayFlag) {
		this.custPayFlag = custPayFlag;
	}
	public String getCustPayGeneratedBy() {
		return custPayGeneratedBy;
	}
	public void setCustPayGeneratedBy(String custPayGeneratedBy) {
		this.custPayGeneratedBy = custPayGeneratedBy;
	}
	public Date getCustPayGeneratedDateTime() {
		return custPayGeneratedDateTime;
	}
	public void setCustPayGeneratedDateTime(Date custPayGeneratedDateTime) {
		this.custPayGeneratedDateTime = custPayGeneratedDateTime;
	}
	
}
