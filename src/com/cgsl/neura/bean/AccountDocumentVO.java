
package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class AccountDocumentVO extends ActionForm{
	private String documentNo="";
	private Integer seviceEntityId;
	private Integer fiscalYear;
	private String documentDateFrom="";
	private String postingDateFrom="";
	private Integer period;
	private String currency="";
	private String postingKey="";
	private long accountNo;
	private String description="";
	private double amount;
	private String postingDateTo="";
	private String documentDateTo="";
	private String fiscalYearTo="";
	private String documentNoTo="";
	private Integer costCenterId;
	
	
	public String getDocumentNo() {
		return documentNo;
	}
	public void setDocumentNo(String documentNo) {
		this.documentNo = documentNo;
	}
	public Integer getSeviceEntityId() {
		return seviceEntityId;
	}
	public void setSeviceEntityId(Integer seviceEntityId) {
		this.seviceEntityId = seviceEntityId;
	}
	public Integer getFiscalYear() {
		return fiscalYear;
	}
	public void setFiscalYear(Integer fiscalYear) {
		this.fiscalYear = fiscalYear;
	}
	public String getDocumentDateFrom() {
		return documentDateFrom;
	}
	public void setDocumentDateFrom(String documentDateFrom) {
		this.documentDateFrom = documentDateFrom;
	}
	public String getPostingDateFrom() {
		return postingDateFrom;
	}
	public void setPostingDateFrom(String postingDateFrom) {
		this.postingDateFrom = postingDateFrom;
	}
	public Integer getPeriod() {
		return period;
	}
	public void setPeriod(Integer period) {
		this.period = period;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getPostingKey() {
		return postingKey;
	}
	public void setPostingKey(String postingKey) {
		this.postingKey = postingKey;
	}
	public long getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(long accountNo) {
		this.accountNo = accountNo;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getPostingDateTo() {
		return postingDateTo;
	}
	public void setPostingDateTo(String postingDateTo) {
		this.postingDateTo = postingDateTo;
	}
	public String getDocumentDateTo() {
		return documentDateTo;
	}
	public void setDocumentDateTo(String documentDateTo) {
		this.documentDateTo = documentDateTo;
	}
	public String getFiscalYearTo() {
		return fiscalYearTo;
	}
	public void setFiscalYearTo(String fiscalYearTo) {
		this.fiscalYearTo = fiscalYearTo;
	}
	public String getDocumentNoTo() {
		return documentNoTo;
	}
	public void setDocumentNoTo(String documentNoTo) {
		this.documentNoTo = documentNoTo;
	}
	public Integer getCostCenterId() {
		return costCenterId;
	}
	public void setCostCenterId(Integer costCenterId) {
		this.costCenterId = costCenterId;
	}
	public String getGlAcName() {
		return glAcName;
	}
	public void setGlAcName(String glAcName) {
		this.glAcName = glAcName;
	}
	public String getServiceEntityName() {
		return serviceEntityName;
	}
	public void setServiceEntityName(String serviceEntityName) {
		this.serviceEntityName = serviceEntityName;
	}
	public String getCostCenterName() {
		return costCenterName;
	}
	public void setCostCenterName(String costCenterName) {
		this.costCenterName = costCenterName;
	}
	private String glAcName="";
	private String serviceEntityName="";
	private String costCenterName="";
	

}
