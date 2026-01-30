package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPaymentTermsHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPaymentTermsHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer paymentTermsId;
	private String paymentTermsCode;
	private Set masterPaymentTermsLineitemTbls = new HashSet(0);
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;
	// Constructors

	/** default constructor */
	public MasterPaymentTermsHeaderTbl() {
	}

	/** minimal constructor */
	public MasterPaymentTermsHeaderTbl(String paymentTermsCode) {
		this.paymentTermsCode = paymentTermsCode;
	}

	/** full constructor */
	public MasterPaymentTermsHeaderTbl(String paymentTermsCode,
			Set masterPaymentTermsLineitemTbls) {
		this.paymentTermsCode = paymentTermsCode;
		this.masterPaymentTermsLineitemTbls = masterPaymentTermsLineitemTbls;
	}

	// Property accessors

	public Integer getPaymentTermsId() {
		return this.paymentTermsId;
	}

	public void setPaymentTermsId(Integer paymentTermsId) {
		this.paymentTermsId = paymentTermsId;
	}

	public String getPaymentTermsCode() {
		return this.paymentTermsCode;
	}

	public void setPaymentTermsCode(String paymentTermsCode) {
		this.paymentTermsCode = paymentTermsCode;
	}

	public Set getMasterPaymentTermsLineitemTbls() {
		return this.masterPaymentTermsLineitemTbls;
	}

	public void setMasterPaymentTermsLineitemTbls(
			Set masterPaymentTermsLineitemTbls) {
		this.masterPaymentTermsLineitemTbls = masterPaymentTermsLineitemTbls;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	
}