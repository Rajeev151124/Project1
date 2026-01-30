package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * ProcessingAutoclaverecentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ProcessingAutoclaverecentTbl extends ActionForm {

	// Fields

	private Long recentId;
	private ProcessingAutoclaveTbl processingAutoclaveTbl;
	private Timestamp generatedTime;
	private Date generatedDate;
	

	

	// Property accessors

	public Long getRecentId() {
		return this.recentId;
	}

	public void setRecentId(Long recentId) {
		this.recentId = recentId;
	}

	public ProcessingAutoclaveTbl getProcessingAutoclaveTbl() {
		return this.processingAutoclaveTbl;
	}

	public void setProcessingAutoclaveTbl(
			ProcessingAutoclaveTbl processingAutoclaveTbl) {
		this.processingAutoclaveTbl = processingAutoclaveTbl;
	}

	public Timestamp getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Timestamp generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	
	
	
}