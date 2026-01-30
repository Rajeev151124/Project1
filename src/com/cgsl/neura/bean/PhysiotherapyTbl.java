package com.cgsl.neura.bean;
import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PhysiotherapyTbl entity. @author MyEclipse Persistence Tools
 */

public class PhysiotherapyTbl extends ActionForm {

	// Fields
	private Integer physioId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String signOff;
	private String rankinScaleDrop;
	private String feeding;
	private String bathing;
	private String grooming;
	private String dressing;
	private String bowels;
	private String bladder;
	private String toiletUse;
	private String transfers;
	private String mobility;
	private String stairs;
	private String consciousness;
	private String patientAge;
	private String patientEyes;
	private String gaze;
	private String visualField;
	private String facialParesis;
	private String rightArm;
	private String lefttArm;
	private String rightLeg;
	private String leftLeg;
	private String limbAtaxia;
	private String pinprick;
	private String language;
	private String dysarthria;
	private String inattention;
	private String impairment;
	private String disorder;
	private String depression;
	private String motivation;
	private String speech;
	private String salivation;
	private String swallowing;
	private String handwriting;
	private String utensils;
	private String updrsDressing;
	private String hygiene;
	private String bedClothes;
	private String falling;
	private String freezing;
	private String walking;
	private String tremor;
	private String parkinsonism;
	private String motorSpeech;
	private String motorExpression;
	private String motorTremor;
	private String motorHands;
	private String motorRigidity;
	private String motorFinger;
	private String motorMovements;
	private String motorRapid;
	private String motorLeg;
	private String motorChair;
	private String motorPosture;
	private String motorGait;
	private String motorStability;
	private String motorHypokinesia;
	private String dyskinesiasDuration;
	private String dyskinesiasDisability;
	private String dyskinesiasPainful;
	private String dyskinesiasDystonia;
	private String periodsPredictable;
	private String periodsUnpredictable;
	private String periodsComeonSudden;
	private String patientWalking;
	private String anorexia;
	private String insomnia;
	private String orthostasis;
	private String hoehnAndYahrstaging;
	private String rankinTotal;
	private String barthelIndexTotal;
	private String nihStrokeScaleTotal;
	private String updrsMoodTotal;
	private String updrsDailylivingTotal;
	private String updrsMotorexamTotal;
	private String updrsDyskinesiasTotal;
	private String updrsClinicalTotal;
	private String updrsOtherclinicalTotal;
	private String updrsHoehnandyahrTotal;
	private String saraGait;
	private String saraStance;
	private String saraSitting;
	private String saraSpeechDisturbance;
	private String saraFingerChase;
	private String saraNoseFinger;
	private String saraHandMovements;
	private String saraHeelShin;
	private String saraGainTotal;
	private String gradeOneCheck;
	private String gradeTwoCheck;
	private String gradeThreeCheck;
	private String gradeFourCheck;
	private String gradeFiveCheck;
	private String gradeSixCheck;
	private String rankinScaleCheck;
	private String barthelIndexCheck;
	private String brackmannCheck;
	private String saraGaitCheck;
	private String updrsMoodCheck;
	private String nihStrokeCheck;

	private Date generatedDate;
	private String generatedBy;

	// Property accessors

