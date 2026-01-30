package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * NursingCategoryAssgnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

/**
 * @author chl-5
 *
 */
public class NursingCategoryAssgnTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer nursingCategoryAssgnId;
	private MasterBuildingTbl masterBuildingTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterNursingStationTbl masterNursingStationTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterFloorTbl masterFloorTbl;
	private Set masterBedTbl = new HashSet(0);
	//Vector<MasterBedTbl> bed;
	ArrayList<MasterBedTbl> bed;
	// Property accessors


	public Integer getNursingCategoryAssgnId() {
		return this.nursingCategoryAssgnId;
	}

	public void setNursingCategoryAssgnId(Integer nursingCategoryAssgnId) {
		this.nursingCategoryAssgnId = nursingCategoryAssgnId;
	}

	public MasterBuildingTbl getMasterBuildingTbl() {
		return this.masterBuildingTbl;
	}

	public void setMasterBuildingTbl(MasterBuildingTbl masterBuildingTbl) {
		this.masterBuildingTbl = masterBuildingTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return this.masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterNursingStationTbl getMasterNursingStationTbl() {
		return this.masterNursingStationTbl;
	}

	public void setMasterNursingStationTbl(MasterNursingStationTbl masterNursingStationTbl) {
		this.masterNursingStationTbl = masterNursingStationTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterFloorTbl getMasterFloorTbl() {
		return this.masterFloorTbl;
	}

	public void setMasterFloorTbl(MasterFloorTbl masterFloorTbl) {
		this.masterFloorTbl = masterFloorTbl;
	}

	public Set getMasterBedTbl() {
		return masterBedTbl;
	}

	public void setMasterBedTbl(Set masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public ArrayList<MasterBedTbl> getBed() {
		return bed;
	}

	public void setBed(ArrayList<MasterBedTbl> bed) {
		this.bed = bed;
	}

	/*public Vector<MasterBedTbl> getBed() {
		return bed;
	}

	public void setBed(Vector<MasterBedTbl> bed) {
		this.bed = bed;
	}*/
	

}