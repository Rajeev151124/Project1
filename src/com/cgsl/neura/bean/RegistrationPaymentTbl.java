package com.cgsl.neura.bean;

import java.util.Date;

/**
 * RegistrationPaymentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RegistrationPaymentTbl implements java.io.Serializable {

	// Fields

	private Integer registrationPaymentId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	// added new column 
	private EmpDetailsTbl empDetailsTbl;
	private Double paymentAmount;
	private Date paymentDate;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private String cardHolderName;
	private Long cradNo;
	private String cashReceiptNo;
	private Date chequeDate;
	private String tidNo;
	private String chequeNeftRno;
	private MasterBankTbl masterBankTbl;
	private String generatedBy;
	//Added by venky Discount
	private Double  discAmount;
	private Double disPerce;
	private Double netAmount;
	private String discountRemarks;
	private Date paymentTime;
	// Constructors

	/** default constructor */
	public RegistrationPaymentTbl() {
	}

	/** full constructor */
	
	// Property accessors

	public Integer getRegistrationPaymentId() {
		return this.registrationPaymentId;
	}

	public void setRegistrationPaymentId(Integer registrationPaymentId) {
		this.registrationPaymentId = registrationPaymentId;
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

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public Double getPaymentAmount() {
		return this.paymentAmount;
	}

	public void setPaymentAmount(Double paymentAmount) {
		this.paymentAmount = paymentAmount;
	}

	public Date getPaymentDate() {
		return this.paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getCardHolderName() {
		return cardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}

	public Long getCradNo() {
		return cradNo;
	}

	public void setCradNo(Long cradNo) {
		this.cradNo = cradNo;
	}

	public String getCashReceiptNo() {
		return cashReceiptNo;
	}

	public void setCashReceiptNo(String cashReceiptNo) {
		this.cashReceiptNo = cashReceiptNo;
	}

	public Date getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
	}

	public String getTidNo() {
		return tidNo;
	}

	public void setTidNo(String tidNo) {
		this.tidNo = tidNo;
	}

	public String getChequeNeftRno() {
		return chequeNeftRno;
	}

	public void setChequeNeftRno(String chequeNeftRno) {
		this.chequeNeftRno = chequeNeftRno;
	}

	public MasterBankTbl getMasterBankTbl() {
		return masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public Double getDiscAmount() {
		return discAmount;
	}

	public void setDiscAmount(Double discAmount) {
		this.discAmount = discAmount;
	}

	public Double getDisPerce() {
		return disPerce;
	}

	public void setDisPerce(Double disPerce) {
		this.disPerce = disPerce;
	}

	public Double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}

	public String getDiscountRemarks() {
		return discountRemarks;
	}

	public void setDiscountRemarks(String discountRemarks) {
		this.discountRemarks = discountRemarks;
	}

	public Date getPaymentTime() {
		return paymentTime;
	}

	public void setPaymentTime(Date paymentTime) {
		this.paymentTime = paymentTime;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	
	
	
}