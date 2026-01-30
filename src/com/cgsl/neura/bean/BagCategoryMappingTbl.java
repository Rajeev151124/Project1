package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;


@SuppressWarnings({"rawtypes","unchecked", "serial"})
public class BagCategoryMappingTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer bcmId;
	private String bagColorCode;
	private String wasteQty;
	private MasterLocationTbl masterLocationTbl;
	private String generatedBy;
	public String getWasteQty() {
		return wasteQty;
	}
	public void setWasteQty(String wasteQty) {
		this.wasteQty = wasteQty;
	}
	public Integer getBcmId() {
		return bcmId;
	}
	public void setBcmId(Integer bcmId) {
		this.bcmId = bcmId;
	}
	public String getBagColorCode() {
		return bagColorCode;
	}
	public void setBagColorCode(String bagColorCode) {
		this.bagColorCode = bagColorCode;
	}
	
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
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
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	private Date generatedDate;
	private Date generatedTime;
	
}