package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;

/**
 * MealPlanTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class NonMedicalServicesTbl extends ActionForm  {

	// Fields
	
	private Integer nonMedicalId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private String customerGroup;
	private Byte cancelFlag;
	private Date generatedTime;
	private String generatedBy;
	private Date updatedTime;
	private String updatedBy;
	private byte isDelete;
	
	public Integer getNonMedicalId() {
		return nonMedicalId;
	}
	public void setNonMedicalId(Integer nonMedicalId) {
		this.nonMedicalId = nonMedicalId;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}
	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}
	public String getCustomerGroup() {
		return customerGroup;
	}
	public void setCustomerGroup(String customerGroup) {
		this.customerGroup = customerGroup;
	}
	public Byte getCancelFlag() {
		return cancelFlag;
	}
	public void setCancelFlag(Byte cancelFlag) {
		this.cancelFlag = cancelFlag;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public byte getIsDelete() {
		return isDelete;
	}
	public void setIsDelete(byte isDelete) {
		this.isDelete = isDelete;
	}
	
		

}