	public Integer getPhysioId() {
		return physioId;
	}
	public void setPhysioId(Integer physioId) {
		this.physioId = physioId;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	
	public String getSignOff() {
		return this.signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}

	public String getRankinScaleDrop() {
		return this.rankinScaleDrop;
	}

	public void setRankinScaleDrop(String rankinScaleDrop) {
		this.rankinScaleDrop = rankinScaleDrop;
	}

	public String getFeeding() {
		return this.feeding;
	}

	public void setFeeding(String feeding) {
		this.feeding = feeding;
	}

	public String getBathing() {
		return this.bathing;
	}

	public void setBathing(String bathing) {
		this.bathing = bathing;
	}

	public String getGrooming() {
		return this.grooming;
	}

	public void setGrooming(String grooming) {
		this.grooming = grooming;
	}

	public String getDressing() {
		return this.dressing;
	}

	public void setDressing(String dressing) {
		this.dressing = dressing;
	}

	public String getBowels() {
		return this.bowels;
	}

	public void setBowels(String bowels) {
		this.bowels = bowels;
	}

	public String getBladder() {
		return this.bladder;
	}

	public void setBladder(String bladder) {
		this.bladder = bladder;
	}

	public String getToiletUse() {
		return this.toiletUse;
	}

	public void setToiletUse(String toiletUse) {
		this.toiletUse = toiletUse;
	}

	public String getTransfers() {
		return this.transfers;
	}

	public void setTransfers(String transfers) {
		this.transfers = transfers;
	}

	public String getMobility() {
		return this.mobility;
	}

	public void setMobility(String mobility) {
		this.mobility = mobility;
	}

	public String getStairs() {
		return this.stairs;
	}

	public void setStairs(String stairs) {
		this.stairs = stairs;
	}

	public String getConsciousness() {
		return this.consciousness;
	}

	public void setConsciousness(String consciousness) {
		this.consciousness = consciousness;
	}

	public String getPatientAge() {
		return this.patientAge;
	}

	public void setPatientAge(String patientAge) {
		this.patientAge = patientAge;
	}

	public String getPatientEyes() {
		return this.patientEyes;
	}

	public void setPatientEyes(String patientEyes) {
		this.patientEyes = patientEyes;
	}

	public String getGaze() {
		return this.gaze;
	}

	public void setGaze(String gaze) {
		this.gaze = gaze;
	}

	public String getVisualField() {
		return this.visualField;
	}

	public void setVisualField(String visualField) {
		this.visualField = visualField;
	}

	public String getFacialParesis() {
		return this.facialParesis;
	}

	public void setFacialParesis(String facialParesis) {
		this.facialParesis = facialParesis;
	}

	public String getRightArm() {
		return this.rightArm;
	}

	public void setRightArm(String rightArm) {
		this.rightArm = rightArm;
	}

	public String getLefttArm() {
		return this.lefttArm;
	}

	public void setLefttArm(String lefttArm) {
		this.lefttArm = lefttArm;
	}

	public String getRightLeg() {
		return this.rightLeg;
	}

	public void setRightLeg(String rightLeg) {
		this.rightLeg = rightLeg;
	}

	public String getLeftLeg() {
		return this.leftLeg;
	}

	public void setLeftLeg(String leftLeg) {
		this.leftLeg = leftLeg;
	}

	public String getLimbAtaxia() {
		return this.limbAtaxia;
	}

	public void setLimbAtaxia(String limbAtaxia) {
		this.limbAtaxia = limbAtaxia;
	}

	public String getPinprick() {
		return this.pinprick;
	}

	public void setPinprick(String pinprick) {
		this.pinprick = pinprick;
	}

	public String getLanguage() {
		return this.language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getDysarthria() {
		return this.dysarthria;
	}

	public void setDysarthria(String dysarthria) {
		this.dysarthria = dysarthria;
	}

	public String getInattention() {
		return this.inattention;
	}

	public void setInattention(String inattention) {
		this.inattention = inattention;
	}

	public String getImpairment() {
		return this.impairment;
	}

	public void setImpairment(String impairment) {
		this.impairment = impairment;
	}

	public String getDisorder() {
		return this.disorder;
	}

	public void setDisorder(String disorder) {
		this.disorder = disorder;
	}

	public String getDepression() {
		return this.depression;
	}

	public void setDepression(String depression) {
		this.depression = depression;
	}

	public String getMotivation() {
		return this.motivation;
	}

	public void setMotivation(String motivation) {
		this.motivation = motivation;
	}

	public String getSpeech() {
		return this.speech;
	}

	public void setSpeech(String speech) {
		this.speech = speech;
	}

	public String getSalivation() {
		return this.salivation;
	}

	public void setSalivation(String salivation) {
		this.salivation = salivation;
	}

	public String getSwallowing() {
		return this.swallowing;
	}

	public void setSwallowing(String swallowing) {
		this.swallowing = swallowing;
	}

	public String getHandwriting() {
		return this.handwriting;
	}

	public void setHandwriting(String handwriting) {
		this.handwriting = handwriting;
	}

	public String getUtensils() {
		return this.utensils;
	}

	public void setUtensils(String utensils) {
		this.utensils = utensils;
	}

	public String getUpdrsDressing() {
		return this.updrsDressing;
	}

	public void setUpdrsDressing(String updrsDressing) {
		this.updrsDressing = updrsDressing;
	}

	public String getHygiene() {
		return this.hygiene;
	}

	public void setHygiene(String hygiene) {
		this.hygiene = hygiene;
	}

	public String getBedClothes() {
		return this.bedClothes;
	}

	public void setBedClothes(String bedClothes) {
		this.bedClothes = bedClothes;
	}

	public String getFalling() {
		return this.falling;
	}

	public void setFalling(String falling) {
		this.falling = falling;
	}

	public String getFreezing() {
		return this.freezing;
	}

	public void setFreezing(String freezing) {
		this.freezing = freezing;
	}

	public String getWalking() {
		return this.walking;
	}

	public void setWalking(String walking) {
		this.walking = walking;
	}

	public String getTremor() {
		return this.tremor;
	}

	public void setTremor(String tremor) {
		this.tremor = tremor;
	}

	public String getParkinsonism() {
		return this.parkinsonism;
	}

	public void setParkinsonism(String parkinsonism) {
		this.parkinsonism = parkinsonism;
	}

	public String getMotorSpeech() {
		return this.motorSpeech;
	}

	public void setMotorSpeech(String motorSpeech) {
		this.motorSpeech = motorSpeech;
	}

	public String getMotorExpression() {
		return this.motorExpression;
	}

	public void setMotorExpression(String motorExpression) {
		this.motorExpression = motorExpression;
	}

	public String getMotorTremor() {
		return this.motorTremor;
	}

	public void setMotorTremor(String motorTremor) {
		this.motorTremor = motorTremor;
	}

	public String getMotorHands() {
		return this.motorHands;
	}

	public void setMotorHands(String motorHands) {
		this.motorHands = motorHands;
	}

	public String getMotorRigidity() {
		return this.motorRigidity;
	}

	public void setMotorRigidity(String motorRigidity) {
		this.motorRigidity = motorRigidity;
	}

	public String getMotorFinger() {
		return this.motorFinger;
	}

	public void setMotorFinger(String motorFinger) {
		this.motorFinger = motorFinger;
	}

	public String getMotorMovements() {
		return this.motorMovements;
	}

	public void setMotorMovements(String motorMovements) {
		this.motorMovements = motorMovements;
	}

	public String getMotorRapid() {
		return this.motorRapid;
	}

	public void setMotorRapid(String motorRapid) {
		this.motorRapid = motorRapid;
	}

	public String getMotorLeg() {
		return this.motorLeg;
	}

	public void setMotorLeg(String motorLeg) {
		this.motorLeg = motorLeg;
	}

	public String getMotorChair() {
		return this.motorChair;
	}

	public void setMotorChair(String motorChair) {
		this.motorChair = motorChair;
	}

	public String getMotorPosture() {
		return this.motorPosture;
	}

	public void setMotorPosture(String motorPosture) {
		this.motorPosture = motorPosture;
	}

	public String getMotorGait() {
		return this.motorGait;
	}

	public void setMotorGait(String motorGait) {
		this.motorGait = motorGait;
	}

	public String getMotorStability() {
		return this.motorStability;
	}

	public void setMotorStability(String motorStability) {
		this.motorStability = motorStability;
	}

	public String getMotorHypokinesia() {
		return this.motorHypokinesia;
	}

	public void setMotorHypokinesia(String motorHypokinesia) {
		this.motorHypokinesia = motorHypokinesia;
	}

	public String getDyskinesiasDuration() {
		return this.dyskinesiasDuration;
	}

	public void setDyskinesiasDuration(String dyskinesiasDuration) {
		this.dyskinesiasDuration = dyskinesiasDuration;
	}

	public String getDyskinesiasDisability() {
		return this.dyskinesiasDisability;
	}

	public void setDyskinesiasDisability(String dyskinesiasDisability) {
		this.dyskinesiasDisability = dyskinesiasDisability;
	}

	public String getDyskinesiasPainful() {
		return this.dyskinesiasPainful;
	}

	public void setDyskinesiasPainful(String dyskinesiasPainful) {
		this.dyskinesiasPainful = dyskinesiasPainful;
	}

	public String getDyskinesiasDystonia() {
		return this.dyskinesiasDystonia;
	}

	public void setDyskinesiasDystonia(String dyskinesiasDystonia) {
		this.dyskinesiasDystonia = dyskinesiasDystonia;
	}

	public String getPeriodsPredictable() {
		return this.periodsPredictable;
	}

	public void setPeriodsPredictable(String periodsPredictable) {
		this.periodsPredictable = periodsPredictable;
	}

	public String getPeriodsUnpredictable() {
		return this.periodsUnpredictable;
	}

	public void setPeriodsUnpredictable(String periodsUnpredictable) {
		this.periodsUnpredictable = periodsUnpredictable;
	}

	public String getPeriodsComeonSudden() {
		return this.periodsComeonSudden;
	}

	public void setPeriodsComeonSudden(String periodsComeonSudden) {
		this.periodsComeonSudden = periodsComeonSudden;
	}

	public String getPatientWalking() {
		return this.patientWalking;
	}

	public void setPatientWalking(String patientWalking) {
		this.patientWalking = patientWalking;
	}

	public String getAnorexia() {
		return this.anorexia;
	}

	public void setAnorexia(String anorexia) {
		this.anorexia = anorexia;
	}

	public String getInsomnia() {
		return this.insomnia;
	}

	public void setInsomnia(String insomnia) {
		this.insomnia = insomnia;
	}

	public String getOrthostasis() {
		return this.orthostasis;
	}

	public void setOrthostasis(String orthostasis) {
		this.orthostasis = orthostasis;
	}

	public String getHoehnAndYahrstaging() {
		return this.hoehnAndYahrstaging;
	}

	public void setHoehnAndYahrstaging(String hoehnAndYahrstaging) {
		this.hoehnAndYahrstaging = hoehnAndYahrstaging;
	}

	public String getRankinTotal() {
		return this.rankinTotal;
	}

	public void setRankinTotal(String rankinTotal) {
		this.rankinTotal = rankinTotal;
	}

	public String getBarthelIndexTotal() {
		return this.barthelIndexTotal;
	}

	public void setBarthelIndexTotal(String barthelIndexTotal) {
		this.barthelIndexTotal = barthelIndexTotal;
	}

	public String getNihStrokeScaleTotal() {
		return this.nihStrokeScaleTotal;
	}

	public void setNihStrokeScaleTotal(String nihStrokeScaleTotal) {
		this.nihStrokeScaleTotal = nihStrokeScaleTotal;
	}

	public String getUpdrsMoodTotal() {
		return this.updrsMoodTotal;
	}

	public void setUpdrsMoodTotal(String updrsMoodTotal) {
		this.updrsMoodTotal = updrsMoodTotal;
	}

	public String getUpdrsDailylivingTotal() {
		return this.updrsDailylivingTotal;
	}

	public void setUpdrsDailylivingTotal(String updrsDailylivingTotal) {
		this.updrsDailylivingTotal = updrsDailylivingTotal;
	}

	public String getUpdrsMotorexamTotal() {
		return this.updrsMotorexamTotal;
	}

	public void setUpdrsMotorexamTotal(String updrsMotorexamTotal) {
		this.updrsMotorexamTotal = updrsMotorexamTotal;
	}

	public String getUpdrsDyskinesiasTotal() {
		return this.updrsDyskinesiasTotal;
	}

	public void setUpdrsDyskinesiasTotal(String updrsDyskinesiasTotal) {
		this.updrsDyskinesiasTotal = updrsDyskinesiasTotal;
	}

	public String getUpdrsClinicalTotal() {
		return this.updrsClinicalTotal;
	}

	public void setUpdrsClinicalTotal(String updrsClinicalTotal) {
		this.updrsClinicalTotal = updrsClinicalTotal;
	}

	public String getUpdrsOtherclinicalTotal() {
		return this.updrsOtherclinicalTotal;
	}

	public void setUpdrsOtherclinicalTotal(String updrsOtherclinicalTotal) {
		this.updrsOtherclinicalTotal = updrsOtherclinicalTotal;
	}

	public String getUpdrsHoehnandyahrTotal() {
		return this.updrsHoehnandyahrTotal;
	}

	public void setUpdrsHoehnandyahrTotal(String updrsHoehnandyahrTotal) {
		this.updrsHoehnandyahrTotal = updrsHoehnandyahrTotal;
	}

	
	public String getGeneratedBy() {
		return this.generatedBy;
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
	public String getSaraGait() {
		return saraGait;
	}
	public void setSaraGait(String saraGait) {
		this.saraGait = saraGait;
	}
	public String getSaraStance() {
		return saraStance;
	}
	public void setSaraStance(String saraStance) {
		this.saraStance = saraStance;
	}
	public String getSaraSitting() {
		return saraSitting;
	}
	public void setSaraSitting(String saraSitting) {
		this.saraSitting = saraSitting;
	}
	public String getSaraSpeechDisturbance() {
		return saraSpeechDisturbance;
	}
	public void setSaraSpeechDisturbance(String saraSpeechDisturbance) {
		this.saraSpeechDisturbance = saraSpeechDisturbance;
	}
	public String getSaraFingerChase() {
		return saraFingerChase;
	}
	public void setSaraFingerChase(String saraFingerChase) {
		this.saraFingerChase = saraFingerChase;
	}
	public String getSaraNoseFinger() {
		return saraNoseFinger;
	}
	public void setSaraNoseFinger(String saraNoseFinger) {
		this.saraNoseFinger = saraNoseFinger;
	}
	public String getSaraHandMovements() {
		return saraHandMovements;
	}
	public void setSaraHandMovements(String saraHandMovements) {
		this.saraHandMovements = saraHandMovements;
	}
	public String getSaraHeelShin() {
		return saraHeelShin;
	}
	public void setSaraHeelShin(String saraHeelShin) {
		this.saraHeelShin = saraHeelShin;
	}
	public String getSaraGainTotal() {
		return saraGainTotal;
	}
	public void setSaraGainTotal(String saraGainTotal) {
		this.saraGainTotal = saraGainTotal;
	}
	public String getGradeOneCheck() {
		return gradeOneCheck;
	}
	public void setGradeOneCheck(String gradeOneCheck) {
		this.gradeOneCheck = gradeOneCheck;
	}
	public String getGradeTwoCheck() {
		return gradeTwoCheck;
	}
	public void setGradeTwoCheck(String gradeTwoCheck) {
		this.gradeTwoCheck = gradeTwoCheck;
	}
	public String getGradeThreeCheck() {
		return gradeThreeCheck;
	}
	public void setGradeThreeCheck(String gradeThreeCheck) {
		this.gradeThreeCheck = gradeThreeCheck;
	}
	public String getGradeFourCheck() {
		return gradeFourCheck;
	}
	public void setGradeFourCheck(String gradeFourCheck) {
		this.gradeFourCheck = gradeFourCheck;
	}
	public String getGradeFiveCheck() {
		return gradeFiveCheck;
	}
	public void setGradeFiveCheck(String gradeFiveCheck) {
		this.gradeFiveCheck = gradeFiveCheck;
	}
	public String getGradeSixCheck() {
		return gradeSixCheck;
	}
	public void setGradeSixCheck(String gradeSixCheck) {
		this.gradeSixCheck = gradeSixCheck;
	}
	public String getRankinScaleCheck() {
		return rankinScaleCheck;
	}
	public void setRankinScaleCheck(String rankinScaleCheck) {
		this.rankinScaleCheck = rankinScaleCheck;
	}
	public String getBarthelIndexCheck() {
		return barthelIndexCheck;
	}
	public void setBarthelIndexCheck(String barthelIndexCheck) {
		this.barthelIndexCheck = barthelIndexCheck;
	}
	
	public String getBrackmannCheck() {
		return brackmannCheck;
	}
	public void setBrackmannCheck(String brackmannCheck) {
		this.brackmannCheck = brackmannCheck;
	}
	public String getSaraGaitCheck() {
		return saraGaitCheck;
	}
	public void setSaraGaitCheck(String saraGaitCheck) {
		this.saraGaitCheck = saraGaitCheck;
	}
	public String getUpdrsMoodCheck() {
		return updrsMoodCheck;
	}
	public void setUpdrsMoodCheck(String updrsMoodCheck) {
		this.updrsMoodCheck = updrsMoodCheck;
	}
	public String getNihStrokeCheck() {
		return nihStrokeCheck;
	}
	public void setNihStrokeCheck(String nihStrokeCheck) {
		this.nihStrokeCheck = nihStrokeCheck;
	}
	
}