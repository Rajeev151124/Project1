package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterTestTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTestTbl extends  ActionForm implements java.io.Serializable {

	// Fields

	private Integer testId;
	private MsLaboratorySpTbl msLaboratorySpTbl;
	private MasterSpecimenSpTbl masterSpecimenSpTbl;
	private MasterUomSpTbl masterUomSpTbl;
	private MasterContainerTypeTbl masterContainerTypeTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterSpecimenVolSpTbl masterSpecimenVolSpTbl;
	private MasterMethodologySpTbl masterMethodologySpTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterTestMethodTbl masterTestMethodTbl;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private String testDesc;
	private Boolean sampleCollectionRequried;
	private Boolean outSourceSampled;
	private Boolean sensitiveResult;
	private Integer expectedTimeDays;
	private String resultType;
	private Set labSampleTbls = new HashSet(0);
	private Set assignParametersTbls = new HashSet(0);
	private Set labTestTbls = new HashSet(0);
	private Set antiCoagulantChartTbls = new HashSet(0);
	private Set pmrTbls = new HashSet(0);
	private Set labResultTbls = new HashSet(0);
	private String volumeRequired;
	private MasterSampleTypeTbl masterSampleTypeTbl;

	// Property accessors

	public Integer getTestId() {
		return this.testId;
	}

	public void setTestId(Integer testId) {
		this.testId = testId;
	}

	public MsLaboratorySpTbl getMsLaboratorySpTbl() {
		return this.msLaboratorySpTbl;
	}

	public void setMsLaboratorySpTbl(MsLaboratorySpTbl msLaboratorySpTbl) {
		this.msLaboratorySpTbl = msLaboratorySpTbl;
	}

	public MasterSpecimenSpTbl getMasterSpecimenSpTbl() {
		return this.masterSpecimenSpTbl;
	}

	public void setMasterSpecimenSpTbl(MasterSpecimenSpTbl masterSpecimenSpTbl) {
		this.masterSpecimenSpTbl = masterSpecimenSpTbl;
	}

	public MasterUomSpTbl getMasterUomSpTbl() {
		return this.masterUomSpTbl;
	}

	public void setMasterUomSpTbl(MasterUomSpTbl masterUomSpTbl) {
		this.masterUomSpTbl = masterUomSpTbl;
	}

	public MasterContainerTypeTbl getMasterContainerTypeTbl() {
		return this.masterContainerTypeTbl;
	}

	public void setMasterContainerTypeTbl(
			MasterContainerTypeTbl masterContainerTypeTbl) {
		this.masterContainerTypeTbl = masterContainerTypeTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterSpecimenVolSpTbl getMasterSpecimenVolSpTbl() {
		return this.masterSpecimenVolSpTbl;
	}

	public void setMasterSpecimenVolSpTbl(
			MasterSpecimenVolSpTbl masterSpecimenVolSpTbl) {
		this.masterSpecimenVolSpTbl = masterSpecimenVolSpTbl;
	}

	public MasterMethodologySpTbl getMasterMethodologySpTbl() {
		return this.masterMethodologySpTbl;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public void setMasterMethodologySpTbl(
			MasterMethodologySpTbl masterMethodologySpTbl) {
		this.masterMethodologySpTbl = masterMethodologySpTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public String getTestDesc() {
		return this.testDesc;
	}

	public void setTestDesc(String testDesc) {
		this.testDesc = testDesc;
	}


	public Integer getExpectedTimeDays() {
		return this.expectedTimeDays;
	}

	public void setExpectedTimeDays(Integer expectedTimeDays) {
		this.expectedTimeDays = expectedTimeDays;
	}

	public String getResultType() {
		return this.resultType;
	}

	public void setResultType(String resultType) {
		this.resultType = resultType;
	}

	public Set getLabSampleTbls() {
		return this.labSampleTbls;
	}

	public void setLabSampleTbls(Set labSampleTbls) {
		this.labSampleTbls = labSampleTbls;
	}

	public Set getAssignParametersTbls() {
		return this.assignParametersTbls;
	}

	public void setAssignParametersTbls(Set assignParametersTbls) {
		this.assignParametersTbls = assignParametersTbls;
	}

	public Set getLabTestTbls() {
		return this.labTestTbls;
	}

	public void setLabTestTbls(Set labTestTbls) {
		this.labTestTbls = labTestTbls;
	}

	public Set getAntiCoagulantChartTbls() {
		return this.antiCoagulantChartTbls;
	}

	public void setAntiCoagulantChartTbls(Set antiCoagulantChartTbls) {
		this.antiCoagulantChartTbls = antiCoagulantChartTbls;
	}

	public Set getPmrTbls() {
		return this.pmrTbls;
	}

	public void setPmrTbls(Set pmrTbls) {
		this.pmrTbls = pmrTbls;
	}

	public Set getLabResultTbls() {
		return this.labResultTbls;
	}

	public void setLabResultTbls(Set labResultTbls) {
		this.labResultTbls = labResultTbls;
	}

	public String getVolumeRequired() {
		return volumeRequired;
	}

	public void setVolumeRequired(String volumeRequired) {
		this.volumeRequired = volumeRequired;
	}

	public MasterSampleTypeTbl getMasterSampleTypeTbl() {
		return masterSampleTypeTbl;
	}

	public void setMasterSampleTypeTbl(MasterSampleTypeTbl masterSampleTypeTbl) {
		this.masterSampleTypeTbl = masterSampleTypeTbl;
	}

	
	public MasterTestMethodTbl getMasterTestMethodTbl() {
		return this.masterTestMethodTbl;
	}

	public void setMasterTestMethodTbl(MasterTestMethodTbl masterTestMethodTbl) {
		this.masterTestMethodTbl = masterTestMethodTbl;
	}

	public Boolean getSampleCollectionRequried() {
		return sampleCollectionRequried;
	}

	public void setSampleCollectionRequried(Boolean sampleCollectionRequried) {
		this.sampleCollectionRequried = sampleCollectionRequried;
	}

	public Boolean getOutSourceSampled() {
		return outSourceSampled;
	}

	public void setOutSourceSampled(Boolean outSourceSampled) {
		this.outSourceSampled = outSourceSampled;
	}

	public Boolean getSensitiveResult() {
		return sensitiveResult;
	}

	public void setSensitiveResult(Boolean sensitiveResult) {
		this.sensitiveResult = sensitiveResult;
	}

	
	
	

}