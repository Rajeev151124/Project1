
package com.cgsl.neura.bean;

import java.util.ArrayList;


public class PrintVO{
	private String serviceName="";
	
	private String headerName="";
	private double amount=0.00;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private ArrayList<PrintVO> itemList;
	private ArrayList<EpisodeServiceRenderedTbl> itemDetailList;
	private int serialNo=0;
	//For credit patient print
	private double payerAmount=0.00;
	private String payerId="";
	private String invoiceNo="";
	private String serviceGroupId="";
	private String serviceGroupName="";
	private ArrayList<PatientMainMenuVO> payerItemList;
	
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getHeaderName() {
		return headerName;
	}
	public void setHeaderName(String headerName) {
		this.headerName = headerName;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public ArrayList<PrintVO> getItemList() {
		return itemList;
	}
	public void setItemList(ArrayList<PrintVO> itemList) {
		this.itemList = itemList;
	}
	public int getSerialNo() {
		return serialNo;
	}
	public void setSerialNo(int serialNo) {
		this.serialNo = serialNo;
	}
	public ArrayList<EpisodeServiceRenderedTbl> getItemDetailList() {
		return itemDetailList;
	}
	public void setItemDetailList(
			ArrayList<EpisodeServiceRenderedTbl> itemDetailList) {
		this.itemDetailList = itemDetailList;
	}
	public double getPayerAmount() {
		return payerAmount;
	}
	public void setPayerAmount(double payerAmount) {
		this.payerAmount = payerAmount;
	}
	public ArrayList<PatientMainMenuVO> getPayerItemList() {
		return payerItemList;
	}
	public void setPayerItemList(ArrayList<PatientMainMenuVO> payerItemList) {
		this.payerItemList = payerItemList;
	}
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}
	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	public String getPayerId() {
		return payerId;
	}
	public void setPayerId(String payerId) {
		this.payerId = payerId;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getServiceGroupId() {
		return serviceGroupId;
	}
	public void setServiceGroupId(String serviceGroupId) {
		this.serviceGroupId = serviceGroupId;
	}
	public String getServiceGroupName() {
		return serviceGroupName;
	}
	public void setServiceGroupName(String serviceGroupName) {
		this.serviceGroupName = serviceGroupName;
	}
}