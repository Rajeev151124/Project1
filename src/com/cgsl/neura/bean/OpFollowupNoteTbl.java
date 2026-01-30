package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * OpFollowupNoteTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OpFollowupNoteTbl extends ActionForm {

	// Fields

	private Integer opFollowupNoteId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String patientsCondition;
	private String generalExamination;
	private String headAndNeck;
	private String eyes;
	private String ent;
	private String lungs;
	private String heart;
	private String abdomen;
	private String rectal;
	private String pelvis;
	private String extremities;
	private String neurological;
	private String temp;
	private String pr;
	private String rr;
	private String bp;
	private String weight;
	private String height;
	private String bmi;
	private String spo2;
	private String laboratory;
	private String radiology;
	private String recommendations;
	private String others;
	private String impression;
	private String prevInvestigations;
	private String medications;
	private String followUpAdvice;
	private String remarks;
	private Date followUpDate;
	private String generatedBy;
	private Date generatedDate;
	private String signOff;
	private String signedBy;
	//For Addendum 
	private String addendumNotes;
	private String addendumBy;
	private Date addendumDate;
	//added for new requirement
	private String PastMedicaHistory;
	private String PastSurgicalHistory;
	private String ProvisionalDiagnosis;
	private String SurgicalIntervention;

    // start by AnilKumar
	private String smoking;
	private String alcohol;
	private String apetite;
	private String sleep;
	private String bowelBladder;
	private String grbs;
	private String pallor;
	private String icterus;
	private String cyanosis;
	private String clubbing;
	private String lympHadenopathy;
	private String edema;
	private String CVS;
	private String RS;
	private String PA;
	private String CNS;
	private String shiftedTo;
	private String handOverGivenTo;
	private Date shiftingTime;
	private String shiftingVitals;
	
	
	
	
	// Property accessors

	public String getPastMedicaHistory() {
		return PastMedicaHistory;
	}

	public void setPastMedicaHistory(String pastMedicaHistory) {
		PastMedicaHistory = pastMedicaHistory;
	}

	public String getPastSurgicalHistory() {
		return PastSurgicalHistory;
	}

	public void setPastSurgicalHistory(String pastSurgicalHistory) {
		PastSurgicalHistory = pastSurgicalHistory;
	}

	public String getProvisionalDiagnosis() {
		return ProvisionalDiagnosis;
	}

	public void setProvisionalDiagnosis(String provisionalDiagnosis) {
		ProvisionalDiagnosis = provisionalDiagnosis;
	}

	public String getSurgicalIntervention() {
		return SurgicalIntervention;
	}

	public void setSurgicalIntervention(String surgicalIntervention) {
		SurgicalIntervention = surgicalIntervention;
	}

	public Integer getOpFollowupNoteId() {
		return opFollowupNoteId;
	}

	public void setOpFollowupNoteId(Integer opFollowupNoteId) {
		this.opFollowupNoteId = opFollowupNoteId;
	}
	
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return this.turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getPatientsCondition() {
		return this.patientsCondition;
	}

	public void setPatientsCondition(String patientsCondition) {
		this.patientsCondition = patientsCondition;
	}

	public String getGeneralExamination() {
		return this.generalExamination;
	}

	public void setGeneralExamination(String generalExamination) {
		this.generalExamination = generalExamination;
	}

	public String getHeadAndNeck() {
		return this.headAndNeck;
	}

	public void setHeadAndNeck(String headAndNeck) {
		this.headAndNeck = headAndNeck;
	}

	public String getEyes() {
		return this.eyes;
	}

	public void setEyes(String eyes) {
		this.eyes = eyes;
	}

	public String getEnt() {
		return this.ent;
	}

	public void setEnt(String ent) {
		this.ent = ent;
	}

	public String getLungs() {
		return this.lungs;
	}

	public void setLungs(String lungs) {
		this.lungs = lungs;
	}

	public String getHeart() {
		return this.heart;
	}

	public void setHeart(String heart) {
		this.heart = heart;
	}

	public String getAbdomen() {
		return this.abdomen;
	}

	public void setAbdomen(String abdomen) {
		this.abdomen = abdomen;
	}

	public String getRectal() {
		return this.rectal;
	}

	public void setRectal(String rectal) {
		this.rectal = rectal;
	}

	public String getPelvis() {
		return this.pelvis;
	}

	public void setPelvis(String pelvis) {
		this.pelvis = pelvis;
	}

	public String getExtremities() {
		return this.extremities;
	}

	public void setExtremities(String extremities) {
		this.extremities = extremities;
	}

	public String getNeurological() {
		return this.neurological;
	}

	public void setNeurological(String neurological) {
		this.neurological = neurological;
	}

	public String getTemp() {
		return this.temp;
	}

	public void setTemp(String temp) {
		this.temp = temp;
	}

	public String getPr() {
		return this.pr;
	}

	public void setPr(String pr) {
		this.pr = pr;
	}

	public String getRr() {
		return this.rr;
	}

	public void setRr(String rr) {
		this.rr = rr;
	}

	public String getBp() {
		return this.bp;
	}

	public void setBp(String bp) {
		this.bp = bp;
	}

	public String getWeight() {
		return this.weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getHeight() {
		return this.height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getBmi() {
		return this.bmi;
	}

	public void setBmi(String bmi) {
		this.bmi = bmi;
	}

	public String getSpo2() {
		return this.spo2;
	}

	public void setSpo2(String spo2) {
		this.spo2 = spo2;
	}

	public String getLaboratory() {
		return this.laboratory;
	}

	public void setLaboratory(String laboratory) {
		this.laboratory = laboratory;
	}

	public String getRadiology() {
		return this.radiology;
	}

	public void setRadiology(String radiology) {
		this.radiology = radiology;
	}
	
	public String getRecommendations() {
		return recommendations;
	}

	public void setRecommendations(String recommendations) {
		this.recommendations = recommendations;
	}

	public String getOthers() {
		return this.others;
	}

	public void setOthers(String others) {
		this.others = others;
	}

	public String getImpression() {
		return this.impression;
	}

	public void setImpression(String impression) {
		this.impression = impression;
	}

	public String getPrevInvestigations() {
		return this.prevInvestigations;
	}

	public void setPrevInvestigations(String prevInvestigations) {
		this.prevInvestigations = prevInvestigations;
	}

	public String getMedications() {
		return this.medications;
	}

	public void setMedications(String medications) {
		this.medications = medications;
	}

	public String getFollowUpAdvice() {
		return this.followUpAdvice;
	}

	public void setFollowUpAdvice(String followUpAdvice) {
		this.followUpAdvice = followUpAdvice;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Date getFollowUpDate() {
		return this.followUpDate;
	}

	public void setFollowUpDate(Date followUpDate) {
		this.followUpDate = followUpDate;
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

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}

	public String getSignedBy() {
		return signedBy;
	}

	public void setSignedBy(String signedBy) {
		this.signedBy = signedBy;
	}

	public String getAddendumNotes() {
		return addendumNotes;
	}

	public void setAddendumNotes(String addendumNotes) {
		this.addendumNotes = addendumNotes;
	}

	public String getAddendumBy() {
		return addendumBy;
	}

	public void setAddendumBy(String addendumBy) {
		this.addendumBy = addendumBy;
	}

	public Date getAddendumDate() {
		return addendumDate;
	}

	public void setAddendumDate(Date addendumDate) {
		this.addendumDate = addendumDate;
	}

	public String getSmoking() {
		return smoking;
	}

	public void setSmoking(String smoking) {
		this.smoking = smoking;
	}

	public String getAlcohol() {
		return alcohol;
	}

	public void setAlcohol(String alcohol) {
		this.alcohol = alcohol;
	}

	public String getApetite() {
		return apetite;
	}

	public void setApetite(String apetite) {
		this.apetite = apetite;
	}

	public String getSleep() {
		return sleep;
	}

	public void setSleep(String sleep) {
		this.sleep = sleep;
	}

	public String getBowelBladder() {
		return bowelBladder;
	}

	public void setBowelBladder(String bowelBladder) {
		this.bowelBladder = bowelBladder;
	}

	public String getGrbs() {
		return grbs;
	}

	public void setGrbs(String grbs) {
		this.grbs = grbs;
	}

	public String getPallor() {
		return pallor;
	}

	public void setPallor(String pallor) {
		this.pallor = pallor;
	}

	public String getIcterus() {
		return icterus;
	}

	public void setIcterus(String icterus) {
		this.icterus = icterus;
	}

	public String getCyanosis() {
		return cyanosis;
	}

	public void setCyanosis(String cyanosis) {
		this.cyanosis = cyanosis;
	}

	public String getClubbing() {
		return clubbing;
	}

	public void setClubbing(String clubbing) {
		this.clubbing = clubbing;
	}

	public String getLympHadenopathy() {
		return lympHadenopathy;
	}

	public void setLympHadenopathy(String lympHadenopathy) {
		this.lympHadenopathy = lympHadenopathy;
	}

	public String getEdema() {
		return edema;
	}

	public void setEdema(String edema) {
		this.edema = edema;
	}

	public String getCVS() {
		return CVS;
	}

	public void setCVS(String cVS) {
		CVS = cVS;
	}

	public String getRS() {
		return RS;
	}

	public void setRS(String rS) {
		RS = rS;
	}

	public String getPA() {
		return PA;
	}

	public void setPA(String pA) {
		PA = pA;
	}

	public String getCNS() {
		return CNS;
	}

	public void setCNS(String cNS) {
		CNS = cNS;
	}

	public String getShiftedTo() {
		return shiftedTo;
	}

	public void setShiftedTo(String shiftedTo) {
		this.shiftedTo = shiftedTo;
	}

	public String getHandOverGivenTo() {
		return handOverGivenTo;
	}

	public void setHandOverGivenTo(String handOverGivenTo) {
		this.handOverGivenTo = handOverGivenTo;
	}

	public Date getShiftingTime() {
		return shiftingTime;
	}

	public void setShiftingTime(Date shiftingTime) {
		this.shiftingTime = shiftingTime;
	}

	public String getShiftingVitals() {
		return shiftingVitals;
	}

	public void setShiftingVitals(String shiftingVitals) {
		this.shiftingVitals = shiftingVitals;
	}
	
	

}