package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterNursingStationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterNursingStationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer nursingStationId;
	private MasterFloorTbl masterFloorTbl;
	private String nursingStationDesc;
	private String nursingStationCode;
	private Set nursingCategoryAssgnTbls = new HashSet(0);
	//Vector<NursingCategoryAssgnTbl> nurseCat;
	ArrayList<NursingCategoryAssgnTbl> nurseCat;

	// Property accessors

	public Integer getNursingStationId() {
		return this.nursingStationId;
	}

	public void setNursingStationId(Integer nursingStationId) {
		this.nursingStationId = nursingStationId;
	}

	public MasterFloorTbl getMasterFloorTbl() {
		return this.masterFloorTbl;
	}

	public void setMasterFloorTbl(MasterFloorTbl masterFloorTbl) {
		this.masterFloorTbl = masterFloorTbl;
	}

	public String getNursingStationDesc() {
		return this.nursingStationDesc;
	}

	public void setNursingStationDesc(String nursingStationDesc) {
		this.nursingStationDesc = nursingStationDesc;
	}

	public String getNursingStationCode() {
		return this.nursingStationCode;
	}

	public void setNursingStationCode(String nursingStationCode) {
		this.nursingStationCode = nursingStationCode;
	}

	public Set getNursingCategoryAssgnTbls() {
		return this.nursingCategoryAssgnTbls;
	}

	public void setNursingCategoryAssgnTbls(Set nursingCategoryAssgnTbls) {
		this.nursingCategoryAssgnTbls = nursingCategoryAssgnTbls;
	}

	public ArrayList<NursingCategoryAssgnTbl> getNurseCat() {
		return nurseCat;
	}

	public void setNurseCat(ArrayList<NursingCategoryAssgnTbl> nurseCat) {
		this.nurseCat = nurseCat;
	}

	/*public Vector<NursingCategoryAssgnTbl> getNurseCat() {
		return nurseCat;
	}

	public void setNurseCat(Vector<NursingCategoryAssgnTbl> nurseCat) {
		this.nurseCat = nurseCat;
	}*/
	
	
	

}