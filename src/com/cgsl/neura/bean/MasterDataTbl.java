package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterDataTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDataTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer dataId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterTemplateTbl masterTemplateTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String fieldName;
	private String fieldValue;
	private Integer templateCount;
	private Date generatedDate;
	private String generatedBy;
	private Byte drafted; 
	private String direction;



	// Property accessors
	
	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}
	
	public Byte getDrafted() {
		return drafted;
	}

	public void setDrafted(Byte drafted) {
		this.drafted = drafted;
	}
	
	public Integer getDataId() {
		return this.dataId;
	}

	public void setDataId(Integer dataId) {
		this.dataId = dataId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterTemplateTbl getMasterTemplateTbl() {
		return this.masterTemplateTbl;
	}

	public void setMasterTemplateTbl(MasterTemplateTbl masterTemplateTbl) {
		this.masterTemplateTbl = masterTemplateTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getFieldName() {
		return this.fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getFieldValue() {
		return this.fieldValue;
	}

	public void setFieldValue(String fieldValue) {
		this.fieldValue = fieldValue;
	}

	public Integer getTemplateCount() {
		return this.templateCount;
	}

	public void setTemplateCount(Integer templateCount) {
		this.templateCount = templateCount;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

}