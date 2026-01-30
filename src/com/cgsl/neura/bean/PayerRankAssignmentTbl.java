package com.cgsl.neura.bean;

/**
 * PayerRankAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PayerRankAssignmentTbl implements java.io.Serializable {

	// Fields

	private Long payerRankAssignmentId;
	private MsCustomerSpTbl msCustomerSpTblByMainCustomerSpCode;
	private MsCustomerSpTbl msCustomerSpTblBySubCustomerSpCode;
	private Integer rank;

	// Constructors

	/** default constructor */
	public PayerRankAssignmentTbl() {
	}

	/** full constructor */
	public PayerRankAssignmentTbl(
			MsCustomerSpTbl msCustomerSpTblByMainCustomerSpCode,
			MsCustomerSpTbl msCustomerSpTblBySubCustomerSpCode, Integer rank) {
		this.msCustomerSpTblByMainCustomerSpCode = msCustomerSpTblByMainCustomerSpCode;
		this.msCustomerSpTblBySubCustomerSpCode = msCustomerSpTblBySubCustomerSpCode;
		this.rank = rank;
	}

	// Property accessors

	public Long getPayerRankAssignmentId() {
		return this.payerRankAssignmentId;
	}

	public void setPayerRankAssignmentId(Long payerRankAssignmentId) {
		this.payerRankAssignmentId = payerRankAssignmentId;
	}

	public MsCustomerSpTbl getMsCustomerSpTblByMainCustomerSpCode() {
		return this.msCustomerSpTblByMainCustomerSpCode;
	}

	public void setMsCustomerSpTblByMainCustomerSpCode(
			MsCustomerSpTbl msCustomerSpTblByMainCustomerSpCode) {
		this.msCustomerSpTblByMainCustomerSpCode = msCustomerSpTblByMainCustomerSpCode;
	}

	public MsCustomerSpTbl getMsCustomerSpTblBySubCustomerSpCode() {
		return this.msCustomerSpTblBySubCustomerSpCode;
	}

	public void setMsCustomerSpTblBySubCustomerSpCode(
			MsCustomerSpTbl msCustomerSpTblBySubCustomerSpCode) {
		this.msCustomerSpTblBySubCustomerSpCode = msCustomerSpTblBySubCustomerSpCode;
	}

	public Integer getRank() {
		return this.rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

}