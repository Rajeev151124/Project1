package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MaterialGroupAmountVO extends ActionForm {

	private String materialGroupSpId;
	private String materialGroupSpDesc;
	private Double totalAmount;
	
	public String getMaterialGroupSpId() {
		return materialGroupSpId;
	}
	public void setMaterialGroupSpId(String materialGroupSpId) {
		this.materialGroupSpId = materialGroupSpId;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getMaterialGroupSpDesc() {
		return materialGroupSpDesc;
	}
	public void setMaterialGroupSpDesc(String materialGroupSpDesc) {
		this.materialGroupSpDesc = materialGroupSpDesc;
	}
	
        
}