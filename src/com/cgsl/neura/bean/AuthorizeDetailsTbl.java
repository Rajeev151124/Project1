package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * AuthorizeDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AuthorizeDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long authorizeDetailsId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private AuthorizeHeaderTbl authorizeHeaderTbl;
	private PaymentDetailsTbl paymentDetailsTbl;
	private Double amount;
	private Double secondamount ;

	// Constructors

	/** default constructor */
	public AuthorizeDetailsTbl() {
	}

	/** full constructor */
	public AuthorizeDetailsTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			AuthorizeHeaderTbl authorizeHeaderTbl,PaymentDetailsTbl paymentDetailsTbl, Double amount) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.authorizeHeaderTbl = authorizeHeaderTbl;
		this.amount = amount;
		this.paymentDetailsTbl=paymentDetailsTbl;
	}

	// Property accessors

	public Long getAuthorizeDetailsId() {
		return this.authorizeDetailsId;
	}

	public void setAuthorizeDetailsId(Long authorizeDetailsId) {
		this.authorizeDetailsId = authorizeDetailsId;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public AuthorizeHeaderTbl getAuthorizeHeaderTbl() {
		return this.authorizeHeaderTbl;
	}

	public void setAuthorizeHeaderTbl(AuthorizeHeaderTbl authorizeHeaderTbl) {
		this.authorizeHeaderTbl = authorizeHeaderTbl;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Double getSecondamount() {
		return secondamount;
	}

	public void setSecondamount(Double secondamount) {
		this.secondamount = secondamount;
	}

	public PaymentDetailsTbl getPaymentDetailsTbl() {
		return paymentDetailsTbl;
	}

	public void setPaymentDetailsTbl(PaymentDetailsTbl paymentDetailsTbl) {
		this.paymentDetailsTbl = paymentDetailsTbl;
	}

	

}