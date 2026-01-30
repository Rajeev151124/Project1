package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PreOpChecklistTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PreOpChecklistTbl implements java.io.Serializable {

	// Fields

	private Integer preOpChecklistId;
	private OtWorklistTbl otWorklistTbl;
	private String isBandOn;
	private String isBandOnDesc;
	private String isPac;
	private String isPacDesc;
	private String physicianClearance;
	private String physicianClearanceDesc;
	private String consentForSurgery;
	private String consentForSurgeryDesc;
	private String identificationOfSite;
	private String identificationOfSiteDesc;
	private String isSkinPrep;
	private String isSkinPrepDesc;
	private String nbmSince;
	private String nbmSinceDesc;
	private String isAllergies;
	private String isAllergiesDesc;
	private String isPreOpMedications;
	private String isPreOpMedicationsDesc;
	private String isAntiplateletsGiven;
	private String isAntiplateletsGivenDesc;
	private String temp;
	private String tempDesc;
	private String pulse;
	private String pulseDesc;
	private String respRate;
	private String respRateDesc;
	private String bp;
	private String bpDesc;
	private String bladder;
	private String bladderDesc;
	private String otDressOn;
	private String otDressOnDesc;
	private String jewellary;
	private String jewellaryDesc;
	private String prosthesis;
	private String prosthesisDesc;
	private String dentures;
	private String denturesDesc;
	private String pacemaker;
	private String pacemakerDesc;
	private String avFistulaOnHand;
	private String avFistulaOnHandDesc;
	private String hiv;
	private String hivDesc;
	private String hbsAg;
	private String hbsAgDesc;
	private String hcv;
	private String hcvDesc;
	private String bloodGrouping;
	private String bloodGroupingDesc;
	private String rhTyping;
	private String rhTypingDesc;
	private String bldProductsReserved;
	private String bldProductsReservedDesc;
	private String frozenBiopsyReq;
	private String frozenBiopsyReqDesc;
	private String radiologyFilmsReq;
	private String radiologyFilmsReqDesc;
	private String painScore;
	private String painScoreDesc;
	private String surgicalProfile;
	private String surgicalProfileDesc;
	private String isWardNurse;
	private String isBandOnOt;
	private String isBandOnDescOt;
	private String isPacOt;
	private String isPacDescOt;
	private String physicianClearanceOt;
	private String physicianClearanceDescOt;
	private String consentForSurgeryOt;
	private String consentForSurgeryDescOt;
	private String identificationOfSiteOt;
	private String identificationOfSiteDescOt;
	private String isSkinPrepOt;
	private String isSkinPrepDescOt;
	private String nbmSinceOt;
	private String nbmSinceDescOt;
	private String isAllergiesOt;
	private String isAllergiesDescOt;
	private String isPreOpMedicationsOt;
	private String isPreOpMedicationsDescOt;
	private String isAntiplateletsGivenOt;
	private String isAntiplateletsGivenDescOt;
	private String tempOt;
	private String tempDescOt;
	private String pulseOt;
	private String pulseDescOt;
	private String respRateOt;
	private String respRateDescOt;
	private String bpOt;
	private String bpDescOt;
	private String bladderOt;
	private String bladderDescOt;
	private String otDressOnOt;
	private String otDressOnDescOt;
	private String jewellaryOt;
	private String jewellaryDescOt;
	private String prosthesisOt;
	private String prosthesisDescOt;
	private String denturesOt;
	private String denturesDescOt;
	private String pacemakerOt;
	private String pacemakerDescOt;
	private String avFistulaOnHandOt;
	private String avFistulaOnHandDescOt;
	private String hivOt;
	private String hivDescOt;
	private String hbsAgOt;
	private String hbsAgDescOt;
	private String hcvOt;
	private String hcvDescOt;
	private String bloodGroupingOt;
	private String bloodGroupingDescOt;
	private String rhTypingOt;
	private String rhTypingDescOt;
	private String bldProductsReservedOt;
	private String bldProductsReservedDescOt;
	private String frozenBiopsyReqOt;
	private String frozenBiopsyReqDescOt;
	private String radiologyFilmsReqOt;
	private String radiologyFilmsReqDescOt;
	private String painScoreOt;
	private String painScoreDescOt;
	private String surgicalProfileOt;
	private String surgicalProfileDescOt;
	private String isOtNurse;
	private String generatedBy;
	private Date generatedDate;
	private String generatedByWn;
	private Date generatedDateWn;
	private String otSignOff;
	private String wardSignOff;

	// Constructors

	/** default constructor */
	public PreOpChecklistTbl() {
	}

	// Property accessors

	public Integer getPreOpChecklistId() {
		return this.preOpChecklistId;
	}

	public void setPreOpChecklistId(Integer preOpChecklistId) {
		this.preOpChecklistId = preOpChecklistId;
	}

	public OtWorklistTbl getOtWorklistTbl() {
		return this.otWorklistTbl;
	}

	public void setOtWorklistTbl(OtWorklistTbl otWorklistTbl) {
		this.otWorklistTbl = otWorklistTbl;
	}

	public String getIsBandOn() {
		return this.isBandOn;
	}

	public void setIsBandOn(String isBandOn) {
		this.isBandOn = isBandOn;
	}

	public String getIsBandOnDesc() {
		return this.isBandOnDesc;
	}

	public void setIsBandOnDesc(String isBandOnDesc) {
		this.isBandOnDesc = isBandOnDesc;
	}

	public String getIsPac() {
		return this.isPac;
	}

	public void setIsPac(String isPac) {
		this.isPac = isPac;
	}

	public String getIsPacDesc() {
		return this.isPacDesc;
	}

	public void setIsPacDesc(String isPacDesc) {
		this.isPacDesc = isPacDesc;
	}

	public String getPhysicianClearance() {
		return this.physicianClearance;
	}

	public void setPhysicianClearance(String physicianClearance) {
		this.physicianClearance = physicianClearance;
	}

	public String getPhysicianClearanceDesc() {
		return this.physicianClearanceDesc;
	}

	public void setPhysicianClearanceDesc(String physicianClearanceDesc) {
		this.physicianClearanceDesc = physicianClearanceDesc;
	}

	public String getConsentForSurgery() {
		return this.consentForSurgery;
	}

	public void setConsentForSurgery(String consentForSurgery) {
		this.consentForSurgery = consentForSurgery;
	}

	public String getConsentForSurgeryDesc() {
		return this.consentForSurgeryDesc;
	}

	public void setConsentForSurgeryDesc(String consentForSurgeryDesc) {
		this.consentForSurgeryDesc = consentForSurgeryDesc;
	}

	public String getIdentificationOfSite() {
		return this.identificationOfSite;
	}

	public void setIdentificationOfSite(String identificationOfSite) {
		this.identificationOfSite = identificationOfSite;
	}

	public String getIdentificationOfSiteDesc() {
		return this.identificationOfSiteDesc;
	}

	public void setIdentificationOfSiteDesc(String identificationOfSiteDesc) {
		this.identificationOfSiteDesc = identificationOfSiteDesc;
	}

	public String getIsSkinPrep() {
		return this.isSkinPrep;
	}

	public void setIsSkinPrep(String isSkinPrep) {
		this.isSkinPrep = isSkinPrep;
	}

	public String getIsSkinPrepDesc() {
		return this.isSkinPrepDesc;
	}

	public void setIsSkinPrepDesc(String isSkinPrepDesc) {
		this.isSkinPrepDesc = isSkinPrepDesc;
	}

	public String getNbmSince() {
		return this.nbmSince;
	}

	public void setNbmSince(String nbmSince) {
		this.nbmSince = nbmSince;
	}

	public String getNbmSinceDesc() {
		return this.nbmSinceDesc;
	}

	public void setNbmSinceDesc(String nbmSinceDesc) {
		this.nbmSinceDesc = nbmSinceDesc;
	}

	public String getIsAllergies() {
		return this.isAllergies;
	}

	public void setIsAllergies(String isAllergies) {
		this.isAllergies = isAllergies;
	}

	public String getIsAllergiesDesc() {
		return this.isAllergiesDesc;
	}

	public void setIsAllergiesDesc(String isAllergiesDesc) {
		this.isAllergiesDesc = isAllergiesDesc;
	}

	public String getIsPreOpMedications() {
		return this.isPreOpMedications;
	}

	public void setIsPreOpMedications(String isPreOpMedications) {
		this.isPreOpMedications = isPreOpMedications;
	}

	public String getIsPreOpMedicationsDesc() {
		return this.isPreOpMedicationsDesc;
	}

	public void setIsPreOpMedicationsDesc(String isPreOpMedicationsDesc) {
		this.isPreOpMedicationsDesc = isPreOpMedicationsDesc;
	}

	public String getIsAntiplateletsGiven() {
		return this.isAntiplateletsGiven;
	}

	public void setIsAntiplateletsGiven(String isAntiplateletsGiven) {
		this.isAntiplateletsGiven = isAntiplateletsGiven;
	}

	public String getIsAntiplateletsGivenDesc() {
		return this.isAntiplateletsGivenDesc;
	}

	public void setIsAntiplateletsGivenDesc(String isAntiplateletsGivenDesc) {
		this.isAntiplateletsGivenDesc = isAntiplateletsGivenDesc;
	}

	public String getTemp() {
		return this.temp;
	}

	public void setTemp(String temp) {
		this.temp = temp;
	}

	public String getTempDesc() {
		return this.tempDesc;
	}

	public void setTempDesc(String tempDesc) {
		this.tempDesc = tempDesc;
	}

	public String getPulse() {
		return this.pulse;
	}

	public void setPulse(String pulse) {
		this.pulse = pulse;
	}

	public String getPulseDesc() {
		return this.pulseDesc;
	}

	public void setPulseDesc(String pulseDesc) {
		this.pulseDesc = pulseDesc;
	}

	public String getRespRate() {
		return this.respRate;
	}

	public void setRespRate(String respRate) {
		this.respRate = respRate;
	}

	public String getRespRateDesc() {
		return this.respRateDesc;
	}

	public void setRespRateDesc(String respRateDesc) {
		this.respRateDesc = respRateDesc;
	}

	public String getBp() {
		return this.bp;
	}

	public void setBp(String bp) {
		this.bp = bp;
	}

	public String getBpDesc() {
		return this.bpDesc;
	}

	public void setBpDesc(String bpDesc) {
		this.bpDesc = bpDesc;
	}

	public String getBladder() {
		return this.bladder;
	}

	public void setBladder(String bladder) {
		this.bladder = bladder;
	}

	public String getBladderDesc() {
		return this.bladderDesc;
	}

	public void setBladderDesc(String bladderDesc) {
		this.bladderDesc = bladderDesc;
	}

	public String getOtDressOn() {
		return this.otDressOn;
	}

	public void setOtDressOn(String otDressOn) {
		this.otDressOn = otDressOn;
	}

	public String getOtDressOnDesc() {
		return this.otDressOnDesc;
	}

	public void setOtDressOnDesc(String otDressOnDesc) {
		this.otDressOnDesc = otDressOnDesc;
	}

	public String getJewellary() {
		return this.jewellary;
	}

	public void setJewellary(String jewellary) {
		this.jewellary = jewellary;
	}

	public String getJewellaryDesc() {
		return this.jewellaryDesc;
	}

	public void setJewellaryDesc(String jewellaryDesc) {
		this.jewellaryDesc = jewellaryDesc;
	}

	public String getProsthesis() {
		return this.prosthesis;
	}

	public void setProsthesis(String prosthesis) {
		this.prosthesis = prosthesis;
	}

	public String getProsthesisDesc() {
		return this.prosthesisDesc;
	}

	public void setProsthesisDesc(String prosthesisDesc) {
		this.prosthesisDesc = prosthesisDesc;
	}

	public String getDentures() {
		return this.dentures;
	}

	public void setDentures(String dentures) {
		this.dentures = dentures;
	}

	public String getDenturesDesc() {
		return this.denturesDesc;
	}

	public void setDenturesDesc(String denturesDesc) {
		this.denturesDesc = denturesDesc;
	}

	public String getPacemaker() {
		return this.pacemaker;
	}

	public void setPacemaker(String pacemaker) {
		this.pacemaker = pacemaker;
	}

	public String getPacemakerDesc() {
		return this.pacemakerDesc;
	}

	public void setPacemakerDesc(String pacemakerDesc) {
		this.pacemakerDesc = pacemakerDesc;
	}

	public String getAvFistulaOnHand() {
		return this.avFistulaOnHand;
	}

	public void setAvFistulaOnHand(String avFistulaOnHand) {
		this.avFistulaOnHand = avFistulaOnHand;
	}

	public String getAvFistulaOnHandDesc() {
		return this.avFistulaOnHandDesc;
	}

	public void setAvFistulaOnHandDesc(String avFistulaOnHandDesc) {
		this.avFistulaOnHandDesc = avFistulaOnHandDesc;
	}

	public String getHiv() {
		return this.hiv;
	}

	public void setHiv(String hiv) {
		this.hiv = hiv;
	}

	public String getHivDesc() {
		return this.hivDesc;
	}

	public void setHivDesc(String hivDesc) {
		this.hivDesc = hivDesc;
	}

	public String getHbsAg() {
		return this.hbsAg;
	}

	public void setHbsAg(String hbsAg) {
		this.hbsAg = hbsAg;
	}

	public String getHbsAgDesc() {
		return this.hbsAgDesc;
	}

	public void setHbsAgDesc(String hbsAgDesc) {
		this.hbsAgDesc = hbsAgDesc;
	}

	public String getHcv() {
		return this.hcv;
	}

	public void setHcv(String hcv) {
		this.hcv = hcv;
	}

	public String getHcvDesc() {
		return this.hcvDesc;
	}

	public void setHcvDesc(String hcvDesc) {
		this.hcvDesc = hcvDesc;
	}

	public String getBloodGrouping() {
		return this.bloodGrouping;
	}

	public void setBloodGrouping(String bloodGrouping) {
		this.bloodGrouping = bloodGrouping;
	}

	public String getBloodGroupingDesc() {
		return this.bloodGroupingDesc;
	}

	public void setBloodGroupingDesc(String bloodGroupingDesc) {
		this.bloodGroupingDesc = bloodGroupingDesc;
	}

	public String getRhTyping() {
		return this.rhTyping;
	}

	public void setRhTyping(String rhTyping) {
		this.rhTyping = rhTyping;
	}

	public String getRhTypingDesc() {
		return this.rhTypingDesc;
	}

	public void setRhTypingDesc(String rhTypingDesc) {
		this.rhTypingDesc = rhTypingDesc;
	}

	public String getBldProductsReserved() {
		return this.bldProductsReserved;
	}

	public void setBldProductsReserved(String bldProductsReserved) {
		this.bldProductsReserved = bldProductsReserved;
	}

	public String getBldProductsReservedDesc() {
		return this.bldProductsReservedDesc;
	}

	public void setBldProductsReservedDesc(String bldProductsReservedDesc) {
		this.bldProductsReservedDesc = bldProductsReservedDesc;
	}

	public String getFrozenBiopsyReq() {
		return this.frozenBiopsyReq;
	}

	public void setFrozenBiopsyReq(String frozenBiopsyReq) {
		this.frozenBiopsyReq = frozenBiopsyReq;
	}

	public String getFrozenBiopsyReqDesc() {
		return this.frozenBiopsyReqDesc;
	}

	public void setFrozenBiopsyReqDesc(String frozenBiopsyReqDesc) {
		this.frozenBiopsyReqDesc = frozenBiopsyReqDesc;
	}

	public String getRadiologyFilmsReq() {
		return this.radiologyFilmsReq;
	}

	public void setRadiologyFilmsReq(String radiologyFilmsReq) {
		this.radiologyFilmsReq = radiologyFilmsReq;
	}

	public String getRadiologyFilmsReqDesc() {
		return this.radiologyFilmsReqDesc;
	}

	public void setRadiologyFilmsReqDesc(String radiologyFilmsReqDesc) {
		this.radiologyFilmsReqDesc = radiologyFilmsReqDesc;
	}

	public String getPainScore() {
		return this.painScore;
	}

	public void setPainScore(String painScore) {
		this.painScore = painScore;
	}

	public String getPainScoreDesc() {
		return this.painScoreDesc;
	}

	public void setPainScoreDesc(String painScoreDesc) {
		this.painScoreDesc = painScoreDesc;
	}

	public String getSurgicalProfile() {
		return this.surgicalProfile;
	}

	public void setSurgicalProfile(String surgicalProfile) {
		this.surgicalProfile = surgicalProfile;
	}

	public String getSurgicalProfileDesc() {
		return this.surgicalProfileDesc;
	}

	public void setSurgicalProfileDesc(String surgicalProfileDesc) {
		this.surgicalProfileDesc = surgicalProfileDesc;
	}

	public String getIsBandOnOt() {
		return this.isBandOnOt;
	}

	public void setIsBandOnOt(String isBandOnOt) {
		this.isBandOnOt = isBandOnOt;
	}

	public String getIsBandOnDescOt() {
		return this.isBandOnDescOt;
	}

	public void setIsBandOnDescOt(String isBandOnDescOt) {
		this.isBandOnDescOt = isBandOnDescOt;
	}

	public String getIsPacOt() {
		return this.isPacOt;
	}

	public void setIsPacOt(String isPacOt) {
		this.isPacOt = isPacOt;
	}

	public String getIsPacDescOt() {
		return this.isPacDescOt;
	}

	public void setIsPacDescOt(String isPacDescOt) {
		this.isPacDescOt = isPacDescOt;
	}

	public String getPhysicianClearanceOt() {
		return this.physicianClearanceOt;
	}

	public void setPhysicianClearanceOt(String physicianClearanceOt) {
		this.physicianClearanceOt = physicianClearanceOt;
	}

	public String getPhysicianClearanceDescOt() {
		return this.physicianClearanceDescOt;
	}

	public void setPhysicianClearanceDescOt(String physicianClearanceDescOt) {
		this.physicianClearanceDescOt = physicianClearanceDescOt;
	}

	public String getConsentForSurgeryOt() {
		return this.consentForSurgeryOt;
	}

	public void setConsentForSurgeryOt(String consentForSurgeryOt) {
		this.consentForSurgeryOt = consentForSurgeryOt;
	}

	public String getConsentForSurgeryDescOt() {
		return this.consentForSurgeryDescOt;
	}

	public void setConsentForSurgeryDescOt(String consentForSurgeryDescOt) {
		this.consentForSurgeryDescOt = consentForSurgeryDescOt;
	}

	public String getIdentificationOfSiteOt() {
		return this.identificationOfSiteOt;
	}

	public void setIdentificationOfSiteOt(String identificationOfSiteOt) {
		this.identificationOfSiteOt = identificationOfSiteOt;
	}

	public String getIdentificationOfSiteDescOt() {
		return this.identificationOfSiteDescOt;
	}

	public void setIdentificationOfSiteDescOt(String identificationOfSiteDescOt) {
		this.identificationOfSiteDescOt = identificationOfSiteDescOt;
	}

	public String getIsSkinPrepOt() {
		return this.isSkinPrepOt;
	}

	public void setIsSkinPrepOt(String isSkinPrepOt) {
		this.isSkinPrepOt = isSkinPrepOt;
	}

	public String getIsSkinPrepDescOt() {
		return this.isSkinPrepDescOt;
	}

	public void setIsSkinPrepDescOt(String isSkinPrepDescOt) {
		this.isSkinPrepDescOt = isSkinPrepDescOt;
	}

	public String getNbmSinceOt() {
		return this.nbmSinceOt;
	}

	public void setNbmSinceOt(String nbmSinceOt) {
		this.nbmSinceOt = nbmSinceOt;
	}

	public String getNbmSinceDescOt() {
		return this.nbmSinceDescOt;
	}

	public void setNbmSinceDescOt(String nbmSinceDescOt) {
		this.nbmSinceDescOt = nbmSinceDescOt;
	}

	public String getIsAllergiesOt() {
		return this.isAllergiesOt;
	}

	public void setIsAllergiesOt(String isAllergiesOt) {
		this.isAllergiesOt = isAllergiesOt;
	}

	public String getIsAllergiesDescOt() {
		return this.isAllergiesDescOt;
	}

	public void setIsAllergiesDescOt(String isAllergiesDescOt) {
		this.isAllergiesDescOt = isAllergiesDescOt;
	}

	public String getIsPreOpMedicationsOt() {
		return this.isPreOpMedicationsOt;
	}

	public void setIsPreOpMedicationsOt(String isPreOpMedicationsOt) {
		this.isPreOpMedicationsOt = isPreOpMedicationsOt;
	}

	public String getIsPreOpMedicationsDescOt() {
		return this.isPreOpMedicationsDescOt;
	}

	public void setIsPreOpMedicationsDescOt(String isPreOpMedicationsDescOt) {
		this.isPreOpMedicationsDescOt = isPreOpMedicationsDescOt;
	}

	public String getIsAntiplateletsGivenOt() {
		return this.isAntiplateletsGivenOt;
	}

	public void setIsAntiplateletsGivenOt(String isAntiplateletsGivenOt) {
		this.isAntiplateletsGivenOt = isAntiplateletsGivenOt;
	}

	public String getIsAntiplateletsGivenDescOt() {
		return this.isAntiplateletsGivenDescOt;
	}

	public void setIsAntiplateletsGivenDescOt(String isAntiplateletsGivenDescOt) {
		this.isAntiplateletsGivenDescOt = isAntiplateletsGivenDescOt;
	}

	public String getTempOt() {
		return this.tempOt;
	}

	public void setTempOt(String tempOt) {
		this.tempOt = tempOt;
	}

	public String getTempDescOt() {
		return this.tempDescOt;
	}

	public void setTempDescOt(String tempDescOt) {
		this.tempDescOt = tempDescOt;
	}

	public String getPulseOt() {
		return this.pulseOt;
	}

	public void setPulseOt(String pulseOt) {
		this.pulseOt = pulseOt;
	}

	public String getPulseDescOt() {
		return this.pulseDescOt;
	}

	public void setPulseDescOt(String pulseDescOt) {
		this.pulseDescOt = pulseDescOt;
	}

	public String getRespRateOt() {
		return this.respRateOt;
	}

	public void setRespRateOt(String respRateOt) {
		this.respRateOt = respRateOt;
	}

	public String getRespRateDescOt() {
		return this.respRateDescOt;
	}

	public void setRespRateDescOt(String respRateDescOt) {
		this.respRateDescOt = respRateDescOt;
	}

	public String getBpOt() {
		return this.bpOt;
	}

	public void setBpOt(String bpOt) {
		this.bpOt = bpOt;
	}

	public String getBpDescOt() {
		return this.bpDescOt;
	}

	public void setBpDescOt(String bpDescOt) {
		this.bpDescOt = bpDescOt;
	}

	public String getBladderOt() {
		return this.bladderOt;
	}

	public void setBladderOt(String bladderOt) {
		this.bladderOt = bladderOt;
	}

	public String getBladderDescOt() {
		return this.bladderDescOt;
	}

	public void setBladderDescOt(String bladderDescOt) {
		this.bladderDescOt = bladderDescOt;
	}

	public String getOtDressOnOt() {
		return this.otDressOnOt;
	}

	public void setOtDressOnOt(String otDressOnOt) {
		this.otDressOnOt = otDressOnOt;
	}

	public String getOtDressOnDescOt() {
		return this.otDressOnDescOt;
	}

	public void setOtDressOnDescOt(String otDressOnDescOt) {
		this.otDressOnDescOt = otDressOnDescOt;
	}

	public String getJewellaryOt() {
		return this.jewellaryOt;
	}

	public void setJewellaryOt(String jewellaryOt) {
		this.jewellaryOt = jewellaryOt;
	}

	public String getJewellaryDescOt() {
		return this.jewellaryDescOt;
	}

	public void setJewellaryDescOt(String jewellaryDescOt) {
		this.jewellaryDescOt = jewellaryDescOt;
	}

	public String getProsthesisOt() {
		return this.prosthesisOt;
	}

	public void setProsthesisOt(String prosthesisOt) {
		this.prosthesisOt = prosthesisOt;
	}

	public String getProsthesisDescOt() {
		return this.prosthesisDescOt;
	}

	public void setProsthesisDescOt(String prosthesisDescOt) {
		this.prosthesisDescOt = prosthesisDescOt;
	}

	public String getDenturesOt() {
		return this.denturesOt;
	}

	public void setDenturesOt(String denturesOt) {
		this.denturesOt = denturesOt;
	}

	public String getDenturesDescOt() {
		return this.denturesDescOt;
	}

	public void setDenturesDescOt(String denturesDescOt) {
		this.denturesDescOt = denturesDescOt;
	}

	public String getPacemakerOt() {
		return this.pacemakerOt;
	}

	public void setPacemakerOt(String pacemakerOt) {
		this.pacemakerOt = pacemakerOt;
	}

	public String getPacemakerDescOt() {
		return this.pacemakerDescOt;
	}

	public void setPacemakerDescOt(String pacemakerDescOt) {
		this.pacemakerDescOt = pacemakerDescOt;
	}

	public String getAvFistulaOnHandOt() {
		return this.avFistulaOnHandOt;
	}

	public void setAvFistulaOnHandOt(String avFistulaOnHandOt) {
		this.avFistulaOnHandOt = avFistulaOnHandOt;
	}

	public String getAvFistulaOnHandDescOt() {
		return this.avFistulaOnHandDescOt;
	}

	public void setAvFistulaOnHandDescOt(String avFistulaOnHandDescOt) {
		this.avFistulaOnHandDescOt = avFistulaOnHandDescOt;
	}

	public String getHivOt() {
		return this.hivOt;
	}

	public void setHivOt(String hivOt) {
		this.hivOt = hivOt;
	}

	public String getHivDescOt() {
		return this.hivDescOt;
	}

	public void setHivDescOt(String hivDescOt) {
		this.hivDescOt = hivDescOt;
	}

	public String getHbsAgOt() {
		return this.hbsAgOt;
	}

	public void setHbsAgOt(String hbsAgOt) {
		this.hbsAgOt = hbsAgOt;
	}

	public String getHbsAgDescOt() {
		return this.hbsAgDescOt;
	}

	public void setHbsAgDescOt(String hbsAgDescOt) {
		this.hbsAgDescOt = hbsAgDescOt;
	}

	public String getHcvOt() {
		return this.hcvOt;
	}

	public void setHcvOt(String hcvOt) {
		this.hcvOt = hcvOt;
	}

	public String getHcvDescOt() {
		return this.hcvDescOt;
	}

	public void setHcvDescOt(String hcvDescOt) {
		this.hcvDescOt = hcvDescOt;
	}

	public String getBloodGroupingOt() {
		return this.bloodGroupingOt;
	}

	public void setBloodGroupingOt(String bloodGroupingOt) {
		this.bloodGroupingOt = bloodGroupingOt;
	}

	public String getBloodGroupingDescOt() {
		return this.bloodGroupingDescOt;
	}

	public void setBloodGroupingDescOt(String bloodGroupingDescOt) {
		this.bloodGroupingDescOt = bloodGroupingDescOt;
	}

	public String getRhTypingOt() {
		return this.rhTypingOt;
	}

	public void setRhTypingOt(String rhTypingOt) {
		this.rhTypingOt = rhTypingOt;
	}

	public String getRhTypingDescOt() {
		return this.rhTypingDescOt;
	}

	public void setRhTypingDescOt(String rhTypingDescOt) {
		this.rhTypingDescOt = rhTypingDescOt;
	}

	public String getBldProductsReservedOt() {
		return this.bldProductsReservedOt;
	}

	public void setBldProductsReservedOt(String bldProductsReservedOt) {
		this.bldProductsReservedOt = bldProductsReservedOt;
	}

	public String getBldProductsReservedDescOt() {
		return this.bldProductsReservedDescOt;
	}

	public void setBldProductsReservedDescOt(String bldProductsReservedDescOt) {
		this.bldProductsReservedDescOt = bldProductsReservedDescOt;
	}

	public String getFrozenBiopsyReqOt() {
		return this.frozenBiopsyReqOt;
	}

	public void setFrozenBiopsyReqOt(String frozenBiopsyReqOt) {
		this.frozenBiopsyReqOt = frozenBiopsyReqOt;
	}

	public String getFrozenBiopsyReqDescOt() {
		return this.frozenBiopsyReqDescOt;
	}

	public void setFrozenBiopsyReqDescOt(String frozenBiopsyReqDescOt) {
		this.frozenBiopsyReqDescOt = frozenBiopsyReqDescOt;
	}

	public String getRadiologyFilmsReqOt() {
		return this.radiologyFilmsReqOt;
	}

	public void setRadiologyFilmsReqOt(String radiologyFilmsReqOt) {
		this.radiologyFilmsReqOt = radiologyFilmsReqOt;
	}

	public String getRadiologyFilmsReqDescOt() {
		return this.radiologyFilmsReqDescOt;
	}

	public void setRadiologyFilmsReqDescOt(String radiologyFilmsReqDescOt) {
		this.radiologyFilmsReqDescOt = radiologyFilmsReqDescOt;
	}

	public String getPainScoreOt() {
		return this.painScoreOt;
	}

	public void setPainScoreOt(String painScoreOt) {
		this.painScoreOt = painScoreOt;
	}

	public String getPainScoreDescOt() {
		return this.painScoreDescOt;
	}

	public void setPainScoreDescOt(String painScoreDescOt) {
		this.painScoreDescOt = painScoreDescOt;
	}

	public String getSurgicalProfileOt() {
		return this.surgicalProfileOt;
	}

	public void setSurgicalProfileOt(String surgicalProfileOt) {
		this.surgicalProfileOt = surgicalProfileOt;
	}

	public String getSurgicalProfileDescOt() {
		return this.surgicalProfileDescOt;
	}

	public void setSurgicalProfileDescOt(String surgicalProfileDescOt) {
		this.surgicalProfileDescOt = surgicalProfileDescOt;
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

	public String getIsWardNurse() {
		return isWardNurse;
	}

	public void setIsWardNurse(String isWardNurse) {
		this.isWardNurse = isWardNurse;
	}

	public String getIsOtNurse() {
		return isOtNurse;
	}

	public void setIsOtNurse(String isOtNurse) {
		this.isOtNurse = isOtNurse;
	}

	public String getGeneratedByWn() {
		return generatedByWn;
	}

	public void setGeneratedByWn(String generatedByWn) {
		this.generatedByWn = generatedByWn;
	}

	public Date getGeneratedDateWn() {
		return generatedDateWn;
	}

	public void setGeneratedDateWn(Date generatedDateWn) {
		this.generatedDateWn = generatedDateWn;
	}

	public String getOtSignOff() {
		return otSignOff;
	}

	public void setOtSignOff(String otSignOff) {
		this.otSignOff = otSignOff;
	}

	public String getWardSignOff() {
		return wardSignOff;
	}

	public void setWardSignOff(String wardSignOff) {
		this.wardSignOff = wardSignOff;
	}
	

}