package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientOrgansTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer patientOrganId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;
	private MasterOrganTbl masterOrganTbl;
	private Integer organFlag;
	private String  organRemarks;
	
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	
	private Integer bonesOfTbl;
	private String bonesOfRemarks;
	private Integer regionalLymphosalTbl;
	private String regionalLymphosalRemarks;
	private Integer leftBreastTbl;
	private String leftBreastRemarks;
	private Integer rightBreastTbl;
	private String rightBreastRemarks;
	private Integer menstraualStatus;
	private Integer perAbdomenSpecificExamTbl;
	private String perAbdomenSpecificExamRemarks;
	private Integer perRectalSpecificExamTbl;
	private String perRectalSpecificExamRemarks;
	private Integer perAbdomenExterGentaliaExamTbl;
	private String perAbdomenExterGentaliaExamRemarks;
	private Integer perRectalExamTbl;
	private String perRectalExamRemarks;
	private Integer perVaginalExamTbl;
	private String perVaginalExamRemarks;
	private Integer abdominalExamTbl;
	private String abdominalExamRemarks;
	private Integer headneckExamTbl;
	private String headneckExamRemarks;
	private Integer neurologicalExamTbl;
	private String neurologicalExamRemarks;
	private Integer thoracicExamTbl;
	private String thoracicExamRemarks;
	private Integer metasisTbl;
	private String metasisRemarks;
	private Integer GenitalExamTbl;
	private String GenitalExamTblRemarks;
	private Integer lifeStyleTbl;
	private Integer SystemicExamTbl;
	private String SystemicExamTblRemarks;
	
	
	public Integer getLifeStyleTbl() {
		return lifeStyleTbl;
	}
	public void setLifeStyleTbl(Integer lifeStyleTbl) {
		this.lifeStyleTbl = lifeStyleTbl;
	}
	public Integer getPatientOrganId() {
		return patientOrganId;
	}
	public void setPatientOrganId(Integer patientOrganId) {
		this.patientOrganId = patientOrganId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	public MasterOrganTbl getMasterOrganTbl() {
		return masterOrganTbl;
	}
	public void setMasterOrganTbl(MasterOrganTbl masterOrganTbl) {
		this.masterOrganTbl = masterOrganTbl;
	}
	public Integer getOrganFlag() {
		return organFlag;
	}
	public void setOrganFlag(Integer organFlag) {
		this.organFlag = organFlag;
	}
	public String getOrganRemarks() {
		return organRemarks;
	}
	public void setOrganRemarks(String organRemarks) {
		this.organRemarks = organRemarks;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	public Integer getBonesOfTbl() {
		return bonesOfTbl;
	}
	public void setBonesOfTbl(Integer bonesOfTbl) {
		this.bonesOfTbl = bonesOfTbl;
	}
	public String getBonesOfRemarks() {
		return bonesOfRemarks;
	}
	public void setBonesOfRemarks(String bonesOfRemarks) {
		this.bonesOfRemarks = bonesOfRemarks;
	}
	public Integer getRegionalLymphosalTbl() {
		return regionalLymphosalTbl;
	}
	public void setRegionalLymphosalTbl(Integer regionalLymphosalTbl) {
		this.regionalLymphosalTbl = regionalLymphosalTbl;
	}
	public String getRegionalLymphosalRemarks() {
		return regionalLymphosalRemarks;
	}
	public void setRegionalLymphosalRemarks(String regionalLymphosalRemarks) {
		this.regionalLymphosalRemarks = regionalLymphosalRemarks;
	}
	public Integer getLeftBreastTbl() {
		return leftBreastTbl;
	}
	public void setLeftBreastTbl(Integer leftBreastTbl) {
		this.leftBreastTbl = leftBreastTbl;
	}
	
	
	public String getRightBreastRemarks() {
		return rightBreastRemarks;
	}
	public void setRightBreastRemarks(String rightBreastRemarks) {
		this.rightBreastRemarks = rightBreastRemarks;
	}
	public Integer getMenstraualStatus() {
		return menstraualStatus;
	}
	public void setMenstraualStatus(Integer menstraualStatus) {
		this.menstraualStatus = menstraualStatus;
	}
	public Integer getPerAbdomenSpecificExamTbl() {
		return perAbdomenSpecificExamTbl;
	}
	public void setPerAbdomenSpecificExamTbl(Integer perAbdomenSpecificExamTbl) {
		this.perAbdomenSpecificExamTbl = perAbdomenSpecificExamTbl;
	}
	public String getPerAbdomenSpecificExamRemarks() {
		return perAbdomenSpecificExamRemarks;
	}
	public void setPerAbdomenSpecificExamRemarks(
			String perAbdomenSpecificExamRemarks) {
		this.perAbdomenSpecificExamRemarks = perAbdomenSpecificExamRemarks;
	}
	public Integer getPerRectalSpecificExamTbl() {
		return perRectalSpecificExamTbl;
	}
	public void setPerRectalSpecificExamTbl(Integer perRectalSpecificExamTbl) {
		this.perRectalSpecificExamTbl = perRectalSpecificExamTbl;
	}
	public String getPerRectalSpecificExamRemarks() {
		return perRectalSpecificExamRemarks;
	}
	public void setPerRectalSpecificExamRemarks(String perRectalSpecificExamRemarks) {
		this.perRectalSpecificExamRemarks = perRectalSpecificExamRemarks;
	}
	public Integer getPerAbdomenExterGentaliaExamTbl() {
		return perAbdomenExterGentaliaExamTbl;
	}
	public void setPerAbdomenExterGentaliaExamTbl(
			Integer perAbdomenExterGentaliaExamTbl) {
		this.perAbdomenExterGentaliaExamTbl = perAbdomenExterGentaliaExamTbl;
	}
	public String getPerAbdomenExterGentaliaExamRemarks() {
		return perAbdomenExterGentaliaExamRemarks;
	}
	public void setPerAbdomenExterGentaliaExamRemarks(
			String perAbdomenExterGentaliaExamRemarks) {
		this.perAbdomenExterGentaliaExamRemarks = perAbdomenExterGentaliaExamRemarks;
	}
	public Integer getPerRectalExamTbl() {
		return perRectalExamTbl;
	}
	public void setPerRectalExamTbl(Integer perRectalExamTbl) {
		this.perRectalExamTbl = perRectalExamTbl;
	}
	public String getPerRectalExamRemarks() {
		return perRectalExamRemarks;
	}
	public void setPerRectalExamRemarks(String perRectalExamRemarks) {
		this.perRectalExamRemarks = perRectalExamRemarks;
	}
	public Integer getPerVaginalExamTbl() {
		return perVaginalExamTbl;
	}
	public void setPerVaginalExamTbl(Integer perVaginalExamTbl) {
		this.perVaginalExamTbl = perVaginalExamTbl;
	}
	public String getPerVaginalExamRemarks() {
		return perVaginalExamRemarks;
	}
	public void setPerVaginalExamRemarks(String perVaginalExamRemarks) {
		this.perVaginalExamRemarks = perVaginalExamRemarks;
	}
	public Integer getAbdominalExamTbl() {
		return abdominalExamTbl;
	}
	public void setAbdominalExamTbl(Integer abdominalExamTbl) {
		this.abdominalExamTbl = abdominalExamTbl;
	}
	public String getAbdominalExamRemarks() {
		return abdominalExamRemarks;
	}
	public void setAbdominalExamRemarks(String abdominalExamRemarks) {
		this.abdominalExamRemarks = abdominalExamRemarks;
	}
	public Integer getHeadneckExamTbl() {
		return headneckExamTbl;
	}
	public void setHeadneckExamTbl(Integer headneckExamTbl) {
		this.headneckExamTbl = headneckExamTbl;
	}
	public String getHeadneckExamRemarks() {
		return headneckExamRemarks;
	}
	public void setHeadneckExamRemarks(String headneckExamRemarks) {
		this.headneckExamRemarks = headneckExamRemarks;
	}
	public Integer getNeurologicalExamTbl() {
		return neurologicalExamTbl;
	}
	public void setNeurologicalExamTbl(Integer neurologicalExamTbl) {
		this.neurologicalExamTbl = neurologicalExamTbl;
	}
	public String getNeurologicalExamRemarks() {
		return neurologicalExamRemarks;
	}
	public void setNeurologicalExamRemarks(String neurologicalExamRemarks) {
		this.neurologicalExamRemarks = neurologicalExamRemarks;
	}
	public Integer getThoracicExamTbl() {
		return thoracicExamTbl;
	}
	public void setThoracicExamTbl(Integer thoracicExamTbl) {
		this.thoracicExamTbl = thoracicExamTbl;
	}
	public String getThoracicExamRemarks() {
		return thoracicExamRemarks;
	}
	public void setThoracicExamRemarks(String thoracicExamRemarks) {
		this.thoracicExamRemarks = thoracicExamRemarks;
	}
	public String getLeftBreastRemarks() {
		return leftBreastRemarks;
	}
	public void setLeftBreastRemarks(String leftBreastRemarks) {
		this.leftBreastRemarks = leftBreastRemarks;
	}
	public Integer getRightBreastTbl() {
		return rightBreastTbl;
	}
	public void setRightBreastTbl(Integer rightBreastTbl) {
		this.rightBreastTbl = rightBreastTbl;
	}
	public Integer getMetasisTbl() {
		return metasisTbl;
	}
	public void setMetasisTbl(Integer metasisTbl) {
		this.metasisTbl = metasisTbl;
	}
	public String getMetasisRemarks() {
		return metasisRemarks;
	}
	public void setMetasisRemarks(String metasisRemarks) {
		this.metasisRemarks = metasisRemarks;
	}
	public Integer getGenitalExamTbl() {
		return GenitalExamTbl;
	}
	public void setGenitalExamTbl(Integer genitalExamTbl) {
		GenitalExamTbl = genitalExamTbl;
	}
	public String getGenitalExamTblRemarks() {
		return GenitalExamTblRemarks;
	}
	public void setGenitalExamTblRemarks(String genitalExamTblRemarks) {
		GenitalExamTblRemarks = genitalExamTblRemarks;
	}
	public Integer getSystemicExamTbl() {
		return SystemicExamTbl;
	}
	public void setSystemicExamTbl(Integer systemicExamTbl) {
		SystemicExamTbl = systemicExamTbl;
	}
	public String getSystemicExamTblRemarks() {
		return SystemicExamTblRemarks;
	}
	public void setSystemicExamTblRemarks(String systemicExamTblRemarks) {
		SystemicExamTblRemarks = systemicExamTblRemarks;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}