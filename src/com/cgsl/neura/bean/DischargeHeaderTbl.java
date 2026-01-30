package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;

/**
 * DischargeHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DischargeHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	//private Long dischargeHeaderId;
	//private EmpDetailsTbl empDetailsTbl;
	//private EpisodeDetailsTbl episodeDetailsTbl;
	//private PatientDetailsTbl patientDetailsTbl;
	private Date surgeonDate;
	private String surgeonName="";
	private String anaesthetistName="";
	private String anaesthesiaType="";
	private String surgeryNotes="";
	private String procedureDone="";
	private String dischargeType="";
	private String dischargeStatus="";
	private String courseInHospital="";
	private String medicationsAndInst="";
	private String dischargeAdvice="";
	private String nextAppointment="";
	//private Date generatedDate;
//	private String generatedBy;
	
	// Added fields after Modified Discharge Summary
	private Long dischargeHeaderId;
	private EmpDetailsTbl empDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Date dateOfSurgery;
	private String referringDoctor="";
	private String reasonForAdm="";
	private String finalDiag="";
	private String procedure="";
	private String presentation="";
	private String pastMedical="";
	private String allergies="";
	private String physicalExam="";
	private String hospitalCourse="";
	private String labResults="";
	private String radResults="";
	private String diagTests="";
	private String conditionAtDischarge="";
	private String medications="";
	private String dietary="";
	private String remarks="";
	private String pendingInvest="";
	private Date appointment;
	private Date generatedDate;
	private String generatedBy;
	private String signOff;
	private String description="";//for omega
	
	/*private Set disPatMenstrualHistTbls = new HashSet(0);
	private Set disPatOccupationHistTbls = new HashSet(0);
	private Set disPatMedHistTbls = new HashSet(0);
	private Set disPatientProcTbls = new HashSet(0);
	private Set disPatChildBirthDtlsTbls = new HashSet(0);
	private Set disPatSocialHistTbls = new HashSet(0);
	private Set disPatSurHisTbls = new HashSet(0);
	private Set disPatImmunizationTbls = new HashSet(0);
	private Set disDieticianWorklistTbls = new HashSet(0);
	private Set disEpisodeServiceRendTbls = new HashSet(0);
	private Set disPatDiagnosisTbls = new HashSet(0);
	private Set disNurseIpInstTbls = new HashSet(0);
	private Set disPatGeneralExamTbls = new HashSet(0);
	private Set disPatObstetricHistTbls = new HashSet(0);
	private Set disPatCheifCmpltsTbls = new HashSet(0);
	private Set disAllergyDetailsTbls = new HashSet(0);
	private Set disPatFamilyHistTbls = new HashSet(0);
	private Set disShedulingTbls = new HashSet(0);
	private Set disPatHistPresIllnessTbls = new HashSet(0);
	private Set disPatPrescribeDrugsTbls = new HashSet(0);
	private Set disPatPersonalHistTbls = new HashSet(0);
	private Set disPatRosTbls = new HashSet(0);
	private Set disDocCrossReferralTbls = new HashSet(0);*/

	

	// Property accessors

	public Long getDischargeHeaderId() {
		return this.dischargeHeaderId;
	}

	public void setDischargeHeaderId(Long dischargeHeaderId) {
		this.dischargeHeaderId = dischargeHeaderId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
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
	
	public Date getSurgeonDate() {
		return surgeonDate;
	}

	public void setSurgeonDate(Date surgeonDate) {
		this.surgeonDate = surgeonDate;
	}

	public String getSurgeonName() {
		return surgeonName;
	}

	public void setSurgeonName(String surgeonName) {
		this.surgeonName = surgeonName;
	}

	public String getAnaesthetistName() {
		return anaesthetistName;
	}

	public void setAnaesthetistName(String anaesthetistName) {
		this.anaesthetistName = anaesthetistName;
	}

	public String getAnaesthesiaType() {
		return anaesthesiaType;
	}

	public void setAnaesthesiaType(String anaesthesiaType) {
		this.anaesthesiaType = anaesthesiaType;
	}

	public String getSurgeryNotes() {
		return surgeryNotes;
	}

	public void setSurgeryNotes(String surgeryNotes) {
		this.surgeryNotes = surgeryNotes;
	}

	public String getProcedureDone() {
		return procedureDone;
	}

	public void setProcedureDone(String procedureDone) {
		this.procedureDone = procedureDone;
	}

	public String getDischargeType() {
		return dischargeType;
	}

	public void setDischargeType(String dischargeType) {
		this.dischargeType = dischargeType;
	}

	public String getDischargeStatus() {
		return dischargeStatus;
	}

	public void setDischargeStatus(String dischargeStatus) {
		this.dischargeStatus = dischargeStatus;
	}

	public String getCourseInHospital() {
		return courseInHospital;
	}

	public void setCourseInHospital(String courseInHospital) {
		this.courseInHospital = courseInHospital;
	}

	public String getMedicationsAndInst() {
		return medicationsAndInst;
	}

	public void setMedicationsAndInst(String medicationsAndInst) {
		this.medicationsAndInst = medicationsAndInst;
	}

	public String getDischargeAdvice() {
		return dischargeAdvice;
	}

	public void setDischargeAdvice(String dischargeAdvice) {
		this.dischargeAdvice = dischargeAdvice;
	}

	public String getNextAppointment() {
		return nextAppointment;
	}

	public void setNextAppointment(String nextAppointment) {
		this.nextAppointment = nextAppointment;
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

	public Date getDateOfSurgery() {
		return dateOfSurgery;
	}

	public void setDateOfSurgery(Date dateOfSurgery) {
		this.dateOfSurgery = dateOfSurgery;
	}

	public String getReferringDoctor() {
		return referringDoctor;
	}

	public void setReferringDoctor(String referringDoctor) {
		this.referringDoctor = referringDoctor;
	}

	public String getReasonForAdm() {
		return reasonForAdm;
	}

	public void setReasonForAdm(String reasonForAdm) {
		this.reasonForAdm = reasonForAdm;
	}

	public String getFinalDiag() {
		return finalDiag;
	}

	public void setFinalDiag(String finalDiag) {
		this.finalDiag = finalDiag;
	}

	public String getProcedure() {
		return procedure;
	}

	public void setProcedure(String procedure) {
		this.procedure = procedure;
	}

	public String getPresentation() {
		return presentation;
	}

	public void setPresentation(String presentation) {
		this.presentation = presentation;
	}

	public String getPastMedical() {
		return pastMedical;
	}

	public void setPastMedical(String pastMedical) {
		this.pastMedical = pastMedical;
	}

	public String getAllergies() {
		return allergies;
	}

	public void setAllergies(String allergies) {
		this.allergies = allergies;
	}

	public String getPhysicalExam() {
		return physicalExam;
	}

	public void setPhysicalExam(String physicalExam) {
		this.physicalExam = physicalExam;
	}

	public String getHospitalCourse() {
		return hospitalCourse;
	}

	public void setHospitalCourse(String hospitalCourse) {
		this.hospitalCourse = hospitalCourse;
	}

	public String getLabResults() {
		return labResults;
	}

	public void setLabResults(String labResults) {
		this.labResults = labResults;
	}

	public String getRadResults() {
		return radResults;
	}

	public void setRadResults(String radResults) {
		this.radResults = radResults;
	}

	public String getDiagTests() {
		return diagTests;
	}

	public void setDiagTests(String diagTests) {
		this.diagTests = diagTests;
	}

	public String getConditionAtDischarge() {
		return conditionAtDischarge;
	}

	public void setConditionAtDischarge(String conditionAtDischarge) {
		this.conditionAtDischarge = conditionAtDischarge;
	}

	public String getMedications() {
		return medications;
	}

	public void setMedications(String medications) {
		this.medications = medications;
	}

	public String getDietary() {
		return dietary;
	}

	public void setDietary(String dietary) {
		this.dietary = dietary;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getPendingInvest() {
		return pendingInvest;
	}

	public void setPendingInvest(String pendingInvest) {
		this.pendingInvest = pendingInvest;
	}

	public Date getAppointment() {
		return appointment;
	}

	public void setAppointment(Date appointment) {
		this.appointment = appointment;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	
	/*public Set getDisPatMenstrualHistTbls() {
		return this.disPatMenstrualHistTbls;
	}

	public void setDisPatMenstrualHistTbls(Set disPatMenstrualHistTbls) {
		this.disPatMenstrualHistTbls = disPatMenstrualHistTbls;
	}

	public Set getDisPatOccupationHistTbls() {
		return this.disPatOccupationHistTbls;
	}

	public void setDisPatOccupationHistTbls(Set disPatOccupationHistTbls) {
		this.disPatOccupationHistTbls = disPatOccupationHistTbls;
	}

	public Set getDisPatMedHistTbls() {
		return this.disPatMedHistTbls;
	}

	public void setDisPatMedHistTbls(Set disPatMedHistTbls) {
		this.disPatMedHistTbls = disPatMedHistTbls;
	}

	public Set getDisPatientProcTbls() {
		return this.disPatientProcTbls;
	}

	public void setDisPatientProcTbls(Set disPatientProcTbls) {
		this.disPatientProcTbls = disPatientProcTbls;
	}

	public Set getDisPatChildBirthDtlsTbls() {
		return this.disPatChildBirthDtlsTbls;
	}

	public void setDisPatChildBirthDtlsTbls(Set disPatChildBirthDtlsTbls) {
		this.disPatChildBirthDtlsTbls = disPatChildBirthDtlsTbls;
	}

	public Set getDisPatSocialHistTbls() {
		return this.disPatSocialHistTbls;
	}

	public void setDisPatSocialHistTbls(Set disPatSocialHistTbls) {
		this.disPatSocialHistTbls = disPatSocialHistTbls;
	}

	public Set getDisPatSurHisTbls() {
		return this.disPatSurHisTbls;
	}

	public void setDisPatSurHisTbls(Set disPatSurHisTbls) {
		this.disPatSurHisTbls = disPatSurHisTbls;
	}

	public Set getDisPatImmunizationTbls() {
		return this.disPatImmunizationTbls;
	}

	public void setDisPatImmunizationTbls(Set disPatImmunizationTbls) {
		this.disPatImmunizationTbls = disPatImmunizationTbls;
	}

	public Set getDisDieticianWorklistTbls() {
		return this.disDieticianWorklistTbls;
	}

	public void setDisDieticianWorklistTbls(Set disDieticianWorklistTbls) {
		this.disDieticianWorklistTbls = disDieticianWorklistTbls;
	}

	public Set getDisEpisodeServiceRendTbls() {
		return this.disEpisodeServiceRendTbls;
	}

	public void setDisEpisodeServiceRendTbls(Set disEpisodeServiceRendTbls) {
		this.disEpisodeServiceRendTbls = disEpisodeServiceRendTbls;
	}

	public Set getDisPatDiagnosisTbls() {
		return this.disPatDiagnosisTbls;
	}

	public void setDisPatDiagnosisTbls(Set disPatDiagnosisTbls) {
		this.disPatDiagnosisTbls = disPatDiagnosisTbls;
	}

	public Set getDisNurseIpInstTbls() {
		return this.disNurseIpInstTbls;
	}

	public void setDisNurseIpInstTbls(Set disNurseIpInstTbls) {
		this.disNurseIpInstTbls = disNurseIpInstTbls;
	}

	public Set getDisPatGeneralExamTbls() {
		return this.disPatGeneralExamTbls;
	}

	public void setDisPatGeneralExamTbls(Set disPatGeneralExamTbls) {
		this.disPatGeneralExamTbls = disPatGeneralExamTbls;
	}

	public Set getDisPatObstetricHistTbls() {
		return this.disPatObstetricHistTbls;
	}

	public void setDisPatObstetricHistTbls(Set disPatObstetricHistTbls) {
		this.disPatObstetricHistTbls = disPatObstetricHistTbls;
	}

	public Set getDisPatCheifCmpltsTbls() {
		return this.disPatCheifCmpltsTbls;
	}

	public void setDisPatCheifCmpltsTbls(Set disPatCheifCmpltsTbls) {
		this.disPatCheifCmpltsTbls = disPatCheifCmpltsTbls;
	}

	public Set getDisAllergyDetailsTbls() {
		return this.disAllergyDetailsTbls;
	}

	public void setDisAllergyDetailsTbls(Set disAllergyDetailsTbls) {
		this.disAllergyDetailsTbls = disAllergyDetailsTbls;
	}

	public Set getDisPatFamilyHistTbls() {
		return this.disPatFamilyHistTbls;
	}

	public void setDisPatFamilyHistTbls(Set disPatFamilyHistTbls) {
		this.disPatFamilyHistTbls = disPatFamilyHistTbls;
	}

	public Set getDisShedulingTbls() {
		return this.disShedulingTbls;
	}

	public void setDisShedulingTbls(Set disShedulingTbls) {
		this.disShedulingTbls = disShedulingTbls;
	}

	public Set getDisPatHistPresIllnessTbls() {
		return this.disPatHistPresIllnessTbls;
	}

	public void setDisPatHistPresIllnessTbls(Set disPatHistPresIllnessTbls) {
		this.disPatHistPresIllnessTbls = disPatHistPresIllnessTbls;
	}

	public Set getDisPatPrescribeDrugsTbls() {
		return this.disPatPrescribeDrugsTbls;
	}

	public void setDisPatPrescribeDrugsTbls(Set disPatPrescribeDrugsTbls) {
		this.disPatPrescribeDrugsTbls = disPatPrescribeDrugsTbls;
	}

	public Set getDisPatPersonalHistTbls() {
		return this.disPatPersonalHistTbls;
	}

	public void setDisPatPersonalHistTbls(Set disPatPersonalHistTbls) {
		this.disPatPersonalHistTbls = disPatPersonalHistTbls;
	}

	public Set getDisPatRosTbls() {
		return this.disPatRosTbls;
	}

	public void setDisPatRosTbls(Set disPatRosTbls) {
		this.disPatRosTbls = disPatRosTbls;
	}

	public Set getDisDocCrossReferralTbls() {
		return this.disDocCrossReferralTbls;
	}

	public void setDisDocCrossReferralTbls(Set disDocCrossReferralTbls) {
		this.disDocCrossReferralTbls = disDocCrossReferralTbls;
	}*/
	

}