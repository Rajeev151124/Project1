package com.cgsl.neura.hrBean;


import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterNationalityTbl;
import com.cgsl.neura.bean.MasterReligionTbl;
import com.cgsl.neura.bean.MasterStateTbl;

/**
 * EmployeePersonalDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class EmployeePersonalDetailsTbl implements java.io.Serializable {

	// Fields

	private Integer employeePersonalId;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private MasterGenderTbl masterGenderTbl;
	private MasterStateTbl masterStateTbl;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private EmployeeFamilyMemberDependentsTbl employeeFamilyMemberDependentsTbl;
	private MasterReligionTbl masterReligionTbl;
	private MasterNationalityTbl masterNationalityTbl;
	private MasterCountryTbl masterCountryTbl;
	private String empName;
	private Date birthDate;
	private String martialStatus;
	private String birthPlace;
	private Date marriageDate;
	private Long numberOfChild;
	private Date actualDateOfBirth;
	private String identificationMark;
	private String physicalInfirmity;
	private Date examinationDate;
	private String results;
	private Date lastExamination;
	private String diagnosis;
	private Double height;
	private Double weight;
	private Double waist;
	private Double eyeSight;
	private String thoracicCircumInh;
	private String thoracicCircumExh;
	private String physicalConstitution;
	private String nutrition;
	private String rhFactor;
	private String sensitization;
	private String influenzaVaccinat;
	private String tetanusVaccination;
	private String otherVaccinations;
	private String stateOfHealth;
	private String workCapacity;
	private String medicalPathology;
	private String surgicalPathology;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date since;
	private Set employeeFamilyMemberDependentsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public EmployeePersonalDetailsTbl() {
	}

	/** minimal constructor */
	public EmployeePersonalDetailsTbl(Integer employeePersonalId) {
		this.employeePersonalId = employeePersonalId;
	}

	/** full constructor */
	public EmployeePersonalDetailsTbl(
			Integer employeePersonalId,
			EmployeeProfDetailsTbl employeeProfDetailsTbl,
			MasterGenderTbl masterGenderTbl,
			MasterStateTbl masterStateTbl,
			MasterBloodGroupTbl masterBloodGroupTbl,
			EmployeeFamilyMemberDependentsTbl employeeFamilyMemberDependentsTbl,
			MasterReligionTbl masterReligionTbl,
			MasterNationalityTbl masterNationalityTbl,
			MasterCountryTbl masterCountryTbl, String empName, Date birthDate,
			String martialStatus, String birthPlace, Date marriageDate,
			Long numberOfChild, Date actualDateOfBirth,
			String identificationMark, String physicalInfirmity,
			Date examinationDate, String results, Date lastExamination,
			String diagnosis, Double height, Double weight, Double waist,
			Double eyeSight, String thoracicCircumInh,
			String thoracicCircumExh, String physicalConstitution,
			String nutrition, String rhFactor, String sensitization,
			String influenzaVaccinat, String tetanusVaccination,
			String otherVaccinations, String stateOfHealth,
			String workCapacity, String medicalPathology,
			String surgicalPathology, String generatedBy, Date generatedDate,
			 Date since,
			Set employeeFamilyMemberDependentsTbls) {
		this.employeePersonalId = employeePersonalId;
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
		this.masterGenderTbl = masterGenderTbl;
		this.masterStateTbl = masterStateTbl;
		this.masterBloodGroupTbl = masterBloodGroupTbl;
		this.employeeFamilyMemberDependentsTbl = employeeFamilyMemberDependentsTbl;
		this.masterReligionTbl = masterReligionTbl;
		this.masterNationalityTbl = masterNationalityTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.empName = empName;
		this.birthDate = birthDate;
		this.martialStatus = martialStatus;
		this.birthPlace = birthPlace;
		this.marriageDate = marriageDate;
		this.numberOfChild = numberOfChild;
		this.actualDateOfBirth = actualDateOfBirth;
		this.identificationMark = identificationMark;
		this.physicalInfirmity = physicalInfirmity;
		this.examinationDate = examinationDate;
		this.results = results;
		this.lastExamination = lastExamination;
		this.diagnosis = diagnosis;
		this.height = height;
		this.weight = weight;
		this.waist = waist;
		this.eyeSight = eyeSight;
		this.thoracicCircumInh = thoracicCircumInh;
		this.thoracicCircumExh = thoracicCircumExh;
		this.physicalConstitution = physicalConstitution;
		this.nutrition = nutrition;
		this.rhFactor = rhFactor;
		this.sensitization = sensitization;
		this.influenzaVaccinat = influenzaVaccinat;
		this.tetanusVaccination = tetanusVaccination;
		this.otherVaccinations = otherVaccinations;
		this.stateOfHealth = stateOfHealth;
		this.workCapacity = workCapacity;
		this.medicalPathology = medicalPathology;
		this.surgicalPathology = surgicalPathology;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.since = since;
		this.employeeFamilyMemberDependentsTbls = employeeFamilyMemberDependentsTbls;
	}

	// Property accessors

	public Integer getEmployeePersonalId() {
		return this.employeePersonalId;
	}

	public void setEmployeePersonalId(Integer employeePersonalId) {
		this.employeePersonalId = employeePersonalId;
	}

	public EmployeeProfDetailsTbl getEmployeeProfDetailsTbl() {
		return this.employeeProfDetailsTbl;
	}

	public void setEmployeeProfDetailsTbl(
			EmployeeProfDetailsTbl employeeProfDetailsTbl) {
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return this.masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return this.masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public EmployeeFamilyMemberDependentsTbl getEmployeeFamilyMemberDependentsTbl() {
		return this.employeeFamilyMemberDependentsTbl;
	}

	public void setEmployeeFamilyMemberDependentsTbl(
			EmployeeFamilyMemberDependentsTbl employeeFamilyMemberDependentsTbl) {
		this.employeeFamilyMemberDependentsTbl = employeeFamilyMemberDependentsTbl;
	}

	public MasterReligionTbl getMasterReligionTbl() {
		return this.masterReligionTbl;
	}

	public void setMasterReligionTbl(MasterReligionTbl masterReligionTbl) {
		this.masterReligionTbl = masterReligionTbl;
	}

	public MasterNationalityTbl getMasterNationalityTbl() {
		return this.masterNationalityTbl;
	}

	public void setMasterNationalityTbl(
			MasterNationalityTbl masterNationalityTbl) {
		this.masterNationalityTbl = masterNationalityTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public String getEmpName() {
		return this.empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public Date getBirthDate() {
		return this.birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}

	public String getMartialStatus() {
		return this.martialStatus;
	}

	public void setMartialStatus(String martialStatus) {
		this.martialStatus = martialStatus;
	}

	public String getBirthPlace() {
		return this.birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public Date getMarriageDate() {
		return this.marriageDate;
	}

	public void setMarriageDate(Date marriageDate) {
		this.marriageDate = marriageDate;
	}

	public Long getNumberOfChild() {
		return this.numberOfChild;
	}

	public void setNumberOfChild(Long numberOfChild) {
		this.numberOfChild = numberOfChild;
	}

	public Date getActualDateOfBirth() {
		return this.actualDateOfBirth;
	}

	public void setActualDateOfBirth(Date actualDateOfBirth) {
		this.actualDateOfBirth = actualDateOfBirth;
	}

	public String getIdentificationMark() {
		return this.identificationMark;
	}

	public void setIdentificationMark(String identificationMark) {
		this.identificationMark = identificationMark;
	}

	public String getPhysicalInfirmity() {
		return this.physicalInfirmity;
	}

	public void setPhysicalInfirmity(String physicalInfirmity) {
		this.physicalInfirmity = physicalInfirmity;
	}

	public Date getExaminationDate() {
		return this.examinationDate;
	}

	public void setExaminationDate(Date examinationDate) {
		this.examinationDate = examinationDate;
	}

	public String getResults() {
		return this.results;
	}

	public void setResults(String results) {
		this.results = results;
	}

	public Date getLastExamination() {
		return this.lastExamination;
	}

	public void setLastExamination(Date lastExamination) {
		this.lastExamination = lastExamination;
	}

	public String getDiagnosis() {
		return this.diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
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

	public Double getWaist() {
		return this.waist;
	}

	public void setWaist(Double waist) {
		this.waist = waist;
	}

	public Double getEyeSight() {
		return this.eyeSight;
	}

	public void setEyeSight(Double eyeSight) {
		this.eyeSight = eyeSight;
	}

	public String getThoracicCircumInh() {
		return this.thoracicCircumInh;
	}

	public void setThoracicCircumInh(String thoracicCircumInh) {
		this.thoracicCircumInh = thoracicCircumInh;
	}

	public String getThoracicCircumExh() {
		return this.thoracicCircumExh;
	}

	public void setThoracicCircumExh(String thoracicCircumExh) {
		this.thoracicCircumExh = thoracicCircumExh;
	}

	public String getPhysicalConstitution() {
		return this.physicalConstitution;
	}

	public void setPhysicalConstitution(String physicalConstitution) {
		this.physicalConstitution = physicalConstitution;
	}

	public String getNutrition() {
		return this.nutrition;
	}

	public void setNutrition(String nutrition) {
		this.nutrition = nutrition;
	}

	public String getRhFactor() {
		return this.rhFactor;
	}

	public void setRhFactor(String rhFactor) {
		this.rhFactor = rhFactor;
	}

	public String getSensitization() {
		return this.sensitization;
	}

	public void setSensitization(String sensitization) {
		this.sensitization = sensitization;
	}

	public String getInfluenzaVaccinat() {
		return this.influenzaVaccinat;
	}

	public void setInfluenzaVaccinat(String influenzaVaccinat) {
		this.influenzaVaccinat = influenzaVaccinat;
	}

	public String getTetanusVaccination() {
		return this.tetanusVaccination;
	}

	public void setTetanusVaccination(String tetanusVaccination) {
		this.tetanusVaccination = tetanusVaccination;
	}

	public String getOtherVaccinations() {
		return this.otherVaccinations;
	}

	public void setOtherVaccinations(String otherVaccinations) {
		this.otherVaccinations = otherVaccinations;
	}

	public String getStateOfHealth() {
		return this.stateOfHealth;
	}

	public void setStateOfHealth(String stateOfHealth) {
		this.stateOfHealth = stateOfHealth;
	}

	public String getWorkCapacity() {
		return this.workCapacity;
	}

	public void setWorkCapacity(String workCapacity) {
		this.workCapacity = workCapacity;
	}

	public String getMedicalPathology() {
		return this.medicalPathology;
	}

	public void setMedicalPathology(String medicalPathology) {
		this.medicalPathology = medicalPathology;
	}

	public String getSurgicalPathology() {
		return this.surgicalPathology;
	}

	public void setSurgicalPathology(String surgicalPathology) {
		this.surgicalPathology = surgicalPathology;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getSince() {
		return this.since;
	}

	public void setSince(Date since) {
		this.since = since;
	}

	public Set getEmployeeFamilyMemberDependentsTbls() {
		return this.employeeFamilyMemberDependentsTbls;
	}

	public void setEmployeeFamilyMemberDependentsTbls(
			Set employeeFamilyMemberDependentsTbls) {
		this.employeeFamilyMemberDependentsTbls = employeeFamilyMemberDependentsTbls;
	}

}