package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PaymentDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PaymentDetailsTbl extends ActionForm implements java.io.Serializable {

	private static final long serialVersionUID = -2922596548041789511L;
	private String receiptId;
	private DiscountHeaderTbl discountHeaderTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private RefundHeaderTbl refundHeaderTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientPaymentHeaderTbl patientPaymentHeaderTbl;
	private MasterBankTbl masterBankTbl;
	private AuthorizeHeaderTbl authorizeHeaderTbl;
	private String invoiceNo;
	private Double totalAmount;
	//private String paymentMode;
	private String paymentType;
	private String cardCheckNo;
	private Byte fullPayment;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Double totalMinAmount;
	private Date validityDate;
	private String cardHolderName;
	private String cardType;
	private String approvalNo;
	private String branchName;
	private Double authorizeAmount;
	private Integer printCount;
	private String ipAddress;
	// Extra variables used for forms
	private double totalDiscount;
	private double amtPaid;
	private double utilisedAmount;
	private double dietminAmt;
	private double dietbillAmount;
	private double discAmount;
	private long serviceRender;
	private double serprice;
	private String episodeType="";	
	private String payerplanId="";
	private String discountID="";
	private double totalminAmount;
	private double amount;
	private String age="";
	private String receiptNo="";
	private String patientName="";
	private int quantity;
	private String serName="";
	private double payingAmount;
	private String gender="";
	private String consultingDr="";
	private Long consultingDrId=0l;
	private String invoiceSpNo="";
	private String billSpNo="";
	private String clearanceSpNo="";
	private String materialId="";//materialGroupSp id
	private String materialDesc="";//materialGroupSp decs
	private String materialServiceId="";//msmatServiceSp id 
	private String department="";
	private MasterPaymentModeTbl  masterPaymentModeTbl;
	private Byte authorizeFlag;
	private Double authorizedAmt;
	private Double totalAuthAmount;//sum of authorized amount based on patientid independent on episodeid 
	private MsCustomerSpTbl	msCustomerSpTbl;
	private double disByService;
	private String healthCheckName="";
	private String paymentRefNo;
	private String paymentDzRefNo;
	private Integer	renderId;
	//Govind added cols
	private Double refactor;
	private MasterCurrencyTbl masterCurrencyTbl;
	private Double partialPaidAmt;
	private boolean	partialFlag;
	private String payerName="";
	private String paymentMode="";//using in reports 
	private ArrayList<Integer> renderedList;
	private Double totalBillAmount;
	private Double patientPaidAmount;
	private Double discountAmount;
	private String corporatePaymentId;
	private Double totalPatientContribution = 0.00;
	//uday added fields
	//added fields for corporate payment
	private Double totalPayerAmount = 0.00;
	private Double totalPatientAmount = 0.00;
	private String serviceDepartMent="";
	private Long billHeadsId;
	private String patientType="";
	private String  Barcode ="";
	private String epsrtOrderId; //Added for IP Investigation Bill reprint
	//Added for opd registration scrren 
	private String billDate;
	private Byte cancelflag;   //added for advance refund
	public String getBillDate() {
		return billDate;
	}

	public void setBillDate(String billDate) {
		this.billDate = billDate;
	}
//end
	private Double partialAuthAmt = 0.00;
	public Double getPartialAuthAmt() {
		return partialAuthAmt;
	}

	public void setPartialAuthAmt(Double partialAuthAmt) {
		this.partialAuthAmt = partialAuthAmt;
	}

	private MasterBedTbl  masterBedTbl;
	
	


	public MasterBedTbl getMasterBedTbl() {
		return masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public String getCorporatePaymentId() {
		return corporatePaymentId;
	}

	public void setCorporatePaymentId(String corporatePaymentId) {
		this.corporatePaymentId = corporatePaymentId;
	}
	/**
	 * 
	 */
	// Property accessors
	
	public Double getTotalPayerAmount() {
		return totalPayerAmount;
	}

	public void setTotalPayerAmount(Double totalPayerAmount) {
		this.totalPayerAmount = totalPayerAmount;
	}

	public Double getTotalPatientAmount() {
		return totalPatientAmount;
	}

	public void setTotalPatientAmount(Double totalPatientAmount) {
		this.totalPatientAmount = totalPatientAmount;
	}
	public Double getTotalPatientContribution() {
		return totalPatientContribution;
	}

	public void setTotalPatientContribution(Double totalPatientContribution) {
		this.totalPatientContribution = totalPatientContribution;
	}
	
	public Double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}
	public String getReceiptId() {
		return receiptId;
	}

	public ArrayList<Integer> getRenderedList() {
		return renderedList;
	}

	public void setRenderedList(ArrayList<Integer> renderedList) {
		this.renderedList = renderedList;
	}

	public void setReceiptId(String receiptId) {
		this.receiptId = receiptId;
	}

	public DiscountHeaderTbl getDiscountHeaderTbl() {
		return discountHeaderTbl;
	}

	public void setDiscountHeaderTbl(DiscountHeaderTbl discountHeaderTbl) {
		this.discountHeaderTbl = discountHeaderTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public RefundHeaderTbl getRefundHeaderTbl() {
		return refundHeaderTbl;
	}

	public void setRefundHeaderTbl(RefundHeaderTbl refundHeaderTbl) {
		this.refundHeaderTbl = refundHeaderTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public PatientPaymentHeaderTbl getPatientPaymentHeaderTbl() {
		return patientPaymentHeaderTbl;
	}

	public void setPatientPaymentHeaderTbl(
			PatientPaymentHeaderTbl patientPaymentHeaderTbl) {
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

/*	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}*/

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public String getCardCheckNo() {
		return cardCheckNo;
	}

	public void setCardCheckNo(String cardCheckNo) {
		this.cardCheckNo = cardCheckNo;
	}

	public Byte getFullPayment() {
		return fullPayment;
	}

	public void setFullPayment(Byte fullPayment) {
		this.fullPayment = fullPayment;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Double getTotalMinAmount() {
		return totalMinAmount;
	}

	public void setTotalMinAmount(Double totalMinAmount) {
		this.totalMinAmount = totalMinAmount;
	}

	public Date getValidityDate() {
		return validityDate;
	}

	public void setValidityDate(Date validityDate) {
		this.validityDate = validityDate;
	}

	public String getCardHolderName() {
		return cardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public String getApprovalNo() {
		return approvalNo;
	}

	public void setApprovalNo(String approvalNo) {
		this.approvalNo = approvalNo;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public double getTotalDiscount() {
		return totalDiscount;
	}

	public void setTotalDiscount(double totalDiscount) {
		this.totalDiscount = totalDiscount;
	}

	public double getAmtPaid() {
		return amtPaid;
	}

	public void setAmtPaid(double amtPaid) {
		this.amtPaid = amtPaid;
	}

	public double getUtilisedAmount() {
		return utilisedAmount;
	}

	public void setUtilisedAmount(double utilisedAmount) {
		this.utilisedAmount = utilisedAmount;
	}

	public double getDietminAmt() {
		return dietminAmt;
	}

	public void setDietminAmt(double dietminAmt) {
		this.dietminAmt = dietminAmt;
	}

	public double getDietbillAmount() {
		return dietbillAmount;
	}

	public void setDietbillAmount(double dietbillAmount) {
		this.dietbillAmount = dietbillAmount;
	}

	public double getDiscAmount() {
		return discAmount;
	}

	public void setDiscAmount(double discAmount) {
		this.discAmount = discAmount;
	}

	public long getServiceRender() {
		return serviceRender;
	}

	public void setServiceRender(long serviceRender) {
		this.serviceRender = serviceRender;
	}

	public double getSerprice() {
		return serprice;
	}

	public void setSerprice(double serprice) {
		this.serprice = serprice;
	}

	public String getEpisodeType() {
		return episodeType;
	}

	public void setEpisodeType(String episodeType) {
		this.episodeType = episodeType;
	}

	public String getPayerplanId() {
		return payerplanId;
	}

	public void setPayerplanId(String payerplanId) {
		this.payerplanId = payerplanId;
	}

	public String getDiscountID() {
		return discountID;
	}

	public void setDiscountID(String discountID) {
		this.discountID = discountID;
	}

	public double getTotalminAmount() {
		return totalminAmount;
	}

	public void setTotalminAmount(double totalminAmount) {
		this.totalminAmount = totalminAmount;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getSerName() {
		return serName;
	}

	public void setSerName(String serName) {
		this.serName = serName;
	}

	public double getPayingAmount() {
		return payingAmount;
	}

	public void setPayingAmount(double payingAmount) {
		this.payingAmount = payingAmount;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getConsultingDr() {
		return consultingDr;
	}

	public void setConsultingDr(String consultingDr) {
		this.consultingDr = consultingDr;
	}

	public String getMaterialId() {
		return materialId;
	}

	public void setMaterialId(String materialId) {
		this.materialId = materialId;
	}

	public String getMaterialServiceId() {
		return materialServiceId;
	}

	public void setMaterialServiceId(String materialServiceId) {
		this.materialServiceId = materialServiceId;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public String getInvoiceSpNo() {
		return invoiceSpNo;
	}

	public void setInvoiceSpNo(String invoiceSpNo) {
		this.invoiceSpNo = invoiceSpNo;
	}

	public String getBillSpNo() {
		return billSpNo;
	}

	public void setBillSpNo(String billSpNo) {
		this.billSpNo = billSpNo;
	}

	public String getClearanceSpNo() {
		return clearanceSpNo;
	}

	public void setClearanceSpNo(String clearanceSpNo) {
		this.clearanceSpNo = clearanceSpNo;
	}

	public String getMaterialDesc() {
		return materialDesc;
	}

	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}

	public Byte getAuthorizeFlag() {
		return authorizeFlag;
	}

	public void setAuthorizeFlag(Byte authorizeFlag) {
		this.authorizeFlag = authorizeFlag;
	}

	public Double getAuthorizedAmt() {
		return authorizedAmt;
	}

	public void setAuthorizedAmt(Double authorizedAmt) {
		this.authorizedAmt = authorizedAmt;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getDisByService() {
		return disByService;
	}

	public void setDisByService(double disByService) {
		this.disByService = disByService;
	}

	public Double getTotalAuthAmount() {
		return totalAuthAmount;
	}

	public void setTotalAuthAmount(Double totalAuthAmount) {
		this.totalAuthAmount = totalAuthAmount;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getHealthCheckName() {
		return healthCheckName;
	}

	public void setHealthCheckName(String healthCheckName) {
		this.healthCheckName = healthCheckName;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public Double getPartialPaidAmt() {
		return partialPaidAmt;
	}

	public void setPartialPaidAmt(Double partialPaidAmt) {
		this.partialPaidAmt = partialPaidAmt;
	}

	public boolean getPartialFlag() {
		return partialFlag;
	}

	public void setPartialFlag(boolean partialFlag) {
		this.partialFlag = partialFlag;
	}

	public Double getAuthorizeAmount() {
		return authorizeAmount;
	}

	public void setAuthorizeAmount(Double authorizeAmount) {
		this.authorizeAmount = authorizeAmount;
	}

	public Integer getPrintCount() {
		return printCount;
	}

	public void setPrintCount(Integer printCount) {
		this.printCount = printCount;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getPaymentRefNo() {
		return paymentRefNo;
	}

	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
	}

	public String getPaymentDzRefNo() {
		return paymentDzRefNo;
	}

	public void setPaymentDzRefNo(String paymentDzRefNo) {
		this.paymentDzRefNo = paymentDzRefNo;
	}

	public Integer getRenderId() {
		return renderId;
	}

	public void setRenderId(Integer renderId) {
		this.renderId = renderId;
	}

	public Double getRefactor() {
		return refactor;
	}

	public void setRefactor(Double refactor) {
		this.refactor = refactor;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public Double getTotalBillAmount() {
		return totalBillAmount;
	}

	public void setTotalBillAmount(Double totalBillAmount) {
		this.totalBillAmount = totalBillAmount;
	}

	public Double getPatientPaidAmount() {
		return patientPaidAmount;
	}

	public void setPatientPaidAmount(Double patientPaidAmount) {
		this.patientPaidAmount = patientPaidAmount;
	}

	public AuthorizeHeaderTbl getAuthorizeHeaderTbl() {
		return authorizeHeaderTbl;
	}

	public void setAuthorizeHeaderTbl(AuthorizeHeaderTbl authorizeHeaderTbl) {
		this.authorizeHeaderTbl = authorizeHeaderTbl;
	}
	
	public String getServiceDepartMent() {
		return serviceDepartMent;
	}

	public void setServiceDepartMent(String serviceDepartMent) {
		this.serviceDepartMent = serviceDepartMent;
	}

	public Long getBillHeadsId() {
		return billHeadsId;
	}

	public void setBillHeadsId(Long billHeadsId) {
		this.billHeadsId = billHeadsId;
	}

	public String getPatientType() {
		return patientType;
	}

	public void setPatientType(String patientType) {
		this.patientType = patientType;
	}

	public Long getConsultingDrId() {
		return consultingDrId;
	}

	public void setConsultingDrId(Long consultingDrId) {
		this.consultingDrId = consultingDrId;
	}
	
	public String getEpsrtOrderId() {
		return epsrtOrderId;
	}

	public void setEpsrtOrderId(String epsrtOrderId) {
		this.epsrtOrderId = epsrtOrderId;
	}

	public Byte getCancelflag() {
		return cancelflag;
	}

	public void setCancelflag(Byte cancelflag) {
		this.cancelflag = cancelflag;
	}
	
}