package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PreAnesthesiaNotesTbl entity. @author MyEclipse Persistence Tools
 */

public class PreAnesthesiaNotesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long preAnesthesiaNotesId;
	private OtRequestDetailsTbl otRequestDetailsTbl;
	private OtWorklistTbl otWorklistTbl;
	private String operativeDiagnosis;
	private String procedures;
	private String allergies;
	private String vitalSigns;
	private Double temp;
	private Double pulse;
	private Double respRate;
	private Double bp;
	private Double height;
	private Double weight;
	private Double spo2;
	private String smoking;
	private String drugUse;
	private String alcohol;
	private String specify;
	private String cardiovascularSys;
	private String cardiovascularSysRemarks;
	private String gastrointestinalSystem;
	private String gastrointestinalSysRemarks;
	private String respiratorySys;
	private String respiratorySysRemarks;
	private String muscleSkeletonSys;
	private String muscleSkeletonSysRemarks;
	private String genitourinarySys;
	private String genitourinarySysRemarks;
	private String centralNervousSys;
	private String centralNervousSysRemarks;
	private String endocrineSystem;
	private String endocrineSystemRemarks;
	private String otherMedicalHistory;
	private String medicationDesc;
	private String medicationRemarks;
	private String prevAnestheticsDesc;
	private String prevAnestheticsRemarks;
	private String cns;
	private String cvs;
	private String rs;
	private String gi;
	private String gu;
	private String phyEndocrineSys;
	private String others;
	private String airwayDesc;
	private String airwayRemarks;
	private String cardiacDesc;
	private String cardiacRemarks;
	private String lungsDesc;
	private String lungsRemarks;
	private String otherFindings;
	private String laboratory;
	private String radiology;
	private String departmentResults;
	private String treatmentProcRes;
	private String ptAdvisedRegBt;
	private String abtsForExcDon;
	private String TH;
	private String TC;
	private String units;
	private String preMedication;
	private String npoStatus;
	private String preOpOthers;
	private String general;
	private String spinal;
	private String regional;
	private String epidural;
	private String pnb;
	private String anesOthers;
	private String mac;
	private String local;
	private String anesSpecify;
	private String asaClassI;
	private String asaClassIi;
	private String asaClassIii;
	private String asaClassIv;
	private String asaClassV;
	private String asaClass6e;
	private String anaestehsiaPlanDisPt;
	private String risksAndBenefitsDis;
	private String allQuestionsAns;
	private String invasiveMonitExp;
	private String generatedBy;
	private Date generatedDate;
	private Long bpDbp;
	private String comments;
	private String signOff;
	private String spineDesc;
	private String spineRemarks;
	private String htn;
	private String dm;
	private String cad;
	private String asthma;
	private String epilepsy;
	private String cva;
	private String icterus;
	private String pallor;
	private String lymphadenopathy;
	private String edema;
	private String sga;
	private String weightLoss;
	private String months;
	private String ecogStatus;
	private String airway;
	private String investigations;
	private String problems;
	private String advice;
	private String risksSpecificPatient;
	private String risksExplained;
	private String anaesthesiaCarePlan;
	private String anaesthesiaRiskInformationGiven;
	private String anaesthesiaRiskLangauge;
	private String consentGiven;
	private Date date;
	private String time;
	private String doctorname;
	private String telugu;
	private String english;
	private String inr;
	private String ptt;
	private String hb;
	private String wbc;
	private String platelets;
	private String bloodgroup;
	private String cue;
	private String bloodurea;
	private String serumcreatinine;
	private String serumelectrolytes;
	private String hbsag;
	private String hiv;
	private String hcv;
	private String ecg;
	private String echo;
	private String lft;
	private String tsh;
	private String xraychest;
	private String otherspecificinvest;
	private String ventilate;

	// Constructors

	/** default constructor */
	public PreAnesthesiaNotesTbl() {
	}

	/** minimal constructor */
	public PreAnesthesiaNotesTbl(Long preAnesthesiaNotesId) {
		this.preAnesthesiaNotesId = preAnesthesiaNotesId;
	}

	

	// Property accessors

	public Long getPreAnesthesiaNotesId() {
		return this.preAnesthesiaNotesId;
	}

	public void setPreAnesthesiaNotesId(Long preAnesthesiaNotesId) {
		this.preAnesthesiaNotesId = preAnesthesiaNotesId;
	}

	public OtRequestDetailsTbl getOtRequestDetailsTbl() {
		return this.otRequestDetailsTbl;
	}

	public void setOtRequestDetailsTbl(OtRequestDetailsTbl otRequestDetailsTbl) {
		this.otRequestDetailsTbl = otRequestDetailsTbl;
	}

	public OtWorklistTbl getOtWorklistTbl() {
		return this.otWorklistTbl;
	}

	public void setOtWorklistTbl(OtWorklistTbl otWorklistTbl) {
		this.otWorklistTbl = otWorklistTbl;
	}

	public String getOperativeDiagnosis() {
		return this.operativeDiagnosis;
	}

	public void setOperativeDiagnosis(String operativeDiagnosis) {
		this.operativeDiagnosis = operativeDiagnosis;
	}

	public String getProcedures() {
		return this.procedures;
	}

	public void setProcedures(String procedures) {
		this.procedures = procedures;
	}

	public String getAllergies() {
		return this.allergies;
	}

	public void setAllergies(String allergies) {
		this.allergies = allergies;
	}

	public String getVitalSigns() {
		return this.vitalSigns;
	}

	public void setVitalSigns(String vitalSigns) {
		this.vitalSigns = vitalSigns;
	}

	public Double getTemp() {
		return this.temp;
	}

	public void setTemp(Double temp) {
		this.temp = temp;
	}

	public Double getPulse() {
		return this.pulse;
	}

	public void setPulse(Double pulse) {
		this.pulse = pulse;
	}

	public Double getRespRate() {
		return this.respRate;
	}

	public void setRespRate(Double respRate) {
		this.respRate = respRate;
	}

	public Double getBp() {
		return this.bp;
	}

	public void setBp(Double bp) {
		this.bp = bp;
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

	public Double getSpo2() {
		return this.spo2;
	}

	public void setSpo2(Double spo2) {
		this.spo2 = spo2;
	}

	public String getSmoking() {
		return this.smoking;
	}

	public void setSmoking(String smoking) {
		this.smoking = smoking;
	}

	public String getDrugUse() {
		return this.drugUse;
	}

	public void setDrugUse(String drugUse) {
		this.drugUse = drugUse;
	}

	public String getAlcohol() {
		return this.alcohol;
	}

	public void setAlcohol(String alcohol) {
		this.alcohol = alcohol;
	}

	public String getSpecify() {
		return this.specify;
	}

	public void setSpecify(String specify) {
		this.specify = specify;
	}

	public String getCardiovascularSys() {
		return this.cardiovascularSys;
	}

	public void setCardiovascularSys(String cardiovascularSys) {
		this.cardiovascularSys = cardiovascularSys;
	}

	public String getCardiovascularSysRemarks() {
		return this.cardiovascularSysRemarks;
	}

	public void setCardiovascularSysRemarks(String cardiovascularSysRemarks) {
		this.cardiovascularSysRemarks = cardiovascularSysRemarks;
	}

	public String getGastrointestinalSystem() {
		return this.gastrointestinalSystem;
	}

	public void setGastrointestinalSystem(String gastrointestinalSystem) {
		this.gastrointestinalSystem = gastrointestinalSystem;
	}

	public String getGastrointestinalSysRemarks() {
		return this.gastrointestinalSysRemarks;
	}

	public void setGastrointestinalSysRemarks(String gastrointestinalSysRemarks) {
		this.gastrointestinalSysRemarks = gastrointestinalSysRemarks;
	}

	public String getRespiratorySys() {
		return this.respiratorySys;
	}

	public void setRespiratorySys(String respiratorySys) {
		this.respiratorySys = respiratorySys;
	}

	public String getRespiratorySysRemarks() {
		return this.respiratorySysRemarks;
	}

	public void setRespiratorySysRemarks(String respiratorySysRemarks) {
		this.respiratorySysRemarks = respiratorySysRemarks;
	}

	public String getMuscleSkeletonSys() {
		return this.muscleSkeletonSys;
	}

	public void setMuscleSkeletonSys(String muscleSkeletonSys) {
		this.muscleSkeletonSys = muscleSkeletonSys;
	}

	public String getMuscleSkeletonSysRemarks() {
		return this.muscleSkeletonSysRemarks;
	}

	public void setMuscleSkeletonSysRemarks(String muscleSkeletonSysRemarks) {
		this.muscleSkeletonSysRemarks = muscleSkeletonSysRemarks;
	}

	public String getGenitourinarySys() {
		return this.genitourinarySys;
	}

	public void setGenitourinarySys(String genitourinarySys) {
		this.genitourinarySys = genitourinarySys;
	}

	public String getGenitourinarySysRemarks() {
		return this.genitourinarySysRemarks;
	}

	public void setGenitourinarySysRemarks(String genitourinarySysRemarks) {
		this.genitourinarySysRemarks = genitourinarySysRemarks;
	}

	public String getCentralNervousSys() {
		return this.centralNervousSys;
	}

	public void setCentralNervousSys(String centralNervousSys) {
		this.centralNervousSys = centralNervousSys;
	}

	public String getCentralNervousSysRemarks() {
		return this.centralNervousSysRemarks;
	}

	public void setCentralNervousSysRemarks(String centralNervousSysRemarks) {
		this.centralNervousSysRemarks = centralNervousSysRemarks;
	}

	public String getEndocrineSystem() {
		return this.endocrineSystem;
	}

	public void setEndocrineSystem(String endocrineSystem) {
		this.endocrineSystem = endocrineSystem;
	}

	public String getEndocrineSystemRemarks() {
		return this.endocrineSystemRemarks;
	}

	public void setEndocrineSystemRemarks(String endocrineSystemRemarks) {
		this.endocrineSystemRemarks = endocrineSystemRemarks;
	}

	public String getOtherMedicalHistory() {
		return this.otherMedicalHistory;
	}

	public void setOtherMedicalHistory(String otherMedicalHistory) {
		this.otherMedicalHistory = otherMedicalHistory;
	}

	public String getMedicationDesc() {
		return this.medicationDesc;
	}

	public void setMedicationDesc(String medicationDesc) {
		this.medicationDesc = medicationDesc;
	}

	public String getMedicationRemarks() {
		return this.medicationRemarks;
	}

	public void setMedicationRemarks(String medicationRemarks) {
		this.medicationRemarks = medicationRemarks;
	}

	public String getPrevAnestheticsDesc() {
		return this.prevAnestheticsDesc;
	}

	public void setPrevAnestheticsDesc(String prevAnestheticsDesc) {
		this.prevAnestheticsDesc = prevAnestheticsDesc;
	}

	public String getPrevAnestheticsRemarks() {
		return this.prevAnestheticsRemarks;
	}

	public void setPrevAnestheticsRemarks(String prevAnestheticsRemarks) {
		this.prevAnestheticsRemarks = prevAnestheticsRemarks;
	}

	public String getCns() {
		return this.cns;
	}

	public void setCns(String cns) {
		this.cns = cns;
	}

	public String getCvs() {
		return this.cvs;
	}

	public void setCvs(String cvs) {
		this.cvs = cvs;
	}

	public String getRs() {
		return this.rs;
	}

	public void setRs(String rs) {
		this.rs = rs;
	}

	public String getGi() {
		return this.gi;
	}

	public void setGi(String gi) {
		this.gi = gi;
	}

	public String getGu() {
		return this.gu;
	}

	public void setGu(String gu) {
		this.gu = gu;
	}

	public String getPhyEndocrineSys() {
		return this.phyEndocrineSys;
	}

	public void setPhyEndocrineSys(String phyEndocrineSys) {
		this.phyEndocrineSys = phyEndocrineSys;
	}

	public String getOthers() {
		return this.others;
	}

	public void setOthers(String others) {
		this.others = others;
	}

	public String getAirwayDesc() {
		return this.airwayDesc;
	}

	public void setAirwayDesc(String airwayDesc) {
		this.airwayDesc = airwayDesc;
	}

	public String getAirwayRemarks() {
		return this.airwayRemarks;
	}

	public void setAirwayRemarks(String airwayRemarks) {
		this.airwayRemarks = airwayRemarks;
	}

	public String getCardiacDesc() {
		return this.cardiacDesc;
	}

	public void setCardiacDesc(String cardiacDesc) {
		this.cardiacDesc = cardiacDesc;
	}

	public String getCardiacRemarks() {
		return this.cardiacRemarks;
	}

	public void setCardiacRemarks(String cardiacRemarks) {
		this.cardiacRemarks = cardiacRemarks;
	}

	public String getLungsDesc() {
		return this.lungsDesc;
	}

	public void setLungsDesc(String lungsDesc) {
		this.lungsDesc = lungsDesc;
	}

	public String getLungsRemarks() {
		return this.lungsRemarks;
	}

	public void setLungsRemarks(String lungsRemarks) {
		this.lungsRemarks = lungsRemarks;
	}

	public String getOtherFindings() {
		return this.otherFindings;
	}

	public void setOtherFindings(String otherFindings) {
		this.otherFindings = otherFindings;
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

	public String getDepartmentResults() {
		return this.departmentResults;
	}

	public void setDepartmentResults(String departmentResults) {
		this.departmentResults = departmentResults;
	}

	public String getTreatmentProcRes() {
		return this.treatmentProcRes;
	}

	public void setTreatmentProcRes(String treatmentProcRes) {
		this.treatmentProcRes = treatmentProcRes;
	}

	public String getPtAdvisedRegBt() {
		return this.ptAdvisedRegBt;
	}

	public void setPtAdvisedRegBt(String ptAdvisedRegBt) {
		this.ptAdvisedRegBt = ptAdvisedRegBt;
	}

	public String getAbtsForExcDon() {
		return this.abtsForExcDon;
	}

	public void setAbtsForExcDon(String abtsForExcDon) {
		this.abtsForExcDon = abtsForExcDon;
	}

	public String getTH() {
		return this.TH;
	}

	public void setTH(String TH) {
		this.TH = TH;
	}

	public String getTC() {
		return this.TC;
	}

	public void setTC(String TC) {
		this.TC = TC;
	}

	public String getUnits() {
		return this.units;
	}

	public void setUnits(String units) {
		this.units = units;
	}

	public String getPreMedication() {
		return this.preMedication;
	}

	public void setPreMedication(String preMedication) {
		this.preMedication = preMedication;
	}

	public String getNpoStatus() {
		return this.npoStatus;
	}

	public void setNpoStatus(String npoStatus) {
		this.npoStatus = npoStatus;
	}

	public String getPreOpOthers() {
		return this.preOpOthers;
	}

	public void setPreOpOthers(String preOpOthers) {
		this.preOpOthers = preOpOthers;
	}

	public String getGeneral() {
		return this.general;
	}

	public void setGeneral(String general) {
		this.general = general;
	}

	public String getSpinal() {
		return this.spinal;
	}

	public void setSpinal(String spinal) {
		this.spinal = spinal;
	}

	public String getRegional() {
		return this.regional;
	}

	public void setRegional(String regional) {
		this.regional = regional;
	}

	public String getEpidural() {
		return this.epidural;
	}

	public void setEpidural(String epidural) {
		this.epidural = epidural;
	}

	public String getPnb() {
		return this.pnb;
	}

	public void setPnb(String pnb) {
		this.pnb = pnb;
	}

	public String getAnesOthers() {
		return this.anesOthers;
	}

	public void setAnesOthers(String anesOthers) {
		this.anesOthers = anesOthers;
	}

	public String getMac() {
		return this.mac;
	}

	public void setMac(String mac) {
		this.mac = mac;
	}

	public String getLocal() {
		return this.local;
	}

	public void setLocal(String local) {
		this.local = local;
	}

	public String getAnesSpecify() {
		return this.anesSpecify;
	}

	public void setAnesSpecify(String anesSpecify) {
		this.anesSpecify = anesSpecify;
	}

	public String getAsaClassI() {
		return this.asaClassI;
	}

	public void setAsaClassI(String asaClassI) {
		this.asaClassI = asaClassI;
	}

	public String getAsaClassIi() {
		return this.asaClassIi;
	}

	public void setAsaClassIi(String asaClassIi) {
		this.asaClassIi = asaClassIi;
	}

	public String getAsaClassIii() {
		return this.asaClassIii;
	}

	public void setAsaClassIii(String asaClassIii) {
		this.asaClassIii = asaClassIii;
	}

	public String getAsaClassIv() {
		return this.asaClassIv;
	}

	public void setAsaClassIv(String asaClassIv) {
		this.asaClassIv = asaClassIv;
	}

	public String getAsaClassV() {
		return this.asaClassV;
	}

	public void setAsaClassV(String asaClassV) {
		this.asaClassV = asaClassV;
	}

	public String getAsaClass6e() {
		return this.asaClass6e;
	}

	public void setAsaClass6e(String asaClass6e) {
		this.asaClass6e = asaClass6e;
	}

	public String getAnaestehsiaPlanDisPt() {
		return this.anaestehsiaPlanDisPt;
	}

	public void setAnaestehsiaPlanDisPt(String anaestehsiaPlanDisPt) {
		this.anaestehsiaPlanDisPt = anaestehsiaPlanDisPt;
	}

	public String getRisksAndBenefitsDis() {
		return this.risksAndBenefitsDis;
	}

	public void setRisksAndBenefitsDis(String risksAndBenefitsDis) {
		this.risksAndBenefitsDis = risksAndBenefitsDis;
	}

	public String getAllQuestionsAns() {
		return this.allQuestionsAns;
	}

	public void setAllQuestionsAns(String allQuestionsAns) {
		this.allQuestionsAns = allQuestionsAns;
	}

	public String getInvasiveMonitExp() {
		return this.invasiveMonitExp;
	}

	public void setInvasiveMonitExp(String invasiveMonitExp) {
		this.invasiveMonitExp = invasiveMonitExp;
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

	public Long getBpDbp() {
		return this.bpDbp;
	}

	public void setBpDbp(Long bpDbp) {
		this.bpDbp = bpDbp;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getSignOff() {
		return this.signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}

	public String getSpineDesc() {
		return this.spineDesc;
	}

	public void setSpineDesc(String spineDesc) {
		this.spineDesc = spineDesc;
	}

	public String getSpineRemarks() {
		return this.spineRemarks;
	}

	public void setSpineRemarks(String spineRemarks) {
		this.spineRemarks = spineRemarks;
	}

	public String getHtn() {
		return this.htn;
	}

	public void setHtn(String htn) {
		this.htn = htn;
	}

	public String getDm() {
		return this.dm;
	}

	public void setDm(String dm) {
		this.dm = dm;
	}

	public String getCad() {
		return this.cad;
	}

	public void setCad(String cad) {
		this.cad = cad;
	}

	public String getAsthma() {
		return this.asthma;
	}

	public void setAsthma(String asthma) {
		this.asthma = asthma;
	}

	public String getEpilepsy() {
		return this.epilepsy;
	}

	public void setEpilepsy(String epilepsy) {
		this.epilepsy = epilepsy;
	}

	public String getCva() {
		return this.cva;
	}

	public void setCva(String cva) {
		this.cva = cva;
	}

	public String getIcterus() {
		return this.icterus;
	}

	public void setIcterus(String icterus) {
		this.icterus = icterus;
	}

	public String getPallor() {
		return this.pallor;
	}

	public void setPallor(String pallor) {
		this.pallor = pallor;
	}

	public String getLymphadenopathy() {
		return this.lymphadenopathy;
	}

	public void setLymphadenopathy(String lymphadenopathy) {
		this.lymphadenopathy = lymphadenopathy;
	}

	public String getEdema() {
		return this.edema;
	}

	public void setEdema(String edema) {
		this.edema = edema;
	}

	public String getSga() {
		return this.sga;
	}

	public void setSga(String sga) {
		this.sga = sga;
	}

	public String getWeightLoss() {
		return this.weightLoss;
	}

	public void setWeightLoss(String weightLoss) {
		this.weightLoss = weightLoss;
	}

	public String getMonths() {
		return this.months;
	}

	public void setMonths(String months) {
		this.months = months;
	}

	public String getEcogStatus() {
		return this.ecogStatus;
	}

	public void setEcogStatus(String ecogStatus) {
		this.ecogStatus = ecogStatus;
	}

	public String getAirway() {
		return this.airway;
	}

	public void setAirway(String airway) {
		this.airway = airway;
	}

	public String getInvestigations() {
		return this.investigations;
	}

	public void setInvestigations(String investigations) {
		this.investigations = investigations;
	}

	public String getProblems() {
		return this.problems;
	}

	public void setProblems(String problems) {
		this.problems = problems;
	}

	public String getAdvice() {
		return this.advice;
	}

	public void setAdvice(String advice) {
		this.advice = advice;
	}

	public String getRisksSpecificPatient() {
		return this.risksSpecificPatient;
	}

	public void setRisksSpecificPatient(String risksSpecificPatient) {
		this.risksSpecificPatient = risksSpecificPatient;
	}

	public String getRisksExplained() {
		return this.risksExplained;
	}

	public void setRisksExplained(String risksExplained) {
		this.risksExplained = risksExplained;
	}

	public String getAnaesthesiaCarePlan() {
		return this.anaesthesiaCarePlan;
	}

	public void setAnaesthesiaCarePlan(String anaesthesiaCarePlan) {
		this.anaesthesiaCarePlan = anaesthesiaCarePlan;
	}

	public String getAnaesthesiaRiskInformationGiven() {
		return this.anaesthesiaRiskInformationGiven;
	}

	public void setAnaesthesiaRiskInformationGiven(
			String anaesthesiaRiskInformationGiven) {
		this.anaesthesiaRiskInformationGiven = anaesthesiaRiskInformationGiven;
	}

	public String getAnaesthesiaRiskLangauge() {
		return this.anaesthesiaRiskLangauge;
	}

	public void setAnaesthesiaRiskLangauge(String anaesthesiaRiskLangauge) {
		this.anaesthesiaRiskLangauge = anaesthesiaRiskLangauge;
	}

	public String getConsentGiven() {
		return this.consentGiven;
	}

	public void setConsentGiven(String consentGiven) {
		this.consentGiven = consentGiven;
	}

	public Date getDate() {
		return this.date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getTime() {
		return this.time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getDoctorname() {
		return this.doctorname;
	}

	public void setDoctorname(String doctorname) {
		this.doctorname = doctorname;
	}

	public String getTelugu() {
		return telugu;
	}

	public void setTelugu(String telugu) {
		this.telugu = telugu;
	}

	public String getEnglish() {
		return english;
	}

	public void setEnglish(String english) {
		this.english = english;
	}

	public String getInr() {
		return this.inr;
	}

	public void setInr(String inr) {
		this.inr = inr;
	}

	public String getPtt() {
		return this.ptt;
	}

	public void setPtt(String ptt) {
		this.ptt = ptt;
	}

	public String getHb() {
		return this.hb;
	}

	public void setHb(String hb) {
		this.hb = hb;
	}

	public String getWbc() {
		return this.wbc;
	}

	public void setWbc(String wbc) {
		this.wbc = wbc;
	}

	public String getPlatelets() {
		return this.platelets;
	}

	public void setPlatelets(String platelets) {
		this.platelets = platelets;
	}

	public String getBloodgroup() {
		return this.bloodgroup;
	}

	public void setBloodgroup(String bloodgroup) {
		this.bloodgroup = bloodgroup;
	}

	public String getCue() {
		return this.cue;
	}

	public void setCue(String cue) {
		this.cue = cue;
	}

	public String getBloodurea() {
		return this.bloodurea;
	}

	public void setBloodurea(String bloodurea) {
		this.bloodurea = bloodurea;
	}

	public String getSerumcreatinine() {
		return this.serumcreatinine;
	}

	public void setSerumcreatinine(String serumcreatinine) {
		this.serumcreatinine = serumcreatinine;
	}

	public String getSerumelectrolytes() {
		return this.serumelectrolytes;
	}

	public void setSerumelectrolytes(String serumelectrolytes) {
		this.serumelectrolytes = serumelectrolytes;
	}

	public String getHbsag() {
		return this.hbsag;
	}

	public void setHbsag(String hbsag) {
		this.hbsag = hbsag;
	}

	public String getHiv() {
		return this.hiv;
	}

	public void setHiv(String hiv) {
		this.hiv = hiv;
	}

	public String getHcv() {
		return this.hcv;
	}

	public void setHcv(String hcv) {
		this.hcv = hcv;
	}

	public String getEcg() {
		return this.ecg;
	}

	public void setEcg(String ecg) {
		this.ecg = ecg;
	}

	public String getEcho() {
		return this.echo;
	}

	public void setEcho(String echo) {
		this.echo = echo;
	}

	public String getLft() {
		return this.lft;
	}

	public void setLft(String lft) {
		this.lft = lft;
	}

	public String getTsh() {
		return this.tsh;
	}

	public void setTsh(String tsh) {
		this.tsh = tsh;
	}

	public String getXraychest() {
		return this.xraychest;
	}

	public void setXraychest(String xraychest) {
		this.xraychest = xraychest;
	}

	public String getOtherspecificinvest() {
		return this.otherspecificinvest;
	}

	public void setOtherspecificinvest(String otherspecificinvest) {
		this.otherspecificinvest = otherspecificinvest;
	}

	public String getVentilate() {
		return this.ventilate;
	}

	public void setVentilate(String ventilate) {
		this.ventilate = ventilate;
	}	
	
}