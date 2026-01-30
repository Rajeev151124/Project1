package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;

/**
 * AdmissionCheckListTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AdmissionCheckListTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String admissionCheckListId;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private EmpDetailsTbl empDetailsTbl;
	private Date createdDate;
	private String createdBy;
	private Date checkListTime;
	private Date createdTime;
	private String identificationBand;
	private String consentForAdmissionRx;
	private String patientVulnerable;
	private String histPhysAssessment;
	private String inpatientGuideBook;
	private String patientRightsExplained;
	private String patRespExplained;
	private String painAssessRecorded;
	private String ptAwareSurroundings;
	private String explainedSafetyMeasures;
	private String thermometerIndented;
	private Set pmrTbls = new HashSet(0);
	private String remarks;

	// Constructors

	/** default constructor */
	public AdmissionCheckListTbl() {
	}

	/** minimal constructor */
	public AdmissionCheckListTbl(String admissionCheckListId, Date checkListTime) {
		this.admissionCheckListId = admissionCheckListId;
		this.checkListTime = checkListTime;
	}

	/** full constructor */
	public AdmissionCheckListTbl(String admissionCheckListId,
			MasterBedTbl masterBedTbl, EpisodeDetailsTbl episodeDetailsTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			PatientDetailsTbl patientDetailsTbl, MasterWardTbl masterWardTbl,
			EmpDetailsTbl empDetailsTbl, Date createdDate, String createdBy,
			Date checkListTime, Date createdTime, String identificationBand,
			String consentForAdmissionRx, String patientVulnerable,
			String histPhysAssessment, String inpatientGuideBook,
			String patientRightsExplained, String patRespExplained,
			String painAssessRecorded, String ptAwareSurroundings,
			String explainedSafetyMeasures, String thermometerIndented,
			Set pmrTbls) {
		this.admissionCheckListId = admissionCheckListId;
		this.masterBedTbl = masterBedTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterWardTbl = masterWardTbl;
		this.empDetailsTbl = empDetailsTbl;
		this.createdDate = createdDate;
		this.createdBy = createdBy;
		this.checkListTime = checkListTime;
		this.createdTime = createdTime;
		this.identificationBand = identificationBand;
		this.consentForAdmissionRx = consentForAdmissionRx;
		this.patientVulnerable = patientVulnerable;
		this.histPhysAssessment = histPhysAssessment;
		this.inpatientGuideBook = inpatientGuideBook;
		this.patientRightsExplained = patientRightsExplained;
		this.patRespExplained = patRespExplained;
		this.painAssessRecorded = painAssessRecorded;
		this.ptAwareSurroundings = ptAwareSurroundings;
		this.explainedSafetyMeasures = explainedSafetyMeasures;
		this.thermometerIndented = thermometerIndented;
		this.pmrTbls = pmrTbls;
	}

	// Property accessors

	public String getAdmissionCheckListId() {
		return this.admissionCheckListId;
	}

	public void setAdmissionCheckListId(String admissionCheckListId) {
		this.admissionCheckListId = admissionCheckListId;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public Date getCreatedDate() {
		return this.createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedBy() {
		return this.createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCheckListTime() {
		return this.checkListTime;
	}

	public void setCheckListTime(Date checkListTime) {
		this.checkListTime = checkListTime;
	}

	public Date getCreatedTime() {
		return this.createdTime;
	}

	public void setCreatedTime(Date createdTime) {
		this.createdTime = createdTime;
	}

	public String getIdentificationBand() {
		return this.identificationBand;
	}

	public void setIdentificationBand(String identificationBand) {
		this.identificationBand = identificationBand;
	}

	public String getConsentForAdmissionRx() {
		return this.consentForAdmissionRx;
	}

	public void setConsentForAdmissionRx(String consentForAdmissionRx) {
		this.consentForAdmissionRx = consentForAdmissionRx;
	}

	public String getPatientVulnerable() {
		return this.patientVulnerable;
	}

	public void setPatientVulnerable(String patientVulnerable) {
		this.patientVulnerable = patientVulnerable;
	}

	public String getHistPhysAssessment() {
		return this.histPhysAssessment;
	}

	public void setHistPhysAssessment(String histPhysAssessment) {
		this.histPhysAssessment = histPhysAssessment;
	}

	public String getInpatientGuideBook() {
		return this.inpatientGuideBook;
	}

	public void setInpatientGuideBook(String inpatientGuideBook) {
		this.inpatientGuideBook = inpatientGuideBook;
	}

	public String getPatientRightsExplained() {
		return this.patientRightsExplained;
	}

	public void setPatientRightsExplained(String patientRightsExplained) {
		this.patientRightsExplained = patientRightsExplained;
	}

	public String getPatRespExplained() {
		return this.patRespExplained;
	}

	public void setPatRespExplained(String patRespExplained) {
		this.patRespExplained = patRespExplained;
	}

	public String getPainAssessRecorded() {
		return this.painAssessRecorded;
	}

	public void setPainAssessRecorded(String painAssessRecorded) {
		this.painAssessRecorded = painAssessRecorded;
	}

	public String getPtAwareSurroundings() {
		return this.ptAwareSurroundings;
	}

	public void setPtAwareSurroundings(String ptAwareSurroundings) {
		this.ptAwareSurroundings = ptAwareSurroundings;
	}

	public String getExplainedSafetyMeasures() {
		return this.explainedSafetyMeasures;
	}

	public void setExplainedSafetyMeasures(String explainedSafetyMeasures) {
		this.explainedSafetyMeasures = explainedSafetyMeasures;
	}

	public String getThermometerIndented() {
		return this.thermometerIndented;
	}

	public void setThermometerIndented(String thermometerIndented) {
		this.thermometerIndented = thermometerIndented;
	}

	public Set getPmrTbls() {
		return this.pmrTbls;
	}

	public void setPmrTbls(Set pmrTbls) {
		this.pmrTbls = pmrTbls;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}