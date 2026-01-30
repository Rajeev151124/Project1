package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * OtDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OtDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private String processId;
	private String processDescription;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public OtDetailsTbl() {
	}

	/** full constructor */
	public OtDetailsTbl(String processId, String processDescription,
			String generatedBy, Date generatedDate, Date generatedTime) {
		this.processId = processId;
		this.processDescription = processDescription;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProcessId() {
		return this.processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public String getProcessDescription() {
		return this.processDescription;
	}

	public void setProcessDescription(String processDescription) {
		this.processDescription = processDescription;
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

}