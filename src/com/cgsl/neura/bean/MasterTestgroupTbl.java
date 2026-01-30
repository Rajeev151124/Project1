package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterTestgroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTestgroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer testgroupId;
	private MasterContainerTypeTbl masterContainerTypeTbl;
	private MsLaboratorySpTbl msLaboratorySpTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterSpecimenVolSpTbl masterSpecimenVolSpTbl;
	private MasterSpecimenSpTbl masterSpecimenSpTbl;
	private MasterMethodologySpTbl masterMethodologySpTbl;
	private MasterSampleTypeTbl masterSampleTypeTbl;
	private MasterTestMethodTbl masterTestMethodTbl;
	private MasterLocationTbl masterLocationTbl;
	//private String methodologySpId;
//	private String specimenSpId;
	private String testGroupDesc;
	//private Long sampleCollectionRequired;
	private Boolean sampleCollectionRequired;
	//private Long outSourceSampled;
	private Boolean outSourceSampled;
	private Boolean sensitiveResult;
	private Integer exceptedTimeDays;
	//private Long containerTypeId;
	//private Long volumeRequired;
	private Integer volumeRequired;
	private String resultType;
	private Long locationId;
	private Set labSampleTbls = new HashSet(0);
	private Set labResultTbls = new HashSet(0);
	private Set labUploadImagesTbls = new HashSet(0);
	private Set labTestTbls = new HashSet(0);

	// Property accessors

	public Integer getTestgroupId() {
		return this.testgroupId;
	}

	public void setTestgroupId(Integer testgroupId) {
		this.testgroupId = testgroupId;
	}
	
	public MasterContainerTypeTbl getMasterContainerTypeTbl() {
		return masterContainerTypeTbl;
	}

	public void setMasterContainerTypeTbl(
			MasterContainerTypeTbl masterContainerTypeTbl) {
		this.masterContainerTypeTbl = masterContainerTypeTbl;
	}

	public MsLaboratorySpTbl getMsLaboratorySpTbl() {
		return this.msLaboratorySpTbl;
	}

	public void setMsLaboratorySpTbl(MsLaboratorySpTbl msLaboratorySpTbl) {
		this.msLaboratorySpTbl = msLaboratorySpTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	/*public String getMethodologySpId() {
		return methodologySpId;
	}

	public void setMethodologySpId(String methodologySpId) {
		this.methodologySpId = methodologySpId;
	}
*/
	
	public String getTestGroupDesc() {
		return this.testGroupDesc;
	}
	
	public void setTestGroupDesc(String testGroupDesc) {
		this.testGroupDesc = testGroupDesc;
	}

	public MasterSpecimenSpTbl getMasterSpecimenSpTbl() {
		return masterSpecimenSpTbl;
	}

	public void setMasterSpecimenSpTbl(MasterSpecimenSpTbl masterSpecimenSpTbl) {
		this.masterSpecimenSpTbl = masterSpecimenSpTbl;
	}

	public MasterMethodologySpTbl getMasterMethodologySpTbl() {
		return masterMethodologySpTbl;
	}

	public void setMasterMethodologySpTbl(
			MasterMethodologySpTbl masterMethodologySpTbl) {
		this.masterMethodologySpTbl = masterMethodologySpTbl;
	}

	public Boolean getSampleCollectionRequired() {
		return this.sampleCollectionRequired;
	}

	public void setSampleCollectionRequired(Boolean sampleCollectionRequired) {
		this.sampleCollectionRequired = sampleCollectionRequired;
	}

	public Boolean getOutSourceSampled() {
		return this.outSourceSampled;
	}

	public void setOutSourceSampled(Boolean outSourceSampled) {
		this.outSourceSampled = outSourceSampled;
	}

	public Integer getExceptedTimeDays() {
		return this.exceptedTimeDays;
	}

	public void setExceptedTimeDays(Integer exceptedTimeDays) {
		this.exceptedTimeDays = exceptedTimeDays;
	}

	/*public Long getContainerTypeId() {
		return this.containerTypeId;
	}

	public void setContainerTypeId(Long containerTypeId) {
		this.containerTypeId = containerTypeId;
	}*/

	
	public String getResultType() {
		return this.resultType;
	}

	public void setResultType(String resultType) {
		this.resultType = resultType;
	}

	public Long getLocationId() {
		return this.locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public Set getLabSampleTbls() {
		return this.labSampleTbls;
	}

	public void setLabSampleTbls(Set labSampleTbls) {
		this.labSampleTbls = labSampleTbls;
	}

	public Set getLabResultTbls() {
		return this.labResultTbls;
	}

	public void setLabResultTbls(Set labResultTbls) {
		this.labResultTbls = labResultTbls;
	}

	public Set getLabUploadImagesTbls() {
		return this.labUploadImagesTbls;
	}

	public void setLabUploadImagesTbls(Set labUploadImagesTbls) {
		this.labUploadImagesTbls = labUploadImagesTbls;
	}

	public Set getLabTestTbls() {
		return this.labTestTbls;
	}

	public void setLabTestTbls(Set labTestTbls) {
		this.labTestTbls = labTestTbls;
	}

	public MasterSpecimenVolSpTbl getMasterSpecimenVolSpTbl() {
		return masterSpecimenVolSpTbl;
	}

	public void setMasterSpecimenVolSpTbl(
			MasterSpecimenVolSpTbl masterSpecimenVolSpTbl) {
		this.masterSpecimenVolSpTbl = masterSpecimenVolSpTbl;
	}
	
	public MasterSampleTypeTbl getMasterSampleTypeTbl() {
		return this.masterSampleTypeTbl;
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
	
	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public Integer getVolumeRequired() {
		return this.volumeRequired;
	}

	public void setVolumeRequired(Integer volumeRequired) {
		this.volumeRequired = volumeRequired;
	}

	public Boolean getSensitiveResult() {
		return sensitiveResult;
	}

	public void setSensitiveResult(Boolean sensitiveResult) {
		this.sensitiveResult = sensitiveResult;
	}

	

	
	

}