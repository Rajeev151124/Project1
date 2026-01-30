package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientPaymentApportionmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientPaymentApportionmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer paymentApportionmentId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MsCustomerSpTbl msCustomerSpTblByTpa1PayerPlanId;
	private MsCustomerSpTbl msCustomerSpTblByTpa2PayerPlanId;
	private MsCustomerSpTbl msCustomerSpTblByTpa3PayerPlanId;
	private PatientDetailsTbl patientDetailsTbl;
	private Double patientContribution;
	private Double tpa1Contribution;
	private Double tpa2Contribution;
	private Double tpa3Contribution;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private Double discountPrice;
	private Byte isNonPayer;
	private Byte isMrp;
	
	//EXTRA PARAMETERS
	private String rank="";
	private String plan;
	private String eligibility="";
	private double payer1CapAmount=0;
	private double discountAmount=0;
	private int personalrank=0;
	private double totalDiscountAmount=0;
	private double totalPatientAmount=0;
	private double totalPayerAmount=0;
	
	//extra parameter for reports purpose
    private Integer quantity;
    private Integer confirmedQty;
    private Byte isApportionment;
    

    // Constructors
    public Double getDiscountPrice() {
		return discountPrice;
	}

	public void setDiscountPrice(Double discountPrice) {
		this.discountPrice = discountPrice;
	}

	public int getPersonalrank() {
		return personalrank;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public void setPersonalrank(int personalrank) {
		this.personalrank = personalrank;
	}

	public String getPlan() {
		return plan;
	}

	public void setPlan(String plan) {
		this.plan = plan;
	}

	public String getEligibility() {
		return eligibility;
	}

	public void setEligibility(String eligibility) {
		this.eligibility = eligibility;
	}

	public double getPayer1CapAmount() {
		return payer1CapAmount;
	}

	public void setPayer1CapAmount(double payer1CapAmount) {
		this.payer1CapAmount = payer1CapAmount;
	}

	public String getRank() {
		return rank;
	}

	public void setRank(String rank) {
		this.rank = rank;
	}

	public double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public double getTotalDiscountAmount() {
		return totalDiscountAmount;
	}

	public void setTotalDiscountAmount(double totalDiscountAmount) {
		this.totalDiscountAmount = totalDiscountAmount;
	}

	public double getTotalPatientAmount() {
		return totalPatientAmount;
	}

	public void setTotalPatientAmount(double totalPatientAmount) {
		this.totalPatientAmount = totalPatientAmount;
	}

	public double getTotalPayerAmount() {
		return totalPayerAmount;
	}

	public void setTotalPayerAmount(double totalPayerAmount) {
		this.totalPayerAmount = totalPayerAmount;
	}

	

	// Property accessors

	public Integer getPaymentApportionmentId() {
		return this.paymentApportionmentId;
	}

	public void setPaymentApportionmentId(Integer paymentApportionmentId) {
		this.paymentApportionmentId = paymentApportionmentId;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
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

	public Double getPatientContribution() {
		return this.patientContribution;
	}

	public void setPatientContribution(Double patientContribution) {
		this.patientContribution = patientContribution;
	}

	public Double getTpa1Contribution() {
		return this.tpa1Contribution;
	}

	public void setTpa1Contribution(Double tpa1Contribution) {
		this.tpa1Contribution = tpa1Contribution;
	}

	public Double getTpa2Contribution() {
		return this.tpa2Contribution;
	}

	public void setTpa2Contribution(Double tpa2Contribution) {
		this.tpa2Contribution = tpa2Contribution;
	}

	public Double getTpa3Contribution() {
		return this.tpa3Contribution;
	}

	public void setTpa3Contribution(Double tpa3Contribution) {
		this.tpa3Contribution = tpa3Contribution;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public MsCustomerSpTbl getMsCustomerSpTblByTpa1PayerPlanId() {
		return msCustomerSpTblByTpa1PayerPlanId;
	}

	public void setMsCustomerSpTblByTpa1PayerPlanId(
			MsCustomerSpTbl msCustomerSpTblByTpa1PayerPlanId) {
		this.msCustomerSpTblByTpa1PayerPlanId = msCustomerSpTblByTpa1PayerPlanId;
	}

	public MsCustomerSpTbl getMsCustomerSpTblByTpa2PayerPlanId() {
		return msCustomerSpTblByTpa2PayerPlanId;
	}

	public void setMsCustomerSpTblByTpa2PayerPlanId(
			MsCustomerSpTbl msCustomerSpTblByTpa2PayerPlanId) {
		this.msCustomerSpTblByTpa2PayerPlanId = msCustomerSpTblByTpa2PayerPlanId;
	}

	public MsCustomerSpTbl getMsCustomerSpTblByTpa3PayerPlanId() {
		return msCustomerSpTblByTpa3PayerPlanId;
	}

	public void setMsCustomerSpTblByTpa3PayerPlanId(
			MsCustomerSpTbl msCustomerSpTblByTpa3PayerPlanId) {
		this.msCustomerSpTblByTpa3PayerPlanId = msCustomerSpTblByTpa3PayerPlanId;
	}

	public Integer getConfirmedQty() {
		return confirmedQty;
	}

	public void setConfirmedQty(Integer confirmedQty) {
		this.confirmedQty = confirmedQty;
	}

	public Byte getIsNonPayer() {
		return isNonPayer;
	}

	public void setIsNonPayer(Byte isNonPayer) {
		this.isNonPayer = isNonPayer;
	}

	public Byte getIsMrp() {
		return isMrp;
	}

	public void setIsMrp(Byte isMrp) {
		this.isMrp = isMrp;
	}

	public Byte getIsApportionment() {
		return isApportionment;
	}

	public void setIsApportionment(Byte isApportionment) {
		this.isApportionment = isApportionment;
	}
	
	
}