package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterBillHeadsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBillHeadsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long billHeadsId;
	private String billHeadsCode;
	private String billHeadsDesc;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDatetime;
	private String generatedby;
	private String updatedby;
	
	public Long getBillHeadsId() {
		return billHeadsId;
	}
	public void setBillHeadsId(Long billHeadsId) {
		this.billHeadsId = billHeadsId;
	}
	public String getBillHeadsCode() {
		return billHeadsCode;
	}
	public void setBillHeadsCode(String billHeadsCode) {
		this.billHeadsCode = billHeadsCode;
	}
	public String getBillHeadsDesc() {
		return billHeadsDesc;
	}
	public void setBillHeadsDesc(String billHeadsDesc) {
		this.billHeadsDesc = billHeadsDesc;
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
	public Date getUpdatedDatetime() {
		return updatedDatetime;
	}
	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}
	public String getGeneratedby() {
		return generatedby;
	}
	public void setGeneratedby(String generatedby) {
		this.generatedby = generatedby;
	}
	public String getUpdatedby() {
		return updatedby;
	}
	public void setUpdatedby(String updatedby) {
		this.updatedby = updatedby;
	}
}