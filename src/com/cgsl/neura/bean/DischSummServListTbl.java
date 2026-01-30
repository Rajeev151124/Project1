package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class DischSummServListTbl extends ActionForm implements
		java.io.Serializable {
	private DischargeSummaryNewTbl dischargeSummaryNewTbl;

	private Integer dischSummServListId;
	private String serviceGroup;
	private String serviceName;
	private String dosageDays;
	private String resultValueUom;
	private Integer quantity;
	private Date generatedDate;
	private String generatedBy;
	private Byte removeFlag;
    private Byte deleteFlag;
    private String others;

	
	
	

	public String getOthers() {
		return others;
	}

	public void setOthers(String others) {
		this.others = others;
	}

	public Byte getDeleteFlag() {
		return deleteFlag;
	}

	public void setDeleteFlag(Byte deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	public DischargeSummaryNewTbl getDischargeSummaryNewTbl() {
		return dischargeSummaryNewTbl;
	}

	public void setDischargeSummaryNewTbl(
			DischargeSummaryNewTbl dischargeSummaryNewTbl) {
		this.dischargeSummaryNewTbl = dischargeSummaryNewTbl;
	}

	public Integer getDischSummServListId() {
		return dischSummServListId;
	}

	public void setDischSummServListId(Integer dischSummServListId) {
		this.dischSummServListId = dischSummServListId;
	}

	/*
	 * public Integer getNewDischargeSummaryId() { return newDischargeSummaryId;
	 * } public void setNewDischargeSummaryId(Integer newDischargeSummaryId) {
	 * this.newDischargeSummaryId = newDischargeSummaryId; }
	 */
	public String getServiceGroup() {
		return serviceGroup;
	}

	public void setServiceGroup(String serviceGroup) {
		this.serviceGroup = serviceGroup;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getDosageDays() {
		return dosageDays;
	}

	public void setDosageDays(String dosageDays) {
		this.dosageDays = dosageDays;
	}

	public String getResultValueUom() {
		return resultValueUom;
	}

	public void setResultValueUom(String resultValueUom) {
		this.resultValueUom = resultValueUom;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Byte getRemoveFlag() {
		return removeFlag;
	}

	public void setRemoveFlag(Byte removeFlag) {
		this.removeFlag = removeFlag;
	}

}
