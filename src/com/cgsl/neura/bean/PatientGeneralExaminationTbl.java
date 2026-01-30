package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientGeneralExaminationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientGeneralExaminationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterGeneralExaminationTbl masterGeneralExaminationTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String dcId;
	private String built;
	private String edema;
	private String decubitusThyromegaly;
	private String description;
	private Double height;
	private Double weight;
	private String bmr;
	private String bmi;
	private String headCircumference;
	private String others;
	private String captureFrom;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;
	// Constructors

	/** default constructor */
	public PatientGeneralExaminationTbl() {
	}

	/** full constructor */
	public PatientGeneralExaminationTbl(EpisodeDetailsTbl episodeDetailsTbl,
			MasterGeneralExaminationTbl masterGeneralExaminationTbl,
			PatientDetailsTbl patientDetailsTbl, String dcId, String built,
			String edema, String decubitusThyromegaly, String description,
			Double height, Double weight, String bmr, String bmi,
			String headCircumference, String others, String captureFrom) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterGeneralExaminationTbl = masterGeneralExaminationTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dcId = dcId;
		this.built = built;
		this.edema = edema;
		this.decubitusThyromegaly = decubitusThyromegaly;
		this.description = description;
		this.height = height;
		this.weight = weight;
		this.bmr = bmr;
		this.bmi = bmi;
		this.headCircumference = headCircumference;
		this.others = others;
		this.captureFrom = captureFrom;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterGeneralExaminationTbl getMasterGeneralExaminationTbl() {
		return this.masterGeneralExaminationTbl;
	}

	public void setMasterGeneralExaminationTbl(
			MasterGeneralExaminationTbl masterGeneralExaminationTbl) {
		this.masterGeneralExaminationTbl = masterGeneralExaminationTbl;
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

	public String getDcId() {
		return this.dcId;
	}

	public void setDcId(String dcId) {
		this.dcId = dcId;
	}

	public String getBuilt() {
		return this.built;
	}

	public void setBuilt(String built) {
		this.built = built;
	}

	public String getEdema() {
		return this.edema;
	}

	public void setEdema(String edema) {
		this.edema = edema;
	}

	public String getDecubitusThyromegaly() {
		return this.decubitusThyromegaly;
	}

	public void setDecubitusThyromegaly(String decubitusThyromegaly) {
		this.decubitusThyromegaly = decubitusThyromegaly;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getHeight() {
		return this.height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public Double getWeight() {
		return this.weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public String getBmr() {
		return this.bmr;
	}

	public void setBmr(String bmr) {
		this.bmr = bmr;
	}

	public String getBmi() {
		return bmi;
	}

	public void setBmi(String bmi) {
		this.bmi = bmi;
	}

	public String getHeadCircumference() {
		return this.headCircumference;
	}

	public void setHeadCircumference(String headCircumference) {
		this.headCircumference = headCircumference;
	}

	public String getOthers() {
		return this.others;
	}

	public void setOthers(String others) {
		this.others = others;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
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

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	

}