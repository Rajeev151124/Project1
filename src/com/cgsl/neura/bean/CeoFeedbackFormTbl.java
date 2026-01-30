package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * CeoFeedbackFormTbl entity. @author MyEclipse Persistence Tools
 */

public class CeoFeedbackFormTbl extends ActionForm {

	// Fields

	private Long feedbackId;
	private String feedbackDesc;
	private Long feedbackValue;
	private Date generatedDate;


	// Property accessors

	public Long getFeedbackId() {
		return this.feedbackId;
	}

	public void setFeedbackId(Long feedbackId) {
		this.feedbackId = feedbackId;
	}

	public String getFeedbackDesc() {
		return this.feedbackDesc;
	}

	public void setFeedbackDesc(String feedbackDesc) {
		this.feedbackDesc = feedbackDesc;
	}

	public Long getFeedbackValue() {
		return this.feedbackValue;
	}

	public void setFeedbackValue(Long feedbackValue) {
		this.feedbackValue = feedbackValue;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}