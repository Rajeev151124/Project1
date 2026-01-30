package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class PaymentInvoiceVO extends ActionForm {

	private String patientId;
	private String companyCode;
	private Integer patientCategoryCode;
	private Date generateDate;
	private Double unAuthAmount;//unauthrize total line item amounts--DR
	private Double payingAmount;//DZ
	private Double disAmount;
	private String profitCenter;
	private String costCenter;	
	private String profitCenterByItem;
	private String deptDesc;
	private Double itemAmount;
	private Double totalBillAmt;
	private Double advanceAmt;
	private Double	authAmount;
	private	Double disByService;
	private Double amountByPayMode;
	private Integer	glAccount;
	private String luxuryTaxGlAccount;//for DMO glaccount,luxury glaccount,addmission glaccount,medical record charges
	private String	paymentType;
	private String corporateId;	
	private String userName;
	private String ipNumber;
	private String episodeId;
	private String materialId;
	private String uniqueId;
	private String refferenceNo;	
	
	
	public String getRefferenceNo() {
		return refferenceNo;
	}
	public void setRefferenceNo(String refferenceNo) {
		this.refferenceNo = refferenceNo;
	}
	public String getCostCenter() {
		return costCenter;
	}
	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}
	
	public Double getAmountByPayMode() {
		return amountByPayMode;
	}
	public void setAmountByPayMode(Double amountByPayMode) {
		this.amountByPayMode = amountByPayMode;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public Date getGenerateDate() {
		return generateDate;
	}
	public void setGenerateDate(Date generateDate) {
		this.generateDate = generateDate;
	}
	public Double getDisAmount() {
		return disAmount;
	}
	public void setDisAmount(Double disAmount) {
		this.disAmount = disAmount;
	}
	public String getProfitCenter() {
		return profitCenter;
	}
	public void setProfitCenter(String profitCenter) {
		this.profitCenter = profitCenter;
	}
	public String getProfitCenterByItem() {
		return profitCenterByItem;
	}
	public void setProfitCenterByItem(String profitCenterByItem) {
		this.profitCenterByItem = profitCenterByItem;
	}
	public String getDeptDesc() {
		return deptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}
	public Double getItemAmount() {
		return itemAmount;
	}
	public void setItemAmount(Double itemAmount) {
		this.itemAmount = itemAmount;
	}
	public Double getUnAuthAmount() {
		return unAuthAmount;
	}
	public void setUnAuthAmount(Double unAuthAmount) {
		this.unAuthAmount = unAuthAmount;
	}
	public Double getPayingAmount() {
		return payingAmount;
	}
	public void setPayingAmount(Double payingAmount) {
		this.payingAmount = payingAmount;
	}
	public Integer getPatientCategoryCode() {
		return patientCategoryCode;
	}
	public void setPatientCategoryCode(Integer patientCategoryCode) {
		this.patientCategoryCode = patientCategoryCode;
	}
	public Double getTotalBillAmt() {
		return totalBillAmt;
	}
	public void setTotalBillAmt(Double totalBillAmt) {
		this.totalBillAmt = totalBillAmt;
	}
	public Double getAdvanceAmt() {
		return advanceAmt;
	}
	public void setAdvanceAmt(Double advanceAmt) {
		this.advanceAmt = advanceAmt;
	}
	public Double getAuthAmount() {
		return authAmount;
	}
	public void setAuthAmount(Double authAmount) {
		this.authAmount = authAmount;
	}
	public Double getDisByService() {
		return disByService;
	}
	public void setDisByService(Double disByService) {
		this.disByService = disByService;
	}
	public Integer getGlAccount() {
		return glAccount;
	}
	public void setGlAccount(Integer glAccount) {
		this.glAccount = glAccount;
	}
	public String getLuxuryTaxGlAccount() {
		return luxuryTaxGlAccount;
	}
	public void setLuxuryTaxGlAccount(String luxuryTaxGlAccount) {
		this.luxuryTaxGlAccount = luxuryTaxGlAccount;
	}
	public String getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
	public String getCorporateId() {
		return corporateId;
	}
	public void setCorporateId(String corporateId) {
		this.corporateId = corporateId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getIpNumber() {
		return ipNumber;
	}
	public void setIpNumber(String ipNumber) {
		this.ipNumber = ipNumber;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getMaterialId() {
		return materialId;
	}
	public void setMaterialId(String materialId) {
		this.materialId = materialId;
	}
	public String getUniqueId() {
		return uniqueId;
	}
	public void setUniqueId(String uniqueId) {
		this.uniqueId = uniqueId;
	}
	
}