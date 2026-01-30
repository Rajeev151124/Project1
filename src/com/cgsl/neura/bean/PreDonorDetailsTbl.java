package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;

/**
 * PreDonorDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PreDonorDetailsTbl extends ActionForm {

	// Fields

	private String preDonorId;
	private DonorRegTbl donorRegTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String donorType;
	private String typeOfBloodCollect;
	private String isWellToday1;
	private String isSomethingEat2;
	private String isSleepWell3;
	private String isAnyReasonEffctd4;
	private String unExpWghtLoss5;
	private String swollenGlnds5;
	private String repDiarrhoa5;
	private String contLowFever5;
	private String none5;
	private String tatooing6;
	private String earPiecing6;
	private String dentalExtraction6;
	private String none6;
	private String heart7;
	private String lung7;
	private String kidney7;
	private String cancer7;
	private String typhoid7;
	private String epilepsy7;
	private String diabates7;
	private String tuber7;
	private String faint7;
	private String abBleed7;
	private String sexTrans7;
	private String hepititis7;
	private String allergic7;
	private String juandice7;
	private String malaria7;
	private String antibiotic8;
	private String aspirin8;
	private String alcohol8;
	private String steriods8;
	private String immensedVacinated9;
	private String major10;
	private String minor10;
	private String blood10;
	private String pregnant11;
	private String abortion11;
	private String child11;
	private String menstruation11;
	private String abnormalTests12;
	private String preMedPulse;
	private String preMedHeight;
	private Date preMedAge;
	private String preMedBp;
	private String preMedWeight;
	private String preMedHemoglobin;
	private String donAccptDonate;
	private String reasonForRejection;
	private String therapeutic;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	private Integer plateletCount;
	private String hct;
	private String serumProtein;
	private String temperature;
	private String dogBiteRabis;
	private String chronic7;
	private String polycyt7;
	private String asthma7;
	private String leprocy7;
	private String schizop7;
	private String endocrine7;
	private String g6pd7;
	private String syphilis;
	private Set donationDetailsTbls = new HashSet(0);

	// Property accessors

	public String getPreDonorId() {
		return this.preDonorId;
	}

	public void setPreDonorId(String preDonorId) {
		this.preDonorId = preDonorId;
	}

	public DonorRegTbl getDonorRegTbl() {
		return this.donorRegTbl;
	}

	public void setDonorRegTbl(DonorRegTbl donorRegTbl) {
		this.donorRegTbl = donorRegTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getDonorType() {
		return this.donorType;
	}

	public void setDonorType(String donorType) {
		this.donorType = donorType;
	}

	public String getTypeOfBloodCollect() {
		return this.typeOfBloodCollect;
	}

	public void setTypeOfBloodCollect(String typeOfBloodCollect) {
		this.typeOfBloodCollect = typeOfBloodCollect;
	}

	public String getIsWellToday1() {
		return this.isWellToday1;
	}

	public void setIsWellToday1(String isWellToday1) {
		this.isWellToday1 = isWellToday1;
	}

	public String getIsSomethingEat2() {
		return this.isSomethingEat2;
	}

	public void setIsSomethingEat2(String isSomethingEat2) {
		this.isSomethingEat2 = isSomethingEat2;
	}

	public String getIsSleepWell3() {
		return this.isSleepWell3;
	}

	public void setIsSleepWell3(String isSleepWell3) {
		this.isSleepWell3 = isSleepWell3;
	}

	public String getIsAnyReasonEffctd4() {
		return this.isAnyReasonEffctd4;
	}

	public void setIsAnyReasonEffctd4(String isAnyReasonEffctd4) {
		this.isAnyReasonEffctd4 = isAnyReasonEffctd4;
	}

	public String getUnExpWghtLoss5() {
		return this.unExpWghtLoss5;
	}

	public void setUnExpWghtLoss5(String unExpWghtLoss5) {
		this.unExpWghtLoss5 = unExpWghtLoss5;
	}

	public String getSwollenGlnds5() {
		return this.swollenGlnds5;
	}

	public void setSwollenGlnds5(String swollenGlnds5) {
		this.swollenGlnds5 = swollenGlnds5;
	}

	public String getRepDiarrhoa5() {
		return this.repDiarrhoa5;
	}

	public void setRepDiarrhoa5(String repDiarrhoa5) {
		this.repDiarrhoa5 = repDiarrhoa5;
	}

	public String getContLowFever5() {
		return this.contLowFever5;
	}

	public void setContLowFever5(String contLowFever5) {
		this.contLowFever5 = contLowFever5;
	}

	public String getNone5() {
		return this.none5;
	}

	public void setNone5(String none5) {
		this.none5 = none5;
	}

	public String getTatooing6() {
		return this.tatooing6;
	}

	public void setTatooing6(String tatooing6) {
		this.tatooing6 = tatooing6;
	}

	public String getEarPiecing6() {
		return this.earPiecing6;
	}

	public void setEarPiecing6(String earPiecing6) {
		this.earPiecing6 = earPiecing6;
	}

	public String getDentalExtraction6() {
		return this.dentalExtraction6;
	}

	public void setDentalExtraction6(String dentalExtraction6) {
		this.dentalExtraction6 = dentalExtraction6;
	}

	public String getNone6() {
		return this.none6;
	}

	public void setNone6(String none6) {
		this.none6 = none6;
	}

	public String getHeart7() {
		return this.heart7;
	}

	public void setHeart7(String heart7) {
		this.heart7 = heart7;
	}

	public String getLung7() {
		return this.lung7;
	}

	public void setLung7(String lung7) {
		this.lung7 = lung7;
	}

	public String getKidney7() {
		return this.kidney7;
	}

	public void setKidney7(String kidney7) {
		this.kidney7 = kidney7;
	}

	public String getCancer7() {
		return this.cancer7;
	}

	public void setCancer7(String cancer7) {
		this.cancer7 = cancer7;
	}

	public String getTyphoid7() {
		return this.typhoid7;
	}

	public void setTyphoid7(String typhoid7) {
		this.typhoid7 = typhoid7;
	}

	public String getEpilepsy7() {
		return this.epilepsy7;
	}

	public void setEpilepsy7(String epilepsy7) {
		this.epilepsy7 = epilepsy7;
	}

	public String getDiabates7() {
		return this.diabates7;
	}

	public void setDiabates7(String diabates7) {
		this.diabates7 = diabates7;
	}

	public String getTuber7() {
		return this.tuber7;
	}

	public void setTuber7(String tuber7) {
		this.tuber7 = tuber7;
	}

	public String getFaint7() {
		return this.faint7;
	}

	public void setFaint7(String faint7) {
		this.faint7 = faint7;
	}

	public String getAbBleed7() {
		return this.abBleed7;
	}

	public void setAbBleed7(String abBleed7) {
		this.abBleed7 = abBleed7;
	}

	public String getSexTrans7() {
		return this.sexTrans7;
	}

	public void setSexTrans7(String sexTrans7) {
		this.sexTrans7 = sexTrans7;
	}

	public String getHepititis7() {
		return this.hepititis7;
	}

	public void setHepititis7(String hepititis7) {
		this.hepititis7 = hepititis7;
	}

	public String getAllergic7() {
		return this.allergic7;
	}

	public void setAllergic7(String allergic7) {
		this.allergic7 = allergic7;
	}

	public String getJuandice7() {
		return this.juandice7;
	}

	public void setJuandice7(String juandice7) {
		this.juandice7 = juandice7;
	}

	public String getMalaria7() {
		return this.malaria7;
	}

	public void setMalaria7(String malaria7) {
		this.malaria7 = malaria7;
	}

	public String getAntibiotic8() {
		return this.antibiotic8;
	}

	public void setAntibiotic8(String antibiotic8) {
		this.antibiotic8 = antibiotic8;
	}

	public String getAspirin8() {
		return this.aspirin8;
	}

	public void setAspirin8(String aspirin8) {
		this.aspirin8 = aspirin8;
	}

	public String getAlcohol8() {
		return this.alcohol8;
	}

	public void setAlcohol8(String alcohol8) {
		this.alcohol8 = alcohol8;
	}

	public String getSteriods8() {
		return this.steriods8;
	}

	public void setSteriods8(String steriods8) {
		this.steriods8 = steriods8;
	}

	public String getImmensedVacinated9() {
		return this.immensedVacinated9;
	}

	public void setImmensedVacinated9(String immensedVacinated9) {
		this.immensedVacinated9 = immensedVacinated9;
	}

	public String getMajor10() {
		return this.major10;
	}

	public void setMajor10(String major10) {
		this.major10 = major10;
	}

	public String getMinor10() {
		return this.minor10;
	}

	public void setMinor10(String minor10) {
		this.minor10 = minor10;
	}

	public String getBlood10() {
		return this.blood10;
	}

	public void setBlood10(String blood10) {
		this.blood10 = blood10;
	}

	public String getPregnant11() {
		return this.pregnant11;
	}

	public void setPregnant11(String pregnant11) {
		this.pregnant11 = pregnant11;
	}

	public String getAbortion11() {
		return this.abortion11;
	}

	public void setAbortion11(String abortion11) {
		this.abortion11 = abortion11;
	}

	public String getChild11() {
		return this.child11;
	}

	public void setChild11(String child11) {
		this.child11 = child11;
	}

	public String getMenstruation11() {
		return this.menstruation11;
	}

	public void setMenstruation11(String menstruation11) {
		this.menstruation11 = menstruation11;
	}

	public String getAbnormalTests12() {
		return this.abnormalTests12;
	}

	public void setAbnormalTests12(String abnormalTests12) {
		this.abnormalTests12 = abnormalTests12;
	}

	public String getPreMedPulse() {
		return this.preMedPulse;
	}

	public void setPreMedPulse(String preMedPulse) {
		this.preMedPulse = preMedPulse;
	}

	public String getPreMedHeight() {
		return this.preMedHeight;
	}

	public void setPreMedHeight(String preMedHeight) {
		this.preMedHeight = preMedHeight;
	}

	public Date getPreMedAge() {
		return this.preMedAge;
	}

	public void setPreMedAge(Date preMedAge) {
		this.preMedAge = preMedAge;
	}

	public String getPreMedBp() {
		return this.preMedBp;
	}

	public void setPreMedBp(String preMedBp) {
		this.preMedBp = preMedBp;
	}

	public String getPreMedWeight() {
		return this.preMedWeight;
	}

	public void setPreMedWeight(String preMedWeight) {
		this.preMedWeight = preMedWeight;
	}

	public String getPreMedHemoglobin() {
		return this.preMedHemoglobin;
	}

	public void setPreMedHemoglobin(String preMedHemoglobin) {
		this.preMedHemoglobin = preMedHemoglobin;
	}

	public String getDonAccptDonate() {
		return this.donAccptDonate;
	}

	public void setDonAccptDonate(String donAccptDonate) {
		this.donAccptDonate = donAccptDonate;
	}

	public String getReasonForRejection() {
		return this.reasonForRejection;
	}

	public void setReasonForRejection(String reasonForRejection) {
		this.reasonForRejection = reasonForRejection;
	}

	
	public String getTherapeutic() {
		return this.therapeutic;
	}

	public void setTherapeutic(String therapeutic) {
		this.therapeutic = therapeutic;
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

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public Integer getPlateletCount() {
		return plateletCount;
	}

	public void setPlateletCount(Integer plateletCount) {
		this.plateletCount = plateletCount;
	}

	public String getHct() {
		return this.hct;
	}

	public void setHct(String hct) {
		this.hct = hct;
	}

	public String getSerumProtein() {
		return this.serumProtein;
	}

	public void setSerumProtein(String serumProtein) {
		this.serumProtein = serumProtein;
	}

	public String getTemperature() {
		return this.temperature;
	}

	public void setTemperature(String temperature) {
		this.temperature = temperature;
	}

	public Set getDonationDetailsTbls() {
		return this.donationDetailsTbls;
	}

	public void setDonationDetailsTbls(Set donationDetailsTbls) {
		this.donationDetailsTbls = donationDetailsTbls;
	}
	
	public String getDogBiteRabis() {
		return this.dogBiteRabis;
	}

	public void setDogBiteRabis(String dogBiteRabis) {
		this.dogBiteRabis = dogBiteRabis;
	}

	public String getChronic7() {
		return chronic7;
	}

	public void setChronic7(String chronic7) {
		this.chronic7 = chronic7;
	}

	public String getPolycyt7() {
		return polycyt7;
	}

	public void setPolycyt7(String polycyt7) {
		this.polycyt7 = polycyt7;
	}

	public String getAsthma7() {
		return asthma7;
	}

	public void setAsthma7(String asthma7) {
		this.asthma7 = asthma7;
	}

	public String getLeprocy7() {
		return leprocy7;
	}

	public void setLeprocy7(String leprocy7) {
		this.leprocy7 = leprocy7;
	}

	public String getSchizop7() {
		return schizop7;
	}

	public void setSchizop7(String schizop7) {
		this.schizop7 = schizop7;
	}

	public String getEndocrine7() {
		return endocrine7;
	}

	public void setEndocrine7(String endocrine7) {
		this.endocrine7 = endocrine7;
	}

	public String getG6pd7() {
		return g6pd7;
	}

	public void setG6pd7(String g6pd7) {
		this.g6pd7 = g6pd7;
	}

	public String getSyphilis() {
		return syphilis;
	}

	public void setSyphilis(String syphilis) {
		this.syphilis = syphilis;
	}

}