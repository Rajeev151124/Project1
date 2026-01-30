package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * RefundServiceDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RefundServiceDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private static final long serialVersionUID = 9078729830835792981L;
	private Long id;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private RefundHeaderTbl refundHeaderTbl;
	private Double refundAmount;
	private String reasonForRefund;
	private String authorisedBy;

	// Constructors

	/** default constructor */
	public RefundServiceDetailsTbl() {
	}

	/** full constructor */
	public RefundServiceDetailsTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			RefundHeaderTbl refundHeaderTbl, Double refundAmount,
			String reasonForRefund, String authorisedBy) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.refundHeaderTbl = refundHeaderTbl;
		this.refundAmount = refundAmount;
		this.reasonForRefund = reasonForRefund;
		this.authorisedBy = authorisedBy;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public RefundHeaderTbl getRefundHeaderTbl() {
		return this.refundHeaderTbl;
	}

	public void setRefundHeaderTbl(RefundHeaderTbl refundHeaderTbl) {
		this.refundHeaderTbl = refundHeaderTbl;
	}

	public Double getRefundAmount() {
		return this.refundAmount;
	}

	public void setRefundAmount(Double refundAmount) {
		this.refundAmount = refundAmount;
	}

	public String getReasonForRefund() {
		return this.reasonForRefund;
	}

	public void setReasonForRefund(String reasonForRefund) {
		this.reasonForRefund = reasonForRefund;
	}

	public String getAuthorisedBy() {
		return this.authorisedBy;
	}

	public void setAuthorisedBy(String authorisedBy) {
		this.authorisedBy = authorisedBy;
	}

}