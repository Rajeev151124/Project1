package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * DiscountHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DiscountHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String discountId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private AuthorizeHeaderTbl authorizeHeaderTbl;
	private PatientPaymentHeaderTbl patientPaymentHeaderTbl;
	private Double totalDiscountAmount;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String authorisedBy;
	private String authorisedUser;
	private String remarks;
	private Byte isMultipleDiscount;
	private String discountOn;
	private Set paymentDetailsTbls = new HashSet(0);
	private Set discountServiceDetailsTbls = new HashSet(0);
	private PaymentDetailsTbl paymentDetailsTbl;
	/*private String billflag;
	*/
	private String billFlag;

	

	// Property accessors

	
	public PatientPaymentHeaderTbl getPatientPaymentHeaderTbl() {
		return patientPaymentHeaderTbl;
	}

	public void setPatientPaymentHeaderTbl(
			PatientPaymentHeaderTbl patientPaymentHeaderTbl) {
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
	}

	public String getDiscountId() {
		return this.discountId;
	}

	public void setDiscountId(String discountId) {
		this.discountId = discountId;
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

	public Double getTotalDiscountAmount() {
		return this.totalDiscountAmount;
	}

	public void setTotalDiscountAmount(Double totalDiscountAmount) {
		this.totalDiscountAmount = totalDiscountAmount;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getAuthorisedBy() {
		return this.authorisedBy;
	}

	public void setAuthorisedBy(String authorisedBy) {
		this.authorisedBy = authorisedBy;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Byte getIsMultipleDiscount() {
		return this.isMultipleDiscount;
	}

	public void setIsMultipleDiscount(Byte isMultipleDiscount) {
		this.isMultipleDiscount = isMultipleDiscount;
	}

	public String getDiscountOn() {
		return this.discountOn;
	}

	public void setDiscountOn(String discountOn) {
		this.discountOn = discountOn;
	}

	public Set getPaymentDetailsTbls() {
		return this.paymentDetailsTbls;
	}

	public void setPaymentDetailsTbls(Set paymentDetailsTbls) {
		this.paymentDetailsTbls = paymentDetailsTbls;
	}

	public Set getDiscountServiceDetailsTbls() {
		return this.discountServiceDetailsTbls;
	}

	public void setDiscountServiceDetailsTbls(Set discountServiceDetailsTbls) {
		this.discountServiceDetailsTbls = discountServiceDetailsTbls;
	}

	public PaymentDetailsTbl getPaymentDetailsTbl() {
		return paymentDetailsTbl;
	}

	public void setPaymentDetailsTbl(PaymentDetailsTbl paymentDetailsTbl) {
		this.paymentDetailsTbl = paymentDetailsTbl;
	}

	public String getAuthorisedUser() {
		return authorisedUser;
	}

	public void setAuthorisedUser(String authorisedUser) {
		this.authorisedUser = authorisedUser;
	}
	

	public AuthorizeHeaderTbl getAuthorizeHeaderTbl() {
		return authorizeHeaderTbl;
	}

	public void setAuthorizeHeaderTbl(AuthorizeHeaderTbl authorizeHeaderTbl) {
		this.authorizeHeaderTbl = authorizeHeaderTbl;
	}

	public String getBillFlag() {
		return billFlag;
	}

	public void setBillFlag(String billFlag) {
		this.billFlag = billFlag;
	}

	
	

}