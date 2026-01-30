package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class DischSumNewMedicaTbl extends ActionForm implements
		java.io.Serializable {

	private DischargeSummaryNewTbl dischargeSummaryNewTbl;

	private Integer dischSumNewMedicaId;
	private String drugs;
	private String generic;
	private String category;
	private String route;
	private String frequency;
	private String durationUom;
	private Integer dosageQuantity;
	private Integer duration;
	private Integer quantity;
	private Date orderDate;
	private String orderBy;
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

	public String getDrugs() {
		return drugs;
	}

	public void setDrugs(String drugs) {
		this.drugs = drugs;
	}

	public String getGeneric() {
		return generic;
	}

	public void setGeneric(String generic) {
		this.generic = generic;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getRoute() {
		return route;
	}

	public void setRoute(String route) {
		this.route = route;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	public String getDurationUom() {
		return durationUom;
	}

	public void setDurationUom(String durationUom) {
		this.durationUom = durationUom;
	}

	public Integer getDosageQuantity() {
		return dosageQuantity;
	}

	public void setDosageQuantity(Integer dosageQuantity) {
		this.dosageQuantity = dosageQuantity;
	}

	public Integer getDuration() {
		return duration;
	}

	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	public String getOrderBy() {
		return orderBy;
	}

	public void setOrderBy(String orderBy) {
		this.orderBy = orderBy;
	}

	

	public DischargeSummaryNewTbl getDischargeSummaryNewTbl() {
		return dischargeSummaryNewTbl;
	}

	public void setDischargeSummaryNewTbl(
			DischargeSummaryNewTbl dischargeSummaryNewTbl) {
		this.dischargeSummaryNewTbl = dischargeSummaryNewTbl;
	}

	public Integer getDischSumNewMedicaId() {
		return dischSumNewMedicaId;
	}

	public void setDischSumNewMedicaId(Integer dischSumNewMedicaId) {
		this.dischSumNewMedicaId = dischSumNewMedicaId;
	}
	

}
