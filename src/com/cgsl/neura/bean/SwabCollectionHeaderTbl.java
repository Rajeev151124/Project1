package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class SwabCollectionHeaderTbl extends ActionForm {
	//feilds
	private Integer swabCollectionHdrId;
	private String swabCollectionArea;
	private Date collectionDate;
	private MasterLocationTbl masterLocationTbl;
	private MasterFloorTbl masterFloorTbl;
	private MasterNursingStationTbl masterNursingStationTbl;
	private String containerType;
	private String collectedBy;
	private String investigationArea;
	private String remarks;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDate;
	private Byte resEntryFlag;
	
	public Integer getSwabCollectionHdrId() {
		return swabCollectionHdrId;
	}
	public void setSwabCollectionHdrId(Integer swabCollectionHdrId) {
		this.swabCollectionHdrId = swabCollectionHdrId;
	}
	public String getSwabCollectionArea() {
		return swabCollectionArea;
	}
	public void setSwabCollectionArea(String swabCollectionArea) {
		this.swabCollectionArea = swabCollectionArea;
	}
	public Date getCollectionDate() {
		return collectionDate;
	}
	public void setCollectionDate(Date collectionDate) {
		this.collectionDate = collectionDate;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public MasterFloorTbl getMasterFloorTbl() {
		return masterFloorTbl;
	}
	public void setMasterFloorTbl(MasterFloorTbl masterFloorTbl) {
		this.masterFloorTbl = masterFloorTbl;
	}
	public MasterNursingStationTbl getMasterNursingStationTbl() {
		return masterNursingStationTbl;
	}
	public void setMasterNursingStationTbl(
			MasterNursingStationTbl masterNursingStationTbl) {
		this.masterNursingStationTbl = masterNursingStationTbl;
	}
	public String getContainerType() {
		return containerType;
	}
	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}
	public String getCollectedBy() {
		return collectedBy;
	}
	public void setCollectedBy(String collectedBy) {
		this.collectedBy = collectedBy;
	}
	public String getInvestigationArea() {
		return investigationArea;
	}
	public void setInvestigationArea(String investigationArea) {
		this.investigationArea = investigationArea;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public Byte getResEntryFlag() {
		return resEntryFlag;
	}
	public void setResEntryFlag(Byte resEntryFlag) {
		this.resEntryFlag = resEntryFlag;
	}
	
	
	
	
	
}
