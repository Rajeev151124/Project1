package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;



@SuppressWarnings("serial")
public class RefrigeratorTemperatureRecordingTbl extends ActionForm implements java.io.Serializable {

	
	private Integer refrigeratorTempId;
	private MasterLocationTbl masterLocationTbl;
	private Date refrDate;
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	private String shftTime;
	private Double temp;
	private String remarks;
	private String nsgName;
	private String shftType;
	private String cmoName;
	private Date generatedDate;
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Double getTemp() {
		return temp;
	}
	public void setTemp(Double temp) {
		this.temp = temp;
	}
	private String generatedBy;
	private Date generatedTime;
	public Integer getRefrigeratorTempId() {
		return refrigeratorTempId;
	}
	public void setRefrigeratorTempId(Integer refrigeratorTempId) {
		this.refrigeratorTempId = refrigeratorTempId;
	}
	public Date getRefrDate() {
		return refrDate;
	}
	public void setRefrDate(Date refrDate) {
		this.refrDate = refrDate;
	}
	public String getShftTime() {
		return shftTime;
	}
	public void setShftTime(String shftTime) {
		this.shftTime = shftTime;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getNsgName() {
		return nsgName;
	}
	public void setNsgName(String nsgName) {
		this.nsgName = nsgName;
	}
	public String getShftType() {
		return shftType;
	}
	public void setShftType(String shftType) {
		this.shftType = shftType;
	}
	public String getCmoName() {
		return cmoName;
	}
	public void setCmoName(String cmoName) {
		this.cmoName = cmoName;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	
}