package com.cgsl.neura.bean;


import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class AmbulanceConditionTbl extends ActionForm implements java.io.Serializable {
	private Integer ambulanceId;
	private Date ambulanceDate;
	private String  ConditionOfBreak;
	private String  ConditionOfEmergency;
	private String  ConditionOfBattery;
	private String  ConditionOfHeadLights;
	private String  ConditionOfAirpressure;
	private String  ConditionOfSpareTyre;
	private String  ConditionOfWipers;
	private String  DieselInTankFull;
	private String  EngineOilLevel;
	private String  WaterCoolantLevel;
	private String  AC;
	private String  Remarks;
	private String  AmbulanceDriver;
	private String  MedicalOfficer;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date updatedDate;
	
	//Gopi
	
	public String getActFlagOne() {
		return actFlagOne;
	}
	public void setActFlagOne(String actFlagOne) {
		this.actFlagOne = actFlagOne;
	}
	public String getActFlagTwo() {
		return actFlagTwo;
	}
	public void setActFlagTwo(String actFlagTwo) {
		this.actFlagTwo = actFlagTwo;
	}
	public String getActFlagSix() {
		return actFlagSix;
	}
	public void setActFlagSix(String actFlagSix) {
		this.actFlagSix = actFlagSix;
	}
	public String getActFlagSev() {
		return actFlagSev;
	}
	public void setActFlagSev(String actFlagSev) {
		this.actFlagSev = actFlagSev;
	}
	public String getActFlagTen() {
		return actFlagTen;
	}
	public void setActFlagTen(String actFlagTen) {
		this.actFlagTen = actFlagTen;
	}
	public String getActFlagTwe() {
		return actFlagTwe;
	}
	public void setActFlagTwe(String actFlagTwe) {
		this.actFlagTwe = actFlagTwe;
	}
	private String actFlagOne;
	private String actFlagTwo;
	private String actFlagThre;
	private String actFlagFour;
	private String actFlagFive;
	private String actFlagSix;
	private String actFlagSev;
	private String actFlagEigh;
	private String actFlagNine;
	private String actFlagTen;
	private String actFlagElev;
	// For mwa
	private String mwaFlagA;
	private String mwaFlagB;
	private String mwaFlagC;
	private String mwaFlagD;
	private String mwaFlagE;
	private String mwaFlagF;
	private String mwaFlagG;
	private String mwaFlagH;
	private String mwaFlagI;
	private String mwaFlagJ;
	private String mwaFlagK;
	private String mwaFlagL;
	private String mwaFlagM;
	private String mwaFlagN;
	private String mwaFlagO;
	private String noteType;
	private Date mwaDate;
	private String mOffier;
	
	//Gopi
	private String oxyCyl;
	private String ambuBa;
	private String sucApp;
	private String dreMat;
	private String WatBla;
	private String strTwo;
	private String craBan;
	private String spiBoa;
	private String torchL;
	private String drinkW;
	private String blaPil;
	private String steBas;
	private String firstA;
	private String bpAppa;
	private String injHyd;
	private String InjAvi;
	private String InjAdr;
	private String InjAtr;
	private String InjDex;
	private String InjEme;
	private String InjDia;
	private String InjFor;
	private String ivFlui;
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	private String ivCann;
	private Integer locationId;
	
	
	public String getOxyCyl() {
		return oxyCyl;
	}
	public void setOxyCyl(String oxyCyl) {
		this.oxyCyl = oxyCyl;
	}
	public String getAmbuBa() {
		return ambuBa;
	}
	public void setAmbuBa(String ambuBa) {
		this.ambuBa = ambuBa;
	}
	public String getSucApp() {
		return sucApp;
	}
	public void setSucApp(String sucApp) {
		this.sucApp = sucApp;
	}
	public String getDreMat() {
		return dreMat;
	}
	public void setDreMat(String dreMat) {
		this.dreMat = dreMat;
	}
	public String getWatBla() {
		return WatBla;
	}
	public void setWatBla(String watBla) {
		WatBla = watBla;
	}
	public String getStrTwo() {
		return strTwo;
	}
	public void setStrTwo(String strTwo) {
		this.strTwo = strTwo;
	}
	public String getCraBan() {
		return craBan;
	}
	public void setCraBan(String craBan) {
		this.craBan = craBan;
	}
	public String getSpiBoa() {
		return spiBoa;
	}
	public void setSpiBoa(String spiBoa) {
		this.spiBoa = spiBoa;
	}
	public String getTorchL() {
		return torchL;
	}
	public void setTorchL(String torchL) {
		this.torchL = torchL;
	}
	public String getDrinkW() {
		return drinkW;
	}
	public void setDrinkW(String drinkW) {
		this.drinkW = drinkW;
	}
	public String getBlaPil() {
		return blaPil;
	}
	public void setBlaPil(String blaPil) {
		this.blaPil = blaPil;
	}
	public String getSteBas() {
		return steBas;
	}
	public void setSteBas(String steBas) {
		this.steBas = steBas;
	}
	public String getFirstA() {
		return firstA;
	}
	public void setFirstA(String firstA) {
		this.firstA = firstA;
	}
	public String getBpAppa() {
		return bpAppa;
	}
	public void setBpAppa(String bpAppa) {
		this.bpAppa = bpAppa;
	}
	public String getInjHyd() {
		return injHyd;
	}
	public void setInjHyd(String injHyd) {
		this.injHyd = injHyd;
	}
	public String getInjAvi() {
		return InjAvi;
	}
	public void setInjAvi(String injAvi) {
		InjAvi = injAvi;
	}
	public String getInjAdr() {
		return InjAdr;
	}
	public void setInjAdr(String injAdr) {
		InjAdr = injAdr;
	}
	public String getInjAtr() {
		return InjAtr;
	}
	public void setInjAtr(String injAtr) {
		InjAtr = injAtr;
	}
	public String getInjDex() {
		return InjDex;
	}
	public void setInjDex(String injDex) {
		InjDex = injDex;
	}
	public String getInjEme() {
		return InjEme;
	}
	public void setInjEme(String injEme) {
		InjEme = injEme;
	}
	public String getInjDia() {
		return InjDia;
	}
	public void setInjDia(String injDia) {
		InjDia = injDia;
	}
	public String getInjFor() {
		return InjFor;
	}
	public void setInjFor(String injFor) {
		InjFor = injFor;
	}
	public String getIvFlui() {
		return ivFlui;
	}
	public void setIvFlui(String ivFlui) {
		this.ivFlui = ivFlui;
	}
	public String getIvCann() {
		return ivCann;
	}
	public void setIvCann(String ivCann) {
		this.ivCann = ivCann;
	}
	public Date getMwaDate() {
		return mwaDate;
	}
	public void setMwaDate(Date mwaDate) {
		this.mwaDate = mwaDate;
	}
	public String getmOffier() {
		return mOffier;
	}
	public void setmOffier(String mOffier) {
		this.mOffier = mOffier;
	}
	public String getMwaFlagA() {
		return mwaFlagA;
	}
	public void setMwaFlagA(String mwaFlagA) {
		this.mwaFlagA = mwaFlagA;
	}
	public String getMwaFlagB() {
		return mwaFlagB;
	}
	public void setMwaFlagB(String mwaFlagB) {
		this.mwaFlagB = mwaFlagB;
	}
	public String getMwaFlagC() {
		return mwaFlagC;
	}
	public void setMwaFlagC(String mwaFlagC) {
		this.mwaFlagC = mwaFlagC;
	}
	public String getMwaFlagD() {
		return mwaFlagD;
	}
	public void setMwaFlagD(String mwaFlagD) {
		this.mwaFlagD = mwaFlagD;
	}
	public String getMwaFlagE() {
		return mwaFlagE;
	}
	public void setMwaFlagE(String mwaFlagE) {
		this.mwaFlagE = mwaFlagE;
	}
	public String getMwaFlagF() {
		return mwaFlagF;
	}
	public void setMwaFlagF(String mwaFlagF) {
		this.mwaFlagF = mwaFlagF;
	}
	public String getMwaFlagG() {
		return mwaFlagG;
	}
	public void setMwaFlagG(String mwaFlagG) {
		this.mwaFlagG = mwaFlagG;
	}
	public String getMwaFlagH() {
		return mwaFlagH;
	}
	public void setMwaFlagH(String mwaFlagH) {
		this.mwaFlagH = mwaFlagH;
	}
	public String getMwaFlagI() {
		return mwaFlagI;
	}
	public void setMwaFlagI(String mwaFlagI) {
		this.mwaFlagI = mwaFlagI;
	}
	public String getMwaFlagJ() {
		return mwaFlagJ;
	}
	public void setMwaFlagJ(String mwaFlagJ) {
		this.mwaFlagJ = mwaFlagJ;
	}
	public String getMwaFlagK() {
		return mwaFlagK;
	}
	public void setMwaFlagK(String mwaFlagK) {
		this.mwaFlagK = mwaFlagK;
	}
	public String getMwaFlagL() {
		return mwaFlagL;
	}
	public void setMwaFlagL(String mwaFlagL) {
		this.mwaFlagL = mwaFlagL;
	}
	public String getMwaFlagM() {
		return mwaFlagM;
	}
	public void setMwaFlagM(String mwaFlagM) {
		this.mwaFlagM = mwaFlagM;
	}
	public String getMwaFlagN() {
		return mwaFlagN;
	}
	public void setMwaFlagN(String mwaFlagN) {
		this.mwaFlagN = mwaFlagN;
	}
	public String getMwaFlagO() {
		return mwaFlagO;
	}
	public void setMwaFlagO(String mwaFlagO) {
		this.mwaFlagO = mwaFlagO;
	}
	public String getNoteType() {
		return noteType;
	}
	public void setNoteType(String noteType) {
		this.noteType = noteType;
	}
	
	
	public String getActFlagThre() {
		return actFlagThre;
	}
	public void setActFlagThre(String actFlagThre) {
		this.actFlagThre = actFlagThre;
	}
	public String getActFlagFour() {
		return actFlagFour;
	}
	public void setActFlagFour(String actFlagFour) {
		this.actFlagFour = actFlagFour;
	}
	public String getActFlagFive() {
		return actFlagFive;
	}
	public void setActFlagFive(String actFlagFive) {
		this.actFlagFive = actFlagFive;
	}
	public String getActFlagEigh() {
		return actFlagEigh;
	}
	public void setActFlagEigh(String actFlagEigh) {
		this.actFlagEigh = actFlagEigh;
	}
	public String getActFlagNine() {
		return actFlagNine;
	}
	public void setActFlagNine(String actFlagNine) {
		this.actFlagNine = actFlagNine;
	}
	public String getActFlagElev() {
		return actFlagElev;
	}
	public void setActFlagElev(String actFlagElev) {
		this.actFlagElev = actFlagElev;
	}
	private String actFlagTwe;
	
	
	public Integer getAmbulanceId() {
		return ambulanceId;
	}
	public void setAmbulanceId(Integer ambulanceId) {
		this.ambulanceId = ambulanceId;
	}
	public Date getAmbulanceDate() {
		return ambulanceDate;
	}
	public void setAmbulanceDate(Date ambulanceDate) {
		this.ambulanceDate = ambulanceDate;
	}
	public String getConditionOfBreak() {
		return ConditionOfBreak;
	}
	public void setConditionOfBreak(String conditionOfBreak) {
		ConditionOfBreak = conditionOfBreak;
	}
	public String getConditionOfEmergency() {
		return ConditionOfEmergency;
	}
	public void setConditionOfEmergency(String conditionOfEmergency) {
		ConditionOfEmergency = conditionOfEmergency;
	}
	public String getConditionOfBattery() {
		return ConditionOfBattery;
	}
	public void setConditionOfBattery(String conditionOfBattery) {
		ConditionOfBattery = conditionOfBattery;
	}
	public String getConditionOfHeadLights() {
		return ConditionOfHeadLights;
	}
	public void setConditionOfHeadLights(String conditionOfHeadLights) {
		ConditionOfHeadLights = conditionOfHeadLights;
	}
	public String getConditionOfAirpressure() {
		return ConditionOfAirpressure;
	}
	public void setConditionOfAirpressure(String conditionOfAirpressure) {
		ConditionOfAirpressure = conditionOfAirpressure;
	}
	public String getConditionOfSpareTyre() {
		return ConditionOfSpareTyre;
	}
	public void setConditionOfSpareTyre(String conditionOfSpareTyre) {
		ConditionOfSpareTyre = conditionOfSpareTyre;
	}
	public String getConditionOfWipers() {
		return ConditionOfWipers;
	}
	public void setConditionOfWipers(String conditionOfWipers) {
		ConditionOfWipers = conditionOfWipers;
	}
	public String getDieselInTankFull() {
		return DieselInTankFull;
	}
	public void setDieselInTankFull(String dieselInTankFull) {
		DieselInTankFull = dieselInTankFull;
	}
	public String getEngineOilLevel() {
		return EngineOilLevel;
	}
	public void setEngineOilLevel(String engineOilLevel) {
		EngineOilLevel = engineOilLevel;
	}
	public String getWaterCoolantLevel() {
		return WaterCoolantLevel;
	}
	public void setWaterCoolantLevel(String waterCoolantLevel) {
		WaterCoolantLevel = waterCoolantLevel;
	}
	public String getAC() {
		return AC;
	}
	public void setAC(String aC) {
		AC = aC;
	}
	public String getRemarks() {
		return Remarks;
	}
	public void setRemarks(String remarks) {
		Remarks = remarks;
	}
	public String getAmbulanceDriver() {
		return AmbulanceDriver;
	}
	public void setAmbulanceDriver(String ambulanceDriver) {
		AmbulanceDriver = ambulanceDriver;
	}
	public String getMedicalOfficer() {
		return MedicalOfficer;
	}
	public void setMedicalOfficer(String medicalOfficer) {
		MedicalOfficer = medicalOfficer;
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
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	
	
	
	
	
	
	

}
