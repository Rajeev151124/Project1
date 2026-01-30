package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatientAccessTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class MedicalFitnessTrekkingTbl implements java.io.Serializable {

	// Fields

	private Integer  medicalFitnessId;
	private String patientId;
	private String  patientName;
	private Date  DOB;
	private String  Address;
	private String  bloodPressureReading;
	private String  underMedication;
	private String  bloodGroup;
	private String  physicalfitness;
	private String allergies;
	private MasterLocationTbl masterLocationTbl;
	
	public String getAllergies() {
		return allergies;
	}
	public void setAllergies(String allergies) {
		this.allergies = allergies;
	}
	private String usefulEmerg ;
	private String medicalexam ;
	private Date  onDate;
	private String nameOfDoctor ;
	private String degree ;
	private String regno ;
	private String signseal ;
	private String generatedBy;
	private Date generatedDate;
	
	
	
	public Integer getMedicalFitnessId() {
		return medicalFitnessId;
	}
	public void setMedicalFitnessId(Integer medicalFitnessId) {
		this.medicalFitnessId = medicalFitnessId;
	}
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public Date getDOB() {
		return DOB;
	}
	public void setDOB(Date dOB) {
		DOB = dOB;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	public String getBloodPressureReading() {
		return bloodPressureReading;
	}
	public void setBloodPressureReading(String bloodPressureReading) {
		this.bloodPressureReading = bloodPressureReading;
	}
	public String getUnderMedication() {
		return underMedication;
	}
	public void setUnderMedication(String underMedication) {
		this.underMedication = underMedication;
	}
	public String getBloodGroup() {
		return bloodGroup;
	}
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	public String getPhysicalfitness() {
		return physicalfitness;
	}
	public void setPhysicalfitness(String physicalfitness) {
		this.physicalfitness = physicalfitness;
	}
	
	public String getUsefulEmerg() {
		return usefulEmerg;
	}
	public void setUsefulEmerg(String usefulEmerg) {
		this.usefulEmerg = usefulEmerg;
	}
	public String getMedicalexam() {
		return medicalexam;
	}
	public void setMedicalexam(String medicalexam) {
		this.medicalexam = medicalexam;
	}
	public Date getOnDate() {
		return onDate;
	}
	public void setOnDate(Date onDate) {
		this.onDate = onDate;
	}
	public String getNameOfDoctor() {
		return nameOfDoctor;
	}
	public void setNameOfDoctor(String nameOfDoctor) {
		this.nameOfDoctor = nameOfDoctor;
	}
	public String getDegree() {
		return degree;
	}
	public void setDegree(String degree) {
		this.degree = degree;
	}
	public String getRegno() {
		return regno;
	}
	public void setRegno(String regno) {
		this.regno = regno;
	}
	public String getSignseal() {
		return signseal;
	}
	public void setSignseal(String signseal) {
		this.signseal = signseal;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	
	
	
	
	
	
	


}