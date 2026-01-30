package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterDataTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class DentalTreatmentPlanTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer dentalTreatmentPlanId;
	private String denTreRight;
	private String denTreLeft;
	private Byte cheOneGing;
	//private Byte cheOneGingInf;
	//private Byte cheOneGingHiInf;
	private Byte cheOneDep;
	//private Byte cheOneDepMod;
	//private Byte cheOneDepHea;
	private Byte cheOneSta;
	//private Byte cheOneStaMod;
	//private Byte cheOneStaHea;
	private Byte cheOneProsPre;
	//private Byte cheOneProsPreP;
	private Integer cheOnePsrOdeR;
	private Integer cheOnePsrOdeL;
	//The below all need to change
	private Byte cheOneProsNeed;
	private Byte headNeckLip;
	private Byte headNeckBucMuc;
	private Byte headNeckPhar;
	private Byte headNeckHardPal;
	private Byte headNeckSoftPal;
	private Byte headNeckTong;
	private Byte headNeckSub;
	private Byte headNeckTmg;
	private Byte headNeckNecNod;
	
	private Byte signOff;
	private Date signOffTime;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private MasterLocationTbl masterLocationTbl;
	
	
	
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public Integer getDentalTreatmentPlanId() {
		return dentalTreatmentPlanId;
	}
	public void setDentalTreatmentPlanId(Integer dentalTreatmentPlanId) {
		this.dentalTreatmentPlanId = dentalTreatmentPlanId;
	}
	public String getDenTreRight() {
		return denTreRight;
	}
	public void setDenTreRight(String denTreRight) {
		this.denTreRight = denTreRight;
	}
	public String getDenTreLeft() {
		return denTreLeft;
	}
	public void setDenTreLeft(String denTreLeft) {
		this.denTreLeft = denTreLeft;
	}
	/*public Byte getCheOneGingNor() {
		return cheOneGingNor;
	}
	public void setCheOneGingNor(Byte cheOneGingNor) {
		this.cheOneGingNor = cheOneGingNor;
	}
	public Byte getCheOneGingInf() {
		return cheOneGingInf;
	}
	public void setCheOneGingInf(Byte cheOneGingInf) {
		this.cheOneGingInf = cheOneGingInf;
	}
	public Byte getCheOneGingHiInf() {
		return cheOneGingHiInf;
	}
	public void setCheOneGingHiInf(Byte cheOneGingHiInf) {
		this.cheOneGingHiInf = cheOneGingHiInf;
	}
	public Byte getCheOneDepSli() {
		return cheOneDepSli;
	}
	public void setCheOneDepSli(Byte cheOneDepSli) {
		this.cheOneDepSli = cheOneDepSli;
	}
	public Byte getCheOneDepMod() {
		return cheOneDepMod;
	}
	public void setCheOneDepMod(Byte cheOneDepMod) {
		this.cheOneDepMod = cheOneDepMod;
	}
	public Byte getCheOneDepHea() {
		return cheOneDepHea;
	}
	public void setCheOneDepHea(Byte cheOneDepHea) {
		this.cheOneDepHea = cheOneDepHea;
	}
	public Byte getCheOneStaSli() {
		return cheOneStaSli;
	}
	public void setCheOneStaSli(Byte cheOneStaSli) {
		this.cheOneStaSli = cheOneStaSli;
	}
	public Byte getCheOneStaMod() {
		return cheOneStaMod;
	}
	public void setCheOneStaMod(Byte cheOneStaMod) {
		this.cheOneStaMod = cheOneStaMod;
	}
	public Byte getCheOneStaHea() {
		return cheOneStaHea;
	}
	public void setCheOneStaHea(Byte cheOneStaHea) {
		this.cheOneStaHea = cheOneStaHea;
	}
	public Byte getCheOneProsPreF() {
		return cheOneProsPreF;
	}
	public void setCheOneProsPreF(Byte cheOneProsPreF) {
		this.cheOneProsPreF = cheOneProsPreF;
	}
	public Byte getCheOneProsPreP() {
		return cheOneProsPreP;
	}
	public void setCheOneProsPreP(Byte cheOneProsPreP) {
		this.cheOneProsPreP = cheOneProsPreP;
	}
	public Byte getCheOneProsNeedP() {
		return cheOneProsNeedP;
	}
	public void setCheOneProsNeedP(Byte cheOneProsNeedP) {
		this.cheOneProsNeedP = cheOneProsNeedP;
	}*/
	public Integer getCheOnePsrOdeR() {
		return cheOnePsrOdeR;
	}
	public void setCheOnePsrOdeR(Integer cheOnePsrOdeR) {
		this.cheOnePsrOdeR = cheOnePsrOdeR;
	}
	public Integer getCheOnePsrOdeL() {
		return cheOnePsrOdeL;
	}
	public void setCheOnePsrOdeL(Integer cheOnePsrOdeL) {
		this.cheOnePsrOdeL = cheOnePsrOdeL;
	}
	public Byte getHeadNeckLip() {
		return headNeckLip;
	}
	public void setHeadNeckLip(Byte headNeckLip) {
		this.headNeckLip = headNeckLip;
	}
	public Byte getHeadNeckBucMuc() {
		return headNeckBucMuc;
	}
	public void setHeadNeckBucMuc(Byte headNeckBucMuc) {
		this.headNeckBucMuc = headNeckBucMuc;
	}
	public Byte getHeadNeckPhar() {
		return headNeckPhar;
	}
	public void setHeadNeckPhar(Byte headNeckPhar) {
		this.headNeckPhar = headNeckPhar;
	}
	public Byte getHeadNeckHardPal() {
		return headNeckHardPal;
	}
	public void setHeadNeckHardPal(Byte headNeckHardPal) {
		this.headNeckHardPal = headNeckHardPal;
	}
	public Byte getHeadNeckSoftPal() {
		return headNeckSoftPal;
	}
	public void setHeadNeckSoftPal(Byte headNeckSoftPal) {
		this.headNeckSoftPal = headNeckSoftPal;
	}
	public Byte getHeadNeckTong() {
		return headNeckTong;
	}
	public void setHeadNeckTong(Byte headNeckTong) {
		this.headNeckTong = headNeckTong;
	}
	public Byte getHeadNeckSub() {
		return headNeckSub;
	}
	public void setHeadNeckSub(Byte headNeckSub) {
		this.headNeckSub = headNeckSub;
	}
	public Byte getHeadNeckTmg() {
		return headNeckTmg;
	}
	public void setHeadNeckTmg(Byte headNeckTmg) {
		this.headNeckTmg = headNeckTmg;
	}
	public Byte getHeadNeckNecNod() {
		return headNeckNecNod;
	}
	public void setHeadNeckNecNod(Byte headNeckNecNod) {
		this.headNeckNecNod = headNeckNecNod;
	}
	public Byte getCheOneGing() {
		return cheOneGing;
	}
	public void setCheOneGing(Byte cheOneGing) {
		this.cheOneGing = cheOneGing;
	}
	public Byte getCheOneDep() {
		return cheOneDep;
	}
	public void setCheOneDep(Byte cheOneDep) {
		this.cheOneDep = cheOneDep;
	}
	public Byte getCheOneSta() {
		return cheOneSta;
	}
	public void setCheOneSta(Byte cheOneSta) {
		this.cheOneSta = cheOneSta;
	}
	public Byte getCheOneProsPre() {
		return cheOneProsPre;
	}
	public void setCheOneProsPre(Byte cheOneProsPre) {
		this.cheOneProsPre = cheOneProsPre;
	}
	public Byte getCheOneProsNeed() {
		return cheOneProsNeed;
	}
	public void setCheOneProsNeed(Byte cheOneProsNeed) {
		this.cheOneProsNeed = cheOneProsNeed;
	}
	public Byte getSignOff() {
		return signOff;
	}
	public void setSignOff(Byte signOff) {
		this.signOff = signOff;
	}
	public Date getSignOffTime() {
		return signOffTime;
	}
	public void setSignOffTime(Date signOffTime) {
		this.signOffTime = signOffTime;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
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
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	
	
	
}