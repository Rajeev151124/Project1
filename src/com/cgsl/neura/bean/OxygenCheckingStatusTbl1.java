package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class OxygenCheckingStatusTbl1 extends ActionForm implements java.io.Serializable {
	
	
	private Integer oxygenIdOHC1;
	private Date  oxygenDate; 
	private String  readingAmbulanceCylinder1;
	private String  readingAmbulanceCylinder2;
	private String  ohcCylinder1;
	private String  ohcCylinder2;
	private String  portableLifeKit;
	private String  nursingOfficerName;
	private String  cmoMoName;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date updatedDate;
	private Byte deleteFlag;
	private Integer locationId;
	
	
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public Integer getOxygenIdOHC1() {
		return oxygenIdOHC1;
	}
	public void setOxygenIdOHC1(Integer oxygenIdOHC1) {
		this.oxygenIdOHC1 = oxygenIdOHC1;
	}
	public Date getOxygenDate() {
		return oxygenDate;
	}
	public void setOxygenDate(Date oxygenDate) {
		this.oxygenDate = oxygenDate;
	}
	public String getReadingAmbulanceCylinder1() {
		return readingAmbulanceCylinder1;
	}
	public void setReadingAmbulanceCylinder1(String readingAmbulanceCylinder1) {
		this.readingAmbulanceCylinder1 = readingAmbulanceCylinder1;
	}
	public String getReadingAmbulanceCylinder2() {
		return readingAmbulanceCylinder2;
	}
	public void setReadingAmbulanceCylinder2(String readingAmbulanceCylinder2) {
		this.readingAmbulanceCylinder2 = readingAmbulanceCylinder2;
	}
	public String getOhcCylinder1() {
		return ohcCylinder1;
	}
	public void setOhcCylinder1(String ohcCylinder1) {
		this.ohcCylinder1 = ohcCylinder1;
	}
	public String getOhcCylinder2() {
		return ohcCylinder2;
	}
	public void setOhcCylinder2(String ohcCylinder2) {
		this.ohcCylinder2 = ohcCylinder2;
	}
	public String getPortableLifeKit() {
		return portableLifeKit;
	}
	public void setPortableLifeKit(String portableLifeKit) {
		this.portableLifeKit = portableLifeKit;
	}
	public String getNursingOfficerName() {
		return nursingOfficerName;
	}
	public void setNursingOfficerName(String nursingOfficerName) {
		this.nursingOfficerName = nursingOfficerName;
	}
	public String getCmoMoName() {
		return cmoMoName;
	}
	public void setCmoMoName(String cmoMoName) {
		this.cmoMoName = cmoMoName;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public Byte getDeleteFlag() {
		return deleteFlag;
	}
	public void setDeleteFlag(Byte deleteFlag) {
		this.deleteFlag = deleteFlag;
	}
	
	
	
	

}
