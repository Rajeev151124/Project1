package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * PatientDiagnosisTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientDiagnosisTbl extends ActionForm implements java.io.Serializable  {

	// Fields

	private Long id;
	private MasterIcdCodesTbl masterIcdCodesTbl;
    private masterIcdCodesDllTbl masterIcdCodesDllTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String processId;
	private String digIcdCode;
	private String diagnosisType;
	private String description;
	private String digDescription;
	private String captureFrom;
	private String pageId;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;
	private Set dietPlanTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public PatientDiagnosisTbl() {
	}

	/** full constructor */
	
	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public MasterIcdCodesTbl getMasterIcdCodesTbl() {
		return this.masterIcdCodesTbl;
	}

	public void setMasterIcdCodesTbl(MasterIcdCodesTbl masterIcdCodesTbl) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public String getDigIcdCode() {
		return digIcdCode;
	}

	public void setDigIcdCode(String digIcdCode) {
		this.digIcdCode = digIcdCode;
	}

	public String getDiagnosisType() {
		return this.diagnosisType;
	}

	public void setDiagnosisType(String diagnosisType) {
		this.diagnosisType = diagnosisType;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDigDescription() {
		return this.digDescription;
	}

	public void setDigDescription(String digDescription) {
		this.digDescription = digDescription;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}
	public Set getDietPlanTbls() {
		return this.dietPlanTbls;
	}

	public void setDietPlanTbls(Set dietPlanTbls) {
		this.dietPlanTbls = dietPlanTbls;
	}

	public String getPageId() {
		return pageId;
	}

	public void setPageId(String pageId) {
		this.pageId = pageId;
	}

	public String getProcessId() {
		return processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public masterIcdCodesDllTbl getMasterIcdCodesDllTbl() {
		return masterIcdCodesDllTbl;
	}

	public void setMasterIcdCodesDllTbl(masterIcdCodesDllTbl masterIcdCodesDllTbl) {
		this.masterIcdCodesDllTbl = masterIcdCodesDllTbl;
	}
	
	
}
