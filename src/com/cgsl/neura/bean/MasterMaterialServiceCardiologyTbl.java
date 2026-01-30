package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialServiceRadiologyTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialServiceCardiologyTbl extends ActionForm{

	// Fields

	private Long materialServiceRadiologyId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterCardiologyTestTypeTbl masterRadiologyTestTypeTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterFilmTypeTbl masterFilmTypeTbl;
	private MasterFilmSizeTbl masterFilmSizeTbl;
	private Integer noOfFilms;
	private String instructions;
	private String result;

	

	public Long getMaterialServiceRadiologyId() {
		return this.materialServiceRadiologyId;
	}

	public void setMaterialServiceRadiologyId(Long materialServiceRadiologyId) {
		this.materialServiceRadiologyId = materialServiceRadiologyId;
	}
	
	public MasterCardiologyTestTypeTbl getMasterRadiologyTestTypeTbl() {
		return this.masterRadiologyTestTypeTbl;
	}

	public void setMasterRadiologyTestTypeTbl(
			MasterCardiologyTestTypeTbl masterRadiologyTestTypeTbl) {
		this.masterRadiologyTestTypeTbl = masterRadiologyTestTypeTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterFilmTypeTbl getMasterFilmTypeTbl() {
		return this.masterFilmTypeTbl;
	}

	public void setMasterFilmTypeTbl(MasterFilmTypeTbl masterFilmTypeTbl) {
		this.masterFilmTypeTbl = masterFilmTypeTbl;
	}

	public MasterFilmSizeTbl getMasterFilmSizeTbl() {
		return this.masterFilmSizeTbl;
	}

	public void setMasterFilmSizeTbl(MasterFilmSizeTbl masterFilmSizeTbl) {
		this.masterFilmSizeTbl = masterFilmSizeTbl;
	}

	public Integer getNoOfFilms() {
		return this.noOfFilms;
	}

	public void setNoOfFilms(Integer noOfFilms) {
		this.noOfFilms = noOfFilms;
	}

	public String getInstructions() {
		return this.instructions;
	}

	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}

	public String getResult() {
		return this.result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

}