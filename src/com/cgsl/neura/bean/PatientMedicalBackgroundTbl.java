package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatientMedicalBackgroundTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientMedicalBackgroundTbl implements java.io.Serializable {

	// Fields

	private Integer patientMedicalBackgroundId;
	private PatientScreeningTbl patientScreeningTbl;
	private Byte hasBreastProblem;
	private Byte mammogramDone;
	private Byte hadPapsSmear;
	private Byte irregularBowelHabit;
	private Byte chronicCough;
	private Integer ageOfFirstCoitus;
	private Date generatedDate;
	// Constructors

	/** default constructor */
	public PatientMedicalBackgroundTbl() {
	}

	/** full constructor */
	public PatientMedicalBackgroundTbl(PatientScreeningTbl patientScreeningTbl,
			Byte hasBreastProblem, Byte mammogramDone, Byte hadPapsSmear,
			Byte irregularBowelHabit, Byte chronicCough,
			Integer ageOfFirstCoitus) {
		this.patientScreeningTbl = patientScreeningTbl;
		this.hasBreastProblem = hasBreastProblem;
		this.mammogramDone = mammogramDone;
		this.hadPapsSmear = hadPapsSmear;
		this.irregularBowelHabit = irregularBowelHabit;
		this.chronicCough = chronicCough;
		this.ageOfFirstCoitus = ageOfFirstCoitus;
	}

	// Property accessors

	public Integer getPatientMedicalBackgroundId() {
		return this.patientMedicalBackgroundId;
	}

	public void setPatientMedicalBackgroundId(Integer patientMedicalBackgroundId) {
		this.patientMedicalBackgroundId = patientMedicalBackgroundId;
	}

	public PatientScreeningTbl getPatientScreeningTbl() {
		return this.patientScreeningTbl;
	}

	public void setPatientScreeningTbl(PatientScreeningTbl patientScreeningTbl) {
		this.patientScreeningTbl = patientScreeningTbl;
	}

	public Byte getHasBreastProblem() {
		return this.hasBreastProblem;
	}

	public void setHasBreastProblem(Byte hasBreastProblem) {
		this.hasBreastProblem = hasBreastProblem;
	}

	public Byte getMammogramDone() {
		return this.mammogramDone;
	}

	public void setMammogramDone(Byte mammogramDone) {
		this.mammogramDone = mammogramDone;
	}

	public Byte getHadPapsSmear() {
		return this.hadPapsSmear;
	}

	public void setHadPapsSmear(Byte hadPapsSmear) {
		this.hadPapsSmear = hadPapsSmear;
	}

	public Byte getIrregularBowelHabit() {
		return this.irregularBowelHabit;
	}

	public void setIrregularBowelHabit(Byte irregularBowelHabit) {
		this.irregularBowelHabit = irregularBowelHabit;
	}

	public Byte getChronicCough() {
		return this.chronicCough;
	}

	public void setChronicCough(Byte chronicCough) {
		this.chronicCough = chronicCough;
	}

	public Integer getAgeOfFirstCoitus() {
		return this.ageOfFirstCoitus;
	}

	public void setAgeOfFirstCoitus(Integer ageOfFirstCoitus) {
		this.ageOfFirstCoitus = ageOfFirstCoitus;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}