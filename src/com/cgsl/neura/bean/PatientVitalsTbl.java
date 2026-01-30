package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientVitalsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String id;
	private MasterInductionMethodTbl masterInductionMethodTbl;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientClinicalRecordTbl patientClinicalRecordTbl;
	private PatientScreeningTbl patientScreeningTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private EmpDetailsTbl empDetailsTblByConsultantId;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private Double spo;//Changed from integer to Double
	private Double heartRate;//Changed from integer to Double
	private Double pulseRate;//Changed from integer to Double
	private Double respiratoryRate;//Changed from integer to Double
	private Double bpSbp;//Changed from integer to Double
	private Double bpDbp;//Changed from integer to Double
	private String temperatureFrom;
	private Double temperature;//Changed from integer to Double
	private Date generatedTime;
	private Date generatedDate;
	private String generatedBy;
	private String labor;
	private String comments;
	private Date vitalDate;
	private String vitalTime;
	private Double height;
	private Double weight;
	private Double bmi;
	private String painScore;
	private Double cbg;//added for vitals chart by srikar

	// EXTRA FIELDS 
	public String processName="";
	public String vitalId;
	
	// Constructors

	public String getVitalId() {
		return vitalId;
	}

	public void setVitalId(String vitalId) {
		this.vitalId = vitalId;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	

	// Property accessors

	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public MasterInductionMethodTbl getMasterInductionMethodTbl() {
		return this.masterInductionMethodTbl;
	}

	public void setMasterInductionMethodTbl(
			MasterInductionMethodTbl masterInductionMethodTbl) {
		this.masterInductionMethodTbl = masterInductionMethodTbl;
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

	public PatientClinicalRecordTbl getPatientClinicalRecordTbl() {
		return this.patientClinicalRecordTbl;
	}

	public void setPatientClinicalRecordTbl(
			PatientClinicalRecordTbl patientClinicalRecordTbl) {
		this.patientClinicalRecordTbl = patientClinicalRecordTbl;
	}

	public PatientScreeningTbl getPatientScreeningTbl() {
		return patientScreeningTbl;
	}

	public void setPatientScreeningTbl(PatientScreeningTbl patientScreeningTbl) {
		this.patientScreeningTbl = patientScreeningTbl;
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

	public EmpDetailsTbl getEmpDetailsTblByConsultantId() {
		return this.empDetailsTblByConsultantId;
	}

	public void setEmpDetailsTblByConsultantId(
			EmpDetailsTbl empDetailsTblByConsultantId) {
		this.empDetailsTblByConsultantId = empDetailsTblByConsultantId;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	/*public Integer getSpo() {
		return this.spo;
	}

	public void setSpo(Integer spo) {
		this.spo = spo;
	}

	public Integer getHeartRate() {
		return this.heartRate;
	}

	public void setHeartRate(Integer heartRate) {
		this.heartRate = heartRate;
	}

	public Integer getPulseRate() {
		return this.pulseRate;
	}

	public void setPulseRate(Integer pulseRate) {
		this.pulseRate = pulseRate;
	}

	public Integer getRespiratoryRate() {
		return this.respiratoryRate;
	}

	public void setRespiratoryRate(Integer respiratoryRate) {
		this.respiratoryRate = respiratoryRate;
	}

	public Integer getBpSbp() {
		return this.bpSbp;
	}

	public void setBpSbp(Integer bpSbp) {
		this.bpSbp = bpSbp;
	}

	public Integer getBpDbp() {
		return this.bpDbp;
	}

	public void setBpDbp(Integer bpDbp) {
		this.bpDbp = bpDbp;
	}*/
	

	public String getTemperatureFrom() {
		return this.temperatureFrom;
	}

	public Double getSpo() {
		return spo;
	}

	public void setSpo(Double spo) {
		this.spo = spo;
	}

	public Double getHeartRate() {
		return heartRate;
	}

	public void setHeartRate(Double heartRate) {
		this.heartRate = heartRate;
	}

	public Double getPulseRate() {
		return pulseRate;
	}

	public void setPulseRate(Double pulseRate) {
		this.pulseRate = pulseRate;
	}

	public Double getRespiratoryRate() {
		return respiratoryRate;
	}

	public void setRespiratoryRate(Double respiratoryRate) {
		this.respiratoryRate = respiratoryRate;
	}

	public Double getBpSbp() {
		return bpSbp;
	}

	public void setBpSbp(Double bpSbp) {
		this.bpSbp = bpSbp;
	}

	public Double getBpDbp() {
		return bpDbp;
	}

	public void setBpDbp(Double bpDbp) {
		this.bpDbp = bpDbp;
	}

	public void setTemperatureFrom(String temperatureFrom) {
		this.temperatureFrom = temperatureFrom;
	}

	public Double getTemperature() {
		return this.temperature;
	}

	public void setTemperature(Double temperature) {
		this.temperature = temperature;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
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

	public String getLabor() {
		return this.labor;
	}

	public void setLabor(String labor) {
		this.labor = labor;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Date getVitalDate() {
		return this.vitalDate;
	}

	public void setVitalDate(Date vitalDate) {
		this.vitalDate = vitalDate;
	}

	public String getVitalTime() {
		return this.vitalTime;
	}

	public void setVitalTime(String vitalTime) {
		this.vitalTime = vitalTime;
	}

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public Double getBmi() {
		return bmi;
	}

	public void setBmi(Double bmi) {
		this.bmi = bmi;
	}

	public String getPainScore() {
		return painScore;
	}

	public void setPainScore(String painScore) {
		this.painScore = painScore;
	}

	public Double getCbg() {
		return cbg;
	}

	public void setCbg(Double cbg) {
		this.cbg = cbg;
	}
	
	
}