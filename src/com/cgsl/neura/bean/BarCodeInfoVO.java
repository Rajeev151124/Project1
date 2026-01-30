package com.cgsl.neura.bean;

public class BarCodeInfoVO {
	
	private String patientId;
	private String episodId;
	private String barCodeId;
	private String orderId;
	private String serviceRenderId;
	private String labSampId;
	private String containerName;
	private String serviceName;
	private byte[] barcode;
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getEpisodId() {
		return episodId;
	}
	public void setEpisodId(String episodId) {
		this.episodId = episodId;
	}
	public String getBarCodeId() {
		return barCodeId;
	}
	public void setBarCodeId(String barCodeId) {
		this.barCodeId = barCodeId;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public byte[] getBarcode() {
		return barcode;
	}
	public void setBarcode(byte[] barcode) {
		this.barcode = barcode;
	}
	public String getContainerName() {
		return containerName;
	}
	public void setContainerName(String containerName) {
		this.containerName = containerName;
	}
	public String getServiceRenderId() {
		return serviceRenderId;
	}
	public void setServiceRenderId(String serviceRenderId) {
		this.serviceRenderId = serviceRenderId;
	}
	public String getLabSampId() {
		return labSampId;
	}
	public void setLabSampId(String labSampId) {
		this.labSampId = labSampId;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	
	

}
