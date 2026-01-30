package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * EpisodeDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class EmpMedRecordNoteTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer empMedRecNoteId;
	private String PresentHistMultiData;
	private String PastHisOfIll;
	private String presHabitsDiet;
	private String AlcoOrIntoxiHabit;
	private String FamilyHisOfIll;
	private String finalDiagnosis;
	private String familyHistory;
	private String pastSurHistory;
	private String PastMedHistory;
	private String socialHistory;
	private String waist;
	private String weight;
	private String chestCircumf;
	private String bloodPres;
	private String heightCms;
	private String pulse;
	private String resp;
	private String eyes;
	private String ears;
	private String nose;
	private String throat;
	private String skin;
	private String hair;
	private String lymphNotes;
	private String cardiovas;
	private String respiratory;
	private String abdominal;
	private String musculoSkeletal;
	private String nervousSystem;
	private String cheifCompMultiData;
	private Integer signOff;
	private String generatedBy;
	private Date generatedDate;
	private String socialHistDesc;
	private String multiDiseases;
	private String multiDiseasesText;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterCheifComplaintsTbl masterCheifComplaintsTbl;
	private MasterLocationTbl masterLocationTbl;
	
	//drivers Note
	 private String NOTETYPECODE; 
	 private String EXPIRATION;
	 private String SPO2;
	 private String ABDGIRTH;
	 private String PALLOR;
	 private String ICTERUS;
	 private String CYANOSIS;
	 private String CLUBBING;
	 private String LYMPHADENOPATHY;
	 private String EDEMA;
	 private String HISEPI;
	 private String HISDMHTNCHD;
	 private String HISACCID;
	 private String HISMAJILL;
	 private String HISVISCOM;
	 private String HISHEARCOM;
	 private String OTHERCOMP;
	 private String NEARVISRT;
	 private String NEARVISLT;
	 private String DISVISRT;
	 private String DISVISLT;
	 private String COLVISRT;
	 private String COLVISLT;
	 private String HEARTESTTUN;
	 private String ANYMIDEARDES;
	 private String AUDIOMETRY;
	 private String HEARTSOUNDS;
	 private String MURMOURS;
	 private String BREATHSOUNDS;
	 private String OTHSOUNDS;
	 private String GASSYSTEM;
	 private String CNC;
	 private String LIMBS;
	 private String ANYDEFORM;
	 
	 //Height Workes Variables
	 private String Reflexes;
	 private String hisFearHeight;
	 //for note
	 private String  maritalStatus;
	 private String  menHIsOth;
	 private String   menHisCom;
	 private String   menHisCon;
	 private String   menHisLmp;
	 private String   menHisMen;
	 private String   menHisMenStr;
	 private String   menHisMenOpa;
	 private String   menHisVag;
	 private String   obsHis;
	 private String   bmi;
	 private String   empHealthStatus;
	 private String   empHealthStatusRem;
	 private String   disHasRela;
	 private String   disHasRelaRem;
	 private String   empSuffFrom;
	 private String   empReqFoll;
	 private String   othRemarksDrNote;
	 private String   treaAdvise;
	 //Note4
	 private String alcoConsu;
	 private String smokeTobaco;
	 private String hisTub;
	 private String hisStoke;
	 private String hisSurgery;
	 private String hisAlleDrug;
	 private String remarks;
	 
	 private String nameAndAddress;
	 private String sensory;
	 private String motor;
	 private String breatAlcTest;
	 private String hydrocele;
	 private String hernia;
	 //note 5
	 private String nails;
	 private String glands;
	 private String teeth;
	 private String typhoid;
	 private String hepatitisA;
	 private Date vaccinatedDate;
	 private String doseDetails;
	 private String deWarmStatus;
	 private String vaccinationStatus;
	 private String genPhsicExam;
	 private EmpDetailsTbl empDetailSignOffBy;
	 
	 //Driver Note (2) Changes
	 private String typeOfVechical;
	 private String contractorsName;
	 private String driLicNo;
	 private String natureOfWork;
	 private String workDuration;
	 private String addressOfDriver;
	 private String historyOfStroke;
	 private String  cns1;
	 private String  cns2;
	 
	 
	 public String getCns1() {
		return cns1;
	}
	public void setCns1(String cns1) {
		this.cns1 = cns1;
	}
	public String getCns2() {
		return cns2;
	}
	public void setCns2(String cns2) {
		this.cns2 = cns2;
	}
	
	public String getHistoryOfStroke() {
		return historyOfStroke;
	}
	public void setHistoryOfStroke(String historyOfStroke) {
		this.historyOfStroke = historyOfStroke;
	}
	public String getTypeOfVechical() {
		return typeOfVechical;
	}
	public void setTypeOfVechical(String typeOfVechical) {
		this.typeOfVechical = typeOfVechical;
	}
	public String getContractorsName() {
		return contractorsName;
	}
	public void setContractorsName(String contractorsName) {
		this.contractorsName = contractorsName;
	}
	public String getDriLicNo() {
		return driLicNo;
	}
	public void setDriLicNo(String driLicNo) {
		this.driLicNo = driLicNo;
	}
	public String getNatureOfWork() {
		return natureOfWork;
	}
	public void setNatureOfWork(String natureOfWork) {
		this.natureOfWork = natureOfWork;
	}
	public String getWorkDuration() {
		return workDuration;
	}
	public void setWorkDuration(String workDuration) {
		this.workDuration = workDuration;
	}
	public String getAddressOfDriver() {
		return addressOfDriver;
	}
	public void setAddressOfDriver(String addressOfDriver) {
		this.addressOfDriver = addressOfDriver;
	}
	public EmpDetailsTbl getEmpDetailSignOffBy() {
		return empDetailSignOffBy;
	}
	public void setEmpDetailSignOffBy(EmpDetailsTbl empDetailSignOffBy) {
		this.empDetailSignOffBy = empDetailSignOffBy;
	}
	public String getGenPhsicExam() {
		return genPhsicExam;
	}
	public void setGenPhsicExam(String genPhsicExam) {
		this.genPhsicExam = genPhsicExam;
	}
	public String getVaccinationStatus() {
		return vaccinationStatus;
	}
	public void setVaccinationStatus(String vaccinationStatus) {
		this.vaccinationStatus = vaccinationStatus;
	}
	public String getNails() {
		return nails;
	}
	public void setNails(String nails) {
		this.nails = nails;
	}
	public String getGlands() {
		return glands;
	}
	public void setGlands(String glands) {
		this.glands = glands;
	}
	public String getTeeth() {
		return teeth;
	}
	public void setTeeth(String teeth) {
		this.teeth = teeth;
	}
	public String getTyphoid() {
		return typhoid;
	}
	public void setTyphoid(String typhoid) {
		this.typhoid = typhoid;
	}
	public String getHepatitisA() {
		return hepatitisA;
	}
	public void setHepatitisA(String hepatitisA) {
		this.hepatitisA = hepatitisA;
	}
	public Date getVaccinatedDate() {
		return vaccinatedDate;
	}
	public void setVaccinatedDate(Date vaccinatedDate) {
		this.vaccinatedDate = vaccinatedDate;
	}
	public String getDoseDetails() {
		return doseDetails;
	}
	public void setDoseDetails(String doseDetails) {
		this.doseDetails = doseDetails;
	}
	public String getDeWarmStatus() {
		return deWarmStatus;
	}
	public void setDeWarmStatus(String deWarmStatus) {
		this.deWarmStatus = deWarmStatus;
	}
	public String getHydrocele() {
		return hydrocele;
	}
	public void setHydrocele(String hydrocele) {
		this.hydrocele = hydrocele;
	}
	public String getHernia() {
		return hernia;
	}
	public void setHernia(String hernia) {
		this.hernia = hernia;
	}
	 public String getBreatAlcTest() {
		return breatAlcTest;
	}
	public void setBreatAlcTest(String breatAlcTest) {
		this.breatAlcTest = breatAlcTest;
	}
	public String getSensory() {
		return sensory;
	}
	public void setSensory(String sensory) {
		this.sensory = sensory;
	}
	public String getMotor() {
		return motor;
	}
	public void setMotor(String motor) {
		this.motor = motor;
	}
	public String getAlcoConsu() {
		return alcoConsu;
	}
	public void setAlcoConsu(String alcoConsu) {
		this.alcoConsu = alcoConsu;
	}
	public String getSmokeTobaco() {
		return smokeTobaco;
	}
	public void setSmokeTobaco(String smokeTobaco) {
		this.smokeTobaco = smokeTobaco;
	}
	public String getHisTub() {
		return hisTub;
	}
	public void setHisTub(String hisTub) {
		this.hisTub = hisTub;
	}
	public String getHisStoke() {
		return hisStoke;
	}
	public void setHisStoke(String hisStoke) {
		this.hisStoke = hisStoke;
	}
	public String getHisSurgery() {
		return hisSurgery;
	}
	public void setHisSurgery(String hisSurgery) {
		this.hisSurgery = hisSurgery;
	}
	public String getHisAlleDrug() {
		return hisAlleDrug;
	}
	public void setHisAlleDrug(String hisAlleDrug) {
		this.hisAlleDrug = hisAlleDrug;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getNameAndAddress() {
		return nameAndAddress;
	}
	public void setNameAndAddress(String nameAndAddress) {
		this.nameAndAddress = nameAndAddress;
	}
	public String getMaritalStatus() {
		return maritalStatus;
	}
	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}
	public String getMenHIsOth() {
		return menHIsOth;
	}
	public void setMenHIsOth(String menHIsOth) {
		this.menHIsOth = menHIsOth;
	}
	public String getMenHisCom() {
		return menHisCom;
	}
	public void setMenHisCom(String menHisCom) {
		this.menHisCom = menHisCom;
	}
	public String getMenHisCon() {
		return menHisCon;
	}
	public void setMenHisCon(String menHisCon) {
		this.menHisCon = menHisCon;
	}
	public String getMenHisLmp() {
		return menHisLmp;
	}
	public void setMenHisLmp(String menHisLmp) {
		this.menHisLmp = menHisLmp;
	}
	public String getMenHisMen() {
		return menHisMen;
	}
	public void setMenHisMen(String menHisMen) {
		this.menHisMen = menHisMen;
	}
	public String getMenHisMenStr() {
		return menHisMenStr;
	}
	public void setMenHisMenStr(String menHisMenStr) {
		this.menHisMenStr = menHisMenStr;
	}
	public String getMenHisMenOpa() {
		return menHisMenOpa;
	}
	public void setMenHisMenOpa(String menHisMenOpa) {
		this.menHisMenOpa = menHisMenOpa;
	}
	public String getMenHisVag() {
		return menHisVag;
	}
	public void setMenHisVag(String menHisVag) {
		this.menHisVag = menHisVag;
	}
	public String getObsHis() {
		return obsHis;
	}
	public void setObsHis(String obsHis) {
		this.obsHis = obsHis;
	}
	public String getBmi() {
		return bmi;
	}
	public void setBmi(String bmi) {
		this.bmi = bmi;
	}
	public String getEmpHealthStatus() {
		return empHealthStatus;
	}
	public void setEmpHealthStatus(String empHealthStatus) {
		this.empHealthStatus = empHealthStatus;
	}
	public String getEmpHealthStatusRem() {
		return empHealthStatusRem;
	}
	public void setEmpHealthStatusRem(String empHealthStatusRem) {
		this.empHealthStatusRem = empHealthStatusRem;
	}
	public String getDisHasRela() {
		return disHasRela;
	}
	public void setDisHasRela(String disHasRela) {
		this.disHasRela = disHasRela;
	}
	public String getDisHasRelaRem() {
		return disHasRelaRem;
	}
	public void setDisHasRelaRem(String disHasRelaRem) {
		this.disHasRelaRem = disHasRelaRem;
	}
	public String getEmpSuffFrom() {
		return empSuffFrom;
	}
	public void setEmpSuffFrom(String empSuffFrom) {
		this.empSuffFrom = empSuffFrom;
	}
	public String getEmpReqFoll() {
		return empReqFoll;
	}
	public void setEmpReqFoll(String empReqFoll) {
		this.empReqFoll = empReqFoll;
	}
	public String getOthRemarksDrNote() {
		return othRemarksDrNote;
	}
	public void setOthRemarksDrNote(String othRemarksDrNote) {
		this.othRemarksDrNote = othRemarksDrNote;
	}
	public String getTreaAdvise() {
		return treaAdvise;
	}
	public void setTreaAdvise(String treaAdvise) {
		this.treaAdvise = treaAdvise;
	}
	public String getHisFearHeight() {
		return hisFearHeight;
	}
	public void setHisFearHeight(String hisFearHeight) {
		this.hisFearHeight = hisFearHeight;
	}
	public String getHisVertigo() {
		return hisVertigo;
	}
	public void setHisVertigo(String hisVertigo) {
		this.hisVertigo = hisVertigo;
	}
	private String hisVertigo;
	 public String getReflexes() {
		return Reflexes;
	}
	public void setReflexes(String reflexes) {
		Reflexes = reflexes;
	}
	public String getNystagmus() {
		return Nystagmus;
	}
	public void setNystagmus(String nystagmus) {
		Nystagmus = nystagmus;
	}
	public String getRomberg() {
		return Romberg;
	}
	public void setRomberg(String romberg) {
		Romberg = romberg;
	}
	public String getFingertest() {
		return Fingertest;
	}
	public void setFingertest(String fingertest) {
		Fingertest = fingertest;
	}
	public String getSpine() {
		return Spine;
	}
	public void setSpine(String spine) {
		Spine = spine;
	}
	public String getRtu() {
		return rtu;
	}
	public void setRtu(String rtu) {
		this.rtu = rtu;
	}
	public String getLtr() {
		return ltr;
	}
	public void setLtr(String ltr) {
		this.ltr = ltr;
	}
	public String getRtv() {
		return rtv;
	}
	public void setRtv(String rtv) {
		this.rtv = rtv;
	}
	public String getLtv() {
		return ltv;
	}
	public void setLtv(String ltv) {
		this.ltv = ltv;
	}
	private String Nystagmus;
	 private String Romberg;
	 private String Fingertest;
	 private String Spine;
	 private String rtu;
	 private String ltr;
	 private String rtv;
	 private String ltv;
	 
	 public String getNOTETYPECODE() {
		return NOTETYPECODE;
	}
	public void setNOTETYPECODE(String nOTETYPECODE) {
		NOTETYPECODE = nOTETYPECODE;
	}
	public String getEXPIRATION() {
		return EXPIRATION;
	}
	public void setEXPIRATION(String eXPIRATION) {
		EXPIRATION = eXPIRATION;
	}
	public String getSPO2() {
		return SPO2;
	}
	public void setSPO2(String sPO2) {
		SPO2 = sPO2;
	}
	public String getABDGIRTH() {
		return ABDGIRTH;
	}
	public void setABDGIRTH(String aBDGIRTH) {
		ABDGIRTH = aBDGIRTH;
	}
	public String getPALLOR() {
		return PALLOR;
	}
	public void setPALLOR(String pALLOR) {
		PALLOR = pALLOR;
	}
	public String getICTERUS() {
		return ICTERUS;
	}
	public void setICTERUS(String iCTERUS) {
		ICTERUS = iCTERUS;
	}
	public String getCYANOSIS() {
		return CYANOSIS;
	}
	public void setCYANOSIS(String cYANOSIS) {
		CYANOSIS = cYANOSIS;
	}
	public String getCLUBBING() {
		return CLUBBING;
	}
	public void setCLUBBING(String cLUBBING) {
		CLUBBING = cLUBBING;
	}
	public String getLYMPHADENOPATHY() {
		return LYMPHADENOPATHY;
	}
	public void setLYMPHADENOPATHY(String lYMPHADENOPATHY) {
		LYMPHADENOPATHY = lYMPHADENOPATHY;
	}
	public String getEDEMA() {
		return EDEMA;
	}
	public void setEDEMA(String eDEMA) {
		EDEMA = eDEMA;
	}
	public String getHISEPI() {
		return HISEPI;
	}
	public void setHISEPI(String hISEPI) {
		HISEPI = hISEPI;
	}
	public String getHISDMHTNCHD() {
		return HISDMHTNCHD;
	}
	public void setHISDMHTNCHD(String hISDMHTNCHD) {
		HISDMHTNCHD = hISDMHTNCHD;
	}
	public String getHISACCID() {
		return HISACCID;
	}
	public void setHISACCID(String hISACCID) {
		HISACCID = hISACCID;
	}
	public String getHISMAJILL() {
		return HISMAJILL;
	}
	public void setHISMAJILL(String hISMAJILL) {
		HISMAJILL = hISMAJILL;
	}
	public String getHISVISCOM() {
		return HISVISCOM;
	}
	public void setHISVISCOM(String hISVISCOM) {
		HISVISCOM = hISVISCOM;
	}
	public String getHISHEARCOM() {
		return HISHEARCOM;
	}
	public void setHISHEARCOM(String hISHEARCOM) {
		HISHEARCOM = hISHEARCOM;
	}
	public String getOTHERCOMP() {
		return OTHERCOMP;
	}
	public void setOTHERCOMP(String oTHERCOMP) {
		OTHERCOMP = oTHERCOMP;
	}
	public String getNEARVISRT() {
		return NEARVISRT;
	}
	public void setNEARVISRT(String nEARVISRT) {
		NEARVISRT = nEARVISRT;
	}
	public String getNEARVISLT() {
		return NEARVISLT;
	}
	public void setNEARVISLT(String nEARVISLT) {
		NEARVISLT = nEARVISLT;
	}
	public String getDISVISRT() {
		return DISVISRT;
	}
	public void setDISVISRT(String dISVISRT) {
		DISVISRT = dISVISRT;
	}
	public String getDISVISLT() {
		return DISVISLT;
	}
	public void setDISVISLT(String dISVISLT) {
		DISVISLT = dISVISLT;
	}
	public String getCOLVISRT() {
		return COLVISRT;
	}
	public void setCOLVISRT(String cOLVISRT) {
		COLVISRT = cOLVISRT;
	}
	public String getCOLVISLT() {
		return COLVISLT;
	}
	public void setCOLVISLT(String cOLVISLT) {
		COLVISLT = cOLVISLT;
	}
	public String getHEARTESTTUN() {
		return HEARTESTTUN;
	}
	public void setHEARTESTTUN(String hEARTESTTUN) {
		HEARTESTTUN = hEARTESTTUN;
	}
	public String getANYMIDEARDES() {
		return ANYMIDEARDES;
	}
	public void setANYMIDEARDES(String aNYMIDEARDES) {
		ANYMIDEARDES = aNYMIDEARDES;
	}
	public String getAUDIOMETRY() {
		return AUDIOMETRY;
	}
	public void setAUDIOMETRY(String aUDIOMETRY) {
		AUDIOMETRY = aUDIOMETRY;
	}
	public String getHEARTSOUNDS() {
		return HEARTSOUNDS;
	}
	public void setHEARTSOUNDS(String hEARTSOUNDS) {
		HEARTSOUNDS = hEARTSOUNDS;
	}
	public String getMURMOURS() {
		return MURMOURS;
	}
	public void setMURMOURS(String mURMOURS) {
		MURMOURS = mURMOURS;
	}
	public String getBREATHSOUNDS() {
		return BREATHSOUNDS;
	}
	public void setBREATHSOUNDS(String bREATHSOUNDS) {
		BREATHSOUNDS = bREATHSOUNDS;
	}
	public String getOTHSOUNDS() {
		return OTHSOUNDS;
	}
	public void setOTHSOUNDS(String oTHSOUNDS) {
		OTHSOUNDS = oTHSOUNDS;
	}
	public String getGASSYSTEM() {
		return GASSYSTEM;
	}
	public void setGASSYSTEM(String gASSYSTEM) {
		GASSYSTEM = gASSYSTEM;
	}
	public String getCNC() {
		return CNC;
	}
	public void setCNC(String cNC) {
		CNC = cNC;
	}
	public String getLIMBS() {
		return LIMBS;
	}
	public void setLIMBS(String lIMBS) {
		LIMBS = lIMBS;
	}
	public String getANYDEFORM() {
		return ANYDEFORM;
	}
	public void setANYDEFORM(String aNYDEFORM) {
		ANYDEFORM = aNYDEFORM;
	}
	public String getGENTISYSTEM() {
		return GENTISYSTEM;
	}
	public void setGENTISYSTEM(String gENTISYSTEM) {
		GENTISYSTEM = gENTISYSTEM;
	}
	public String getOTHERS() {
		return OTHERS;
	}
	public void setOTHERS(String oTHERS) {
		OTHERS = oTHERS;
	}
	private String GENTISYSTEM;
	 private String OTHERS;
	
	public String getSocialHistDesc() {
		return socialHistDesc;
	}
	public void setSocialHistDesc(String socialHistDesc) {
		this.socialHistDesc = socialHistDesc;
	}
	public Integer getEmpMedRecNoteId() {
		return empMedRecNoteId;
	}
	public void setEmpMedRecNoteId(Integer empMedRecNoteId) {
		this.empMedRecNoteId = empMedRecNoteId;
	}
	public Integer getSignOff() {
		return signOff;
	}
	public void setSignOff(Integer signOff) {
		this.signOff = signOff;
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
	public MasterCheifComplaintsTbl getMasterCheifComplaintsTbl() {
		return masterCheifComplaintsTbl;
	}
	public void setMasterCheifComplaintsTbl(
			MasterCheifComplaintsTbl masterCheifComplaintsTbl) {
		this.masterCheifComplaintsTbl = masterCheifComplaintsTbl;
	}
	public String getCheifCompMultiData() {
		return cheifCompMultiData;
	}
	public void setCheifCompMultiData(String cheifCompMultiData) {
		this.cheifCompMultiData = cheifCompMultiData;
	}
	public String getPresentHistMultiData() {
		return PresentHistMultiData;
	}
	public void setPresentHistMultiData(String presentHistMultiData) {
		PresentHistMultiData = presentHistMultiData;
	}
	public String getPastHisOfIll() {
		return PastHisOfIll;
	}
	public void setPastHisOfIll(String pastHisOfIll) {
		PastHisOfIll = pastHisOfIll;
	}
	public String getPresHabitsDiet() {
		return presHabitsDiet;
	}
	public void setPresHabitsDiet(String presHabitsDiet) {
		this.presHabitsDiet = presHabitsDiet;
	}
	public String getAlcoOrIntoxiHabit() {
		return AlcoOrIntoxiHabit;
	}
	public void setAlcoOrIntoxiHabit(String alcoOrIntoxiHabit) {
		AlcoOrIntoxiHabit = alcoOrIntoxiHabit;
	}
	public String getFamilyHisOfIll() {
		return FamilyHisOfIll;
	}
	public void setFamilyHisOfIll(String familyHisOfIll) {
		FamilyHisOfIll = familyHisOfIll;
	}
	public String getFinalDiagnosis() {
		return finalDiagnosis;
	}
	public void setFinalDiagnosis(String finalDiagnosis) {
		this.finalDiagnosis = finalDiagnosis;
	}
	public String getFamilyHistory() {
		return familyHistory;
	}
	public void setFamilyHistory(String familyHistory) {
		this.familyHistory = familyHistory;
	}
	public String getPastSurHistory() {
		return pastSurHistory;
	}
	public void setPastSurHistory(String pastSurHistory) {
		this.pastSurHistory = pastSurHistory;
	}
	public String getPastMedHistory() {
		return PastMedHistory;
	}
	public void setPastMedHistory(String pastMedHistory) {
		PastMedHistory = pastMedHistory;
	}
	public String getSocialHistory() {
		return socialHistory;
	}
	public void setSocialHistory(String socialHistory) {
		this.socialHistory = socialHistory;
	}
	public String getWaist() {
		return waist;
	}
	public void setWaist(String waist) {
		this.waist = waist;
	}
	public String getWeight() {
		return weight;
	}
	public void setWeight(String weight) {
		this.weight = weight;
	}
	public String getChestCircumf() {
		return chestCircumf;
	}
	public void setChestCircumf(String chestCircumf) {
		this.chestCircumf = chestCircumf;
	}
	public String getBloodPres() {
		return bloodPres;
	}
	public void setBloodPres(String bloodPres) {
		this.bloodPres = bloodPres;
	}
	public String getHeightCms() {
		return heightCms;
	}
	public void setHeightCms(String heightCms) {
		this.heightCms = heightCms;
	}
	public String getPulse() {
		return pulse;
	}
	public void setPulse(String pulse) {
		this.pulse = pulse;
	}
	public String getResp() {
		return resp;
	}
	public void setResp(String resp) {
		this.resp = resp;
	}
	public String getEyes() {
		return eyes;
	}
	public void setEyes(String eyes) {
		this.eyes = eyes;
	}
	public String getEars() {
		return ears;
	}
	public void setEars(String ears) {
		this.ears = ears;
	}
	public String getNose() {
		return nose;
	}
	public void setNose(String nose) {
		this.nose = nose;
	}
	public String getThroat() {
		return throat;
	}
	public void setThroat(String throat) {
		this.throat = throat;
	}
	public String getSkin() {
		return skin;
	}
	public void setSkin(String skin) {
		this.skin = skin;
	}
	public String getHair() {
		return hair;
	}
	public void setHair(String hair) {
		this.hair = hair;
	}
	public String getLymphNotes() {
		return lymphNotes;
	}
	public void setLymphNotes(String lymphNotes) {
		this.lymphNotes = lymphNotes;
	}
	public String getCardiovas() {
		return cardiovas;
	}
	public void setCardiovas(String cardiovas) {
		this.cardiovas = cardiovas;
	}
	public String getRespiratory() {
		return respiratory;
	}
	public void setRespiratory(String respiratory) {
		this.respiratory = respiratory;
	}
	public String getAbdominal() {
		return abdominal;
	}
	public void setAbdominal(String abdominal) {
		this.abdominal = abdominal;
	}
	public String getMusculoSkeletal() {
		return musculoSkeletal;
	}
	public void setMusculoSkeletal(String musculoSkeletal) {
		this.musculoSkeletal = musculoSkeletal;
	}
	public String getNervousSystem() {
		return nervousSystem;
	}
	public void setNervousSystem(String nervousSystem) {
		this.nervousSystem = nervousSystem;
	}
	public String getMultiDiseases() {
		return multiDiseases;
	}
	public void setMultiDiseases(String multiDiseases) {
		this.multiDiseases = multiDiseases;
	}
	public String getMultiDiseasesText() {
		return multiDiseasesText;
	}
	public void setMultiDiseasesText(String multiDiseasesText) {
		this.multiDiseasesText = multiDiseasesText;
	}

}