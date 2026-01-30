package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPurchaseUnitTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPurchaseUnitTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer purchaseUnitId;
	private String purchaseUnitCode;
	private String purchaseUnitDesc;
	private Set purchaseUnitAssignmentTbls = new HashSet(0);
	private Set masterPayerPlanTbls = new HashSet(0);

	//new code
	
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	
	
	
	// Constructors

	/** default constructor */
	public MasterPurchaseUnitTbl() {
	}

	/** minimal constructor */
	public MasterPurchaseUnitTbl(String purchaseUnitCode) {
		this.purchaseUnitCode = purchaseUnitCode;
	}

	/** full constructor */
	public MasterPurchaseUnitTbl(String purchaseUnitCode,
			String purchaseUnitDesc, Set purchaseUnitAssignmentTbls,
			Set masterPayerPlanTbls) {
		this.purchaseUnitCode = purchaseUnitCode;
		this.purchaseUnitDesc = purchaseUnitDesc;
		this.purchaseUnitAssignmentTbls = purchaseUnitAssignmentTbls;
		this.masterPayerPlanTbls = masterPayerPlanTbls;
	}

	// Property accessors

	public Integer getPurchaseUnitId() {
		return this.purchaseUnitId;
	}

	public void setPurchaseUnitId(Integer purchaseUnitId) {
		this.purchaseUnitId = purchaseUnitId;
	}

	public String getPurchaseUnitCode() {
		return this.purchaseUnitCode;
	}

	public void setPurchaseUnitCode(String purchaseUnitCode) {
		this.purchaseUnitCode = purchaseUnitCode;
	}

	public String getPurchaseUnitDesc() {
		return this.purchaseUnitDesc;
	}

	public void setPurchaseUnitDesc(String purchaseUnitDesc) {
		this.purchaseUnitDesc = purchaseUnitDesc;
	}

	public Set getPurchaseUnitAssignmentTbls() {
		return this.purchaseUnitAssignmentTbls;
	}

	public void setPurchaseUnitAssignmentTbls(Set purchaseUnitAssignmentTbls) {
		this.purchaseUnitAssignmentTbls = purchaseUnitAssignmentTbls;
	}

	public Set getMasterPayerPlanTbls() {
		return this.masterPayerPlanTbls;
	}

	public void setMasterPayerPlanTbls(Set masterPayerPlanTbls) {
		this.masterPayerPlanTbls = masterPayerPlanTbls;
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

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}