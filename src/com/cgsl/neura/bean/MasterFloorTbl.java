package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterFloorTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterFloorTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer floorId;
	private MasterBuildingTbl masterBuildingTbl;
	private String floorDesc;
	private String floorCode;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDatetime;
	private Set masterNursingStationTbls = new HashSet(0);


	// Property accessors

	public Integer getFloorId() {
		return this.floorId;
	}

	public void setFloorId(Integer floorId) {
		this.floorId = floorId;
	}

	public MasterBuildingTbl getMasterBuildingTbl() {
		return this.masterBuildingTbl;
	}

	public void setMasterBuildingTbl(MasterBuildingTbl masterBuildingTbl) {
		this.masterBuildingTbl = masterBuildingTbl;
	}

	public String getFloorDesc() {
		return this.floorDesc;
	}

	public void setFloorDesc(String floorDesc) {
		this.floorDesc = floorDesc;
	}

	public String getFloorCode() {
		return this.floorCode;
	}

	public void setFloorCode(String floorCode) {
		this.floorCode = floorCode;
	}

	public Set getMasterNursingStationTbls() {
		return masterNursingStationTbls;
	}

	public void setMasterNursingStationTbls(Set masterNursingStationTbls) {
		this.masterNursingStationTbls = masterNursingStationTbls;
	}
	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedDatetime() {
		return this.updatedDatetime;
	}

	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}
}