package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPayerRtStrucTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPayerRtStrucTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer payerRtStrucId;
	private MasterRateTypeTbl masterRateTypeTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private Double serviceCharge;
	private Date validityFrom;
	private Date validityTo;
	private Set masterPayerRtDtlsTbls = new HashSet(0);
	
	public Integer getPayerRtStrucId() {
		return payerRtStrucId;
	}
	public void setPayerRtStrucId(Integer payerRtStrucId) {
		this.payerRtStrucId = payerRtStrucId;
	}
	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}
	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}
	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}
	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}
	public Double getServiceCharge() {
		return serviceCharge;
	}
	public void setServiceCharge(Double serviceCharge) {
		this.serviceCharge = serviceCharge;
	}
	public Date getValidityFrom() {
		return validityFrom;
	}
	public void setValidityFrom(Date validityFrom) {
		this.validityFrom = validityFrom;
	}
	public Date getValidityTo() {
		return validityTo;
	}
	public void setValidityTo(Date validityTo) {
		this.validityTo = validityTo;
	}
	public Set getMasterPayerRtDtlsTbls() {
		return masterPayerRtDtlsTbls;
	}
	public void setMasterPayerRtDtlsTbls(Set masterPayerRtDtlsTbls) {
		this.masterPayerRtDtlsTbls = masterPayerRtDtlsTbls;
	}

	
}