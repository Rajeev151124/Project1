package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MsServicePackAprvTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsServicePackAprvTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer servicePackAprvId;
	private MasterRateTbl masterRateTbl;
    private MsCustomerSpTbl msCustomerSpTbl;
	private MsServicePackRateTbl msServicePackRateTbl;
	private MasterPayerCategoryTbl masterPayerCategoryTbl;
	private String isApproved;

	// Constructors

	/** default constructor */
	public MsServicePackAprvTbl() {
	}

	/** minimal constructor */
	public MsServicePackAprvTbl(Integer servicePackAprvId) {
		this.servicePackAprvId = servicePackAprvId;
	}

	/** full constructor */
	public MsServicePackAprvTbl(Integer servicePackAprvId,
			MasterRateTbl masterRateTbl, MsCustomerSpTbl msCustomerSpTbl,
			MsServicePackRateTbl msServicePackRateTbl,
			MasterPayerCategoryTbl masterPayerCategoryTbl, String isApproved) {
		this.servicePackAprvId = servicePackAprvId;
		this.masterRateTbl = masterRateTbl;
		this.msCustomerSpTbl = msCustomerSpTbl;
		this.msServicePackRateTbl = msServicePackRateTbl;
		this.masterPayerCategoryTbl = masterPayerCategoryTbl;
		this.isApproved = isApproved;
	}

	// Property accessors

	public Integer getServicePackAprvId() {
		return this.servicePackAprvId;
	}

	public void setServicePackAprvId(Integer servicePackAprvId) {
		this.servicePackAprvId = servicePackAprvId;
	}

	public MasterRateTbl getMasterRateTbl() {
		return this.masterRateTbl;
	}

	public void setMasterRateTbl(MasterRateTbl masterRateTbl) {
		this.masterRateTbl = masterRateTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public MsServicePackRateTbl getMsServicePackRateTbl() {
		return this.msServicePackRateTbl;
	}

	public void setMsServicePackRateTbl(
			MsServicePackRateTbl msServicePackRateTbl) {
		this.msServicePackRateTbl = msServicePackRateTbl;
	}

	public MasterPayerCategoryTbl getMasterPayerCategoryTbl() {
		return this.masterPayerCategoryTbl;
	}

	public void setMasterPayerCategoryTbl(
			MasterPayerCategoryTbl masterPayerCategoryTbl) {
		this.masterPayerCategoryTbl = masterPayerCategoryTbl;
	}

	public String getIsApproved() {
		return this.isApproved;
	}

	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
	}

}