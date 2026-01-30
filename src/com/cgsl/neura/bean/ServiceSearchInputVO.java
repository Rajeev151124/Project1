package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class ServiceSearchInputVO extends ActionForm {

	private String drugId;
    private Long molecule;
	private String category="";
	private Long drugname;
	private String serviceGroup="";
	private String department="";
	private String service="";
	private String servicePrice="";
	private String quantity="";
	private String quantityuom="";
	private String frequency="";
	private String duration="";
	private String durationuom="";
	private String route="";
	private String dosage="";
	private String priority="";
    private String storageLocation="";
    private String moleculeDesc="";
    private String drugDesc="";
    private String laboratory="";
    private String generic="";
    private int stock;
    
	public String getDrugId() {
		return drugId;
	}
	public void setDrugId(String drugId) {
		this.drugId = drugId;
	}
	public Long getMolecule() {
		return molecule;
	}
	public void setMolecule(Long molecule) {
		this.molecule = molecule;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Long getDrugname() {
		return drugname;
	}
	public void setDrugname(Long drugname) {
		this.drugname = drugname;
	}
	public String getServiceGroup() {
		return serviceGroup;
	}
	public void setServiceGroup(String serviceGroup) {
		this.serviceGroup = serviceGroup;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getServicePrice() {
		return servicePrice;
	}
	public void setServicePrice(String servicePrice) {
		this.servicePrice = servicePrice;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getQuantityuom() {
		return quantityuom;
	}
	public void setQuantityuom(String quantityuom) {
		this.quantityuom = quantityuom;
	}
	public String getFrequency() {
		return frequency;
	}
	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public String getDurationuom() {
		return durationuom;
	}
	public void setDurationuom(String durationuom) {
		this.durationuom = durationuom;
	}
	public String getRoute() {
		return route;
	}
	public void setRoute(String route) {
		this.route = route;
	}
	public String getDosage() {
		return dosage;
	}
	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	public String getStorageLocation() {
		return storageLocation;
	}
	public void setStorageLocation(String storageLocation) {
		this.storageLocation = storageLocation;
	}
	public String getMoleculeDesc() {
		return moleculeDesc;
	}
	public void setMoleculeDesc(String moleculeDesc) {
		this.moleculeDesc = moleculeDesc;
	}
	public String getDrugDesc() {
		return drugDesc;
	}
	public void setDrugDesc(String drugDesc) {
		this.drugDesc = drugDesc;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public String getLaboratory() {
		return laboratory;
	}
	public void setLaboratory(String laboratory) {
		this.laboratory = laboratory;
	}
	public String getGeneric() {
		return generic;
	}
	public void setGeneric(String generic) {
		this.generic = generic;
	}
        
}