package com.cgsl.neura.bean;

import java.util.Date;

/**
 * OnlinePaymentDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class OnlinePaymentDetailsTbl implements java.io.Serializable {

	// Fields

	private Long onlinePaymentId;
	private MasterBankTbl masterBankTbl;
	private String branchName;
	private String ifscCode;
	private String customerId;
	private String accNo;
	private Double amount;
	private String status;
	private String ramarks;
	private Byte flag;
	private String generatedBy;
	private Date generatedDate;
	private String accHolderName="";
	
	private PatientDetailsTbl patientDetailsTable;
	private EpisodeDetailsTbl episodeDetailsTable;
	private RefundHeaderTbl   refundHeaderTable;
	
	private String transferredBy="";
	private Date   transferredDate=null;
	
	//for json representation
	private String patientId;
	private String episodeId;
	private String bankName;
	// Constructors

	/** default constructor */
	public OnlinePaymentDetailsTbl() {
	}

	/** full constructor */
	public OnlinePaymentDetailsTbl(MasterBankTbl masterBankTbl,
			String branchName, String ifscCode, String customerId,
			String accNo, Double amount, String status, String ramarks,
			Byte flag, String generatedBy, Date generatedDate) {
		this.masterBankTbl = masterBankTbl;
		this.branchName = branchName;
		this.ifscCode = ifscCode;
		this.customerId = customerId;
		this.accNo = accNo;
		this.amount = amount;
		this.status = status;
		this.ramarks = ramarks;
		this.flag = flag;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Long getOnlinePaymentId() {
		return this.onlinePaymentId;
	}

	public void setOnlinePaymentId(Long onlinePaymentId) {
		this.onlinePaymentId = onlinePaymentId;
	}

	public MasterBankTbl getMasterBankTbl() {
		return this.masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public String getBranchName() {
		return this.branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getIfscCode() {
		return this.ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getCustomerId() {
		return this.customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getAccNo() {
		return this.accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRamarks() {
		return this.ramarks;
	}

	public void setRamarks(String ramarks) {
		this.ramarks = ramarks;
	}

	public Byte getFlag() {
		return this.flag;
	}

	public void setFlag(Byte flag) {
		this.flag = flag;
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

	public String getAccHolderName() {
		return accHolderName;
	}

	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}

	public PatientDetailsTbl getPatientDetailsTable() {
		return patientDetailsTable;
	}

	public void setPatientDetailsTable(PatientDetailsTbl patientDetailsTable) {
		this.patientDetailsTable = patientDetailsTable;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTable() {
		return episodeDetailsTable;
	}

	public void setEpisodeDetailsTable(EpisodeDetailsTbl episodeDetailsTable) {
		this.episodeDetailsTable = episodeDetailsTable;
	}

	public RefundHeaderTbl getRefundHeaderTable() {
		return refundHeaderTable;
	}

	public void setRefundHeaderTable(RefundHeaderTbl refundHeaderTable) {
		this.refundHeaderTable = refundHeaderTable;
	}

	public String getTransferredBy() {
		return transferredBy;
	}

	public void setTransferredBy(String transferredBy) {
		this.transferredBy = transferredBy;
	}

	public Date getTransferredDate() {
		return transferredDate;
	}

	public void setTransferredDate(Date transferredDate) {
		this.transferredDate = transferredDate;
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

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
}