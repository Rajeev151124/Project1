package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * IncomingInvoiceHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IncomingInvoiceHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String incomingInvoiceId;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterPaymentTermsLineitemTbl masterPaymentTermsLineitemTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterReversibleReasonTbl masterReversibleReasonTbl;
	private MasterTaxTbl masterTaxTbl;
	private String documentId;
	private String transaction;
	private Date invoiceDate;
	private Date postingDate;
	private Double taxAmount;
	private String text;
	private Date baseLineDate;
	private Date dueOnDate;
	private String discountType;
	private Double discountAmount;
	private String paymentMethod;
	private String paymentBlock;
	private Double unplannedDeliveryCost;
	private Double balance;
	private Double payAmount;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	
	//Extra variables
	public String search="";
	public String serviceEntity="";
	public String material="";
	public int POQunatity;
	public String orderUnit="";
	public double price;
	public int goodsReceive;
	public int lineItemNo;
	public String materialDocID="";
	public long gl;
	public double amount;
	public String location="";
	public int status=0;
	
	
	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public long getGl() {
		return gl;
	}

	public void setGl(long gl) {
		this.gl = gl;
	}

	public int getPOQunatity() {
		return POQunatity;
	}

	public String getOrderUnit() {
		return orderUnit;
	}

	public void setOrderUnit(String orderUnit) {
		this.orderUnit = orderUnit;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getGoodsReceive() {
		return goodsReceive;
	}

	public void setGoodsReceive(int goodsReceive) {
		this.goodsReceive = goodsReceive;
	}

	public int getLineItemNo() {
		return lineItemNo;
	}

	public void setLineItemNo(int lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public String getMaterialDocID() {
		return materialDocID;
	}

	public void setMaterialDocID(String materialDocID) {
		this.materialDocID = materialDocID;
	}

	public void setPOQunatity(int pOQunatity) {
		POQunatity = pOQunatity;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public String getServiceEntity() {
		return serviceEntity;
	}

	public void setServiceEntity(String serviceEntity) {
		this.serviceEntity = serviceEntity;
	}

	public String getSearch() {
		return search;
	}

	public void setSearch(String search) {
		this.search = search;
	}
	// Constructors
	
	/** default constructor */
	public IncomingInvoiceHeaderTbl() {
	}

	/** minimal constructor */
	public IncomingInvoiceHeaderTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	/** full constructor */
	public IncomingInvoiceHeaderTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl,
			MasterPaymentTermsLineitemTbl masterPaymentTermsLineitemTbl,
			MasterVendorTbl masterVendorTbl, String documentId,
			String transaction, Date invoiceDate, Date postingDate,
			Double taxAmount, String text, Date baseLineDate, Date dueOnDate,
			String discountType, Double discountAmount, String paymentMethod,
			String paymentBlock, Double unplannedDeliveryCost, Double balance,
			Double payAmount, Date generatedDate, String generatedBy,
			Date generatedTime) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
		this.masterPaymentTermsLineitemTbl = masterPaymentTermsLineitemTbl;
		this.masterVendorTbl = masterVendorTbl;
		this.documentId = documentId;
		this.transaction = transaction;
		this.invoiceDate = invoiceDate;
		this.postingDate = postingDate;
		this.taxAmount = taxAmount;
		this.text = text;
		this.baseLineDate = baseLineDate;
		this.dueOnDate = dueOnDate;
		this.discountType = discountType;
		this.discountAmount = discountAmount;
		this.paymentMethod = paymentMethod;
		this.paymentBlock = paymentBlock;
		this.unplannedDeliveryCost = unplannedDeliveryCost;
		this.balance = balance;
		this.payAmount = payAmount;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public String getIncomingInvoiceId() {
		return this.incomingInvoiceId;
	}

	public void setIncomingInvoiceId(String incomingInvoiceId) {
		this.incomingInvoiceId = incomingInvoiceId;
	}

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return this.masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	public MasterVendorTbl getMasterVendorTbl() {
		return this.masterVendorTbl;
	}

	public MasterPaymentTermsLineitemTbl getMasterPaymentTermsLineitemTbl() {
		return masterPaymentTermsLineitemTbl;
	}

	public void setMasterPaymentTermsLineitemTbl(
			MasterPaymentTermsLineitemTbl masterPaymentTermsLineitemTbl) {
		this.masterPaymentTermsLineitemTbl = masterPaymentTermsLineitemTbl;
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

	public String getTransaction() {
		return this.transaction;
	}

	public void setTransaction(String transaction) {
		this.transaction = transaction;
	}

	public Date getInvoiceDate() {
		return this.invoiceDate;
	}

	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public Date getPostingDate() {
		return this.postingDate;
	}

	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}

	public Double getTaxAmount() {
		return this.taxAmount;
	}

	public void setTaxAmount(Double taxAmount) {
		this.taxAmount = taxAmount;
	}

	public String getText() {
		return this.text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public Date getBaseLineDate() {
		return this.baseLineDate;
	}

	public void setBaseLineDate(Date baseLineDate) {
		this.baseLineDate = baseLineDate;
	}

	public Date getDueOnDate() {
		return this.dueOnDate;
	}

	public void setDueOnDate(Date dueOnDate) {
		this.dueOnDate = dueOnDate;
	}

	public String getDiscountType() {
		return this.discountType;
	}

	public void setDiscountType(String discountType) {
		this.discountType = discountType;
	}

	public Double getDiscountAmount() {
		return this.discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public String getPaymentMethod() {
		return this.paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getPaymentBlock() {
		return this.paymentBlock;
	}

	public void setPaymentBlock(String paymentBlock) {
		this.paymentBlock = paymentBlock;
	}

	public Double getUnplannedDeliveryCost() {
		return this.unplannedDeliveryCost;
	}

	public void setUnplannedDeliveryCost(Double unplannedDeliveryCost) {
		this.unplannedDeliveryCost = unplannedDeliveryCost;
	}

	public Double getBalance() {
		return this.balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public Double getPayAmount() {
		return this.payAmount;
	}

	public void setPayAmount(Double payAmount) {
		this.payAmount = payAmount;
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
	public MasterTaxTbl getMasterTaxTbl() {
		return masterTaxTbl;
	}
	public void setMasterTaxTbl(MasterTaxTbl masterTaxTbl) {
		this.masterTaxTbl = masterTaxTbl;
	}
}