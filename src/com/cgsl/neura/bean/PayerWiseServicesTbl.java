package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class PayerWiseServicesTbl extends ActionForm implements java.io.Serializable  {
	private Integer payerWiseServicesId;
	private MsCustAcctGrpSpTbl msCustAcctGrpSpTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String serviceAliasCode;
	private String serviceAliasName;
	private String generatedBy;
	private Date updatedDate;
	private String updatedBy;
	private String activeFlag;
	private Date generatedDate;
	
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Integer getPayerWiseServicesId() {
		return payerWiseServicesId;
	}
	public void setPayerWiseServicesId(Integer payerWiseServicesId) {
		this.payerWiseServicesId = payerWiseServicesId;
	}
	public MsCustAcctGrpSpTbl getMsCustAcctGrpSpTbl() {
		return msCustAcctGrpSpTbl;
	}
	public void setMsCustAcctGrpSpTbl(MsCustAcctGrpSpTbl msCustAcctGrpSpTbl) {
		this.msCustAcctGrpSpTbl = msCustAcctGrpSpTbl;
	}
	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}
	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}
	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return masterBillHeadsTbl;
	}
	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	public String getServiceAliasCode() {
		return serviceAliasCode;
	}
	public void setServiceAliasCode(String serviceAliasCode) {
		this.serviceAliasCode = serviceAliasCode;
	}
	public String getServiceAliasName() {
		return serviceAliasName;
	}
	public void setServiceAliasName(String serviceAliasName) {
		this.serviceAliasName = serviceAliasName;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public String getActiveFlag() {
		return activeFlag;
	}
	public void setActiveFlag(String activeFlag) {
		this.activeFlag = activeFlag;
	}
	
	
	
}
