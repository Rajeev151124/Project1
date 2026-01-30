package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class ServiceWorkListPharmacyVO extends ActionForm {
	
	private static final long serialVersionUID = -1604602457195808234L;
	private String serviceRenderedId;
	private String locationId;
	private String locationDesc;
	private String storeId;
	private String storeDesc;
	private String expiryDate;
	private String batch;
	private String serviceId;
	private int totquantity;
	private int usedquantity;
	private String patientId;
	private String episodeId;
	private String confirmedId;
	private String generatedBy;
	private String genrateddate;
	private String generatedTime;
	private int totalStock;
	private String materialDocumentId;
	
	
	

	/**
	 * @return
	 */
	public String getBatch() {
		return batch;
	}

	/**
	 * @return
	 */
	public String getExpiryDate() {
		return expiryDate;
	}

	/**
	 * @return
	 */
	public String getLocationDesc() {
		return locationDesc;
	}

	/**
	 * @return
	 */
	public String getLocationId() {
		return locationId;
	}


	/**
	 * @return
	 */
	public String getServiceId() {
		return serviceId;
	}

	/**
	 * @return
	 */
	public String getServiceRenderedId() {
		return serviceRenderedId;
	}

	/**
	 * @return
	 */
	public String getStoreDesc() {
		return storeDesc;
	}

	/**
	 * @return
	 */
	public String getStoreId() {
		return storeId;
	}

	/**
	 * @return
	 */
	public int getUsedquantity() {
		return usedquantity;
	}

	/**
	 * @param string
	 */
	public void setBatch(String string) {
		batch = string;
	}

	/**
	 * @param string
	 */
	public void setExpiryDate(String string) {
		expiryDate = string;
	}

	/**
	 * @param string
	 */
	public void setLocationDesc(String string) {
		locationDesc = string;
	}

	/**
	 * @param string
	 */
	public void setLocationId(String string) {
		locationId = string;
	}


	/**
	 * @param string
	 */
	public void setServiceId(String string) {
		serviceId = string;
	}

	/**
	 * @param string
	 */
	public void setServiceRenderedId(String string) {
		serviceRenderedId = string;
	}

	/**
	 * @param string
	 */
	public void setStoreDesc(String string) {
		storeDesc = string;
	}

	/**
	 * @param string
	 */
	public void setStoreId(String string) {
		storeId = string;
	}

	/**
	 * @param i
	 */
	public void setUsedquantity(int i) {
		usedquantity = i;
	}

	/**
	 * @return
	 */
	public String getConfirmedId() {
		return confirmedId;
	}

	/**
	 * @return
	 */
	public String getEpisodeId() {
		return episodeId;
	}

	/**
	 * @return
	 */
	public String getGeneratedBy() {
		return generatedBy;
	}

	/**
	 * @return
	 */
	public String getGeneratedTime() {
		return generatedTime;
	}

	/**
	 * @return
	 */
	public String getGenrateddate() {
		return genrateddate;
	}

	/**
	 * @return
	 */
	public String getPatientId() {
		return patientId;
	}

	/**
	 * @param string
	 */
	public void setConfirmedId(String string) {
		confirmedId = string;
	}

	/**
	 * @param string
	 */
	public void setEpisodeId(String string) {
		episodeId = string;
	}

	/**
	 * @param string
	 */
	public void setGeneratedBy(String string) {
		generatedBy = string;
	}

	/**
	 * @param string
	 */
	public void setGeneratedTime(String string) {
		generatedTime = string;
	}

	/**
	 * @param string
	 */
	public void setGenrateddate(String string) {
		genrateddate = string;
	}

	/**
	 * @param string
	 */
	public void setPatientId(String string) {
		patientId = string;
	}

	/**
	 * @return
	 */
	public int getTotquantity() {
		return totquantity;
	}

	/**
	 * @param i
	 */
	public void setTotquantity(int i) {
		totquantity = i;
	}

	/**
	 * @return
	 */
	public int getTotalStock() {
		return totalStock;
	}

	/**
	 * @param i
	 */
	public void setTotalStock(int i) {
		totalStock = i;
	}

	public String getMaterialDocumentId() {
		return materialDocumentId;
	}

	public void setMaterialDocumentId(String materialDocumentId) {
		this.materialDocumentId = materialDocumentId;
	}
}
